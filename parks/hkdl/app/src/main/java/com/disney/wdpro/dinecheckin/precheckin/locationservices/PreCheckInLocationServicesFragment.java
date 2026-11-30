package com.disney.wdpro.dinecheckin.precheckin.locationservices;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.id.android.OneIDSCALPController;
import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragment;
import com.disney.wdpro.service.model.dining.DiningItem;
import gq.m;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pu.i;
import qq.b;
import uq.c;
import uq.e;
import yp.o;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010'\u001a\b\u0012\u0004\u0012\u00020 0&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesFragment;", "Lqq/b;", "<init>", "()V", "", "N2", "", "layoutId", "()I", "Lrq/b;", "G2", "()Lrq/b;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "B2", OneIDSCALPController.USE_VERSION_2, "u2", "Lyp/o;", "binding", "Lyp/o;", "Luq/e;", "viewModel$delegate", "Lkotlin/Lazy;", "L2", "()Luq/e;", "viewModel", "Lpu/i;", "preCheckInLocationServicesViewModelFactory", "Lpu/i;", "K2", "()Lpu/i;", "setPreCheckInLocationServicesViewModelFactory", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreCheckInLocationServicesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreCheckInLocationServicesFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,99:1\n13#2,3:100\n16#2:104\n13#3:103\n*S KotlinDebug\n*F\n+ 1 PreCheckInLocationServicesFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesFragment\n*L\n34#1:100,3\n34#1:104\n34#1:103\n*E\n"})
public final class PreCheckInLocationServicesFragment extends b {
    private o binding;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: uq.a
        public final Object invoke() {
            return PreCheckInLocationServicesFragment.O2(this.a);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[rq.a.values().length];
            try {
                iArr[rq.a.DEEP_LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rq.a.MOBILE_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final e L2() {
        return (e) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(PreCheckInLocationServicesFragment preCheckInLocationServicesFragment, View view) {
        preCheckInLocationServicesFragment.L2().J();
        preCheckInLocationServicesFragment.s2();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void N2() throws NoWhenBranchMatchedException {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = a.$EnumSwitchMapping$0[c.fromBundle(arguments).c().ordinal()];
            if (i == 1) {
                L2().E();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                DiningItem diningItemA = c.fromBundle(arguments).a();
                if (diningItemA != null) {
                    L2().I(diningItemA);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e O2(PreCheckInLocationServicesFragment preCheckInLocationServicesFragment) {
        preCheckInLocationServicesFragment.K2();
        return (e) v1.c(preCheckInLocationServicesFragment, (u1.c) null).a(e.class);
    }

    @Override // up.d
    public void B2() {
        L2().G();
        o oVar = this.binding;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oVar = null;
        }
        FrameLayout frameLayout = oVar.containerLocationServicesDisabled;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "containerLocationServicesDisabled");
        m.r(frameLayout);
    }

    @Override // qq.b
    public rq.b G2() {
        return rq.b.c.INSTANCE;
    }

    public final i<e> K2() {
        Intrinsics.throwUninitializedPropertyAccessException("preCheckInLocationServicesViewModelFactory");
        return null;
    }

    @Override // qq.b
    public int layoutId() {
        return op.e.pre_check_in_location_services_fragment;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        o oVar = this.binding;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oVar = null;
        }
        oVar.containerView.locationServicesButton.setOnClickListener(new View.OnClickListener() { // from class: uq.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreCheckInLocationServicesFragment.M2(this.a, view);
            }
        });
    }

    @Override // qq.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        o oVarC = o.c(inflater);
        Intrinsics.checkNotNullExpressionValue(oVarC, "inflate(...)");
        this.binding = oVarC;
        if (oVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oVarC = null;
        }
        FrameLayout root = oVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // qq.b
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        o oVar = this.binding;
        o oVar2 = null;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oVar = null;
        }
        FrameLayout frameLayout = oVar.containerLocationServicesDisabled;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "containerLocationServicesDisabled");
        m.p(frameLayout);
        Bundle arguments = getArguments();
        if (arguments != null) {
            c cVarFromBundle = c.fromBundle(arguments);
            o oVar3 = this.binding;
            if (oVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                oVar3 = null;
            }
            oVar3.containerView.headerTextView.setText(cVarFromBundle.e());
            o oVar4 = this.binding;
            if (oVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                oVar2 = oVar4;
            }
            oVar2.containerView.subHeaderTextView.setText(cVarFromBundle.d());
            E2().updateTitle(cVarFromBundle.b());
            e eVarL2 = L2();
            DiningItem diningItemA = cVarFromBundle.a();
            String strD = cVarFromBundle.d();
            Intrinsics.checkNotNullExpressionValue(strD, "getSubtitle(...)");
            eVarL2.K(diningItemA, strD);
        }
        t2();
    }

    @Override // up.d
    public void u2() {
        L2().F();
        r activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // up.d
    public void v2() throws NoWhenBranchMatchedException {
        L2().H();
        N2();
    }
}
