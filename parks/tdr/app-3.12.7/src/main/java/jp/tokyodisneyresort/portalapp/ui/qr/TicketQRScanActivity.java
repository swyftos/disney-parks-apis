package jp.tokyodisneyresort.portalapp.ui.qr;

import C8.User;
import D7.GetQPlatformLicenseResponse;
import H8.p0;
import K8.J;
import K8.Z;
import Ka.a;
import L7.EnumC1431b;
import L7.I0;
import L7.N;
import Ua.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import com.disney.id.android.Guest;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.exceptions.TicketInfoNotFoundException;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.M;
import p128j9.e;
import p128j9.u;
import p142ka.I;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p156la.b;
import p205p8.F;
import p230r7.g;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.f;
import p246sa.n;
import p259ta.UseDateSelectTicketInfo;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.r;
import p283v8.t;
import p296w8.C5526h4;
import p296w8.Q4;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5733n;
import p311xa.C5737p;
import p311xa.C5742s;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;
import p337za.v;

/* JADX INFO: compiled from: TicketQRScanActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¦\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J#\u0010 \u001a\u00020\u00062\n\u0010\u001f\u001a\u00060\u001dj\u0002`\u001e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b+\u0010,J1\u00100\u001a\u00020\u00062\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b2\u0010,J1\u00103\u001a\u00020\u00062\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0002¢\u0006\u0004\b3\u00101J\u0019\u00106\u001a\u0004\u0018\u00010\u00152\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0014¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0007¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0007¢\u0006\u0004\b@\u0010\u0005J-\u0010G\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00150C2\u0006\u0010F\u001a\u00020EH\u0017¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0006H\u0014¢\u0006\u0004\bI\u0010\u0005J\u0011\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bK\u0010LJ)\u0010P\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\u0006\u0010M\u001a\u00020A2\b\u0010O\u001a\u0004\u0018\u00010NH\u0014¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0006H\u0014¢\u0006\u0004\bR\u0010\u0005R\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010U\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010U\u001a\u0004\bj\u0010kR\u001d\u0010q\u001a\u0004\u0018\u00010m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010U\u001a\u0004\bo\u0010pR\u001d\u0010v\u001a\u0004\u0018\u00010r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010U\u001a\u0004\bt\u0010uR\"\u0010~\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u0086\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u008e\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u0096\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R8\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u0012\u0005\b\u009f\u0001\u0010\u0005\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010¤\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001¨\u0006§\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity;", "LH8/p0;", "Lj9/e;", "Lj9/u;", "<init>", "()V", "Lza/G;", "p6", "s6", "m5", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "A6", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Lp8/F;", "ticketValidateResult", "Q5", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Lp8/F;)V", "S5", "Ljava/util/Date;", "useDate", "", "encryptTicketNo", "k5", "(Ljava/util/Date;Ljava/lang/String;)V", "message", "j6", "(Ljava/lang/String;)V", "g6", "Ljava/lang/Exception;", "Lkotlin/Exception;", "actionsError", "X5", "(Ljava/lang/Exception;Ljava/lang/String;)V", "m6", "a6", "d6", "U5", "LL7/b;", "s5", "()LL7/b;", "Lkotlin/Function0;", "action", "w6", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LKa/a;)V", "Lkotlin/Function1;", "onClick", "onCancel", "n6", "(LKa/l;LKa/a;)V", "t6", "k6", "", "throwable", "t5", "(Ljava/lang/Throwable;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "finish", "l", "j5", "C5", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onStop", "Landroid/view/View;", "U2", "()Landroid/view/View;", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onRestart", "Lla/a;", "E", "Lza/k;", "r5", "()Lla/a;", "qrCodeDecoder", "Landroidx/constraintlayout/widget/ConstraintLayout;", "F", "q5", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "G", "x5", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroidx/camera/view/PreviewView;", "H", "p5", "()Landroidx/camera/view/PreviewView;", "cameraCapturePreviewView", "Lsa/f;", "I", "u5", "()Lsa/f;", "scanType", "LL7/N;", "J", "v5", "()LL7/N;", "selectedPark", "Lsa/n;", "V", "y5", "()Lsa/n;", "transitionType", "Lw8/h4;", "W", "Lw8/h4;", "n5", "()Lw8/h4;", "setActionCreator", "(Lw8/h4;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "X", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "w5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;)V", "sharedStore", "Lv8/d;", "Y", "Lv8/d;", "o5", "()Lv8/d;", "setAsyncDispatcher", "(Lv8/d;)V", "asyncDispatcher", "Lw8/Q4;", "Z", "Lw8/Q4;", "z5", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Lv8/r;", "LC8/P;", "i0", "Lv8/r;", "A5", "()Lv8/r;", "setUserAsyncDispatcher", "(Lv8/r;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "LJ8/e;", "j0", "LJ8/e;", "cameraXManager", "k0", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketQRScanActivity extends p0 implements e, u {

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final k qrCodeDecoder = l.a(new a() { // from class: ka.G
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.P5();
        }
    });

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k container = C4382l.d(this, R$id.container);

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k toolbar = C4382l.d(this, R$id.toolbar);

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k cameraCapturePreviewView = C4382l.d(this, R$id.camera_capture_preview_view);

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k scanType = l.a(new a() { // from class: ka.H
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.R5(this.f47172a);
        }
    });

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k selectedPark = l.a(new a() { // from class: ka.b
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.T5(this.f47175a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new a() { // from class: ka.c
        @Override // Ka.a
        public final Object invoke() {
            return TicketQRScanActivity.z6(this.f47176a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5526h4 actionCreator;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public TicketQRScanScreenStore sharedStore;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d asyncDispatcher;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private J8.e cameraXManager;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketQRScanActivity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lsa/f;", "scanType", "LL7/N;", "selectedPark", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lsa/f;LL7/N;Lsa/n;)Landroid/content/Intent;", "", "REQUEST_USE_DATE_SELECT", "I", "", "TAG_DISPATCH_LICENSE", "Ljava/lang/String;", "KEY_SELECTED_USE_DATE", "KEY_SCANNED_TICKET_NO", "KEY_SCAN_TYPE", "KEY_SELECTED_PARK", "KEY_TRANSITION_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, f fVar, N n10, n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                n10 = null;
            }
            return companion.a(context, fVar, n10, nVar);
        }

        public final Intent a(Context context, f scanType, N selectedPark, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(scanType, "scanType");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) TicketQRScanActivity.class);
            intent.putExtra("key_scan_type", scanType);
            if (selectedPark != null) {
                intent.putExtra("key_selected_park", selectedPark);
            }
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TicketQRScanActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f46344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f46345c;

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
            f46343a = iArr;
            int[] iArr2 = new int[p156la.b.values().length];
            try {
                iArr2[p156la.b.QR_LICENSE_WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[p156la.b.QR_LICENSE_OK.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f46344b = iArr2;
            int[] iArr3 = new int[F.values().length];
            try {
                iArr3[F.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[F.STILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[F.TO_REGISTER_CURRENT_DAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[F.TO_REGISTER_VALIDATE_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[F.TO_REGISTER_SPECIFIED_USED_DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[F.TO_DATE_SELECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            f46345c = iArr3;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TicketQRScanActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final void A6(TicketInfoV7 ticketInfo) {
        d.c(o5(), new ActionCreate[]{n5().q(ticketInfo, v5(), u5())}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D5(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E5(TicketQRScanActivity ticketQRScanActivity, v vVar) {
        C4448t.f(vVar, "<destruct>");
        Date date = (Date) vVar.a();
        String str = (String) vVar.b();
        Exception exc = (Exception) vVar.c();
        if (exc != null) {
            J loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
            if (loadingDialogFragment != null) {
                loadingDialogFragment.N(true);
            }
            ticketQRScanActivity.W(null);
            ticketQRScanActivity.X5(exc, str);
        } else {
            ticketQRScanActivity.k5(date, str);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(TicketQRScanActivity ticketQRScanActivity, Exception exc) {
        String strLn;
        if (exc != null) {
            ticketQRScanActivity.q();
            TicketInfoV7 ticketInfoV7E = ticketQRScanActivity.w5().Q().e();
            if (ticketInfoV7E != null && (strLn = ticketInfoV7E.Ln()) != null) {
                ticketQRScanActivity.X5(exc, strLn);
            }
        } else {
            v<Date, String, Exception> vVarE = ticketQRScanActivity.w5().P().e();
            if (vVarE != null) {
                ticketQRScanActivity.k5(vVarE.a(), vVarE.b());
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(TicketQRScanActivity ticketQRScanActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        if (requestStatus.getDisplayType() == p283v8.v.FULL_SCREEN && progress == t.REQUESTING) {
            ticketQRScanActivity.v4(ticketQRScanActivity);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H5(final TicketQRScanActivity ticketQRScanActivity, final A8.b it) {
        C4448t.f(it, "it");
        d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().h()}, null, null, 6, null);
        J loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        ticketQRScanActivity.W(null);
        String strT5 = ticketQRScanActivity.t5(it.getError());
        if (strT5 != null) {
            ticketQRScanActivity.j6(strT5);
        } else if (it.getError() instanceof TicketInfoNotFoundException) {
            ticketQRScanActivity.m6();
        } else {
            a aVar = new a() { // from class: ka.p
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.I5(this.f47191a, it);
                }
            };
            a aVar2 = new a() { // from class: ka.q
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.J5(it, ticketQRScanActivity);
                }
            };
            Throwable error = it.getError();
            jp.tokyodisneyresort.portalapp.utils.N n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
            String string = ticketQRScanActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(ticketQRScanActivity, error, aVar2, aVar, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5(TicketQRScanActivity ticketQRScanActivity, A8.b bVar) {
        d dVarO5 = ticketQRScanActivity.o5();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J5(A8.b bVar, TicketQRScanActivity ticketQRScanActivity) {
        if (C4448t.a(bVar.getErrorTag(), "tag_dispatch_license")) {
            ticketQRScanActivity.finish();
        } else {
            ticketQRScanActivity.p6();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5(final TicketQRScanActivity ticketQRScanActivity, GetQPlatformLicenseResponse qPlatformLicense) {
        C4448t.f(qPlatformLicense, "qPlatformLicense");
        J loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        ticketQRScanActivity.W(null);
        int i10 = b.f46344b[ticketQRScanActivity.r5().c(qPlatformLicense.getLicense()).ordinal()];
        if (i10 == 1 || i10 == 2) {
            C5733n.f(ticketQRScanActivity, new InterfaceC2339l() { // from class: jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity$onCreate$2$1
                @androidx.p013lifecycle.v(AbstractC2335h.a.ON_RESUME)
                public final void onResume() {
                    if (this.f46347a.r5().b() == b.QR_LICENSE_EXPIRED) {
                        this.f46347a.m5();
                    }
                }
            });
        } else {
            ticketQRScanActivity.d6();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L5(final TicketQRScanActivity ticketQRScanActivity, q qVar) {
        C4448t.f(qVar, "<destruct>");
        final TicketInfoV7 ticketInfoV7 = (TicketInfoV7) qVar.a();
        F f10 = (F) qVar.b();
        if (!s.i0(ticketInfoV7.Ln())) {
            switch (b.f46345c[f10.ordinal()]) {
                case 1:
                    break;
                case 2:
                    ticketQRScanActivity.w6(ticketInfoV7, new a() { // from class: ka.g
                        @Override // Ka.a
                        public final Object invoke() {
                            return TicketQRScanActivity.M5(this.f47180a, ticketInfoV7);
                        }
                    });
                    break;
                case 3:
                case 4:
                case 5:
                    ticketQRScanActivity.Q5(ticketInfoV7, f10);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    J loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
                    if (loadingDialogFragment != null) {
                        loadingDialogFragment.N(true);
                    }
                    ticketQRScanActivity.W(null);
                    ticketQRScanActivity.S5(ticketInfoV7);
                    d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().h()}, null, null, 6, null);
                    break;
                default:
                    J loadingDialogFragment2 = ticketQRScanActivity.getLoadingDialogFragment();
                    if (loadingDialogFragment2 != null) {
                        loadingDialogFragment2.N(true);
                    }
                    ticketQRScanActivity.W(null);
                    d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().h()}, null, null, 6, null);
                    M.G(ticketQRScanActivity, null, f10.b(ticketQRScanActivity), new a() { // from class: ka.h
                        @Override // Ka.a
                        public final Object invoke() {
                            return TicketQRScanActivity.O5(this.f47182a);
                        }
                    });
                    break;
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M5(final TicketQRScanActivity ticketQRScanActivity, final TicketInfoV7 ticketInfoV7) {
        ticketQRScanActivity.t6(ticketInfoV7, new a() { // from class: ka.v
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.N5(this.f47199a, ticketInfoV7);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N5(TicketQRScanActivity ticketQRScanActivity, TicketInfoV7 ticketInfoV7) {
        ticketQRScanActivity.A6(ticketInfoV7);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O5(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.p6();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p156la.a P5() {
        return new p156la.a();
    }

    private final void Q5(TicketInfoV7 ticketInfo, F ticketValidateResult) {
        d.c(o5(), new ActionCreate[]{n5().o(u5(), ticketInfo), n5().n(ticketInfo, ticketValidateResult, u5())}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f R5(TicketQRScanActivity ticketQRScanActivity) {
        Serializable serializableExtra = ticketQRScanActivity.getIntent().getSerializableExtra("key_scan_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.ScanType");
        return (f) serializableExtra;
    }

    private final void S5(TicketInfoV7 ticketInfo) {
        startActivityForResult(UseDateSelectActivity.Companion.b(UseDateSelectActivity.INSTANCE, this, C4423q.e(ticketInfo.Ln()), I0.QR_CODE_READING, new UseDateSelectTicketInfo(ticketInfo), false, 16, null), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N T5(TicketQRScanActivity ticketQRScanActivity) {
        Serializable serializableExtra = ticketQRScanActivity.getIntent().getSerializableExtra("key_selected_park");
        if (serializableExtra instanceof N) {
            return (N) serializableExtra;
        }
        return null;
    }

    private final void U5() {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ka.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.V5(this.f47189a, (Z.a) obj);
            }
        });
        zB.g0(new a() { // from class: ka.o
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.W5(this.f47190a);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        zB.h0(supportFragmentManager, "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V5(TicketQRScanActivity ticketQRScanActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R$string.label_error_camera_is_unavailable));
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W5(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.finish();
        return G.f62060a;
    }

    private final void X5(Exception actionsError, final String encryptTicketNo) {
        String string = getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.O(this, string, C5742s.h(actionsError, this, true, null, 4, null), new a() { // from class: ka.i
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.Y5(this.f47183a, encryptTicketNo);
            }
        }, new a() { // from class: ka.j
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.Z5(this.f47185a);
            }
        }, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y5(TicketQRScanActivity ticketQRScanActivity, String str) {
        d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().j(str)}, p283v8.v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z5(TicketQRScanActivity ticketQRScanActivity) {
        v<Date, String, Exception> vVarE = ticketQRScanActivity.w5().P().e();
        if (vVarE != null) {
            ticketQRScanActivity.k5(vVarE.a(), vVarE.b());
        }
        return G.f62060a;
    }

    private final void a6(final String message) {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ka.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.b6(message, (Z.a) obj);
            }
        });
        zB.g0(new a() { // from class: ka.s
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.c6(this.f47196a);
            }
        });
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b6(String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.p6();
        return G.f62060a;
    }

    private final void d6() {
        String string = getString(R$string.label_error);
        C4448t.e(string, "getString(...)");
        String string2 = getString(R$string.label_error_server_error);
        C4448t.e(string2, "getString(...)");
        M.O(this, string, string2, new a() { // from class: ka.e
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.e6(this.f47178a);
            }
        }, new a() { // from class: ka.f
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.f6(this.f47179a);
            }
        }, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.m5();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.finish();
        return G.f62060a;
    }

    private final void g6() {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ka.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.h6(this.f47186a, (Z.a) obj);
            }
        });
        zB.f0(new a() { // from class: ka.m
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.i6(this.f47188a);
            }
        });
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h6(TicketQRScanActivity ticketQRScanActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R$string.label_error_no_sqrc_code));
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i6(TicketQRScanActivity ticketQRScanActivity) {
        ticketQRScanActivity.p6();
        return G.f62060a;
    }

    private final void j6(String message) {
        a6(message);
    }

    private final void k5(Date useDate, String encryptTicketNo) {
        W2().H1(I0.QR_CODE_READING, u5());
        g.f51057a.D1(true);
        Intent intent = new Intent();
        if (b.f46343a[u5().ordinal()] == 8) {
            intent.putExtra("key_result_selected_use_date", C5737p.m(useDate, this));
            intent.putStringArrayListExtra("key_result_selected_ticket_nos", C4423q.g(encryptTicketNo));
        } else {
            intent.putExtra("key_selected_use_date", useDate);
            intent.putExtra("key_scanned_ticket_no", encryptTicketNo);
        }
        setResult(-1, intent);
        getOnBackPressedDispatcher().l();
    }

    private final void k6(Ka.l<? super String, G> onClick, a<G> onCancel) {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ka.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.l6(this.f47166a, (Z.a) obj);
            }
        });
        zB.p(onClick);
        zB.f0(onCancel);
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l6(TicketQRScanActivity ticketQRScanActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R$string.label_ticket_disposal_alert));
        build.c(true);
        build.j(true);
        String string = ticketQRScanActivity.getString(R$string.label_dialog_button_ok);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        Z.INSTANCE.f(ticketQRScanActivity);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m5() {
        o5().b(new ActionCreate[]{n5().i()}, p283v8.v.FULL_SCREEN, "tag_dispatch_license");
    }

    private final void m6() {
        String string = getString(R$string.label_error_server_error);
        C4448t.e(string, "getString(...)");
        a6(string);
    }

    private final void n6(Ka.l<? super String, G> onClick, a<G> onCancel) {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ka.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.o6(this.f47204a, (Z.a) obj);
            }
        });
        zB.p(onClick);
        zB.f0(onCancel);
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o6(TicketQRScanActivity ticketQRScanActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(ticketQRScanActivity.getString(R$string.label_ticket_relink_confirm));
        build.c(true);
        build.j(true);
        String string = ticketQRScanActivity.getString(R$string.label_dialog_button_ok);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        Z.INSTANCE.f(ticketQRScanActivity);
        return G.f62060a;
    }

    private final PreviewView p5() {
        return (PreviewView) this.cameraCapturePreviewView.getValue();
    }

    private final void p6() {
        J8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C4448t.w("cameraXManager");
            eVar = null;
        }
        eVar.f(new Ka.q() { // from class: ka.a
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TicketQRScanActivity.q6(this.f47174a, (byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, new Ka.l() { // from class: ka.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.r6(this.f47187a, (Exception) obj);
            }
        });
    }

    private final ConstraintLayout q5() {
        return (ConstraintLayout) this.container.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q6(TicketQRScanActivity ticketQRScanActivity, byte[] yuvBytes, int i10, int i11) {
        C4448t.f(yuvBytes, "yuvBytes");
        v<Integer, Integer, String> vVarA = ticketQRScanActivity.r5().a(yuvBytes, i10, i11);
        if (vVarA == null) {
            return G.f62060a;
        }
        Integer numA = vVarA.a();
        Integer numB = vVarA.b();
        String strC = vVarA.c();
        ticketQRScanActivity.s6();
        if (numA == null || numB == null) {
            ticketQRScanActivity.g6();
        } else {
            d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().p(ticketQRScanActivity.s5(), numA.intValue(), numB.intValue(), strC)}, p283v8.v.FULL_SCREEN, null, 4, null);
        }
        C5707a.k(ticketQRScanActivity, 250L);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p156la.a r5() {
        return (p156la.a) this.qrCodeDecoder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r6(TicketQRScanActivity ticketQRScanActivity, Exception it) {
        C4448t.f(it, "it");
        ticketQRScanActivity.U5();
        return G.f62060a;
    }

    private final EnumC1431b s5() {
        return b.f46343a[u5().ordinal()] == 8 ? EnumC1431b.TICKET_SCAN_BY_ANY : EnumC1431b.TICKET_SCAN_BY_USING_TODAY;
    }

    private final void s6() {
        J8.e eVar = this.cameraXManager;
        if (eVar == null) {
            C4448t.w("cameraXManager");
            eVar = null;
        }
        eVar.i();
    }

    private final String t5(Throwable throwable) {
        if (C5742s.R0(throwable)) {
            return C5742s.h(throwable, this, false, Integer.valueOf(R$string.label_scan_ticket_failed), 2, null);
        }
        if (C5742s.S(throwable) || C5742s.V0(throwable) || C5742s.Q0(throwable) || C5742s.S0(throwable) || C5742s.U0(throwable) || C5742s.T0(throwable) || C5742s.O0(throwable) || C5742s.P0(throwable) || C5742s.W0(throwable)) {
            return C5742s.h(throwable, this, false, null, 6, null);
        }
        return null;
    }

    private final void t6(TicketInfoV7 ticketInfo, final a<G> action) {
        if (ticketInfo.ko() == null || C4448t.a(ticketInfo.ko(), Boolean.FALSE)) {
            k6(new Ka.l() { // from class: ka.x
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return TicketQRScanActivity.u6(action, (String) obj);
                }
            }, new a() { // from class: ka.y
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.v6(this.f47203a);
                }
            });
        } else {
            action.invoke();
        }
    }

    private final f u5() {
        return (f) this.scanType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u6(a aVar, String it) {
        C4448t.f(it, "it");
        aVar.invoke();
        return G.f62060a;
    }

    private final N v5() {
        return (N) this.selectedPark.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v6(TicketQRScanActivity ticketQRScanActivity) {
        J loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        ticketQRScanActivity.W(null);
        d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().h()}, null, null, 6, null);
        ticketQRScanActivity.p6();
        return G.f62060a;
    }

    private final void w6(TicketInfoV7 ticketInfo, final a<G> action) {
        if (C4448t.a(ticketInfo.lo(), Boolean.TRUE)) {
            n6(new Ka.l() { // from class: ka.t
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return TicketQRScanActivity.x6(action, (String) obj);
                }
            }, new a() { // from class: ka.u
                @Override // Ka.a
                public final Object invoke() {
                    return TicketQRScanActivity.y6(this.f47198a);
                }
            });
        } else {
            action.invoke();
        }
    }

    private final OlcToolbar x5() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x6(a aVar, String it) {
        C4448t.f(it, "it");
        aVar.invoke();
        return G.f62060a;
    }

    private final n y5() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y6(TicketQRScanActivity ticketQRScanActivity) {
        J loadingDialogFragment = ticketQRScanActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        ticketQRScanActivity.W(null);
        d.c(ticketQRScanActivity.o5(), new ActionCreate[]{ticketQRScanActivity.n5().h()}, null, null, 6, null);
        ticketQRScanActivity.p6();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n z6(TicketQRScanActivity ticketQRScanActivity) {
        Serializable serializableExtra = ticketQRScanActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final r<User> A5() {
        r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }

    public boolean B5(Context context) {
        return e.a.f(this, context);
    }

    public final void C5() {
        l5(this, new a() { // from class: ka.d
            @Override // Ka.a
            public final Object invoke() {
                return TicketQRScanActivity.D5(this.f47177a);
            }
        }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    @Override // H8.p0
    public View U2() {
        return q5();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarY5 = y5();
        if (nVarY5 != null) {
            nVarY5.a(this);
        }
    }

    public final void j5() {
        if (r5().b() != p156la.b.QR_LICENSE_OK) {
            m5();
        }
        p6();
    }

    @Override // p128j9.u
    public void l() {
        J loadingDialogFragment = getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        W(null);
        d.c(o5(), new ActionCreate[]{n5().h()}, null, null, 6, null);
        p6();
    }

    public Z l5(Context context, a<G> aVar) {
        return e.a.c(this, context, aVar);
    }

    public final C5526h4 n5() {
        C5526h4 c5526h4 = this.actionCreator;
        if (c5526h4 != null) {
            return c5526h4;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d o5() {
        d dVar = this.asyncDispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001) {
            if (resultCode == -1) {
                setResult(-1, data);
            }
            finish();
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_ticket_qr_scan);
        Z6.a.a(this);
        n nVarY5 = y5();
        if (nVarY5 != null) {
            nVarY5.c(this);
        }
        x5().setNavigationOnClickListener(new c());
        switch (b.f46343a[u5().ordinal()]) {
            case 1:
                U.x1(W2(), "ParkShopping_TicketScan", null, 2, null);
                break;
            case 2:
                U.x1(W2(), "EntryRequest_TicketScan", null, 2, null);
                break;
            case 3:
                U.x1(W2(), "StandbyPass_TicketScan", null, 2, null);
                break;
            case 4:
                U.x1(W2(), "DisneyPremierAccess_TicketScan", null, 2, null);
                break;
            case 5:
                U.x1(W2(), "PriorityPass_TicketScan", null, 2, null);
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                U.x1(W2(), "DisneyMobileOrder_TicketScan", null, 2, null);
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        r.g(A5(), new a[]{z5().X()}, null, null, 6, null);
        A0.z(w5().O(), this, new Ka.l() { // from class: ka.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.K5(this.f47201a, (GetQPlatformLicenseResponse) obj);
            }
        });
        A0.z(A0.j(w5().Q(), w5().S()), this, new Ka.l() { // from class: ka.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.L5(this.f47167a, (q) obj);
            }
        });
        A0.z(w5().P(), this, new Ka.l() { // from class: ka.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.E5(this.f47168a, (v) obj);
            }
        });
        A0.B(w5().R(), this, new Ka.l() { // from class: ka.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.F5(this.f47169a, (Exception) obj);
            }
        });
        A0.z(w5().f(), this, new Ka.l() { // from class: ka.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.G5(this.f47170a, (RequestStatus) obj);
            }
        });
        A0.z(w5().a(), this, new Ka.l() { // from class: ka.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketQRScanActivity.H5(this.f47171a, (A8.b) obj);
            }
        });
        this.cameraXManager = new J8.e(this, this, p5());
        C4877d.f51552a.k(this, EnumC4875b.READ_QR_CODE);
    }

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C4448t.f(permissions2, "permissions");
        C4448t.f(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        I.b(this, requestCode, grantResults);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (B5(this)) {
            return;
        }
        finish();
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        I.a(this);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }

    public final TicketQRScanScreenStore w5() {
        TicketQRScanScreenStore ticketQRScanScreenStore = this.sharedStore;
        if (ticketQRScanScreenStore != null) {
            return ticketQRScanScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final Q4 z5() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }
}
