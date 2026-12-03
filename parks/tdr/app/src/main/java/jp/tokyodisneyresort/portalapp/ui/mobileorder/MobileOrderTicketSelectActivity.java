package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import I8.q0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.Q;
import d7.b;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.Q1;
import p071x9.C1884q;
import p079za.k;
import p079za.l;
import x7.T;

/* JADX INFO: compiled from: MobileOrderTicketSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001d\u00103\u001a\u0004\u0018\u00010.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001d\u0010;\u001a\u0004\u0018\u00010.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b:\u00102¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderTicketSelectActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lx7/T;", "F", "Lx7/T;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "G", "Ldagger/android/DispatchingAndroidInjector;", "G4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lx8/Q1;", "H", "Lx8/Q1;", "F4", "()Lx8/Q1;", "setActionCreator", "(Lx8/Q1;)V", "actionCreator", "Lw8/d;", "I", "Lw8/d;", "H4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "", "J", "Lza/k;", "I4", "()Ljava/lang/String;", "facilityCode", "", "V", "K4", "()I", "previousTicketNum", "W", "J4", "orderId", "X", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MobileOrderTicketSelectActivity extends q0 implements b {

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private T binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public Q1 actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k facilityCode = l.a(new Ka.a() { // from class: x9.f
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderTicketSelectActivity.E4(this.a);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k previousTicketNum = l.a(new Ka.a() { // from class: x9.g
        @Override // Ka.a
        public final Object invoke() {
            return Integer.valueOf(MobileOrderTicketSelectActivity.M4(this.a));
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k orderId = l.a(new Ka.a() { // from class: x9.h
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderTicketSelectActivity.L4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileOrderTicketSelectActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderTicketSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "facilityCode", "", "previousTicketSelectedNum", "orderId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/content/Intent;", "KEY_RESULT_SELECTED_TICKETS", "Ljava/lang/String;", "KEY_FACILITY_CODE", "KEY_PREVIOUS_TICKET_SELECTED_NUM", "KEY_ORDER_ID", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String facilityCode, int previousTicketSelectedNum, String orderId) {
            C1346t.f(context, "context");
            C1346t.f(facilityCode, "facilityCode");
            C1346t.f(orderId, "orderId");
            Intent intent = new Intent(context, (Class<?>) MobileOrderTicketSelectActivity.class);
            intent.putExtra("key_facility_code", facilityCode);
            intent.putExtra("key_previous_ticket_selected_num", previousTicketSelectedNum);
            intent.putExtra("key_order_id", orderId);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String E4(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
        return mobileOrderTicketSelectActivity.getIntent().getStringExtra("key_facility_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String L4(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
        return mobileOrderTicketSelectActivity.getIntent().getStringExtra("key_order_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int M4(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
        return mobileOrderTicketSelectActivity.getIntent().getIntExtra("key_previous_ticket_selected_num", 0);
    }

    public final Q1 F4() {
        Q1 q1 = this.actionCreator;
        if (q1 != null) {
            return q1;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> G4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final d H4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final String I4() {
        return (String) this.facilityCode.getValue();
    }

    public final String J4() {
        return (String) this.orderId.getValue();
    }

    public final int K4() {
        return ((Number) this.previousTicketNum.getValue()).intValue();
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public dagger.android.a<Object> f() {
        return G4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U7.a.d(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = f.g(this, R.layout.activity_mobile_order_ticket_select);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        Q qR = supportFragmentManager.r();
        qR.p(R.id.fragment_container_view, new C1884q());
        qR.i();
        U7.a.e(this);
        d.c(H4(), new ActionCreate[]{F4().f(getIntent().getStringExtra("key_facility_code"))}, null, null, 6, null);
        X2().w1("MobileOrder_TicketSelect");
        w7.d.a.k(this, w7.b.h2);
    }
}
