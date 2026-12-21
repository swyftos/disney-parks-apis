package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ConsumerMessageStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/EndUserChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EndUserChatMessageViewHolder extends ChatMessageViewHolder {
    /* JADX WARN: Illegal instructions before constructor call */
    public EndUserChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(chatAdapterInteractor, applicationContext, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, R.layout.ujet_view_chat_message_end_user));
    }

    public final void a(EndUserChatMessage endUserChatMessage, boolean z, boolean z2) {
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(endUserChatMessage, "message");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view, z);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        ConsumerMessageStyle consumerMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getConsumerMessageBubbles();
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.main_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.main_container)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        linearLayout.setPaddingRelative((int) this.e.dpToPx(18.0f), 0, (int) this.e.dpToPx(18.0f), (int) this.e.dpToPx(12.0f));
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.chat_contents_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.….chat_contents_container)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById2;
        MarkdownTextView markdownTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.message);
        Intrinsics.checkNotNullExpressionValue(markdownTextViewFindViewById, "itemView.findViewById(R.id.message)");
        MarkdownTextView markdownTextView = markdownTextViewFindViewById;
        Drawable drawable = ContextCompat.getDrawable(this.d, R.drawable.ujet_chat_message_background_end_user);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) this.e.dpToPx(55.0f));
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        boolean zApplyDefaultStyle = styleUtil.applyDefaultStyle(this.d, this.e, linearLayout2, consumerMessageBubbles != null ? consumerMessageBubbles.getBackgroundColor() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null, drawable, this.e.getChatEndUserMessageTopBubbleColor(), layoutParams);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleLocalChatText(this.e, markdownTextView);
        ujetViewStyler.styleLocalChatLinkText(this.e, markdownTextView);
        List list = MarkdownUtil.a;
        MarkdownUtil.a(this.d, markdownTextView, endUserChatMessage.getMessage(), null, false, 120);
        styleUtil.updateFontStyle(this.d, (TextView) markdownTextView, consumerMessageBubbles != null ? consumerMessageBubbles.getFont() : null, this.e);
        styleUtil.updateBackgroundStyle((TextView) markdownTextView, consumerMessageBubbles != null ? consumerMessageBubbles.getBackgroundColor() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null);
        if (!zApplyDefaultStyle) {
            Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(this.d, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null);
            int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
            markdownTextView.setPaddingRelative(markdownTextView.getPaddingStart() + iIntValue, markdownTextView.getPaddingTop() + iIntValue, markdownTextView.getPaddingEnd() + iIntValue, markdownTextView.getPaddingBottom() + iIntValue);
        }
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, endUserChatMessage, z2);
        View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.btn_send_failed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.btn_send_failed)");
        View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.resend_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.resend_message)");
        a(endUserChatMessage, (ImageButton) viewFindViewById3, (TextView) viewFindViewById4);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = this.d.getString(R.string.ujet_chat_mobile_user);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.ujet_chat_mobile_user)");
        View viewFindViewById5 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.id.timestamp)");
        accessibilityUtil.addChatUserRole(string, linearLayout, (976 & 4) != 0 ? null : markdownTextView, (TextView) viewFindViewById5, (976 & 16) != 0 ? null : (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.resend_message), (976 & 32) != 0 ? "" : null, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : false, (976 & 2048) != 0 ? false : false, getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
