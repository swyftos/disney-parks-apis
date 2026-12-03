package E9;

import U7.P0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RouteStepDividerDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"LE9/x;", "Landroidx/recyclerview/widget/i;", "Landroid/content/Context;", "context", "", "orientation", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "adapter", "<init>", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "Lza/G;", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "e", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "f", "Landroid/graphics/Rect;", "bounds", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class x extends androidx.recyclerview.widget.i {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e adapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Rect bounds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, int i, jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e adapter) {
        super(context, i);
        C1346t.f(context, "context");
        C1346t.f(adapter, "adapter");
        this.adapter = adapter;
        this.bounds = new Rect();
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        C1346t.f(outRect, "outRect");
        C1346t.f(view, "view");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int iP0 = parent.p0(view);
        if (iP0 == -1 || iP0 >= this.adapter.getItemCount() - 1) {
            outRect.setEmpty();
            return;
        }
        if (h() == null) {
            outRect.setEmpty();
        } else if (!this.adapter.t(iP0) || !this.adapter.t(iP0 + 1)) {
            outRect.setEmpty();
        } else {
            Drawable drawableH = h();
            outRect.set(0, 0, 0, drawableH != null ? drawableH.getIntrinsicHeight() : 0);
        }
    }

    public void onDraw(Canvas c, RecyclerView parent, RecyclerView.B state) {
        int width;
        int paddingLeft;
        C1346t.f(c, "c");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        if (parent.getLayoutManager() == null || h() == null) {
            return;
        }
        c.save();
        if (parent.getClipToPadding()) {
            paddingLeft = parent.getPaddingLeft();
            width = parent.getWidth() - parent.getPaddingRight();
            c.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
        } else {
            width = parent.getWidth();
            paddingLeft = 0;
        }
        int i = R.dimen.size_16_dp;
        Context context = parent.getContext();
        C1346t.e(context, "getContext(...)");
        int iC = P0.c(i, context);
        int childCount = parent.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = parent.getChildAt(i2);
            int iP0 = parent.p0(childAt);
            if (iP0 != -1 && iP0 < this.adapter.getItemCount() - 1 && this.adapter.t(iP0) && this.adapter.t(iP0 + 1)) {
                parent.t0(childAt, this.bounds);
                int iRound = this.bounds.bottom + Math.round(childAt.getTranslationY());
                Drawable drawableH = h();
                int intrinsicHeight = iRound - (drawableH != null ? drawableH.getIntrinsicHeight() : 0);
                Drawable drawableH2 = h();
                if (drawableH2 != null) {
                    drawableH2.setBounds(paddingLeft + iC, intrinsicHeight, width - iC, iRound);
                }
                Drawable drawableH3 = h();
                if (drawableH3 != null) {
                    drawableH3.draw(c);
                }
            }
        }
        c.restore();
    }
}
