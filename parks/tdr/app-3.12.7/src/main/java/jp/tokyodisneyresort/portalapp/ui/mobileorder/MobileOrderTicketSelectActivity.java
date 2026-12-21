package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import H8.p0;
import Z6.b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.Q;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.T;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.C5488b2;
import p297w9.C5644q;
import p311xa.C5707a;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: MobileOrderTicketSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001d\u00103\u001a\u0004\u0018\u00010.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001d\u0010;\u001a\u0004\u0018\u00010.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b:\u00102¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderTicketSelectActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lt7/T;", "E", "Lt7/T;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "E4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/b2;", "G", "Lw8/b2;", "D4", "()Lw8/b2;", "setActionCreator", "(Lw8/b2;)V", "actionCreator", "Lv8/d;", "H", "Lv8/d;", "F4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "", "I", "Lza/k;", "G4", "()Ljava/lang/String;", "facilityCode", "", "J", "I4", "()I", "previousTicketNum", "V", "H4", "orderId", "W", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MobileOrderTicketSelectActivity extends p0 implements b {

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private T binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public C5488b2 actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k facilityCode = l.a(new Ka.a() { // from class: w9.f
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderTicketSelectActivity.C4(this.f59847a);
        }
    });

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k previousTicketNum = l.a(new Ka.a() { // from class: w9.g
        @Override // Ka.a
        public final Object invoke() {
            return Integer.valueOf(MobileOrderTicketSelectActivity.K4(this.f59850a));
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k orderId = l.a(new Ka.a() { // from class: w9.h
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderTicketSelectActivity.J4(this.f59851a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileOrderTicketSelectActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderTicketSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "facilityCode", "", "previousTicketSelectedNum", "orderId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/content/Intent;", "KEY_RESULT_SELECTED_TICKETS", "Ljava/lang/String;", "KEY_FACILITY_CODE", "KEY_PREVIOUS_TICKET_SELECTED_NUM", "KEY_ORDER_ID", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String facilityCode, int previousTicketSelectedNum, String orderId) {
            C4448t.f(context, "context");
            C4448t.f(facilityCode, "facilityCode");
            C4448t.f(orderId, "orderId");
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
    public static final String C4(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
        return mobileOrderTicketSelectActivity.getIntent().getStringExtra("key_facility_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J4(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
        return mobileOrderTicketSelectActivity.getIntent().getStringExtra("key_order_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int K4(MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity) {
        return mobileOrderTicketSelectActivity.getIntent().getIntExtra("key_previous_ticket_selected_num", 0);
    }

    public final C5488b2 D4() {
        C5488b2 c5488b2 = this.actionCreator;
        if (c5488b2 != null) {
            return c5488b2;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> E4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final d F4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final String G4() {
        return (String) this.facilityCode.getValue();
    }

    public final String H4() {
        return (String) this.orderId.getValue();
    }

    public final int I4() {
        return ((Number) this.previousTicketNum.getValue()).intValue();
    }

    @Override // H8.p0
    public View U2() {
        T t10 = this.binding;
        if (t10 == null) {
            C4448t.w("binding");
            t10 = null;
        }
        View viewO = t10.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return E4();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C5707a.d(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (T) f.g(this, R$layout.activity_mobile_order_ticket_select);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        Q qR = supportFragmentManager.r();
        qR.p(R$id.fragment_container_view, new C5644q());
        qR.i();
        C5707a.e(this);
        d.c(F4(), new ActionCreate[]{D4().e(getIntent().getStringExtra("key_facility_code"))}, null, null, 6, null);
        U.x1(W2(), "MobileOrder_TicketSelect", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.MOBILE_ORDER_TICKET_SELECT);
    }
}
