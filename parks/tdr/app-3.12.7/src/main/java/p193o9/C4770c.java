package p193o9;

import F6.b;
import Ka.l;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.ActivityC2321u;
import androidx.view.OnBackPressedDispatcher;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p181na.j;
import p194oa.h;
import p256t7.B4;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.L0;
import p337za.G;

/* JADX INFO: renamed from: o9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BarcodeScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lo9/c;", "Lna/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lt7/B4;", "h", "Lt7/B4;", "binding", "Lv8/d;", "i", "Lv8/d;", "l0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/L0;", "j", "Lw8/L0;", "m0", "()Lw8/L0;", "setSharedActionCreator", "(Lw8/L0;)V", "sharedActionCreator", "Loa/h;", "k", "Loa/h;", "i0", "()Loa/h;", "analyzer", "Lkotlin/Function0;", "Lza/G;", "l", "LKa/a;", "J", "()LKa/a;", "onPermissionCancelListener", "Landroidx/camera/view/PreviewView;", "K", "()Landroidx/camera/view/PreviewView;", "previewView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4770c extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private B4 binding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public L0 sharedActionCreator;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final h analyzer;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onPermissionCancelListener;

    /* JADX INFO: renamed from: o9.c$a */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            ActivityC2321u activity = C4770c.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    public C4770c() {
        b bVarA = new b.a().b(1, 32, 64, 512, 1024).a();
        C4448t.e(bVarA, "build(...)");
        this.analyzer = new h(bVarA, new l() { // from class: o9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C4770c.h0(this.f49562a, (String) obj);
            }
        }, null, null, 12, null);
        this.onPermissionCancelListener = new Ka.a() { // from class: o9.b
            @Override // Ka.a
            public final Object invoke() {
                return C4770c.n0(this.f49563a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(C4770c c4770c, String barcodeValue) {
        C4448t.f(barcodeValue, "barcodeValue");
        c4770c.d0();
        d.c(c4770c.l0(), new ActionCreate[]{c4770c.m0().a(barcodeValue)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(C4770c c4770c) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ActivityC2321u activity = c4770c.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        return G.f62060a;
    }

    @Override // p181na.j
    public Ka.a<G> J() {
        return this.onPermissionCancelListener;
    }

    @Override // p181na.j
    public PreviewView K() {
        B4 b10 = this.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        PreviewView cameraPreview = b10.f51948w;
        C4448t.e(cameraPreview, "cameraPreview");
        return cameraPreview;
    }

    @Override // p181na.j
    /* JADX INFO: renamed from: i0, reason: from getter and merged with bridge method [inline-methods] */
    public h H() {
        return this.analyzer;
    }

    public final d l0() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final L0 m0() {
        L0 l10 = this.sharedActionCreator;
        if (l10 != null) {
            return l10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        B4 b4D = B4.D(inflater);
        this.binding = b4D;
        B4 b10 = null;
        if (b4D == null) {
            C4448t.w("binding");
            b4D = null;
        }
        OlcToolbar toolbar = b4D.f51951z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        B4 b11 = this.binding;
        if (b11 == null) {
            C4448t.w("binding");
        } else {
            b10 = b11;
        }
        View viewO = b10.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }
}
