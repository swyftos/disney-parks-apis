package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/HeaderFooterMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HeaderFooterMessageViewHolder extends BaseChatMessageViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderFooterMessageViewHolder(ChatAdapterInteractor adapter, ViewGroup parent, FragmentActivity context) {
        super(adapter, BaseChatMessageViewHolder.Companion.a((Context) context, parent, R.layout.header_footer_message_view_holder));
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RelativeLayout relativeLayout = (RelativeLayout) this.itemView.findViewById(R.id.root_view);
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
