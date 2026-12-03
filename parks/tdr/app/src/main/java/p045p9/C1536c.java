package p045p9;

import J6.b;
import Ka.l;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.camera.view.PreviewView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.u;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p043oa.j;
import p046pa.h;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.H0;
import p079za.G;
import x7.D4;

/* JADX INFO: renamed from: p9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BarcodeScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lp9/c;", "Loa/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lx7/D4;", "h", "Lx7/D4;", "binding", "Lw8/d;", "i", "Lw8/d;", "j0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/H0;", "j", "Lx8/H0;", "m0", "()Lx8/H0;", "setSharedActionCreator", "(Lx8/H0;)V", "sharedActionCreator", "Lpa/h;", "k", "Lpa/h;", "i0", "()Lpa/h;", "analyzer", "Lkotlin/Function0;", "Lza/G;", "l", "LKa/a;", "L", "()LKa/a;", "onPermissionCancelListener", "Landroidx/camera/view/PreviewView;", "M", "()Landroidx/camera/view/PreviewView;", "previewView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1536c extends j {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private D4 binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @o7.a
    public H0 sharedActionCreator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final h analyzer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Ka.a<G> onPermissionCancelListener;

    /* JADX INFO: renamed from: p9.c$a */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            u activity = C1536c.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    public C1536c() {
        b bVarA = new b.a().b(1, new int[]{32, 64, 512, 1024}).a();
        C1346t.e(bVarA, "build(...)");
        this.analyzer = new h(bVarA, new l() { // from class: p9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1536c.h0(this.a, (String) obj);
            }
        }, null, null, 12, null);
        this.onPermissionCancelListener = new Ka.a() { // from class: p9.b
            @Override // Ka.a
            public final Object invoke() {
                return C1536c.n0(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(C1536c c1536c, String barcodeValue) {
        C1346t.f(barcodeValue, "barcodeValue");
        c1536c.d0();
        d.c(c1536c.j0(), new ActionCreate[]{c1536c.m0().a(barcodeValue)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(C1536c c1536c) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        u activity = c1536c.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.a;
    }

    @Override // p043oa.j
    public Ka.a<G> L() {
        return this.onPermissionCancelListener;
    }

    @Override // p043oa.j
    public PreviewView M() {
        D4 d4 = this.binding;
        if (d4 == null) {
            C1346t.w("binding");
            d4 = null;
        }
        PreviewView cameraPreview = d4.w;
        C1346t.e(cameraPreview, "cameraPreview");
        return cameraPreview;
    }

    @Override // p043oa.j
    /* JADX INFO: renamed from: i0, reason: from getter and merged with bridge method [inline-methods] */
    public h J() {
        return this.analyzer;
    }

    public final d j0() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final H0 m0() {
        H0 h0 = this.sharedActionCreator;
        if (h0 != null) {
            return h0;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        D4 d4D = D4.D(inflater);
        this.binding = d4D;
        ViewDataBinding viewDataBinding = null;
        if (d4D == null) {
            C1346t.w("binding");
            d4D = null;
        }
        OlcToolbar toolbar = d4D.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 == null) {
            C1346t.w("binding");
        } else {
            viewDataBinding = viewDataBinding2;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }
}
