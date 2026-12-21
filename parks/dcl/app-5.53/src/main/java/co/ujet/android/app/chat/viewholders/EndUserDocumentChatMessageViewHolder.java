package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.commons.domain.chat.message.EndUserDocumentChatMessage;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ConsumerMessageStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/EndUserDocumentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/DocumentChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EndUserDocumentChatMessageViewHolder extends DocumentChatMessageViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndUserDocumentChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, R.layout.ujet_view_chat_message_end_user_document));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
    }

    public final void a(EndUserDocumentChatMessage endUserDocumentChatMessage, boolean z, boolean z2, boolean z3) {
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(endUserDocumentChatMessage, "message");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view, z2);
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.document_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.document_container)");
        UjetStylesOptions ujetStylesOptions = this.b.v;
        ConsumerMessageStyle consumerMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getConsumerMessageBubbles();
        Drawable drawable = ContextCompat.getDrawable(this.d, R.drawable.ujet_chat_message_background_end_user);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) this.e.dpToPx(55.0f));
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.applyDefaultStyle(this.d, this.e, viewFindViewById, consumerMessageBubbles != null ? consumerMessageBubbles.getBackgroundColor() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null, drawable, this.e.getChatEndUserMessageTopBubbleColor(), layoutParams);
        styleUtil.updateBackgroundStyle(viewFindViewById, consumerMessageBubbles != null ? consumerMessageBubbles.getBackgroundColor() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null);
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.file_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.file_name)");
        TextView textView = (TextView) viewFindViewById2;
        UjetViewStyler.INSTANCE.styleLocalChatText(this.e, textView);
        View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.btn_send_failed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.btn_send_failed)");
        View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.resend_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.resend_message)");
        a(endUserDocumentChatMessage, (ImageButton) viewFindViewById3, (TextView) viewFindViewById4);
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, endUserDocumentChatMessage, (String) null, z, z2, z3, DocumentChatMessageViewHolder$setupDocumentViewCommonAttributes$1.a);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = this.d.getString(R.string.ujet_chat_mobile_user);
        String string2 = this.d.getString(R.string.ujet_chat_type_document);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        TextView textView3 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.resend_message);
        int adapterPosition = getAdapterPosition();
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_mobile_user)");
        Intrinsics.checkNotNullExpressionValue(textView2, "findViewById(R.id.timestamp)");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_type_document)");
        accessibilityUtil.addChatUserRole(string, viewFindViewById, (976 & 4) != 0 ? null : textView, textView2, (976 & 16) != 0 ? null : textView3, (976 & 32) != 0 ? "" : string2, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : true, (976 & 2048) != 0 ? false : true, adapterPosition);
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
