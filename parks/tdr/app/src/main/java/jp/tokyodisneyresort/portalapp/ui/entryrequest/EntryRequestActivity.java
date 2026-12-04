package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import I8.q0;
import O1.r;
import U7.C1946s;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.J;
import androidx.lifecycle.M;
import androidx.lifecycle.u;
import androidx.navigation.fragment.NavHostFragment;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p070x8.P;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.o;

/* JADX INFO: compiled from: EntryRequestActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001QB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR \u0010O\u001a\b\u0012\u0004\u0012\u00020J0I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;", "LI8/q0;", "Ld7/b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "<init>", "()V", "", "O4", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "resultIntent", "", "matchedEntitlementId", "winningEntryGroupId", "G0", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "K4", "()Ldagger/android/DispatchingAndroidInjector;", "Lx7/o;", "F", "Lx7/o;", "binding", "G", "Ldagger/android/DispatchingAndroidInjector;", "N4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "H", "Lw8/d;", "P4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/P;", "I", "Lx8/P;", "M4", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "LE8/a;", "J", "LE8/a;", "S4", "()LE8/a;", "setStoreFactory", "(LE8/a;)V", "storeFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "V", "Lza/k;", "R4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "sharedStore", "LO7/l;", "W", "Q4", "()LO7/l;", "facilityType", "Landroidx/lifecycle/u;", "Lw8/t;", "X", "Landroidx/lifecycle/u;", "f3", "()Landroidx/lifecycle/u;", "requestStatusObserver", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestActivity extends q0 implements d7.b, EntryRequestConfirmFragment.b {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private o binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public P actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public E8.a storeFactory;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k sharedStore = new J(O.b(EntryRequestScreenStore.class), new b(this), new Ka.a() { // from class: W8.a
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestActivity.a5(this.a);
        }
    }, new c(null, this));

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k facilityType = l.a(new Ka.a() { // from class: W8.b
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestActivity.L4(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final u<RequestStatus> requestStatusObserver = new u() { // from class: W8.c
        public final void b(Object obj) {
            EntryRequestActivity.Z4((RequestStatus) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EntryRequestActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LP7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)Landroid/content/Intent;", "", "KEY_FACILITY_CODE", "Ljava/lang/String;", "KEY_RESULT_WINNING_SHOW_GROUP_ID", "KEY_RESULT_ENTRY_REQUEST_RESPONSE_ENTITLEMENT_ID", "KEY_RESULT_REACQUIRE_CACHE", "KEY_CATEGORY_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility) {
            C1346t.f(context, "context");
            C1346t.f(categoryType, "categoryType");
            Intent intent = new Intent(context, (Class<?>) EntryRequestActivity.class);
            if (facility != null) {
                intent.putExtra("key_facility_code", facility.a4());
            }
            intent.putExtra("key_category_type", (Serializable) jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(categoryType));
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "VM", "Landroidx/lifecycle/M;", "a", "()Landroidx/lifecycle/M;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b extends AbstractC1348v implements Ka.a<M> {
        final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final M invoke() {
            return this.a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "VM", "LH0/a;", "a", "()LH0/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class c extends AbstractC1348v implements Ka.a<H0.a> {
        final /* synthetic */ Ka.a a;
        final /* synthetic */ ComponentActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ka.a aVar, ComponentActivity componentActivity) {
            super(0);
            this.a = aVar;
            this.b = componentActivity;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final H0.a invoke() {
            H0.a aVar;
            Ka.a aVar2 = this.a;
            return (aVar2 == null || (aVar = (H0.a) aVar2.invoke()) == null) ? this.b.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final O7.l L4(EntryRequestActivity entryRequestActivity) {
        O7.l serializableExtra = entryRequestActivity.getIntent().getSerializableExtra("key_category_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.FacilityCategory");
        return serializableExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int O4() {
        r rVarB = O1.a.a(this, R.id.nav_host_fragment).B();
        if (rVarB != null) {
            return rVarB.t();
        }
        return 0;
    }

    private final O7.l Q4() {
        return (O7.l) this.facilityType.getValue();
    }

    private final EntryRequestScreenStore R4() {
        return (EntryRequestScreenStore) this.sharedStore.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(EntryRequestActivity entryRequestActivity, RequestStatus it) {
        C1346t.f(it, "it");
        if (entryRequestActivity.O4() != R.id.entryRequestConfirmFragment && it.c() == p066w8.u.FULL_SCREEN) {
            if (it.d() == s.REQUESTING) {
                entryRequestActivity.x4(entryRequestActivity);
            } else if (it.d() == s.SUCCEEDED) {
                entryRequestActivity.o();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G U4(final EntryRequestActivity entryRequestActivity, final B8.b it) {
        C1346t.f(it, "it");
        entryRequestActivity.o();
        NavHostFragment navHostFragmentM0 = entryRequestActivity.getSupportFragmentManager().m0(R.id.nav_host_fragment);
        C1346t.d(navHostFragmentM0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        r rVarB = navHostFragmentM0.w().B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.t()) : null;
        if (C1946s.D(it.getError())) {
            K.G(entryRequestActivity, null, C1946s.h(it.getError(), entryRequestActivity, false, null, 6, null), new Ka.a() { // from class: W8.g
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestActivity.V4(this.a);
                }
            });
        } else {
            int i = R.id.entryRequestTicketSelectFragment;
            if (numValueOf == null || numValueOf.intValue() != i) {
                int i2 = R.id.entryRequestSelectFragment;
                if (numValueOf == null || numValueOf.intValue() != i2) {
                    int i3 = R.id.entryRequestTimeSelectFragment;
                    if (numValueOf == null || numValueOf.intValue() != i3) {
                        int i4 = R.id.entryRequestConfirmFragment;
                        if (numValueOf == null || numValueOf.intValue() != i4) {
                            K.s(entryRequestActivity, it.getError(), new Ka.a() { // from class: W8.i
                                @Override // Ka.a
                                public final Object invoke() {
                                    return EntryRequestActivity.X4();
                                }
                            }, new Ka.a() { // from class: W8.h
                                @Override // Ka.a
                                public final Object invoke() {
                                    return EntryRequestActivity.W4(this.a, it);
                                }
                            }, null, null, false, 112, null);
                        }
                    }
                }
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G V4(EntryRequestActivity entryRequestActivity) {
        entryRequestActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(EntryRequestActivity entryRequestActivity, B8.b bVar) {
        p066w8.d dVarP4 = entryRequestActivity.P4();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarP4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z4(RequestStatus it) {
        C1346t.f(it, "it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.K.b a5(EntryRequestActivity entryRequestActivity) {
        return entryRequestActivity.S4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment.b
    public void G0(Intent resultIntent, String matchedEntitlementId, String winningEntryGroupId) {
        C1346t.f(resultIntent, "resultIntent");
        Intent intent = getIntent();
        intent.putExtra("key_result_reacquire_cache", true);
        intent.putExtra("key_result_winning_group_show_id", winningEntryGroupId);
        intent.putExtra("key_result_entry_request_response_entitlement_id", matchedEntitlementId);
        setResult(-1, getIntent());
        U7.a.d(this);
        finish();
        startActivity(resultIntent);
    }

    /* JADX INFO: renamed from: K4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return N4();
    }

    public final P M4() {
        P p = this.actionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> N4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final p066w8.d P4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final E8.a S4() {
        E8.a aVar = this.storeFactory;
        if (aVar != null) {
            return aVar;
        }
        C1346t.w("storeFactory");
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

    @Override // I8.q0
    public u<RequestStatus> f3() {
        return this.requestStatusObserver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        U7.a.e(this);
        this.binding = f.g(this, R.layout.activity_entry_request);
        C1960z0.z(R4().f(), this, new Ka.l() { // from class: W8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestActivity.T4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(R4().a(), this, new Ka.l() { // from class: W8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestActivity.U4(this.a, (B8.b) obj);
            }
        });
        C1960z0.z(R4().v1(), this, new Ka.l() { // from class: W8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestActivity.Y4((String) obj);
            }
        });
        p066w8.d.c(P4(), new ActionCreate[]{M4().B(Q4())}, null, null, 6, null);
    }
}
