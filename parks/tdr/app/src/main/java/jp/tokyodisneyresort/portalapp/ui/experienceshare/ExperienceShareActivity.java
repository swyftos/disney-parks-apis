package jp.tokyodisneyresort.portalapp.ui.experienceshare;

import I8.q0;
import O1.m;
import U7.C1960z0;
import Z8.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p066w8.u;
import p070x8.U;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;

/* JADX INFO: compiled from: ExperienceShareActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/ExperienceShareActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "E4", "()Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "F4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "G", "Lw8/d;", "G4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "I4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lx8/U;", "I", "Lx8/U;", "H4", "()Lx8/U;", "setSharedActionCreator", "(Lx8/U;)V", "sharedActionCreator", "Lta/n;", "J", "Lza/k;", "J4", "()Lta/n;", "transitionType", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ExperienceShareActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: Z8.a
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareActivity.M4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperienceShareActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/ExperienceShareActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LZ8/e;", "destination", "Ljava/util/Date;", "date", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LZ8/e;Ljava/util/Date;Lta/n;)Landroid/content/Intent;", "", "smartKeyId", "reservationNumber", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "KEY_START_DESTINATION", "Ljava/lang/String;", "KEY_SELECTED_DATE", "KEY_SMART_KEY_ID", "KEY_RESERVATION_NUMBER", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent c(Companion companion, Context context, e eVar, Date date, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                date = null;
            }
            if ((i & 8) != 0) {
                nVar = n.e.b;
            }
            return companion.a(context, eVar, date, nVar);
        }

        public final Intent a(Context context, e destination, Date date, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(destination, "destination");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) ExperienceShareActivity.class);
            intent.putExtra("key_start_destination", destination);
            intent.putExtra("key_selected_date", date);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        public final Intent b(Context context, String smartKeyId, String reservationNumber) {
            C1346t.f(context, "context");
            C1346t.f(smartKeyId, "smartKeyId");
            C1346t.f(reservationNumber, "reservationNumber");
            Intent intent = new Intent(context, (Class<?>) ExperienceShareActivity.class);
            intent.putExtra("key_start_destination", e.KEY_USER_LIST);
            intent.putExtra("key_smart_key_id", smartKeyId);
            intent.putExtra("key_reservation_number", reservationNumber);
            intent.putExtra("key_transition_type", n.e.b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ExperienceShareActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.GROUP_MEMBER_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.KEY_USER_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.SELECT_KEY_USER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final n J4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(ExperienceShareActivity experienceShareActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            experienceShareActivity.x4(experienceShareActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            experienceShareActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4(ExperienceShareActivity experienceShareActivity, B8.b it) {
        C1346t.f(it, "it");
        experienceShareActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n M4(ExperienceShareActivity experienceShareActivity) {
        Serializable serializableExtra = experienceShareActivity.getIntent().getSerializableExtra("key_transition_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.TransitionType");
        return (n) serializableExtra;
    }

    /* JADX INFO: renamed from: E4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return F4();
    }

    public final DispatchingAndroidInjector<Object> F4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final d G4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U H4() {
        U u = this.sharedActionCreator;
        if (u != null) {
            return u;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore I4() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return findViewById(R.id.container);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        J4().a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        int i;
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_experience_share);
        Serializable serializableExtra = getIntent().getSerializableExtra("key_start_destination");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareStartDestination");
        m mVarA = U7.a.a(this, R.id.nav_host_fragment);
        O1.s sVarB = mVarA.F().b(R.navigation.nav_graph_experience_share);
        int i2 = b.a[((e) serializableExtra).ordinal()];
        if (i2 == 1) {
            i = R.id.experienceShareGroupMemberListFragment;
        } else if (i2 == 2) {
            i = R.id.experienceShareRoomKeyUserListFragment;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.id.experienceShareRoomKeyUserSelectFragment;
        }
        sVarB.V(i);
        Serializable serializableExtra2 = getIntent().getSerializableExtra("key_selected_date");
        String stringExtra = getIntent().getStringExtra("key_smart_key_id");
        String stringExtra2 = getIntent().getStringExtra("key_reservation_number");
        mVarA.i0(sVarB, j0.d.a(new q[]{new q("key_selected_date", serializableExtra2), new q("key_transition_type", J4())}));
        if (stringExtra != null) {
            d.c(G4(), new ActionCreate[]{H4().s(stringExtra)}, null, null, 6, null);
        }
        if (stringExtra2 != null) {
            d.c(G4(), new ActionCreate[]{H4().r(stringExtra2)}, null, null, 6, null);
        }
        C1960z0.z(I4().f(), this, new Ka.l() { // from class: Z8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareActivity.K4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(I4().a(), this, new Ka.l() { // from class: Z8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareActivity.L4(this.a, (B8.b) obj);
            }
        });
        J4().c(this);
    }
}
