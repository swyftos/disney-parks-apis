package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import A8.b;
import H8.p0;
import L7.N;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC5031p0;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5707a;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: PremierAccessActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010/\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010\u0004\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001b\u0010\u0006\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001d\u0010H\u001a\u0004\u0018\u00010D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010G¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Ljava/util/Date;", "nextSelectionTime", "", "entitlementId", "Landroid/content/Intent;", "J4", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/Date;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "G4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lt7/p0;", "F", "Lt7/p0;", "binding", "Lv8/d;", "G", "Lv8/d;", "I4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw8/O3;", "H", "Lw8/O3;", "F4", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "K4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "store", "J", "Lza/k;", "H4", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "Lsa/n;", "V", "L4", "()Lsa/n;", "transitionType", "W", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private AbstractC5031p0 binding;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore store;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k categoryType = l.a(new Ka.a() { // from class: ha.d
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessActivity.E4(this.f34206a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: ha.e
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessActivity.P4(this.f34208a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PremierAccessActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "category", "LM7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LM7/a;)Landroid/content/Intent;", "", "KEY_CATEGORY_TYPE", "Ljava/lang/String;", "KEY_RESULT_OFFERED_ENTITLEMENT_ID", "KEY_RESULT_OFFERED_NEXT_SELECTION_TIME", "KEY_IS_VISIBLE_PREMIER_ACCESS_SNACK_BAR_TITLE", "KEY_FACILITY_CODE", "KEY_PARK_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar = null;
            }
            return companion.a(context, bVar, aVar);
        }

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b category, M7.a facility) {
            C4448t.f(context, "context");
            C4448t.f(category, "category");
            Intent intent = new Intent(context, (Class<?>) PremierAccessActivity.class);
            intent.putExtra("KEY_CATEGORY_TYPE", category);
            intent.putExtra("key_transition_type", n.e.f51692b);
            if (facility != null) {
                intent.putExtra("KEY_FACILITY_CODE", facility.a4());
                intent.putExtra("KEY_PARK_TYPE", facility.getParkType());
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PremierAccessActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46098a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f46098a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b E4(PremierAccessActivity premierAccessActivity) {
        Serializable serializableExtra = premierAccessActivity.getIntent().getSerializableExtra("KEY_CATEGORY_TYPE");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.CategoryType");
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) serializableExtra;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b H4() {
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.categoryType.getValue();
    }

    private final Intent J4(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, Date nextSelectionTime, String entitlementId) {
        String string;
        Intent intent = new Intent();
        if ((categoryType == null ? -1 : b.f46098a[categoryType.ordinal()]) == 1) {
            intent.putExtra("key_is_visible_premier_access_snack_bar_title", false);
            string = getString(R$string.label_premier_access_show_ticketing_confirm_submit_notify);
        } else if (nextSelectionTime != null) {
            int i10 = R$string.label_premier_access_ticketing_confirm_submit_notify;
            String string2 = getString(R$string.label_premier_access_ticket_next_selection_time);
            C4448t.e(string2, "getString(...)");
            string = getString(i10, O.a(nextSelectionTime, string2));
        } else {
            string = null;
        }
        if (string != null) {
            intent.putExtra("key_offered_next_selection_time", string);
        }
        if (entitlementId != null) {
            intent.putExtra("key_offered_entitlement_id", entitlementId);
        }
        intent.putExtra("key_web_view_action", "PREMIER_ACCESS");
        return intent;
    }

    private final n L4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M4(PremierAccessActivity premierAccessActivity, q qVar) {
        premierAccessActivity.setResult(-1, premierAccessActivity.J4(premierAccessActivity.K4().c().e(), (Date) qVar.a(), (String) qVar.b()));
        U uW2 = premierAccessActivity.W2();
        p088g8.d dVarE = premierAccessActivity.K4().e().e();
        uW2.Z(dVarE != null ? dVarE.G4() : null);
        U.x1(premierAccessActivity.W2(), "DisneyPremierAccess_Get", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        p088g8.d dVarE2 = premierAccessActivity.K4().e().e();
        c4877d.d(premierAccessActivity, dVarE2 != null ? dVarE2.getFacility() : null);
        premierAccessActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(PremierAccessActivity premierAccessActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            premierAccessActivity.v4(premierAccessActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            premierAccessActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(PremierAccessActivity premierAccessActivity, A8.b it) {
        C4448t.f(it, "it");
        premierAccessActivity.q();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n P4(PremierAccessActivity premierAccessActivity) {
        Object serializableExtra;
        Intent intent = premierAccessActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
    }

    public final O3 F4() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> G4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final p283v8.d I4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final PremierAccessScreenStore K4() {
        PremierAccessScreenStore premierAccessScreenStore = this.store;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5031p0 abstractC5031p0 = this.binding;
        if (abstractC5031p0 == null) {
            C4448t.w("binding");
            abstractC5031p0 = null;
        }
        return abstractC5031p0.o();
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return G4();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (AbstractC5031p0) f.g(this, R$layout.activity_premier_access);
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_CATEGORY_TYPE", H4());
        C5707a.a(this, R$id.nav_host_fragment).h0(R$navigation.nav_graph_premier_access, bundle);
        A0.z(K4().G1(), this, new Ka.l() { // from class: ha.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessActivity.M4(this.f34196a, (q) obj);
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("KEY_PARK_TYPE");
        N parkType = serializableExtra instanceof N ? (N) serializableExtra : null;
        if (parkType == null && (parkType = X2().getStore().b().getParkType()) == null) {
            parkType = N.TDL;
        }
        p283v8.d.c(I4(), new ActionCreate[]{F4().Y(getIntent().getStringExtra("KEY_FACILITY_CODE"), parkType, H4())}, null, null, 6, null);
        A0.z(K4().f(), this, new Ka.l() { // from class: ha.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessActivity.N4(this.f34199a, (RequestStatus) obj);
            }
        });
        A0.z(K4().a(), this, new Ka.l() { // from class: ha.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessActivity.O4(this.f34203a, (b) obj);
            }
        });
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.c(this);
        }
    }
}
