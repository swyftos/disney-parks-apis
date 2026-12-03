package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key;

import C9.OnlineCheckInUiState;
import C9.s;
import E9.MinimumAttendFragmentArgs;
import I9.OnlineCheckInGuideFragmentArgs;
import J9.OnlineCheckInInformationFragmentArgs;
import K9.SmartKeyFragmentArgs;
import K9.UnLockError;
import L8.Y;
import U7.C1913Y0;
import U7.C1936n;
import U7.C1946s;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import Y8.ShowSnackbarEvent;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import androidx.lifecycle.LiveData;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.SmartKeyFragment;
import jp.tokyodisneyresort.portalapp.utils.C1282g0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.l0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.A;
import p029k9.x;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p070x8.SmartKeyVideo;
import p070x8.X2;
import p079za.G;
import p079za.q;
import w7.U;
import x7.t6;

/* JADX INFO: compiled from: SmartKeyFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u0097\u0001\u0018\u0000 §\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003M¨\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00072\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0006J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010 J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0013J\u001f\u0010-\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u0010 J!\u00102\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J+\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020<2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020@2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010\u0006J\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\u0006J\u0017\u0010J\u001a\u00020\u00072\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010uR\u0016\u0010~\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010uR\u0017\u0010\u0080\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010uR\u0018\u0010\u0082\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010uR\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R \u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0096\u0001\u001a\u00030\u0091\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R7\u0010¡\u0001\u001a\"\u0012\u001d\u0012\u001b\u0012\u0005\u0012\u00030\u009d\u0001 \u009e\u0001*\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u00010\u009c\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R'\u0010£\u0001\u001a\u0012\u0012\r\u0012\u000b \u009e\u0001*\u0004\u0018\u00010$0$0\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010 \u0001R)\u0010¦\u0001\u001a\u0014\u0012\u000f\u0012\r \u009e\u0001*\u0005\u0018\u00010¤\u00010¤\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010 \u0001¨\u0006©\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment;", "Le7/b;", "LC9/s;", "Lk9/x;", "Ljp/tokyodisneyresort/portalapp/utils/h0;", "<init>", "()V", "Lza/G;", "u1", "D1", "w1", "B1", "Lx8/A3;", "smartKeyVideo", "y1", "(Lx8/A3;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "A1", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "H1", "E1", "F1", "J1", "R0", "", "isLounge", "F0", "(Z)V", "", "resId", "C1", "(I)V", "q1", "o1", "T1", "Landroid/content/Intent;", "intent", "Q0", "(Landroid/content/Intent;)V", "R1", "v0", "code", "y0", "U1", "G0", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;I)V", "M1", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "x0", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onPause", "Lcom/disney/id/android/UpdateProfileCallbackData;", "data", "W", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "Lx7/t6;", "b", "Lx7/t6;", "I0", "()Lx7/t6;", "x1", "(Lx7/t6;)V", "binding", "Lw7/U;", "c", "Lw7/U;", "K0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lw8/d;", "d", "Lw8/d;", "J0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "P0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "f", "Lx8/X2;", "O0", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "g", "Z", "isCheckIn", "Lcom/miwa/alv2core/ble/a;", "h", "Lcom/miwa/alv2core/ble/a;", "alvServiceStart", "i", "isSearching", "j", "isConnected", "k", "isDownloaded", "l", "isReceiverRegistered", "Lk9/A;", "m", "Lk9/A;", "showSnackbarOwner", "Ljp/tokyodisneyresort/portalapp/utils/g0;", "n", "Ljp/tokyodisneyresort/portalapp/utils/g0;", "singleOlcSoundEffect", "o", "repeatOlcSoundEffect", "Lkotlin/Function0;", "p", "LKa/a;", "buttonShareOnClicks", "LK9/G;", "q", "LO1/g;", "H0", "()LK9/G;", "args", "jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$m", "r", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$m;", "unlockReceiver", "Lc/c;", "", "", "kotlin.jvm.PlatformType", "s", "Lc/c;", "bluetoothPermissionLauncher", "t", "bluetoothEnableLauncher", "Lc/g;", "u", "locationSettingLauncher", "v", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class SmartKeyFragment extends e7.b implements s, x, InterfaceC1284h0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public t6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isCheckIn;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private com.miwa.alv2core.ble.a alvServiceStart;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isSearching;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isConnected;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isDownloaded;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isReceiverRegistered;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private A showSnackbarOwner;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private C1282g0 singleOlcSoundEffect;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private C1282g0 repeatOlcSoundEffect;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Ka.a<G> buttonShareOnClicks = new Ka.a() { // from class: K9.a
        @Override // Ka.a
        public final Object invoke() {
            return SmartKeyFragment.s0();
        }
    };

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final O1.g args = new O1.g(O.b(SmartKeyFragmentArgs.class), new k(this));

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final m unlockReceiver = new m();

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final c.c<String[]> bluetoothPermissionLauncher;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final c.c<Intent> bluetoothEnableLauncher;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final c.c<c.g> locationSettingLauncher;

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d) {
                SmartKeyFragment smartKeyFragment = SmartKeyFragment.this;
                Context contextRequireContext = smartKeyFragment.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                FragmentManager childFragmentManager = SmartKeyFragment.this.getChildFragmentManager();
                C1346t.e(childFragmentManager, "getChildFragmentManager(...)");
                smartKeyFragment.L1(contextRequireContext, childFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.G.values().length];
            try {
                iArr[O7.G.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.G.f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.G.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.G.k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[O7.G.i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SmartKeyFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, SmartKeyFragment smartKeyFragment) {
            this.a = view;
            this.b = smartKeyFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.buttonShareOnClicks.invoke();
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$e", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$q;", "Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "transientBottomBar", "", "event", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e extends BaseTransientBottomBar.q<ShortMessage> {
        final /* synthetic */ int b;

        e(int i) {
            this.b = i;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(ShortMessage transientBottomBar, int event) {
            SmartKeyFragment.this.M1(this.b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SmartKeyFragment b;
        final /* synthetic */ SmartKeyRealmObject c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public f(View view, SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
            this.a = view;
            this.b = smartKeyFragment;
            this.c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.K0().R0(this.c.hn());
            this.b.B1();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SmartKeyFragment b;
        final /* synthetic */ SmartKeyRealmObject c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public g(View view, SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
            this.a = view;
            this.b = smartKeyFragment;
            this.c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).M(R.id.action_smartKeyFragment_to_onlineCheckInInformation, new OnlineCheckInInformationFragmentArgs(this.c.getId()).b());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SmartKeyFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ h b;

            public a(View view, h hVar) {
                this.a = view;
                this.b = hVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public h(View view, SmartKeyFragment smartKeyFragment) {
            this.a = view;
            this.b = smartKeyFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b.isSearching) {
                this.b.v0();
                return;
            }
            A a2 = this.b.showSnackbarOwner;
            if (a2 != null) {
                a2.D0();
            }
            this.b.q1();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SmartKeyFragment b;
        final /* synthetic */ SmartKeyRealmObject c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ i b;

            public a(View view, i iVar) {
                this.a = view;
                this.b = iVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public i(View view, SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
            this.a = view;
            this.b = smartKeyFragment;
            this.c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).M(R.id.action_smartKeyFragment_to_minimumAttendFragment, new MinimumAttendFragmentArgs(this.c.getId()).b());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SmartKeyFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ j b;

            public a(View view, j jVar) {
                this.a = view;
                this.b = jVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public j(View view, SmartKeyFragment smartKeyFragment) {
            this.a = view;
            this.b = smartKeyFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b.isSearching) {
                this.b.v0();
                return;
            }
            A a2 = this.b.showSnackbarOwner;
            if (a2 != null) {
                a2.D0();
            }
            this.b.q1();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class k extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$l", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$q;", "Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "transientBottomBar", "", "event", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class l extends BaseTransientBottomBar.q<ShortMessage> {
        final /* synthetic */ SmartKeyRealmObject a;
        final /* synthetic */ SmartKeyFragment b;

        l(SmartKeyRealmObject smartKeyRealmObject, SmartKeyFragment smartKeyFragment) {
            this.a = smartKeyRealmObject;
            this.b = smartKeyFragment;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(ShortMessage transientBottomBar, int event) {
            SmartKeyRealmObject smartKeyRealmObject = this.a;
            if (smartKeyRealmObject.wn()) {
                smartKeyRealmObject = null;
            }
            if (smartKeyRealmObject != null) {
                SmartKeyFragment smartKeyFragment = this.b;
                p066w8.d.c(smartKeyFragment.J0(), new ActionCreate[]{smartKeyFragment.O0().y(smartKeyRealmObject.getId())}, null, null, 6, null);
                P1.d.a(smartKeyFragment).M(R.id.action_smartKeyFragment_to_onlineCheckInGuideFragment, new OnlineCheckInGuideFragmentArgs(smartKeyRealmObject.getId(), LocationType.c, 0, null, null, 28, null).f());
            }
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$m", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class m extends BroadcastReceiver {
        m() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C1346t.f(intent, "intent");
            if (!C1346t.a(intent.getAction(), "com.miwa.miwasppservice.action_mnt_notify")) {
                SmartKeyFragment.this.Q0(intent);
            } else if (intent.getIntExtra("ext_notify_type", -1) == 2) {
                SmartKeyFragment.this.F1();
            }
        }
    }

    public SmartKeyFragment() {
        c.c<String[]> cVarRegisterForActivityResult = registerForActivityResult(new d.b(), new c.b() { // from class: K9.l
            public final void a(Object obj) {
                SmartKeyFragment.r0(this.a, (Map) obj);
            }
        });
        C1346t.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.bluetoothPermissionLauncher = cVarRegisterForActivityResult;
        c.c<Intent> cVarRegisterForActivityResult2 = registerForActivityResult(new d.d(), new c.b() { // from class: K9.w
            public final void a(Object obj) {
                SmartKeyFragment.q0(this.a, (c.a) obj);
            }
        });
        C1346t.e(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.bluetoothEnableLauncher = cVarRegisterForActivityResult2;
        c.c<c.g> cVarRegisterForActivityResult3 = registerForActivityResult(new d.e(), new c.b() { // from class: K9.z
            public final void a(Object obj) {
                SmartKeyFragment.W0(this.a, (c.a) obj);
            }
        });
        C1346t.e(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.locationSettingLauncher = cVarRegisterForActivityResult3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject, int i2) {
        smartKeyFragment.A1(smartKeyRealmObject);
        if (i2 == 0) {
            smartKeyFragment.U1(smartKeyRealmObject);
        } else if (i2 != 252) {
            smartKeyFragment.G0(smartKeyRealmObject, i2);
        }
        return G.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void A1(SmartKeyRealmObject smartKey) {
        this.isSearching = false;
        LinearLayout layoutRoom = I0().B;
        C1346t.e(layoutRoom, "layoutRoom");
        q1.H(layoutRoom, R.animator.fade_in, 0, 0, null, null, 28, null);
        ConstraintLayout layoutGuideTab = I0().A;
        C1346t.e(layoutGuideTab, "layoutGuideTab");
        q1.H(layoutGuideTab, R.animator.fade_in, 0, 0, null, null, 28, null);
        I0().A.setNewBadge(C1913Y0.q(smartKey));
        ConstraintLayout layoutGuideTab2 = I0().A;
        C1346t.e(layoutGuideTab2, "layoutGuideTab");
        layoutGuideTab2.setOnClickListener(new g(layoutGuideTab2, this, smartKey));
        View viewUnlockTap = I0().K;
        C1346t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(0);
        View viewUnlockTap2 = I0().K;
        C1346t.e(viewUnlockTap2, "viewUnlockTap");
        viewUnlockTap2.setOnClickListener(new h(viewUnlockTap2, this));
        Button button = I0().J;
        C1346t.c(button);
        q1.H(button, R.animator.fade_in, 0, 0, null, null, 28, null);
        button.setOnClickListener(new j(button, this));
        if (C1913Y0.p(smartKey)) {
            Button buttonMinimumAttendant = I0().x;
            C1346t.e(buttonMinimumAttendant, "buttonMinimumAttendant");
            q1.H(buttonMinimumAttendant, R.animator.fade_in, 0, 0, null, null, 28, null);
            Button buttonMinimumAttendant2 = I0().x;
            C1346t.e(buttonMinimumAttendant2, "buttonMinimumAttendant");
            buttonMinimumAttendant2.setOnClickListener(new i(buttonMinimumAttendant2, this, smartKey));
        }
        I0().D.J(smartKey.un(), smartKey.hn(), smartKey.an());
        TextView textView = I0().E;
        String strFn = smartKey.fn();
        if (strFn == null) {
            strFn = getString(R.string.label_online_check_in_no_guest_name);
            C1346t.e(strFn, "getString(...)");
        }
        textView.setText(strFn);
        TextView textView2 = I0().G;
        Date dateDn = smartKey.dn();
        String string = getString(R.string.label_online_check_in_date_format);
        C1346t.e(string, "getString(...)");
        textView2.setText(M.a(dateDn, string));
        OnlineCheckInVideoView.j0(I0().C, p058ta.c.KEY_DONE, null, true, null, 10, null);
        I0().L.c(smartKey.vn(), smartKey.hn());
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        q1.H(toolbarOnlineCheckInAssign, R.animator.fade_in, 0, 0, null, null, 28, null);
        I0().K.setEnabled(true);
        I0().J.setEnabled(true);
        I0().x.setEnabled(true);
        AppCompatImageView viewUnlockTutorial = I0().L;
        C1346t.e(viewUnlockTutorial, "viewUnlockTutorial");
        viewUnlockTutorial.setVisibility(smartKey.wn() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B1() {
        this.isDownloaded = true;
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        q1.H(toolbarOnlineCheckInAssign, R.animator.fade_out, 0, 4, null, null, 24, null);
        TextView textTitle = I0().H;
        C1346t.e(textTitle, "textTitle");
        q1.H(textTitle, R.animator.fade_out, 0, 4, null, null, 24, null);
        Button buttonDownloadKey = I0().w;
        C1346t.e(buttonDownloadKey, "buttonDownloadKey");
        q1.H(buttonDownloadKey, R.animator.fade_out, 0, 4, null, null, 24, null);
        I0().w.setClickable(false);
        p066w8.d dVarJ0 = J0();
        X2 x2O0 = O0();
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p066w8.d.c(dVarJ0, new ActionCreate[]{x2O0.w(contextRequireContext, I0().C.d0())}, null, null, 6, null);
    }

    private final void C1(int resId) {
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        q1.H(toolbarOnlineCheckInAssign, R.animator.fade_in, 0, 0, null, null, 28, null);
        I0().H.setText(resId);
        TextView textTitle = I0().H;
        C1346t.e(textTitle, "textTitle");
        q1.H(textTitle, R.animator.fade_in, 0, 0, null, null, 28, null);
        Button buttonDownloadKey = I0().w;
        C1346t.e(buttonDownloadKey, "buttonDownloadKey");
        q1.H(buttonDownloadKey, R.animator.fade_in, 0, 0, null, null, 28, null);
        I0().w.setClickable(true);
    }

    private final void D1() {
        SmartKeyRealmObject smartKeyRealmObjectD0 = I0().C.d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        q1.H(toolbarOnlineCheckInAssign, R.animator.fade_in, 0, 0, null, null, 28, null);
        TextView textTitle = I0().H;
        C1346t.e(textTitle, "textTitle");
        d1.i(textTitle, R.string.label_smart_key_pre_check_in_title, new Object[0]);
        TextView textTitle2 = I0().H;
        C1346t.e(textTitle2, "textTitle");
        q1.H(textTitle2, R.animator.fade_in, 0, 0, null, null, 28, null);
        TextView textMessage = I0().F;
        C1346t.e(textMessage, "textMessage");
        d1.i(textMessage, R.string.label_smart_key_pre_check_in_message, new Object[0]);
        TextView textMessage2 = I0().F;
        C1346t.e(textMessage2, "textMessage");
        q1.H(textMessage2, R.animator.fade_in, 0, 0, null, null, 28, null);
        OnlineCheckInVideoView.q0(I0().C, p058ta.c.KEY_PREPARATION, true, null, 4, null);
        R0();
        K0().U0("OnlineCheckIn_Touch_", smartKeyRealmObjectD0.hn());
    }

    private final void E1() {
        SmartKeyRealmObject smartKeyRealmObjectD0 = I0().C.d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        C1282g0 c1282g0 = this.repeatOlcSoundEffect;
        if (c1282g0 != null) {
            c1282g0.d(C1913Y0.w(smartKeyRealmObjectD0), true);
        }
        View viewUnlockTap = I0().K;
        C1346t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(0);
        OnlineCheckInVideoView.j0(I0().C, p058ta.c.SEARCH_LOCK, getString(R.string.label_smart_key_unlock_operation_search_message), true, null, 8, null);
        this.isSearching = true;
    }

    private final void F0(boolean isLounge) {
        this.isDownloaded = false;
        ArrayList arrayListB = isLounge ? u8.b.c.b() : u8.b.c.a();
        p066w8.d dVarJ0 = J0();
        X2 x2O0 = O0();
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p066w8.d.c(dVarJ0, new ActionCreate[]{x2O0.g(contextRequireContext, new SmartKeyVideo(I0().C.d0(), isLounge, arrayListB))}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F1() {
        this.isSearching = false;
        this.isConnected = true;
        View viewUnlockTap = I0().K;
        C1346t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
        OnlineCheckInVideoView.j0(I0().C, p058ta.c.SEARCHED_LOCK, getString(R.string.label_smart_key_unlock_operation_wait_message), false, new Ka.a() { // from class: K9.m
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.G1(this.a);
            }
        }, 4, null);
    }

    private final void G0(SmartKeyRealmObject smartKey, int code) {
        U7.G.c(this, new long[]{0, 250, 250, 250, 250, 250});
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        View viewO = I0().o();
        C1346t.e(viewO, "getRoot(...)");
        ((ShortMessage) companion.b(viewO, R.string.label_smart_key_unlock_error, -1, R.color.o2).n(new e(code))).Q();
        p066w8.d dVarJ0 = J0();
        X2 x2O0 = O0();
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p066w8.d.c(dVarJ0, new ActionCreate[]{x2O0.p(contextRequireContext, code, smartKey)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.J1();
        return G.a;
    }

    private final SmartKeyFragmentArgs H0() {
        return (SmartKeyFragmentArgs) this.args.getValue();
    }

    private final void H1() {
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        q1.H(toolbarOnlineCheckInAssign, R.animator.fade_out, 0, 4, null, null, 24, null);
        LinearLayout layoutRoom = I0().B;
        C1346t.e(layoutRoom, "layoutRoom");
        q1.H(layoutRoom, R.animator.fade_out, 0, 4, null, null, 24, null);
        ConstraintLayout layoutGuideTab = I0().A;
        C1346t.e(layoutGuideTab, "layoutGuideTab");
        q1.H(layoutGuideTab, R.animator.fade_out, 0, 4, null, null, 24, null);
        AppCompatImageView viewUnlockTutorial = I0().L;
        C1346t.e(viewUnlockTutorial, "viewUnlockTutorial");
        viewUnlockTutorial.setVisibility(8);
        View viewUnlockTap = I0().K;
        C1346t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
        Button button = I0().J;
        C1346t.c(button);
        if (button.getVisibility() == 0) {
            q1.H(button, R.animator.fade_out, 0, 4, null, null, 24, null);
        }
        Button buttonMinimumAttendant = I0().x;
        C1346t.e(buttonMinimumAttendant, "buttonMinimumAttendant");
        if (buttonMinimumAttendant.getVisibility() == 0) {
            Button buttonMinimumAttendant2 = I0().x;
            C1346t.e(buttonMinimumAttendant2, "buttonMinimumAttendant");
            q1.H(buttonMinimumAttendant2, R.animator.fade_out, 0, 4, null, null, 24, null);
        }
        OnlineCheckInVideoView.j0(I0().C, p058ta.c.UNLOCK_START, null, false, new Ka.a() { // from class: K9.y
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.I1(this.a);
            }
        }, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.E1();
        return G.a;
    }

    private final void J1() {
        OnlineCheckInVideoView.j0(I0().C, p058ta.c.UNLOCKING, getString(R.string.label_smart_key_unlock_operation_wait_message), false, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M1(int code) {
        X8.a.a.b(new ShowSnackbarEvent(N1(this, code)));
    }

    private static final A9.a.ErrorNotice N1(final SmartKeyFragment smartKeyFragment, int i2) {
        UnLockError unLockErrorQ1 = Q1(smartKeyFragment, i2);
        Ka.a aVar = unLockErrorQ1.getIsRetry() ? new Ka.a() { // from class: K9.u
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.O1(this.a);
            }
        } : null;
        String string = smartKeyFragment.getString(R.string.label_smart_key_unlock_error_title);
        C1346t.e(string, "getString(...)");
        return new A9.a.ErrorNotice(string, unLockErrorQ1.getMessage(), new Ka.a() { // from class: K9.v
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.P1();
            }
        }, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.q1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(Intent intent) {
        int intExtra = intent.getIntExtra("ext_notify_type", -1);
        int intExtra2 = intent.getIntExtra("ext_result", -1);
        if (intExtra == 100 || intExtra == 101) {
            y0(intExtra2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
    
        if (r5.equals("0xFC") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (r5.equals("0xFA") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
    
        if (r5.equals("0xF9") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r5.equals("0x48") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (r5.equals("0x47") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r5.equals("0x46") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        r0.d(true);
        r0.c(r4.getString(jp.tokyodisneyresort.portalapp.R.string.label_smart_key_unlock_error_ble));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (r5.equals("0x10") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ab, code lost:
    
        r0.c(r4.getString(jp.tokyodisneyresort.portalapp.R.string.label_smart_key_unlock_error_room));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ce, code lost:
    
        if (r5.equals("0x04") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        r0.d(true);
        r0.c(r4.getString(jp.tokyodisneyresort.portalapp.R.string.label_smart_key_unlock_error_timeout));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final UnLockError Q1(SmartKeyFragment smartKeyFragment, int i2) {
        UnLockError unLockError = new UnLockError(null, false, 3, null);
        p032kotlin.jvm.internal.U u = p032kotlin.jvm.internal.U.a;
        Locale locale = Locale.US;
        String string = smartKeyFragment.getString(R.string.label_smart_key_unlock_status_format);
        C1346t.e(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        C1346t.e(str, "format(...)");
        switch (str.hashCode()) {
            case 1546828:
                break;
            case 1546842:
                if (str.equals("0x0B")) {
                    unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_dead_bolt));
                }
                unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_front));
                break;
            case 1546855:
                break;
            case 1546923:
                if (str.equals("0x36")) {
                    unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_incorrect_card_date));
                }
                unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_front));
                break;
            case 1546954:
                break;
            case 1546955:
                break;
            case 1546956:
                break;
            case 1547515:
                break;
            case 1547523:
                break;
            case 1547525:
                break;
            case 1547526:
                if (str.equals("0xFD")) {
                    unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_bluetooth));
                }
                unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_front));
                break;
            default:
                unLockError.c(smartKeyFragment.getString(R.string.label_smart_key_unlock_error_front));
                break;
        }
        return unLockError;
    }

    private final void R0() {
        LinearLayout layoutRoom = I0().B;
        C1346t.e(layoutRoom, "layoutRoom");
        q1.H(layoutRoom, R.animator.fade_out, 4, 0, null, null, 28, null);
        ConstraintLayout layoutGuideTab = I0().A;
        C1346t.e(layoutGuideTab, "layoutGuideTab");
        q1.H(layoutGuideTab, R.animator.fade_out, 4, 0, null, null, 28, null);
        View viewUnlockTap = I0().K;
        C1346t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
        Button unlockButton = I0().J;
        C1346t.e(unlockButton, "unlockButton");
        q1.H(unlockButton, R.animator.fade_out, 4, 0, null, null, 28, null);
        Button buttonMinimumAttendant = I0().x;
        C1346t.e(buttonMinimumAttendant, "buttonMinimumAttendant");
        q1.H(buttonMinimumAttendant, R.animator.fade_out, 4, 0, null, null, 28, null);
    }

    private final void R1() {
        Long lNn;
        SQLiteDatabase readableDatabase = new b7.c(requireContext()).getReadableDatabase();
        SmartKeyRealmObject smartKeyRealmObjectD0 = I0().C.d0();
        b7.b bVarF = b7.b.f(readableDatabase, (smartKeyRealmObjectD0 == null || (lNn = smartKeyRealmObjectD0.nn()) == null) ? -1L : lNn.longValue());
        if (bVarF != null) {
            com.miwa.alv2core.ble.a aVar = this.alvServiceStart;
            if (aVar != null) {
                aVar.b(bVarF.n(), -70, -65, 10000);
            }
            H1();
            return;
        }
        v0();
        String string = getString(R.string.label_smart_key_unlock_error_title);
        C1346t.e(string, "getString(...)");
        String string2 = getString(R.string.label_smart_key_unlock_error_front);
        C1346t.e(string2, "getString(...)");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, string2, new Ka.a() { // from class: K9.s
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.S1();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S1() {
        return G.a;
    }

    private final void T1() {
        if (this.isReceiverRegistered) {
            com.miwa.alv2core.ble.a aVar = this.alvServiceStart;
            if (aVar != null) {
                aVar.c();
            }
            try {
                Context context = getContext();
                if (context != null) {
                    context.unregisterReceiver(this.unlockReceiver);
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                String simpleName = O.b(SmartKeyFragment.class).getSimpleName();
                if (message == null) {
                    message = "Attempted to call method warning().";
                }
                com.google.firebase.crashlytics.a.a().d(new Exception(simpleName + " - " + message));
            }
            this.isReceiverRegistered = false;
        }
    }

    private final void U1(SmartKeyRealmObject smartKey) {
        U7.G.b(this, 250L);
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        View viewO = I0().o();
        C1346t.e(viewO, "getRoot(...)");
        ((ShortMessage) ShortMessage.Companion.d(companion, viewO, R.string.label_smart_key_unlock_success, -1, 0, 8, null).n(new l(smartKey, this))).Q();
        p066w8.d dVarJ0 = J0();
        X2 x2O0 = O0();
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p066w8.d.c(dVarJ0, new ActionCreate[]{x2O0.p(contextRequireContext, 0, smartKey)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(SmartKeyFragment smartKeyFragment, c.a result) {
        C1346t.f(result, "result");
        if (result.b() == -1) {
            smartKeyFragment.q1();
            return;
        }
        A a = smartKeyFragment.showSnackbarOwner;
        if (a != null) {
            a.L0(smartKeyFragment.D0(smartKeyFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(SmartKeyFragment smartKeyFragment, SmartKeyVideo it) {
        C1346t.f(it, "it");
        smartKeyFragment.y1(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(final SmartKeyFragment smartKeyFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (smartKeyFragment.isDownloaded) {
            p066w8.d.c(smartKeyFragment.J0(), new ActionCreate[]{smartKeyFragment.O0().f(smartKeyFragment.I0().C.d0())}, null, null, 6, null);
            U uK0 = smartKeyFragment.K0();
            SmartKeyRealmObject smartKeyRealmObjectD0 = smartKeyFragment.I0().C.d0();
            uK0.P0(false, smartKeyRealmObjectD0 != null ? smartKeyRealmObjectD0.hn() : null);
        }
        if (C1946s.H(it.getError())) {
            smartKeyFragment.C1(R.string.label_smart_key_download_error_wait);
        } else if (C1946s.F(it.getError())) {
            smartKeyFragment.C1(R.string.label_smart_key_download_error_attention);
        } else if (C1946s.G(it.getError())) {
            String string = smartKeyFragment.getString(R.string.label_smart_check_in_attention_title);
            C1346t.e(string, "getString(...)");
            String string2 = smartKeyFragment.getString(R.string.label_smart_check_in_download_auth_error_message);
            C1346t.e(string2, "getString(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, string2, new Ka.a() { // from class: K9.b
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.Z0();
                }
            }, null)));
            smartKeyFragment.w1();
        } else if (C1946s.S(it.getError())) {
            String string3 = smartKeyFragment.getString(R.string.label_snack_bar_title_error);
            C1346t.e(string3, "getString(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string3, "", new Ka.a() { // from class: K9.c
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.a1();
                }
            }, new Ka.a() { // from class: K9.d
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.b1(this.a);
                }
            })));
            smartKeyFragment.w1();
        } else if (C1946s.y(it.getError()) || C1946s.h0(it.getError()) || C1946s.i0(it.getError()) || C1946s.e0(it.getError()) || C1946s.f0(it.getError()) || C1946s.d0(it.getError()) || C1946s.g0(it.getError())) {
            String string4 = smartKeyFragment.getString(R.string.label_snack_bar_title_error);
            C1346t.e(string4, "getString(...)");
            Throwable error = it.getError();
            Context contextRequireContext = smartKeyFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string4, C1946s.h(error, contextRequireContext, false, null, 6, null), new Ka.a() { // from class: K9.e
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.c1();
                }
            }, null)));
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
        } else if (C1946s.n(it.getError())) {
            final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: K9.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.d1(this.a, it, (Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: K9.g
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.e1(this.a, yB, (String) obj);
                }
            });
            yB.N(smartKeyFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
        } else if (C1946s.o(it.getError())) {
            Y.INSTANCE.b(new Ka.l() { // from class: K9.h
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.g1(this.a, it, (Y.a) obj);
                }
            }).N(smartKeyFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
        } else {
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
            Context contextRequireContext2 = smartKeyFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: K9.i
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.h1();
                }
            }, new Ka.a() { // from class: K9.j
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.i1(this.a);
                }
            }, null, null, false, 48, null);
        }
        smartKeyFragment.isDownloaded = false;
        p066w8.d dVarJ0 = smartKeyFragment.J0();
        X2 x2O0 = smartKeyFragment.O0();
        Throwable error2 = it.getError();
        it.getError().printStackTrace();
        G g2 = G.a;
        p066w8.d.c(dVarJ0, new ActionCreate[]{x2O0.v("SmartKey Error : " + error2 + ", StackTrace : " + g2)}, null, null, 6, null);
        return g2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.B1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(SmartKeyFragment smartKeyFragment, B8.b bVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(smartKeyFragment.getString(R.string.label_online_check_in_address_not_found_title));
        Throwable error = bVar.getError();
        Context contextRequireContext = smartKeyFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(true);
        build.g(8388611);
        String string = smartKeyFragment.getString(R.string.label_online_check_in_address_not_found_button);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(final SmartKeyFragment smartKeyFragment, final Y y, String it) {
        C1346t.f(it, "it");
        l0.a.b(smartKeyFragment.new b(), new Ka.a() { // from class: K9.t
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.f1(this.a, y);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(SmartKeyFragment smartKeyFragment, Y y) {
        Context contextRequireContext = y.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        smartKeyFragment.V0(contextRequireContext, smartKeyFragment.K0());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(SmartKeyFragment smartKeyFragment, B8.b bVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(smartKeyFragment.getString(R.string.label_online_check_in_address_overseas_title));
        Throwable error = bVar.getError();
        Context contextRequireContext = smartKeyFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(true);
        build.g(8388611);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.B1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j1(SmartKeyFragment smartKeyFragment) {
        if (smartKeyFragment.isSearching) {
            smartKeyFragment.v0();
        } else {
            ConstraintLayout toolbarOnlineCheckInAssign = smartKeyFragment.I0().I;
            C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
            if (toolbarOnlineCheckInAssign.getVisibility() == 0) {
                smartKeyFragment.requireActivity().finish();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(SmartKeyFragment smartKeyFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        u activity = smartKeyFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1(final SmartKeyFragment smartKeyFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        final SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        smartKeyFragment.I0().C.setSmartKey(smartKey);
        if (zBooleanValue) {
            O7.G gOn = smartKey.on();
            int i2 = gOn == null ? -1 : c.a[gOn.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3 || i2 == 4) {
                    if (smartKeyFragment.isCheckIn) {
                        smartKeyFragment.u1();
                    } else {
                        smartKeyFragment.w1();
                    }
                } else if (i2 != 5) {
                    com.google.firebase.crashlytics.a.a().d(new Exception(O.b(SmartKeyFragment.class).getSimpleName() + " - Invalid Key Status."));
                } else {
                    Context contextRequireContext = smartKeyFragment.requireContext();
                    C1346t.e(contextRequireContext, "requireContext(...)");
                    if (C1913Y0.h(smartKey, contextRequireContext)) {
                        smartKeyFragment.A1(onlineCheckInUiState.getSmartKey());
                        smartKeyFragment.K0().U0("OnlineCheckIn_SmartKey_", smartKey.hn());
                    } else {
                        smartKeyFragment.w1();
                    }
                }
            } else if (smartKeyFragment.isCheckIn) {
                smartKeyFragment.u1();
            } else {
                smartKeyFragment.D1();
            }
        }
        smartKeyFragment.I0().I.setOnOnlineCheckInGroupAssignListener(new Ka.a() { // from class: K9.k
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.m1(this.a, smartKey);
            }
        });
        smartKeyFragment.x0(smartKey, onlineCheckInUiState.getOnlineCheckInGroup());
        List<PartyGroup> listB = onlineCheckInUiState.b();
        Date selectDate = smartKeyFragment.H0().getSelectDate();
        OnlineCheckinGroup onlineCheckInGroup = onlineCheckInUiState.getOnlineCheckInGroup();
        smartKeyFragment.buttonShareOnClicks = smartKeyFragment.E0(smartKeyFragment, listB, smartKey, selectDate, onlineCheckInGroup != null ? smartKeyFragment.S0(onlineCheckInGroup) : false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1(SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
        String str;
        smartKeyFragment.buttonShareOnClicks.invoke();
        O7.G gOn = smartKeyRealmObject.on();
        int i2 = gOn == null ? -1 : c.a[gOn.ordinal()];
        if (i2 != 1) {
            str = "OnlineCheckIn_Before_Key_Download_";
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                if (i2 != 5) {
                    com.google.firebase.crashlytics.a.a().d(new Exception(O.b(SmartKeyFragment.class).getSimpleName() + " - Invalid Key Status."));
                    str = null;
                } else {
                    Context contextRequireContext = smartKeyFragment.requireContext();
                    C1346t.e(contextRequireContext, "requireContext(...)");
                    if (C1913Y0.h(smartKeyRealmObject, contextRequireContext)) {
                        str = "OnlineCheckIn_SmartKey_";
                    }
                }
            }
        } else {
            str = "OnlineCheckIn_Touch_";
        }
        if (str != null) {
            smartKeyFragment.K0().V0("key_assignIconList", "smart_key", str, smartKeyRealmObject.hn());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n1(SmartKeyFragment smartKeyFragment, G7.l keyResponse) {
        C1346t.f(keyResponse, "keyResponse");
        smartKeyFragment.F0(keyResponse.a().i());
        return G.a;
    }

    private final void o1() {
        IntentFilter intentFilter = new IntentFilter("com.miwa.miwasppservice.action_notify");
        intentFilter.addAction("com.miwa.miwasppservice.action_mnt_notify");
        Context context = getContext();
        if (context != null) {
            C1936n.x(context, this.unlockReceiver, intentFilter);
        }
        this.isReceiverRegistered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(SmartKeyFragment smartKeyFragment, c.a result) {
        C1346t.f(result, "result");
        if (result.b() == -1) {
            smartKeyFragment.q1();
            return;
        }
        A a = smartKeyFragment.showSnackbarOwner;
        if (a != null) {
            a.L0(smartKeyFragment.B0(smartKeyFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q1() {
        if (!L0(this)) {
            this.bluetoothPermissionLauncher.a(M0());
            return;
        }
        Boolean boolT0 = T0(this);
        if (boolT0 == null) {
            K1(this, new Ka.a() { // from class: K9.n
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.r1(this.a);
                }
            });
            return;
        }
        if (C1346t.a(boolT0, Boolean.FALSE)) {
            this.bluetoothEnableLauncher.a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        } else if (!U0(this)) {
            p1(this, new Ka.a() { // from class: K9.o
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.s1(this.a);
                }
            }, new Ka.l() { // from class: K9.p
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.t1(this.a, (ResolvableApiException) obj);
                }
            });
        } else {
            o1();
            R1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(SmartKeyFragment smartKeyFragment, Map permissions2) {
        C1346t.f(permissions2, "permissions");
        Boolean bool = (Boolean) permissions2.get("android.permission.BLUETOOTH_SCAN");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        Boolean bool2 = (Boolean) permissions2.get("android.permission.BLUETOOTH_CONNECT");
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
        Boolean bool3 = (Boolean) permissions2.get("android.permission.ACCESS_FINE_LOCATION");
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
        if (zBooleanValue && zBooleanValue2 && zBooleanValue3) {
            smartKeyFragment.q1();
            return;
        }
        if (zBooleanValue && zBooleanValue2) {
            A a = smartKeyFragment.showSnackbarOwner;
            if (a != null) {
                a.L0(smartKeyFragment.D0(smartKeyFragment));
                return;
            }
            return;
        }
        A a2 = smartKeyFragment.showSnackbarOwner;
        if (a2 != null) {
            a2.L0(smartKeyFragment.C0(smartKeyFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(SmartKeyFragment smartKeyFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        u activity = smartKeyFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.q1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(SmartKeyFragment smartKeyFragment, ResolvableApiException e2) {
        C1346t.f(e2, "e");
        try {
            PendingIntent pendingIntentC = e2.c();
            C1346t.e(pendingIntentC, "getResolution(...)");
            smartKeyFragment.locationSettingLauncher.a(new c.g.a(pendingIntentC).a());
        } catch (IntentSender.SendIntentException unused) {
            A a = smartKeyFragment.showSnackbarOwner;
            if (a != null) {
                a.L0(smartKeyFragment.D0(smartKeyFragment));
            }
        }
        return G.a;
    }

    private final void u1() {
        final SmartKeyRealmObject smartKeyRealmObjectD0 = I0().C.d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        toolbarOnlineCheckInAssign.setVisibility(4);
        OnlineCheckInVideoView.q0(I0().C, p058ta.c.AFTER_CHECK_IN, false, new Ka.a() { // from class: K9.x
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.v1(smartKeyRealmObjectD0, this);
            }
        }, 2, null);
        this.isCheckIn = false;
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0() {
        com.miwa.alv2core.ble.a aVar = this.alvServiceStart;
        if (aVar != null) {
            aVar.c();
        }
        View viewUnlockTap = I0().K;
        C1346t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(SmartKeyRealmObject smartKeyRealmObject, SmartKeyFragment smartKeyFragment) {
        O7.G gOn = smartKeyRealmObject.on();
        int i2 = gOn == null ? -1 : c.a[gOn.ordinal()];
        if (i2 == 1) {
            smartKeyFragment.D1();
        } else {
            if (i2 != 2) {
                throw new IllegalArgumentException();
            }
            smartKeyFragment.w1();
        }
        return G.a;
    }

    private final void w1() {
        SmartKeyRealmObject smartKeyRealmObjectD0 = I0().C.d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        ConstraintLayout toolbarOnlineCheckInAssign = I0().I;
        C1346t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        q1.H(toolbarOnlineCheckInAssign, R.animator.fade_in, 0, 0, null, null, 28, null);
        TextView textTitle = I0().H;
        C1346t.e(textTitle, "textTitle");
        d1.i(textTitle, R.string.label_smart_key_download_title, new Object[0]);
        TextView textTitle2 = I0().H;
        C1346t.e(textTitle2, "textTitle");
        q1.H(textTitle2, R.animator.fade_in, 0, 0, null, null, 28, null);
        TextView textMessage = I0().F;
        C1346t.e(textMessage, "textMessage");
        q1.H(textMessage, R.animator.fade_out, 4, 0, null, null, 28, null);
        Button buttonDownloadKey = I0().w;
        C1346t.e(buttonDownloadKey, "buttonDownloadKey");
        q1.H(buttonDownloadKey, R.animator.fade_in, 0, 0, null, null, 28, null);
        I0().w.setClickable(true);
        Button buttonDownloadKey2 = I0().w;
        C1346t.e(buttonDownloadKey2, "buttonDownloadKey");
        buttonDownloadKey2.setOnClickListener(new f(buttonDownloadKey2, this, smartKeyRealmObjectD0));
        OnlineCheckInVideoView.q0(I0().C, p058ta.c.KEY_BEFORE_DOWNLOAD, true, null, 4, null);
        R0();
        K0().U0("OnlineCheckIn_Before_Key_Download_", smartKeyRealmObjectD0.hn());
    }

    private final void x0(SmartKeyRealmObject smartKey, OnlineCheckinGroup onlineCheckInGroup) {
        if (onlineCheckInGroup != null) {
            if (u0(onlineCheckInGroup)) {
                I0().I.setKeyAssignList(onlineCheckInGroup);
                Button buttonShare = I0().y;
                C1346t.e(buttonShare, "buttonShare");
                buttonShare.setVisibility(smartKey.on() == O7.G.d ? 0 : 8);
                Button buttonShare2 = I0().y;
                C1346t.e(buttonShare2, "buttonShare");
                buttonShare2.setOnClickListener(new d(buttonShare2, this));
                return;
            }
        }
        I0().I.I();
        Button buttonShare3 = I0().y;
        C1346t.e(buttonShare3, "buttonShare");
        buttonShare3.setVisibility(8);
    }

    private final void y0(final int code) {
        Integer numValueOf;
        p058ta.c cVar;
        T1();
        C1282g0 c1282g0 = this.repeatOlcSoundEffect;
        if (c1282g0 != null) {
            c1282g0.c();
        }
        final SmartKeyRealmObject smartKeyRealmObjectD0 = I0().C.d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        if (code != 0) {
            numValueOf = code != 252 ? Integer.valueOf(C1913Y0.y(smartKeyRealmObjectD0)) : null;
        } else {
            numValueOf = Integer.valueOf(C1913Y0.z(smartKeyRealmObjectD0));
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            C1282g0 c1282g1 = this.singleOlcSoundEffect;
            if (c1282g1 != null) {
                C1282g0.e(c1282g1, iIntValue, false, 2, null);
            }
        }
        OnlineCheckInVideoView onlineCheckInVideoView = I0().C;
        if (code == 0) {
            cVar = p058ta.c.UNLOCKING_SUCCESS;
        } else if (code == 252) {
            cVar = p058ta.c.UNLOCKING_CANCEL;
        } else {
            cVar = this.isConnected ? p058ta.c.UNLOCKING_ERROR_SEARCHED : p058ta.c.UNLOCKING_ERROR_NO_SEARCH;
        }
        OnlineCheckInVideoView.j0(onlineCheckInVideoView, cVar, null, false, new Ka.a() { // from class: K9.r
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.A0(this.a, smartKeyRealmObjectD0, code);
            }
        }, 6, null);
        this.isConnected = false;
    }

    private final void y1(SmartKeyVideo smartKeyVideo) {
        final SmartKeyRealmObject smartKey = smartKeyVideo.getSmartKey();
        if (smartKey == null) {
            return;
        }
        K0().P0(true, smartKey.hn());
        C1282g0 c1282g0 = this.singleOlcSoundEffect;
        if (c1282g0 != null) {
            C1282g0.e(c1282g0, C1913Y0.u(smartKey), false, 2, null);
        }
        OnlineCheckInVideoView.i0(I0().C, p058ta.c.KEY_COMPLETED_DOWNLOAD, smartKey.hn(), smartKey.an(), smartKeyVideo.getIsVip(), null, false, new Ka.a() { // from class: K9.q
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.z1(this.a, smartKey);
            }
        }, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z1(SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
        p066w8.d.c(smartKeyFragment.J0(), new ActionCreate[]{smartKeyFragment.O0().l(smartKeyFragment.H0().getId())}, null, null, 6, null);
        smartKeyFragment.K0().U0("OnlineCheckIn_SmartKey_", smartKeyRealmObject.hn());
        return G.a;
    }

    public A9.a.BluetoothNotice B0(Fragment fragment) {
        return s.a.l(this, fragment);
    }

    public A9.a.BluetoothNotice C0(Fragment fragment) {
        return s.a.o(this, fragment);
    }

    public A9.a.GpsNoticeSmartCheckIn D0(Fragment fragment) {
        return s.a.r(this, fragment);
    }

    public Ka.a<G> E0(Fragment fragment, List<? extends PartyGroup> list, SmartKeyRealmObject smartKeyRealmObject, Date date, boolean z) {
        return x.b.d(this, fragment, list, smartKeyRealmObject, date, z);
    }

    public final t6 I0() {
        t6 t6Var = this.binding;
        if (t6Var != null) {
            return t6Var;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d J0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U K0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public void K1(Fragment fragment, Ka.a<G> aVar) {
        s.a.C(this, fragment, aVar);
    }

    public boolean L0(Fragment fragment) {
        return s.a.u(this, fragment);
    }

    public void L1(Context context, FragmentManager fragmentManager) {
        InterfaceC1284h0.b.h(this, context, fragmentManager);
    }

    public String[] M0() {
        return s.a.v(this);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void N0(TokenCallbackData tokenCallbackData) {
        InterfaceC1284h0.b.c(this, tokenCallbackData);
    }

    public final X2 O0() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore P0() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public boolean S0(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.h(this, onlineCheckinGroup);
    }

    public Boolean T0(Fragment fragment) {
        return s.a.w(this, fragment);
    }

    public boolean U0(Fragment fragment) {
        return s.a.x(this, fragment);
    }

    public void V0(Context context, U u) {
        InterfaceC1284h0.b.b(this, context, u);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void W(UpdateProfileCallbackData data) {
        C1346t.f(data, "data");
        List<String> listA = InterfaceC1284h0.INSTANCE.a();
        if (listA == null || !listA.isEmpty()) {
            for (String str : listA) {
                OneIDError error = data.getError();
                if (C1346t.a(str, error != null ? error.getCode() : null)) {
                    Context contextRequireContext = requireContext();
                    C1346t.e(contextRequireContext, "requireContext(...)");
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    C1346t.e(childFragmentManager, "getChildFragmentManager(...)");
                    L1(contextRequireContext, childFragmentManager);
                    return;
                }
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void j(TokenCallbackData tokenCallbackData) {
        InterfaceC1284h0.b.e(this, tokenCallbackData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        C1346t.f(context, "context");
        super.onAttach(context);
        this.showSnackbarOwner = context instanceof A ? (A) context : null;
        this.singleOlcSoundEffect = new C1282g0(context);
        this.repeatOlcSoundEffect = new C1282g0(context);
        if (this.showSnackbarOwner != null) {
            return;
        }
        throw new ClassCastException(context + " must implement ShowSnackbarOwner");
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        this.isCheckIn = H0().getIsCheckIn();
        this.alvServiceStart = new com.miwa.alv2core.ble.a(requireContext(), getString(R.string.miwalock_serial_key));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        x1(t6.D(inflater, container, false));
        View viewO = I0().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        C1282g0 c1282g0 = this.singleOlcSoundEffect;
        if (c1282g0 != null) {
            c1282g0.g();
        }
        C1282g0 c1282g1 = this.repeatOlcSoundEffect;
        if (c1282g1 != null) {
            c1282g1.g();
        }
        T1();
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        p066w8.d.c(J0(), new ActionCreate[]{O0().l(H0().getId()), O0().x(H0().getId())}, null, null, 6, null);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: K9.A
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.j1(this.a);
            }
        });
        I0().I.setNavigationOnClickListener(new Ka.a() { // from class: K9.B
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.k1(this.a);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = P0().X();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX, viewLifecycleOwner, new Ka.l() { // from class: K9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.l1(this.a, (p079za.q) obj);
            }
        });
        LiveData<G7.l> liveDataY = P0().Y();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner2, new Ka.l() { // from class: K9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.n1(this.a, (G7.l) obj);
            }
        });
        LiveData<SmartKeyVideo> liveDataS = P0().S();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS, viewLifecycleOwner3, new Ka.l() { // from class: K9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.X0(this.a, (SmartKeyVideo) obj);
            }
        });
        LiveData<B8.b> liveDataA = P0().a();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner4, new Ka.l() { // from class: K9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.Y0(this.a, (B8.b) obj);
            }
        });
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.t2);
    }

    public void p1(Fragment fragment, Ka.a<G> aVar, Ka.l<? super ResolvableApiException, G> lVar) {
        s.a.y(this, fragment, aVar, lVar);
    }

    @Override // p029k9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void t0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.f(this, updateProfileCallbackData);
    }

    public boolean u0(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.c(this, onlineCheckinGroup);
    }

    public final void x1(t6 t6Var) {
        C1346t.f(t6Var, "<set-?>");
        this.binding = t6Var;
    }
}
