package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/HeaderFooterMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HeaderFooterMessageViewHolder extends BaseChatMessageViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderFooterMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        super(chatAdapterInteractor, BaseChatMessageViewHolder.Companion.a((Context) fragmentActivity, viewGroup, R.layout.header_footer_message_view_holder));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RelativeLayout relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.root_view);
        relativeLayout.removeAllViews();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        view.setLayoutParams(layoutParams);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "this");
        accessibilityUtil.updateAccessibilityAction(relativeLayout, true, null);
        relativeLayout.addView(view);
    }
}
