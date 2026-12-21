package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/HumanAgentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HumanAgentChatMessageViewHolder extends ChatMessageViewHolder {
    /* JADX WARN: Illegal instructions before constructor call */
    public HumanAgentChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(chatAdapterInteractor, applicationContext, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, R.layout.ujet_view_chat_message_human_agent));
    }

    public final void a(HumanAgentChatMessage humanAgentChatMessage, boolean z, boolean z2, boolean z3, boolean z4) {
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(humanAgentChatMessage, "message");
        MarkdownTextView markdownTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.message);
        Intrinsics.checkNotNullExpressionValue(markdownTextViewFindViewById, "itemView.findViewById(R.id.message)");
        MarkdownTextView markdownTextView = markdownTextViewFindViewById;
        UjetStylesOptions ujetStylesOptions = this.b.v;
        AgentMessageStyle agentMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getAgentMessageBubbles();
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        if (!styleUtil.isBackgroundStyleAvailable(this.d, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null)) {
            markdownTextView.setBackground(ContextCompat.getDrawable(this.d, R.drawable.ujet_chat_message_background_agent));
            Drawable background = markdownTextView.getBackground();
            Intrinsics.checkNotNullExpressionValue(background, "messageTextView.background");
            int chatHumanAgentMessageBubbleColor = this.e.getChatHumanAgentMessageBubbleColor();
            BlendModeCompat blendModeCompat = BlendModeCompat.SRC_IN;
            Intrinsics.checkNotNullParameter(background, "<this>");
            Intrinsics.checkNotNullParameter(blendModeCompat, "blendMode");
            background.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(chatHumanAgentMessageBubbleColor, blendModeCompat));
            String cornerRadius = agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null;
            Drawable background2 = markdownTextView.getBackground();
            styleUtil.applyCornerRadiusToDefaultStyle(cornerRadius, background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null);
        }
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleRemoteChatText(this.e, markdownTextView);
        TextView textView = markdownTextView;
        UjetViewStyler.styleRemoteChatLinkText$default(ujetViewStyler, this.e, textView, false, 4, null);
        if (z4) {
            List list = MarkdownUtil.a;
            MarkdownUtil.a(this.d, textView, humanAgentChatMessage.getMessage(), null, false, 120);
            textView = textView;
        } else {
            textView.setText(humanAgentChatMessage.getMessage());
        }
        styleUtil.updateFontStyle(this.d, textView, agentMessageBubbles != null ? agentMessageBubbles.getFont() : null, this.e);
        styleUtil.updateBackgroundStyle(textView, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null);
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view, humanAgentChatMessage, z3);
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, humanAgentChatMessage, z, z2);
        Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(this.d, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null);
        int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
        textView.setPaddingRelative(textView.getPaddingStart() + iIntValue, textView.getPaddingTop() + iIntValue, textView.getPaddingEnd() + iIntValue, textView.getPaddingBottom() + iIntValue);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = this.d.getString(R.string.ujet_chat_human_agent);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.ujet_chat_human_agent)");
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.main_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.main_container)");
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.timestamp)");
        accessibilityUtil.addChatUserRole(string, viewFindViewById, (976 & 4) != 0 ? null : textView, (TextView) viewFindViewById2, (976 & 16) != 0 ? null : null, (976 & 32) != 0 ? "" : null, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : false, (976 & 2048) != 0 ? false : false, getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
