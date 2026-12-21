package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import co.ujet.android.R;
import co.ujet.android.activity.UjetMediaPreviewActivity;
import co.ujet.android.app.chat.ChatAdapter;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.TimeUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.chat.message.ChatMessageStatus;
import co.ujet.android.commons.domain.chat.message.GreetingChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import co.ujet.android.commons.extensions.AnyExtensionsKt;
import co.ujet.android.commons.extensions.ImageViewExtensionsKt;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ConsumerMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.modulemanager.common.ui.domain.TimeStampStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder;", "ChatHeaderConfig", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class ChatMessageViewHolder extends BaseChatMessageViewHolder {
    public final Context d;
    public final UjetStyle e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder$ChatHeaderConfig;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final /* data */ class ChatHeaderConfig {

        /* JADX INFO: renamed from: a, reason: from toString */
        public final String agentName;

        /* JADX INFO: renamed from: b, reason: from toString */
        public final int avatarBorderColor;

        /* JADX INFO: renamed from: c, reason: from toString */
        public final String avatarUrl;

        /* JADX INFO: renamed from: d, reason: from toString */
        public final int defaultAvatarDrawable;

        public ChatHeaderConfig(String str, int i, String str2, int i2) {
            this.agentName = str;
            this.avatarBorderColor = i;
            this.avatarUrl = str2;
            this.defaultAvatarDrawable = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChatHeaderConfig)) {
                return false;
            }
            ChatHeaderConfig chatHeaderConfig = (ChatHeaderConfig) obj;
            return Intrinsics.areEqual(this.agentName, chatHeaderConfig.agentName) && this.avatarBorderColor == chatHeaderConfig.avatarBorderColor && Intrinsics.areEqual(this.avatarUrl, chatHeaderConfig.avatarUrl) && this.defaultAvatarDrawable == chatHeaderConfig.defaultAvatarDrawable;
        }

        public final int hashCode() {
            String str = this.agentName;
            int iHashCode = (Integer.hashCode(this.avatarBorderColor) + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
            String str2 = this.avatarUrl;
            return Integer.hashCode(this.defaultAvatarDrawable) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "ChatHeaderConfig(agentName=" + this.agentName + ", avatarBorderColor=" + this.avatarBorderColor + ", avatarUrl=" + this.avatarUrl + ", defaultAvatarDrawable=" + this.defaultAvatarDrawable + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder$Companion;", "", "", "RESOURCE_NOT_FOUND", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, Context context, UjetStyle ujetStyle, View view) {
        super(chatAdapterInteractor, view);
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.d = context;
        this.e = ujetStyle;
    }

    public final void a(File file) {
        try {
            Context context = this.d;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s.ujet.fileprovider", Arrays.copyOf(new Object[]{context.getPackageName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Uri uriForFile = FileProvider.getUriForFile(context, str, file);
            String extension = FilesKt.getExtension(file);
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = extension.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, mimeTypeFromExtension);
            intent.setFlags(1);
            if (intent.resolveActivity(this.d.getPackageManager()) != null) {
                this.d.startActivity(intent);
            } else {
                Toast.makeText(this.d, "Can't open file", 1).show();
                Logger.f("No app found to open the file", new Object[0]);
            }
        } catch (Exception e) {
            Logger.a(e, e.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final UjetStyle getE() {
        return this.e;
    }

    public final ChatHeaderConfig a(ChatMessage chatMessage) {
        if (chatMessage instanceof HumanAgentChatMessage) {
            HumanAgentChatMessage humanAgentChatMessage = (HumanAgentChatMessage) chatMessage;
            return new ChatHeaderConfig(humanAgentChatMessage.getAgentName(), this.e.getChatHumanAgentMessageBubbleBorderColor(), humanAgentChatMessage.getAgentAvatarUrl(), R.drawable.ujet_agent_sample);
        }
        if (chatMessage instanceof HumanAgentPhotoChatMessage) {
            HumanAgentPhotoChatMessage humanAgentPhotoChatMessage = (HumanAgentPhotoChatMessage) chatMessage;
            return new ChatHeaderConfig(humanAgentPhotoChatMessage.getAgentName(), this.e.getChatHumanAgentMessageBubbleBorderColor(), humanAgentPhotoChatMessage.getAgentAvatarUrl(), R.drawable.ujet_agent_sample);
        }
        if (chatMessage instanceof HumanAgentDocumentChatMessage) {
            HumanAgentDocumentChatMessage humanAgentDocumentChatMessage = (HumanAgentDocumentChatMessage) chatMessage;
            return new ChatHeaderConfig(humanAgentDocumentChatMessage.getAgentName(), this.e.getChatHumanAgentMessageBubbleBorderColor(), humanAgentDocumentChatMessage.getAgentAvatarUrl(), R.drawable.ujet_agent_sample);
        }
        if (chatMessage instanceof HumanAgentVideoChatMessage) {
            HumanAgentVideoChatMessage humanAgentVideoChatMessage = (HumanAgentVideoChatMessage) chatMessage;
            return new ChatHeaderConfig(humanAgentVideoChatMessage.getAgentName(), this.e.getChatHumanAgentMessageBubbleBorderColor(), humanAgentVideoChatMessage.getAgentAvatarUrl(), R.drawable.ujet_agent_sample);
        }
        if (chatMessage instanceof VirtualAgentChatMessage) {
            VirtualAgentChatMessage virtualAgentChatMessage = (VirtualAgentChatMessage) chatMessage;
            return new ChatHeaderConfig(virtualAgentChatMessage.getAgentName(), this.e.getColorPrimary(), virtualAgentChatMessage.getAgentAvatarUrl(), R.drawable.ujet_virtual_agent_default);
        }
        if (chatMessage instanceof VirtualAgentPhotoChatMessage) {
            VirtualAgentPhotoChatMessage virtualAgentPhotoChatMessage = (VirtualAgentPhotoChatMessage) chatMessage;
            return new ChatHeaderConfig(virtualAgentPhotoChatMessage.getAgentName(), this.e.getColorPrimary(), virtualAgentPhotoChatMessage.getAgentAvatarUrl(), R.drawable.ujet_virtual_agent_default);
        }
        if (chatMessage instanceof VirtualAgentDocumentChatMessage) {
            VirtualAgentDocumentChatMessage virtualAgentDocumentChatMessage = (VirtualAgentDocumentChatMessage) chatMessage;
            return new ChatHeaderConfig(virtualAgentDocumentChatMessage.getAgentName(), this.e.getColorPrimary(), virtualAgentDocumentChatMessage.getAgentAvatarUrl(), R.drawable.ujet_virtual_agent_default);
        }
        if (chatMessage instanceof VirtualAgentVideoChatMessage) {
            VirtualAgentVideoChatMessage virtualAgentVideoChatMessage = (VirtualAgentVideoChatMessage) chatMessage;
            return new ChatHeaderConfig(virtualAgentVideoChatMessage.getAgentName(), this.e.getColorPrimary(), virtualAgentVideoChatMessage.getAgentAvatarUrl(), R.drawable.ujet_virtual_agent_default);
        }
        if (chatMessage instanceof GreetingChatMessage) {
            return new ChatHeaderConfig(null, this.e.getChatHumanAgentMessageBubbleBorderColor(), null, R.drawable.ujet_agent_sample);
        }
        throw new IllegalArgumentException("Invalid message passed into getHeaderConf(): " + chatMessage);
    }

    public final void a(MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        try {
            String url = mediaFile.getUrl();
            if (url != null && url.length() != 0) {
                this.d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                return;
            }
            String cacheFilePath = mediaFile.getCacheFilePath();
            if (cacheFilePath == null) {
                Logger.d("Document file is empty so could not open it", new Object[0]);
            } else {
                if (mediaFile.getType() != MediaFile.Type.Audio) {
                    a(new File(cacheFilePath));
                    return;
                }
                Intent intent = new Intent(this.d, (Class<?>) UjetMediaPreviewActivity.class);
                intent.putExtra("audio", cacheFilePath);
                this.d.startActivity(intent);
            }
        } catch (Exception e) {
            Logger.a(e, e.getMessage(), new Object[0]);
        }
    }

    public final void a(View view, String str, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.agent_name);
        if (textView != null) {
            if (!z) {
                i = 8;
            } else if (z2) {
                UjetViewStyler.styleSecondaryText(this.e, textView);
                UjetViewStyler.overrideTypeface(this.e, textView);
                textView.setText(str);
                i = 0;
            } else {
                i = 4;
            }
            textView.setVisibility(i);
        }
    }

    public final void a(TextView textView, Date date) {
        ChatStyles chatStyles;
        TimeStampStyle timeStamps;
        Intrinsics.checkNotNullParameter(textView, "timestampTextView");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        FontStyle font = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null || (timeStamps = chatStyles.getTimeStamps()) == null) ? null : timeStamps.getFont();
        Locale localeA = LocaleUtil.a(textView.getContext());
        Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(timestampTextView.context)");
        textView.setText(TimeUtil.a(date, localeA));
        UjetViewStyler.INSTANCE.styleTertiaryText(this.e, textView);
        UjetViewStyler.overrideTypeface(this.e, textView);
        StyleUtil.INSTANCE.updateFontStyle(this.d, textView, font, this.e);
    }

    public final void a(View view, boolean z) {
        IconStyle icon;
        Integer size;
        IconStyle icon2;
        IconStyle icon3;
        BorderStyle border;
        BorderStyle border2;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(view, "messageView");
        View viewFindViewById = view.findViewById(R.id.end_user_avatar_background);
        ImageView imageView = (ImageView) view.findViewById(R.id.end_user_avatar);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        Integer size2 = null;
        ConsumerMessageStyle consumerMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getConsumerMessageBubbles();
        View viewFindViewById2 = view.findViewById(R.id.end_user_avatar_background);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.end_user_avatar);
        viewFindViewById2.setVisibility(0);
        imageView2.setVisibility(0);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        UjetStyle ujetStyle = this.e;
        int chatHumanAgentMessageBubbleBorderColor = ujetStyle.getChatHumanAgentMessageBubbleBorderColor();
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "avatarBackground");
        ujetViewStyler.applyAvatarBorderColor(ujetStyle, chatHumanAgentMessageBubbleBorderColor, viewFindViewById);
        UjetStyle ujetStyle2 = this.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "endUserAvatar");
        ujetViewStyler.applyAvatarBackgroundColor(ujetStyle2, imageView);
        String color = (consumerMessageBubbles == null || (border2 = consumerMessageBubbles.getBorder()) == null) ? null : border2.getColor();
        if (color != null && color.length() != 0) {
            StyleUtil.INSTANCE.applyAvatarBorderColor(this.e, (consumerMessageBubbles == null || (border = consumerMessageBubbles.getBorder()) == null) ? null : border.getColor(), viewFindViewById);
        }
        int drawableResIdByName = StyleUtil.INSTANCE.getDrawableResIdByName(this.d, (consumerMessageBubbles == null || (icon3 = consumerMessageBubbles.getIcon()) == null) ? null : icon3.getIcon());
        int i = 8;
        if (drawableResIdByName != 0) {
            imageView.setImageResource(drawableResIdByName);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.message_container);
            if (linearLayout != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginEnd(a(co.ujet.android.ui.R.dimen.ujet_chat_message_avatar_size_half));
                linearLayout.setLayoutParams(layoutParams);
            }
        } else {
            View viewFindViewById3 = view.findViewById(R.id.end_user_avatar_background);
            ImageView imageView3 = (ImageView) view.findViewById(R.id.end_user_avatar);
            viewFindViewById3.setVisibility(8);
            imageView3.setVisibility(8);
        }
        if (consumerMessageBubbles != null && (icon2 = consumerMessageBubbles.getIcon()) != null) {
            size2 = icon2.getSize();
        }
        if (size2 != null) {
            IconStyle icon4 = consumerMessageBubbles.getIcon();
            if (icon4 == null || (size = icon4.getSize()) == null) {
                return;
            }
            int iDpToPx = (int) this.e.dpToPx(size.intValue());
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            layoutParams2.width = iDpToPx;
            Intrinsics.checkNotNullExpressionValue(layoutParams2, "setUpEndUserIcon$lambda$1");
            layoutParams2.height = ((Number) AnyExtensionsKt.getValueOrDefault(layoutParams2, z, Integer.valueOf(iDpToPx), 0)).intValue();
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        if (consumerMessageBubbles == null || (icon = consumerMessageBubbles.getIcon()) == null || icon.getVisible()) {
            if (z) {
                return;
            }
            if (drawableResIdByName != 0) {
                i = 4;
            }
        }
        View viewFindViewById4 = view.findViewById(R.id.end_user_avatar_background);
        ImageView imageView4 = (ImageView) view.findViewById(R.id.end_user_avatar);
        viewFindViewById4.setVisibility(i);
        imageView4.setVisibility(i);
    }

    public final void a(View view, ChatMessage chatMessage, boolean z) {
        Intrinsics.checkNotNullParameter(view, "messageView");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        TextView textView = (TextView) view.findViewById(R.id.timestamp);
        if (z) {
            textView.setVisibility(0);
            Intrinsics.checkNotNullExpressionValue(textView, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            a(textView, chatMessage.getTimestamp());
        } else {
            textView.setVisibility(8);
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(textView, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        accessibilityUtil.updateAccessibilityAction(textView, true, null);
    }

    public final void a(View view, ChatMessage chatMessage, boolean z, boolean z2) {
        View view2;
        String lowerCase;
        IconStyle icon;
        IconStyle icon2;
        Integer size;
        IconStyle icon3;
        Integer size2;
        int i;
        IconStyle icon4;
        IconStyle icon5;
        String position;
        BorderStyle border;
        Integer width;
        BorderStyle border2;
        BorderStyle border3;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(view, "messageView");
        Intrinsics.checkNotNullParameter(chatMessage, "message");
        ChatHeaderConfig chatHeaderConfigA = a(chatMessage);
        View viewFindViewById = view.findViewById(R.id.agent_avatar_background);
        ImageView imageView = (ImageView) view.findViewById(R.id.agent_avatar);
        MarkdownTextView markdownTextViewFindViewById = view.findViewById(R.id.message);
        View viewFindViewById2 = view.findViewById(R.id.document_container);
        View viewFindViewById3 = view.findViewById(R.id.photo_image_view);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        Integer size3 = null;
        AgentMessageStyle agentMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getAgentMessageBubbles();
        int i2 = chatMessage instanceof GreetingChatMessage ? 4 : 0;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i2);
            UjetViewStyler.INSTANCE.applyAvatarBorderColor(this.e, chatHeaderConfigA.avatarBorderColor, viewFindViewById);
        }
        if (imageView != null) {
            imageView.setVisibility(i2);
            UjetViewStyler.INSTANCE.applyAvatarBackgroundColor(this.e, imageView);
            view2 = viewFindViewById3;
            ImageViewExtensionsKt.loadOrSetDefault$default(imageView, chatHeaderConfigA.avatarUrl, chatHeaderConfigA.defaultAvatarDrawable, this.e.getColorPrimary(), 0, 8, null);
        } else {
            view2 = viewFindViewById3;
        }
        String color = (agentMessageBubbles == null || (border3 = agentMessageBubbles.getBorder()) == null) ? null : border3.getColor();
        if (color != null && color.length() != 0 && imageView != null) {
            StyleUtil.INSTANCE.applyAvatarBorderColor(this.e, (agentMessageBubbles == null || (border2 = agentMessageBubbles.getBorder()) == null) ? null : border2.getColor(), imageView);
        }
        int iIntValue = ((agentMessageBubbles == null || (border = agentMessageBubbles.getBorder()) == null || (width = border.getWidth()) == null) ? 0 : width.intValue()) + ((int) this.e.dpToPx(2.0f));
        if (agentMessageBubbles == null || (icon5 = agentMessageBubbles.getIcon()) == null || (position = icon5.getPosition()) == null) {
            lowerCase = null;
        } else {
            lowerCase = position.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String lowerCase2 = AgentMessageStyle.Position.LEFT.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        boolean zAreEqual = Intrinsics.areEqual(lowerCase, lowerCase2);
        int iA = a(co.ujet.android.ui.R.dimen.ujet_chat_message_padding);
        if (agentMessageBubbles != null && (icon4 = agentMessageBubbles.getIcon()) != null) {
            size3 = icon4.getSize();
        }
        if (size3 != null && (icon3 = agentMessageBubbles.getIcon()) != null && icon3.getVisible()) {
            IconStyle icon6 = agentMessageBubbles.getIcon();
            if (icon6 == null || (size2 = icon6.getSize()) == null) {
                return;
            }
            float fIntValue = size2.intValue();
            int iDpToPx = (int) this.e.dpToPx(fIntValue);
            int iIntValue2 = ((Number) AnyExtensionsKt.getValueOrDefault(this, z2, Integer.valueOf(iDpToPx), 0)).intValue();
            int iDpToPx2 = (int) this.e.dpToPx(fIntValue / 2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iIntValue2);
            if (markdownTextViewFindViewById != null) {
                i = R.id.message;
            } else if (view2 != null) {
                i = R.id.photo_image_view;
            } else {
                i = viewFindViewById2 != 0 ? R.id.document_container : 0;
            }
            layoutParams.addRule(6, i);
            layoutParams.topMargin = -iDpToPx2;
            if (viewFindViewById != null) {
                viewFindViewById.setLayoutParams(layoutParams);
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginStart(iDpToPx2);
            layoutParams2.addRule(3, R.id.agent_name);
            if (markdownTextViewFindViewById != null) {
                markdownTextViewFindViewById.setLayoutParams(layoutParams2);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            int i3 = iDpToPx2 + iIntValue;
            layoutParams3.topMargin = i3;
            layoutParams3.setMarginStart(iDpToPx2);
            if (viewFindViewById2 != 0) {
                viewFindViewById2.setLayoutParams(layoutParams3);
            }
            if (view2 != null) {
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams4.topMargin = i3;
                layoutParams4.setMarginStart(iDpToPx2);
                layoutParams4.setMarginEnd((int) this.e.dpToPx(120.0f));
                view2.setLayoutParams(layoutParams4);
            }
            if (zAreEqual) {
                iDpToPx2 = iA;
            }
            if (markdownTextViewFindViewById != null) {
                markdownTextViewFindViewById.setPaddingRelative(iDpToPx2, iA, iA, iA);
            }
        }
        if (zAreEqual) {
            TextView textView = (TextView) view.findViewById(R.id.agent_name);
            int iDpToPx3 = (int) this.e.dpToPx((agentMessageBubbles == null || (icon2 = agentMessageBubbles.getIcon()) == null || (size = icon2.getSize()) == null) ? 20.0f : size.intValue());
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iDpToPx3, ((Number) AnyExtensionsKt.getValueOrDefault(this, z2, Integer.valueOf(iDpToPx3), 0)).intValue());
            layoutParams5.topMargin = this.d.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_chat_message_avatar_size);
            if (viewFindViewById != null) {
                viewFindViewById.setLayoutParams(layoutParams5);
            }
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(17, R.id.agent_avatar_background);
            layoutParams6.setMarginStart(a(co.ujet.android.ui.R.dimen.ujet_chat_message_avatar_size_half));
            textView.setLayoutParams(layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(17, R.id.agent_avatar_background);
            layoutParams7.addRule(3, R.id.agent_name);
            layoutParams7.setMarginStart(a(co.ujet.android.ui.R.dimen.ujet_chat_message_avatar_size_half));
            if (markdownTextViewFindViewById != null) {
                markdownTextViewFindViewById.setLayoutParams(layoutParams7);
            }
            if (viewFindViewById2 != 0) {
                viewFindViewById2.setLayoutParams(layoutParams7);
            }
            if (view2 != null) {
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams8.addRule(17, R.id.agent_avatar_background);
                layoutParams8.addRule(3, R.id.agent_name);
                layoutParams8.setMarginStart(a(co.ujet.android.ui.R.dimen.ujet_chat_message_avatar_size_half));
                layoutParams8.setMarginEnd((int) this.e.dpToPx(120.0f));
                view2.setLayoutParams(layoutParams8);
            }
        }
        if (agentMessageBubbles != null && (icon = agentMessageBubbles.getIcon()) != null && !icon.getVisible()) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else if (!z2) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(4);
            }
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
        if (markdownTextViewFindViewById != null) {
            markdownTextViewFindViewById.setPaddingRelative(Math.max(iA, markdownTextViewFindViewById.getPaddingStart()), Math.max(iA, markdownTextViewFindViewById.getPaddingTop()), Math.max(iA, markdownTextViewFindViewById.getPaddingEnd()), Math.max(iA, markdownTextViewFindViewById.getPaddingBottom()));
        }
        a(view, chatHeaderConfigA.agentName, z2, z);
    }

    public final void a(final SendableChatMessage sendableChatMessage, final ImageButton imageButton, final TextView textView) {
        Intrinsics.checkNotNullParameter(sendableChatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(imageButton, "resendButton");
        Intrinsics.checkNotNullParameter(textView, "resendMessageView");
        ChatMessageStatus messageStatus = sendableChatMessage.getMessageStatus();
        ChatMessageStatus chatMessageStatus = ChatMessageStatus.Failed;
        if (messageStatus != chatMessageStatus && (sendableChatMessage.getMessageStatus() != ChatMessageStatus.Sending || !Intrinsics.areEqual(this.a.getD(), Boolean.FALSE))) {
            imageButton.setVisibility(8);
            textView.setVisibility(8);
            return;
        }
        sendableChatMessage.setMessageStatus(chatMessageStatus);
        imageButton.setVisibility(0);
        UjetViewStyler.overrideTypeface(this.e, textView);
        textView.setVisibility(0);
        imageButton.setImageResource(R.drawable.ujet_ic_resend);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.ChatMessageViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatMessageViewHolder.a(this.f$0, imageButton, textView, sendableChatMessage, view);
            }
        });
    }

    public static final void a(ChatMessageViewHolder chatMessageViewHolder, ImageButton imageButton, TextView textView, SendableChatMessage sendableChatMessage, View view) {
        Intrinsics.checkNotNullParameter(chatMessageViewHolder, "this$0");
        Intrinsics.checkNotNullParameter(imageButton, "$resendButton");
        Intrinsics.checkNotNullParameter(textView, "$resendMessageView");
        Intrinsics.checkNotNullParameter(sendableChatMessage, "$chatMessage");
        ChatAdapter.ChatItemClickListener e = chatMessageViewHolder.a.getE();
        if (e == null || !Intrinsics.areEqual(chatMessageViewHolder.a.getD(), Boolean.TRUE)) {
            return;
        }
        imageButton.setVisibility(8);
        textView.setVisibility(8);
        sendableChatMessage.setMessageStatus(ChatMessageStatus.Resent);
        e.b(sendableChatMessage);
    }
}
