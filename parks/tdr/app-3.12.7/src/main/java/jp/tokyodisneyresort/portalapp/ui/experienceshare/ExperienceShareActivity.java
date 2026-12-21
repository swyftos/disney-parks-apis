package jp.tokyodisneyresort.portalapp.ui.experienceshare;

import H8.p0;
import Y8.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;
import kotlin.m;
import kotlin.s;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p246sa.n;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p283v8.v;
import p296w8.U;
import p311xa.A0;
import p311xa.C5707a;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: ExperienceShareActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/ExperienceShareActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "C4", "()Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "D4", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "F", "Lv8/d;", "E4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "G4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lw8/U;", "H", "Lw8/U;", "F4", "()Lw8/U;", "setSharedActionCreator", "(Lw8/U;)V", "sharedActionCreator", "Lsa/n;", "I", "Lza/k;", "H4", "()Lsa/n;", "transitionType", "J", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: Y8.a
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareActivity.K4(this.f13695a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperienceShareActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/ExperienceShareActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LY8/e;", "destination", "Ljava/util/Date;", "date", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LY8/e;Ljava/util/Date;Lsa/n;)Landroid/content/Intent;", "", "smartKeyId", "reservationNumber", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "KEY_START_DESTINATION", "Ljava/lang/String;", "KEY_SELECTED_DATE", "KEY_SMART_KEY_ID", "KEY_RESERVATION_NUMBER", "KEY_TRANSITION_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent c(Companion companion, Context context, e eVar, Date date, n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                date = null;
            }
            if ((i10 & 8) != 0) {
                nVar = n.e.f51692b;
            }
            return companion.a(context, eVar, date, nVar);
        }

        public final Intent a(Context context, e destination, Date date, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(destination, "destination");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) ExperienceShareActivity.class);
            intent.putExtra("key_start_destination", destination);
            intent.putExtra("key_selected_date", date);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        public final Intent b(Context context, String smartKeyId, String reservationNumber) {
            C4448t.f(context, "context");
            C4448t.f(smartKeyId, "smartKeyId");
            C4448t.f(reservationNumber, "reservationNumber");
            Intent intent = new Intent(context, (Class<?>) ExperienceShareActivity.class);
            intent.putExtra("key_start_destination", e.KEY_USER_LIST);
            intent.putExtra("key_smart_key_id", smartKeyId);
            intent.putExtra("key_reservation_number", reservationNumber);
            intent.putExtra("key_transition_type", n.e.f51692b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ExperienceShareActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43991a;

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
            f43991a = iArr;
        }
    }

    private final n H4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I4(ExperienceShareActivity experienceShareActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            experienceShareActivity.v4(experienceShareActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            experienceShareActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4(ExperienceShareActivity experienceShareActivity, A8.b it) {
        C4448t.f(it, "it");
        experienceShareActivity.q();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n K4(ExperienceShareActivity experienceShareActivity) {
        Serializable serializableExtra = experienceShareActivity.getIntent().getSerializableExtra("key_transition_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.TransitionType");
        return (n) serializableExtra;
    }

    @Override // Z6.b
    /* JADX INFO: renamed from: C4, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return D4();
    }

    public final DispatchingAndroidInjector<Object> D4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final d E4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U F4() {
        U u10 = this.sharedActionCreator;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore G4() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return findViewById(R$id.container);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        H4().a(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int i10;
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_experience_share);
        Serializable serializableExtra = getIntent().getSerializableExtra("key_start_destination");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareStartDestination");
        m mVarA = C5707a.a(this, R$id.nav_host_fragment);
        s sVarB = mVarA.F().b(R$navigation.nav_graph_experience_share);
        int i11 = b.f43991a[((e) serializableExtra).ordinal()];
        if (i11 == 1) {
            i10 = R$id.experienceShareGroupMemberListFragment;
        } else if (i11 == 2) {
            i10 = R$id.experienceShareRoomKeyUserListFragment;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = R$id.experienceShareRoomKeyUserSelectFragment;
        }
        sVarB.V(i10);
        Serializable serializableExtra2 = getIntent().getSerializableExtra("key_selected_date");
        String stringExtra = getIntent().getStringExtra("key_smart_key_id");
        String stringExtra2 = getIntent().getStringExtra("key_reservation_number");
        mVarA.i0(sVarB, p106i0.d.a(new q("key_selected_date", serializableExtra2), new q("key_transition_type", H4())));
        if (stringExtra != null) {
            d.c(E4(), new ActionCreate[]{F4().s(stringExtra)}, null, null, 6, null);
        }
        if (stringExtra2 != null) {
            d.c(E4(), new ActionCreate[]{F4().r(stringExtra2)}, null, null, 6, null);
        }
        A0.z(G4().f(), this, new Ka.l() { // from class: Y8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareActivity.I4(this.f13696a, (RequestStatus) obj);
            }
        });
        A0.z(G4().a(), this, new Ka.l() { // from class: Y8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareActivity.J4(this.f13697a, (A8.b) obj);
            }
        });
        H4().c(this);
    }
}
