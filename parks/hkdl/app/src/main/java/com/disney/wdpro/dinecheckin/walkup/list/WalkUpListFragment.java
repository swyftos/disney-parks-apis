package com.disney.wdpro.dinecheckin.walkup.list;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.navigation.k1;
import androidx.navigation.n0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.id.android.OneIDSCALPController;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.ProgressWheel;
import gq.c;
import gq.e;
import gq.j;
import gq.m;
import gq.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pu.i;
import u80.h;
import up.d;
import yp.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001O\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0003R\"\u0010.\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010@R\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00109\u001a\u0004\bG\u0010HR\u001c\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u00109R\u001c\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u00109R\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010Z\u001a\b\u0012\u0004\u0012\u0002070Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment;", "Lup/d;", "<init>", "()V", "", "K2", "()Ljava/lang/Integer;", "", "isLocationPermissionGranted", "", "X2", "(Z)V", "W2", "Lfr/b;", "state", "V2", "(Lfr/b;)V", "M2", "T2", "", "errorMessage", "errorTitle", "L2", "(Ljava/lang/String;Ljava/lang/String;)V", "B2", OneIDSCALPController.USE_VERSION_2, "u2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onStop", "Ldq/b;", "headerActions", "Ldq/b;", "O2", "()Ldq/b;", "setHeaderActions$dinecheckin_release", "(Ldq/b;)V", "Lcom/disney/wdpro/commons/adapter/g;", "locationServicesDisabledSection", "Lcom/disney/wdpro/commons/adapter/g;", "Ldr/g;", "walkUpListViewModel$delegate", "Lkotlin/Lazy;", "S2", "()Ldr/g;", "walkUpListViewModel", "selectedPartySize", "Ljava/lang/Integer;", "hasStartedInitialFlow", "Z", "shouldRefreshOnResume", "Lyp/f;", "binding", "Lyp/f;", "Landroidx/recyclerview/widget/RecyclerView$p;", "stickyHeaderItemDecoration$delegate", "P2", "()Landroidx/recyclerview/widget/RecyclerView$p;", "stickyHeaderItemDecoration", "Lkotlin/Lazy;", "Landroid/graphics/drawable/Drawable;", "dividerDrawable", "Lrp/a;", "lineDividerDecorator", "com/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment$a", "errorBannerListener", "Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment$a;", "Ler/a;", "walkUpListAdapter", "Ler/a;", "R2", "()Ler/a;", "setWalkUpListAdapter", "(Ler/a;)V", "Lpu/i;", "viewModelFactory", "Lpu/i;", "Q2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n41#2,2:224\n29#2:226\n43#2:227\n13#2,3:228\n16#2:232\n13#3:231\n1#4:233\n*S KotlinDebug\n*F\n+ 1 WalkUpListFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment\n*L\n129#1:224,2\n129#1:226\n129#1:227\n57#1:228,3\n57#1:232\n57#1:231\n*E\n"})
public final class WalkUpListFragment extends d {
    private f binding;
    private boolean hasStartedInitialFlow;

    @Inject
    public dq.b headerActions;
    private g locationServicesDisabledSection;
    private Integer selectedPartySize;
    private boolean shouldRefreshOnResume;

    /* JADX INFO: renamed from: walkUpListViewModel$delegate, reason: from kotlin metadata */
    private final Lazy walkUpListViewModel = e.c(new Function0() { // from class: dr.a
        public final Object invoke() {
            return WalkUpListFragment.Z2(this.a);
        }
    });

    /* JADX INFO: renamed from: stickyHeaderItemDecoration$delegate, reason: from kotlin metadata */
    private final Lazy stickyHeaderItemDecoration = e.c(new Function0() { // from class: dr.b
        public final Object invoke() {
            return WalkUpListFragment.Y2(this.a);
        }
    });
    private final Lazy<Drawable> dividerDrawable = LazyKt.lazy(new Function0() { // from class: dr.c
        public final Object invoke() {
            return WalkUpListFragment.N2(this.a);
        }
    });
    private final Lazy<rp.a> lineDividerDecorator = LazyKt.lazy(new Function0() { // from class: dr.d
        public final Object invoke() {
            return WalkUpListFragment.U2(this.a);
        }
    });
    private final a errorBannerListener = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment$a", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ErrorBannerFragment.d {
        a() {
        }

        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            Context context = WalkUpListFragment.this.getContext();
            if (context != null) {
                WalkUpListFragment walkUpListFragment = WalkUpListFragment.this;
                walkUpListFragment.S2().K(wo.g.c(context, wo.f.LOCATION), walkUpListFragment.selectedPartySize);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 WalkUpListFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment\n*L\n1#1,43:1\n129#2:44\n*E\n"})
    public static final class b<T> implements s0 {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            WalkUpListFragment.this.V2((fr.b) t);
        }
    }

    private final Integer K2() {
        n0 n0VarA;
        k1 k1VarU;
        r activity = getActivity();
        if (activity == null || (n0VarA = androidx.navigation.b.a(activity, op.d.walk_up_activity_nav_host_fragment)) == null || (k1VarU = n0VarA.u()) == null) {
            return null;
        }
        return Integer.valueOf(k1VarU.o());
    }

    private final void L2(String errorMessage, String errorTitle) {
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        RecyclerView recyclerView = fVar.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        m.p(recyclerView);
        T2();
        S2().L(errorTitle, errorMessage);
        c.a(this, errorMessage, this.errorBannerListener, true, errorTitle);
    }

    private final void M2() {
        f fVar = this.binding;
        f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        RecyclerView recyclerView = fVar.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        m.p(recyclerView);
        f fVar3 = this.binding;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fVar2 = fVar3;
        }
        ProgressWheel progressWheel = fVar2.walkUpListProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "walkUpListProgressWheel");
        m.r(progressWheel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable N2(WalkUpListFragment walkUpListFragment) {
        Context context = walkUpListFragment.getContext();
        if (context != null) {
            return androidx.core.content.a.getDrawable(context, op.c.dine_check_in_line_divider_walk_up);
        }
        return null;
    }

    private final RecyclerView.p P2() {
        return (RecyclerView.p) this.stickyHeaderItemDecoration.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dr.g S2() {
        return (dr.g) this.walkUpListViewModel.getValue();
    }

    private final void T2() {
        f fVar = this.binding;
        f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        ProgressWheel progressWheel = fVar.walkUpListProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "walkUpListProgressWheel");
        m.p(progressWheel);
        f fVar3 = this.binding;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fVar2 = fVar3;
        }
        RecyclerView recyclerView = fVar2.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        m.r(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rp.a U2(WalkUpListFragment walkUpListFragment) {
        Drawable drawable = (Drawable) walkUpListFragment.dividerDrawable.getValue();
        if (drawable != null) {
            return new rp.a(drawable, 0, 0, SetsKt.setOf(new Class[]{er.b.class, bq.b.class}));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V2(fr.b state) {
        if (state instanceof fr.b.c) {
            M2();
            return;
        }
        if (state instanceof fr.b.e) {
            T2();
            return;
        }
        if (state instanceof fr.b.d) {
            R2();
            ((fr.b.d) state).a().b();
            throw null;
        }
        if (state instanceof fr.b.a) {
            fr.b.a aVar = (fr.b.a) state;
            L2(aVar.a(), aVar.b());
        } else if (state instanceof fr.b.C0076b) {
            this.locationServicesDisabledSection = ((fr.b.C0076b) state).a().a();
            t2();
        }
    }

    private final void W2() {
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        RecyclerView recyclerView = fVar.walkUpListRecyclerView;
        R2();
        recyclerView.setAdapter((RecyclerView.h) null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        rp.a aVar = (rp.a) this.lineDividerDecorator.getValue();
        if (aVar != null) {
            Intrinsics.checkNotNull(recyclerView);
            j.b(recyclerView, aVar);
        }
        Intrinsics.checkNotNull(recyclerView);
        j.b(recyclerView, P2());
    }

    private final void X2(boolean isLocationPermissionGranted) {
        S2().K(isLocationPermissionGranted, this.selectedPartySize);
        O2().updateTitle(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h Y2(WalkUpListFragment walkUpListFragment) {
        walkUpListFragment.R2();
        return new h((u80.g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dr.g Z2(WalkUpListFragment walkUpListFragment) {
        walkUpListFragment.Q2();
        return (dr.g) v1.c(walkUpListFragment, (u1.c) null).a(dr.g.class);
    }

    @Override // up.d
    public void B2() {
        S2().I();
        O2().updateTitle(null);
        if (this.locationServicesDisabledSection == null) {
            return;
        }
        R2();
        throw null;
    }

    public final dq.b O2() {
        dq.b bVar = this.headerActions;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public final i<dr.g> Q2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final er.a R2() {
        Intrinsics.throwUninitializedPropertyAccessException("walkUpListAdapter");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m0<fr.b> m0VarF = S2().F();
        n.a(this, m0VarF);
        m0VarF.observe(this, new b());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        f fVarC = f.c(inflater);
        Intrinsics.checkNotNullExpressionValue(fVarC, "inflate(...)");
        this.binding = fVarC;
        if (fVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVarC = null;
        }
        FrameLayout root = fVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        Integer numK2 = K2();
        int i = op.d.waitTimeFragment;
        if (numK2 != null && numK2.intValue() == i) {
            this.shouldRefreshOnResume = true;
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            boolean zC = wo.g.c(context, wo.f.LOCATION);
            if (!this.hasStartedInitialFlow) {
                this.hasStartedInitialFlow = true;
                X2(zC);
            } else if (this.shouldRefreshOnResume) {
                this.shouldRefreshOnResume = false;
                X2(zC);
            }
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onStart() {
        super.onStart();
        W2();
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        RecyclerView recyclerView = fVar.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        j.a(recyclerView);
        super.onStop();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.selectedPartySize = Integer.valueOf(dr.e.fromBundle(arguments).a());
        }
    }

    @Override // up.d
    public void u2() {
        S2().H();
        r activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // up.d
    public void v2() {
        S2().J();
        X2(true);
    }
}
