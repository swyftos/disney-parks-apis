package com.disney.wdpro.dinecheckin.walkup.cancel;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import br.f;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelFragment;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.ProgressWheel;
import gq.c;
import gq.e;
import gq.m;
import gq.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pu.i;
import up.d;
import yp.g;
import yp.l;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00018\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003R\"\u0010)\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R(\u0010<\u001a\b\u0012\u0004\u0012\u00020/0;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment;", "Lup/d;", "<init>", "()V", "Lcr/a;", "state", "", "N2", "(Lcr/a;)V", "", "title", "message", "positiveOption", "positiveOptionAccessibility", "negativeOption", "negativeOptionAccessibility", "O2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showLoading", "errorTitle", "errorMessage", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "J2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "Ldq/b;", "headerActions", "Ldq/b;", "K2", "()Ldq/b;", "setHeaderActions$dinecheckin_release", "(Ldq/b;)V", "Lbr/f;", "walkUpListCancelViewModel$delegate", "Lkotlin/Lazy;", "M2", "()Lbr/f;", "walkUpListCancelViewModel", "Lyp/l;", "binding", "Lyp/l;", "com/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment$a", "errorBannerListener", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment$a;", "Lpu/i;", "viewModelFactory", "Lpu/i;", "L2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListCancelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListCancelFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,150:1\n41#2,2:151\n29#2:153\n43#2:154\n13#2,3:155\n16#2:159\n13#3:158\n*S KotlinDebug\n*F\n+ 1 WalkUpListCancelFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment\n*L\n45#1:151,2\n45#1:153\n45#1:154\n38#1:155,3\n38#1:159\n38#1:158\n*E\n"})
public final class WalkUpListCancelFragment extends d {
    private l binding;

    @Inject
    public dq.b headerActions;

    /* JADX INFO: renamed from: walkUpListCancelViewModel$delegate, reason: from kotlin metadata */
    private final Lazy walkUpListCancelViewModel = e.c(new Function0() { // from class: br.a
        public final Object invoke() {
            return WalkUpListCancelFragment.R2(this.a);
        }
    });
    private final a errorBannerListener = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment$a", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ErrorBannerFragment.d {
        a() {
        }

        public void onErrorBannerDismiss(String tag) {
            WalkUpListCancelFragment.this.J2();
        }

        public void onErrorBannerRetry(String tag) {
            WalkUpListCancelFragment.this.M2().E();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 WalkUpListCancelFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment\n*L\n1#1,43:1\n45#2:44\n*E\n"})
    public static final class b<T> implements s0 {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            WalkUpListCancelFragment.this.N2((cr.a) t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J2() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f M2() {
        return (f) this.walkUpListCancelViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N2(cr.a state) {
        if (state instanceof cr.a.b) {
            cr.a.b bVar = (cr.a.b) state;
            O2(bVar.getTitle(), bVar.getMessage(), bVar.getPositiveOption(), bVar.getPositiveOptionAccessibility(), bVar.getNegativeOption(), bVar.getNegativeOptionAccessibility());
            return;
        }
        if (state instanceof cr.a.d) {
            showLoading();
            return;
        }
        if (!(state instanceof cr.a.C0056a)) {
            if (state instanceof cr.a.c) {
                cr.a.c cVar = (cr.a.c) state;
                showErrorBanner(cVar.b(), cVar.a());
                return;
            }
            return;
        }
        WalkUpListActivity activity = getActivity();
        WalkUpListActivity walkUpListActivity = activity instanceof WalkUpListActivity ? activity : null;
        if (walkUpListActivity != null) {
            walkUpListActivity.n2();
        } else {
            J2();
        }
    }

    private final void O2(String title, String message, String positiveOption, String positiveOptionAccessibility, String negativeOption, String negativeOptionAccessibility) {
        l lVar = this.binding;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lVar = null;
        }
        LinearLayout linearLayout = lVar.loadingView.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        m.p(linearLayout);
        AlertDialog alertDialogShow = new AlertDialog.Builder(getContext()).setTitle(title).setMessage(message).setPositiveButton(positiveOption, new DialogInterface.OnClickListener() { // from class: br.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WalkUpListCancelFragment.P2(this.a, dialogInterface, i);
            }
        }).setNegativeButton(negativeOption, new DialogInterface.OnClickListener() { // from class: br.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WalkUpListCancelFragment.Q2(this.a, dialogInterface, i);
            }
        }).setCancelable(false).show();
        alertDialogShow.getButton(-1).setContentDescription(positiveOptionAccessibility);
        alertDialogShow.getButton(-2).setContentDescription(negativeOptionAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(WalkUpListCancelFragment walkUpListCancelFragment, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        walkUpListCancelFragment.M2().E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(WalkUpListCancelFragment walkUpListCancelFragment, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        walkUpListCancelFragment.J2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f R2(WalkUpListCancelFragment walkUpListCancelFragment) {
        walkUpListCancelFragment.L2();
        return (f) v1.c(walkUpListCancelFragment, (u1.c) null).a(f.class);
    }

    private final void showErrorBanner(String errorTitle, String errorMessage) {
        l lVar = this.binding;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lVar = null;
        }
        g gVar = lVar.loadingView;
        LinearLayout linearLayout = gVar.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        m.r(linearLayout);
        TextView textView = gVar.loadingDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "loadingDescriptionTextView");
        m.p(textView);
        ProgressWheel progressWheel = gVar.loadingProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "loadingProgressWheel");
        m.p(progressWheel);
        c.a(this, errorMessage, this.errorBannerListener, true, errorTitle);
    }

    private final void showLoading() {
        l lVar = this.binding;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lVar = null;
        }
        g gVar = lVar.loadingView;
        LinearLayout linearLayout = gVar.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        m.r(linearLayout);
        TextView textView = gVar.loadingDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "loadingDescriptionTextView");
        m.p(textView);
        ProgressWheel progressWheel = gVar.loadingProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "loadingProgressWheel");
        m.r(progressWheel);
    }

    public final dq.b K2() {
        dq.b bVar = this.headerActions;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public final i<f> L2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m0<cr.a> m0VarF = M2().F();
        n.a(this, m0VarF);
        m0VarF.observe(this, new b());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        l lVarC = l.c(inflater);
        Intrinsics.checkNotNullExpressionValue(lVarC, "inflate(...)");
        this.binding = lVarC;
        if (lVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lVarC = null;
        }
        FrameLayout root = lVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onStart() {
        super.onStart();
        K2().i(false);
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        K2().i(true);
        super.onStop();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            br.d dVarFromBundle = br.d.fromBundle(arguments);
            f fVarM2 = M2();
            String strB = dVarFromBundle.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getFacilityId(...)");
            String strA = dVarFromBundle.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getConfirmationNumber(...)");
            fVarM2.G(strB, strA);
        }
    }
}
