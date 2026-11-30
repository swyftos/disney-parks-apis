package com.disney.wdpro.dinecheckin.precheckin.loading;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingFragment;
import gq.m;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.e;
import pu.i;
import qq.b;
import wq.a;
import yp.g;
import yp.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010'\u001a\b\u0012\u0004\u0012\u00020 0&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingFragment;", "Lqq/b;", "<init>", "()V", "", "M2", "", "layoutId", "()I", "Lrq/b;", "G2", "()Lrq/b;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lyp/n;", "binding", "Lyp/n;", "Ltq/b;", "preCheckInLoadingViewModel$delegate", "Lkotlin/Lazy;", "J2", "()Ltq/b;", "preCheckInLoadingViewModel", "Lpu/i;", "preCheckInLoadingViewModelFactory", "Lpu/i;", "K2", "()Lpu/i;", "setPreCheckInLoadingViewModelFactory", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreCheckInLoadingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreCheckInLoadingFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,82:1\n13#2,3:83\n16#2:87\n13#3:86\n*S KotlinDebug\n*F\n+ 1 PreCheckInLoadingFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingFragment\n*L\n37#1:83,3\n37#1:87\n37#1:86\n*E\n"})
public final class PreCheckInLoadingFragment extends b {
    private n binding;

    /* JADX INFO: renamed from: preCheckInLoadingViewModel$delegate, reason: from kotlin metadata */
    private final Lazy preCheckInLoadingViewModel = LazyKt.lazy(new Function0() { // from class: tq.a
        public final Object invoke() {
            return PreCheckInLoadingFragment.L2(this.a);
        }
    });

    private final tq.b J2() {
        return (tq.b) this.preCheckInLoadingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tq.b L2(PreCheckInLoadingFragment preCheckInLoadingFragment) {
        preCheckInLoadingFragment.K2();
        return (tq.b) v1.c(preCheckInLoadingFragment, (u1.c) null).a(tq.b.class);
    }

    private final void M2() {
        n nVar = this.binding;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nVar = null;
        }
        g gVar = nVar.loadingView;
        gVar.loadingDescriptionTextView.setText(J2().E());
        LinearLayout linearLayout = gVar.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        m.r(linearLayout);
    }

    @Override // qq.b
    public rq.b G2() {
        return rq.b.C0123b.INSTANCE;
    }

    public final i<tq.b> K2() {
        Intrinsics.throwUninitializedPropertyAccessException("preCheckInLoadingViewModelFactory");
        return null;
    }

    @Override // qq.b
    public int layoutId() {
        return e.pre_check_in_loading_fragment;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        M2();
        tq.b bVarJ2 = J2();
        DinePreCheckInActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        String strG2 = activity.g2();
        DinePreCheckInActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        String strI2 = activity2.i2();
        DinePreCheckInActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        Serializable serializableF2 = activity3.f2();
        Intrinsics.checkNotNull(serializableF2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint");
        DinePreCheckInActivity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        bVarJ2.F(strG2, strI2, (a) serializableF2, activity4.j2());
    }

    @Override // up.d
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Integer num = d.REQUEST_SIGNIN;
        if (num != null && requestCode == num.intValue() && resultCode == -1) {
            tq.b bVarJ2 = J2();
            DinePreCheckInActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            String strG2 = activity.g2();
            DinePreCheckInActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            String strI2 = activity2.i2();
            DinePreCheckInActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            Serializable serializableF2 = activity3.f2();
            Intrinsics.checkNotNull(serializableF2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint");
            DinePreCheckInActivity activity4 = getActivity();
            Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            bVarJ2.F(strG2, strI2, (a) serializableF2, activity4.j2());
        }
    }

    @Override // qq.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        n nVarC = n.c(inflater);
        Intrinsics.checkNotNullExpressionValue(nVarC, "inflate(...)");
        this.binding = nVarC;
        if (nVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nVarC = null;
        }
        FrameLayout root = nVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
