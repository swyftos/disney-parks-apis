package jp.tokyodisneyresort.portalapp.ui.qr;

import D8.User;
import I8.q0;
import Ka.a;
import L8.I;
import L8.Y;
import O7.I0;
import O7.N;
import U7.C1936n;
import U7.C1940p;
import U7.C1946s;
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
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.exceptions.TicketInfoNotFoundException;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.e;
import p029k9.u;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p037ma.b;
import p058ta.f;
import p058ta.n;
import p061ua.UseDateSelectTicketInfo;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.q;
import p070x8.G3;
import p070x8.o4;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.v;
import p8.s;

/* JADX INFO: compiled from: TicketQRScanActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¦\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J#\u0010 \u001a\u00020\u00062\n\u0010\u001f\u001a\u00060\u001dj\u0002`\u001e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b+\u0010,J1\u00100\u001a\u00020\u00062\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b2\u0010,J1\u00103\u001a\u00020\u00062\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b3\u00101J\u0019\u00106\u001a\u0004\u0018\u00010\u00152\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0014¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0007¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0007¢\u0006\u0004\b@\u0010\u0005J-\u0010G\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00150C2\u0006\u0010F\u001a\u00020EH\u0017¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0006H\u0014¢\u0006\u0004\bI\u0010\u0005J\u0011\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bK\u0010LJ)\u0010P\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\u0006\u0010M\u001a\u00020A2\b\u0010O\u001a\u0004\u0018\u00010NH\u0014¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0006H\u0014¢\u0006\u0004\bR\u0010\u0005R\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010U\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010U\u001a\u0004\bj\u0010kR\u001d\u0010q\u001a\u0004\u0018\u00010m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010U\u001a\u0004\bo\u0010pR\u001d\u0010v\u001a\u0004\u0018\u00010r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010U\u001a\u0004\bt\u0010uR\"\u0010~\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u0086\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u008e\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u0096\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R8\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u0012\u0005\b\u009f\u0001\u0010\u0005\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010¤\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001¨\u0006§\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity;", "LI8/q0;", "Lk9/e;", "Lk9/u;", "<init>", "()V", "Lza/G;", "r6", "u6", "o5", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "C6", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Lp8/s;", "ticketValidateResult", "S5", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Lp8/s;)V", "U5", "Ljava/util/Date;", "useDate", "", "encryptTicketNo", "m5", "(Ljava/util/Date;Ljava/lang/String;)V", "message", "l6", "(Ljava/lang/String;)V", "i6", "Ljava/lang/Exception;", "Lkotlin/Exception;", "actionsError", "Z5", "(Ljava/lang/Exception;Ljava/lang/String;)V", "o6", "c6", "f6", "W5", "LO7/b;", "u5", "()LO7/b;", "Lkotlin/Function0;", "action", "y6", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LKa/a;)V", "Lkotlin/Function1;", "onClick", "onCancel", "p6", "(LKa/l;LKa/a;)V", "v6", "m6", "", "throwable", "v5", "(Ljava/lang/Throwable;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "finish", "k", "l5", "E5", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onStop", "Landroid/view/View;", "V2", "()Landroid/view/View;", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onRestart", "Lma/a;", "F", "Lza/k;", "t5", "()Lma/a;", "qrCodeDecoder", "Landroidx/constraintlayout/widget/ConstraintLayout;", "G", "s5", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "H", "z5", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroidx/camera/view/PreviewView;", "I", "r5", "()Landroidx/camera/view/PreviewView;", "cameraCapturePreviewView", "Lta/f;", "J", "w5", "()Lta/f;", "scanType", "LO7/N;", "V", "x5", "()LO7/N;", "selectedPark", "Lta/n;", "W", "A5", "()Lta/n;", "transitionType", "Lx8/G3;", "X", "Lx8/G3;", "p5", "()Lx8/G3;", "setActionCreator", "(Lx8/G3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "Y", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "y5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;)V", "sharedStore", "Lw8/d;", "Z", "Lw8/d;", "q5", "()Lw8/d;", "setAsyncDispatcher", "(Lw8/d;)V", "asyncDispatcher", "Lx8/o4;", "i0", "Lx8/o4;", "B5", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Lw8/q;", "LD8/O;", "j0", "Lw8/q;", "C5", "()Lw8/q;", "setUserAsyncDispatcher", "(Lw8/q;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "LK8/e;", "k0", "LK8/e;", "cameraXManager", "l0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketQRScanActivity extends q0 implements e, u {

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k qrCodeDecoder = l.a(new a() { // from class: la.G
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.R5();
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k container = C1287j.d(this, R.id.container);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k toolbar = C1287j.d(this, R.id.toolbar);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k cameraCapturePreviewView = C1287j.d(this, R.id.camera_capture_preview_view);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k scanType = l.a(new a() { // from class: la.H
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.T5(this.a);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k selectedPark = l.a(new a() { // from class: la.b
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.V5(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k transitionType = l.a(new a() { // from class: la.c
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.B6(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @o7.a
    public G3 actionCreator;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @o7.a
    public TicketQRScanScreenStore sharedStore;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @o7.a
    public d asyncDispatcher;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    @o7.a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @o7.a
    public q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private K8.e cameraXManager;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketQRScanActivity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lta/f;", "scanType", "LO7/N;", "selectedPark", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lta/f;LO7/N;Lta/n;)Landroid/content/Intent;", "", "REQUEST_USE_DATE_SELECT", "I", "", "TAG_DISPATCH_LICENSE", "Ljava/lang/String;", "KEY_SELECTED_USE_DATE", "KEY_SCANNED_TICKET_NO", "KEY_SCAN_TYPE", "KEY_SELECTED_PARK", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, f fVar, N n, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                n = null;
            }
            return companion.a(context, fVar, n, nVar);
        }

        public final Intent a(Context context, f scanType, N selectedPark, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(scanType, "scanType");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) TicketQRScanActivity.class);
            intent.putExtra("key_scan_type", scanType);
            if (selectedPark != null) {
                intent.putExtra("key_selected_park", (Serializable) selectedPark);
            }
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TicketQRScanActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.TPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.FASTPASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f.PREMIER_ACCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[f.PRIORITY_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[f.MOBILE_ORDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[f.MOBILE_ORDER_PARK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[f.TICKET_LINK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
            int[] iArr2 = new int[p037ma.b.values().length];
            try {
                iArr2[p037ma.b.QR_LICENSE_WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[p037ma.b.QR_LICENSE_OK.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            b = iArr2;
            int[] iArr3 = new int[s.values().length];
            try {
                iArr3[s.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[s.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[s.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[s.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[s.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[s.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TicketQRScanActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final n A5() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A6(TicketQRScanActivity ticketQRScanActivity) {
        I loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        ticketQRScanActivity.E0(null);
        d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().h()}, null, null, 6, null);
        ticketQRScanActivity.r6();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n B6(TicketQRScanActivity ticketQRScanActivity) {
        Serializable serializableExtra = ticketQRScanActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    private final void C6(TicketInfoV7 ticketInfo) {
        d.c(q5(), new ActionCreate[]{p5().q(ticketInfo, x5(), w5())}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(TicketQRScanActivity ticketQRScanActivity, v vVar) {
        C1346t.f(vVar, "<destruct>");
        Date date = (Date) vVar.a();
        String str = (String) vVar.b();
        Exception exc = (Exception) vVar.c();
        if (exc != null) {
            I loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
            if (loadingDialogFragment != null) {
                loadingDialogFragment.P(true);
            }
            ticketQRScanActivity.E0(null);
            ticketQRScanActivity.Z5(exc, str);
        } else {
            ticketQRScanActivity.m5(date, str);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H5(TicketQRScanActivity ticketQRScanActivity, Exception exc) {
        String strFn;
        if (exc != null) {
            ticketQRScanActivity.o();
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) ticketQRScanActivity.y5().Q().e();
            if (ticketInfoV7 != null && (strFn = ticketInfoV7.fn()) != null) {
                ticketQRScanActivity.Z5(exc, strFn);
            }
        } else {
            v vVar = (v) ticketQRScanActivity.y5().P().e();
            if (vVar != null) {
                ticketQRScanActivity.m5((Date) vVar.a(), (String) vVar.b());
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5(TicketQRScanActivity ticketQRScanActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        p066w8.s progress = requestStatus.getProgress();
        if (requestStatus.getDisplayType() == p066w8.u.FULL_SCREEN && progress == p066w8.s.REQUESTING) {
            ticketQRScanActivity.x4(ticketQRScanActivity);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G J5(final TicketQRScanActivity ticketQRScanActivity, final B8.b it) {
        C1346t.f(it, "it");
        d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().h()}, null, null, 6, null);
        I loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        ticketQRScanActivity.E0(null);
        String strV5 = ticketQRScanActivity.v5(it.getError());
        if (strV5 != null) {
            ticketQRScanActivity.l6(strV5);
        } else if (it.getError() instanceof TicketInfoNotFoundException) {
            ticketQRScanActivity.o6();
        } else {
            a aVar = new a() { // from class: la.p
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.K5(this.a, it);
                }
            };
            a aVar2 = new a() { // from class: la.q
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.L5(it, ticketQRScanActivity);
                }
            };
            Throwable error = it.getError();
            L l = L.DIALOG;
            String string = ticketQRScanActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(ticketQRScanActivity, error, aVar2, aVar, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5(TicketQRScanActivity ticketQRScanActivity, B8.b bVar) {
        d dVarQ5 = ticketQRScanActivity.q5();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarQ5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L5(B8.b bVar, TicketQRScanActivity ticketQRScanActivity) {
        if (C1346t.a(bVar.getErrorTag(), "tag_dispatch_license")) {
            ticketQRScanActivity.finish();
        } else {
            ticketQRScanActivity.r6();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G M5(final TicketQRScanActivity ticketQRScanActivity, G7.f qPlatformLicense) {
        C1346t.f(qPlatformLicense, "qPlatformLicense");
        I loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        ticketQRScanActivity.E0(null);
        int i = b.b[ticketQRScanActivity.t5().c(qPlatformLicense.a()).ordinal()];
        if (i == 1 || i == 2) {
            C1936n.f(ticketQRScanActivity, new androidx.lifecycle.l() { // from class: jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity$onCreate$2$1
                @androidx.lifecycle.v(h.a.ON_RESUME)
                public final void onResume() {
                    if (this.a.t5().b() == b.QR_LICENSE_EXPIRED) {
                        this.a.o5();
                    }
                }
            });
        } else {
            ticketQRScanActivity.f6();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G N5(final TicketQRScanActivity ticketQRScanActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        final TicketInfoV7 ticketInfoV7 = (TicketInfoV7) qVar.a();
        s sVar = (s) qVar.b();
        if (!Ua.s.i0(ticketInfoV7.fn())) {
            switch (b.c[sVar.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    ticketQRScanActivity.y6(ticketInfoV7, new a() { // from class: la.g
                        @Override // Ka.a
                        public final Object invoke() {
                            return TicketQRScanActivity.O5(this.a, ticketInfoV7);
                        }
                    });
                    break;
                case 3:
                case 4:
                case 5:
                    ticketQRScanActivity.S5(ticketInfoV7, sVar);
                    break;
                case 6:
                    I loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
                    if (loadingDialogFragment != null) {
                        loadingDialogFragment.P(true);
                    }
                    ticketQRScanActivity.E0(null);
                    ticketQRScanActivity.U5(ticketInfoV7);
                    d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().h()}, null, null, 6, null);
                    break;
                default:
                    I loadingDialogFragment2 = ticketQRScanActivity.getLoadingDialogFragment();
                    if (loadingDialogFragment2 != null) {
                        loadingDialogFragment2.P(true);
                    }
                    ticketQRScanActivity.E0(null);
                    d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().h()}, null, null, 6, null);
                    K.G(ticketQRScanActivity, null, sVar.b(ticketQRScanActivity), new a() { // from class: la.h
                        @Override // Ka.a
                        public final Object invoke() {
                            return TicketQRScanActivity.Q5(this.a);
                        }
                    });
                    break;
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O5(final TicketQRScanActivity ticketQRScanActivity, final TicketInfoV7 ticketInfoV7) {
        ticketQRScanActivity.v6(ticketInfoV7, new a() { // from class: la.v
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.P5(this.a, ticketInfoV7);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P5(TicketQRScanActivity ticketQRScanActivity, TicketInfoV7 ticketInfoV7) {
        ticketQRScanActivity.C6(ticketInfoV7);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q5(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.r6();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p037ma.a R5() {
        return new p037ma.a();
    }

    private final void S5(TicketInfoV7 ticketInfo, s ticketValidateResult) {
        d.c(q5(), new ActionCreate[]{p5().o(w5(), ticketInfo), p5().n(ticketInfo, ticketValidateResult, w5())}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final f T5(TicketQRScanActivity ticketQRScanActivity) {
        Serializable serializableExtra = ticketQRScanActivity.getIntent().getSerializableExtra("key_scan_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.ScanType");
        return (f) serializableExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U5(TicketInfoV7 ticketInfo) {
        startActivityForResult(UseDateSelectActivity.Companion.b(UseDateSelectActivity.INSTANCE, this, C1321q.e(ticketInfo.fn()), I0.d, new UseDateSelectTicketInfo(ticketInfo), false, 16, null), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final N V5(TicketQRScanActivity ticketQRScanActivity) {
        N serializableExtra = ticketQRScanActivity.getIntent().getSerializableExtra("key_selected_park");
        if (serializableExtra instanceof N) {
            return serializableExtra;
        }
        return null;
    }

    private final void W5() {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: la.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.X5(this.a, (Y.a) obj);
            }
        });
        yB.g0(new a() { // from class: la.o
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.Y5(this.a);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        yB.h0(supportFragmentManager, "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X5(TicketQRScanActivity ticketQRScanActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R.string.label_error_camera_is_unavailable));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y5(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.finish();
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z5(Exception actionsError, final String encryptTicketNo) {
        String string = getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.O(this, string, C1946s.h(actionsError, this, true, null, 4, null), new a() { // from class: la.i
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.a6(this.a, encryptTicketNo);
            }
        }, new a() { // from class: la.j
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.b6(this.a);
            }
        }, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a6(TicketQRScanActivity ticketQRScanActivity, String str) {
        d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().j(str)}, p066w8.u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b6(TicketQRScanActivity ticketQRScanActivity) {
        v vVar = (v) ticketQRScanActivity.y5().P().e();
        if (vVar != null) {
            ticketQRScanActivity.m5((Date) vVar.a(), (String) vVar.b());
        }
        return G.a;
    }

    private final void c6(final String message) {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: la.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.d6(message, (Y.a) obj);
            }
        });
        yB.g0(new a() { // from class: la.s
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.e6(this.a);
            }
        });
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d6(String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.r6();
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f6() {
        String string = getString(R.string.label_error);
        C1346t.e(string, "getString(...)");
        String string2 = getString(R.string.label_error_server_error);
        C1346t.e(string2, "getString(...)");
        K.O(this, string, string2, new a() { // from class: la.e
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.g6(this.a);
            }
        }, new a() { // from class: la.f
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.h6(this.a);
            }
        }, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.o5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.finish();
        return G.a;
    }

    private final void i6() {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: la.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.j6(this.a, (Y.a) obj);
            }
        });
        yB.f0(new a() { // from class: la.m
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.k6(this.a);
            }
        });
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G j6(TicketQRScanActivity ticketQRScanActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R.string.label_error_no_sqrc_code));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.r6();
        return G.a;
    }

    private final void l6(String message) {
        c6(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void m5(Date useDate, String encryptTicketNo) {
        X2().G1(I0.d, w5());
        v7.f.a.D1(true);
        Intent intent = new Intent();
        if (b.a[w5().ordinal()] == 8) {
            intent.putExtra("key_result_selected_use_date", C1940p.m(useDate, this));
            intent.putStringArrayListExtra("key_result_selected_ticket_nos", C1321q.g(encryptTicketNo));
        } else {
            intent.putExtra("key_selected_use_date", useDate);
            intent.putExtra("key_scanned_ticket_no", encryptTicketNo);
        }
        setResult(-1, intent);
        getOnBackPressedDispatcher().l();
    }

    private final void m6(Ka.l<? super String, G> onClick, a<G> onCancel) {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: la.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.n6(this.a, (Y.a) obj);
            }
        });
        yB.o(onClick);
        yB.f0(onCancel);
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G n6(TicketQRScanActivity ticketQRScanActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R.string.label_ticket_disposal_alert));
        build.c(true);
        build.j(true);
        String string = ticketQRScanActivity.getString(R.string.label_dialog_button_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        Y.INSTANCE.f(ticketQRScanActivity);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o5() {
        q5().b(new ActionCreate[]{p5().i()}, p066w8.u.FULL_SCREEN, "tag_dispatch_license");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o6() {
        String string = getString(R.string.label_error_server_error);
        C1346t.e(string, "getString(...)");
        c6(string);
    }

    private final void p6(Ka.l<? super String, G> onClick, a<G> onCancel) {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: la.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.q6(this.a, (Y.a) obj);
            }
        });
        yB.o(onClick);
        yB.f0(onCancel);
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G q6(TicketQRScanActivity ticketQRScanActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R.string.label_ticket_relink_confirm));
        build.c(true);
        build.j(true);
        String string = ticketQRScanActivity.getString(R.string.label_dialog_button_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        Y.INSTANCE.f(ticketQRScanActivity);
        return G.a;
    }

    private final PreviewView r5() {
        return (PreviewView) this.cameraCapturePreviewView.getValue();
    }

    private final void r6() {
        K8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C1346t.w("cameraXManager");
            eVar = null;
        }
        eVar.f(new Ka.q() { // from class: la.a
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TicketQRScanActivity.s6(this.a, (byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, new Ka.l() { // from class: la.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.t6(this.a, (Exception) obj);
            }
        });
    }

    private final ConstraintLayout s5() {
        return (ConstraintLayout) this.container.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G s6(TicketQRScanActivity ticketQRScanActivity, byte[] yuvBytes, int i, int i2) {
        C1346t.f(yuvBytes, "yuvBytes");
        v<Integer, Integer, String> vVarA = ticketQRScanActivity.t5().a(yuvBytes, i, i2);
        if (vVarA == null) {
            return G.a;
        }
        Integer numA = vVarA.a();
        Integer numB = vVarA.b();
        String strC = vVarA.c();
        ticketQRScanActivity.u6();
        if (numA == null || numB == null) {
            ticketQRScanActivity.i6();
        } else {
            d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().p(ticketQRScanActivity.u5(), numA.intValue(), numB.intValue(), strC)}, p066w8.u.FULL_SCREEN, null, 4, null);
        }
        U7.a.k(ticketQRScanActivity, 250L);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p037ma.a t5() {
        return (p037ma.a) this.qrCodeDecoder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t6(TicketQRScanActivity ticketQRScanActivity, Exception it) {
        C1346t.f(it, "it");
        ticketQRScanActivity.W5();
        return G.a;
    }

    private final O7.b u5() {
        return b.a[w5().ordinal()] == 8 ? O7.b.e : O7.b.d;
    }

    private final void u6() {
        K8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C1346t.w("cameraXManager");
            eVar = null;
        }
        eVar.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String v5(Throwable throwable) {
        if (C1946s.S0(throwable)) {
            return C1946s.h(throwable, this, false, Integer.valueOf(R.string.label_scan_ticket_failed), 2, null);
        }
        if (C1946s.T(throwable) || C1946s.W0(throwable) || C1946s.R0(throwable) || C1946s.T0(throwable) || C1946s.V0(throwable) || C1946s.U0(throwable) || C1946s.P0(throwable) || C1946s.Q0(throwable) || C1946s.X0(throwable)) {
            return C1946s.h(throwable, this, false, null, 6, null);
        }
        return null;
    }

    private final void v6(TicketInfoV7 ticketInfo, final a<G> action) {
        if (ticketInfo.Dn() == null || C1346t.a(ticketInfo.Dn(), Boolean.FALSE)) {
            m6(new Ka.l() { // from class: la.x
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return TicketQRScanActivity.w6(action, (String) obj);
                }
            }, new a() { // from class: la.y
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.x6(this.a);
                }
            });
        } else {
            action.invoke();
        }
    }

    private final f w5() {
        return (f) this.scanType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w6(a aVar, String it) {
        C1346t.f(it, "it");
        aVar.invoke();
        return G.a;
    }

    private final N x5() {
        return (N) this.selectedPark.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x6(TicketQRScanActivity ticketQRScanActivity) {
        I loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        ticketQRScanActivity.E0(null);
        d.c(ticketQRScanActivity.q5(), new ActionCreate[]{ticketQRScanActivity.p5().h()}, null, null, 6, null);
        ticketQRScanActivity.r6();
        return G.a;
    }

    private final void y6(TicketInfoV7 ticketInfo, final a<G> action) {
        if (C1346t.a(ticketInfo.En(), Boolean.TRUE)) {
            p6(new Ka.l() { // from class: la.t
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return TicketQRScanActivity.z6(action, (String) obj);
                }
            }, new a() { // from class: la.u
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.A6(this.a);
                }
            });
        } else {
            action.invoke();
        }
    }

    private final OlcToolbar z5() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z6(a aVar, String it) {
        C1346t.f(it, "it");
        aVar.invoke();
        return G.a;
    }

    public final o4 B5() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    public final q<User> C5() {
        q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    public boolean D5(Context context) {
        return e.a.f(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E5() {
        n5(this, new a() { // from class: la.d
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.F5(this.a);
            }
        }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    @Override // I8.q0
    public View V2() {
        return s5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarA5 = A5();
        if (nVarA5 != null) {
            nVarA5.a(this);
        }
    }

    @Override // p029k9.u
    public void k() {
        I loadingDialogFragment = getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        E0(null);
        d.c(q5(), new ActionCreate[]{p5().h()}, null, null, 6, null);
        r6();
    }

    public final void l5() {
        if (t5().b() != p037ma.b.QR_LICENSE_OK) {
            o5();
        }
        r6();
    }

    public Y n5(Context context, a<G> aVar) {
        return e.a.c(this, context, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001) {
            if (resultCode == -1) {
                setResult(-1, data);
            }
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_qr_scan);
        d7.a.a(this);
        n nVarA5 = A5();
        if (nVarA5 != null) {
            nVarA5.c(this);
        }
        z5().setNavigationOnClickListener(new c());
        switch (b.a[w5().ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                X2().w1("ParkShopping_TicketScan");
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                X2().w1("EntryRequest_TicketScan");
                break;
            case 3:
                X2().w1("StandbyPass_TicketScan");
                break;
            case 4:
                X2().w1("DisneyPremierAccess_TicketScan");
                break;
            case 5:
                X2().w1("PriorityPass_TicketScan");
                break;
            case 6:
            case 7:
                X2().w1("DisneyMobileOrder_TicketScan");
                break;
            case 8:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        q.g(C5(), new a[]{B5().W()}, null, null, 6, null);
        C1960z0.z(y5().O(), this, new Ka.l() { // from class: la.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.M5(this.a, (G7.f) obj);
            }
        });
        C1960z0.z(C1960z0.j(y5().Q(), y5().S()), this, new Ka.l() { // from class: la.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.N5(this.a, (p079za.q) obj);
            }
        });
        C1960z0.z(y5().P(), this, new Ka.l() { // from class: la.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.G5(this.a, (v) obj);
            }
        });
        C1960z0.B(y5().R(), this, new Ka.l() { // from class: la.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.H5(this.a, (Exception) obj);
            }
        });
        C1960z0.z(y5().f(), this, new Ka.l() { // from class: la.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.I5(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(y5().a(), this, new Ka.l() { // from class: la.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.J5(this.a, (B8.b) obj);
            }
        });
        this.cameraXManager = new K8.e(this, this, r5());
        w7.d.a.k(this, w7.b.j);
    }

    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C1346t.f(permissions2, "permissions");
        C1346t.f(grantResults, "grantResults");
        super/*androidx.fragment.app.u*/.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        p034la.I.b(this, requestCode, grantResults);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestart() {
        super/*android.app.Activity*/.onRestart();
        if (D5(this)) {
            return;
        }
        finish();
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        p034la.I.a(this);
    }

    protected void onStop() {
        super.onStop();
        A4();
    }

    public final G3 p5() {
        G3 g3 = this.actionCreator;
        if (g3 != null) {
            return g3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d q5() {
        d dVar = this.asyncDispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final TicketQRScanScreenStore y5() {
        TicketQRScanScreenStore ticketQRScanScreenStore = this.sharedStore;
        if (ticketQRScanScreenStore != null) {
            return ticketQRScanScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }
}
