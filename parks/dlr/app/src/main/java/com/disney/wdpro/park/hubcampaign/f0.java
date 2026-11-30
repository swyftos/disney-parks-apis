package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.support.dashboard.CardAdapter;
import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R.\u0010,\u001a\u0004\u0018\u00010\u00112\b\u0010+\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/f0;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/support/dashboard/CardItem;", "cardItem", "Landroid/graphics/Canvas;", "c", "Landroid/view/View;", "vw", "", "e", "(Lcom/disney/wdpro/support/dashboard/CardItem;Landroid/graphics/Canvas;Landroid/view/View;)V", "", "withGrout", "", "d", "(Z)I", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", PaymentsConstants.CARDHOLDER_STATE, "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "verticalMargin", "I", "", "blurRadius", "F", "Landroid/graphics/Paint;", "shadowPaint", "Landroid/graphics/Paint;", "Landroid/graphics/drawable/GradientDrawable;", "topShadowDrawable", "Landroid/graphics/drawable/GradientDrawable;", "bottomShadowDrawable", "value", "shadowColor", "Ljava/lang/Integer;", "getShadowColor", "()Ljava/lang/Integer;", "setShadowColor", "(Ljava/lang/Integer;)V", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubItemDecoration.kt\ncom/disney/wdpro/park/hubcampaign/HubItemDecoration\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,129:1\n55#2,4:130\n*S KotlinDebug\n*F\n+ 1 HubItemDecoration.kt\ncom/disney/wdpro/park/hubcampaign/HubItemDecoration\n*L\n73#1:130,4\n*E\n"})
public final class f0 extends RecyclerView.p {
    private static final int SHADOW_OPACITY = 51;
    private static final int ZERO_OPACITY = 0;
    private final float blurRadius;

    @NotNull
    private final GradientDrawable bottomShadowDrawable;

    @Nullable
    private Integer shadowColor;

    @NotNull
    private final Paint shadowPaint;

    @NotNull
    private final GradientDrawable topShadowDrawable;
    private final int verticalMargin;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function3<CardItem, Canvas, View, Unit> {
        b(Object obj) {
            super(3, obj, f0.class, "drawShadowForAndroidPieOnwards", "drawShadowForAndroidPieOnwards(Lcom/disney/wdpro/support/dashboard/CardItem;Landroid/graphics/Canvas;Landroid/view/View;)V", 0);
        }

        public final void a(CardItem cardItem, Canvas canvas, View view) {
            Intrinsics.checkNotNullParameter(cardItem, "p0");
            Intrinsics.checkNotNullParameter(canvas, "p1");
            Intrinsics.checkNotNullParameter(view, "p2");
            ((f0) ((CallableReference) this).receiver).e(cardItem, canvas, view);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((CardItem) obj, (Canvas) obj2, (View) obj3);
            return Unit.INSTANCE;
        }
    }

    public f0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.verticalMargin = context.getResources().getDimensionPixelSize(u6.hub_item_vertical_margin);
        this.blurRadius = context.getResources().getDimension(u6.hub_item_blur_radius);
        this.shadowPaint = new Paint(0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        this.topShadowDrawable = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        this.bottomShadowDrawable = gradientDrawable2;
    }

    private final int d(boolean withGrout) {
        if (withGrout) {
            return this.verticalMargin;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(CardItem cardItem, final Canvas c, View vw) {
        Function2 function2 = new Function2() { // from class: com.disney.wdpro.park.hubcampaign.d0
            public final Object invoke(Object obj, Object obj2) {
                return f0.f(this.a, (Canvas) obj, (View) obj2);
            }
        };
        Function2 function3 = new Function2() { // from class: com.disney.wdpro.park.hubcampaign.e0
            public final Object invoke(Object obj, Object obj2) {
                return f0.g(c, this, (Canvas) obj, (View) obj2);
            }
        };
        Boolean topGrout = cardItem.getTopGrout();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(topGrout, bool)) {
            function2.invoke(c, vw);
        }
        if (Intrinsics.areEqual(cardItem.getBottomGrout(), bool)) {
            function3.invoke(c, vw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(f0 f0Var, Canvas canvas, View view) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(view, "view");
        canvas.save();
        canvas.clipOutRect(new Rect(view.getLeft(), view.getTop(), view.getRight(), canvas.getHeight()));
        canvas.drawRect(new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()), f0Var.shadowPaint);
        canvas.restore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Canvas canvas, f0 f0Var, Canvas canvas2, View view) {
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(view, "view");
        canvas2.save();
        canvas.clipOutRect(new Rect(view.getLeft(), 0, view.getRight(), view.getBottom()));
        canvas.drawRect(new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()), f0Var.shadowPaint);
        canvas2.restore();
        return Unit.INSTANCE;
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, PaymentsConstants.CARDHOLDER_STATE);
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition != -1) {
            CardAdapter adapter = parent.getAdapter();
            CardAdapter cardAdapter = adapter instanceof CardAdapter ? adapter : null;
            if (cardAdapter != null) {
                CardItem cardItem = cardAdapter.getCardViewItem(childAdapterPosition).getCardItem();
                Boolean topGrout = cardItem.getTopGrout();
                Boolean bool = Boolean.TRUE;
                outRect.top = d(Intrinsics.areEqual(topGrout, bool));
                outRect.bottom = d(Intrinsics.areEqual(cardItem.getBottomGrout(), bool));
            }
        }
    }

    public void onDraw(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, PaymentsConstants.CARDHOLDER_STATE);
        super.onDraw(c, parent, state);
        b bVar = new b(this);
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1) {
                CardAdapter adapter = parent.getAdapter();
                CardAdapter cardAdapter = adapter instanceof CardAdapter ? adapter : null;
                if (cardAdapter != null) {
                    bVar.invoke(cardAdapter.getCardViewItem(childAdapterPosition).getCardItem(), c, childAt);
                }
            }
        }
    }

    public final void setShadowColor(@Nullable Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            this.shadowPaint.setShadowLayer(this.blurRadius, ActionSheetAnimator.FINAL_POSITION_ZERO, ActionSheetAnimator.FINAL_POSITION_ZERO, m4.d.l(num.intValue(), SHADOW_OPACITY));
            int iL = m4.d.l(iIntValue, 25);
            int iL2 = m4.d.l(iIntValue, 0);
            this.topShadowDrawable.setColors(new int[]{iL, iL2});
            this.bottomShadowDrawable.setColors(new int[]{iL, iL2});
        }
        this.shadowColor = num;
    }
}
