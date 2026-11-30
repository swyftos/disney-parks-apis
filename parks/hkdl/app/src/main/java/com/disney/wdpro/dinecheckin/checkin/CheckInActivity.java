package com.disney.wdpro.dinecheckin.checkin;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragment;
import com.disney.wdpro.dinecheckin.error.CheckInErrorFragment;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment;
import gq.e;
import gq.m;
import gq.n;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.f;
import pq.k;
import pu.i;
import qp.d;
import qp.j;
import sp.ShowErrorBannerModelWrapper;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0004J\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0004J\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u001d\u0010$\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010?\u001a\b\u0012\u0004\u0012\u00020*0>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/a;", "", "<init>", "()V", "Lsp/a;", "state", "", "o2", "(Lsp/a;)V", "f2", "d1", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "s2", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onRestoreInstanceState", "outState", "onSaveInstanceState", "r2", "", "facilityId", "t2", "(Ljava/lang/String;)V", "g2", "i2", "onBackPressed", "onUserInteraction", "confirmationNumber", "c2", "(Ljava/lang/String;Ljava/lang/String;)V", "Lpq/k$a;", "model", "q2", "(Lpq/k$a;)V", "Lqp/j;", "activityViewModel$delegate", "Lkotlin/Lazy;", "l2", "()Lqp/j;", "activityViewModel", "", "isBackButtonEnabled", "Z", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lyp/a;", "binding", "Lyp/a;", "Lqp/e;", "actionsActivity", "Lqp/e;", "j2", "()Lqp/e;", "setActionsActivity", "(Lqp/e;)V", "Lpu/i;", "activityViewModelFactory", "Lpu/i;", "n2", "()Lpu/i;", "setActivityViewModelFactory$dinecheckin_release", "(Lpu/i;)V", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInActivity.kt\ncom/disney/wdpro/dinecheckin/checkin/CheckInActivity\n+ 2 BundleExt.kt\ncom/disney/wdpro/fnb/commons/util/BundleExtKt\n+ 3 IntentExt.kt\ncom/disney/wdpro/fnb/commons/util/IntentExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 6 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,253:1\n16#2,4:254\n10#3,4:258\n1#4:262\n41#5,2:263\n29#5:265\n43#5:266\n19#5,3:267\n22#5:271\n19#6:270\n*S KotlinDebug\n*F\n+ 1 CheckInActivity.kt\ncom/disney/wdpro/dinecheckin/checkin/CheckInActivity\n*L\n60#1:254,4\n61#1:258,4\n81#1:263,2\n81#1:265\n81#1:266\n46#1:267,3\n46#1:271\n46#1:270\n*E\n"})
public final class CheckInActivity extends a {
    private yp.a binding;
    private CheckInSession checkInSession;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activityViewModel = e.c(new Function0() { // from class: qp.g
        public final Object invoke() {
            return CheckInActivity.Z1(this.a);
        }
    });
    private boolean isBackButtonEnabled = true;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[hq.b.values().length];
            try {
                iArr[hq.b.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hq.b.WALK_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 CheckInActivity.kt\ncom/disney/wdpro/dinecheckin/checkin/CheckInActivity\n*L\n1#1,43:1\n81#2:44\n*E\n"})
    public static final class c<T> implements s0 {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            CheckInActivity.this.o2((sp.a) t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j Z1(CheckInActivity checkInActivity) {
        checkInActivity.n2();
        return (j) v1.d(checkInActivity, (u1.c) null).a(j.class);
    }

    private final void d1() {
        yp.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        LinearLayout linearLayout = aVar.loadingView.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        m.p(linearLayout);
        this.isBackButtonEnabled = true;
    }

    private final void f2() {
        yp.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        LinearLayout linearLayout = aVar.loadingView.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        m.r(linearLayout);
        this.isBackButtonEnabled = false;
    }

    private final j l2() {
        return (j) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o2(sp.a state) {
        d dVar;
        if (state instanceof sp.a.b) {
            this.isBackButtonEnabled = ((sp.a.b) state).a();
            return;
        }
        if (state instanceof sp.a.f) {
            if (((sp.a.f) state).getShow()) {
                f2();
                return;
            } else {
                d1();
                return;
            }
        }
        if (state instanceof sp.a.e) {
            ShowErrorBannerModelWrapper showErrorBannerModelWrapperA = ((sp.a.e) state).a();
            j2();
            showErrorBannerModelWrapperA.getMessage();
            showErrorBannerModelWrapperA.getTitle();
            com.disney.wdpro.support.dialog.c.c cVar = com.disney.wdpro.support.dialog.c.c.LEGACY_ALERT;
            showErrorBannerModelWrapperA.getEnableRetry();
            showErrorBannerModelWrapperA.getListener();
            throw null;
        }
        if (state instanceof sp.a.g) {
            l2().X();
            return;
        }
        if (state instanceof sp.a.C0127a) {
            Fragment fragmentA = mv.j.a(getSupportFragmentManager());
            dVar = fragmentA instanceof d ? (d) fragmentA : null;
            if (dVar != null) {
                dVar.Y0();
            }
            l2().X();
            return;
        }
        if (!(state instanceof sp.a.d)) {
            if (state instanceof sp.a.c) {
                Fragment fragmentA2 = mv.j.a(getSupportFragmentManager());
                dVar = fragmentA2 instanceof d ? (d) fragmentA2 : null;
                if (dVar != null) {
                    dVar.B0(((sp.a.c) state).getError());
                }
                l2().f0();
                return;
            }
            return;
        }
        d dVarA = mv.j.a(getSupportFragmentManager());
        d dVar2 = dVarA instanceof d ? dVarA : null;
        if (dVar2 != null) {
            dVar2.B0(((sp.a.d) state).getError());
        }
        ShowErrorBannerModelWrapper model = ((sp.a.d) state).getModel();
        j2();
        model.getMessage();
        model.getTitle();
        com.disney.wdpro.support.dialog.c.c cVar2 = com.disney.wdpro.support.dialog.c.c.LEGACY_ALERT;
        model.getEnableRetry();
        model.getListener();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p2(View view, MotionEvent motionEvent) {
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return true;
    }

    private final void s2(CheckInSession checkInSession) {
        long lastUserInteractionMillis = checkInSession.getLastUserInteractionMillis();
        if (lastUserInteractionMillis != -1) {
            l2().q0(lastUserInteractionMillis);
        }
    }

    public final void c2(String facilityId, String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        l2().W(facilityId, confirmationNumber);
    }

    public final void g2() {
        l2().Z();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.a
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.STACK;
    }

    public final void i2() {
        l2().X();
    }

    public final qp.e j2() {
        Intrinsics.throwUninitializedPropertyAccessException("actionsActivity");
        return null;
    }

    public final i<j> n2() {
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List listE0;
        if (this.isBackButtonEnabled) {
            Fragment fragmentJ0 = getSupportFragmentManager().J0();
            Fragment fragment = (fragmentJ0 == null || (childFragmentManager = fragmentJ0.getChildFragmentManager()) == null || (listE0 = childFragmentManager.E0()) == null) ? null : (Fragment) listE0.get(0);
            if (fragment != null) {
                if (fragment instanceof QuestionnaireFragment) {
                    CheckInSession checkInSession = this.checkInSession;
                    if ((checkInSession != null ? checkInSession.getQuestionnaireType() : null) == hq.b.CHECK_IN) {
                        l2().w0();
                    } else if (fragment instanceof CheckInConfirmationFragment) {
                        j jVarL2 = l2();
                        jVarL2.v0();
                        jVarL2.Y();
                    } else {
                        j jVarL3 = l2();
                        jVarL3.v0();
                        jVarL3.Y();
                    }
                } else if ((fragment instanceof CheckInConfirmationFragment) || (fragment instanceof CheckInErrorFragment)) {
                    j jVarL4 = l2();
                    jVarL4.v0();
                    jVarL4.Y();
                } else {
                    l2().v0();
                }
            }
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.checkin.a
    protected void onCreate(Bundle savedInstanceState) {
        CheckInSession checkInSession;
        Parcelable parcelable;
        CheckInSession checkInSession2;
        Parcelable parcelable2;
        yp.a aVar = null;
        if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable2 = (Parcelable) savedInstanceState.getParcelable("CHECK_IN_SESSION_KEY", CheckInSession.class);
            } else {
                Parcelable parcelable3 = savedInstanceState.getParcelable("CHECK_IN_SESSION_KEY");
                if (!(parcelable3 instanceof CheckInSession)) {
                    parcelable3 = null;
                }
                parcelable2 = (CheckInSession) parcelable3;
            }
            checkInSession = (CheckInSession) parcelable2;
        } else {
            checkInSession = null;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra("CHECK_IN_SESSION_KEY", CheckInSession.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra("CHECK_IN_SESSION_KEY");
            if (!(parcelableExtra instanceof CheckInSession)) {
                parcelableExtra = null;
            }
            parcelable = (CheckInSession) parcelableExtra;
        }
        CheckInSession checkInSession3 = (CheckInSession) parcelable;
        if (checkInSession != null) {
            checkInSession3 = checkInSession;
        }
        this.checkInSession = checkInSession3;
        if (checkInSession3 == null) {
            finish();
            return;
        }
        super.onCreate(savedInstanceState);
        if (checkInSession != null && (checkInSession2 = this.checkInSession) != null) {
            if (!checkInSession2.Q()) {
                checkInSession2 = null;
            }
            if (checkInSession2 != null) {
                l2().o0(checkInSession2);
            }
        }
        yp.a aVarC = yp.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        setContentView(aVarC.getRoot());
        yp.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        aVar2.loadingView.loadingDescriptionTextView.setText(l2().s0());
        yp.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar3;
        }
        aVar.loadingView.loadingLinearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: qp.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CheckInActivity.p2(view, motionEvent);
            }
        });
        androidx.navigation.b.a(this, op.d.check_in_nav_host_fragment).c0(f.check_in_navigation);
        m0<sp.a> m0VarB0 = l2().b0();
        n.a(this, m0VarB0);
        m0VarB0.observe(this, new c());
        s2(checkInSession3);
        l2().a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState);
        l2().g0(savedInstanceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        outState.putParcelable("CHECK_IN_SESSION_KEY", this.checkInSession);
        l2().h0(outState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        l2().j0();
    }

    public final void q2(k.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        k kVar = new k(model);
        kVar.show(getSupportFragmentManager(), kVar.getTag());
    }

    public final void r2() {
        CheckInSession checkInSession = this.checkInSession;
        hq.b questionnaireType = checkInSession != null ? checkInSession.getQuestionnaireType() : null;
        int i = questionnaireType == null ? -1 : b.$EnumSwitchMapping$0[questionnaireType.ordinal()];
        if (i == 1) {
            l2().r0();
        } else {
            if (i != 2) {
                return;
            }
            l2().t0();
        }
    }

    public final void t2(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        l2().y0(facilityId);
    }
}
