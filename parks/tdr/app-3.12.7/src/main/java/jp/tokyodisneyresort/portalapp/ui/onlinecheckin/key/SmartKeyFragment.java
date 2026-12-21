package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key;

import B9.OnlineCheckInUiState;
import B9.s;
import D7.OnlineCheckinKeyResponseV4;
import D9.MinimumAttendFragmentArgs;
import H9.OnlineCheckInGuideFragmentArgs;
import I9.OnlineCheckInInformationFragmentArgs;
import J9.SmartKeyFragmentArgs;
import J9.UnLockError;
import K8.Z;
import X8.ShowSnackbarEvent;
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
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.view.OnBackPressedDispatcher;
import com.disney.id.android.Guest;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGuideTabLayout;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.SmartKeyFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4377i0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p128j9.A;
import p128j9.x;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5054r6;
import p283v8.ActionCreate;
import p296w8.C5617x3;
import p296w8.SmartKeyVideo;
import p311xa.A0;
import p311xa.C5733n;
import p311xa.C5742s;
import p311xa.H;
import p311xa.a1;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: SmartKeyFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u0097\u0001\u0018\u0000 §\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003M¨\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00072\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0006J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010 J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0013J\u001f\u0010-\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u0010 J!\u00102\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J+\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020<2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020@2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010\u0006J\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\u0006J\u0017\u0010J\u001a\u00020\u00072\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010uR\u0016\u0010~\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010uR\u0017\u0010\u0080\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010uR\u0018\u0010\u0082\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010uR\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R \u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0096\u0001\u001a\u00030\u0091\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R7\u0010¡\u0001\u001a\"\u0012\u001d\u0012\u001b\u0012\u0005\u0012\u00030\u009d\u0001 \u009e\u0001*\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u00010\u009c\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R'\u0010£\u0001\u001a\u0012\u0012\r\u0012\u000b \u009e\u0001*\u0004\u0018\u00010$0$0\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010 \u0001R)\u0010¦\u0001\u001a\u0014\u0012\u000f\u0012\r \u009e\u0001*\u0005\u0018\u00010¤\u00010¤\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010 \u0001¨\u0006©\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment;", "La7/b;", "LB9/s;", "Lj9/x;", "Ljp/tokyodisneyresort/portalapp/utils/j0;", "<init>", "()V", "Lza/G;", "u1", "D1", "w1", "B1", "Lw8/a4;", "smartKeyVideo", "y1", "(Lw8/a4;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "A1", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "H1", "E1", "F1", "J1", "R0", "", "isLounge", "E0", "(Z)V", "", "resId", "C1", "(I)V", "q1", "o1", "T1", "Landroid/content/Intent;", "intent", "Q0", "(Landroid/content/Intent;)V", "R1", "w0", "code", "y0", "U1", "F0", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;I)V", "M1", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "x0", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onPause", "Lcom/disney/id/android/UpdateProfileCallbackData;", Guest.DATA, "S", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "Lt7/r6;", "b", "Lt7/r6;", "H0", "()Lt7/r6;", "x1", "(Lt7/r6;)V", "binding", "Ls7/U;", "c", "Ls7/U;", "J0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lv8/d;", "d", "Lv8/d;", "I0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "P0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "f", "Lw8/x3;", "N0", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "g", "Z", "isCheckIn", "Lcom/miwa/alv2core/ble/a;", "h", "Lcom/miwa/alv2core/ble/a;", "alvServiceStart", "i", "isSearching", "j", "isConnected", "k", "isDownloaded", "l", "isReceiverRegistered", "Lj9/A;", "m", "Lj9/A;", "showSnackbarOwner", "Ljp/tokyodisneyresort/portalapp/utils/i0;", "n", "Ljp/tokyodisneyresort/portalapp/utils/i0;", "singleOlcSoundEffect", "o", "repeatOlcSoundEffect", "Lkotlin/Function0;", "p", "LKa/a;", "buttonShareOnClicks", "LJ9/G;", "q", "LN1/g;", "G0", "()LJ9/G;", "args", "jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$m", "r", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$m;", "unlockReceiver", "Lc/c;", "", "", "kotlin.jvm.PlatformType", "s", "Lc/c;", "bluetoothPermissionLauncher", "t", "bluetoothEnableLauncher", "Lc/g;", "u", "locationSettingLauncher", "v", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartKeyFragment extends p008a7.b implements s, x, InterfaceC4379j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AbstractC5054r6 binding;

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

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isCheckIn;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private com.miwa.alv2core.ble.a alvServiceStart;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isSearching;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isConnected;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isDownloaded;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean isReceiverRegistered;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private A showSnackbarOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private C4377i0 singleOlcSoundEffect;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private C4377i0 repeatOlcSoundEffect;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> buttonShareOnClicks = new Ka.a() { // from class: J9.a
        @Override // Ka.a
        public final Object invoke() {
            return SmartKeyFragment.t0();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final kotlin.g args = new kotlin.g(O.b(SmartKeyFragmentArgs.class), new k(this));

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final m unlockReceiver = new m();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<String[]> bluetoothPermissionLauncher;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<Intent> bluetoothEnableLauncher;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<p027c.g> locationSettingLauncher;

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (state == P.PermanentFailure) {
                SmartKeyFragment smartKeyFragment = SmartKeyFragment.this;
                Context contextRequireContext = smartKeyFragment.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                FragmentManager childFragmentManager = SmartKeyFragment.this.getChildFragmentManager();
                C4448t.e(childFragmentManager, "getChildFragmentManager(...)");
                smartKeyFragment.L1(contextRequireContext, childFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45637a;

        static {
            int[] iArr = new int[L7.G.values().length];
            try {
                iArr[L7.G.TOUCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.G.CHECKIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L7.G.ROOM_CHANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[L7.G.DEPARTURE_CHANGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[L7.G.DONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f45637a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45639b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45640a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f45641b;

            public a(View view, d dVar) {
                this.f45640a = view;
                this.f45641b = dVar;
            }

            public final void a(Long l10) {
                this.f45640a.setOnClickListener(this.f45641b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, SmartKeyFragment smartKeyFragment) {
            this.f45638a = view;
            this.f45639b = smartKeyFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45638a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45638a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45638a, this)));
            this.f45639b.buttonShareOnClicks.invoke();
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$e", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$q;", "Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "transientBottomBar", "", "event", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends BaseTransientBottomBar.q<ShortMessage> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45643b;

        e(int i10) {
            this.f45643b = i10;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(ShortMessage transientBottomBar, int event) {
            SmartKeyFragment.this.M1(this.f45643b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmartKeyRealmObject f45646c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f45648b;

            public a(View view, f fVar) {
                this.f45647a = view;
                this.f45648b = fVar;
            }

            public final void a(Long l10) {
                this.f45647a.setOnClickListener(this.f45648b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
            this.f45644a = view;
            this.f45645b = smartKeyFragment;
            this.f45646c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45644a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45644a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45644a, this)));
            this.f45645b.J0().R0(this.f45646c.Nn());
            this.f45645b.B1();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmartKeyRealmObject f45651c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45652a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f45653b;

            public a(View view, g gVar) {
                this.f45652a = view;
                this.f45653b = gVar;
            }

            public final void a(Long l10) {
                this.f45652a.setOnClickListener(this.f45653b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public g(View view, SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
            this.f45649a = view;
            this.f45650b = smartKeyFragment;
            this.f45651c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45649a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45649a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45649a, this)));
            O1.d.a(this.f45650b).M(R$id.action_smartKeyFragment_to_onlineCheckInInformation, new OnlineCheckInInformationFragmentArgs(this.f45651c.getId()).b());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45655b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45656a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f45657b;

            public a(View view, h hVar) {
                this.f45656a = view;
                this.f45657b = hVar;
            }

            public final void a(Long l10) {
                this.f45656a.setOnClickListener(this.f45657b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public h(View view, SmartKeyFragment smartKeyFragment) {
            this.f45654a = view;
            this.f45655b = smartKeyFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45654a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45654a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45654a, this)));
            if (this.f45655b.isSearching) {
                this.f45655b.w0();
                return;
            }
            A a10 = this.f45655b.showSnackbarOwner;
            if (a10 != null) {
                a10.E0();
            }
            this.f45655b.q1();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmartKeyRealmObject f45660c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f45662b;

            public a(View view, i iVar) {
                this.f45661a = view;
                this.f45662b = iVar;
            }

            public final void a(Long l10) {
                this.f45661a.setOnClickListener(this.f45662b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public i(View view, SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
            this.f45658a = view;
            this.f45659b = smartKeyFragment;
            this.f45660c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45658a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45658a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45658a, this)));
            O1.d.a(this.f45659b).M(R$id.action_smartKeyFragment_to_minimumAttendFragment, new MinimumAttendFragmentArgs(this.f45660c.getId()).b());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45664b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45665a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f45666b;

            public a(View view, j jVar) {
                this.f45665a = view;
                this.f45666b = jVar;
            }

            public final void a(Long l10) {
                this.f45665a.setOnClickListener(this.f45666b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public j(View view, SmartKeyFragment smartKeyFragment) {
            this.f45663a = view;
            this.f45664b = smartKeyFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45663a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45663a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45663a, this)));
            if (this.f45664b.isSearching) {
                this.f45664b.w0();
                return;
            }
            A a10 = this.f45664b.showSnackbarOwner;
            if (a10 != null) {
                a10.E0();
            }
            this.f45664b.q1();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class k extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45667a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Fragment fragment) {
            super(0);
            this.f45667a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45667a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45667a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$l", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$q;", "Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "transientBottomBar", "", "event", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l extends BaseTransientBottomBar.q<ShortMessage> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmartKeyRealmObject f45668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartKeyFragment f45669b;

        l(SmartKeyRealmObject smartKeyRealmObject, SmartKeyFragment smartKeyFragment) {
            this.f45668a = smartKeyRealmObject;
            this.f45669b = smartKeyFragment;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(ShortMessage transientBottomBar, int event) {
            SmartKeyRealmObject smartKeyRealmObject = this.f45668a;
            if (smartKeyRealmObject.co()) {
                smartKeyRealmObject = null;
            }
            if (smartKeyRealmObject != null) {
                SmartKeyFragment smartKeyFragment = this.f45669b;
                p283v8.d.c(smartKeyFragment.I0(), new ActionCreate[]{smartKeyFragment.N0().y(smartKeyRealmObject.getId())}, null, null, 6, null);
                O1.d.a(smartKeyFragment).M(R$id.action_smartKeyFragment_to_onlineCheckInGuideFragment, new OnlineCheckInGuideFragmentArgs(smartKeyRealmObject.getId(), LocationType.UNLOCK, 0, null, null, 28, null).f());
            }
        }
    }

    /* JADX INFO: compiled from: SmartKeyFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/SmartKeyFragment$m", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m extends BroadcastReceiver {
        m() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4448t.f(intent, "intent");
            if (!C4448t.a(intent.getAction(), "com.miwa.miwasppservice.action_mnt_notify")) {
                SmartKeyFragment.this.Q0(intent);
            } else if (intent.getIntExtra("ext_notify_type", -1) == 2) {
                SmartKeyFragment.this.F1();
            }
        }
    }

    public SmartKeyFragment() {
        p027c.c<String[]> cVarRegisterForActivityResult = registerForActivityResult(new p040d.b(), new p027c.b() { // from class: J9.l
            @Override // p027c.b
            public final void a(Object obj) {
                SmartKeyFragment.s0(this.f4331a, (Map) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.bluetoothPermissionLauncher = cVarRegisterForActivityResult;
        p027c.c<Intent> cVarRegisterForActivityResult2 = registerForActivityResult(new p040d.d(), new p027c.b() { // from class: J9.w
            @Override // p027c.b
            public final void a(Object obj) {
                SmartKeyFragment.q0(this.f4344a, (p027c.a) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.bluetoothEnableLauncher = cVarRegisterForActivityResult2;
        p027c.c<p027c.g> cVarRegisterForActivityResult3 = registerForActivityResult(new p040d.e(), new p027c.b() { // from class: J9.z
            @Override // p027c.b
            public final void a(Object obj) {
                SmartKeyFragment.W0(this.f4348a, (p027c.a) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.locationSettingLauncher = cVarRegisterForActivityResult3;
    }

    private final void A1(SmartKeyRealmObject smartKey) {
        this.isSearching = false;
        LinearLayout layoutRoom = H0().f54011B;
        C4448t.e(layoutRoom, "layoutRoom");
        s1.H(layoutRoom, R$animator.fade_in, 0, 0, null, null, 28, null);
        OnlineCheckInGuideTabLayout layoutGuideTab = H0().f54010A;
        C4448t.e(layoutGuideTab, "layoutGuideTab");
        s1.H(layoutGuideTab, R$animator.fade_in, 0, 0, null, null, 28, null);
        H0().f54010A.setNewBadge(a1.q(smartKey));
        OnlineCheckInGuideTabLayout layoutGuideTab2 = H0().f54010A;
        C4448t.e(layoutGuideTab2, "layoutGuideTab");
        layoutGuideTab2.setOnClickListener(new g(layoutGuideTab2, this, smartKey));
        View viewUnlockTap = H0().f54020K;
        C4448t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(0);
        View viewUnlockTap2 = H0().f54020K;
        C4448t.e(viewUnlockTap2, "viewUnlockTap");
        viewUnlockTap2.setOnClickListener(new h(viewUnlockTap2, this));
        Button button = H0().f54019J;
        C4448t.c(button);
        s1.H(button, R$animator.fade_in, 0, 0, null, null, 28, null);
        button.setOnClickListener(new j(button, this));
        if (a1.p(smartKey)) {
            Button buttonMinimumAttendant = H0().f54023x;
            C4448t.e(buttonMinimumAttendant, "buttonMinimumAttendant");
            s1.H(buttonMinimumAttendant, R$animator.fade_in, 0, 0, null, null, 28, null);
            Button buttonMinimumAttendant2 = H0().f54023x;
            C4448t.e(buttonMinimumAttendant2, "buttonMinimumAttendant");
            buttonMinimumAttendant2.setOnClickListener(new i(buttonMinimumAttendant2, this, smartKey));
        }
        H0().f54013D.K(smartKey.ao(), smartKey.Nn(), smartKey.Gn());
        TextView textView = H0().f54014E;
        String strLn = smartKey.Ln();
        if (strLn == null) {
            strLn = getString(R$string.label_online_check_in_no_guest_name);
            C4448t.e(strLn, "getString(...)");
        }
        textView.setText(strLn);
        TextView textView2 = H0().f54016G;
        Date dateJn = smartKey.Jn();
        String string = getString(R$string.label_online_check_in_date_format);
        C4448t.e(string, "getString(...)");
        textView2.setText(jp.tokyodisneyresort.portalapp.utils.O.a(dateJn, string));
        OnlineCheckInVideoView.l0(H0().f54012C, p246sa.c.KEY_DONE, null, true, null, 10, null);
        H0().f54021L.c(smartKey.bo(), smartKey.Nn());
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        s1.H(toolbarOnlineCheckInAssign, R$animator.fade_in, 0, 0, null, null, 28, null);
        H0().f54020K.setEnabled(true);
        H0().f54019J.setEnabled(true);
        H0().f54023x.setEnabled(true);
        OnlineCheckInUnlockTutorialView viewUnlockTutorial = H0().f54021L;
        C4448t.e(viewUnlockTutorial, "viewUnlockTutorial");
        viewUnlockTutorial.setVisibility(smartKey.co() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B1() {
        this.isDownloaded = true;
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        s1.H(toolbarOnlineCheckInAssign, R$animator.fade_out, 0, 4, null, null, 24, null);
        TextView textTitle = H0().f54017H;
        C4448t.e(textTitle, "textTitle");
        s1.H(textTitle, R$animator.fade_out, 0, 4, null, null, 24, null);
        Button buttonDownloadKey = H0().f54022w;
        C4448t.e(buttonDownloadKey, "buttonDownloadKey");
        s1.H(buttonDownloadKey, R$animator.fade_out, 0, 4, null, null, 24, null);
        H0().f54022w.setClickable(false);
        p283v8.d dVarI0 = I0();
        C5617x3 c5617x3N0 = N0();
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p283v8.d.c(dVarI0, new ActionCreate[]{c5617x3N0.w(contextRequireContext, H0().f54012C.f0())}, null, null, 6, null);
    }

    private final void C1(int resId) {
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        s1.H(toolbarOnlineCheckInAssign, R$animator.fade_in, 0, 0, null, null, 28, null);
        H0().f54017H.setText(resId);
        TextView textTitle = H0().f54017H;
        C4448t.e(textTitle, "textTitle");
        s1.H(textTitle, R$animator.fade_in, 0, 0, null, null, 28, null);
        Button buttonDownloadKey = H0().f54022w;
        C4448t.e(buttonDownloadKey, "buttonDownloadKey");
        s1.H(buttonDownloadKey, R$animator.fade_in, 0, 0, null, null, 28, null);
        H0().f54022w.setClickable(true);
    }

    private final void D1() {
        SmartKeyRealmObject smartKeyRealmObjectF0 = H0().f54012C.f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        s1.H(toolbarOnlineCheckInAssign, R$animator.fade_in, 0, 0, null, null, 28, null);
        TextView textTitle = H0().f54017H;
        C4448t.e(textTitle, "textTitle");
        f1.i(textTitle, R$string.label_smart_key_pre_check_in_title, new Object[0]);
        TextView textTitle2 = H0().f54017H;
        C4448t.e(textTitle2, "textTitle");
        s1.H(textTitle2, R$animator.fade_in, 0, 0, null, null, 28, null);
        TextView textMessage = H0().f54015F;
        C4448t.e(textMessage, "textMessage");
        f1.i(textMessage, R$string.label_smart_key_pre_check_in_message, new Object[0]);
        TextView textMessage2 = H0().f54015F;
        C4448t.e(textMessage2, "textMessage");
        s1.H(textMessage2, R$animator.fade_in, 0, 0, null, null, 28, null);
        OnlineCheckInVideoView.r0(H0().f54012C, p246sa.c.KEY_PREPARATION, true, null, 4, null);
        R0();
        J0().U0("OnlineCheckIn_Touch_", smartKeyRealmObjectF0.Nn());
    }

    private final void E0(boolean isLounge) {
        this.isDownloaded = false;
        ArrayList<p270u8.m> arrayListB = isLounge ? p270u8.l.INSTANCE.b() : p270u8.l.INSTANCE.a();
        p283v8.d dVarI0 = I0();
        C5617x3 c5617x3N0 = N0();
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p283v8.d.c(dVarI0, new ActionCreate[]{c5617x3N0.g(contextRequireContext, new SmartKeyVideo(H0().f54012C.f0(), isLounge, arrayListB))}, null, null, 6, null);
    }

    private final void E1() {
        SmartKeyRealmObject smartKeyRealmObjectF0 = H0().f54012C.f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        C4377i0 c4377i0 = this.repeatOlcSoundEffect;
        if (c4377i0 != null) {
            c4377i0.d(a1.w(smartKeyRealmObjectF0), true);
        }
        View viewUnlockTap = H0().f54020K;
        C4448t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(0);
        OnlineCheckInVideoView.l0(H0().f54012C, p246sa.c.SEARCH_LOCK, getString(R$string.label_smart_key_unlock_operation_search_message), true, null, 8, null);
        this.isSearching = true;
    }

    private final void F0(SmartKeyRealmObject smartKey, int code) {
        H.c(this, new long[]{0, 250, 250, 250, 250, 250});
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        View viewO = H0().o();
        C4448t.e(viewO, "getRoot(...)");
        companion.b(viewO, R$string.label_smart_key_unlock_error, -1, R$color.f37732o2).n(new e(code)).Q();
        p283v8.d dVarI0 = I0();
        C5617x3 c5617x3N0 = N0();
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p283v8.d.c(dVarI0, new ActionCreate[]{c5617x3N0.p(contextRequireContext, code, smartKey)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F1() {
        this.isSearching = false;
        this.isConnected = true;
        View viewUnlockTap = H0().f54020K;
        C4448t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
        OnlineCheckInVideoView.l0(H0().f54012C, p246sa.c.SEARCHED_LOCK, getString(R$string.label_smart_key_unlock_operation_wait_message), false, new Ka.a() { // from class: J9.m
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.G1(this.f4332a);
            }
        }, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final SmartKeyFragmentArgs G0() {
        return (SmartKeyFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.J1();
        return G.f62060a;
    }

    private final void H1() {
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        s1.H(toolbarOnlineCheckInAssign, R$animator.fade_out, 0, 4, null, null, 24, null);
        LinearLayout layoutRoom = H0().f54011B;
        C4448t.e(layoutRoom, "layoutRoom");
        s1.H(layoutRoom, R$animator.fade_out, 0, 4, null, null, 24, null);
        OnlineCheckInGuideTabLayout layoutGuideTab = H0().f54010A;
        C4448t.e(layoutGuideTab, "layoutGuideTab");
        s1.H(layoutGuideTab, R$animator.fade_out, 0, 4, null, null, 24, null);
        OnlineCheckInUnlockTutorialView viewUnlockTutorial = H0().f54021L;
        C4448t.e(viewUnlockTutorial, "viewUnlockTutorial");
        viewUnlockTutorial.setVisibility(8);
        View viewUnlockTap = H0().f54020K;
        C4448t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
        Button button = H0().f54019J;
        C4448t.c(button);
        if (button.getVisibility() == 0) {
            s1.H(button, R$animator.fade_out, 0, 4, null, null, 24, null);
        }
        Button buttonMinimumAttendant = H0().f54023x;
        C4448t.e(buttonMinimumAttendant, "buttonMinimumAttendant");
        if (buttonMinimumAttendant.getVisibility() == 0) {
            Button buttonMinimumAttendant2 = H0().f54023x;
            C4448t.e(buttonMinimumAttendant2, "buttonMinimumAttendant");
            s1.H(buttonMinimumAttendant2, R$animator.fade_out, 0, 4, null, null, 24, null);
        }
        OnlineCheckInVideoView.l0(H0().f54012C, p246sa.c.UNLOCK_START, null, false, new Ka.a() { // from class: J9.y
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.I1(this.f4347a);
            }
        }, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.E1();
        return G.f62060a;
    }

    private final void J1() {
        OnlineCheckInVideoView.l0(H0().f54012C, p246sa.c.UNLOCKING, getString(R$string.label_smart_key_unlock_operation_wait_message), false, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M1(int code) {
        W8.a.f12775a.b(new ShowSnackbarEvent(N1(this, code)));
    }

    private static final p336z9.a.ErrorNotice N1(final SmartKeyFragment smartKeyFragment, int i10) {
        UnLockError unLockErrorQ1 = Q1(smartKeyFragment, i10);
        Ka.a aVar = unLockErrorQ1.getIsRetry() ? new Ka.a() { // from class: J9.u
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.O1(this.f4343a);
            }
        } : null;
        String string = smartKeyFragment.getString(R$string.label_smart_key_unlock_error_title);
        C4448t.e(string, "getString(...)");
        return new p336z9.a.ErrorNotice(string, unLockErrorQ1.getMessage(), new Ka.a() { // from class: J9.v
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.P1();
            }
        }, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.q1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P1() {
        return G.f62060a;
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
        r0.c(r4.getString(jp.tokyodisneyresort.portalapp.R$string.label_smart_key_unlock_error_ble));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (r5.equals("0x10") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ab, code lost:
    
        r0.c(r4.getString(jp.tokyodisneyresort.portalapp.R$string.label_smart_key_unlock_error_room));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ce, code lost:
    
        if (r5.equals("0x04") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        r0.d(true);
        r0.c(r4.getString(jp.tokyodisneyresort.portalapp.R$string.label_smart_key_unlock_error_timeout));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final UnLockError Q1(SmartKeyFragment smartKeyFragment, int i10) {
        UnLockError unLockError = new UnLockError(null, false, 3, null);
        p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
        Locale locale = Locale.US;
        String string = smartKeyFragment.getString(R$string.label_smart_key_unlock_status_format);
        C4448t.e(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
        C4448t.e(str, "format(...)");
        switch (str.hashCode()) {
            case 1546828:
                break;
            case 1546842:
                if (str.equals("0x0B")) {
                    unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_dead_bolt));
                }
                unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_front));
                break;
            case 1546855:
                break;
            case 1546923:
                if (str.equals("0x36")) {
                    unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_incorrect_card_date));
                }
                unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_front));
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
                    unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_bluetooth));
                }
                unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_front));
                break;
            default:
                unLockError.c(smartKeyFragment.getString(R$string.label_smart_key_unlock_error_front));
                break;
        }
        return unLockError;
    }

    private final void R0() {
        LinearLayout layoutRoom = H0().f54011B;
        C4448t.e(layoutRoom, "layoutRoom");
        s1.H(layoutRoom, R$animator.fade_out, 4, 0, null, null, 28, null);
        OnlineCheckInGuideTabLayout layoutGuideTab = H0().f54010A;
        C4448t.e(layoutGuideTab, "layoutGuideTab");
        s1.H(layoutGuideTab, R$animator.fade_out, 4, 0, null, null, 28, null);
        View viewUnlockTap = H0().f54020K;
        C4448t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
        Button unlockButton = H0().f54019J;
        C4448t.e(unlockButton, "unlockButton");
        s1.H(unlockButton, R$animator.fade_out, 4, 0, null, null, 28, null);
        Button buttonMinimumAttendant = H0().f54023x;
        C4448t.e(buttonMinimumAttendant, "buttonMinimumAttendant");
        s1.H(buttonMinimumAttendant, R$animator.fade_out, 4, 0, null, null, 28, null);
    }

    private final void R1() {
        Long lTn;
        SQLiteDatabase readableDatabase = new X6.c(requireContext()).getReadableDatabase();
        SmartKeyRealmObject smartKeyRealmObjectF0 = H0().f54012C.f0();
        X6.b bVarF = X6.b.f(readableDatabase, (smartKeyRealmObjectF0 == null || (lTn = smartKeyRealmObjectF0.Tn()) == null) ? -1L : lTn.longValue());
        if (bVarF != null) {
            com.miwa.alv2core.ble.a aVar = this.alvServiceStart;
            if (aVar != null) {
                aVar.b(bVarF.n(), -70, -65, ModuleDescriptor.MODULE_VERSION);
            }
            H1();
            return;
        }
        w0();
        String string = getString(R$string.label_smart_key_unlock_error_title);
        C4448t.e(string, "getString(...)");
        String string2 = getString(R$string.label_smart_key_unlock_error_front);
        C4448t.e(string2, "getString(...)");
        W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, string2, new Ka.a() { // from class: J9.s
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.S1();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S1() {
        return G.f62060a;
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
            } catch (Exception e10) {
                String message = e10.getMessage();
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
        H.b(this, 250L);
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        View viewO = H0().o();
        C4448t.e(viewO, "getRoot(...)");
        ShortMessage.Companion.d(companion, viewO, R$string.label_smart_key_unlock_success, -1, 0, 8, null).n(new l(smartKey, this)).Q();
        p283v8.d dVarI0 = I0();
        C5617x3 c5617x3N0 = N0();
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p283v8.d.c(dVarI0, new ActionCreate[]{c5617x3N0.p(contextRequireContext, 0, smartKey)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(SmartKeyFragment smartKeyFragment, p027c.a result) {
        C4448t.f(result, "result");
        if (result.getResultCode() == -1) {
            smartKeyFragment.q1();
            return;
        }
        A a10 = smartKeyFragment.showSnackbarOwner;
        if (a10 != null) {
            a10.V(smartKeyFragment.C0(smartKeyFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(SmartKeyFragment smartKeyFragment, SmartKeyVideo it) {
        C4448t.f(it, "it");
        smartKeyFragment.y1(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(final SmartKeyFragment smartKeyFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (smartKeyFragment.isDownloaded) {
            p283v8.d.c(smartKeyFragment.I0(), new ActionCreate[]{smartKeyFragment.N0().f(smartKeyFragment.H0().f54012C.f0())}, null, null, 6, null);
            U uJ0 = smartKeyFragment.J0();
            SmartKeyRealmObject smartKeyRealmObjectF0 = smartKeyFragment.H0().f54012C.f0();
            uJ0.P0(false, smartKeyRealmObjectF0 != null ? smartKeyRealmObjectF0.Nn() : null);
        }
        if (C5742s.G(it.getError())) {
            smartKeyFragment.C1(R$string.label_smart_key_download_error_wait);
        } else if (C5742s.E(it.getError())) {
            smartKeyFragment.C1(R$string.label_smart_key_download_error_attention);
        } else if (C5742s.F(it.getError())) {
            String string = smartKeyFragment.getString(R$string.label_smart_check_in_attention_title);
            C4448t.e(string, "getString(...)");
            String string2 = smartKeyFragment.getString(R$string.label_smart_check_in_download_auth_error_message);
            C4448t.e(string2, "getString(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, string2, new Ka.a() { // from class: J9.b
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.Z0();
                }
            }, null)));
            smartKeyFragment.w1();
        } else if (C5742s.R(it.getError())) {
            String string3 = smartKeyFragment.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string3, "getString(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string3, "", new Ka.a() { // from class: J9.c
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.a1();
                }
            }, new Ka.a() { // from class: J9.d
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.b1(this.f4321a);
                }
            })));
            smartKeyFragment.w1();
        } else if (C5742s.x(it.getError()) || C5742s.g0(it.getError()) || C5742s.h0(it.getError()) || C5742s.d0(it.getError()) || C5742s.e0(it.getError()) || C5742s.c0(it.getError()) || C5742s.f0(it.getError())) {
            String string4 = smartKeyFragment.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string4, "getString(...)");
            Throwable error = it.getError();
            Context contextRequireContext = smartKeyFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string4, C5742s.h(error, contextRequireContext, false, null, 6, null), new Ka.a() { // from class: J9.e
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.c1();
                }
            }, null)));
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
        } else if (C5742s.m(it.getError())) {
            final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: J9.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.d1(this.f4322a, it, (Z.a) obj);
                }
            });
            zB.p(new Ka.l() { // from class: J9.g
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.e1(this.f4324a, zB, (String) obj);
                }
            });
            zB.L(smartKeyFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
        } else if (C5742s.n(it.getError())) {
            Z.INSTANCE.b(new Ka.l() { // from class: J9.h
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.g1(this.f4326a, it, (Z.a) obj);
                }
            }).L(smartKeyFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
        } else {
            if (smartKeyFragment.isDownloaded) {
                smartKeyFragment.w1();
            }
            Context contextRequireContext2 = smartKeyFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: J9.i
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.h1();
                }
            }, new Ka.a() { // from class: J9.j
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.i1(this.f4328a);
                }
            }, null, null, false, 48, null);
        }
        smartKeyFragment.isDownloaded = false;
        p283v8.d dVarI0 = smartKeyFragment.I0();
        C5617x3 c5617x3N0 = smartKeyFragment.N0();
        Throwable error2 = it.getError();
        it.getError().printStackTrace();
        G g10 = G.f62060a;
        p283v8.d.c(dVarI0, new ActionCreate[]{c5617x3N0.v("SmartKey Error : " + error2 + ", StackTrace : " + g10)}, null, null, 6, null);
        return g10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.B1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(SmartKeyFragment smartKeyFragment, A8.b bVar, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(smartKeyFragment.getString(R$string.label_online_check_in_address_not_found_title));
        Throwable error = bVar.getError();
        Context contextRequireContext = smartKeyFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(true);
        build.g(8388611);
        String string = smartKeyFragment.getString(R$string.label_online_check_in_address_not_found_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(final SmartKeyFragment smartKeyFragment, final Z z10, String it) {
        C4448t.f(it, "it");
        n0.f46936a.b(smartKeyFragment.new b(), new Ka.a() { // from class: J9.t
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.f1(this.f4341a, z10);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(SmartKeyFragment smartKeyFragment, Z z10) {
        Context contextRequireContext = z10.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        smartKeyFragment.V0(contextRequireContext, smartKeyFragment.J0());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(SmartKeyFragment smartKeyFragment, A8.b bVar, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(smartKeyFragment.getString(R$string.label_online_check_in_address_overseas_title));
        Throwable error = bVar.getError();
        Context contextRequireContext = smartKeyFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(true);
        build.g(8388611);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.B1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j1(SmartKeyFragment smartKeyFragment) {
        if (smartKeyFragment.isSearching) {
            smartKeyFragment.w0();
        } else {
            OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = smartKeyFragment.H0().f54018I;
            C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
            if (toolbarOnlineCheckInAssign.getVisibility() == 0) {
                smartKeyFragment.requireActivity().finish();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(SmartKeyFragment smartKeyFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ActivityC2321u activity = smartKeyFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1(final SmartKeyFragment smartKeyFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        final SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        smartKeyFragment.H0().f54012C.setSmartKey(smartKey);
        if (zBooleanValue) {
            L7.G gUn = smartKey.Un();
            int i10 = gUn == null ? -1 : c.f45637a[gUn.ordinal()];
            if (i10 != 1) {
                if (i10 == 2 || i10 == 3 || i10 == 4) {
                    if (smartKeyFragment.isCheckIn) {
                        smartKeyFragment.u1();
                    } else {
                        smartKeyFragment.w1();
                    }
                } else if (i10 != 5) {
                    com.google.firebase.crashlytics.a.a().d(new Exception(O.b(SmartKeyFragment.class).getSimpleName() + " - Invalid Key Status."));
                } else {
                    Context contextRequireContext = smartKeyFragment.requireContext();
                    C4448t.e(contextRequireContext, "requireContext(...)");
                    if (a1.h(smartKey, contextRequireContext)) {
                        smartKeyFragment.A1(onlineCheckInUiState.getSmartKey());
                        smartKeyFragment.J0().U0("OnlineCheckIn_SmartKey_", smartKey.Nn());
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
        smartKeyFragment.H0().f54018I.setOnOnlineCheckInGroupAssignListener(new Ka.a() { // from class: J9.k
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.m1(this.f4329a, smartKey);
            }
        });
        smartKeyFragment.x0(smartKey, onlineCheckInUiState.getOnlineCheckInGroup());
        List<PartyGroup> listB = onlineCheckInUiState.b();
        Date selectDate = smartKeyFragment.G0().getSelectDate();
        OnlineCheckinGroup onlineCheckInGroup = onlineCheckInUiState.getOnlineCheckInGroup();
        smartKeyFragment.buttonShareOnClicks = smartKeyFragment.D0(smartKeyFragment, listB, smartKey, selectDate, onlineCheckInGroup != null ? smartKeyFragment.S0(onlineCheckInGroup) : false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1(SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
        String str;
        smartKeyFragment.buttonShareOnClicks.invoke();
        L7.G gUn = smartKeyRealmObject.Un();
        int i10 = gUn == null ? -1 : c.f45637a[gUn.ordinal()];
        if (i10 != 1) {
            str = "OnlineCheckIn_Before_Key_Download_";
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    com.google.firebase.crashlytics.a.a().d(new Exception(O.b(SmartKeyFragment.class).getSimpleName() + " - Invalid Key Status."));
                    str = null;
                } else {
                    Context contextRequireContext = smartKeyFragment.requireContext();
                    C4448t.e(contextRequireContext, "requireContext(...)");
                    if (a1.h(smartKeyRealmObject, contextRequireContext)) {
                        str = "OnlineCheckIn_SmartKey_";
                    }
                }
            }
        } else {
            str = "OnlineCheckIn_Touch_";
        }
        if (str != null) {
            smartKeyFragment.J0().V0("key_assignIconList", "smart_key", str, smartKeyRealmObject.Nn());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n1(SmartKeyFragment smartKeyFragment, OnlineCheckinKeyResponseV4 keyResponse) {
        C4448t.f(keyResponse, "keyResponse");
        smartKeyFragment.E0(keyResponse.getKeyData().getLoungeFlg());
        return G.f62060a;
    }

    private final void o1() {
        IntentFilter intentFilter = new IntentFilter("com.miwa.miwasppservice.action_notify");
        intentFilter.addAction("com.miwa.miwasppservice.action_mnt_notify");
        Context context = getContext();
        if (context != null) {
            C5733n.w(context, this.unlockReceiver, intentFilter);
        }
        this.isReceiverRegistered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(SmartKeyFragment smartKeyFragment, p027c.a result) {
        C4448t.f(result, "result");
        if (result.getResultCode() == -1) {
            smartKeyFragment.q1();
            return;
        }
        A a10 = smartKeyFragment.showSnackbarOwner;
        if (a10 != null) {
            a10.V(smartKeyFragment.A0(smartKeyFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q1() {
        if (!K0(this)) {
            this.bluetoothPermissionLauncher.a(L0());
            return;
        }
        Boolean boolT0 = T0(this);
        if (boolT0 == null) {
            K1(this, new Ka.a() { // from class: J9.n
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.r1(this.f4333a);
                }
            });
            return;
        }
        if (C4448t.a(boolT0, Boolean.FALSE)) {
            this.bluetoothEnableLauncher.a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        } else if (!U0(this)) {
            p1(this, new Ka.a() { // from class: J9.o
                @Override // Ka.a
                public final Object invoke() {
                    return SmartKeyFragment.s1(this.f4334a);
                }
            }, new Ka.l() { // from class: J9.p
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SmartKeyFragment.t1(this.f4335a, (ResolvableApiException) obj);
                }
            });
        } else {
            o1();
            R1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(SmartKeyFragment smartKeyFragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ActivityC2321u activity = smartKeyFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(SmartKeyFragment smartKeyFragment, Map permissions2) {
        C4448t.f(permissions2, "permissions");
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
            A a10 = smartKeyFragment.showSnackbarOwner;
            if (a10 != null) {
                a10.V(smartKeyFragment.C0(smartKeyFragment));
                return;
            }
            return;
        }
        A a11 = smartKeyFragment.showSnackbarOwner;
        if (a11 != null) {
            a11.V(smartKeyFragment.B0(smartKeyFragment));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1(SmartKeyFragment smartKeyFragment) {
        smartKeyFragment.q1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(SmartKeyFragment smartKeyFragment, ResolvableApiException e10) {
        C4448t.f(e10, "e");
        try {
            PendingIntent pendingIntentC = e10.c();
            C4448t.e(pendingIntentC, "getResolution(...)");
            smartKeyFragment.locationSettingLauncher.a(new c.g.a(pendingIntentC).a());
        } catch (IntentSender.SendIntentException unused) {
            A a10 = smartKeyFragment.showSnackbarOwner;
            if (a10 != null) {
                a10.V(smartKeyFragment.C0(smartKeyFragment));
            }
        }
        return G.f62060a;
    }

    private final void u1() {
        final SmartKeyRealmObject smartKeyRealmObjectF0 = H0().f54012C.f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        toolbarOnlineCheckInAssign.setVisibility(4);
        OnlineCheckInVideoView.r0(H0().f54012C, p246sa.c.AFTER_CHECK_IN, false, new Ka.a() { // from class: J9.x
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.v1(smartKeyRealmObjectF0, this);
            }
        }, 2, null);
        this.isCheckIn = false;
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(SmartKeyRealmObject smartKeyRealmObject, SmartKeyFragment smartKeyFragment) {
        L7.G gUn = smartKeyRealmObject.Un();
        int i10 = gUn == null ? -1 : c.f45637a[gUn.ordinal()];
        if (i10 == 1) {
            smartKeyFragment.D1();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            smartKeyFragment.w1();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0() {
        com.miwa.alv2core.ble.a aVar = this.alvServiceStart;
        if (aVar != null) {
            aVar.c();
        }
        View viewUnlockTap = H0().f54020K;
        C4448t.e(viewUnlockTap, "viewUnlockTap");
        viewUnlockTap.setVisibility(8);
    }

    private final void w1() {
        SmartKeyRealmObject smartKeyRealmObjectF0 = H0().f54012C.f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        OnlineCheckInGroupToolbar toolbarOnlineCheckInAssign = H0().f54018I;
        C4448t.e(toolbarOnlineCheckInAssign, "toolbarOnlineCheckInAssign");
        s1.H(toolbarOnlineCheckInAssign, R$animator.fade_in, 0, 0, null, null, 28, null);
        TextView textTitle = H0().f54017H;
        C4448t.e(textTitle, "textTitle");
        f1.i(textTitle, R$string.label_smart_key_download_title, new Object[0]);
        TextView textTitle2 = H0().f54017H;
        C4448t.e(textTitle2, "textTitle");
        s1.H(textTitle2, R$animator.fade_in, 0, 0, null, null, 28, null);
        TextView textMessage = H0().f54015F;
        C4448t.e(textMessage, "textMessage");
        s1.H(textMessage, R$animator.fade_out, 4, 0, null, null, 28, null);
        Button buttonDownloadKey = H0().f54022w;
        C4448t.e(buttonDownloadKey, "buttonDownloadKey");
        s1.H(buttonDownloadKey, R$animator.fade_in, 0, 0, null, null, 28, null);
        H0().f54022w.setClickable(true);
        Button buttonDownloadKey2 = H0().f54022w;
        C4448t.e(buttonDownloadKey2, "buttonDownloadKey");
        buttonDownloadKey2.setOnClickListener(new f(buttonDownloadKey2, this, smartKeyRealmObjectF0));
        OnlineCheckInVideoView.r0(H0().f54012C, p246sa.c.KEY_BEFORE_DOWNLOAD, true, null, 4, null);
        R0();
        J0().U0("OnlineCheckIn_Before_Key_Download_", smartKeyRealmObjectF0.Nn());
    }

    private final void x0(SmartKeyRealmObject smartKey, OnlineCheckinGroup onlineCheckInGroup) {
        if (onlineCheckInGroup != null) {
            if (u0(onlineCheckInGroup)) {
                H0().f54018I.setKeyAssignList(onlineCheckInGroup);
                Button buttonShare = H0().f54024y;
                C4448t.e(buttonShare, "buttonShare");
                buttonShare.setVisibility(smartKey.Un() == L7.G.TOUCH ? 0 : 8);
                Button buttonShare2 = H0().f54024y;
                C4448t.e(buttonShare2, "buttonShare");
                buttonShare2.setOnClickListener(new d(buttonShare2, this));
                return;
            }
        }
        H0().f54018I.J();
        Button buttonShare3 = H0().f54024y;
        C4448t.e(buttonShare3, "buttonShare");
        buttonShare3.setVisibility(8);
    }

    private final void y0(final int code) {
        Integer numValueOf;
        p246sa.c cVar;
        T1();
        C4377i0 c4377i0 = this.repeatOlcSoundEffect;
        if (c4377i0 != null) {
            c4377i0.c();
        }
        final SmartKeyRealmObject smartKeyRealmObjectF0 = H0().f54012C.f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        if (code != 0) {
            numValueOf = code != 252 ? Integer.valueOf(a1.y(smartKeyRealmObjectF0)) : null;
        } else {
            numValueOf = Integer.valueOf(a1.z(smartKeyRealmObjectF0));
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            C4377i0 c4377i1 = this.singleOlcSoundEffect;
            if (c4377i1 != null) {
                C4377i0.e(c4377i1, iIntValue, false, 2, null);
            }
        }
        OnlineCheckInVideoView onlineCheckInVideoView = H0().f54012C;
        if (code == 0) {
            cVar = p246sa.c.UNLOCKING_SUCCESS;
        } else if (code == 252) {
            cVar = p246sa.c.UNLOCKING_CANCEL;
        } else {
            cVar = this.isConnected ? p246sa.c.UNLOCKING_ERROR_SEARCHED : p246sa.c.UNLOCKING_ERROR_NO_SEARCH;
        }
        OnlineCheckInVideoView.l0(onlineCheckInVideoView, cVar, null, false, new Ka.a() { // from class: J9.r
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.z0(this.f4338a, smartKeyRealmObjectF0, code);
            }
        }, 6, null);
        this.isConnected = false;
    }

    private final void y1(SmartKeyVideo smartKeyVideo) {
        final SmartKeyRealmObject smartKey = smartKeyVideo.getSmartKey();
        if (smartKey == null) {
            return;
        }
        J0().P0(true, smartKey.Nn());
        C4377i0 c4377i0 = this.singleOlcSoundEffect;
        if (c4377i0 != null) {
            C4377i0.e(c4377i0, a1.u(smartKey), false, 2, null);
        }
        OnlineCheckInVideoView.k0(H0().f54012C, p246sa.c.KEY_COMPLETED_DOWNLOAD, smartKey.Nn(), smartKey.Gn(), smartKeyVideo.getIsVip(), null, false, new Ka.a() { // from class: J9.q
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.z1(this.f4336a, smartKey);
            }
        }, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject, int i10) {
        smartKeyFragment.A1(smartKeyRealmObject);
        if (i10 == 0) {
            smartKeyFragment.U1(smartKeyRealmObject);
        } else if (i10 != 252) {
            smartKeyFragment.F0(smartKeyRealmObject, i10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z1(SmartKeyFragment smartKeyFragment, SmartKeyRealmObject smartKeyRealmObject) {
        p283v8.d.c(smartKeyFragment.I0(), new ActionCreate[]{smartKeyFragment.N0().l(smartKeyFragment.G0().getId())}, null, null, 6, null);
        smartKeyFragment.J0().U0("OnlineCheckIn_SmartKey_", smartKeyRealmObject.Nn());
        return G.f62060a;
    }

    public p336z9.a.BluetoothNotice A0(Fragment fragment) {
        return s.a.l(this, fragment);
    }

    public p336z9.a.BluetoothNotice B0(Fragment fragment) {
        return s.a.o(this, fragment);
    }

    public p336z9.a.GpsNoticeSmartCheckIn C0(Fragment fragment) {
        return s.a.r(this, fragment);
    }

    public Ka.a<G> D0(Fragment fragment, List<? extends PartyGroup> list, SmartKeyRealmObject smartKeyRealmObject, Date date, boolean z10) {
        return x.b.d(this, fragment, list, smartKeyRealmObject, date, z10);
    }

    public final AbstractC5054r6 H0() {
        AbstractC5054r6 abstractC5054r6 = this.binding;
        if (abstractC5054r6 != null) {
            return abstractC5054r6;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d I0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U J0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public boolean K0(Fragment fragment) {
        return s.a.u(this, fragment);
    }

    public void K1(Fragment fragment, Ka.a<G> aVar) {
        s.a.C(this, fragment, aVar);
    }

    public String[] L0() {
        return s.a.v(this);
    }

    public void L1(Context context, FragmentManager fragmentManager) {
        InterfaceC4379j0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void M0(TokenCallbackData tokenCallbackData) {
        InterfaceC4379j0.b.c(this, tokenCallbackData);
    }

    public final C5617x3 N0() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore P0() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void S(UpdateProfileCallbackData data) {
        C4448t.f(data, "data");
        List<String> listA = InterfaceC4379j0.INSTANCE.a();
        if (listA == null || !listA.isEmpty()) {
            for (String str : listA) {
                OneIDError error = data.getError();
                if (C4448t.a(str, error != null ? error.getCode() : null)) {
                    Context contextRequireContext = requireContext();
                    C4448t.e(contextRequireContext, "requireContext(...)");
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    C4448t.e(childFragmentManager, "getChildFragmentManager(...)");
                    L1(contextRequireContext, childFragmentManager);
                    return;
                }
            }
        }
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

    public void V0(Context context, U u10) {
        InterfaceC4379j0.b.b(this, context, u10);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void k(TokenCallbackData tokenCallbackData) {
        InterfaceC4379j0.b.e(this, tokenCallbackData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p008a7.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        this.showSnackbarOwner = context instanceof A ? (A) context : null;
        this.singleOlcSoundEffect = new C4377i0(context);
        this.repeatOlcSoundEffect = new C4377i0(context);
        if (this.showSnackbarOwner != null) {
            return;
        }
        throw new ClassCastException(context + " must implement ShowSnackbarOwner");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.isCheckIn = G0().getIsCheckIn();
        this.alvServiceStart = new com.miwa.alv2core.ble.a(requireContext(), getString(R$string.miwalock_serial_key));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        x1(AbstractC5054r6.D(inflater, container, false));
        View viewO = H0().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C4377i0 c4377i0 = this.singleOlcSoundEffect;
        if (c4377i0 != null) {
            c4377i0.g();
        }
        C4377i0 c4377i1 = this.repeatOlcSoundEffect;
        if (c4377i1 != null) {
            c4377i1.g();
        }
        T1();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        p283v8.d.c(I0(), new ActionCreate[]{N0().l(G0().getId()), N0().x(G0().getId())}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: J9.A
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.j1(this.f4309a);
            }
        });
        H0().f54018I.setNavigationOnClickListener(new Ka.a() { // from class: J9.B
            @Override // Ka.a
            public final Object invoke() {
                return SmartKeyFragment.k1(this.f4310a);
            }
        });
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = P0().X();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner, new Ka.l() { // from class: J9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.l1(this.f4311a, (p337za.q) obj);
            }
        });
        LiveData<OnlineCheckinKeyResponseV4> liveDataY = P0().Y();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner2, new Ka.l() { // from class: J9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.n1(this.f4312a, (OnlineCheckinKeyResponseV4) obj);
            }
        });
        LiveData<SmartKeyVideo> liveDataS = P0().S();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataS, viewLifecycleOwner3, new Ka.l() { // from class: J9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.X0(this.f4313a, (SmartKeyVideo) obj);
            }
        });
        LiveData<A8.b> liveDataA = P0().a();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner4, new Ka.l() { // from class: J9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SmartKeyFragment.Y0(this.f4314a, (A8.b) obj);
            }
        });
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ONLINE_CHECK_IN_SMART_KEY);
    }

    public void p1(Fragment fragment, Ka.a<G> aVar, Ka.l<? super ResolvableApiException, G> lVar) {
        s.a.y(this, fragment, aVar, lVar);
    }

    @Override // p128j9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }

    public boolean u0(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.c(this, onlineCheckinGroup);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void v0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC4379j0.b.f(this, updateProfileCallbackData);
    }

    public final void x1(AbstractC5054r6 abstractC5054r6) {
        C4448t.f(abstractC5054r6, "<set-?>");
        this.binding = abstractC5054r6;
    }
}
