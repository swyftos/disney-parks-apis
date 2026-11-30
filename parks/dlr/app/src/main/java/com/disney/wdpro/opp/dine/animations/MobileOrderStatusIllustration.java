package com.disney.wdpro.opp.dine.animations;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import be.j;
import be.v;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0016\u0010 \u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001c¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbe/j;", "initialComposition", "", "startAnimationLoop", "(Lbe/j;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$Model;", "orderDetailStatusModel", "start", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$Model;)V", "transitionToPreparing", "()V", "Lkotlin/Function0;", "callback", "transitionToReady", "(Lkotlin/jvm/functions/Function0;)V", "hide", "Lcom/disney/wdpro/opp/dine/animations/LottieAnimationQueueView;", "lottieAnimationQueueView", "Lcom/disney/wdpro/opp/dine/animations/LottieAnimationQueueView;", "inactive", "Lbe/j;", "active", "preparing", "ready", "activeToPreparing", "preparingToReady", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderStatusIllustration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderStatusIllustration.kt\ncom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class MobileOrderStatusIllustration extends FrameLayout {
    public static final int $stable = 8;

    @Nullable
    private final j active;

    @Nullable
    private final j activeToPreparing;

    @Nullable
    private final j inactive;

    @NotNull
    private final LottieAnimationQueueView lottieAnimationQueueView;

    @Nullable
    private final j preparing;

    @Nullable
    private final j preparingToReady;

    @Nullable
    private final j ready;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileOrderStatusIllustration(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.inactive = (j) v.r(context, "lottie_anim/opp_order_state_inactive.json").b();
        this.active = (j) v.r(context, "lottie_anim/opp_order_state_active.json").b();
        this.preparing = (j) v.r(context, "lottie_anim/opp_order_state_being_prepared.json").b();
        this.ready = (j) v.r(context, "lottie_anim/opp_order_state_ready.json").b();
        this.activeToPreparing = (j) v.r(context, "lottie_anim/opp_order_state_active_transition.json").b();
        this.preparingToReady = (j) v.r(context, "lottie_anim/opp_order_state_being_prepared_transition.json").b();
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.opp_dine_order_status_illustration_layout, (ViewGroup) this, true).findViewById(R.id.opp_dine_order_status_lottie_queue_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.lottieAnimationQueueView = (LottieAnimationQueueView) viewFindViewById;
    }

    private final void startAnimationLoop(j initialComposition) {
        if (initialComposition != null) {
            this.lottieAnimationQueueView.startAnimationLoop(initialComposition);
        }
    }

    public final void hide() {
        ViewExtensionKt.setAsGone(this.lottieAnimationQueueView);
    }

    public final void start(@NotNull OrderDetailStatusView.Model orderDetailStatusModel) {
        Intrinsics.checkNotNullParameter(orderDetailStatusModel, "orderDetailStatusModel");
        int orderState = orderDetailStatusModel.getOrderState();
        if (orderState != 1) {
            if (orderState == 2) {
                startAnimationLoop(this.preparing);
                return;
            } else if (orderState != 3) {
                hide();
                return;
            } else {
                startAnimationLoop(this.ready);
                return;
            }
        }
        if (!orderDetailStatusModel.isArrivalTimeWindowsEnabled()) {
            startAnimationLoop(this.active);
            return;
        }
        OrderArrivalWindowModel orderArrivalWindowModel = orderDetailStatusModel.getOrderArrivalWindowModel();
        Integer numValueOf = orderArrivalWindowModel != null ? Integer.valueOf(orderArrivalWindowModel.getArrivalWindowState()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            startAnimationLoop(this.active);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            startAnimationLoop(this.inactive);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            hide();
        }
    }

    public final void transitionToPreparing() {
        j jVar;
        j jVar2 = this.activeToPreparing;
        if (jVar2 == null || (jVar = this.preparing) == null) {
            return;
        }
        LottieAnimationQueueView.scheduleTransition$default(this.lottieAnimationQueueView, jVar2, jVar, true, null, null, 24, null);
    }

    public final void transitionToReady(@NotNull Function0<Unit> callback) {
        j jVar;
        Intrinsics.checkNotNullParameter(callback, "callback");
        j jVar2 = this.preparingToReady;
        if (jVar2 == null || (jVar = this.ready) == null) {
            return;
        }
        LottieAnimationQueueView.scheduleTransition$default(this.lottieAnimationQueueView, jVar2, jVar, true, callback, null, 16, null);
    }
}
