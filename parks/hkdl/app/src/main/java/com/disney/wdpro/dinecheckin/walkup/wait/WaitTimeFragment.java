package com.disney.wdpro.dinecheckin.walkup.wait;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.id.android.OneIDSCALPController;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import gq.c;
import gq.j;
import gq.m;
import gq.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pu.i;
import up.d;
import wo.f;
import yp.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\u0003R\"\u00109\u001a\u0002088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR(\u0010X\u001a\b\u0012\u0004\u0012\u00020A0W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;", "Lup/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "B2", OneIDSCALPController.USE_VERSION_2, "u2", "Lir/b;", "waitTimeCtaState", "U2", "(Lir/b;)V", "Lir/d;", "waitTimeFragmentState", "S2", "(Lir/d;)V", "Lir/d$g;", "W2", "(Lir/d$g;)V", "Lkotlin/Function0;", "displayWaitTimes", "Q2", "(Lkotlin/jvm/functions/Function0;)V", "Lir/d$a;", "J2", "(Lir/d$a;)V", "Lcom/disney/wdpro/commons/adapter/g;", "model", "", "title", "K2", "(Lcom/disney/wdpro/commons/adapter/g;Ljava/lang/String;)V", "L2", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Lir/d$f;", "state", "R2", "(Lir/d$f;)V", "X2", "Y2", "Ldq/b;", "headerActions", "Ldq/b;", "M2", "()Ldq/b;", "setHeaderActions$dinecheckin_release", "(Ldq/b;)V", "locationServicesDisabledSection", "Lcom/disney/wdpro/commons/adapter/g;", "Lgr/g;", "waitTimeViewModel$delegate", "Lkotlin/Lazy;", "P2", "()Lgr/g;", "waitTimeViewModel", "restaurantId", "Ljava/lang/String;", "", "restaurantParty", "Ljava/lang/Integer;", "flowCompletionDeepLink", "Lyp/e;", "binding", "Lyp/e;", "Lhr/a;", "waitTimeAdapter", "Lhr/a;", "O2", "()Lhr/a;", "setWaitTimeAdapter", "(Lhr/a;)V", "Lpu/i;", "viewModelFactory", "Lpu/i;", "N2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,202:1\n41#2,2:203\n29#2:205\n43#2:206\n41#2,2:207\n29#2:209\n43#2:210\n13#2,3:211\n16#2:215\n13#3:214\n*S KotlinDebug\n*F\n+ 1 WaitTimeFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment\n*L\n60#1:203,2\n60#1:205\n60#1:206\n61#1:207,2\n61#1:209\n61#1:210\n49#1:211,3\n49#1:215\n49#1:214\n*E\n"})
public final class WaitTimeFragment extends d {
    private e binding;
    private String flowCompletionDeepLink;

    @Inject
    public dq.b headerActions;
    private g locationServicesDisabledSection;
    private String restaurantId;
    private Integer restaurantParty;

    /* JADX INFO: renamed from: waitTimeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy waitTimeViewModel = gq.e.c(new Function0() { // from class: gr.c
        public final Object invoke() {
            return WaitTimeFragment.a3(this.a);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 WaitTimeFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment\n*L\n1#1,43:1\n60#2:44\n*E\n"})
    public static final class a<T> implements s0 {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            WaitTimeFragment.this.S2((ir.d) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 WaitTimeFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment\n*L\n1#1,43:1\n61#2:44\n*E\n"})
    public static final class b<T> implements s0 {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            WaitTimeFragment.this.U2((ir.b) t);
        }
    }

    private final void J2(ir.d.a waitTimeFragmentState) {
        M2().updateTitle(getString(op.g.dine_conflict_just_a_moment));
        M2().i(true);
        O2();
        waitTimeFragmentState.a();
        throw null;
    }

    private final void K2(g model, String title) {
        dq.b.HeaderNavigationAction headerNavigationActionA;
        if ((model instanceof hr.b) && (headerNavigationActionA = ((hr.b) model).a()) != null) {
            M2().w(headerNavigationActionA);
        }
        M2().updateTitle(title);
        M2().i(true);
        O2();
        throw null;
    }

    private final void L2(g model) {
        M2().i(false);
        O2();
        throw null;
    }

    private final gr.g P2() {
        return (gr.g) this.waitTimeViewModel.getValue();
    }

    private final void Q2(Function0<Unit> displayWaitTimes) {
        M2().i(false);
        displayWaitTimes.invoke();
        e eVar = this.binding;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            eVar = null;
        }
        ConstraintLayout constraintLayout = eVar.waitTimeCtaContainer.waitTimeContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "waitTimeContainer");
        m.r(constraintLayout);
    }

    private final void R2(ir.d.f state) {
        c.b(this, state.a(), null, false, state.b(), 6, null);
        O2();
        state.c();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S2(final ir.d waitTimeFragmentState) {
        if (waitTimeFragmentState instanceof ir.d.e) {
            Q2(new Function0() { // from class: gr.d
                public final Object invoke() {
                    return WaitTimeFragment.T2(this.a, waitTimeFragmentState);
                }
            });
            return;
        }
        if (waitTimeFragmentState instanceof ir.d.h) {
            O2();
            ((ir.d.h) waitTimeFragmentState).a();
            throw null;
        }
        if (waitTimeFragmentState instanceof ir.d.f) {
            R2((ir.d.f) waitTimeFragmentState);
            return;
        }
        if (waitTimeFragmentState instanceof ir.d.c) {
            L2(((ir.d.c) waitTimeFragmentState).getModel());
            return;
        }
        if (waitTimeFragmentState instanceof ir.d.a) {
            J2((ir.d.a) waitTimeFragmentState);
            return;
        }
        if (waitTimeFragmentState instanceof ir.d.b) {
            ir.d.b bVar = (ir.d.b) waitTimeFragmentState;
            K2(bVar.a(), bVar.b());
        } else if (waitTimeFragmentState instanceof ir.d.C0090d) {
            this.locationServicesDisabledSection = ((ir.d.C0090d) waitTimeFragmentState).a();
            t2();
        } else if (waitTimeFragmentState instanceof ir.d.g) {
            W2((ir.d.g) waitTimeFragmentState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(WaitTimeFragment waitTimeFragment, ir.d dVar) {
        waitTimeFragment.O2();
        ((ir.d.e) dVar).getModel();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U2(ir.b waitTimeCtaState) {
        e eVar = null;
        if (waitTimeCtaState instanceof ir.b.C0089b) {
            e eVar2 = this.binding;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                eVar = eVar2;
            }
            eVar.waitTimeCtaContainer.waitTimeCta.setEnabled(true);
            return;
        }
        if (waitTimeCtaState instanceof ir.b.a) {
            e eVar3 = this.binding;
            if (eVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                eVar = eVar3;
            }
            eVar.waitTimeCtaContainer.waitTimeCta.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(WaitTimeFragment waitTimeFragment, View view) {
        waitTimeFragment.P2().onContinueCtaClicked();
    }

    private final void W2(ir.d.g waitTimeFragmentState) {
        WalkUpListActivity activity = getActivity();
        WalkUpListActivity walkUpListActivity = activity instanceof WalkUpListActivity ? activity : null;
        if (walkUpListActivity != null) {
            walkUpListActivity.q2(waitTimeFragmentState.a());
        }
    }

    private final void X2() {
        e eVar = this.binding;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            eVar = null;
        }
        RecyclerView recyclerView = eVar.waitTimeRecyclerview;
        O2();
        recyclerView.setAdapter((RecyclerView.h) null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    private final void Y2() {
        String str = this.restaurantId;
        if (str != null) {
            gq.e.a(str, this.restaurantParty, new Function2() { // from class: gr.a
                public final Object invoke(Object obj, Object obj2) {
                    return WaitTimeFragment.Z2(this.a, (String) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(WaitTimeFragment waitTimeFragment, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "restaurantId");
        waitTimeFragment.M2().i(false);
        waitTimeFragment.P2().U(str, i, true, waitTimeFragment.flowCompletionDeepLink);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gr.g a3(WaitTimeFragment waitTimeFragment) {
        waitTimeFragment.N2();
        return (gr.g) v1.c(waitTimeFragment, (u1.c) null).a(gr.g.class);
    }

    @Override // up.d
    public void B2() {
        P2().R();
        M2().updateTitle("");
        M2().i(true);
        if (this.locationServicesDisabledSection == null) {
            return;
        }
        O2();
        throw null;
    }

    public final dq.b M2() {
        dq.b bVar = this.headerActions;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public final i<gr.g> N2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final hr.a O2() {
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeAdapter");
        return null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m0<ir.d> m0VarK = P2().K();
        n.a(this, m0VarK);
        m0VarK.observe(this, new a());
        m0<ir.b> m0VarJ = P2().J();
        n.a(this, m0VarJ);
        m0VarJ.observe(this, new b());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        e eVarC = e.c(inflater);
        Intrinsics.checkNotNullExpressionValue(eVarC, "inflate(...)");
        this.binding = eVarC;
        if (eVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            eVarC = null;
        }
        ConstraintLayout root = eVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onStart() {
        super.onStart();
        X2();
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        e eVar = this.binding;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            eVar = null;
        }
        RecyclerView recyclerView = eVar.waitTimeRecyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "waitTimeRecyclerview");
        j.a(recyclerView);
        super.onStop();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        M2().i(false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            gr.e eVarFromBundle = gr.e.fromBundle(arguments);
            this.restaurantId = eVarFromBundle.b();
            this.restaurantParty = Integer.valueOf(eVarFromBundle.c());
            this.flowCompletionDeepLink = eVarFromBundle.a();
            Context context = getContext();
            if (context != null) {
                gr.g gVarP2 = P2();
                String strB = eVarFromBundle.b();
                Intrinsics.checkNotNullExpressionValue(strB, "getFacilityId(...)");
                gVarP2.U(strB, eVarFromBundle.c(), wo.g.c(context, f.LOCATION), eVarFromBundle.a());
            }
        }
        e eVar = this.binding;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            eVar = null;
        }
        eVar.waitTimeCtaContainer.waitTimeCta.setOnClickListener(new View.OnClickListener() { // from class: gr.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WaitTimeFragment.V2(this.a, view2);
            }
        });
    }

    @Override // up.d
    public void u2() {
        P2().Q();
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // up.d
    public void v2() {
        P2().S();
        Y2();
    }
}
