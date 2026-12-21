package D9;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$dimen;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.R0;

/* JADX INFO: compiled from: RouteStepDividerDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"LD9/x;", "Landroidx/recyclerview/widget/i;", "Landroid/content/Context;", "context", "", "orientation", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "adapter", "<init>", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "Lza/G;", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "e", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "f", "Landroid/graphics/Rect;", "bounds", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x extends androidx.recyclerview.widget.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e adapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Rect bounds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, int i10, jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e adapter) {
        super(context, i10);
        C4448t.f(context, "context");
        C4448t.f(adapter, "adapter");
        this.adapter = adapter;
        this.bounds = new Rect();
    }

    @Override // androidx.recyclerview.widget.i, androidx.recyclerview.widget.RecyclerView.o
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        C4448t.f(outRect, "outRect");
        C4448t.f(view, "view");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int iR0 = parent.r0(view);
        if (iR0 == -1 || iR0 >= this.adapter.getGlobalSize() - 1) {
            outRect.setEmpty();
            return;
        }
        if (h() == null) {
            outRect.setEmpty();
        } else if (!this.adapter.t(iR0) || !this.adapter.t(iR0 + 1)) {
            outRect.setEmpty();
        } else {
            Drawable drawableH = h();
            outRect.set(0, 0, 0, drawableH != null ? drawableH.getIntrinsicHeight() : 0);
        }
    }

    @Override // androidx.recyclerview.widget.i, androidx.recyclerview.widget.RecyclerView.o
    public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.B state) {
        int width;
        int paddingLeft;
        C4448t.f(c10, "c");
        C4448t.f(parent, "parent");
        C4448t.f(state, "state");
        if (parent.getLayoutManager() == null || h() == null) {
            return;
        }
        c10.save();
        if (parent.getClipToPadding()) {
            paddingLeft = parent.getPaddingLeft();
            width = parent.getWidth() - parent.getPaddingRight();
            c10.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
        } else {
            width = parent.getWidth();
            paddingLeft = 0;
        }
        int i10 = R$dimen.size_16_dp;
        Context context = parent.getContext();
        C4448t.e(context, "getContext(...)");
        int iC = R0.c(i10, context);
        int childCount = parent.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            int iR0 = parent.r0(childAt);
            if (iR0 != -1 && iR0 < this.adapter.getGlobalSize() - 1 && this.adapter.t(iR0) && this.adapter.t(iR0 + 1)) {
                parent.v0(childAt, this.bounds);
                int iRound = this.bounds.bottom + Math.round(childAt.getTranslationY());
                Drawable drawableH = h();
                int intrinsicHeight = iRound - (drawableH != null ? drawableH.getIntrinsicHeight() : 0);
                Drawable drawableH2 = h();
                if (drawableH2 != null) {
                    drawableH2.setBounds(paddingLeft + iC, intrinsicHeight, width - iC, iRound);
                }
                Drawable drawableH3 = h();
                if (drawableH3 != null) {
                    drawableH3.draw(c10);
                }
            }
        }
        c10.restore();
    }
}
