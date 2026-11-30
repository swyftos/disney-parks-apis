package com.disney.wdpro.recommender.ui.join_vq;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J/\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0013R$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueuePtrHeader;", "Landroid/widget/FrameLayout;", "Le80/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "()V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onUIRefreshBegin", "onUIRefreshComplete", "", "isUnderTouch", "", "status", "Lcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;)V", "onUIReset", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "message", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class JoinVirtualQueuePtrHeader extends FrameLayout implements e80.c {
    public static final int $stable = 8;
    private LinearLayout container;
    private VistaRadialLoader loader;
    private TextView message;

    @Nullable
    private RecommenderThemer recommenderThemer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinVirtualQueuePtrHeader(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    private final void initView() {
        VistaRadialLoader vistaRadialLoader = null;
        View viewInflate = View.inflate(getContext(), R.layout.join_virtual_queue_ptr_header, null);
        View viewFindViewById = viewInflate.findViewById(R.id.join_virtual_queue_ptr_header_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.container = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.join_virtual_queue_ptr_loading_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.message = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.join_virtual_queue_ptr_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        VistaRadialLoader vistaRadialLoader2 = (VistaRadialLoader) viewFindViewById3;
        this.loader = vistaRadialLoader2;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        vistaRadialLoader.i(new g("genie_loader.json", new i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), h.SMALL, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderJoinVqPtrLoader", Reflection.getOrCreateKotlinClass(JoinVirtualQueuePtrHeader.class).getSimpleName(), t.c.MA, t.b.PARTIAL, MapsKt.emptyMap()));
        addView(viewInflate);
    }

    @Nullable
    public final RecommenderThemer getRecommenderThemer() {
        return this.recommenderThemer;
    }

    public void onUIPositionChange(@NotNull PtrBaseContainer frame, boolean isUnderTouch, byte status, @NotNull com.disney.wdpro.support.widget.pull_to_refresh.indicator.a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    public void onUIRefreshBegin(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    public void onUIRefreshComplete(@Nullable PtrBaseContainer frame) {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
    }

    public void onUIRefreshPrepare(@Nullable PtrBaseContainer frame) {
        TextView textView = this.message;
        VistaRadialLoader vistaRadialLoader = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
            textView = null;
        }
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        textView.setText(recommenderThemer != null ? recommenderThemer.getString(MerlinStringType.JoinVirtualQueuePTRHeaderMessage) : null);
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        vistaRadialLoader.u();
    }

    public void onUIReset(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
    }

    public final void setRecommenderThemer(@Nullable RecommenderThemer recommenderThemer) {
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinVirtualQueuePtrHeader(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinVirtualQueuePtrHeader(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        initView();
    }
}
