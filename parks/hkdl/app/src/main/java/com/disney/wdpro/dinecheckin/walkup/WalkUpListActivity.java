package com.disney.wdpro.dinecheckin.walkup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.navigation.n0;
import androidx.navigation.o1;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.dinecheckin.checkin.a;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import gq.e;
import gq.n;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import op.f;
import op.h;
import pu.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000278B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u0015\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u0004R\u001b\u0010.\u001a\u00020)8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R(\u00100\u001a\b\u0012\u0004\u0012\u00020)0/8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/a;", "", "<init>", "()V", "Lar/b;", "state", "", "o2", "(Lar/b;)V", "r2", "p2", "l2", "", "g2", "()Ljava/lang/String;", "", "i2", "()I", "Z1", "c2", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$b;", "f2", "()Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "onUserInteraction", "onBackPressed", "idleTimeLimit", "q2", "(I)V", "n2", "Lar/d;", "viewModel$delegate", "Lkotlin/Lazy;", "j2", "()Lar/d;", "viewModel", "Lpu/i;", "activityViewModelFactory", "Lpu/i;", "Y1", "()Lpu/i;", "setActivityViewModelFactory$dinecheckin_release", "(Lpu/i;)V", "Companion", "a", "b", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListActivity.kt\ncom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,276:1\n41#2,2:277\n29#2:279\n43#2:280\n19#2,3:281\n22#2:285\n19#3:284\n*S KotlinDebug\n*F\n+ 1 WalkUpListActivity.kt\ncom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity\n*L\n64#1:277,2\n64#1:279\n64#1:280\n45#1:281,3\n45#1:285\n45#1:284\n*E\n"})
public final class WalkUpListActivity extends a {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = e.c(new Function0() { // from class: ar.a
        public final Object invoke() {
            return WalkUpListActivity.s2(this.a);
        }
    });
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "LIST", "WAIT_TIME", "CANCEL", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        LIST,
        WAIT_TIME,
        CANCEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.WAIT_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 WalkUpListActivity.kt\ncom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity\n*L\n1#1,43:1\n64#2:44\n*E\n"})
    public static final class d<T> implements s0 {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            WalkUpListActivity.this.o2((ar.b) t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String Z1() {
        return getIntent().getStringExtra("WALK_UP_COMPLETION_DEEP_LINK_KEY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String c2() {
        return getIntent().getStringExtra("WALK_UP_CONFIRMATION_NUMBER_KEY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final b f2() {
        Serializable serializableExtra = getIntent().getSerializableExtra("WALK_UP_DESTINATION_ID_KEY");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity.Destination");
        return (b) serializableExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String g2() {
        return getIntent().getStringExtra("WALK_UP_FACILITY_ID_KEY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int i2() {
        getIntent();
        P1();
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void l2() throws NoWhenBranchMatchedException {
        n0 n0VarA = androidx.navigation.b.a(this, op.d.walk_up_activity_nav_host_fragment);
        o1 o1VarB = n0VarA.y().b(f.walk_up_list_navigation);
        int i = c.$EnumSwitchMapping$0[f2().ordinal()];
        if (i == 1) {
            dr.e.a aVar = new dr.e.a(getIntent().getIntExtra("WALK_UP_PARTY_SIZE_KEY", 0));
            o1VarB.W(op.d.walkUpListFragment);
            n0VarA.f0(o1VarB, aVar.a().b());
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String strG2 = g2();
            String strC2 = c2();
            o1VarB.W(op.d.cancelFragment);
            if (strG2 == null || strC2 == null) {
                return;
            }
            n0VarA.f0(o1VarB, new br.d.a(strG2, strC2).a().c());
            return;
        }
        String strG3 = g2();
        int iI2 = i2();
        String strZ1 = Z1();
        o1VarB.W(op.d.waitTimeFragment);
        if (strG3 != null) {
            gr.e.a aVar2 = new gr.e.a(strG3, iI2);
            aVar2.b(strZ1);
            n0VarA.f0(o1VarB, aVar2.a().d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o2(ar.b state) {
        if (state instanceof ar.b.a) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p2() {
        if (f2() == b.CANCEL) {
            overridePendingTransition(op.a.dine_check_in_fade_in, op.a.do_nothing);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r2() {
        if (f2() != b.CANCEL) {
            getTheme().applyStyle(h.DineSwipeToDismissActivityTheme, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ar.d s2(WalkUpListActivity walkUpListActivity) {
        walkUpListActivity.Y1();
        return (ar.d) v1.d(walkUpListActivity, (u1.c) null).a(ar.d.class);
    }

    public final i<ar.d> Y1() {
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.checkin.a
    public void finish() {
        super.finish();
        if (f2() == b.CANCEL) {
            overridePendingTransition(op.a.do_nothing, op.a.dine_check_in_fade_out);
        }
    }

    public final ar.d j2() {
        return (ar.d) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n2() {
        com.disney.wdpro.aligator.c cVar;
        String strZ1 = Z1();
        if (strZ1 != null && !StringsKt.isBlank(strZ1) && (cVar = this.navigator) != null) {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            g0.d(cVar, applicationContext, strZ1);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        j2().G(requestCode, resultCode);
    }

    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List listE0;
        Fragment fragmentJ0 = getSupportFragmentManager().J0();
        if (!(((fragmentJ0 == null || (childFragmentManager = fragmentJ0.getChildFragmentManager()) == null || (listE0 = childFragmentManager.E0()) == null) ? null : (Fragment) listE0.get(0)) instanceof WaitTimeFragment)) {
            super.onBackPressed();
        } else {
            getToolbar().p();
            j2().F();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.checkin.a
    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        setRequestedOrientation(1);
        r2();
        super.onCreate(savedInstanceState);
        p2();
        setContentView(op.e.dine_check_in_walk_up_list_activity_layout);
        l2();
        m0<ar.b> stateLiveData = j2().getStateLiveData();
        n.a(this, stateLiveData);
        stateLiveData.observe(this, new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        j2().I();
    }

    public final void q2(int idleTimeLimit) {
        j2().K(idleTimeLimit);
    }
}
