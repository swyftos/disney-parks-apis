package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import B8.b;
import D8.LocationState;
import I8.q0;
import O7.N;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p070x8.C1802o3;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;
import w7.U;
import x7.p0;

/* JADX INFO: compiled from: PremierAccessActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010.\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010\u0004\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010\u0006\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Ljava/util/Date;", "nextSelectionTime", "", "entitlementId", "Landroid/content/Intent;", "K4", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/Date;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "H4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lx7/p0;", "G", "Lx7/p0;", "binding", "Lw8/d;", "H", "Lw8/d;", "J4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lx8/o3;", "I", "Lx8/o3;", "G4", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "J", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "L4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "store", "V", "Lza/k;", "I4", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "W", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private p0 binding;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore store;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k categoryType = l.a(new Ka.a() { // from class: ia.d
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessActivity.F4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PremierAccessActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "category", "LP7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)Landroid/content/Intent;", "", "KEY_CATEGORY_TYPE", "Ljava/lang/String;", "KEY_RESULT_OFFERED_ENTITLEMENT_ID", "KEY_RESULT_OFFERED_NEXT_SELECTION_TIME", "KEY_IS_VISIBLE_PREMIER_ACCESS_SNACK_BAR_TITLE", "KEY_FACILITY_CODE", "KEY_PARK_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, int i, Object obj) {
            if ((i & 4) != 0) {
                aVar = null;
            }
            return companion.a(context, bVar, aVar);
        }

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b category, P7.a facility) {
            C1346t.f(context, "context");
            C1346t.f(category, "category");
            Intent intent = new Intent(context, (Class<?>) PremierAccessActivity.class);
            intent.putExtra("KEY_CATEGORY_TYPE", category);
            if (facility != null) {
                intent.putExtra("KEY_FACILITY_CODE", facility.a4());
                intent.putExtra("KEY_PARK_TYPE", (Serializable) facility.K6());
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PremierAccessActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b F4(PremierAccessActivity premierAccessActivity) {
        Serializable serializableExtra = premierAccessActivity.getIntent().getSerializableExtra("KEY_CATEGORY_TYPE");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.CategoryType");
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) serializableExtra;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b I4() {
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.categoryType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Intent K4(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, Date nextSelectionTime, String entitlementId) {
        String string;
        Intent intent = new Intent();
        if ((categoryType == null ? -1 : b.a[categoryType.ordinal()]) == 1) {
            intent.putExtra("key_is_visible_premier_access_snack_bar_title", false);
            string = getString(R.string.label_premier_access_show_ticketing_confirm_submit_notify);
        } else if (nextSelectionTime != null) {
            int i = R.string.label_premier_access_ticketing_confirm_submit_notify;
            String string2 = getString(R.string.label_premier_access_ticket_next_selection_time);
            C1346t.e(string2, "getString(...)");
            string = getString(i, M.a(nextSelectionTime, string2));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G M4(PremierAccessActivity premierAccessActivity, q qVar) {
        premierAccessActivity.setResult(-1, premierAccessActivity.K4((jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) premierAccessActivity.L4().c().e(), (Date) qVar.a(), (String) qVar.b()));
        U uX2 = premierAccessActivity.X2();
        h8.d dVar = (h8.d) premierAccessActivity.L4().e().e();
        uX2.Z(dVar != null ? dVar.G4() : null);
        premierAccessActivity.X2().w1("DisneyPremierAccess_Get");
        w7.d dVar2 = w7.d.a;
        h8.d dVar3 = (h8.d) premierAccessActivity.L4().e().e();
        dVar2.d(premierAccessActivity, dVar3 != null ? dVar3.L4() : null);
        premierAccessActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(PremierAccessActivity premierAccessActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            premierAccessActivity.x4(premierAccessActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            premierAccessActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(PremierAccessActivity premierAccessActivity, B8.b it) {
        C1346t.f(it, "it");
        premierAccessActivity.o();
        return G.a;
    }

    public final C1802o3 G4() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> H4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final p066w8.d J4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final PremierAccessScreenStore L4() {
        PremierAccessScreenStore premierAccessScreenStore = this.store;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    public dagger.android.a<Object> f() {
        return H4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = f.g(this, R.layout.activity_premier_access);
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_CATEGORY_TYPE", I4());
        U7.a.a(this, R.id.nav_host_fragment).h0(R.navigation.nav_graph_premier_access, bundle);
        C1960z0.z(L4().G1(), this, new Ka.l() { // from class: ia.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessActivity.M4(this.a, (q) obj);
            }
        });
        N serializableExtra = getIntent().getSerializableExtra("KEY_PARK_TYPE");
        N parkType = serializableExtra instanceof N ? serializableExtra : null;
        if (parkType == null && (parkType = ((LocationState) Y2().getStore().b()).getParkType()) == null) {
            parkType = N.b;
        }
        p066w8.d.c(J4(), new ActionCreate[]{G4().Z(getIntent().getStringExtra("KEY_FACILITY_CODE"), parkType, I4())}, null, null, 6, null);
        C1960z0.z(L4().f(), this, new Ka.l() { // from class: ia.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessActivity.N4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(L4().a(), this, new Ka.l() { // from class: ia.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessActivity.O4(this.a, (b) obj);
            }
        });
    }
}
