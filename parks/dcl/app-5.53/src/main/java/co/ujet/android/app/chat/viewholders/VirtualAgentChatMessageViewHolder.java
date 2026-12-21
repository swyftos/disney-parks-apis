package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapter;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.clean.entity.common.Quadruple;
import co.ujet.android.common.util.CustomizableLinkUtil;
import co.ujet.android.commons.domain.chat.message.QuickReplyButton;
import co.ujet.android.commons.domain.chat.message.QuickReplyLinkButton;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyButtonsChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyListChatMessage;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/VirtualAgentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVirtualAgentChatMessageViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualAgentChatMessageViewHolder.kt\nco/ujet/android/app/chat/viewholders/VirtualAgentChatMessageViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,288:1\n1872#2,3:289\n*S KotlinDebug\n*F\n+ 1 VirtualAgentChatMessageViewHolder.kt\nco/ujet/android/app/chat/viewholders/VirtualAgentChatMessageViewHolder\n*L\n180#1:289,3\n*E\n"})
public final class VirtualAgentChatMessageViewHolder extends ChatMessageViewHolder {
    public final Activity f;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UjetStylesOptions.Companion.QuickReplyButtonsStyle.values().length];
            try {
                iArr[UjetStylesOptions.Companion.QuickReplyButtonsStyle.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VirtualAgentChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        UjetStylesOptions customStylesOptions = ujetStyle.getCustomStylesOptions();
        UjetStylesOptions.Companion.QuickReplyButtonsStyle chatQuickReplyButtonsStyle = customStylesOptions != null ? customStylesOptions.getChatQuickReplyButtonsStyle() : null;
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, (chatQuickReplyButtonsStyle == null ? -1 : WhenMappings.a[chatQuickReplyButtonsStyle.ordinal()]) == 1 ? R.layout.ujet_view_chat_message_virtual_agent_individual_pills : R.layout.ujet_view_chat_message_virtual_agent_grouped_pills));
        this.f = fragmentActivity;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    public final void a(VirtualAgentChatMessage virtualAgentChatMessage, boolean z, boolean z2, boolean z3, boolean z4) {
        BorderStyle border;
        BorderStyle border2;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(virtualAgentChatMessage, "message");
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.timestamp)");
        TextView textView = (TextView) viewFindViewById;
        MarkdownTextView markdownTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.message);
        Intrinsics.checkNotNullExpressionValue(markdownTextViewFindViewById, "itemView.findViewById(R.id.message)");
        MarkdownTextView markdownTextView = markdownTextViewFindViewById;
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleRemoteChatText(this.e, markdownTextView);
        TextView textView2 = markdownTextView;
        UjetViewStyler.styleRemoteChatLinkText$default(ujetViewStyler, this.e, textView2, false, 4, null);
        if (z4) {
            List list = MarkdownUtil.a;
            MarkdownUtil.a(this.d, textView2, virtualAgentChatMessage.getMessage(), null, false, 120);
            textView2 = textView2;
        } else {
            String message = virtualAgentChatMessage.getMessage();
            if (CustomizableLinkUtil.Companion.b(message) || Patterns.WEB_URL.matcher(message).find()) {
                List list2 = MarkdownUtil.a;
                MarkdownUtil.a(this.d, textView2, virtualAgentChatMessage.getMessage(), null, false, 120);
                textView2 = textView2;
            } else {
                textView2.setText(virtualAgentChatMessage.getMessage());
            }
        }
        textView2.setVisibility(0);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        AgentMessageStyle agentMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getAgentMessageBubbles();
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        if (!styleUtil.isBackgroundStyleAvailable(this.d, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null)) {
            textView2.setBackground(ContextCompat.getDrawable(this.d, R.drawable.ujet_chat_message_background_virtual_agent));
            Drawable background = textView2.getBackground();
            Intrinsics.checkNotNullExpressionValue(background, "messageTextView.background");
            int chatVirtualAgentMessageBubbleBorderColor = this.e.getChatVirtualAgentMessageBubbleBorderColor();
            BlendModeCompat blendModeCompat = BlendModeCompat.SRC_IN;
            Intrinsics.checkNotNullParameter(background, "<this>");
            Intrinsics.checkNotNullParameter(blendModeCompat, "blendMode");
            background.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(chatVirtualAgentMessageBubbleBorderColor, blendModeCompat));
            String cornerRadius = agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null;
            Drawable background2 = textView2.getBackground();
            styleUtil.applyCornerRadiusToDefaultStyle(cornerRadius, background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null);
            Context context = this.d;
            String color = (agentMessageBubbles == null || (border2 = agentMessageBubbles.getBorder()) == null) ? null : border2.getColor();
            Integer width = (agentMessageBubbles == null || (border = agentMessageBubbles.getBorder()) == null) ? null : border.getWidth();
            int chatVirtualAgentMessageBubbleBorderColor2 = this.e.getChatVirtualAgentMessageBubbleBorderColor();
            Drawable background3 = textView2.getBackground();
            styleUtil.applyBorderWidthToDefaultStyle(context, color, width, chatVirtualAgentMessageBubbleBorderColor2, background3 instanceof GradientDrawable ? (GradientDrawable) background3 : null);
        }
        styleUtil.updateFontStyle(this.d, textView2, agentMessageBubbles != null ? agentMessageBubbles.getFont() : null, this.e);
        styleUtil.updateBackgroundStyle(textView2, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null);
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view, virtualAgentChatMessage, z3);
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, virtualAgentChatMessage, z, z2);
        LinearLayout linearLayout = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.quick_reply_list_view);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "mainContainer");
        linearLayout.removeAllViews();
        linearLayout.setVisibility(8);
        if (virtualAgentChatMessage instanceof VirtualAgentQuickReplyListChatMessage) {
            a((VirtualAgentQuickReplyListChatMessage) virtualAgentChatMessage, linearLayout);
            if (virtualAgentChatMessage.getMessage().length() == 0) {
                ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.agent_avatar_background).setVisibility(8);
                textView.setVisibility(8);
                ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.agent_name).setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (virtualAgentChatMessage instanceof VirtualAgentQuickReplyButtonsChatMessage) {
            if (virtualAgentChatMessage.getMessage().length() == 0) {
                textView2.setVisibility(8);
                textView.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView.setVisibility(0);
            }
        }
        Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(this.d, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null);
        int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
        textView2.setPaddingRelative(textView2.getPaddingStart() + iIntValue, textView2.getPaddingTop() + iIntValue, textView2.getPaddingEnd() + iIntValue, textView2.getPaddingBottom() + iIntValue);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = this.d.getString(R.string.ujet_chat_virtual_agent);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri….ujet_chat_virtual_agent)");
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.main_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.main_container)");
        accessibilityUtil.addChatUserRole(string, viewFindViewById2, (976 & 4) != 0 ? null : textView2, textView, (976 & 16) != 0 ? null : null, (976 & 32) != 0 ? "" : null, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : false, (976 & 2048) != 0 ? false : false, getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }

    public final int b(int i) {
        Context applicationContext = this.f.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        return (int) DesignUtil.dpToPx(applicationContext, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(final VirtualAgentQuickReplyListChatMessage virtualAgentQuickReplyListChatMessage, LinearLayout linearLayout) {
        Quadruple quadruple;
        ?? r5 = 0;
        if (!virtualAgentQuickReplyListChatMessage.getQuickReplyButtonsVisible()) {
            linearLayout.removeAllViews();
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.removeAllViews();
        linearLayout.setVisibility(!virtualAgentQuickReplyListChatMessage.getQuickReplyButtons().isEmpty() ? 0 : 8);
        UjetStylesOptions customStylesOptions = this.e.getCustomStylesOptions();
        AttributeSet attributeSet = null;
        MaterialButtonToggleGroup materialButtonToggleGroup = (customStylesOptions != null ? customStylesOptions.getChatQuickReplyButtonsStyle() : null) == UjetStylesOptions.Companion.QuickReplyButtonsStyle.INDIVIDUAL ? null : new MaterialButtonToggleGroup(this.f, (AttributeSet) null, R.style.Theme_UjetButton_GroupedQuickReplyListButton);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.setLayoutParams(layoutParams);
        }
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.setOrientation(1);
        }
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.setSingleSelection(true);
        }
        int i = 0;
        for (Object obj : virtualAgentQuickReplyListChatMessage.getQuickReplyButtons()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final QuickReplyButton quickReplyButton = (QuickReplyButton) obj;
            UjetStylesOptions customStylesOptions2 = this.e.getCustomStylesOptions();
            Object chatQuickReplyButtonsStyle = customStylesOptions2 != null ? customStylesOptions2.getChatQuickReplyButtonsStyle() : attributeSet;
            Object obj2 = UjetStylesOptions.Companion.QuickReplyButtonsStyle.INDIVIDUAL;
            MaterialButton materialButton = new MaterialButton(this.f, attributeSet, chatQuickReplyButtonsStyle == obj2 ? R.style.UjetButton_IndividualQuickReplyListButton : R.style.Theme_UjetButton_GroupedQuickReplyListButton);
            materialButton.setVisibility(r5);
            UjetStylesOptions customStylesOptions3 = this.e.getCustomStylesOptions();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((customStylesOptions3 != null ? customStylesOptions3.getChatQuickReplyButtonsStyle() : attributeSet) == obj2 ? -2 : -1, -2);
            UjetStylesOptions customStylesOptions4 = this.e.getCustomStylesOptions();
            if ((customStylesOptions4 != null ? customStylesOptions4.getChatQuickReplyButtonsStyle() : null) == obj2) {
                layoutParams2.setMarginStart(b(10));
            }
            materialButton.setLayoutParams(layoutParams2);
            materialButton.setText(quickReplyButton.getTitle());
            UjetStylesOptions customStylesOptions5 = this.e.getCustomStylesOptions();
            if ((customStylesOptions5 != null ? customStylesOptions5.getChatQuickReplyButtonsStyle() : null) == obj2) {
                materialButton.setGravity(16);
                quadruple = new Quadruple(4, 16, 4, 16);
            } else {
                materialButton.setGravity(17);
                materialButton.setStrokeWidth(b(2));
                quadruple = new Quadruple(0, 8, 0, 20);
            }
            materialButton.setInsetTop(b(((Number) quadruple.a).intValue()));
            materialButton.setInsetBottom(b(((Number) quadruple.a).intValue()));
            materialButton.setCornerRadius(b(((Number) quadruple.b).intValue()));
            materialButton.setAllCaps((boolean) r5);
            materialButton.setMinHeight(b(52));
            materialButton.setPaddingRelative(b(((Number) quadruple.d).intValue()), b(((Number) quadruple.c).intValue()), b(((Number) quadruple.d).intValue()), b(((Number) quadruple.c).intValue()));
            if (quickReplyButton instanceof QuickReplyLinkButton) {
                materialButton.setPaintFlags(8);
            }
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.VirtualAgentChatMessageViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VirtualAgentChatMessageViewHolder.a(quickReplyButton, this, virtualAgentQuickReplyListChatMessage, view);
                }
            });
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string = this.d.getString(R.string.ujet_chat_activate_text_talkback);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…t_activate_text_talkback)");
            accessibilityUtil.addButtonRoleToToggleButton(materialButton, string);
            UjetStylesOptions customStylesOptions6 = this.e.getCustomStylesOptions();
            if ((customStylesOptions6 != null ? customStylesOptions6.getChatQuickReplyButtonsStyle() : null) == obj2) {
                UjetViewStyler.INSTANCE.styleChatQuickReplyIndividualButton(this.e, i, materialButton);
            } else {
                UjetViewStyler.INSTANCE.stylePrimaryButton(this.e, materialButton);
            }
            UjetStylesOptions customStylesOptions7 = this.e.getCustomStylesOptions();
            if ((customStylesOptions7 != null ? customStylesOptions7.getChatQuickReplyButtonsStyle() : null) == obj2) {
                linearLayout.addView(materialButton);
            } else {
                if (materialButtonToggleGroup != null) {
                    materialButtonToggleGroup.addView(materialButton);
                }
                materialButton.setMaxLines(2);
            }
            i = i2;
            r5 = 0;
            attributeSet = null;
        }
        if (materialButtonToggleGroup != null) {
            linearLayout.addView(materialButtonToggleGroup);
        }
    }

    public static final void a(QuickReplyButton quickReplyButton, VirtualAgentChatMessageViewHolder virtualAgentChatMessageViewHolder, VirtualAgentQuickReplyListChatMessage virtualAgentQuickReplyListChatMessage, View view) {
        Intrinsics.checkNotNullParameter(quickReplyButton, "$inlineButton");
        Intrinsics.checkNotNullParameter(virtualAgentChatMessageViewHolder, "this$0");
        Intrinsics.checkNotNullParameter(virtualAgentQuickReplyListChatMessage, "$message");
        if ((quickReplyButton instanceof QuickReplyLinkButton) && quickReplyButton.getLink() != null) {
            try {
                virtualAgentChatMessageViewHolder.d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(quickReplyButton.getLink())));
            } catch (ActivityNotFoundException e) {
                Logger.INSTANCE.w(e, e.getMessage(), new Object[0]);
            }
        }
        ChatAdapter.ChatItemClickListener e2 = virtualAgentChatMessageViewHolder.a.getE();
        if (e2 != null) {
            e2.a(virtualAgentQuickReplyListChatMessage, quickReplyButton);
        }
    }
}
