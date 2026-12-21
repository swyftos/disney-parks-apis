package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapter;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.DownloadChatTranscriptVisibilityOption;
import co.ujet.android.common.util.ChatUtil;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.internal.Configuration;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.SystemMessageStyle;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import co.ujet.android.ui.widgets.UjetProgressBar;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/ChatEndedMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatEndedMessageViewHolder extends ChatMessageViewHolder {
    public UjetProgressBar f;
    public ImageView g;
    public MaterialButton h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatEndedMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Context) fragmentActivity, viewGroup, R.layout.ujet_view_chat_ended));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
    }

    public static final void b(ChatEndedMessageViewHolder chatEndedMessageViewHolder, View view) {
        Intrinsics.checkNotNullParameter(chatEndedMessageViewHolder, "this$0");
        ChatAdapter.ChatItemClickListener e = chatEndedMessageViewHolder.a.getE();
        if (e != null) {
            e.f0();
        }
    }

    public static final void c(ChatEndedMessageViewHolder chatEndedMessageViewHolder, View view) {
        Intrinsics.checkNotNullParameter(chatEndedMessageViewHolder, "this$0");
        ChatAdapter.ChatItemClickListener e = chatEndedMessageViewHolder.a.getE();
        if (e != null) {
            e.K();
        }
    }

    public final void a(ChatEndedMessage chatEndedMessage) {
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(chatEndedMessage, "message");
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.message_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.message_text_view)");
        TextView textView = (TextView) viewFindViewById;
        UjetViewStyler.styleSecondaryText(this.e, textView);
        UjetViewStyler.overrideTypeface(this.e, textView);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        SystemMessageStyle systemMessages = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getSystemMessages();
        ButtonStyle buttonStyle = systemMessages != null ? systemMessages.getButtonStyle() : null;
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        textView.setText(styleUtil.isBackgroundStyleAvailable(this.d, buttonStyle != null ? buttonStyle.getBackgroundColor() : null, buttonStyle != null ? buttonStyle.getCornerRadius() : null, buttonStyle != null ? buttonStyle.getBorder() : null) ? StringsKt.removeSuffix(chatEndedMessage.getMessage(), "\n") : chatEndedMessage.getMessage());
        styleUtil.updateFontStyle(this.d, textView, systemMessages != null ? systemMessages.getFont() : null, this.e);
        styleUtil.updateBackgroundStyle(textView, systemMessages != null ? systemMessages.getBackgroundColor() : null, systemMessages != null ? systemMessages.getCornerRadius() : null, systemMessages != null ? systemMessages.getBorder() : null);
        Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(this.d, systemMessages != null ? systemMessages.getCornerRadius() : null, systemMessages != null ? systemMessages.getBorder() : null);
        int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
        textView.setPaddingRelative(textView.getPaddingStart() + iIntValue, textView.getPaddingTop() + iIntValue, textView.getPaddingEnd() + iIntValue, textView.getPaddingBottom() + iIntValue);
        MaterialButton materialButton = (MaterialButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.download_transcript_button);
        if (materialButton != null) {
            ViewExtensionsKt.setVisibility(materialButton, (!chatEndedMessage.getIsDownloadTranscriptButtonVisible() || chatEndedMessage.getHideEndChatButtonView() || ChatUtil.Companion.a(DownloadChatTranscriptVisibilityOption.HIDE_FROM_POST_CHAT_SCREEN)) ? false : true, 0, 8);
            UjetViewStyler.INSTANCE.styleDownloadTranscriptButton(this.e, materialButton);
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.ChatEndedMessageViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatEndedMessageViewHolder.a(this.f$0, view);
                }
            });
            Context context = materialButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            styleUtil.updateFontStyle(context, materialButton, buttonStyle != null ? buttonStyle.getFont() : null, this.e);
            styleUtil.updateBackgroundStyle(materialButton, buttonStyle != null ? buttonStyle.getBackgroundColor() : null, buttonStyle != null ? buttonStyle.getCornerRadius() : null, buttonStyle != null ? buttonStyle.getBorder() : null);
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string = materialButton.getContext().getString(R.string.ujet_chat_transcript_download);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…chat_transcript_download)");
            accessibilityUtil.addButtonRoleToToggleButton(materialButton, string);
        } else {
            materialButton = null;
        }
        this.h = materialButton;
        MaterialButton materialButton2 = (MaterialButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.exit_button);
        if (materialButton2 != null) {
            if (chatEndedMessage.getHideEndChatButtonView()) {
                materialButton2.setVisibility(8);
            } else {
                materialButton2.setVisibility(0);
                UjetViewStyler.INSTANCE.stylePrimaryButton(this.e, materialButton2);
                materialButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.ChatEndedMessageViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatEndedMessageViewHolder.b(this.f$0, view);
                    }
                });
                Context context2 = materialButton2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                styleUtil.updateFontStyle(context2, materialButton2, buttonStyle != null ? buttonStyle.getFont() : null, this.e);
                styleUtil.updateBackgroundStyle(materialButton2, buttonStyle != null ? buttonStyle.getBackgroundColor() : null, buttonStyle != null ? buttonStyle.getCornerRadius() : null, buttonStyle != null ? buttonStyle.getBorder() : null);
            }
            AccessibilityUtil accessibilityUtil2 = AccessibilityUtil.INSTANCE;
            String string2 = materialButton2.getContext().getString(R.string.ujet_chat_exit);
            Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.string.ujet_chat_exit)");
            accessibilityUtil2.addButtonRoleToToggleButton(materialButton2, string2);
        }
        MaterialButton materialButton3 = (MaterialButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.restart_button);
        if (materialButton3 != null) {
            if (chatEndedMessage.getHideEndChatButtonView() || Configuration.Companion.a().y) {
                materialButton3.setVisibility(8);
            } else {
                materialButton3.setVisibility(0);
                UjetViewStyler.INSTANCE.stylePrimaryButton(this.e, materialButton3);
                materialButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.ChatEndedMessageViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatEndedMessageViewHolder.c(this.f$0, view);
                    }
                });
                Context context3 = materialButton3.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                styleUtil.updateFontStyle(context3, materialButton3, buttonStyle != null ? buttonStyle.getFont() : null, this.e);
                styleUtil.updateBackgroundStyle(materialButton3, buttonStyle != null ? buttonStyle.getBackgroundColor() : null, buttonStyle != null ? buttonStyle.getCornerRadius() : null, buttonStyle != null ? buttonStyle.getBorder() : null);
            }
            AccessibilityUtil accessibilityUtil3 = AccessibilityUtil.INSTANCE;
            String string3 = materialButton3.getContext().getString(R.string.ujet_chat_start_new_conversation);
            Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…t_start_new_conversation)");
            accessibilityUtil3.addButtonRoleToToggleButton(materialButton3, string3);
        }
        this.f = (UjetProgressBar) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.download_transcript_progress_bar);
        this.g = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.download_transcript_error_icon);
        AccessibilityUtil accessibilityUtil4 = AccessibilityUtil.INSTANCE;
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        accessibilityUtil4.updateAccessibilityAction(view, true, null);
        Object systemService = this.d.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        accessibilityUtil4.invokeAnnouncementOnce((AccessibilityManager) systemService, getAdapterPosition(), textView.getText().toString());
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }

    public static final void a(ChatEndedMessageViewHolder chatEndedMessageViewHolder, View view) {
        Intrinsics.checkNotNullParameter(chatEndedMessageViewHolder, "this$0");
        chatEndedMessageViewHolder.a(true, false);
        ChatAdapter.ChatItemClickListener e = chatEndedMessageViewHolder.a.getE();
        if (e != null) {
            e.g(chatEndedMessageViewHolder.getAdapterPosition());
        }
    }

    public final void a(boolean z, boolean z2) {
        MaterialButton materialButton = this.h;
        if (materialButton != null) {
            materialButton.setEnabled((z2 || z) ? false : true);
        }
        UjetProgressBar ujetProgressBar = this.f;
        if (ujetProgressBar != null) {
            ViewExtensionsKt.setVisibility(ujetProgressBar, z, 0, 8);
        }
        if (z2) {
            CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
            ImageView imageView = this.g;
            if (imageView != null) {
                ViewExtensionsKt.setVisibility(imageView, true, 0, 8);
            }
            BuildersKt.launch$default(coroutineScopeMainScope, (CoroutineContext) null, (CoroutineStart) null, new ChatEndedMessageViewHolder$updateDownloadInlineButtonUI$1(this, null), 3, (Object) null);
        }
    }
}
