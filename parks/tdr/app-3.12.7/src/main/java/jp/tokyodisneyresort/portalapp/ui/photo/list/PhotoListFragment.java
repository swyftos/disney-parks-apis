package jp.tokyodisneyresort.portalapp.ui.photo.list;

import D7.PhotoRideConfirmResponseV2;
import K8.Z;
import Ka.p;
import L7.EnumC1430a0;
import L7.y0;
import O9.n;
import O9.q;
import R9.K;
import R9.L;
import R9.N;
import R9.O0;
import R9.PhotoItem;
import R9.Q0;
import R9.R0;
import R9.V0;
import Ta.m;
import Ua.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.id.android.Guest;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFragment;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.ui.phototutorial.PhotoTutorialActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p159m0.J;
import p159m0.W;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.T5;
import p283v8.ActionCreate;
import p283v8.v;
import p285va.P0;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5733n;
import p311xa.C5742s;
import p311xa.H;
import p311xa.Z0;
import p337za.G;

/* JADX INFO: compiled from: PhotoListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002z~\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0019\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u0004\u0018\u0001012\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u0002012\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b7\u0010,J\u000f\u00108\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u0003J)\u0010?\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR$\u0010y\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u00010=0=0u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0086\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008c\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment;", "La7/b;", "<init>", "()V", "Lza/G;", "M1", "LR9/R0;", "type", "LR9/O0;", "V0", "(LR9/R0;)LR9/O0;", "currentAdapter", "X0", "(LR9/O0;LR9/R0;)LR9/O0;", "LU9/b;", "C0", "()LU9/b;", "", "photoImageUrl", "ridePhotoNumber", "LO9/q;", "P0", "(Ljava/lang/String;Ljava/lang/String;)LO9/q;", "imageUrl", "", "isRestorePhoto", "LO9/n;", "K0", "(Ljava/lang/String;Ljava/lang/String;Z)LO9/n;", "LR9/M;", "focusedPhotoItem", "showImmediate", "LS9/k;", "E0", "(LR9/M;Z)LS9/k;", "W0", "()LS9/k;", "O1", "B0", "R1", "S1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lt7/T5;", "b", "Lt7/T5;", "S0", "()Lt7/T5;", "L1", "(Lt7/T5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "T0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "Z0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "Y0", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "U0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "LR9/K;", "h", "LR9/K;", "photoDownloadDialog", "Lc/c;", "kotlin.jvm.PlatformType", "i", "Lc/c;", "openDocumentTreeResultLauncher", "jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$k", "j", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$k;", "photoItemListener", "jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$j", "k", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$j;", "photoGroupListener", "Landroidx/appcompat/widget/Toolbar$h;", "l", "Landroidx/appcompat/widget/Toolbar$h;", "menuItemClickListener", "Lkotlin/Function0;", "m", "LKa/a;", "onClickAnchorText", "n", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoListFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public T5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private K photoDownloadDialog;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private p027c.c<Intent> openDocumentTreeResultLauncher;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final k photoItemListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final j photoGroupListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Toolbar.h menuItemClickListener;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"NoDelegateOnResumeDetector"})
    private final Ka.a<G> onClickAnchorText;

    /* JADX INFO: compiled from: PhotoListFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f45859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f45860d;

        static {
            int[] iArr = new int[EnumC1430a0.values().length];
            try {
                iArr[EnumC1430a0.MANUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1430a0.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45857a = iArr;
            int[] iArr2 = new int[R0.values().length];
            try {
                iArr2[R0.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[R0.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f45858b = iArr2;
            int[] iArr3 = new int[U9.c.values().length];
            try {
                iArr3[U9.c.PHOTO_KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[U9.c.PHOTO_MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f45859c = iArr3;
            int[] iArr4 = new int[p246sa.b.values().length];
            try {
                iArr4[p246sa.b.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[p246sa.b.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[p246sa.b.OFFLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f45860d = iArr4;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Ka.l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f45861a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof S9.k);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoListFragment f45863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PhotoItem f45864c;

        public d(View view, PhotoListFragment photoListFragment, PhotoItem photoItem) {
            this.f45862a = view;
            this.f45863b = photoListFragment;
            this.f45864c = photoItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f45863b.S0().f52873A.Z1(this.f45864c);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S9.k f45866b;

        public e(View view, S9.k kVar) {
            this.f45865a = view;
            this.f45866b = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f45866b.R();
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoItem f45868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PhotoListFragment f45869c;

        public f(View view, PhotoItem photoItem, PhotoListFragment photoListFragment) {
            this.f45867a = view;
            this.f45868b = photoItem;
            this.f45869c = photoListFragment;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhotoItem photoItem = this.f45868b;
            if (photoItem != null) {
                this.f45869c.S0().f52873A.Z1(photoItem);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Q0 q0E = PhotoListFragment.this.Z0().y3().e();
            Q0 q10 = Q0.LARGE;
            if (q0E == q10) {
                q10 = Q0.SMALL;
            }
            p283v8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().r(q10)}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$h", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements TabLayout.d {
        public h() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            R0 r10 = R0.values()[tab.g()];
            p283v8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().m(r10)}, null, null, 6, null);
            PhotoListFragment.this.U0().r1(PhotoListFragment.this.Z0().g3().e(), r10);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoListFragment.this.B0();
        }
    }

    /* JADX INFO: compiled from: PhotoListFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$j", "LR9/L;", "", "isChecked", "", "LR9/M;", "photos", "Lza/G;", "a", "(ZLjava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements L {
        j() {
        }

        @Override // R9.L
        public void a(boolean isChecked, List<PhotoItem> photos) {
            C4448t.f(photos, "photos");
            p283v8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().l(isChecked, photos)}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: PhotoListFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$k", "LR9/N;", "LR9/M;", "photoItem", "Lza/G;", "c", "(LR9/M;)V", "", "isChecked", "b", "(ZLR9/M;)V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;LR9/M;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k implements N {
        k() {
        }

        @Override // R9.N
        public void a(View view, PhotoItem photoItem) {
            C4448t.f(view, "view");
            C4448t.f(photoItem, "photoItem");
            if (C4448t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE)) {
                O9.k.INSTANCE.a(photoItem.getRidePhotoNumber()).L(PhotoListFragment.this.getChildFragmentManager(), "RideShotAutoLinkConfirmationDialogFragment");
            } else {
                p283v8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().I(photoItem)}, null, null, 6, null);
            }
        }

        @Override // R9.N
        public void b(boolean isChecked, PhotoItem photoItem) {
            C4448t.f(photoItem, "photoItem");
            p283v8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().l(isChecked, C4423q.e(photoItem))}, null, null, 6, null);
        }

        @Override // R9.N
        public void c(PhotoItem photoItem) {
            C4448t.f(photoItem, "photoItem");
            PhotoListFragment.this.S0().f52877w.r();
            PhotoListFragment.this.S0().f52873A.Y1();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class l<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((PhotoItem) t11).getDownloadOrderDateTime(), ((PhotoItem) t10).getDownloadOrderDateTime());
        }
    }

    public PhotoListFragment() {
        p027c.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new p040d.d(), new p027c.b() { // from class: R9.P
            @Override // p027c.b
            public final void a(Object obj) {
                PhotoListFragment.I1(this.f10818a, (p027c.a) obj);
            }
        });
        C4448t.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.openDocumentTreeResultLauncher = cVarRegisterForActivityResult;
        this.photoItemListener = new k();
        this.photoGroupListener = new j();
        this.menuItemClickListener = new Toolbar.h() { // from class: R9.b0
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return PhotoListFragment.a1(this.f10872a, menuItem);
            }
        };
        this.onClickAnchorText = new Ka.a() { // from class: R9.m0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.E1(this.f10903a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A1(PhotoListFragment photoListFragment, List it) {
        C4448t.f(it, "it");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.addFlags(195);
        photoListFragment.openDocumentTreeResultLauncher.a(intent);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0() {
        boolean z10 = Z0().V2().e() != null;
        boolean zA = C4448t.a(Z0().g3().e(), Boolean.TRUE);
        if (z10) {
            S9.k kVarW0 = W0();
            if (kVarW0 != null) {
                kVarW0.R();
                return;
            }
            return;
        }
        if (zA) {
            p283v8.d.c(T0(), new ActionCreate[]{Y0().o()}, null, null, 6, null);
        } else {
            requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B1(final PhotoListFragment photoListFragment, final A8.b it) {
        C4448t.f(it, "it");
        photoListFragment.S0().f52874B.setRefreshing(false);
        if (C5742s.N0(it.getError())) {
            Z.Companion companion = Z.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = photoListFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            companion.d(C5742s.h(error, contextRequireContext, false, null, 6, null)).L(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: R9.q0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.C1(this.f10911a, it);
                }
            };
            Context contextRequireContext2 = photoListFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: R9.r0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.D1();
                }
            }, aVar, jp.tokyodisneyresort.portalapp.utils.N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    private final U9.b C0() {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        final U9.b bVar = new U9.b(contextRequireContext);
        bVar.F(new Ka.l() { // from class: R9.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.D0(this.f10905a, bVar, (U9.c) obj);
            }
        });
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C1(PhotoListFragment photoListFragment, A8.b bVar) {
        p283v8.d dVarT0 = photoListFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarT0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(PhotoListFragment photoListFragment, U9.b bVar, U9.c photoCardType) {
        C4448t.f(photoCardType, "photoCardType");
        int i10 = b.f45859c[photoCardType.ordinal()];
        if (i10 == 1) {
            p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o0()}, null, null, 6, null);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            photoListFragment.startActivity(PhotoMapActivity.INSTANCE.a(bVar.getContext()));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D1() {
        return G.f62060a;
    }

    private final S9.k E0(PhotoItem focusedPhotoItem, boolean showImmediate) {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        S9.k kVar = new S9.k(contextRequireContext, null, 0, 6, null);
        kVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        R0 r0E = Z0().Y2().e();
        if (r0E == null) {
            r0E = R0.PURCHASE;
        }
        List<PhotoItem> listE = r0E == R0.PURCHASE ? Z0().i3().e() : Z0().R2().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        kVar.setPhotos(listE);
        kVar.setPhotoListType(r0E);
        Boolean boolE = Z0().g3().e();
        kVar.setPhotoSelectMode(boolE != null ? boolE.booleanValue() : false);
        List<PhotoItem> listE2 = Z0().v3().e();
        if (listE2 == null) {
            listE2 = C4423q.k();
        }
        kVar.setSelectedPhotos(listE2);
        kVar.setFocusedPhoto(focusedPhotoItem);
        kVar.setOnClose(new Ka.a() { // from class: R9.y0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.G0(this.f10930a);
            }
        });
        kVar.setProvidePhotoView(new Ka.a() { // from class: R9.z0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.H0(this.f10932a);
            }
        });
        kVar.setOnMenuItemClickListener(this.menuItemClickListener);
        kVar.setOnChangePhotoCheckState(new p() { // from class: R9.A0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoListFragment.I0(this.f10737a, ((Boolean) obj).booleanValue(), (PhotoItem) obj2);
            }
        });
        kVar.setOnChangePhotoFocused(new Ka.l() { // from class: R9.B0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.J0(this.f10738a, (PhotoItem) obj);
            }
        });
        kVar.setOnClickAnchorText(this.onClickAnchorText);
        kVar.setShowImmediate(showImmediate);
        U.x1(U0(), "Onlinephoto_PhotoDetail", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.PHOTO_DETAIL);
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E1(PhotoListFragment photoListFragment) {
        if (C4448t.a(photoListFragment.Z0().g3().e(), Boolean.FALSE)) {
            p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
            photoListFragment.U0().Z0(photoListFragment.Z0().Y2().e());
        } else if (photoListFragment.Z0().Y2().e() == R0.PURCHASE) {
            O1.d.a(photoListFragment).L(R$id.action_photoListFragment_to_orderConfirmationFragment);
        } else {
            photoListFragment.S1();
        }
        return G.f62060a;
    }

    static /* synthetic */ S9.k F0(PhotoListFragment photoListFragment, PhotoItem photoItem, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return photoListFragment.E0(photoItem, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(PhotoListFragment photoListFragment, String str, Bundle bundle) {
        String string;
        C4448t.f(str, "<unused var>");
        C4448t.f(bundle, "bundle");
        String string2 = bundle.getString("result_action");
        if (string2 != null) {
            int iHashCode = string2.hashCode();
            if (iHashCode == 951526432) {
                if (string2.equals("contact")) {
                    photoListFragment.M1();
                }
            } else if (iHashCode == 1490965627 && string2.equals("action_restore_photos") && (string = bundle.getString("result_ride_photo_number")) != null) {
                p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().e0(string)}, v.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(PhotoListFragment photoListFragment) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().I(null)}, null, null, 6, null);
        photoListFragment.U0().r1(photoListFragment.Z0().g3().e(), photoListFragment.Z0().Y2().e());
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = photoListFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.o(contextRequireContext, photoListFragment.Z0().g3().e(), photoListFragment.Z0().Y2().e());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G1(PhotoListFragment photoListFragment) {
        photoListFragment.B0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final V0 H0(PhotoListFragment photoListFragment) {
        PhotoItem photoItemE = photoListFragment.Z0().V2().e();
        if (photoItemE != null) {
            return photoListFragment.S0().f52873A.X1(photoItemE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H1(PhotoListFragment photoListFragment) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().a0(photoListFragment.Z0().Y2().e() == R0.PURCHASE || photoListFragment.Z0().Y2().e() == R0.EMPTY)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(PhotoListFragment photoListFragment, boolean z10, PhotoItem photoItem) {
        C4448t.f(photoItem, "photoItem");
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().l(z10, C4423q.e(photoItem))}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(final PhotoListFragment photoListFragment, p027c.a result) {
        Intent data;
        Uri data2;
        List<PhotoItem> listE;
        C4448t.f(result, "result");
        if (result.getResultCode() != -1 || (data = result.getData()) == null || (data2 = data.getData()) == null || (listE = photoListFragment.Z0().P2().e()) == null) {
            return;
        }
        photoListFragment.U0().g1(listE.size());
        K k10 = new K();
        k10.Z(listE.size());
        k10.d0(0);
        k10.b0(new Ka.a() { // from class: R9.k0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.J1(this.f10901a);
            }
        });
        k10.c0(new Ka.a() { // from class: R9.l0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.K1(this.f10902a);
            }
        });
        photoListFragment.photoDownloadDialog = k10;
        k10.L(photoListFragment.getChildFragmentManager(), "PhotoDownloadDialogFragment");
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().v(), photoListFragment.Y0().G(data2, listE)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(PhotoListFragment photoListFragment, PhotoItem it) {
        C4448t.f(it, "it");
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().I(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J1(PhotoListFragment photoListFragment) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().j()}, null, null, 6, null);
        photoListFragment.U0().c1();
        return G.f62060a;
    }

    private final n K0(String imageUrl, final String ridePhotoNumber, final boolean isRestorePhoto) {
        n nVarA = n.INSTANCE.a(imageUrl);
        nVarA.Y(new Ka.a() { // from class: R9.g0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.L0(this.f10891a, ridePhotoNumber, isRestorePhoto);
            }
        });
        nVarA.W(new Ka.a() { // from class: R9.h0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.N0(this.f10894a, ridePhotoNumber, isRestorePhoto);
            }
        });
        return nVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K1(PhotoListFragment photoListFragment) {
        if (C4448t.a(photoListFragment.Z0().g3().e(), Boolean.TRUE)) {
            p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
        }
        photoListFragment.U0().e1(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(PhotoListFragment photoListFragment, String str, boolean z10) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().E(str, true, z10)}, v.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().p1();
        return G.f62060a;
    }

    private final void M1() {
        if (s.i0(Z0.a(y0.PHOTO_INQUIRY))) {
            Z.Companion companion = Z.INSTANCE;
            String string = getString(R$string.label_ride_shot_auto_link_confirmation_error_url);
            C4448t.e(string, "getString(...)");
            companion.d(string).L(getChildFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        P0 p10 = P0.f57553a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        final Z zG = p10.g(contextRequireContext);
        zG.p(new Ka.l() { // from class: R9.G0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.N1(zG, (String) obj);
            }
        });
        zG.L(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(PhotoListFragment photoListFragment, String str, boolean z10) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().E(str, false, z10)}, v.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().l1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N1(Z z10, String it) {
        C4448t.f(it, "it");
        z10.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Z0.a(y0.PHOTO_INQUIRY))));
        return G.f62060a;
    }

    private final void O1() {
        final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: R9.E0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.P1(this.f10740a, (K8.Z.a) obj);
            }
        });
        zB.p(new Ka.l() { // from class: R9.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.Q1(zB, this, (String) obj);
            }
        });
        zB.L(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    private final q P0(String photoImageUrl, final String ridePhotoNumber) {
        q qVarA = q.INSTANCE.a(photoImageUrl);
        qVarA.Y(new Ka.a() { // from class: R9.s0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.Q0(this.f10914a, ridePhotoNumber);
            }
        });
        qVarA.W(new Ka.a() { // from class: R9.t0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.R0(this.f10918a, ridePhotoNumber);
            }
        });
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P1(PhotoListFragment photoListFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(photoListFragment.getString(R$string.label_photo_download_wifi_check_title));
        build.f(photoListFragment.getString(R$string.label_photo_download_wifi_check_content));
        String string = photoListFragment.getString(R$string.label_photo_download_wifi_check_ok);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        String string2 = photoListFragment.getString(R$string.label_photo_download_wifi_check_cancel);
        C4448t.e(string2, "getString(...)");
        build.a(string2, Z.b.PRIMARY);
        build.c(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(PhotoListFragment photoListFragment, String str) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().D(str, true)}, v.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().p1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q1(Z z10, PhotoListFragment photoListFragment, String label) {
        C4448t.f(label, "label");
        if (C4448t.a(label, z10.getString(R$string.label_photo_download_wifi_check_ok))) {
            photoListFragment.R1();
        } else if (C4448t.a(label, z10.getString(R$string.label_photo_download_wifi_check_cancel))) {
            z10.w();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(PhotoListFragment photoListFragment, String str) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().D(str, false)}, v.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().l1();
        return G.f62060a;
    }

    private final void R1() {
        List<PhotoItem> listE;
        List listT0;
        if (requireActivity().getIntent().getBooleanExtra("key_from_pending_purchase", false)) {
            List<PhotoItem> listE2 = Z0().h3().e();
            listE = null;
            if (listE2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listE2) {
                    if (((PhotoItem) obj).getDownloadOrderDateTime() != null) {
                        arrayList.add(obj);
                    }
                }
                listT0 = C4423q.T0(arrayList, new l());
            } else {
                listT0 = null;
            }
            PhotoItem photoItem = listT0 != null ? (PhotoItem) C4423q.n0(listT0) : null;
            if (listT0 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listT0) {
                    if (C4448t.a(((PhotoItem) obj2).getDownloadOrderDateTime(), photoItem != null ? photoItem.getDownloadOrderDateTime() : null)) {
                        arrayList2.add(obj2);
                    }
                }
                listE = arrayList2;
            }
        } else {
            listE = Z0().v3().e();
        }
        if (listE == null) {
            return;
        }
        p283v8.d.c(T0(), new ActionCreate[]{Y0().k0(listE)}, null, null, 6, null);
    }

    private final void S1() {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        int i10 = b.f45860d[C5733n.r(contextRequireContext).ordinal()];
        if (i10 == 1) {
            R1();
            return;
        }
        if (i10 == 2) {
            O1();
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Z.Companion companion = Z.INSTANCE;
            String string = getString(R$string.label_error_network_offline);
            C4448t.e(string, "getString(...)");
            companion.d(string).L(getChildFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    private final O0 V0(R0 type) {
        int i10 = type == null ? -1 : b.f45858b[type.ordinal()];
        if (i10 == 1) {
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            return new W9.d(contextRequireContext, this.photoItemListener, this.photoGroupListener);
        }
        if (i10 != 2) {
            return C0();
        }
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        return new T9.e(contextRequireContext2, this.photoItemListener, this.photoGroupListener);
    }

    private final S9.k W0() {
        FrameLayout photoListContainer = S0().f52879y;
        C4448t.e(photoListContainer, "photoListContainer");
        Ta.j jVarY = m.y(W.a(photoListContainer), c.f45861a);
        C4448t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return (S9.k) m.C(jVarY);
    }

    private final O0 X0(O0 currentAdapter, R0 type) {
        if (type == R0.PURCHASE && !(currentAdapter instanceof W9.d)) {
            W9.d.Companion companion = W9.d.INSTANCE;
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            List<PhotoItem> listE = Z0().i3().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            return companion.a(contextRequireContext, listE, this.photoItemListener, this.photoGroupListener, currentAdapter);
        }
        if (type != R0.DOWNLOAD || (currentAdapter instanceof T9.e)) {
            if (type != R0.EMPTY || (currentAdapter instanceof U9.b)) {
                return null;
            }
            return C0();
        }
        T9.e.Companion companion2 = T9.e.INSTANCE;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        List<PhotoItem> listE2 = Z0().R2().e();
        if (listE2 == null) {
            listE2 = C4423q.k();
        }
        return companion2.a(contextRequireContext2, listE2, this.photoItemListener, this.photoGroupListener, currentAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a1(PhotoListFragment photoListFragment, MenuItem menuItem) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        int i10 = R$id.information;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = R$id.cancel;
            if (numValueOf == null || numValueOf.intValue() != i11) {
                return false;
            }
            p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
            return true;
        }
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = photoListFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        photoListFragment.startActivityForResult(WebViewActivity.Companion.b(companion, contextRequireContext, Z0.a(y0.APP_PHOTO_PRICE), false, null, 12, null), 101);
        U.x1(photoListFragment.U0(), "Onlinephoto_PriceList", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = photoListFragment.requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.PHOTO_PRICE_LIST);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(PhotoListFragment photoListFragment, List photos) {
        C4448t.f(photos, "photos");
        photoListFragment.S0().f52874B.setRefreshing(false);
        if (photoListFragment.Z0().Y2().e() == R0.PURCHASE) {
            photoListFragment.S0().f52877w.setPhotos(photos);
        }
        O0 photoListAdapter = photoListFragment.S0().f52873A.getPhotoListAdapter();
        if (photoListAdapter instanceof W9.d) {
            ((W9.d) photoListAdapter).I(photos);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(final PhotoListFragment photoListFragment, List photos) {
        C4448t.f(photos, "photos");
        if (photoListFragment.Z0().Y2().e() == R0.DOWNLOAD) {
            photoListFragment.S0().f52877w.setPhotos(photos);
        }
        O0 photoListAdapter = photoListFragment.S0().f52873A.getPhotoListAdapter();
        if (photoListAdapter instanceof T9.e) {
            ((T9.e) photoListAdapter).I(photos);
            if (C4448t.a(photoListFragment.Z0().j3().e(), Boolean.TRUE)) {
                List<PhotoItem> listE = photoListFragment.Z0().v3().e();
                if (listE == null) {
                    listE = C4423q.k();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : photos) {
                    PhotoItem photoItem = (PhotoItem) obj;
                    if (listE == null || !listE.isEmpty()) {
                        Iterator<T> it = listE.iterator();
                        while (it.hasNext()) {
                            if (C4448t.a(photoItem.getPhotoId(), ((PhotoItem) it.next()).getPhotoId())) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
                p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().p(false), photoListFragment.Y0().l(false, listE), photoListFragment.Y0().l(true, arrayList)}, null, null, 6, null);
                photoListFragment.S0().f52873A.Y1();
                final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: R9.v0
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return PhotoListFragment.d1(this.f10923a, (K8.Z.a) obj2);
                    }
                });
                zB.p(new Ka.l() { // from class: R9.w0
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return PhotoListFragment.e1(zB, photoListFragment, (String) obj2);
                    }
                });
                zB.L(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(PhotoListFragment photoListFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(photoListFragment.getString(R$string.label_photo_purchased_photo_download_announce_content));
        String string = photoListFragment.getString(R$string.label_photo_purchased_photo_download_announce_ok);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        String string2 = photoListFragment.getString(R$string.label_photo_purchased_photo_download_announce_cancel);
        C4448t.e(string2, "getString(...)");
        build.a(string2, Z.b.SECONDARY);
        build.c(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(Z z10, PhotoListFragment photoListFragment, String label) {
        C4448t.f(label, "label");
        if (C4448t.a(label, z10.getString(R$string.label_photo_purchased_photo_download_announce_ok))) {
            photoListFragment.S1();
        } else if (C4448t.a(label, z10.getString(R$string.label_photo_purchased_photo_download_announce_cancel))) {
            p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
            z10.w();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(PhotoListFragment photoListFragment, List it) {
        C4448t.f(it, "it");
        if (it.isEmpty()) {
            p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{H3.b0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        } else {
            PhotoItem photoItem = (PhotoItem) C4423q.l0(it);
            EnumC1430a0 ridePhotoTemporaryLinkType = photoItem.getRidePhotoTemporaryLinkType();
            if (ridePhotoTemporaryLinkType != null) {
                int i10 = b.f45857a[ridePhotoTemporaryLinkType.ordinal()];
                if (i10 == 1) {
                    photoListFragment.P0(photoItem.getPhotoImageUrl(), photoItem.getRidePhotoNumber()).L(photoListFragment.getChildFragmentManager(), "RideShotPhotoConfirmDialogFragment");
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    photoListFragment.K0(photoItem.getPhotoImageUrl(), photoItem.getRidePhotoNumber(), false).L(photoListFragment.getChildFragmentManager(), "RideShotAutoPhotoConfirmDialogFragment");
                }
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(PhotoListFragment photoListFragment, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{H3.b0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(PhotoListFragment photoListFragment, R0 it) {
        List<PhotoItem> listE;
        C4448t.f(it, "it");
        TabLayout.g gVarX = photoListFragment.S0().f52880z.x(it.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
        PhotoListAnchorTextView photoListAnchorTextView = photoListFragment.S0().f52877w;
        C4448t.c(photoListAnchorTextView);
        R0 r10 = R0.EMPTY;
        photoListAnchorTextView.setVisibility(it == r10 ? 8 : 0);
        photoListAnchorTextView.setPhotoListType(it);
        int i10 = b.f45858b[it.ordinal()];
        if (i10 == 1) {
            listE = photoListFragment.Z0().i3().e();
            if (listE == null) {
                listE = C4423q.k();
            }
        } else if (i10 != 2 || (listE = photoListFragment.Z0().R2().e()) == null) {
            listE = C4423q.k();
        }
        photoListAnchorTextView.setPhotos(listE);
        ImageView photoLayoutChange = photoListFragment.S0().f52878x;
        C4448t.e(photoLayoutChange, "photoLayoutChange");
        photoLayoutChange.setVisibility(it == r10 ? 8 : 0);
        O0 o0X0 = photoListFragment.X0(photoListFragment.S0().f52873A.getPhotoListAdapter(), it);
        if (o0X0 != null) {
            photoListFragment.S0().f52873A.setPhotoListAdapter(o0X0);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(PhotoListFragment photoListFragment, Q0 it) {
        C4448t.f(it, "it");
        PhotoItem inferredSeeingPhoto = photoListFragment.S0().f52873A.getInferredSeeingPhoto();
        photoListFragment.S0().f52873A.getPhotoListAdapter().A(it);
        if (inferredSeeingPhoto != null) {
            PhotoListRecyclerView recyclerView = photoListFragment.S0().f52873A;
            C4448t.e(recyclerView, "recyclerView");
            J.a(recyclerView, new d(recyclerView, photoListFragment, inferredSeeingPhoto));
        }
        photoListFragment.S0().f52878x.setImageResource(it == Q0.LARGE ? R$drawable.icon_thumbnail_small_01 : R$drawable.icon_thumbnail_large_01);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j1(PhotoListFragment photoListFragment, boolean z10) {
        photoListFragment.S0().f52876D.setTitle(photoListFragment.getString(z10 ? R$string.title_photo_list_select : R$string.title_photo_list_my));
        int i10 = z10 ? R$menu.toolbar_photo_list_cancel : R$menu.toolbar_menu_info;
        photoListFragment.S0().f52876D.getMenu().clear();
        photoListFragment.S0().f52876D.x(i10);
        photoListFragment.S0().f52876D.setNavigationIcon(z10 ? null : p001a0.f.f(photoListFragment.getResources(), R$drawable.icon_close_03, null));
        photoListFragment.S0().f52873A.getPhotoListAdapter().y(z10);
        photoListFragment.S0().f52873A.Y1();
        photoListFragment.S0().f52877w.setPhotoSelectMode(z10);
        S9.k kVarW0 = photoListFragment.W0();
        if (!z10 && kVarW0 != null) {
            PhotoListRecyclerView recyclerView = photoListFragment.S0().f52873A;
            C4448t.e(recyclerView, "recyclerView");
            J.a(recyclerView, new e(recyclerView, kVarW0));
        }
        photoListFragment.U0().r1(Boolean.valueOf(z10), photoListFragment.Z0().Y2().e());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(PhotoListFragment photoListFragment, p337za.v vVar) {
        C4448t.f(vVar, "<destruct>");
        Boolean bool = (Boolean) vVar.a();
        R0 r10 = (R0) vVar.b();
        List list = (List) vVar.c();
        if (bool != null && r10 != null && list != null) {
            C4877d c4877d = C4877d.f51552a;
            Context contextRequireContext = photoListFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            c4877d.o(contextRequireContext, bool, r10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1(PhotoListFragment photoListFragment, List it) {
        C4448t.f(it, "it");
        photoListFragment.S0().f52873A.getPhotoListAdapter().z(it);
        photoListFragment.S0().f52873A.Y1();
        photoListFragment.S0().f52877w.setSelectedPhotos(it);
        S9.k kVarW0 = photoListFragment.W0();
        if (kVarW0 != null) {
            kVarW0.setSelectedPhotos(it);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1(PhotoListFragment photoListFragment, PhotoItem photoItem) {
        S9.k kVarW0 = photoListFragment.W0();
        if (photoItem == null && kVarW0 != null) {
            photoListFragment.S0().f52879y.removeView(kVarW0);
        } else if (photoItem != null && kVarW0 == null) {
            kVarW0 = F0(photoListFragment, photoItem, false, 2, null);
            photoListFragment.S0().f52879y.addView(kVarW0);
        }
        photoListFragment.S0().f52873A.setFocusedPhoto(photoItem);
        if (kVarW0 != null && kVarW0.S()) {
            View viewO = photoListFragment.S0().o();
            C4448t.e(viewO, "getRoot(...)");
            J.a(viewO, new f(viewO, photoItem, photoListFragment));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n1(PhotoListFragment photoListFragment, p337za.q qVar) {
        C4448t.f(qVar, "<destruct>");
        R0 r10 = (R0) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        ScrollOutTabBehavior.Companion companion = ScrollOutTabBehavior.INSTANCE;
        FrameLayout scrollOutContainer = photoListFragment.S0().f52875C;
        C4448t.e(scrollOutContainer, "scrollOutContainer");
        companion.a(scrollOutContainer).U(r10 == R0.EMPTY || zBooleanValue);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o1(PhotoListFragment photoListFragment, int i10) {
        K k10 = photoListFragment.photoDownloadDialog;
        if (k10 != null) {
            k10.d0(i10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p1(PhotoListFragment photoListFragment, Exception it) {
        C4448t.f(it, "it");
        K k10 = photoListFragment.photoDownloadDialog;
        if (k10 != null) {
            k10.w();
        }
        photoListFragment.photoDownloadDialog = null;
        Z.Companion companion = Z.INSTANCE;
        String string = photoListFragment.getString(R$string.label_photo_download_failure);
        C4448t.e(string, "getString(...)");
        companion.d(string).L(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        photoListFragment.U0().e1(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(final PhotoListFragment photoListFragment, p246sa.d it) {
        C4448t.f(it, "it");
        if (C4448t.a(it, sa.d.c.f51619a)) {
            PhotoKeyActivity.Companion companion = PhotoKeyActivity.INSTANCE;
            Context contextRequireContext = photoListFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            photoListFragment.startActivity(PhotoKeyActivity.Companion.b(companion, contextRequireContext, null, 2, null));
        } else if (it instanceof p246sa.d.ERROR) {
            Ka.a aVar = new Ka.a() { // from class: R9.C0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.r1(this.f10739a);
                }
            };
            Context contextRequireContext2 = photoListFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, ((p246sa.d.ERROR) it).getException(), new Ka.a() { // from class: R9.D0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.s1();
                }
            }, aVar, jp.tokyodisneyresort.portalapp.utils.N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(PhotoListFragment photoListFragment) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o0()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(final PhotoListFragment photoListFragment, Exception exc) {
        photoListFragment.S0().f52874B.setRefreshing(false);
        if (exc != null) {
            Ka.a aVar = new Ka.a() { // from class: R9.o0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.u1(this.f10907a);
                }
            };
            Context contextRequireContext = photoListFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.s(contextRequireContext, exc, new Ka.a() { // from class: R9.p0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.v1();
                }
            }, aVar, null, null, false, 112, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u1(PhotoListFragment photoListFragment) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{H3.b0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w1(PhotoListFragment photoListFragment, PhotoRideConfirmResponseV2 photoRideConfirmResponseV2) {
        if (photoRideConfirmResponseV2 != null) {
            photoListFragment.K0(photoRideConfirmResponseV2.getImageUrl(), photoRideConfirmResponseV2.getRidePhotoNumber(), true).L(photoListFragment.getChildFragmentManager(), "RideShotAutoPhotoConfirmDialogFragment");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x1(final PhotoListFragment photoListFragment, Exception exc) {
        photoListFragment.S0().f52874B.setRefreshing(false);
        if (exc != null) {
            if (C5742s.N0(exc)) {
                Z.Companion companion = Z.INSTANCE;
                Context contextRequireContext = photoListFragment.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                companion.d(C5742s.h(exc, contextRequireContext, false, null, 6, null)).L(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else {
                Ka.a aVar = new Ka.a() { // from class: R9.i0
                    @Override // Ka.a
                    public final Object invoke() {
                        return PhotoListFragment.y1(this.f10898a);
                    }
                };
                Context contextRequireContext2 = photoListFragment.requireContext();
                C4448t.e(contextRequireContext2, "requireContext(...)");
                M.s(contextRequireContext2, exc, new Ka.a() { // from class: R9.j0
                    @Override // Ka.a
                    public final Object invoke() {
                        return PhotoListFragment.z1();
                    }
                }, aVar, jp.tokyodisneyresort.portalapp.utils.N.DIALOG, null, false, 96, null);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y1(PhotoListFragment photoListFragment) {
        p283v8.d.c(photoListFragment.T0(), new ActionCreate[]{H3.b0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z1() {
        return G.f62060a;
    }

    public final void L1(T5 t10) {
        C4448t.f(t10, "<set-?>");
        this.binding = t10;
    }

    public final T5 S0() {
        T5 t10 = this.binding;
        if (t10 != null) {
            return t10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d T0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U U0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 Y0() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore Z0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<List<PhotoItem>> liveDataI3 = Z0().i3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataI3, viewLifecycleOwner, new Ka.l() { // from class: R9.x0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.b1(this.f10928a, (List) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataR2 = Z0().R2();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataR2, viewLifecycleOwner2, new Ka.l() { // from class: R9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.c1(this.f10855a, (List) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataQ3 = Z0().q3();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataQ3, viewLifecycleOwner3, new Ka.l() { // from class: R9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.f1(this.f10858a, (List) obj);
            }
        });
        LiveData<String> liveDataN3 = Z0().n3();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataN3, viewLifecycleOwner4, new Ka.l() { // from class: R9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.g1(this.f10864a, (String) obj);
            }
        });
        LiveData<R0> liveDataY2 = Z0().Y2();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner5, new Ka.l() { // from class: R9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.h1(this.f10865a, (R0) obj);
            }
        });
        LiveData<Q0> liveDataY3 = Z0().y3();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataY3, viewLifecycleOwner6, new Ka.l() { // from class: R9.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.i1(this.f10866a, (Q0) obj);
            }
        });
        LiveData<Boolean> liveDataG3 = Z0().g3();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataG3, viewLifecycleOwner7, new Ka.l() { // from class: R9.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.j1(this.f10867a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData liveDataK = A0.k(Z0().g3(), Z0().Y2(), Z0().h3());
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(liveDataK, viewLifecycleOwner8, new Ka.l() { // from class: R9.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.k1(this.f10869a, (p337za.v) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataV3 = Z0().v3();
        InterfaceC2340m viewLifecycleOwner9 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        A0.z(liveDataV3, viewLifecycleOwner9, new Ka.l() { // from class: R9.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.l1(this.f10875a, (List) obj);
            }
        });
        LiveData<PhotoItem> liveDataV2 = Z0().V2();
        InterfaceC2340m viewLifecycleOwner10 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        A0.B(liveDataV2, viewLifecycleOwner10, new Ka.l() { // from class: R9.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.m1(this.f10878a, (PhotoItem) obj);
            }
        });
        LiveData liveDataJ = A0.j(Z0().Y2(), Z0().g3());
        InterfaceC2340m viewLifecycleOwner11 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner11, new Ka.l() { // from class: R9.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.n1(this.f10773a, (p337za.q) obj);
            }
        });
        LiveData<Integer> liveDataN2 = Z0().N2();
        InterfaceC2340m viewLifecycleOwner12 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        A0.z(liveDataN2, viewLifecycleOwner12, new Ka.l() { // from class: R9.I0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.o1(this.f10774a, ((Integer) obj).intValue());
            }
        });
        LiveData<Exception> liveDataO2 = Z0().O2();
        InterfaceC2340m viewLifecycleOwner13 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        A0.z(liveDataO2, viewLifecycleOwner13, new Ka.l() { // from class: R9.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.p1(this.f10775a, (Exception) obj);
            }
        });
        LiveData<p246sa.d> liveDataK3 = Z0().k3();
        InterfaceC2340m viewLifecycleOwner14 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        A0.z(liveDataK3, viewLifecycleOwner14, new Ka.l() { // from class: R9.K0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.q1(this.f10784a, (p246sa.d) obj);
            }
        });
        LiveData<Exception> liveDataL3 = Z0().l3();
        InterfaceC2340m viewLifecycleOwner15 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner15, "getViewLifecycleOwner(...)");
        A0.B(liveDataL3, viewLifecycleOwner15, new Ka.l() { // from class: R9.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.t1(this.f10785a, (Exception) obj);
            }
        });
        LiveData<PhotoRideConfirmResponseV2> liveDataO3 = Z0().o3();
        InterfaceC2340m viewLifecycleOwner16 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner16, "getViewLifecycleOwner(...)");
        A0.B(liveDataO3, viewLifecycleOwner16, new Ka.l() { // from class: R9.M0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.w1(this.f10809a, (PhotoRideConfirmResponseV2) obj);
            }
        });
        LiveData<Exception> liveDataM3 = Z0().m3();
        InterfaceC2340m viewLifecycleOwner17 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner17, "getViewLifecycleOwner(...)");
        A0.B(liveDataM3, viewLifecycleOwner17, new Ka.l() { // from class: R9.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.x1(this.f10821a, (Exception) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataP2 = Z0().P2();
        InterfaceC2340m viewLifecycleOwner18 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner18, "getViewLifecycleOwner(...)");
        A0.z(liveDataP2, viewLifecycleOwner18, new Ka.l() { // from class: R9.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.A1(this.f10831a, (List) obj);
            }
        });
        LiveData<A8.b> liveDataA = Z0().a();
        InterfaceC2340m viewLifecycleOwner19 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner19, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner19, new Ka.l() { // from class: R9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.B1(this.f10837a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            U0().r1(Z0().g3().e(), Z0().Y2().e());
            C4877d c4877d = C4877d.f51552a;
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            c4877d.o(contextRequireContext, Z0().g3().e(), Z0().Y2().e());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PhotoListFragmentArgs.Companion companion = PhotoListFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        p283v8.d.c(T0(), new ActionCreate[]{companion.a(arguments).getNeedPhotoListRequest() ? H3.b0(Y0(), false, 1, null) : Y0().L()}, v.FULL_SCREEN, null, 4, null);
        if (p230r7.g.f51057a.T()) {
            PhotoTutorialActivity.Companion companion2 = PhotoTutorialActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            startActivity(companion2.a(contextRequireContext));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        L1((T5) androidx.databinding.f.e(inflater, R$layout.fragment_photo_list, container, false));
        getChildFragmentManager().z1("request_key_ride_shot_auto_link_confirmation_dialog_fragment", getViewLifecycleOwner(), new androidx.fragment.app.M() { // from class: R9.u0
            @Override // androidx.fragment.app.M
            public final void a(String str, Bundle bundle) {
                PhotoListFragment.F1(this.f10921a, str, bundle);
            }
        });
        return S0().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        S9.k kVarW0;
        super.onPause();
        if (Z0().V2().e() == null || (kVarW0 = W0()) == null) {
            return;
        }
        kVarW0.Y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        S9.k kVarW0;
        super.onResume();
        if (Z0().V2().e() == null || (kVarW0 = W0()) == null) {
            return;
        }
        kVarW0.Z();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: R9.e0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.G1(this.f10881a);
            }
        });
        OlcToolbar olcToolbar = S0().f52876D;
        olcToolbar.setOnMenuItemClickListener(this.menuItemClickListener);
        C4448t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new i());
        S0().f52873A.setPhotoListAdapter(V0(Z0().Y2().e()));
        OlcTabLayout photoTabLayout = S0().f52880z;
        C4448t.e(photoTabLayout, "photoTabLayout");
        photoTabLayout.d(new h());
        ImageView photoLayoutChange = S0().f52878x;
        C4448t.e(photoLayoutChange, "photoLayoutChange");
        photoLayoutChange.setOnClickListener(new g());
        PhotoListAnchorTextView anchorText = S0().f52877w;
        C4448t.e(anchorText, "anchorText");
        anchorText.setOnClickListener(new jp.tokyodisneyresort.portalapp.utils.Z(this.onClickAnchorText));
        S0().f52874B.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: R9.f0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                PhotoListFragment.H1(this.f10886a);
            }
        });
        PhotoItem photoItemE = Z0().V2().e();
        if (photoItemE != null) {
            S0().f52879y.addView(E0(photoItemE, true));
        }
    }
}
