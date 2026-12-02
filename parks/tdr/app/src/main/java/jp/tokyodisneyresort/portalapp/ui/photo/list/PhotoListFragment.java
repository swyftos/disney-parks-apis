package jp.tokyodisneyresort.portalapp.ui.photo.list;

import G7.w;
import Ka.p;
import L8.Y;
import O7.a0;
import P9.n;
import P9.q;
import S9.K;
import S9.L;
import S9.N;
import S9.O0;
import S9.PhotoItem;
import S9.Q0;
import S9.R0;
import S9.V0;
import Ta.m;
import U7.C1936n;
import U7.C1946s;
import U7.C1960z0;
import U7.y0;
import Ua.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.M;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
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
import jp.tokyodisneyresort.portalapp.utils.X;
import n0.J;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p068wa.P0;
import p070x8.C1741h3;
import p079za.G;
import p079za.v;
import w7.U;
import x7.V5;

/* JADX INFO: compiled from: PhotoListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002z~\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0019\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u0004\u0018\u0001012\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u0002012\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b7\u0010,J\u000f\u00108\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u0003J)\u0010?\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR$\u0010y\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u00010=0=0u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0086\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008c\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment;", "Le7/b;", "<init>", "()V", "Lza/G;", "M1", "LS9/R0;", "type", "LS9/O0;", "V0", "(LS9/R0;)LS9/O0;", "currentAdapter", "X0", "(LS9/O0;LS9/R0;)LS9/O0;", "LV9/b;", "D0", "()LV9/b;", "", "photoImageUrl", "ridePhotoNumber", "LP9/q;", "P0", "(Ljava/lang/String;Ljava/lang/String;)LP9/q;", "imageUrl", "", "isRestorePhoto", "LP9/n;", "L0", "(Ljava/lang/String;Ljava/lang/String;Z)LP9/n;", "LS9/M;", "focusedPhotoItem", "showImmediate", "LT9/k;", "F0", "(LS9/M;Z)LT9/k;", "W0", "()LT9/k;", "O1", "C0", "R1", "S1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lx7/V5;", "b", "Lx7/V5;", "S0", "()Lx7/V5;", "L1", "(Lx7/V5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "T0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "Z0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "Y0", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "U0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "LS9/K;", "h", "LS9/K;", "photoDownloadDialog", "Lc/c;", "kotlin.jvm.PlatformType", "i", "Lc/c;", "openDocumentTreeResultLauncher", "jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$k", "j", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$k;", "photoItemListener", "jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$j", "k", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$j;", "photoGroupListener", "Landroidx/appcompat/widget/Toolbar$h;", "l", "Landroidx/appcompat/widget/Toolbar$h;", "menuItemClickListener", "Lkotlin/Function0;", "m", "LKa/a;", "onClickAnchorText", "n", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoListFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public V5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private K photoDownloadDialog;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private c.c<Intent> openDocumentTreeResultLauncher;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final k photoItemListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final j photoGroupListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Toolbar.h menuItemClickListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SuppressLint({"NoDelegateOnResumeDetector"})
    private final Ka.a<G> onClickAnchorText;

    /* JADX INFO: compiled from: PhotoListFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[a0.values().length];
            try {
                iArr[a0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[R0.values().length];
            try {
                iArr2[R0.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[R0.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
            int[] iArr3 = new int[V9.c.values().length];
            try {
                iArr3[V9.c.PHOTO_KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[V9.c.PHOTO_MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            c = iArr3;
            int[] iArr4 = new int[p058ta.b.values().length];
            try {
                iArr4[p058ta.b.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[p058ta.b.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[p058ta.b.OFFLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            d = iArr4;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements Ka.l<Object, Boolean> {
        public static final c a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof T9.k);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class d implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ PhotoListFragment b;
        final /* synthetic */ PhotoItem c;

        public d(View view, PhotoListFragment photoListFragment, PhotoItem photoItem) {
            this.a = view;
            this.b = photoListFragment;
            this.c = photoItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.S0().A.Z1(this.c);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class e implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ T9.k b;

        public e(View view, T9.k kVar) {
            this.a = view;
            this.b = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.Q();
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class f implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ PhotoItem b;
        final /* synthetic */ PhotoListFragment c;

        public f(View view, PhotoItem photoItem, PhotoListFragment photoListFragment) {
            this.a = view;
            this.b = photoItem;
            this.c = photoListFragment;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhotoItem photoItem = this.b;
            if (photoItem != null) {
                this.c.S0().A.Z1(photoItem);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object objE = PhotoListFragment.this.Z0().y3().e();
            Q0 q0 = Q0.LARGE;
            if (objE == q0) {
                q0 = Q0.SMALL;
            }
            p066w8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().r(q0)}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$h", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements TabLayout.d {
        public h() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            R0 r0 = R0.values()[tab.g()];
            p066w8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().m(r0)}, null, null, 6, null);
            PhotoListFragment.this.U0().r1((Boolean) PhotoListFragment.this.Z0().g3().e(), r0);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoListFragment.this.C0();
        }
    }

    /* JADX INFO: compiled from: PhotoListFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$j", "LS9/L;", "", "isChecked", "", "LS9/M;", "photos", "Lza/G;", "a", "(ZLjava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j implements L {
        j() {
        }

        @Override // S9.L
        public void a(boolean isChecked, List<PhotoItem> photos) {
            C1346t.f(photos, "photos");
            p066w8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().l(isChecked, photos)}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: PhotoListFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListFragment$k", "LS9/N;", "LS9/M;", "photoItem", "Lza/G;", "c", "(LS9/M;)V", "", "isChecked", "b", "(ZLS9/M;)V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;LS9/M;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class k implements N {
        k() {
        }

        @Override // S9.N
        public void a(View view, PhotoItem photoItem) {
            C1346t.f(view, "view");
            C1346t.f(photoItem, "photoItem");
            if (C1346t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE)) {
                P9.k.INSTANCE.a(photoItem.getRidePhotoNumber()).N(PhotoListFragment.this.getChildFragmentManager(), "RideShotAutoLinkConfirmationDialogFragment");
            } else {
                p066w8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().J(photoItem)}, null, null, 6, null);
            }
        }

        @Override // S9.N
        public void b(boolean isChecked, PhotoItem photoItem) {
            C1346t.f(photoItem, "photoItem");
            p066w8.d.c(PhotoListFragment.this.T0(), new ActionCreate[]{PhotoListFragment.this.Y0().l(isChecked, C1321q.e(photoItem))}, null, null, 6, null);
        }

        @Override // S9.N
        public void c(PhotoItem photoItem) {
            C1346t.f(photoItem, "photoItem");
            PhotoListFragment.this.S0().w.r();
            PhotoListFragment.this.S0().A.Y1();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class l<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((PhotoItem) t2).getDownloadOrderDateTime(), ((PhotoItem) t).getDownloadOrderDateTime());
        }
    }

    public PhotoListFragment() {
        c.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new d.d(), new c.b() { // from class: S9.P
            public final void a(Object obj) {
                PhotoListFragment.I1(this.a, (c.a) obj);
            }
        });
        C1346t.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.openDocumentTreeResultLauncher = cVarRegisterForActivityResult;
        this.photoItemListener = new k();
        this.photoGroupListener = new j();
        this.menuItemClickListener = new Toolbar.h() { // from class: S9.b0
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return PhotoListFragment.a1(this.a, menuItem);
            }
        };
        this.onClickAnchorText = new Ka.a() { // from class: S9.m0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.E1(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A1(PhotoListFragment photoListFragment, List it) {
        C1346t.f(it, "it");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.addFlags(195);
        photoListFragment.openDocumentTreeResultLauncher.a(intent);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B1(final PhotoListFragment photoListFragment, final B8.b it) {
        C1346t.f(it, "it");
        photoListFragment.S0().B.setRefreshing(false);
        if (C1946s.O0(it.getError())) {
            Y.Companion companion = Y.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = photoListFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            companion.d(C1946s.h(error, contextRequireContext, false, null, 6, null)).N(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: S9.q0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.C1(this.a, it);
                }
            };
            Context contextRequireContext2 = photoListFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            jp.tokyodisneyresort.portalapp.utils.K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: S9.r0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.D1();
                }
            }, aVar, jp.tokyodisneyresort.portalapp.utils.L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0() {
        boolean z = Z0().V2().e() != null;
        boolean zA = C1346t.a(Z0().g3().e(), Boolean.TRUE);
        if (z) {
            T9.k kVarW0 = W0();
            if (kVarW0 != null) {
                kVarW0.Q();
                return;
            }
            return;
        }
        if (zA) {
            p066w8.d.c(T0(), new ActionCreate[]{Y0().o()}, null, null, 6, null);
        } else {
            requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C1(PhotoListFragment photoListFragment, B8.b bVar) {
        p066w8.d dVarT0 = photoListFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarT0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    private final V9.b D0() {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        final V9.b bVar = new V9.b(contextRequireContext);
        bVar.F(new Ka.l() { // from class: S9.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.E0(this.a, bVar, (V9.c) obj);
            }
        });
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(PhotoListFragment photoListFragment, V9.b bVar, V9.c photoCardType) {
        C1346t.f(photoCardType, "photoCardType");
        int i2 = b.c[photoCardType.ordinal()];
        if (i2 == 1) {
            p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().n0()}, null, null, 6, null);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            photoListFragment.startActivity(PhotoMapActivity.INSTANCE.a(bVar.getContext()));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E1(PhotoListFragment photoListFragment) {
        if (C1346t.a(photoListFragment.Z0().g3().e(), Boolean.FALSE)) {
            p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
            photoListFragment.U0().Z0((R0) photoListFragment.Z0().Y2().e());
        } else if (photoListFragment.Z0().Y2().e() == R0.PURCHASE) {
            P1.d.a(photoListFragment).L(R.id.action_photoListFragment_to_orderConfirmationFragment);
        } else {
            photoListFragment.S1();
        }
        return G.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T9.k, android.view.View] */
    private final T9.k F0(PhotoItem focusedPhotoItem, boolean showImmediate) {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        ?? kVar = new T9.k(contextRequireContext, null, 0, 6, null);
        kVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        R0 r0 = (R0) Z0().Y2().e();
        if (r0 == null) {
            r0 = R0.PURCHASE;
        }
        List listK = r0 == R0.PURCHASE ? (List) Z0().i3().e() : (List) Z0().R2().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        kVar.setPhotos(listK);
        kVar.setPhotoListType(r0);
        Boolean bool = (Boolean) Z0().g3().e();
        kVar.setPhotoSelectMode(bool != null ? bool.booleanValue() : false);
        List listK2 = (List) Z0().v3().e();
        if (listK2 == null) {
            listK2 = C1321q.k();
        }
        kVar.setSelectedPhotos(listK2);
        kVar.setFocusedPhoto(focusedPhotoItem);
        kVar.setOnClose(new Ka.a() { // from class: S9.y0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.H0(this.a);
            }
        });
        kVar.setProvidePhotoView(new Ka.a() { // from class: S9.z0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.I0(this.a);
            }
        });
        kVar.setOnMenuItemClickListener(this.menuItemClickListener);
        kVar.setOnChangePhotoCheckState(new p() { // from class: S9.A0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoListFragment.J0(this.a, ((Boolean) obj).booleanValue(), (PhotoItem) obj2);
            }
        });
        kVar.setOnChangePhotoFocused(new Ka.l() { // from class: S9.B0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.K0(this.a, (PhotoItem) obj);
            }
        });
        kVar.setOnClickAnchorText(this.onClickAnchorText);
        kVar.setShowImmediate(showImmediate);
        U0().w1("Onlinephoto_PhotoDetail");
        w7.d dVar = w7.d.a;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar.k(contextRequireContext2, w7.b.o1);
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(PhotoListFragment photoListFragment, String str, Bundle bundle) {
        String string;
        C1346t.f(str, "<unused var>");
        C1346t.f(bundle, "bundle");
        String string2 = bundle.getString("result_action");
        if (string2 != null) {
            int iHashCode = string2.hashCode();
            if (iHashCode == 951526432) {
                if (string2.equals("contact")) {
                    photoListFragment.M1();
                }
            } else if (iHashCode == 1490965627 && string2.equals("action_restore_photos") && (string = bundle.getString("result_ride_photo_number")) != null) {
                p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().d0(string)}, u.FULL_SCREEN, null, 4, null);
            }
        }
    }

    static /* synthetic */ T9.k G0(PhotoListFragment photoListFragment, PhotoItem photoItem, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return photoListFragment.F0(photoItem, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G1(PhotoListFragment photoListFragment) {
        photoListFragment.C0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(PhotoListFragment photoListFragment) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().J(null)}, null, null, 6, null);
        photoListFragment.U0().r1((Boolean) photoListFragment.Z0().g3().e(), (R0) photoListFragment.Z0().Y2().e());
        w7.d dVar = w7.d.a;
        Context contextRequireContext = photoListFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.o(contextRequireContext, (Boolean) photoListFragment.Z0().g3().e(), (R0) photoListFragment.Z0().Y2().e());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H1(PhotoListFragment photoListFragment) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().Z(photoListFragment.Z0().Y2().e() == R0.PURCHASE || photoListFragment.Z0().Y2().e() == R0.EMPTY)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final V0 I0(PhotoListFragment photoListFragment) {
        PhotoItem photoItem = (PhotoItem) photoListFragment.Z0().V2().e();
        if (photoItem != null) {
            return photoListFragment.S0().A.X1(photoItem);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(final PhotoListFragment photoListFragment, c.a result) {
        Intent intentA;
        Uri data;
        List<PhotoItem> list;
        C1346t.f(result, "result");
        if (result.b() != -1 || (intentA = result.a()) == null || (data = intentA.getData()) == null || (list = (List) photoListFragment.Z0().P2().e()) == null) {
            return;
        }
        photoListFragment.U0().g1(list.size());
        K k2 = new K();
        k2.a0(list.size());
        k2.d0(0);
        k2.b0(new Ka.a() { // from class: S9.k0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.J1(this.a);
            }
        });
        k2.c0(new Ka.a() { // from class: S9.l0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.K1(this.a);
            }
        });
        photoListFragment.photoDownloadDialog = k2;
        k2.N(photoListFragment.getChildFragmentManager(), "PhotoDownloadDialogFragment");
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().v(), photoListFragment.Y0().H(data, list)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(PhotoListFragment photoListFragment, boolean z, PhotoItem photoItem) {
        C1346t.f(photoItem, "photoItem");
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().l(z, C1321q.e(photoItem))}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J1(PhotoListFragment photoListFragment) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().j()}, null, null, 6, null);
        photoListFragment.U0().c1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(PhotoListFragment photoListFragment, PhotoItem it) {
        C1346t.f(it, "it");
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().J(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K1(PhotoListFragment photoListFragment) {
        if (C1346t.a((Boolean) photoListFragment.Z0().g3().e(), Boolean.TRUE)) {
            p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
        }
        photoListFragment.U0().e1(true);
        return G.a;
    }

    private final n L0(String imageUrl, final String ridePhotoNumber, final boolean isRestorePhoto) {
        n nVarA = n.INSTANCE.a(imageUrl);
        nVarA.Z(new Ka.a() { // from class: S9.g0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.M0(this.a, ridePhotoNumber, isRestorePhoto);
            }
        });
        nVarA.Y(new Ka.a() { // from class: S9.h0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.O0(this.a, ridePhotoNumber, isRestorePhoto);
            }
        });
        return nVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(PhotoListFragment photoListFragment, String str, boolean z) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().F(str, true, z)}, u.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().p1();
        return G.a;
    }

    private final void M1() {
        if (s.i0(y0.a(O7.y0.y))) {
            Y.Companion companion = Y.INSTANCE;
            String string = getString(R.string.label_ride_shot_auto_link_confirmation_error_url);
            C1346t.e(string, "getString(...)");
            companion.d(string).N(getChildFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        P0 p0 = P0.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        final Y yG = p0.g(contextRequireContext);
        yG.o(new Ka.l() { // from class: S9.G0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.N1(yG, (String) obj);
            }
        });
        yG.N(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N1(Y y, String it) {
        C1346t.f(it, "it");
        y.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(y0.a(O7.y0.y))));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(PhotoListFragment photoListFragment, String str, boolean z) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().F(str, false, z)}, u.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().l1();
        return G.a;
    }

    private final void O1() {
        final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: S9.E0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.P1(this.a, (L8.Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: S9.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.Q1(yB, this, (String) obj);
            }
        });
        yB.N(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    private final q P0(String photoImageUrl, final String ridePhotoNumber) {
        q qVarA = q.INSTANCE.a(photoImageUrl);
        qVarA.Z(new Ka.a() { // from class: S9.s0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.Q0(this.a, ridePhotoNumber);
            }
        });
        qVarA.Y(new Ka.a() { // from class: S9.t0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.R0(this.a, ridePhotoNumber);
            }
        });
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P1(PhotoListFragment photoListFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(photoListFragment.getString(R.string.label_photo_download_wifi_check_title));
        build.f(photoListFragment.getString(R.string.label_photo_download_wifi_check_content));
        String string = photoListFragment.getString(R.string.label_photo_download_wifi_check_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        String string2 = photoListFragment.getString(R.string.label_photo_download_wifi_check_cancel);
        C1346t.e(string2, "getString(...)");
        build.a(string2, Y.b.PRIMARY);
        build.c(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(PhotoListFragment photoListFragment, String str) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().E(str, true)}, u.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().p1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q1(Y y, PhotoListFragment photoListFragment, String label) {
        C1346t.f(label, "label");
        if (C1346t.a(label, y.getString(R.string.label_photo_download_wifi_check_ok))) {
            photoListFragment.R1();
        } else if (C1346t.a(label, y.getString(R.string.label_photo_download_wifi_check_cancel))) {
            y.w();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(PhotoListFragment photoListFragment, String str) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().E(str, false)}, u.FULL_SCREEN, null, 4, null);
        photoListFragment.U0().l1();
        return G.a;
    }

    private final void R1() {
        List<PhotoItem> list;
        List listT0;
        if (requireActivity().getIntent().getBooleanExtra("key_from_pending_purchase", false)) {
            List list2 = (List) Z0().h3().e();
            list = null;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((PhotoItem) obj).getDownloadOrderDateTime() != null) {
                        arrayList.add(obj);
                    }
                }
                listT0 = C1321q.T0(arrayList, new l());
            } else {
                listT0 = null;
            }
            PhotoItem photoItem = listT0 != null ? (PhotoItem) C1321q.n0(listT0) : null;
            if (listT0 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listT0) {
                    if (C1346t.a(((PhotoItem) obj2).getDownloadOrderDateTime(), photoItem != null ? photoItem.getDownloadOrderDateTime() : null)) {
                        arrayList2.add(obj2);
                    }
                }
                list = arrayList2;
            }
        } else {
            list = (List) Z0().v3().e();
        }
        if (list == null) {
            return;
        }
        p066w8.d.c(T0(), new ActionCreate[]{Y0().j0(list)}, null, null, 6, null);
    }

    private final void S1() {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        int i2 = b.d[C1936n.s(contextRequireContext).ordinal()];
        if (i2 == 1) {
            R1();
            return;
        }
        if (i2 == 2) {
            O1();
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Y.Companion companion = Y.INSTANCE;
            String string = getString(R.string.label_error_network_offline);
            C1346t.e(string, "getString(...)");
            companion.d(string).N(getChildFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    private final O0 V0(R0 type) {
        int i2 = type == null ? -1 : b.b[type.ordinal()];
        if (i2 == 1) {
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            return new X9.d(contextRequireContext, this.photoItemListener, this.photoGroupListener);
        }
        if (i2 != 2) {
            return D0();
        }
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        return new U9.e(contextRequireContext2, this.photoItemListener, this.photoGroupListener);
    }

    private final T9.k W0() {
        FrameLayout photoListContainer = S0().y;
        C1346t.e(photoListContainer, "photoListContainer");
        Ta.j jVarY = m.y(W.a(photoListContainer), c.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return (T9.k) m.C(jVarY);
    }

    private final O0 X0(O0 currentAdapter, R0 type) {
        if (type == R0.PURCHASE && !(currentAdapter instanceof X9.d)) {
            X9.d.Companion companion = X9.d.INSTANCE;
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            List<PhotoItem> listK = (List) Z0().i3().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            return companion.a(contextRequireContext, listK, this.photoItemListener, this.photoGroupListener, currentAdapter);
        }
        if (type != R0.DOWNLOAD || (currentAdapter instanceof U9.e)) {
            if (type != R0.EMPTY || (currentAdapter instanceof V9.b)) {
                return null;
            }
            return D0();
        }
        U9.e.Companion companion2 = U9.e.INSTANCE;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        List<PhotoItem> listK2 = (List) Z0().R2().e();
        if (listK2 == null) {
            listK2 = C1321q.k();
        }
        return companion2.a(contextRequireContext2, listK2, this.photoItemListener, this.photoGroupListener, currentAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a1(PhotoListFragment photoListFragment, MenuItem menuItem) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        int i2 = R.id.information;
        if (numValueOf == null || numValueOf.intValue() != i2) {
            int i3 = R.id.cancel;
            if (numValueOf == null || numValueOf.intValue() != i3) {
                return false;
            }
            p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
            return true;
        }
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = photoListFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        photoListFragment.startActivityForResult(WebViewActivity.Companion.b(companion, contextRequireContext, y0.a(O7.y0.v), false, null, 12, null), 101);
        photoListFragment.U0().w1("Onlinephoto_PriceList");
        w7.d dVar = w7.d.a;
        Context contextRequireContext2 = photoListFragment.requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar.k(contextRequireContext2, w7.b.y1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(PhotoListFragment photoListFragment, List photos) {
        C1346t.f(photos, "photos");
        photoListFragment.S0().B.setRefreshing(false);
        if (photoListFragment.Z0().Y2().e() == R0.PURCHASE) {
            photoListFragment.S0().w.setPhotos(photos);
        }
        O0 photoListAdapter = photoListFragment.S0().A.getPhotoListAdapter();
        if (photoListAdapter instanceof X9.d) {
            ((X9.d) photoListAdapter).I(photos);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(final PhotoListFragment photoListFragment, List photos) {
        C1346t.f(photos, "photos");
        if (photoListFragment.Z0().Y2().e() == R0.DOWNLOAD) {
            photoListFragment.S0().w.setPhotos(photos);
        }
        O0 photoListAdapter = photoListFragment.S0().A.getPhotoListAdapter();
        if (photoListAdapter instanceof U9.e) {
            ((U9.e) photoListAdapter).I(photos);
            if (C1346t.a(photoListFragment.Z0().j3().e(), Boolean.TRUE)) {
                List<PhotoItem> listK = (List) photoListFragment.Z0().v3().e();
                if (listK == null) {
                    listK = C1321q.k();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : photos) {
                    PhotoItem photoItem = (PhotoItem) obj;
                    if (listK == null || !listK.isEmpty()) {
                        Iterator<T> it = listK.iterator();
                        while (it.hasNext()) {
                            if (C1346t.a(photoItem.getPhotoId(), ((PhotoItem) it.next()).getPhotoId())) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
                p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().p(false), photoListFragment.Y0().l(false, listK), photoListFragment.Y0().l(true, arrayList)}, null, null, 6, null);
                photoListFragment.S0().A.Y1();
                final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: S9.v0
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return PhotoListFragment.d1(this.a, (L8.Y.a) obj2);
                    }
                });
                yB.o(new Ka.l() { // from class: S9.w0
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return PhotoListFragment.e1(yB, photoListFragment, (String) obj2);
                    }
                });
                yB.N(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(PhotoListFragment photoListFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(photoListFragment.getString(R.string.label_photo_purchased_photo_download_announce_content));
        String string = photoListFragment.getString(R.string.label_photo_purchased_photo_download_announce_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        String string2 = photoListFragment.getString(R.string.label_photo_purchased_photo_download_announce_cancel);
        C1346t.e(string2, "getString(...)");
        build.a(string2, Y.b.SECONDARY);
        build.c(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(Y y, PhotoListFragment photoListFragment, String label) {
        C1346t.f(label, "label");
        if (C1346t.a(label, y.getString(R.string.label_photo_purchased_photo_download_announce_ok))) {
            photoListFragment.S1();
        } else if (C1346t.a(label, y.getString(R.string.label_photo_purchased_photo_download_announce_cancel))) {
            p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().o()}, null, null, 6, null);
            y.w();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(PhotoListFragment photoListFragment, List it) {
        C1346t.f(it, "it");
        if (it.isEmpty()) {
            p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{C1741h3.a0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        } else {
            PhotoItem photoItem = (PhotoItem) C1321q.l0(it);
            a0 ridePhotoTemporaryLinkType = photoItem.getRidePhotoTemporaryLinkType();
            if (ridePhotoTemporaryLinkType != null) {
                int i2 = b.a[ridePhotoTemporaryLinkType.ordinal()];
                if (i2 == 1) {
                    photoListFragment.P0(photoItem.getPhotoImageUrl(), photoItem.getRidePhotoNumber()).N(photoListFragment.getChildFragmentManager(), "RideShotPhotoConfirmDialogFragment");
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    photoListFragment.L0(photoItem.getPhotoImageUrl(), photoItem.getRidePhotoNumber(), false).N(photoListFragment.getChildFragmentManager(), "RideShotAutoPhotoConfirmDialogFragment");
                }
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(PhotoListFragment photoListFragment, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{C1741h3.a0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, java.lang.Object, jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView] */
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
    public static final G h1(PhotoListFragment photoListFragment, R0 it) {
        List listK;
        C1346t.f(it, "it");
        TabLayout.g gVarX = photoListFragment.S0().z.x(it.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
        ?? r0 = photoListFragment.S0().w;
        C1346t.c(r0);
        R0 r1 = R0.EMPTY;
        r0.setVisibility(it == r1 ? 8 : 0);
        r0.setPhotoListType(it);
        int i2 = b.b[it.ordinal()];
        if (i2 == 1) {
            listK = (List) photoListFragment.Z0().i3().e();
            if (listK == null) {
                listK = C1321q.k();
            }
        } else if (i2 != 2 || (listK = (List) photoListFragment.Z0().R2().e()) == null) {
            listK = C1321q.k();
        }
        r0.setPhotos(listK);
        ImageView photoLayoutChange = photoListFragment.S0().x;
        C1346t.e(photoLayoutChange, "photoLayoutChange");
        photoLayoutChange.setVisibility(it == r1 ? 8 : 0);
        O0 o0X0 = photoListFragment.X0(photoListFragment.S0().A.getPhotoListAdapter(), it);
        if (o0X0 != null) {
            photoListFragment.S0().A.setPhotoListAdapter(o0X0);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(PhotoListFragment photoListFragment, Q0 it) {
        C1346t.f(it, "it");
        PhotoItem inferredSeeingPhoto = photoListFragment.S0().A.getInferredSeeingPhoto();
        photoListFragment.S0().A.getPhotoListAdapter().A(it);
        if (inferredSeeingPhoto != null) {
            RecyclerView recyclerView = photoListFragment.S0().A;
            C1346t.e(recyclerView, "recyclerView");
            J.a(recyclerView, new d(recyclerView, photoListFragment, inferredSeeingPhoto));
        }
        photoListFragment.S0().x.setImageResource(it == Q0.LARGE ? R.drawable.icon_thumbnail_small_01 : R.drawable.icon_thumbnail_large_01);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j1(PhotoListFragment photoListFragment, boolean z) {
        photoListFragment.S0().D.setTitle(photoListFragment.getString(z ? R.string.title_photo_list_select : R.string.title_photo_list_my));
        int i2 = z ? R.menu.toolbar_photo_list_cancel : R.menu.toolbar_menu_info;
        photoListFragment.S0().D.getMenu().clear();
        photoListFragment.S0().D.x(i2);
        photoListFragment.S0().D.setNavigationIcon(z ? null : b0.f.f(photoListFragment.getResources(), R.drawable.icon_close_03, (Resources.Theme) null));
        photoListFragment.S0().A.getPhotoListAdapter().y(z);
        photoListFragment.S0().A.Y1();
        photoListFragment.S0().w.setPhotoSelectMode(z);
        T9.k kVarW0 = photoListFragment.W0();
        if (!z && kVarW0 != null) {
            RecyclerView recyclerView = photoListFragment.S0().A;
            C1346t.e(recyclerView, "recyclerView");
            J.a(recyclerView, new e(recyclerView, kVarW0));
        }
        photoListFragment.U0().r1(Boolean.valueOf(z), (R0) photoListFragment.Z0().Y2().e());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(PhotoListFragment photoListFragment, v vVar) {
        C1346t.f(vVar, "<destruct>");
        Boolean bool = (Boolean) vVar.a();
        R0 r0 = (R0) vVar.b();
        List list = (List) vVar.c();
        if (bool != null && r0 != null && list != null) {
            w7.d dVar = w7.d.a;
            Context contextRequireContext = photoListFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            dVar.o(contextRequireContext, bool, r0);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1(PhotoListFragment photoListFragment, List it) {
        C1346t.f(it, "it");
        photoListFragment.S0().A.getPhotoListAdapter().z(it);
        photoListFragment.S0().A.Y1();
        photoListFragment.S0().w.setSelectedPhotos(it);
        T9.k kVarW0 = photoListFragment.W0();
        if (kVarW0 != null) {
            kVarW0.setSelectedPhotos(it);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T9.k, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T9.k, android.view.View] */
    public static final G m1(PhotoListFragment photoListFragment, PhotoItem photoItem) {
        T9.k kVarW0 = photoListFragment.W0();
        if (photoItem == null && kVarW0 != 0) {
            photoListFragment.S0().y.removeView(kVarW0);
        } else if (photoItem != null && kVarW0 == 0) {
            kVarW0 = G0(photoListFragment, photoItem, false, 2, null);
            photoListFragment.S0().y.addView(kVarW0);
        }
        photoListFragment.S0().A.setFocusedPhoto(photoItem);
        if (kVarW0 != 0 && kVarW0.R()) {
            View viewO = photoListFragment.S0().o();
            C1346t.e(viewO, "getRoot(...)");
            J.a(viewO, new f(viewO, photoItem, photoListFragment));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n1(PhotoListFragment photoListFragment, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        R0 r0 = (R0) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        ScrollOutTabBehavior.Companion companion = ScrollOutTabBehavior.INSTANCE;
        FrameLayout scrollOutContainer = photoListFragment.S0().C;
        C1346t.e(scrollOutContainer, "scrollOutContainer");
        companion.a(scrollOutContainer).U(r0 == R0.EMPTY || zBooleanValue);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o1(PhotoListFragment photoListFragment, int i2) {
        K k2 = photoListFragment.photoDownloadDialog;
        if (k2 != null) {
            k2.d0(i2);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p1(PhotoListFragment photoListFragment, Exception it) {
        C1346t.f(it, "it");
        K k2 = photoListFragment.photoDownloadDialog;
        if (k2 != null) {
            k2.w();
        }
        photoListFragment.photoDownloadDialog = null;
        Y.Companion companion = Y.INSTANCE;
        String string = photoListFragment.getString(R.string.label_photo_download_failure);
        C1346t.e(string, "getString(...)");
        companion.d(string).N(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        photoListFragment.U0().e1(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(final PhotoListFragment photoListFragment, p058ta.d it) {
        C1346t.f(it, "it");
        if (C1346t.a(it, ta.d.c.a)) {
            PhotoKeyActivity.Companion companion = PhotoKeyActivity.INSTANCE;
            Context contextRequireContext = photoListFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            photoListFragment.startActivity(PhotoKeyActivity.Companion.b(companion, contextRequireContext, null, 2, null));
        } else if (it instanceof p058ta.d.ERROR) {
            Ka.a aVar = new Ka.a() { // from class: S9.C0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.r1(this.a);
                }
            };
            Context contextRequireContext2 = photoListFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            jp.tokyodisneyresort.portalapp.utils.K.s(contextRequireContext2, ((p058ta.d.ERROR) it).getException(), new Ka.a() { // from class: S9.D0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.s1();
                }
            }, aVar, jp.tokyodisneyresort.portalapp.utils.L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(PhotoListFragment photoListFragment) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{photoListFragment.Y0().n0()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(final PhotoListFragment photoListFragment, Exception exc) {
        photoListFragment.S0().B.setRefreshing(false);
        if (exc != null) {
            Ka.a aVar = new Ka.a() { // from class: S9.o0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.u1(this.a);
                }
            };
            Context contextRequireContext = photoListFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            jp.tokyodisneyresort.portalapp.utils.K.s(contextRequireContext, exc, new Ka.a() { // from class: S9.p0
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoListFragment.v1();
                }
            }, aVar, null, null, false, 112, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u1(PhotoListFragment photoListFragment) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{C1741h3.a0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w1(PhotoListFragment photoListFragment, w wVar) {
        if (wVar != null) {
            photoListFragment.L0(wVar.a(), wVar.b(), true).N(photoListFragment.getChildFragmentManager(), "RideShotAutoPhotoConfirmDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x1(final PhotoListFragment photoListFragment, Exception exc) {
        photoListFragment.S0().B.setRefreshing(false);
        if (exc != null) {
            if (C1946s.O0(exc)) {
                Y.Companion companion = Y.INSTANCE;
                Context contextRequireContext = photoListFragment.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                companion.d(C1946s.h(exc, contextRequireContext, false, null, 6, null)).N(photoListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else {
                Ka.a aVar = new Ka.a() { // from class: S9.i0
                    @Override // Ka.a
                    public final Object invoke() {
                        return PhotoListFragment.y1(this.a);
                    }
                };
                Context contextRequireContext2 = photoListFragment.requireContext();
                C1346t.e(contextRequireContext2, "requireContext(...)");
                jp.tokyodisneyresort.portalapp.utils.K.s(contextRequireContext2, exc, new Ka.a() { // from class: S9.j0
                    @Override // Ka.a
                    public final Object invoke() {
                        return PhotoListFragment.z1();
                    }
                }, aVar, jp.tokyodisneyresort.portalapp.utils.L.DIALOG, null, false, 96, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y1(PhotoListFragment photoListFragment) {
        p066w8.d.c(photoListFragment.T0(), new ActionCreate[]{C1741h3.a0(photoListFragment.Y0(), false, 1, null)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z1() {
        return G.a;
    }

    public final void L1(V5 v5) {
        C1346t.f(v5, "<set-?>");
        this.binding = v5;
    }

    public final V5 S0() {
        V5 v5 = this.binding;
        if (v5 != null) {
            return v5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d T0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U U0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 Y0() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore Z0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<PhotoItem>> liveDataI3 = Z0().i3();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataI3, viewLifecycleOwner, new Ka.l() { // from class: S9.x0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.b1(this.a, (List) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataR2 = Z0().R2();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR2, viewLifecycleOwner2, new Ka.l() { // from class: S9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.c1(this.a, (List) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataQ3 = Z0().q3();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataQ3, viewLifecycleOwner3, new Ka.l() { // from class: S9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.f1(this.a, (List) obj);
            }
        });
        LiveData<String> liveDataN3 = Z0().n3();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN3, viewLifecycleOwner4, new Ka.l() { // from class: S9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.g1(this.a, (String) obj);
            }
        });
        LiveData<R0> liveDataY2 = Z0().Y2();
        androidx.lifecycle.m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner5, new Ka.l() { // from class: S9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.h1(this.a, (R0) obj);
            }
        });
        LiveData<Q0> liveDataY3 = Z0().y3();
        androidx.lifecycle.m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY3, viewLifecycleOwner6, new Ka.l() { // from class: S9.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.i1(this.a, (Q0) obj);
            }
        });
        LiveData<Boolean> liveDataG3 = Z0().g3();
        androidx.lifecycle.m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataG3, viewLifecycleOwner7, new Ka.l() { // from class: S9.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.j1(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData liveDataK = C1960z0.k(Z0().g3(), Z0().Y2(), Z0().h3());
        androidx.lifecycle.m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK, viewLifecycleOwner8, new Ka.l() { // from class: S9.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.k1(this.a, (p079za.v) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataV3 = Z0().v3();
        androidx.lifecycle.m viewLifecycleOwner9 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataV3, viewLifecycleOwner9, new Ka.l() { // from class: S9.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.l1(this.a, (List) obj);
            }
        });
        LiveData<PhotoItem> liveDataV2 = Z0().V2();
        androidx.lifecycle.m viewLifecycleOwner10 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataV2, viewLifecycleOwner10, new Ka.l() { // from class: S9.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.m1(this.a, (PhotoItem) obj);
            }
        });
        LiveData liveDataJ = C1960z0.j(Z0().Y2(), Z0().g3());
        androidx.lifecycle.m viewLifecycleOwner11 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ, viewLifecycleOwner11, new Ka.l() { // from class: S9.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.n1(this.a, (p079za.q) obj);
            }
        });
        LiveData<Integer> liveDataN2 = Z0().N2();
        androidx.lifecycle.m viewLifecycleOwner12 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN2, viewLifecycleOwner12, new Ka.l() { // from class: S9.I0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.o1(this.a, ((Integer) obj).intValue());
            }
        });
        LiveData<Exception> liveDataO2 = Z0().O2();
        androidx.lifecycle.m viewLifecycleOwner13 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataO2, viewLifecycleOwner13, new Ka.l() { // from class: S9.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.p1(this.a, (Exception) obj);
            }
        });
        LiveData<p058ta.d> liveDataK3 = Z0().k3();
        androidx.lifecycle.m viewLifecycleOwner14 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK3, viewLifecycleOwner14, new Ka.l() { // from class: S9.K0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.q1(this.a, (p058ta.d) obj);
            }
        });
        LiveData<Exception> liveDataL3 = Z0().l3();
        androidx.lifecycle.m viewLifecycleOwner15 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner15, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataL3, viewLifecycleOwner15, new Ka.l() { // from class: S9.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.t1(this.a, (Exception) obj);
            }
        });
        LiveData<w> liveDataO3 = Z0().o3();
        androidx.lifecycle.m viewLifecycleOwner16 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner16, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataO3, viewLifecycleOwner16, new Ka.l() { // from class: S9.M0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.w1(this.a, (G7.w) obj);
            }
        });
        LiveData<Exception> liveDataM3 = Z0().m3();
        androidx.lifecycle.m viewLifecycleOwner17 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner17, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataM3, viewLifecycleOwner17, new Ka.l() { // from class: S9.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.x1(this.a, (Exception) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataP2 = Z0().P2();
        androidx.lifecycle.m viewLifecycleOwner18 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner18, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP2, viewLifecycleOwner18, new Ka.l() { // from class: S9.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.A1(this.a, (List) obj);
            }
        });
        LiveData<B8.b> liveDataA = Z0().a();
        androidx.lifecycle.m viewLifecycleOwner19 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner19, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner19, new Ka.l() { // from class: S9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoListFragment.B1(this.a, (B8.b) obj);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            U0().r1((Boolean) Z0().g3().e(), (R0) Z0().Y2().e());
            w7.d dVar = w7.d.a;
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            dVar.o(contextRequireContext, (Boolean) Z0().g3().e(), (R0) Z0().Y2().e());
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        PhotoListFragmentArgs.Companion companion = PhotoListFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        p066w8.d.c(T0(), new ActionCreate[]{companion.a(arguments).getNeedPhotoListRequest() ? C1741h3.a0(Y0(), false, 1, null) : Y0().M()}, u.FULL_SCREEN, null, 4, null);
        if (v7.f.a.T()) {
            PhotoTutorialActivity.Companion companion2 = PhotoTutorialActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            startActivity(companion2.a(contextRequireContext));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        L1((V5) androidx.databinding.f.e(inflater, R.layout.fragment_photo_list, container, false));
        getChildFragmentManager().z1("request_key_ride_shot_auto_link_confirmation_dialog_fragment", getViewLifecycleOwner(), new M() { // from class: S9.u0
            public final void a(String str, Bundle bundle) {
                PhotoListFragment.F1(this.a, str, bundle);
            }
        });
        return S0().o();
    }

    public void onPause() {
        T9.k kVarW0;
        super/*androidx.fragment.app.Fragment*/.onPause();
        if (Z0().V2().e() == null || (kVarW0 = W0()) == null) {
            return;
        }
        kVarW0.W();
    }

    public void onResume() {
        T9.k kVarW0;
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (Z0().V2().e() == null || (kVarW0 = W0()) == null) {
            return;
        }
        kVarW0.X();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: S9.e0
            @Override // Ka.a
            public final Object invoke() {
                return PhotoListFragment.G1(this.a);
            }
        });
        OlcToolbar olcToolbar = S0().D;
        olcToolbar.setOnMenuItemClickListener(this.menuItemClickListener);
        C1346t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new i());
        S0().A.setPhotoListAdapter(V0((R0) Z0().Y2().e()));
        OlcTabLayout photoTabLayout = S0().z;
        C1346t.e(photoTabLayout, "photoTabLayout");
        photoTabLayout.d(new h());
        ImageView photoLayoutChange = S0().x;
        C1346t.e(photoLayoutChange, "photoLayoutChange");
        photoLayoutChange.setOnClickListener(new g());
        AppCompatTextView anchorText = S0().w;
        C1346t.e(anchorText, "anchorText");
        anchorText.setOnClickListener(new X(this.onClickAnchorText));
        S0().B.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: S9.f0
            public final void onRefresh() {
                PhotoListFragment.H1(this.a);
            }
        });
        PhotoItem photoItem = (PhotoItem) Z0().V2().e();
        if (photoItem != null) {
            S0().y.addView(F0(photoItem, true));
        }
    }
}
