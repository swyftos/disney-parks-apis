package com.disney.wdpro.recommender.ui.join_vq;

import a90.c;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import b40.f;
import b40.h;
import b90.a;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import qm.r;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import r80.d;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\rR\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueuePtrHeader;", "Landroid/widget/FrameLayout;", "La90/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "a", "()V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onUIRefreshBegin", "onUIRefreshComplete", "", "isUnderTouch", "", "status", "Lb90/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLb90/a;)V", "onUIReset", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "message", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lx40/e;", "recommenderThemer", "Lx40/e;", "getRecommenderThemer", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JoinVirtualQueuePtrHeader extends FrameLayout implements c {
    private LinearLayout container;
    private VistaRadialLoader loader;
    private TextView message;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinVirtualQueuePtrHeader(Context context) throws NoWhenBranchMatchedException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void a() throws NoWhenBranchMatchedException {
        VistaRadialLoader vistaRadialLoader = null;
        View viewInflate = View.inflate(getContext(), h.join_virtual_queue_ptr_header, null);
        View viewFindViewById = viewInflate.findViewById(f.join_virtual_queue_ptr_header_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.container = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(f.join_virtual_queue_ptr_loading_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.message = (TextView) viewFindViewById2;
        Object objFindViewById = viewInflate.findViewById(f.join_virtual_queue_ptr_loader);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        VistaRadialLoader vistaRadialLoader2 = (VistaRadialLoader) objFindViewById;
        this.loader = vistaRadialLoader2;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        vistaRadialLoader.q(new VistaRadialLoaderModel("genie_loader.json", new VistaRadialLoaderTextModel("", "", null, 4, null), r80.h.SMALL, r80.f.STACKED, d.LOTTIE, null, null, 96, null), new LoaderReportModel("RecommenderJoinVqPtrLoader", Reflection.getOrCreateKotlinClass(JoinVirtualQueuePtrHeader.class).getSimpleName(), r.c.MA, r.b.PARTIAL, MapsKt.emptyMap()));
        addView(viewInflate);
    }

    public final e getRecommenderThemer() {
        return null;
    }

    @Override // a90.c
    public void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    @Override // a90.c
    public void onUIRefreshBegin(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // a90.c
    public void onUIRefreshComplete(PtrBaseContainer frame) throws NoWhenBranchMatchedException {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // a90.c
    public void onUIRefreshPrepare(PtrBaseContainer frame) throws NoWhenBranchMatchedException {
        TextView textView = this.message;
        VistaRadialLoader vistaRadialLoader = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
            textView = null;
        }
        textView.setText((CharSequence) null);
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        vistaRadialLoader.B();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // a90.c
    public void onUIReset(PtrBaseContainer frame) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(frame, "frame");
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
    }

    public final void setRecommenderThemer(e eVar) {
    }
}
