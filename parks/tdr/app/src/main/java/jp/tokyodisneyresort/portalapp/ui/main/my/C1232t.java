package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InsideDividerItemDecorator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/t;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/graphics/drawable/Drawable;", "divider", "", "orientation", "<init>", "(Landroid/graphics/drawable/Drawable;I)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Lza/G;", "g", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "f", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "a", "Landroid/graphics/drawable/Drawable;", "b", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1232t extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Drawable divider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int orientation;

    public C1232t(Drawable drawable, int i) {
        this.divider = drawable;
        this.orientation = i;
    }

    private final void f(Canvas canvas, RecyclerView parent) {
        int height;
        int paddingTop;
        canvas.save();
        int height2 = parent.getHeight();
        if (parent.getClipToPadding()) {
            paddingTop = parent.getPaddingTop();
            height = parent.getHeight() - parent.getPaddingBottom();
            canvas.clipRect(parent.getPaddingLeft(), paddingTop, parent.getWidth() - parent.getPaddingRight(), height);
        } else {
            height = height2;
            paddingTop = 0;
        }
        int childCount = parent.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            RecyclerView.p layoutManager = parent.getLayoutManager();
            int iE0 = (layoutManager != null ? layoutManager.e0(childAt) : 0) + Ma.a.a(childAt.getTranslationX());
            Drawable drawable = this.divider;
            int intrinsicWidth = iE0 - (drawable != null ? drawable.getIntrinsicWidth() : 0);
            Drawable drawable2 = this.divider;
            if (drawable2 != null) {
                drawable2.setBounds(intrinsicWidth, paddingTop, iE0, height);
            }
            Drawable drawable3 = this.divider;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
        }
        canvas.restore();
    }

    private final void g(Canvas canvas, RecyclerView parent) {
        int width;
        int paddingLeft;
        canvas.save();
        int width2 = parent.getWidth();
        if (parent.getClipToPadding()) {
            paddingLeft = parent.getPaddingLeft();
            width = parent.getWidth() - parent.getPaddingRight();
            canvas.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
        } else {
            width = width2;
            paddingLeft = 0;
        }
        int childCount = parent.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            RecyclerView.p layoutManager = parent.getLayoutManager();
            int iZ = (layoutManager != null ? layoutManager.Z(childAt) : 0) + Ma.a.a(childAt.getTranslationY());
            Drawable drawable = this.divider;
            int intrinsicHeight = iZ - (drawable != null ? drawable.getIntrinsicHeight() : 0);
            Drawable drawable2 = this.divider;
            if (drawable2 != null) {
                drawable2.setBounds(paddingLeft, intrinsicHeight, width, iZ);
            }
            Drawable drawable3 = this.divider;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        C1346t.f(outRect, "outRect");
        C1346t.f(view, "view");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        if (this.divider == null) {
            outRect.setEmpty();
            return;
        }
        RecyclerView.q layoutParams = view.getLayoutParams();
        C1346t.d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        if (layoutParams.a() == state.b() - 1) {
            outRect.setEmpty();
        } else if (this.orientation == 1) {
            outRect.set(0, 0, 0, this.divider.getIntrinsicHeight());
        } else {
            outRect.set(0, 0, this.divider.getIntrinsicWidth(), 0);
        }
    }

    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.B state) {
        C1346t.f(canvas, "canvas");
        C1346t.f(parent, "parent");
        C1346t.f(state, "state");
        if (parent.getLayoutManager() == null || this.divider == null) {
            return;
        }
        if (this.orientation == 1) {
            g(canvas, parent);
        } else {
            f(canvas, parent);
        }
    }
}
