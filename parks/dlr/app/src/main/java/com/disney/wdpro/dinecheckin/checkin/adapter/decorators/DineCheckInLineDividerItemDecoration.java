package com.disney.wdpro.dinecheckin.checkin.adapter.decorators;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\"\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/adapter/decorators/DineCheckInLineDividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/graphics/drawable/Drawable;", "divider", "", "paddingStart", "paddingEnd", "", "Ljava/lang/Class;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "viewHoldersToExclude", "<init>", "(Landroid/graphics/drawable/Drawable;IILjava/util/Set;)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Landroid/graphics/drawable/Drawable;", "I", "Ljava/util/Set;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineCheckInLineDividerItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineCheckInLineDividerItemDecoration.kt\ncom/disney/wdpro/dinecheckin/checkin/adapter/decorators/DineCheckInLineDividerItemDecoration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n295#2,2:47\n*S KotlinDebug\n*F\n+ 1 DineCheckInLineDividerItemDecoration.kt\ncom/disney/wdpro/dinecheckin/checkin/adapter/decorators/DineCheckInLineDividerItemDecoration\n*L\n29#1:47,2\n*E\n"})
public final class DineCheckInLineDividerItemDecoration extends RecyclerView.p {
    public static final float ROUND_UP_VALUE = 0.5f;

    @NotNull
    private final Drawable divider;
    private final int paddingEnd;
    private final int paddingStart;

    @NotNull
    private final Set<Class<? extends RecyclerView.g0>> viewHoldersToExclude;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public DineCheckInLineDividerItemDecoration(@NotNull Drawable drawable, int i, int i2, @NotNull Set<? extends Class<? extends RecyclerView.g0>> set) {
        Intrinsics.checkNotNullParameter(drawable, "divider");
        Intrinsics.checkNotNullParameter(set, "viewHoldersToExclude");
        this.divider = drawable;
        this.paddingStart = i;
        this.paddingEnd = i2;
        this.viewHoldersToExclude = set;
    }

    public void onDrawOver(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Object next;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int paddingLeft = parent.getPaddingLeft() + this.paddingStart;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.paddingEnd;
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            RecyclerView.g0 childViewHolder = parent.getChildViewHolder(childAt);
            Iterator<T> it = this.viewHoldersToExclude.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((Class) next).isInstance(childViewHolder));
            if (next == null) {
                RecyclerView.r layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + Math.round(childAt.getTranslationY());
                int intrinsicHeight = this.divider.getIntrinsicHeight() + bottom;
                this.divider.setAlpha((int) (((double) childAt.getAlpha()) * 255.0d));
                this.divider.setBounds(paddingLeft, bottom, width, intrinsicHeight);
                this.divider.draw(c);
            }
        }
    }

    public /* synthetic */ DineCheckInLineDividerItemDecoration(Drawable drawable, int i, int i2, Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, i, i2, (i3 & 8) != 0 ? SetsKt.emptySet() : set);
    }
}
