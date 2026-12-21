package jp.tokyodisneyresort.portalapp.ui.funderful;

import D7.GetQPlatformLicenseResponse;
import H8.p0;
import K8.Z;
import Ka.q;
import Ua.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.v;
import dagger.android.DispatchingAndroidInjector;
import java.net.URLEncoder;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p102h9.p;
import p128j9.e;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p156la.b;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.C;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p296w8.I0;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5733n;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: FunderfulQRScanActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 T2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001UB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0005J-\u0010$\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b$\u0010%R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010O\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;", "LH8/p0;", "LZ6/b;", "Lj9/e;", "<init>", "()V", "Lza/G;", "p5", "s5", "f5", "m5", "g5", "j5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Q4", "X4", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "T4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lt7/C;", "F", "Lt7/C;", "binding", "Lv8/d;", "G", "Lv8/d;", "U4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/I0;", "H", "Lw8/I0;", "S4", "()Lw8/I0;", "setActionCreator", "(Lw8/I0;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "W4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;)V", "store", "Lla/a;", "J", "Lza/k;", "V4", "()Lla/a;", "qrCodeDecoder", "LJ8/e;", "V", "LJ8/e;", "cameraXManager", "W", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FunderfulQRScanActivity extends p0 implements Z6.b, e {

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private C binding;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public I0 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public FunderfulQRScanScreenStore store;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k qrCodeDecoder = l.a(new Ka.a() { // from class: h9.a
        @Override // Ka.a
        public final Object invoke() {
            return FunderfulQRScanActivity.e5();
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private J8.e cameraXManager;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FunderfulQRScanActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "TAG_DISPATCH_LICENSE", "Ljava/lang/String;", "KEY_RESULT_QR_CODE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context) {
            C4448t.f(context, "context");
            return new Intent(context, (Class<?>) FunderfulQRScanActivity.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FunderfulQRScanActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44247a;

        static {
            int[] iArr = new int[p156la.b.values().length];
            try {
                iArr[p156la.b.QR_LICENSE_WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p156la.b.QR_LICENSE_OK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44247a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FunderfulQRScanActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p156la.a V4() {
        return (p156la.a) this.qrCodeDecoder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(final FunderfulQRScanActivity funderfulQRScanActivity, GetQPlatformLicenseResponse qPlatformLicense) {
        C4448t.f(qPlatformLicense, "qPlatformLicense");
        int i10 = b.f44247a[funderfulQRScanActivity.V4().c(qPlatformLicense.getLicense()).ordinal()];
        if (i10 == 1 || i10 == 2) {
            C5733n.f(funderfulQRScanActivity, new InterfaceC2339l() { // from class: jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity$onCreate$2$1
                @v(AbstractC2335h.a.ON_RESUME)
                public final void onResume() {
                    if (this.f44249a.V4().b() == b.QR_LICENSE_EXPIRED) {
                        this.f44249a.f5();
                    }
                }
            });
        } else {
            funderfulQRScanActivity.m5();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(FunderfulQRScanActivity funderfulQRScanActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        p283v8.v displayType = requestStatus.getDisplayType();
        p283v8.v vVar = p283v8.v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            funderfulQRScanActivity.v4(funderfulQRScanActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            funderfulQRScanActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(final FunderfulQRScanActivity funderfulQRScanActivity, final A8.b it) {
        C4448t.f(it, "it");
        Ka.a aVar = new Ka.a() { // from class: h9.o
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.c5(this.f34128a, it);
            }
        };
        Ka.a aVar2 = new Ka.a() { // from class: h9.b
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.d5(it, funderfulQRScanActivity);
            }
        };
        Throwable error = it.getError();
        N n10 = N.DIALOG;
        String string = funderfulQRScanActivity.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(funderfulQRScanActivity, error, aVar2, aVar, n10, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(FunderfulQRScanActivity funderfulQRScanActivity, A8.b bVar) {
        d dVarU4 = funderfulQRScanActivity.U4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarU4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(A8.b bVar, FunderfulQRScanActivity funderfulQRScanActivity) {
        if (C4448t.a(bVar.getErrorTag(), "tag_dispatch_license")) {
            funderfulQRScanActivity.finish();
        } else {
            funderfulQRScanActivity.p5();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p156la.a e5() {
        return new p156la.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f5() {
        U4().b(new ActionCreate[]{S4().b()}, p283v8.v.FULL_SCREEN, "tag_dispatch_license");
    }

    private final void g5() {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: h9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.h5(this.f34118a, (Z.a) obj);
            }
        });
        zB.f0(new Ka.a() { // from class: h9.f
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.i5(this.f34119a);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        zB.h0(supportFragmentManager, "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(FunderfulQRScanActivity funderfulQRScanActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(funderfulQRScanActivity.getString(R$string.label_error_camera_is_unavailable));
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.finish();
        return G.f62060a;
    }

    private final void j5() {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: h9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.k5(this.f34126a, (Z.a) obj);
            }
        });
        zB.f0(new Ka.a() { // from class: h9.n
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.l5(this.f34127a);
            }
        });
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(FunderfulQRScanActivity funderfulQRScanActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(funderfulQRScanActivity.getString(R$string.label_funderful_qrcode_decode_error_message));
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.p5();
        return G.f62060a;
    }

    private final void m5() {
        String string = getString(R$string.label_error);
        C4448t.e(string, "getString(...)");
        String string2 = getString(R$string.label_error_server_error);
        C4448t.e(string2, "getString(...)");
        M.O(this, string, string2, new Ka.a() { // from class: h9.c
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.n5(this.f34116a);
            }
        }, new Ka.a() { // from class: h9.d
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.o5(this.f34117a);
            }
        }, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.f5();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.finish();
        return G.f62060a;
    }

    private final void p5() {
        J8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C4448t.w("cameraXManager");
            eVar = null;
        }
        eVar.f(new q() { // from class: h9.g
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return FunderfulQRScanActivity.r5(this.f34120a, (byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, new Ka.l() { // from class: h9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.q5(this.f34121a, (Exception) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(FunderfulQRScanActivity funderfulQRScanActivity, Exception it) {
        C4448t.f(it, "it");
        funderfulQRScanActivity.g5();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(FunderfulQRScanActivity funderfulQRScanActivity, byte[] yuvBytes, int i10, int i11) {
        C4448t.f(yuvBytes, "yuvBytes");
        p337za.v<Integer, Integer, String> vVarA = funderfulQRScanActivity.V4().a(yuvBytes, i10, i11);
        if (vVarA == null) {
            return G.f62060a;
        }
        Integer numA = vVarA.a();
        Integer numB = vVarA.b();
        String strC = vVarA.c();
        funderfulQRScanActivity.s5();
        if (numA != null && numB != null && !s.i0(strC)) {
            strC = funderfulQRScanActivity.getString(R$string.label_funderful_qrcode_format, numA, numB, strC);
        }
        C4448t.c(strC);
        if (s.i0(strC)) {
            funderfulQRScanActivity.j5();
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_result_qr_code", URLEncoder.encode(strC, "utf-8"));
            funderfulQRScanActivity.setResult(-1, intent);
            funderfulQRScanActivity.getOnBackPressedDispatcher().l();
        }
        C5707a.k(funderfulQRScanActivity, 250L);
        return G.f62060a;
    }

    private final void s5() {
        J8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C4448t.w("cameraXManager");
            eVar = null;
        }
        eVar.i();
    }

    public final void Q4() {
        if (V4().b() != p156la.b.QR_LICENSE_OK) {
            f5();
        }
        p5();
    }

    public Z R4(Context context, Ka.a<G> aVar) {
        return e.a.c(this, context, aVar);
    }

    public final I0 S4() {
        I0 i10 = this.actionCreator;
        if (i10 != null) {
            return i10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> T4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        C c10 = this.binding;
        if (c10 == null) {
            C4448t.w("binding");
            c10 = null;
        }
        ConstraintLayout container = c10.f51962x;
        C4448t.e(container, "container");
        return container;
    }

    public final d U4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final FunderfulQRScanScreenStore W4() {
        FunderfulQRScanScreenStore funderfulQRScanScreenStore = this.store;
        if (funderfulQRScanScreenStore != null) {
            return funderfulQRScanScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public final void X4() {
        R4(this, new Ka.a() { // from class: h9.l
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.Y4(this.f34125a);
            }
        }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return T4();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n.e.f51692b.a(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        C c10 = (C) f.g(this, R$layout.activity_funderful_qr_scan);
        this.binding = c10;
        if (c10 == null) {
            C4448t.w("binding");
            c10 = null;
        }
        OlcToolbar toolbar = c10.f51960A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        A0.z(W4().C(), this, new Ka.l() { // from class: h9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.Z4(this.f34122a, (GetQPlatformLicenseResponse) obj);
            }
        });
        A0.z(W4().f(), this, new Ka.l() { // from class: h9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.a5(this.f34123a, (RequestStatus) obj);
            }
        });
        A0.z(W4().a(), this, new Ka.l() { // from class: h9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.b5(this.f34124a, (A8.b) obj);
            }
        });
        C c11 = this.binding;
        if (c11 == null) {
            C4448t.w("binding");
            c11 = null;
        }
        PreviewView cameraCapturePreviewView = c11.f51961w;
        C4448t.e(cameraCapturePreviewView, "cameraCapturePreviewView");
        this.cameraXManager = new J8.e(this, this, cameraCapturePreviewView);
        U.x1(W2(), "FunderfulMembersCardScan", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.BUY_FUNDAFUL_MEMBERS_CARD_SCAN);
        n.e.f51692b.c(this);
    }

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C4448t.f(permissions2, "permissions");
        C4448t.f(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        p.b(this, requestCode, grantResults);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        p.a(this);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }
}
