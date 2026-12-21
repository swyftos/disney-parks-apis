package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.checkin;

import B9.OnlineCheckInUiState;
import B9.s;
import D7.OnlineCheckinResponseV4;
import F9.CheckInFragmentArgs;
import Gb.f;
import H9.OnlineCheckInGuideFragmentArgs;
import Ka.l;
import L7.EnumC1461v;
import L7.OnlineCheckinDevice;
import X8.ShowSnackbarEvent;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.view.OnBackPressedDispatcher;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$raw;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.checkin.CheckInFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.C4377i0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import p027c.g;
import p040d.e;
import p128j9.A;
import p128j9.x;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.D4;
import p283v8.ActionCreate;
import p296w8.C5617x3;
import p296w8.CheckInDevice;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.s1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: CheckInFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0089\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J#\u0010\u0014\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0006*\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\u0005R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u001c\u0010`\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR.\u0010{\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020w x*\n\u0012\u0004\u0012\u00020w\u0018\u00010v0v0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\"\u0010~\u001a\u0010\u0012\f\u0012\n x*\u0004\u0018\u00010|0|0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010zR$\u0010\u0081\u0001\u001a\u0010\u0012\f\u0012\n x*\u0004\u0018\u00010\u007f0\u007f0u8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010zR!\u0010\u0087\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u008a\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/checkin/CheckInFragment;", "La7/b;", "LB9/s;", "Lj9/x;", "<init>", "()V", "Lza/G;", "P0", "Z0", "b1", "Lorg/altbeacon/beacon/c;", "beacon", "", "e0", "(Lorg/altbeacon/beacon/c;)Z", "c1", "LL7/v;", "hotelCode", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "d0", "(LL7/v;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "Lorg/altbeacon/beacon/BeaconManager;", "a1", "(Lorg/altbeacon/beacon/BeaconManager;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "Lt7/D4;", "b", "Lt7/D4;", "m0", "()Lt7/D4;", "X0", "(Lt7/D4;)V", "binding", "Ls7/U;", "c", "Ls7/U;", "o0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lv8/d;", "d", "Lv8/d;", "n0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "t0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "f", "Lw8/x3;", "s0", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "Lkotlin/Function0;", "g", "LKa/a;", "buttonShareOnClicks", "h", "Lorg/altbeacon/beacon/BeaconManager;", "beaconManager", "", "LL7/B;", "i", "Ljava/util/List;", "beaconList", "Lw8/q;", "j", "Lw8/q;", "checkInDevice", "Landroid/os/Handler;", "k", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "l", "Ljava/lang/Runnable;", "searchCheckInDeviceJob", "Lj9/A;", "m", "Lj9/A;", "showSnackbarOwner", "Ljp/tokyodisneyresort/portalapp/utils/i0;", "n", "Ljp/tokyodisneyresort/portalapp/utils/i0;", "olcSoundEffect", "Lc/c;", "", "", "kotlin.jvm.PlatformType", "o", "Lc/c;", "bluetoothPermissionLauncher", "Landroid/content/Intent;", "p", "bluetoothEnableLauncher", "Lc/g;", "q", "locationSettingLauncher", "LF9/y;", "r", "LN1/g;", "l0", "()LF9/y;", "args", "s", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckInFragment extends p008a7.b implements s, x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public D4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private BeaconManager beaconManager;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private CheckInDevice checkInDevice;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private A showSnackbarOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private C4377i0 olcSoundEffect;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<String[]> bluetoothPermissionLauncher;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<Intent> bluetoothEnableLauncher;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<g> locationSettingLauncher;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final kotlin.g args;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> buttonShareOnClicks = new Ka.a() { // from class: F9.t
        @Override // Ka.a
        public final Object invoke() {
            return CheckInFragment.b0();
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<OnlineCheckinDevice> beaconList = C4423q.k();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Runnable searchCheckInDeviceJob = new Runnable() { // from class: F9.u
        @Override // java.lang.Runnable
        public final void run() {
            CheckInFragment.U0(this.f2068a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CheckInFragment f45564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC1461v f45565c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45566a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f45567b;

            public a(View view, b bVar) {
                this.f45566a = view;
                this.f45567b = bVar;
            }

            public final void a(Long l10) {
                this.f45566a.setOnClickListener(this.f45567b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, CheckInFragment checkInFragment, EnumC1461v enumC1461v) {
            this.f45563a = view;
            this.f45564b = checkInFragment;
            this.f45565c = enumC1461v;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45563a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45563a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45563a, this)));
            this.f45564b.o0().V0("tapKeyAssignButton", "check_in", "OnlineCheckIn_CheckIn_", this.f45565c);
            this.f45564b.buttonShareOnClicks.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class c extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45568a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f45568a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45568a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45568a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: CheckInFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/checkin/CheckInFragment$d", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$q;", "Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "transientBottomBar", "", "event", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends BaseTransientBottomBar.q<ShortMessage> {
        d() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(ShortMessage transientBottomBar, int event) {
            super.a(transientBottomBar, event);
            O1.d.a(CheckInFragment.this).M(R$id.action_checkInFragment_to_onlineCheckInGuideFragment, new OnlineCheckInGuideFragmentArgs(CheckInFragment.this.l0().getId(), LocationType.TOUCH, 0, null, CheckInFragment.this.l0().getSelectDate(), 12, null).f());
        }
    }

    public CheckInFragment() {
        p027c.c<String[]> cVarRegisterForActivityResult = registerForActivityResult(new p040d.b(), new p027c.b() { // from class: F9.v
            @Override // p027c.b
            public final void a(Object obj) {
                CheckInFragment.Z(this.f2069a, (Map) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.bluetoothPermissionLauncher = cVarRegisterForActivityResult;
        p027c.c<Intent> cVarRegisterForActivityResult2 = registerForActivityResult(new p040d.d(), new p027c.b() { // from class: F9.w
            @Override // p027c.b
            public final void a(Object obj) {
                CheckInFragment.Y(this.f2070a, (p027c.a) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.bluetoothEnableLauncher = cVarRegisterForActivityResult2;
        p027c.c<g> cVarRegisterForActivityResult3 = registerForActivityResult(new e(), new p027c.b() { // from class: F9.x
            @Override // p027c.b
            public final void a(Object obj) {
                CheckInFragment.y0(this.f2071a, (p027c.a) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.locationSettingLauncher = cVarRegisterForActivityResult3;
        this.args = new kotlin.g(O.b(CheckInFragmentArgs.class), new c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(CheckInFragment checkInFragment, OnlineCheckInUiState onlineCheckInUiState) {
        checkInFragment.buttonShareOnClicks.invoke();
        checkInFragment.o0().V0("key_assignIconList", "check_in", "OnlineCheckIn_CheckIn_", onlineCheckInUiState.getSmartKey().Nn());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(CheckInFragment checkInFragment, OnlineCheckInUiState onlineCheckInUiState, Collection collection, org.altbeacon.beacon.e eVar) {
        C4448t.c(collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            org.altbeacon.beacon.c cVar = (org.altbeacon.beacon.c) it.next();
            C4448t.c(cVar);
            if (checkInFragment.e0(cVar)) {
                checkInFragment.b1();
                CheckInDevice checkInDevice = checkInFragment.checkInDevice;
                if (checkInDevice != null) {
                    p283v8.d.c(checkInFragment.n0(), new ActionCreate[]{checkInFragment.s0().n(onlineCheckInUiState.getSmartKey(), checkInDevice.getUuid(), checkInDevice.getMajor(), checkInDevice.getMinor()), checkInFragment.s0().o(onlineCheckInUiState.getSmartKey().getId(), checkInDevice)}, null, null, 6, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(CheckInFragment checkInFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        q qVar2 = (q) qVar.a();
        List list = (List) qVar.b();
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar2.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((OnlineCheckinDevice) obj).a() == onlineCheckInUiState.getSmartKey().Nn()) {
                arrayList.add(obj);
            }
        }
        checkInFragment.beaconList = arrayList;
        checkInFragment.Z0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(CheckInFragment checkInFragment, OnlineCheckinResponseV4 it) {
        C4448t.f(it, "it");
        checkInFragment.c1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(final CheckInFragment checkInFragment, final A8.b it) {
        C4448t.f(it, "it");
        H.c(checkInFragment, new long[]{0, 250, 250, 250, 250, 250});
        if (C5742s.y(it.getError())) {
            String string = checkInFragment.getString(R$string.label_online_check_in_error_title);
            C4448t.e(string, "getString(...)");
            String string2 = checkInFragment.getString(R$string.label_online_check_in_checked_in);
            C4448t.e(string2, "getString(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, string2, new Ka.a() { // from class: F9.d
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.F0();
                }
            }, null)));
        } else if (C5742s.t(it.getError()) || C5742s.u(it.getError()) || C5742s.v(it.getError()) || C5742s.w(it.getError()) || C5742s.R(it.getError())) {
            String string3 = checkInFragment.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string3, "getString(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string3, "", new Ka.a() { // from class: F9.e
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.G0();
                }
            }, new Ka.a() { // from class: F9.f
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.H0(this.f2054a);
                }
            })));
        } else if (C5742s.x(it.getError()) || C5742s.g0(it.getError()) || C5742s.h0(it.getError()) || C5742s.f0(it.getError())) {
            String string4 = checkInFragment.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string4, "getString(...)");
            Throwable error = it.getError();
            Context contextRequireContext = checkInFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string4, C5742s.h(error, contextRequireContext, false, null, 6, null), new Ka.a() { // from class: F9.g
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.I0();
                }
            }, null)));
        } else if (C5742s.s(it.getError())) {
            String string5 = checkInFragment.getString(R$string.label_online_check_in_error_title);
            C4448t.e(string5, "getString(...)");
            String string6 = checkInFragment.getString(R$string.label_online_check_in_building_code_error_message);
            C4448t.e(string6, "getString(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string5, string6, new Ka.a() { // from class: F9.h
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.J0();
                }
            }, null)));
        } else {
            Ka.a aVar = new Ka.a() { // from class: F9.i
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.K0(this.f2055a, it);
                }
            };
            Context contextRequireContext2 = checkInFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: F9.j
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.L0();
                }
            }, aVar, null, null, false, 48, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(CheckInFragment checkInFragment) {
        checkInFragment.P0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(CheckInFragment checkInFragment, A8.b bVar) {
        p283v8.d dVarN0 = checkInFragment.n0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarN0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(CheckInFragment checkInFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ActivityC2321u activity = checkInFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.f62060a;
    }

    private final void P0() {
        if (!p0(this)) {
            this.bluetoothPermissionLauncher.a(q0());
            return;
        }
        Boolean boolW0 = w0(this);
        if (boolW0 == null) {
            Y0(this, new Ka.a() { // from class: F9.n
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.Q0(this.f2062a);
                }
            });
            return;
        }
        if (C4448t.a(boolW0, Boolean.FALSE)) {
            this.bluetoothEnableLauncher.a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        } else if (x0(this)) {
            p283v8.d.c(n0(), new ActionCreate[]{s0().u()}, null, null, 6, null);
        } else {
            T0(this, new Ka.a() { // from class: F9.o
                @Override // Ka.a
                public final Object invoke() {
                    return CheckInFragment.R0(this.f2063a);
                }
            }, new l() { // from class: F9.p
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return CheckInFragment.S0(this.f2064a, (ResolvableApiException) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(CheckInFragment checkInFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ActivityC2321u activity = checkInFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(CheckInFragment checkInFragment) {
        checkInFragment.P0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(CheckInFragment checkInFragment, ResolvableApiException e10) {
        C4448t.f(e10, "e");
        try {
            PendingIntent pendingIntentC = e10.c();
            C4448t.e(pendingIntentC, "getResolution(...)");
            checkInFragment.locationSettingLauncher.a(new g.a(pendingIntentC).a());
        } catch (IntentSender.SendIntentException unused) {
            A a10 = checkInFragment.showSnackbarOwner;
            if (a10 != null) {
                a10.V(checkInFragment.h0(checkInFragment));
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(final CheckInFragment checkInFragment) {
        BeaconManager beaconManager = checkInFragment.beaconManager;
        if (beaconManager == null) {
            C4448t.w("beaconManager");
            beaconManager = null;
        }
        checkInFragment.a1(beaconManager);
        String string = checkInFragment.getString(R$string.label_online_check_in_error_title);
        C4448t.e(string, "getString(...)");
        String string2 = checkInFragment.getString(R$string.label_online_check_in_error_message);
        C4448t.e(string2, "getString(...)");
        W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, string2, new Ka.a() { // from class: F9.b
            @Override // Ka.a
            public final Object invoke() {
                return CheckInFragment.V0();
            }
        }, new Ka.a() { // from class: F9.c
            @Override // Ka.a
            public final Object invoke() {
                return CheckInFragment.W0(this.f2053a);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(CheckInFragment checkInFragment) {
        checkInFragment.Z0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(CheckInFragment checkInFragment, p027c.a result) {
        C4448t.f(result, "result");
        if (result.getResultCode() == -1) {
            checkInFragment.P0();
            return;
        }
        A a10 = checkInFragment.showSnackbarOwner;
        if (a10 != null) {
            a10.V(checkInFragment.f0(checkInFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(CheckInFragment checkInFragment, Map permissions2) {
        C4448t.f(permissions2, "permissions");
        Boolean bool = (Boolean) permissions2.get("android.permission.BLUETOOTH_SCAN");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        Boolean bool2 = (Boolean) permissions2.get("android.permission.BLUETOOTH_CONNECT");
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
        Boolean bool3 = (Boolean) permissions2.get("android.permission.ACCESS_FINE_LOCATION");
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
        if (zBooleanValue && zBooleanValue2 && zBooleanValue3) {
            checkInFragment.P0();
            return;
        }
        if (zBooleanValue && zBooleanValue2) {
            A a10 = checkInFragment.showSnackbarOwner;
            if (a10 != null) {
                a10.V(checkInFragment.h0(checkInFragment));
                return;
            }
            return;
        }
        A a11 = checkInFragment.showSnackbarOwner;
        if (a11 != null) {
            a11.V(checkInFragment.g0(checkInFragment));
        }
    }

    private final void Z0() {
        BeaconManager beaconManager = this.beaconManager;
        if (beaconManager == null) {
            C4448t.w("beaconManager");
            beaconManager = null;
        }
        a1(beaconManager);
        List<OnlineCheckinDevice> list = this.beaconList;
        HashSet hashSet = new HashSet();
        ArrayList<OnlineCheckinDevice> arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((OnlineCheckinDevice) obj).getTouchSignal())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 20) {
            BeaconManager beaconManager2 = this.beaconManager;
            if (beaconManager2 == null) {
                C4448t.w("beaconManager");
                beaconManager2 = null;
            }
            beaconManager2.h0(new org.altbeacon.beacon.e("checkInDevice_AllScan", null, null, null));
        } else {
            for (OnlineCheckinDevice onlineCheckinDevice : arrayList) {
                org.altbeacon.beacon.e eVar = new org.altbeacon.beacon.e("checkInDevice_" + onlineCheckinDevice.getTouchSignal(), Gb.c.j(onlineCheckinDevice.getTouchSignal()), null, null);
                BeaconManager beaconManager3 = this.beaconManager;
                if (beaconManager3 == null) {
                    C4448t.w("beaconManager");
                    beaconManager3 = null;
                }
                beaconManager3.h0(eVar);
            }
        }
        this.handler.removeCallbacks(this.searchCheckInDeviceJob);
        this.handler.postDelayed(this.searchCheckInDeviceJob, 10000L);
    }

    private final void a1(BeaconManager beaconManager) {
        Collection<org.altbeacon.beacon.e> collectionJ = beaconManager.J();
        C4448t.e(collectionJ, "getRangedRegions(...)");
        Iterator it = C4423q.c1(collectionJ).iterator();
        while (it.hasNext()) {
            beaconManager.j0((org.altbeacon.beacon.e) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.f62060a;
    }

    private final void b1() {
        BeaconManager beaconManager = this.beaconManager;
        BeaconManager beaconManager2 = null;
        if (beaconManager == null) {
            C4448t.w("beaconManager");
            beaconManager = null;
        }
        a1(beaconManager);
        BeaconManager beaconManager3 = this.beaconManager;
        if (beaconManager3 == null) {
            C4448t.w("beaconManager");
        } else {
            beaconManager2 = beaconManager3;
        }
        beaconManager2.Y();
        this.handler.removeCallbacks(this.searchCheckInDeviceJob);
    }

    private final void c1() {
        b1();
        C4377i0 c4377i0 = this.olcSoundEffect;
        if (c4377i0 != null) {
            C4377i0.e(c4377i0, R$raw.oc_se_check_in, false, 2, null);
        }
        H.b(this, 250L);
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        ConstraintLayout container = m0().f52013x;
        C4448t.e(container, "container");
        ShortMessage.Companion.d(companion, container, R$string.label_online_check_in_success, -1, 0, 8, null).n(new d()).Q();
    }

    private final void d0(EnumC1461v hotelCode, OnlineCheckinGroup onlineCheckInGroup) {
        if (onlineCheckInGroup == null || !c0(onlineCheckInGroup)) {
            m0().f52011C.J();
            Button buttonShare = m0().f52012w;
            C4448t.e(buttonShare, "buttonShare");
            buttonShare.setVisibility(8);
            return;
        }
        m0().f52011C.setKeyAssignList(onlineCheckInGroup);
        Button buttonShare2 = m0().f52012w;
        C4448t.e(buttonShare2, "buttonShare");
        buttonShare2.setVisibility(0);
        Button buttonShare3 = m0().f52012w;
        C4448t.e(buttonShare3, "buttonShare");
        buttonShare3.setOnClickListener(new b(buttonShare3, this, hotelCode));
    }

    private final boolean e0(org.altbeacon.beacon.c beacon) {
        for (OnlineCheckinDevice onlineCheckinDevice : this.beaconList) {
            EnumC1461v enumC1461vA = onlineCheckinDevice.a();
            if (C4448t.a(beacon.m(), Gb.c.j(onlineCheckinDevice.getTouchSignal())) && C4448t.a(beacon.o(), Gb.c.j(String.valueOf(onlineCheckinDevice.getMajor()))) && C4448t.a(beacon.p(), Gb.c.j(String.valueOf(onlineCheckinDevice.getMinor()))) && enumC1461vA != null) {
                this.checkInDevice = new CheckInDevice(onlineCheckinDevice.getTouchSignal(), onlineCheckinDevice.getMajor(), onlineCheckinDevice.getMinor(), enumC1461vA);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final CheckInFragmentArgs l0() {
        return (CheckInFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(CheckInFragment checkInFragment, p027c.a result) {
        C4448t.f(result, "result");
        if (result.getResultCode() == -1) {
            C4372g.f46868a.h();
            checkInFragment.P0();
        } else {
            A a10 = checkInFragment.showSnackbarOwner;
            if (a10 != null) {
                a10.V(checkInFragment.h0(checkInFragment));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(final CheckInFragment checkInFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        final OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        OnlineCheckInVideoView onlineCheckInVideoView = checkInFragment.m0().f52014y;
        onlineCheckInVideoView.setSmartKey(onlineCheckInUiState.getSmartKey());
        OnlineCheckInVideoView.r0(onlineCheckInVideoView, p246sa.c.CHECK_IN, true, null, 4, null);
        checkInFragment.m0().f52011C.setOnOnlineCheckInGroupAssignListener(new Ka.a() { // from class: F9.k
            @Override // Ka.a
            public final Object invoke() {
                return CheckInFragment.A0(this.f2057a, onlineCheckInUiState);
            }
        });
        checkInFragment.d0(onlineCheckInUiState.getSmartKey().Nn(), onlineCheckInUiState.getOnlineCheckInGroup());
        List<PartyGroup> listB = onlineCheckInUiState.b();
        SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        Date selectDate = checkInFragment.l0().getSelectDate();
        OnlineCheckinGroup onlineCheckInGroup = onlineCheckInUiState.getOnlineCheckInGroup();
        checkInFragment.buttonShareOnClicks = checkInFragment.i0(checkInFragment, listB, smartKey, selectDate, onlineCheckInGroup != null ? checkInFragment.u0(onlineCheckInGroup) : false);
        BeaconManager beaconManager = checkInFragment.beaconManager;
        BeaconManager beaconManager2 = null;
        if (beaconManager == null) {
            C4448t.w("beaconManager");
            beaconManager = null;
        }
        beaconManager.Y();
        BeaconManager beaconManager3 = checkInFragment.beaconManager;
        if (beaconManager3 == null) {
            C4448t.w("beaconManager");
        } else {
            beaconManager2 = beaconManager3;
        }
        beaconManager2.i(new f() { // from class: F9.m
            @Override // Gb.f
            public final void a(Collection collection, org.altbeacon.beacon.e eVar) {
                CheckInFragment.B0(this.f2060a, onlineCheckInUiState, collection, eVar);
            }
        });
        if (zBooleanValue) {
            checkInFragment.P0();
        }
        return G.f62060a;
    }

    public void T0(Fragment fragment, Ka.a<G> aVar, l<? super ResolvableApiException, G> lVar) {
        s.a.y(this, fragment, aVar, lVar);
    }

    public final void X0(D4 d10) {
        C4448t.f(d10, "<set-?>");
        this.binding = d10;
    }

    public void Y0(Fragment fragment, Ka.a<G> aVar) {
        s.a.C(this, fragment, aVar);
    }

    public boolean c0(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.c(this, onlineCheckinGroup);
    }

    public p336z9.a.BluetoothNotice f0(Fragment fragment) {
        return s.a.l(this, fragment);
    }

    public p336z9.a.BluetoothNotice g0(Fragment fragment) {
        return s.a.o(this, fragment);
    }

    public p336z9.a.GpsNoticeSmartCheckIn h0(Fragment fragment) {
        return s.a.r(this, fragment);
    }

    public Ka.a<G> i0(Fragment fragment, List<? extends PartyGroup> list, SmartKeyRealmObject smartKeyRealmObject, Date date, boolean z10) {
        return x.b.d(this, fragment, list, smartKeyRealmObject, date, z10);
    }

    public final D4 m0() {
        D4 d10 = this.binding;
        if (d10 != null) {
            return d10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d n0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U o0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p008a7.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        this.showSnackbarOwner = context instanceof A ? (A) context : null;
        this.olcSoundEffect = new C4377i0(context);
        if (this.showSnackbarOwner != null) {
            return;
        }
        throw new ClassCastException(context + " must implement ShowSnackbarOwner");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.beaconManager = BeaconManager.E(requireContext());
        String string = getString(R$string.format_i_beacon);
        C4448t.e(string, "getString(...)");
        BeaconManager beaconManager = this.beaconManager;
        BeaconManager beaconManager2 = null;
        if (beaconManager == null) {
            C4448t.w("beaconManager");
            beaconManager = null;
        }
        List<BeaconParser> listV = beaconManager.v();
        C4448t.e(listV, "getBeaconParsers(...)");
        if (listV == null || !listV.isEmpty()) {
            Iterator<T> it = listV.iterator();
            while (it.hasNext()) {
                if (C4448t.a(((BeaconParser) it.next()).k(), string)) {
                    return;
                }
            }
        }
        BeaconManager beaconManager3 = this.beaconManager;
        if (beaconManager3 == null) {
            C4448t.w("beaconManager");
        } else {
            beaconManager2 = beaconManager3;
        }
        beaconManager2.v().add(new BeaconParser().s(string));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        X0(D4.D(inflater, container, false));
        View viewO = m0().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        p283v8.d.c(n0(), new ActionCreate[]{s0().l(l0().getId()), s0().x(l0().getId())}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        b1();
        C4377i0 c4377i0 = this.olcSoundEffect;
        if (c4377i0 != null) {
            c4377i0.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0().f52011C.setNavigationOnClickListener(new Ka.a() { // from class: F9.a
            @Override // Ka.a
            public final Object invoke() {
                return CheckInFragment.N0(this.f2052a);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = t0().X();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner, new l() { // from class: F9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CheckInFragment.z0(this.f2059a, (p337za.q) obj);
            }
        });
        LiveData liveDataJ = A0.j(t0().X(), t0().Q());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner2, new l() { // from class: F9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CheckInFragment.C0(this.f2065a, (p337za.q) obj);
            }
        });
        LiveData<OnlineCheckinResponseV4> liveDataR = t0().R();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataR, viewLifecycleOwner3, new l() { // from class: F9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CheckInFragment.D0(this.f2066a, (OnlineCheckinResponseV4) obj);
            }
        });
        LiveData<A8.b> liveDataA = t0().a();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner4, new l() { // from class: F9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CheckInFragment.E0(this.f2067a, (A8.b) obj);
            }
        });
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ONLINE_CHECK_IN);
    }

    public boolean p0(Fragment fragment) {
        return s.a.u(this, fragment);
    }

    public String[] q0() {
        return s.a.v(this);
    }

    @Override // p128j9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }

    public final C5617x3 s0() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore t0() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public boolean u0(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.h(this, onlineCheckinGroup);
    }

    public Boolean w0(Fragment fragment) {
        return s.a.w(this, fragment);
    }

    public boolean x0(Fragment fragment) {
        return s.a.x(this, fragment);
    }
}
