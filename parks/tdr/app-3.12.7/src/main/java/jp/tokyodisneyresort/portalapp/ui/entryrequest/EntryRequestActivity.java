package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import H8.p0;
import L7.EnumC1451l;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.p013lifecycle.J;
import androidx.p013lifecycle.K;
import androidx.p013lifecycle.M;
import androidx.p013lifecycle.u;
import androidx.view.ComponentActivity;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import kotlin.C1653a;
import kotlin.r;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p256t7.AbstractC5021o;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.P;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5742s;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: EntryRequestActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001QB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR \u0010O\u001a\b\u0012\u0004\u0012\u00020J0I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;", "LH8/p0;", "LZ6/b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "<init>", "()V", "", "M4", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "resultIntent", "", "matchedEntitlementId", "winningEntryGroupId", "G0", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "I4", "()Ldagger/android/DispatchingAndroidInjector;", "Lt7/o;", "E", "Lt7/o;", "binding", "F", "Ldagger/android/DispatchingAndroidInjector;", "L4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "G", "Lv8/d;", "N4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/P;", "H", "Lw8/P;", "K4", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "LD8/a;", "I", "LD8/a;", "Q4", "()LD8/a;", "setStoreFactory", "(LD8/a;)V", "storeFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "J", "Lza/k;", "P4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "sharedStore", "LL7/l;", "V", "O4", "()LL7/l;", "facilityType", "Landroidx/lifecycle/u;", "Lv8/u;", "W", "Landroidx/lifecycle/u;", "e3", "()Landroidx/lifecycle/u;", "requestStatusObserver", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestActivity extends p0 implements Z6.b, EntryRequestConfirmFragment.b {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC5021o binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public D8.a storeFactory;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k sharedStore = new J(O.b(EntryRequestScreenStore.class), new b(this), new Ka.a() { // from class: V8.a
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestActivity.Y4(this.f12264a);
        }
    }, new c(null, this));

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k facilityType = l.a(new Ka.a() { // from class: V8.b
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestActivity.J4(this.f12267a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final u<RequestStatus> requestStatusObserver = new u() { // from class: V8.c
        @Override // androidx.p013lifecycle.u
        public final void b(Object obj) {
            EntryRequestActivity.X4((RequestStatus) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EntryRequestActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LM7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LM7/a;)Landroid/content/Intent;", "", "KEY_FACILITY_CODE", "Ljava/lang/String;", "KEY_RESULT_WINNING_SHOW_GROUP_ID", "KEY_RESULT_ENTRY_REQUEST_RESPONSE_ENTITLEMENT_ID", "KEY_RESULT_REACQUIRE_CACHE", "KEY_CATEGORY_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, M7.a facility) {
            C4448t.f(context, "context");
            C4448t.f(categoryType, "categoryType");
            Intent intent = new Intent(context, (Class<?>) EntryRequestActivity.class);
            if (facility != null) {
                intent.putExtra("key_facility_code", facility.a4());
            }
            intent.putExtra("key_category_type", jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(categoryType));
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "VM", "Landroidx/lifecycle/M;", "a", "()Landroidx/lifecycle/M;"}, k = 3, mv = {2, 1, 0})
    public static final class b extends AbstractC4450v implements Ka.a<M> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f43820a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ComponentActivity componentActivity) {
            super(0);
            this.f43820a = componentActivity;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final M invoke() {
            return this.f43820a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "VM", "LG0/a;", "a", "()LG0/a;"}, k = 3, mv = {2, 1, 0})
    public static final class c extends AbstractC4450v implements Ka.a<G0.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ka.a f43821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f43822b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ka.a aVar, ComponentActivity componentActivity) {
            super(0);
            this.f43821a = aVar;
            this.f43822b = componentActivity;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final G0.a invoke() {
            G0.a aVar;
            Ka.a aVar2 = this.f43821a;
            return (aVar2 == null || (aVar = (G0.a) aVar2.invoke()) == null) ? this.f43822b.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC1451l J4(EntryRequestActivity entryRequestActivity) {
        Serializable serializableExtra = entryRequestActivity.getIntent().getSerializableExtra("key_category_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.FacilityCategory");
        return (EnumC1451l) serializableExtra;
    }

    private final int M4() {
        r rVarB = C1653a.a(this, R$id.nav_host_fragment).B();
        if (rVarB != null) {
            return rVarB.getId();
        }
        return 0;
    }

    private final EnumC1451l O4() {
        return (EnumC1451l) this.facilityType.getValue();
    }

    private final EntryRequestScreenStore P4() {
        return (EntryRequestScreenStore) this.sharedStore.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(EntryRequestActivity entryRequestActivity, RequestStatus it) {
        C4448t.f(it, "it");
        if (entryRequestActivity.M4() != R$id.entryRequestConfirmFragment && it.c() == v.FULL_SCREEN) {
            if (it.d() == t.REQUESTING) {
                entryRequestActivity.v4(entryRequestActivity);
            } else if (it.d() == t.SUCCEEDED) {
                entryRequestActivity.q();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(final EntryRequestActivity entryRequestActivity, final A8.b it) {
        C4448t.f(it, "it");
        entryRequestActivity.q();
        Fragment fragmentM0 = entryRequestActivity.getSupportFragmentManager().m0(R$id.nav_host_fragment);
        C4448t.d(fragmentM0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        r rVarB = ((NavHostFragment) fragmentM0).w().B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.getId()) : null;
        if (C5742s.C(it.getError())) {
            jp.tokyodisneyresort.portalapp.utils.M.G(entryRequestActivity, null, C5742s.h(it.getError(), entryRequestActivity, false, null, 6, null), new Ka.a() { // from class: V8.g
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestActivity.T4(this.f12283a);
                }
            });
        } else {
            int i10 = R$id.entryRequestTicketSelectFragment;
            if (numValueOf == null || numValueOf.intValue() != i10) {
                int i11 = R$id.entryRequestSelectFragment;
                if (numValueOf == null || numValueOf.intValue() != i11) {
                    int i12 = R$id.entryRequestTimeSelectFragment;
                    if (numValueOf == null || numValueOf.intValue() != i12) {
                        int i13 = R$id.entryRequestConfirmFragment;
                        if (numValueOf == null || numValueOf.intValue() != i13) {
                            jp.tokyodisneyresort.portalapp.utils.M.s(entryRequestActivity, it.getError(), new Ka.a() { // from class: V8.i
                                @Override // Ka.a
                                public final Object invoke() {
                                    return EntryRequestActivity.V4();
                                }
                            }, new Ka.a() { // from class: V8.h
                                @Override // Ka.a
                                public final Object invoke() {
                                    return EntryRequestActivity.U4(this.f12285a, it);
                                }
                            }, null, null, false, 112, null);
                        }
                    }
                }
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(EntryRequestActivity entryRequestActivity) {
        entryRequestActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(EntryRequestActivity entryRequestActivity, A8.b bVar) {
        p283v8.d dVarN4 = entryRequestActivity.N4();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarN4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X4(RequestStatus it) {
        C4448t.f(it, "it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final K.b Y4(EntryRequestActivity entryRequestActivity) {
        return entryRequestActivity.Q4();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment.b
    public void G0(Intent resultIntent, String matchedEntitlementId, String winningEntryGroupId) {
        C4448t.f(resultIntent, "resultIntent");
        Intent intent = getIntent();
        intent.putExtra("key_result_reacquire_cache", true);
        intent.putExtra("key_result_winning_group_show_id", winningEntryGroupId);
        intent.putExtra("key_result_entry_request_response_entitlement_id", matchedEntitlementId);
        setResult(-1, getIntent());
        C5707a.d(this);
        finish();
        startActivity(resultIntent);
    }

    @Override // Z6.b
    /* JADX INFO: renamed from: I4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return L4();
    }

    public final P K4() {
        P p10 = this.actionCreator;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> L4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final p283v8.d N4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final D8.a Q4() {
        D8.a aVar = this.storeFactory;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("storeFactory");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5021o abstractC5021o = this.binding;
        if (abstractC5021o == null) {
            C4448t.w("binding");
            abstractC5021o = null;
        }
        return abstractC5021o.o();
    }

    @Override // H8.p0
    public u<RequestStatus> e3() {
        return this.requestStatusObserver;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        C5707a.e(this);
        this.binding = (AbstractC5021o) f.g(this, R$layout.activity_entry_request);
        A0.z(P4().f(), this, new Ka.l() { // from class: V8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestActivity.R4(this.f12274a, (RequestStatus) obj);
            }
        });
        A0.z(P4().a(), this, new Ka.l() { // from class: V8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestActivity.S4(this.f12276a, (A8.b) obj);
            }
        });
        A0.z(P4().v1(), this, new Ka.l() { // from class: V8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestActivity.W4((String) obj);
            }
        });
        p283v8.d.c(N4(), new ActionCreate[]{K4().C(O4())}, null, null, 6, null);
    }
}
