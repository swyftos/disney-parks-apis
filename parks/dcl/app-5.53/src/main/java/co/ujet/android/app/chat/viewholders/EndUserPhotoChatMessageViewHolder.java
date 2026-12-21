package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.commons.domain.chat.message.EndUserPhotoChatMessage;
import co.ujet.android.commons.extensions.ImageViewExtensionsKt;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ConsumerMessageStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.StyleUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/EndUserPhotoChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/MediaChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EndUserPhotoChatMessageViewHolder extends MediaChatMessageViewHolder {
    /* JADX WARN: Illegal instructions before constructor call */
    public EndUserPhotoChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a(applicationContext, viewGroup, R.layout.ujet_view_chat_message_photo));
    }

    public final void a(EndUserPhotoChatMessage endUserPhotoChatMessage, boolean z, boolean z2) {
        String cornerRadius;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(endUserPhotoChatMessage, "message");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view, z);
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.chat_contents_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.….chat_contents_container)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        UjetStylesOptions ujetStylesOptions = this.b.v;
        ConsumerMessageStyle consumerMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getConsumerMessageBubbles();
        Drawable drawable = ContextCompat.getDrawable(this.d, R.drawable.ujet_chat_message_background_end_user);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) this.e.dpToPx(55.0f));
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.applyDefaultStyle(this.d, this.e, linearLayout, consumerMessageBubbles != null ? consumerMessageBubbles.getBackgroundColor() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null, drawable, this.e.getChatEndUserMessageTopBubbleColor(), layoutParams);
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.photo_image_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.photo_image_view)");
        ImageView imageView = (ImageView) viewFindViewById2;
        float f = (consumerMessageBubbles == null || (cornerRadius = consumerMessageBubbles.getCornerRadius()) == null) ? 0.0f : Float.parseFloat(cornerRadius);
        ImageViewExtensionsKt.loadOrSetInvisible(imageView, endUserPhotoChatMessage.getThumbnailFilename(), f > 0.0f ? (int) this.e.dpToPx(f) : a(co.ujet.android.ui.R.dimen.ujet_chat_corner_radius));
        styleUtil.updateBackgroundStyle(imageView, consumerMessageBubbles != null ? consumerMessageBubbles.getBackgroundColor() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getCornerRadius() : null, consumerMessageBubbles != null ? consumerMessageBubbles.getBorder() : null);
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, endUserPhotoChatMessage, z2);
        View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.btn_send_failed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.btn_send_failed)");
        View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.resend_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.resend_message)");
        a(endUserPhotoChatMessage, (ImageButton) viewFindViewById3, (TextView) viewFindViewById4);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = this.d.getString(R.string.ujet_chat_mobile_user);
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.resend_message);
        String string2 = this.d.getString(R.string.ujet_chat_type_image);
        int adapterPosition = getAdapterPosition();
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_mobile_user)");
        Intrinsics.checkNotNullExpressionValue(textView, "findViewById(R.id.timestamp)");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_type_image)");
        accessibilityUtil.addChatUserRole(string, imageView, (976 & 4) != 0 ? null : null, textView, (976 & 16) != 0 ? null : textView2, (976 & 32) != 0 ? "" : null, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : string2, (976 & 256) != 0 ? false : true, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : false, (976 & 2048) != 0 ? false : true, adapterPosition);
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
