package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import A8.b;
import H8.p0;
import K8.InterfaceC0990v;
import K8.i0;
import Ka.p;
import L7.y0;
import Q7.h;
import Ua.s;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.f;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.u;
import androidx.view.B;
import com.disney.id.android.Guest;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import com.google.android.gms.maps.model.LatLng;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p009a8.MobileOrderConflictReserveInfo;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p243s7.U;
import p246sa.n;
import p256t7.V;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p285va.C5399t;
import p285va.D;
import p296w8.C5482a2;
import p311xa.A0;
import p311xa.Z0;
import p311xa.n1;
import p311xa.s1;
import p311xa.v1;
import p335z8.H;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;
import p337za.v;

/* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003\u008b\u00016B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0006J#\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001f\u0010\u0006J)\u0010%\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010/J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0006J\u000f\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0006J\u000f\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\u0006J\u0017\u00108\u001a\u00020\n2\u0006\u0010$\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\n2\u0006\u0010$\u001a\u000207H\u0016¢\u0006\u0004\b:\u00109J\u001f\u0010=\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ/\u0010F\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010L\u001a\u00020;2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bN\u0010/J\u000f\u0010O\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010\u0006J\u0017\u0010P\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bP\u0010/J\u001f\u0010Q\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010\fR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010p\u001a\u00020;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001d\u0010u\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010kR\u001d\u0010|\u001a\u0004\u0018\u00010x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010r\u001a\u0004\bz\u0010{R\u001d\u0010E\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010r\u001a\u0004\b~\u0010tR\u0019\u0010\u0082\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001d\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bk\u0010\u0089\u0001¨\u0006\u008c\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;", "LK8/v;", "Ljp/tokyodisneyresort/portalapp/utils/j0;", "<init>", "()V", "", "swId", "accessToken", "Lza/G;", "p5", "(Ljava/lang/String;Ljava/lang/String;)V", "La8/a;", "result", "X5", "(La8/a;)V", "z5", "i6", "K5", "LK8/i0;", "resultType", "addedOrderId", "g6", "(LK8/i0;Ljava/lang/String;)V", "E5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "A0", "facilityCode", "M", "(Ljava/lang/String;)V", "fullPathUrl", "Q", "g", "c", "Q0", "e", "a", "Lcom/disney/id/android/TokenCallbackData;", "k", "(Lcom/disney/id/android/TokenCallbackData;)V", "M0", "", "canOrder", "T", "(Ljava/lang/String;Z)V", "LX8/t;", "event", "t3", "(LX8/t;)V", "hourFrom", "hourTo", "orderId", "h0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "LK8/v$a;", "launchType", "", "launchInfo", "z0", "(LK8/v$a;Ljava/lang/Object;)Z", "I0", "i0", "v", "K0", "Lv8/d;", "E", "Lv8/d;", "u5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "w5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;)V", "sharedStore", "Lw8/a2;", "G", "Lw8/a2;", "t5", "()Lw8/a2;", "setActionCreator", "(Lw8/a2;)V", "actionCreator", "H", "Z", "Y2", "()Z", "setNeedFetchWhenMobileOrderCancel", "(Z)V", "needFetchWhenMobileOrderCancel", "I", "Lza/k;", "y5", "()Ljava/lang/String;", "url", "J", "shouldShowErrorContent", "Lsa/n;", "V", "x5", "()Lsa/n;", "transitionType", "W", "v5", "Lt7/V;", "X", "Lt7/V;", "binding", "Landroidx/lifecycle/u;", "LA8/b;", "Y", "Landroidx/lifecycle/u;", "actionsErrorObserver", "Lc/c;", "Lc/c;", "startTicketSelectForResult", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MobileOrderWebViewActivity extends p0 implements MobileOrderWebView.a, InterfaceC0990v, InterfaceC4379j0 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public MobileOrderScreenStore sharedStore;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public C5482a2 actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean needFetchWhenMobileOrderCancel;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private V binding;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k url = l.a(new Ka.a() { // from class: w9.D
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderWebViewActivity.o6(this.f59825a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: w9.O
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderWebViewActivity.n6(this.f59830a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k orderId = l.a(new Ka.a() { // from class: w9.Y
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderWebViewActivity.Z5(this.f59836a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private final u<A8.b> actionsErrorObserver = new u() { // from class: w9.Z
        @Override // androidx.p013lifecycle.u
        public final void b(Object obj) {
            MobileOrderWebViewActivity.m5(this.f59837a, (b) obj);
        }
    };

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private final p027c.c<Intent> startTicketSelectForResult = registerForActivityResult(new p040d.d(), new p027c.b() { // from class: w9.a0
        @Override // p027c.b
        public final void a(Object obj) {
            MobileOrderWebViewActivity.l6(this.f59839a, (p027c.a) obj);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "Lsa/n;", "transitionType", "orderId", "facilityCode", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Lsa/n;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "MOBILE_ORDER_DETAIL_URL_ID_FORMAT", "Ljava/lang/String;", "MOBILE_ORDER_DETAIL_FACILITY_CODE_FORMAT", "KEY_SITEID_TYPE", "KEY_TRANSITION_TYPE", "KEY_MOBILE_ORDER_ID", "", "REQUEST_CODE_CREDIT_INFO", "I", "REQUEST_CODE_FACILITY_DETAIL", "REQUEST_CODE_CHECK_CONFLICT", "REQUEST_CODE_START_MODAL_WEB_VIEW", "KEY_MOBILE_ORDER_RESULT", "MOBILE_ORDER_STORE_URL", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, n nVar, String str2, String str3, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                nVar = n.e.f51692b;
            }
            return companion.a(context, str, nVar, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3);
        }

        public final Intent a(Context context, String url, n transitionType, String orderId, String facilityCode) {
            C4448t.f(context, "context");
            C4448t.f(url, "url");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) MobileOrderWebViewActivity.class);
            intent.putExtra("key_transition_type", transitionType);
            if (orderId != null) {
                url = s.H(url, "${orderId}", orderId, false, 4, null);
                intent.putExtra("key_mobile_order_id", orderId);
            }
            String strH = url;
            if (facilityCode != null) {
                strH = s.H(strH, "${ridFacilityId}", facilityCode, false, 4, null);
            }
            intent.putExtra("site_id_type", strH);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45333b;

        static {
            int[] iArr = new int[H.a.values().length];
            try {
                iArr[H.a.SHOW_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.a.SHOW_FACILITY_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45332a = iArr;
            int[] iArr2 = new int[i0.values().length];
            try {
                iArr2[i0.MOBILE_ORDER_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[i0.MOBILE_ORDER_CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[i0.MOBILE_ORDER_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f45333b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MobileOrderWebViewActivity f45335b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45336a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f45337b;

            public a(View view, d dVar) {
                this.f45336a = view;
                this.f45337b = dVar;
            }

            public final void a(Long l10) {
                this.f45336a.setOnClickListener(this.f45337b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            this.f45334a = view;
            this.f45335b = mobileOrderWebViewActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            V v11 = null;
            this.f45334a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45334a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45334a, this)));
            V v12 = this.f45335b.binding;
            if (v12 == null) {
                C4448t.w("binding");
            } else {
                v11 = v12;
            }
            v11.f52920z.reload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A5(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        mobileOrderWebViewActivity.shouldShowErrorContent = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B5(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        mobileOrderWebViewActivity.shouldShowErrorContent = true;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C5(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v10 = mobileOrderWebViewActivity.binding;
        V v11 = null;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52918x.setProgress(0);
        V v12 = mobileOrderWebViewActivity.binding;
        if (v12 == null) {
            C4448t.w("binding");
            v12 = null;
        }
        ProgressBar progressBar = v12.f52918x;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(8);
        V v13 = mobileOrderWebViewActivity.binding;
        if (v13 == null) {
            C4448t.w("binding");
            v13 = null;
        }
        MobileOrderWebView webView = v13.f52920z;
        C4448t.e(webView, "webView");
        webView.setVisibility(!mobileOrderWebViewActivity.shouldShowErrorContent ? 0 : 8);
        V v14 = mobileOrderWebViewActivity.binding;
        if (v14 == null) {
            C4448t.w("binding");
            v14 = null;
        }
        RelativeLayout relativeLayoutB = v14.f52917w.b();
        C4448t.e(relativeLayoutB, "getRoot(...)");
        relativeLayoutB.setVisibility(mobileOrderWebViewActivity.shouldShowErrorContent ? 0 : 8);
        V v15 = mobileOrderWebViewActivity.binding;
        if (v15 == null) {
            C4448t.w("binding");
        } else {
            v11 = v15;
        }
        OlcToolbar toolbar = v11.f52919y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setVisibility(mobileOrderWebViewActivity.shouldShowErrorContent ? 0 : 8);
        g.f51057a.Q0(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D5(MobileOrderWebViewActivity mobileOrderWebViewActivity, int i10, int i11) {
        V v10 = mobileOrderWebViewActivity.binding;
        V v11 = null;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        ProgressBar progressBar = v10.f52918x;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(i10 < i11 ? 0 : 8);
        V v12 = mobileOrderWebViewActivity.binding;
        if (v12 == null) {
            C4448t.w("binding");
        } else {
            v11 = v12;
        }
        v11.f52918x.setProgress(i10);
        return G.f62060a;
    }

    private final void E5() {
        String strA;
        String str;
        String strV5 = v5();
        if (strV5 == null || (strA = s.H(Z0.a(y0.APP_MOBILE_ORDER_DETAIL), "${orderId}", strV5, false, 4, null)) == null) {
            strA = Z0.a(y0.APP_MOBILE_ORDER_DETAIL);
        }
        String strY5 = y5();
        if (C4448t.a(strY5, Z0.a(y0.APP_MOBILE_ORDER_HISTORY))) {
            str = "DisneyMobileOrder_StoreSelect";
        } else if (C4448t.a(strY5, Z0.a(y0.APP_MOBILE_ORDER_TIME))) {
            str = "DisneyMobileOrder_TimeSelect";
        } else {
            if (!C4448t.a(strY5, strA)) {
                String strY6 = y5();
                if (strY6 != null) {
                    p283v8.d.c(u5(), new ActionCreate[]{t5().h(strY6)}, null, null, 6, null);
                    return;
                }
                return;
            }
            str = "DisneyMobileOrder_Detail";
        }
        U.x1(W2(), str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5(MobileOrderWebViewActivity mobileOrderWebViewActivity, Long l10) {
        mobileOrderWebViewActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void K5() {
        String string = getString(R$string.mobile_order_on_android_button_selected_script);
        C4448t.e(string, "getString(...)");
        V v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.evaluateJavascript(string, new ValueCallback() { // from class: w9.I
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.L5((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M5(MobileOrderWebViewActivity mobileOrderWebViewActivity, v vVar) {
        MobileOrderWebViewActivity mobileOrderWebViewActivity2;
        MobileOrderWebViewActivity mobileOrderWebViewActivity3;
        C4448t.f(vVar, "<destruct>");
        Restaurant restaurant = (Restaurant) vVar.a();
        H.a aVar = (H.a) vVar.b();
        Boolean bool = (Boolean) vVar.c();
        if (aVar != null && bool != null) {
            int i10 = c.f45332a[aVar.ordinal()];
            V v10 = null;
            if (i10 == 1) {
                mobileOrderWebViewActivity2 = mobileOrderWebViewActivity;
                if (restaurant != null) {
                    String string = mobileOrderWebViewActivity2.getString(R$string.mobile_order_show_map_script_succeeded);
                    C4448t.e(string, "getString(...)");
                    V v11 = mobileOrderWebViewActivity2.binding;
                    if (v11 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v11;
                    }
                    v10.f52920z.evaluateJavascript(string, new ValueCallback() { // from class: w9.C
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.N5((String) obj);
                        }
                    });
                    mobileOrderWebViewActivity2.startActivity(DetailMapActivity.INSTANCE.a(mobileOrderWebViewActivity2, restaurant.getId(), h.RESTAURANT, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? n.e.f51692b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
                } else {
                    String string2 = mobileOrderWebViewActivity2.getString(R$string.mobile_order_show_map_script_failed);
                    C4448t.e(string2, "getString(...)");
                    V v12 = mobileOrderWebViewActivity2.binding;
                    if (v12 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v12;
                    }
                    v10.f52920z.evaluateJavascript(string2, new ValueCallback() { // from class: w9.E
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.O5((String) obj);
                        }
                    });
                }
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (restaurant != null) {
                    String string3 = mobileOrderWebViewActivity.getString(R$string.mobile_order_show_facility_detail_succeeded_script);
                    C4448t.e(string3, "getString(...)");
                    V v13 = mobileOrderWebViewActivity.binding;
                    if (v13 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v13;
                    }
                    v10.f52920z.evaluateJavascript(string3, new ValueCallback() { // from class: w9.F
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.P5((String) obj);
                        }
                    });
                    mobileOrderWebViewActivity3 = mobileOrderWebViewActivity;
                    mobileOrderWebViewActivity3.startActivityForResult(DetailActivity.INSTANCE.a(mobileOrderWebViewActivity3, restaurant.getId(), h.RESTAURANT, false, null, bool.booleanValue(), true, n.c.f51690b), 1001);
                } else {
                    mobileOrderWebViewActivity2 = mobileOrderWebViewActivity;
                    String string4 = mobileOrderWebViewActivity2.getString(R$string.mobile_order_show_facility_detail_failed_script);
                    C4448t.e(string4, "getString(...)");
                    V v14 = mobileOrderWebViewActivity2.binding;
                    if (v14 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v14;
                    }
                    v10.f52920z.evaluateJavascript(string4, new ValueCallback() { // from class: w9.G
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.Q5((String) obj);
                        }
                    });
                }
                p283v8.d.c(mobileOrderWebViewActivity3.u5(), new ActionCreate[]{mobileOrderWebViewActivity3.t5().j()}, null, null, 6, null);
            }
            mobileOrderWebViewActivity3 = mobileOrderWebViewActivity2;
            p283v8.d.c(mobileOrderWebViewActivity3.u5(), new ActionCreate[]{mobileOrderWebViewActivity3.t5().j()}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R5(MobileOrderWebViewActivity mobileOrderWebViewActivity, q qVar) {
        C4448t.f(qVar, "<destruct>");
        Boolean bool = (Boolean) qVar.a();
        bool.booleanValue();
        Boolean bool2 = (Boolean) qVar.b();
        bool2.booleanValue();
        String string = mobileOrderWebViewActivity.getString(R$string.mobile_order_request_entrance_park_script, bool, bool2);
        C4448t.e(string, "getString(...)");
        V v10 = mobileOrderWebViewActivity.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.evaluateJavascript(string, new ValueCallback() { // from class: w9.V
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.S5((String) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T5(MobileOrderWebViewActivity mobileOrderWebViewActivity, MobileOrderConflictReserveInfo it) {
        C4448t.f(it, "it");
        if (it.getRestaurant() == null) {
            mobileOrderWebViewActivity.X5(p009a8.a.CHECK_FAILED);
        } else if (it.a().isEmpty() || it.getHourFrom() == null || it.getHourTo() == null) {
            mobileOrderWebViewActivity.X5(p009a8.a.NOT_CONFLICTED);
        } else {
            mobileOrderWebViewActivity.startActivityForResult(MobileOrderConflictActivity.INSTANCE.a(mobileOrderWebViewActivity, it.getOrderId(), it.getRestaurant().a4(), it.getHourFrom(), it.getHourTo()), 1002);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U5(MobileOrderWebViewActivity mobileOrderWebViewActivity, MobileOrderOrderInfo mobileOrderOrderInfo) {
        U.x1(mobileOrderWebViewActivity.W2(), "DisneyMobileOrder_Detail", null, 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V5(MobileOrderWebViewActivity mobileOrderWebViewActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        p283v8.v displayType = requestStatus.getDisplayType();
        p283v8.v vVar = p283v8.v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            mobileOrderWebViewActivity.v4(mobileOrderWebViewActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            mobileOrderWebViewActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W5(MobileOrderWebViewActivity mobileOrderWebViewActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        mobileOrderWebViewActivity.K5();
        return G.f62060a;
    }

    private final void X5(p009a8.a result) {
        String string = result == p009a8.a.CHECK_FAILED ? getString(R$string.mobile_order_show_conflict_script_failed) : getString(R$string.mobile_order_show_conflict_script_succeed, Integer.valueOf(result.getValue()));
        C4448t.c(string);
        V v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.evaluateJavascript(string, new ValueCallback() { // from class: w9.K
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.Y5((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z5(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        return mobileOrderWebViewActivity.getIntent().getStringExtra("key_mobile_order_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        mobileOrderWebViewActivity.f6();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b6(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v10 = mobileOrderWebViewActivity.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.evaluateJavascript(str, new ValueCallback() { // from class: w9.J
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.c6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d6(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v10 = mobileOrderWebViewActivity.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.evaluateJavascript(str, new ValueCallback() { // from class: w9.L
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.e6((String) obj);
            }
        });
    }

    private final void g6(i0 resultType, String addedOrderId) {
        Intent intent = new Intent();
        intent.putExtra("key_mobile_order_result", resultType);
        if (addedOrderId != null) {
            intent.putExtra("key_mobile_order_id", addedOrderId);
        }
        setResult(-1, intent);
    }

    static /* synthetic */ void h6(MobileOrderWebViewActivity mobileOrderWebViewActivity, i0 i0Var, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        mobileOrderWebViewActivity.g6(i0Var, str);
    }

    private final void i6() {
        V v10 = this.binding;
        V v11 = null;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52919y.x(R$menu.toolbar_close_button_right);
        V v12 = this.binding;
        if (v12 == null) {
            C4448t.w("binding");
        } else {
            v11 = v12;
        }
        v11.f52919y.setOnMenuItemClickListener(new Toolbar.h() { // from class: w9.X
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return MobileOrderWebViewActivity.j6(this.f59835a, menuItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j6(MobileOrderWebViewActivity mobileOrderWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.close) {
            return false;
        }
        mobileOrderWebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l6(MobileOrderWebViewActivity mobileOrderWebViewActivity, p027c.a it) {
        String string;
        C4448t.f(it, "it");
        mobileOrderWebViewActivity.q();
        V v10 = null;
        if (it.getResultCode() == -1) {
            Intent data = it.getData();
            ArrayList<String> stringArrayListExtra = data != null ? data.getStringArrayListExtra("key_result_selected_tickets") : null;
            p283v8.d.c(mobileOrderWebViewActivity.u5(), new ActionCreate[]{mobileOrderWebViewActivity.t5().k(stringArrayListExtra != null ? stringArrayListExtra.size() : 0)}, null, null, 6, null);
            String strV0 = stringArrayListExtra != null ? C4423q.v0(stringArrayListExtra, ",", null, null, 0, null, null, 62, null) : null;
            string = (strV0 == null || s.i0(strV0)) ? mobileOrderWebViewActivity.getString(R$string.mobile_order_show_ticket_select_failed_script) : mobileOrderWebViewActivity.getString(R$string.mobile_order_show_ticket_select_succeed_script, strV0);
        } else {
            string = mobileOrderWebViewActivity.getString(R$string.mobile_order_show_ticket_select_failed_script);
        }
        C4448t.c(string);
        V v11 = mobileOrderWebViewActivity.binding;
        if (v11 == null) {
            C4448t.w("binding");
        } else {
            v10 = v11;
        }
        v10.f52920z.evaluateJavascript(string, new ValueCallback() { // from class: w9.U
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.m6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(final MobileOrderWebViewActivity mobileOrderWebViewActivity, final A8.b actionError) {
        C4448t.f(actionError, "actionError");
        mobileOrderWebViewActivity.q();
        String errorTag = actionError.getErrorTag();
        if (C4448t.a(errorTag, "ERROR_TAG_DISPATCH_CHECK_CONFLICT")) {
            mobileOrderWebViewActivity.X5(p009a8.a.CHECK_FAILED);
        } else if (C4448t.a(errorTag, "ERROR_TAG_DISPATCH_UPDATE_ORDER")) {
            M.s(mobileOrderWebViewActivity, actionError.getError(), new Ka.a() { // from class: w9.S
                @Override // Ka.a
                public final Object invoke() {
                    return MobileOrderWebViewActivity.n5();
                }
            }, new Ka.a() { // from class: w9.T
                @Override // Ka.a
                public final Object invoke() {
                    return MobileOrderWebViewActivity.o5(this.f59833a, actionError);
                }
            }, N.SNACKBAR, null, false, 96, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n n6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        Serializable serializableExtra = mobileOrderWebViewActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(MobileOrderWebViewActivity mobileOrderWebViewActivity, A8.b bVar) {
        p283v8.d dVarU5 = mobileOrderWebViewActivity.u5();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarU5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        return mobileOrderWebViewActivity.getIntent().getStringExtra("site_id_type");
    }

    private final void p5(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R$string.mobile_order_request_access_token_failed_script) : getString(R$string.mobile_order_request_access_token_succeeded_script, swId, accessToken);
        C4448t.c(string);
        V v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.post(new Runnable() { // from class: w9.H
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderWebViewActivity.r5(this.f59826a, string);
            }
        });
    }

    static /* synthetic */ void q5(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        mobileOrderWebViewActivity.p5(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r5(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v10 = mobileOrderWebViewActivity.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.evaluateJavascript(str, new ValueCallback() { // from class: w9.W
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.s5((String) obj);
            }
        });
    }

    private final String v5() {
        return (String) this.orderId.getValue();
    }

    private final n x5() {
        return (n) this.transitionType.getValue();
    }

    private final String y5() {
        return (String) this.url.getValue();
    }

    private final void z5() {
        String strY5 = y5();
        V v10 = null;
        Uri uri = strY5 != null ? Uri.parse(strY5) : null;
        V v11 = this.binding;
        if (v11 == null) {
            C4448t.w("binding");
            v11 = null;
        }
        MobileOrderWebView webView = v11.f52920z;
        C4448t.e(webView, "webView");
        v1.b(webView);
        V v12 = this.binding;
        if (v12 == null) {
            C4448t.w("binding");
            v12 = null;
        }
        MobileOrderWebView mobileOrderWebView = v12.f52920z;
        mobileOrderWebView.setListener(this);
        D d10 = new D();
        if (uri != null) {
            d10.D(n1.k(uri));
            d10.C(n1.g(uri));
        }
        d10.A(new Ka.a() { // from class: w9.M
            @Override // Ka.a
            public final Object invoke() {
                return MobileOrderWebViewActivity.A5(this.f59828a);
            }
        });
        d10.u(new Ka.a() { // from class: w9.N
            @Override // Ka.a
            public final Object invoke() {
                return MobileOrderWebViewActivity.B5(this.f59829a);
            }
        });
        d10.v(new Ka.l() { // from class: w9.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.C5(this.f59831a, (String) obj);
            }
        });
        mobileOrderWebView.setWebViewClient(d10);
        C5399t c5399t = new C5399t();
        c5399t.l(new p() { // from class: w9.Q
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderWebViewActivity.D5(this.f59832a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        mobileOrderWebView.setWebChromeClient(c5399t);
        V v13 = this.binding;
        if (v13 == null) {
            C4448t.w("binding");
            v13 = null;
        }
        Button retry = v13.f52917w.f52120d;
        C4448t.e(retry, "retry");
        retry.setOnClickListener(new d(retry, this));
        if (uri != null) {
            String strB = n1.b(uri);
            if (s.T(strB, "pid=store", false, 2, null)) {
                g gVar = g.f51057a;
                if (gVar.d0()) {
                    finish();
                } else {
                    gVar.Q0(true);
                    V v14 = this.binding;
                    if (v14 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v14;
                    }
                    v10.f52920z.loadUrl(strB);
                }
            } else {
                V v15 = this.binding;
                if (v15 == null) {
                    C4448t.w("binding");
                } else {
                    v10 = v15;
                }
                v10.f52920z.loadUrl(strB);
            }
            i6();
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void A0() {
        final String string = getString(R$string.mobile_order_request_language_script, p308x7.a.f60394a.k(this));
        C4448t.e(string, "getString(...)");
        V v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.post(new Runnable() { // from class: w9.w
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderWebViewActivity.b6(this.f59877a, string);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void I0(String orderId) {
        C4448t.f(orderId, "orderId");
        h6(this, i0.MOBILE_ORDER_CHANGED, null, 2, null);
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void K0(String facilityCode, String orderId) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(orderId, "orderId");
        Integer numE = w5().W().e();
        this.startTicketSelectForResult.a(MobileOrderTicketSelectActivity.INSTANCE.a(this, facilityCode, numE != null ? numE.intValue() : 0, orderId));
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void M(String facilityCode) {
        C4448t.f(facilityCode, "facilityCode");
        p283v8.d.c(u5(), new ActionCreate[]{t5().i(facilityCode, H.a.SHOW_MAP, false)}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void M0(TokenCallbackData data) {
        C4448t.f(data, "data");
        q5(this, null, null, 3, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void Q(String fullPathUrl) {
        C4448t.f(fullPathUrl, "fullPathUrl");
        startActivityForResult(Companion.b(INSTANCE, this, fullPathUrl, n.c.f51690b, null, null, 24, null), 1003);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void Q0() {
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void S(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC4379j0.b.d(this, updateProfileCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void T(String facilityCode, boolean canOrder) {
        C4448t.f(facilityCode, "facilityCode");
        p283v8.d.c(u5(), new ActionCreate[]{t5().i(facilityCode, H.a.SHOW_FACILITY_DETAIL, canOrder)}, null, null, 6, null);
    }

    @Override // H8.p0
    public View U2() {
        V v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        View viewO = v10.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // H8.p0
    /* JADX INFO: renamed from: Y2, reason: from getter */
    public boolean getNeedFetchWhenMobileOrderCancel() {
        return this.needFetchWhenMobileOrderCancel;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void a() {
        n0.f46936a.b(new b(), new Ka.a() { // from class: w9.v
            @Override // Ka.a
            public final Object invoke() {
                return MobileOrderWebViewActivity.a6(this.f59876a);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void c() {
        startActivityForResult(CreditInfoActivity.Companion.b(CreditInfoActivity.INSTANCE, this, null, 2, null), 1000);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void e() {
        LatLng latlng = X2().getStore().b().getLatlng();
        double d10 = latlng.f29389a;
        final String string = (d10 == 0.0d || latlng.f29390b == 0.0d) ? getString(R$string.mobile_order_on_request_location_failed) : getString(R$string.mobile_order_on_request_location_succeeded, String.valueOf(d10), String.valueOf(latlng.f29390b));
        C4448t.c(string);
        V v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52920z.post(new Runnable() { // from class: w9.s
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderWebViewActivity.d6(this.f59872a, string);
            }
        });
    }

    public void f6() {
        InterfaceC4379j0.b.g(this);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarX5 = x5();
        if (nVarX5 != null) {
            nVarX5.a(this);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void g() {
        p283v8.d.c(u5(), new ActionCreate[]{t5().f()}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void h0(String facilityCode, String hourFrom, String hourTo, String orderId) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(hourFrom, "hourFrom");
        C4448t.f(hourTo, "hourTo");
        C4448t.f(orderId, "orderId");
        p283v8.d.c(u5(), new ActionCreate[]{t5().e(orderId, facilityCode, hourFrom, hourTo)}, null, "ERROR_TAG_DISPATCH_CHECK_CONFLICT", 2, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void i0() {
        h6(this, i0.MOBILE_ORDER_CANCELED, null, 2, null);
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void k(TokenCallbackData data) {
        C4448t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        p5(swid, token2 != null ? token2.getAccessToken() : null);
    }

    public void k6(Context context, FragmentManager fragmentManager) {
        InterfaceC4379j0.b.h(this, context, fragmentManager);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        V v10 = null;
        switch (requestCode) {
            case 1000:
                if (resultCode == -1) {
                    String string = getString(R$string.mobile_order_credit_edit_succeeded_script);
                    C4448t.e(string, "getString(...)");
                    V v11 = this.binding;
                    if (v11 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v11;
                    }
                    v10.f52920z.evaluateJavascript(string, new ValueCallback() { // from class: w9.x
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.F5((String) obj);
                        }
                    });
                    break;
                } else if (resultCode == 0) {
                    String string2 = getString(R$string.mobile_order_credit_edit_failed_script);
                    C4448t.e(string2, "getString(...)");
                    V v12 = this.binding;
                    if (v12 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v12;
                    }
                    v10.f52920z.evaluateJavascript(string2, new ValueCallback() { // from class: w9.y
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.G5((String) obj);
                        }
                    });
                    break;
                }
                break;
            case 1001:
                if (resultCode == -1) {
                    String string3 = getString(R$string.mobile_order_show_facility_detail_next_tapped_script);
                    C4448t.e(string3, "getString(...)");
                    V v13 = this.binding;
                    if (v13 == null) {
                        C4448t.w("binding");
                    } else {
                        v10 = v13;
                    }
                    v10.f52920z.evaluateJavascript(string3, new ValueCallback() { // from class: w9.z
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.H5((String) obj);
                        }
                    });
                }
                break;
            case 1002:
                X5(resultCode == -1 ? p009a8.a.CONFLICTED_AND_PERMIT : p009a8.a.CONFLICTED_AND_REJECT);
                break;
            case 1003:
                Serializable serializableExtra = data != null ? data.getSerializableExtra("key_mobile_order_result") : null;
                i0 i0Var = serializableExtra instanceof i0 ? (i0) serializableExtra : null;
                int i10 = i0Var != null ? c.f45333b[i0Var.ordinal()] : -1;
                if (i10 == 1 || i10 == 2) {
                    g6(i0Var, data.getStringExtra("key_mobile_order_id"));
                    Tb.c<R> cVarF = Tb.c.y(getResources().getInteger(R.integer.config_longAnimTime), TimeUnit.MILLISECONDS).f(new E0());
                    final Ka.l lVar = new Ka.l() { // from class: w9.A
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return MobileOrderWebViewActivity.I5(this.f59823a, (Long) obj);
                        }
                    };
                    cVarF.v(new Xb.b() { // from class: w9.B
                        @Override // Xb.b
                        public final void a(Object obj) {
                            MobileOrderWebViewActivity.J5(lVar, obj);
                        }
                    });
                    break;
                } else if (i10 == 3) {
                    u5().b(new ActionCreate[]{t5().g()}, p283v8.v.FULL_SCREEN, "ERROR_TAG_DISPATCH_UPDATE_ORDER");
                    h6(this, i0Var, null, 2, null);
                    g.f51057a.P0(p009a8.h.HAS_FETCHED);
                    break;
                }
                break;
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (V) f.g(this, R$layout.activity_mobile_order_web_view);
        n nVarX5 = x5();
        if (nVarX5 != null) {
            nVarX5.c(this);
        }
        V v10 = this.binding;
        V v11 = null;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        MobileOrderWebView webView = v10.f52920z;
        C4448t.e(webView, "webView");
        V v12 = this.binding;
        if (v12 == null) {
            C4448t.w("binding");
        } else {
            v11 = v12;
        }
        View viewO = v11.o();
        C4448t.e(viewO, "getRoot(...)");
        p311xa.N.c(webView, viewO);
        androidx.view.D.b(getOnBackPressedDispatcher(), null, false, new Ka.l() { // from class: w9.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.W5(this.f59841a, (B) obj);
            }
        }, 3, null);
        A0.z(A0.k(w5().X(), w5().S(), w5().T()), this, new Ka.l() { // from class: w9.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.M5(this.f59843a, (v) obj);
            }
        });
        A0.z(w5().Y(), this, new Ka.l() { // from class: w9.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.R5(this.f59845a, (q) obj);
            }
        });
        A0.z(w5().U(), this, new Ka.l() { // from class: w9.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.T5(this.f59846a, (MobileOrderConflictReserveInfo) obj);
            }
        });
        A0.z(w5().V(), this, new Ka.l() { // from class: w9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.U5(this.f59874a, (MobileOrderOrderInfo) obj);
            }
        });
        A0.z(w5().f(), this, new Ka.l() { // from class: w9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.V5(this.f59875a, (RequestStatus) obj);
            }
        });
        z5();
        E5();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        g.f51057a.Q0(false);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        w5().a().o(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        w5().a().i(this, this.actionsErrorObserver);
    }

    @Override // H8.p0
    public void t3(X8.t event) {
        C4448t.f(event, "event");
        boolean zA = C4448t.a(event.getOrderId(), v5());
        if (!this.shouldShowErrorContent || !zA) {
            if (zA) {
                return;
            }
            super.t3(event);
        } else {
            V v10 = this.binding;
            if (v10 == null) {
                C4448t.w("binding");
                v10 = null;
            }
            v10.f52920z.reload();
        }
    }

    public final C5482a2 t5() {
        C5482a2 c5482a2 = this.actionCreator;
        if (c5482a2 != null) {
            return c5482a2;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d u5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void v(String orderId) {
        C4448t.f(orderId, "orderId");
        g6(i0.MOBILE_ORDER_ADDED, orderId);
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void v0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC4379j0.b.f(this, updateProfileCallbackData);
    }

    public final MobileOrderScreenStore w5() {
        MobileOrderScreenStore mobileOrderScreenStore = this.sharedStore;
        if (mobileOrderScreenStore != null) {
            return mobileOrderScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // K8.InterfaceC0990v
    public boolean z0(InterfaceC0990v.a launchType, Object launchInfo) {
        C4448t.f(launchType, "launchType");
        C4448t.f(launchInfo, "launchInfo");
        if (launchType != InterfaceC0990v.a.DEEP_LINK_MOBILE_ORDER_DETAIL) {
            return true;
        }
        V v10 = null;
        String str = launchInfo instanceof String ? (String) launchInfo : null;
        boolean zA = str != null ? true ^ C4448t.a(str, v5()) : true;
        if (!zA && this.shouldShowErrorContent) {
            V v11 = this.binding;
            if (v11 == null) {
                C4448t.w("binding");
            } else {
                v10 = v11;
            }
            v10.f52920z.reload();
        }
        return zA;
    }

    /* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
            V v10 = mobileOrderWebViewActivity.binding;
            if (v10 == null) {
                C4448t.w("binding");
                v10 = null;
            }
            v10.f52920z.evaluateJavascript(str, new ValueCallback() { // from class: w9.g0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MobileOrderWebViewActivity.b.e((String) obj);
                }
            });
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (state == P.PermanentFailure || state == P.Initializing) {
                final String string = MobileOrderWebViewActivity.this.getString(R$string.mobile_order_request_access_token_failed_script);
                C4448t.e(string, "getString(...)");
                V v10 = MobileOrderWebViewActivity.this.binding;
                if (v10 == null) {
                    C4448t.w("binding");
                    v10 = null;
                }
                MobileOrderWebView mobileOrderWebView = v10.f52920z;
                final MobileOrderWebViewActivity mobileOrderWebViewActivity = MobileOrderWebViewActivity.this;
                mobileOrderWebView.post(new Runnable() { // from class: w9.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MobileOrderWebViewActivity.b.d(mobileOrderWebViewActivity, string);
                    }
                });
                MobileOrderWebViewActivity mobileOrderWebViewActivity2 = MobileOrderWebViewActivity.this;
                FragmentManager supportFragmentManager = mobileOrderWebViewActivity2.getSupportFragmentManager();
                C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                mobileOrderWebViewActivity2.k6(mobileOrderWebViewActivity2, supportFragmentManager);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(String str) {
    }
}
