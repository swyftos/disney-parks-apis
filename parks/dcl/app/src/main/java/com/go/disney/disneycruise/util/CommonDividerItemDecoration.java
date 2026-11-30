package com.go.disney.disneycruise.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.braze.models.inappmessage.InAppMessageBase;
import com.go.disney.disneycruise.R$drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: CommonDividerItemDecoration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/util/CommonDividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isLastItemDivider", "(Landroid/content/Context;Z)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", Message.Thread.PARENT_ATTRIBUTE_NAME, "", "drawHorizontalDivider", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "drawVerticalDivider", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/graphics/drawable/Drawable;", "divider", "Landroid/graphics/drawable/Drawable;", "", "extraPaddingLeftOrTop", "I", "extraPaddingRightOrBottom", InAppMessageBase.ORIENTATION, "isDividerForLastItem", "Z", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonDividerItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonDividerItemDecoration.kt\ncom/go/disney/disneycruise/util/CommonDividerItemDecoration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public final class CommonDividerItemDecoration extends RecyclerView.ItemDecoration {
    private Drawable divider;
    private int extraPaddingLeftOrTop;
    private int extraPaddingRightOrBottom;
    private boolean isDividerForLastItem;
    private int orientation;
    public static final int $stable = 8;

    public CommonDividerItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.divider = ContextCompat.getDrawable(context, R$drawable.common_divider_item_decoration);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonDividerItemDecoration(Context context, boolean z) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isDividerForLastItem = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int i = this.orientation;
        if (i == 0) {
            drawHorizontalDivider(c, parent);
        } else {
            if (i != 1) {
                return;
            }
            drawVerticalDivider(c, parent);
        }
    }

    private final void drawHorizontalDivider(Canvas c, RecyclerView parent) {
        RecyclerView.Adapter adapter;
        int paddingLeft = parent.getPaddingLeft() + this.extraPaddingLeftOrTop;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.extraPaddingRightOrBottom;
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            int bottom = childAt.getBottom() + childAt.getLayoutParams().height;
            Drawable drawable = this.divider;
            Integer numValueOf = drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight() + bottom) : null;
            if (numValueOf != null) {
                Drawable drawable2 = this.divider;
                if (drawable2 != null) {
                    drawable2.setBounds(paddingLeft, bottom, width, numValueOf.intValue());
                }
                if (this.isDividerForLastItem && (adapter = parent.getAdapter()) != null) {
                    if (parent.getChildAdapterPosition(childAt) == adapter.getItemCount() - 1 && parent.getBottom() < numValueOf.intValue()) {
                        parent.setPadding(parent.getPaddingLeft(), parent.getPaddingTop(), parent.getPaddingRight(), numValueOf.intValue() - parent.getBottom());
                    }
                }
            }
            Drawable drawable3 = this.divider;
            if (drawable3 != null) {
                drawable3.draw(c);
            }
        }
    }

    private final void drawVerticalDivider(Canvas c, RecyclerView parent) {
        int paddingTop = parent.getPaddingTop() + this.extraPaddingLeftOrTop;
        int height = (parent.getHeight() - parent.getPaddingBottom()) - this.extraPaddingRightOrBottom;
        int childCount = parent.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = parent.getChildAt(i);
            i++;
            View childAt2 = parent.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int right = ((childAt.getRight() + childAt2.getLeft()) / 2) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).rightMargin;
            Drawable drawable = this.divider;
            Integer numValueOf = drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight() + right) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                Drawable drawable2 = this.divider;
                if (drawable2 != null) {
                    drawable2.setBounds(right, paddingTop, iIntValue, height);
                }
            }
            Drawable drawable3 = this.divider;
            if (drawable3 != null) {
                drawable3.draw(c);
            }
        }
    }
}
