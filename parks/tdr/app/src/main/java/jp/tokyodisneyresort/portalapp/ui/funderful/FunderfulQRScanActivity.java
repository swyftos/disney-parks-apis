package jp.tokyodisneyresort.portalapp.ui.funderful;

import G7.f;
import I8.q0;
import Ka.q;
import L8.Y;
import U7.C1936n;
import U7.C1960z0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.h;
import androidx.lifecycle.v;
import dagger.android.DispatchingAndroidInjector;
import java.net.URLEncoder;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p023i9.p;
import p029k9.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p037ma.b;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p066w8.u;
import p070x8.E0;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.C;

/* JADX INFO: compiled from: FunderfulQRScanActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 T2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001UB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0005J-\u0010$\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b$\u0010%R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010O\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;", "LI8/q0;", "Ld7/b;", "Lk9/e;", "<init>", "()V", "Lza/G;", "r5", "u5", "h5", "o5", "i5", "l5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "S4", "Z4", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "V4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lx7/C;", "G", "Lx7/C;", "binding", "Lw8/d;", "H", "Lw8/d;", "W4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/E0;", "I", "Lx8/E0;", "U4", "()Lx8/E0;", "setActionCreator", "(Lx8/E0;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "J", "Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "Y4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;)V", "store", "Lma/a;", "V", "Lza/k;", "X4", "()Lma/a;", "qrCodeDecoder", "LK8/e;", "W", "LK8/e;", "cameraXManager", "X", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FunderfulQRScanActivity extends q0 implements d7.b, e {

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private C binding;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public E0 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public FunderfulQRScanScreenStore store;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k qrCodeDecoder = l.a(new Ka.a() { // from class: i9.a
        @Override // Ka.a
        public final Object invoke() {
            return FunderfulQRScanActivity.g5();
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private K8.e cameraXManager;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FunderfulQRScanActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "TAG_DISPATCH_LICENSE", "Ljava/lang/String;", "KEY_RESULT_QR_CODE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) FunderfulQRScanActivity.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FunderfulQRScanActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p037ma.b.values().length];
            try {
                iArr[p037ma.b.QR_LICENSE_WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p037ma.b.QR_LICENSE_OK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FunderfulQRScanActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p037ma.a X4() {
        return (p037ma.a) this.qrCodeDecoder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G b5(final FunderfulQRScanActivity funderfulQRScanActivity, f qPlatformLicense) {
        C1346t.f(qPlatformLicense, "qPlatformLicense");
        int i = b.a[funderfulQRScanActivity.X4().c(qPlatformLicense.a()).ordinal()];
        if (i == 1 || i == 2) {
            C1936n.f(funderfulQRScanActivity, new androidx.lifecycle.l() { // from class: jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity$onCreate$2$1
                @v(h.a.ON_RESUME)
                public final void onResume() {
                    if (this.a.X4().b() == b.QR_LICENSE_EXPIRED) {
                        this.a.h5();
                    }
                }
            });
        } else {
            funderfulQRScanActivity.o5();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(FunderfulQRScanActivity funderfulQRScanActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            funderfulQRScanActivity.x4(funderfulQRScanActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            funderfulQRScanActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G d5(final FunderfulQRScanActivity funderfulQRScanActivity, final B8.b it) {
        C1346t.f(it, "it");
        Ka.a aVar = new Ka.a() { // from class: i9.o
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.e5(this.a, it);
            }
        };
        Ka.a aVar2 = new Ka.a() { // from class: i9.b
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.f5(it, funderfulQRScanActivity);
            }
        };
        Throwable error = it.getError();
        L l = L.DIALOG;
        String string = funderfulQRScanActivity.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(funderfulQRScanActivity, error, aVar2, aVar, l, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(FunderfulQRScanActivity funderfulQRScanActivity, B8.b bVar) {
        d dVarW4 = funderfulQRScanActivity.W4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarW4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(B8.b bVar, FunderfulQRScanActivity funderfulQRScanActivity) {
        if (C1346t.a(bVar.getErrorTag(), "tag_dispatch_license")) {
            funderfulQRScanActivity.finish();
        } else {
            funderfulQRScanActivity.r5();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p037ma.a g5() {
        return new p037ma.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h5() {
        W4().b(new ActionCreate[]{U4().b()}, u.FULL_SCREEN, "tag_dispatch_license");
    }

    private final void i5() {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: i9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.j5(this.a, (Y.a) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: i9.f
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.k5(this.a);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        yB.h0(supportFragmentManager, "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G j5(FunderfulQRScanActivity funderfulQRScanActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(funderfulQRScanActivity.getString(R.string.label_error_camera_is_unavailable));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.finish();
        return G.a;
    }

    private final void l5() {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: i9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.m5(this.a, (Y.a) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: i9.n
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.n5(this.a);
            }
        });
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G m5(FunderfulQRScanActivity funderfulQRScanActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(funderfulQRScanActivity.getString(R.string.label_funderful_qrcode_decode_error_message));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.r5();
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o5() {
        String string = getString(R.string.label_error);
        C1346t.e(string, "getString(...)");
        String string2 = getString(R.string.label_error_server_error);
        C1346t.e(string2, "getString(...)");
        K.O(this, string, string2, new Ka.a() { // from class: i9.c
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.p5(this.a);
            }
        }, new Ka.a() { // from class: i9.d
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.q5(this.a);
            }
        }, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.h5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(FunderfulQRScanActivity funderfulQRScanActivity) {
        funderfulQRScanActivity.finish();
        return G.a;
    }

    private final void r5() {
        K8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C1346t.w("cameraXManager");
            eVar = null;
        }
        eVar.f(new q() { // from class: i9.g
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return FunderfulQRScanActivity.t5(this.a, (byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, new Ka.l() { // from class: i9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.s5(this.a, (Exception) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(FunderfulQRScanActivity funderfulQRScanActivity, Exception it) {
        C1346t.f(it, "it");
        funderfulQRScanActivity.i5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G t5(FunderfulQRScanActivity funderfulQRScanActivity, byte[] yuvBytes, int i, int i2) {
        C1346t.f(yuvBytes, "yuvBytes");
        p079za.v<Integer, Integer, String> vVarA = funderfulQRScanActivity.X4().a(yuvBytes, i, i2);
        if (vVarA == null) {
            return G.a;
        }
        Integer numA = vVarA.a();
        Integer numB = vVarA.b();
        String strC = vVarA.c();
        funderfulQRScanActivity.u5();
        if (numA != null && numB != null && !Ua.s.i0(strC)) {
            strC = funderfulQRScanActivity.getString(R.string.label_funderful_qrcode_format, numA, numB, strC);
        }
        C1346t.c(strC);
        if (Ua.s.i0(strC)) {
            funderfulQRScanActivity.l5();
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_result_qr_code", URLEncoder.encode(strC, "utf-8"));
            funderfulQRScanActivity.setResult(-1, intent);
            funderfulQRScanActivity.getOnBackPressedDispatcher().l();
        }
        U7.a.k(funderfulQRScanActivity, 250L);
        return G.a;
    }

    private final void u5() {
        K8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C1346t.w("cameraXManager");
            eVar = null;
        }
        eVar.i();
    }

    public final void S4() {
        if (X4().b() != p037ma.b.QR_LICENSE_OK) {
            h5();
        }
        r5();
    }

    public Y T4(Context context, Ka.a<G> aVar) {
        return e.a.c(this, context, aVar);
    }

    public final E0 U4() {
        E0 e0 = this.actionCreator;
        if (e0 != null) {
            return e0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        C c2 = this.binding;
        if (c2 == null) {
            C1346t.w("binding");
            c2 = null;
        }
        ConstraintLayout container = c2.x;
        C1346t.e(container, "container");
        return container;
    }

    public final DispatchingAndroidInjector<Object> V4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final d W4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final FunderfulQRScanScreenStore Y4() {
        FunderfulQRScanScreenStore funderfulQRScanScreenStore = this.store;
        if (funderfulQRScanScreenStore != null) {
            return funderfulQRScanScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z4() {
        T4(this, new Ka.a() { // from class: i9.l
            @Override // Ka.a
            public final Object invoke() {
                return FunderfulQRScanActivity.a5(this.a);
            }
        }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    public dagger.android.a<Object> f() {
        return V4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n.e.b.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        C cG = androidx.databinding.f.g(this, R.layout.activity_funderful_qr_scan);
        this.binding = cG;
        C c2 = null;
        if (cG == null) {
            C1346t.w("binding");
            cG = null;
        }
        OlcToolbar toolbar = cG.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        C1960z0.z(Y4().C(), this, new Ka.l() { // from class: i9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.b5(this.a, (f) obj);
            }
        });
        C1960z0.z(Y4().f(), this, new Ka.l() { // from class: i9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.c5(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(Y4().a(), this, new Ka.l() { // from class: i9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FunderfulQRScanActivity.d5(this.a, (B8.b) obj);
            }
        });
        C c3 = this.binding;
        if (c3 == null) {
            C1346t.w("binding");
        } else {
            c2 = c3;
        }
        PreviewView cameraCapturePreviewView = c2.w;
        C1346t.e(cameraCapturePreviewView, "cameraCapturePreviewView");
        this.cameraXManager = new K8.e(this, this, cameraCapturePreviewView);
        X2().w1("FunderfulMembersCardScan");
        w7.d.a.k(this, w7.b.X);
        n.e.b.c(this);
    }

    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C1346t.f(permissions2, "permissions");
        C1346t.f(grantResults, "grantResults");
        super/*androidx.fragment.app.u*/.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        p.b(this, requestCode, grantResults);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        p.a(this);
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
