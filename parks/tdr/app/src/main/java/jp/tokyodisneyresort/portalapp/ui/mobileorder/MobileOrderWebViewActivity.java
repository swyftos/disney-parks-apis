package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import A8.H;
import B8.b;
import D8.LocationState;
import I8.q0;
import Ka.p;
import L8.InterfaceC0380v;
import L8.h0;
import T7.h;
import U7.C1960z0;
import U7.M;
import U7.l1;
import U7.q1;
import U7.t1;
import U7.y0;
import Ua.s;
import Y8.t;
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
import androidx.activity.B;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import com.google.android.gms.maps.model.LatLng;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.l0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p068wa.C1682t;
import p068wa.D;
import p070x8.P1;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;
import p079za.v;
import v7.f;
import x7.V;

/* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003\u008a\u00016B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0006J#\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001f\u0010\u0006J)\u0010%\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010/J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0006J\u000f\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0006J\u000f\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\u0006J\u0017\u00108\u001a\u00020\n2\u0006\u0010$\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\n2\u0006\u0010$\u001a\u000207H\u0016¢\u0006\u0004\b:\u00109J\u001f\u0010=\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ/\u0010F\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010L\u001a\u00020;2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bN\u0010/J\u000f\u0010O\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010\u0006J\u0017\u0010P\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bP\u0010/J\u001f\u0010Q\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010\fR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010p\u001a\u00020;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001d\u0010t\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010q\u001a\u0004\br\u0010sR\u0016\u0010v\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010kR\u001d\u0010{\u001a\u0004\u0018\u00010w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010q\u001a\u0004\by\u0010zR\u001d\u0010E\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010q\u001a\u0004\b|\u0010sR\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bk\u0010\u0083\u0001R\u001e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008b\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;", "LL8/v;", "Ljp/tokyodisneyresort/portalapp/utils/h0;", "<init>", "()V", "", "swId", "accessToken", "Lza/G;", "r5", "(Ljava/lang/String;Ljava/lang/String;)V", "Lb8/a;", "result", "Z5", "(Lb8/a;)V", "B5", "k6", "M5", "LL8/h0;", "resultType", "addedOrderId", "i6", "(LL8/h0;Ljava/lang/String;)V", "G5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "y0", "facilityCode", "P", "(Ljava/lang/String;)V", "fullPathUrl", "S", "g", "c", "Q0", "e", "a", "Lcom/disney/id/android/TokenCallbackData;", "j", "(Lcom/disney/id/android/TokenCallbackData;)V", "N0", "", "canOrder", "X", "(Ljava/lang/String;Z)V", "LY8/t;", "event", "u3", "(LY8/t;)V", "hourFrom", "hourTo", "orderId", "f0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "LL8/v$a;", "launchType", "", "launchInfo", "J", "(LL8/v$a;Ljava/lang/Object;)Z", "I0", "g0", "u", "K0", "Lw8/d;", "F", "Lw8/d;", "w5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "y5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;)V", "sharedStore", "Lx8/P1;", "H", "Lx8/P1;", "v5", "()Lx8/P1;", "setActionCreator", "(Lx8/P1;)V", "actionCreator", "I", "Z", "Z2", "()Z", "setNeedFetchWhenMobileOrderCancel", "(Z)V", "needFetchWhenMobileOrderCancel", "Lza/k;", "A5", "()Ljava/lang/String;", "url", "V", "shouldShowErrorContent", "Lta/n;", "W", "z5", "()Lta/n;", "transitionType", "x5", "Lx7/V;", "Y", "Lx7/V;", "binding", "Landroidx/lifecycle/u;", "LB8/b;", "Landroidx/lifecycle/u;", "actionsErrorObserver", "Lc/c;", "i0", "Lc/c;", "startTicketSelectForResult", "j0", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MobileOrderWebViewActivity extends q0 implements MobileOrderWebView.a, InterfaceC0380v, InterfaceC1284h0 {

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public MobileOrderScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public P1 actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean needFetchWhenMobileOrderCancel;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private V binding;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k url = l.a(new Ka.a() { // from class: x9.D
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderWebViewActivity.q6(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: x9.O
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderWebViewActivity.p6(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k orderId = l.a(new Ka.a() { // from class: x9.Y
        @Override // Ka.a
        public final Object invoke() {
            return MobileOrderWebViewActivity.b6(this.a);
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final u<B8.b> actionsErrorObserver = new u() { // from class: x9.Z
        public final void b(Object obj) {
            MobileOrderWebViewActivity.o5(this.a, (b) obj);
        }
    };

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final c.c<Intent> startTicketSelectForResult = registerForActivityResult(new d.d(), new c.b() { // from class: x9.a0
        public final void a(Object obj) {
            MobileOrderWebViewActivity.n6(this.a, (c.a) obj);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "Lta/n;", "transitionType", "orderId", "facilityCode", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Lta/n;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "MOBILE_ORDER_DETAIL_URL_ID_FORMAT", "Ljava/lang/String;", "MOBILE_ORDER_DETAIL_FACILITY_CODE_FORMAT", "KEY_SITEID_TYPE", "KEY_TRANSITION_TYPE", "KEY_MOBILE_ORDER_ID", "", "REQUEST_CODE_CREDIT_INFO", "I", "REQUEST_CODE_FACILITY_DETAIL", "REQUEST_CODE_CHECK_CONFLICT", "REQUEST_CODE_START_MODAL_WEB_VIEW", "KEY_MOBILE_ORDER_RESULT", "MOBILE_ORDER_STORE_URL", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, n nVar, String str2, String str3, int i, Object obj) {
            if ((i & 4) != 0) {
                nVar = n.e.b;
            }
            return companion.a(context, str, nVar, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
        }

        public final Intent a(Context context, String url, n transitionType, String orderId, String facilityCode) {
            C1346t.f(context, "context");
            C1346t.f(url, "url");
            C1346t.f(transitionType, "transitionType");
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
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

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
            a = iArr;
            int[] iArr2 = new int[h0.values().length];
            try {
                iArr2[h0.MOBILE_ORDER_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[h0.MOBILE_ORDER_CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[h0.MOBILE_ORDER_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ MobileOrderWebViewActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, MobileOrderWebViewActivity mobileOrderWebViewActivity) {
            this.a = view;
            this.b = mobileOrderWebViewActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            V v2 = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            V v3 = this.b.binding;
            if (v3 == null) {
                C1346t.w("binding");
            } else {
                v2 = v3;
            }
            v2.z.reload();
        }
    }

    private final String A5() {
        return (String) this.url.getValue();
    }

    private final void B5() {
        String strA5 = A5();
        V v = null;
        Uri uri = strA5 != null ? Uri.parse(strA5) : null;
        V v2 = this.binding;
        if (v2 == null) {
            C1346t.w("binding");
            v2 = null;
        }
        MobileOrderWebView webView = v2.z;
        C1346t.e(webView, "webView");
        t1.b(webView);
        V v3 = this.binding;
        if (v3 == null) {
            C1346t.w("binding");
            v3 = null;
        }
        MobileOrderWebView mobileOrderWebView = v3.z;
        mobileOrderWebView.setListener(this);
        D d2 = new D();
        if (uri != null) {
            d2.D(l1.k(uri));
            d2.C(l1.g(uri));
        }
        d2.A(new Ka.a() { // from class: x9.M
            @Override // Ka.a
            public final Object invoke() {
                return MobileOrderWebViewActivity.C5(this.a);
            }
        });
        d2.u(new Ka.a() { // from class: x9.N
            @Override // Ka.a
            public final Object invoke() {
                return MobileOrderWebViewActivity.D5(this.a);
            }
        });
        d2.v(new Ka.l() { // from class: x9.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.E5(this.a, (String) obj);
            }
        });
        mobileOrderWebView.setWebViewClient(d2);
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: x9.Q
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderWebViewActivity.F5(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        mobileOrderWebView.setWebChromeClient(c1682t);
        V v4 = this.binding;
        if (v4 == null) {
            C1346t.w("binding");
            v4 = null;
        }
        Button retry = v4.w.d;
        C1346t.e(retry, "retry");
        retry.setOnClickListener(new d(retry, this));
        if (uri != null) {
            String strB = l1.b(uri);
            if (s.T(strB, "pid=store", false, 2, null)) {
                f fVar = f.a;
                if (fVar.d0()) {
                    finish();
                } else {
                    fVar.Q0(true);
                    V v5 = this.binding;
                    if (v5 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v5;
                    }
                    v.z.loadUrl(strB);
                }
            } else {
                V v6 = this.binding;
                if (v6 == null) {
                    C1346t.w("binding");
                } else {
                    v = v6;
                }
                v.z.loadUrl(strB);
            }
            k6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C5(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        mobileOrderWebViewActivity.shouldShowErrorContent = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D5(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        mobileOrderWebViewActivity.shouldShowErrorContent = true;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public static final G E5(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v = mobileOrderWebViewActivity.binding;
        V v2 = null;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.x.setProgress(0);
        V v3 = mobileOrderWebViewActivity.binding;
        if (v3 == null) {
            C1346t.w("binding");
            v3 = null;
        }
        ProgressBar progressBar = v3.x;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(8);
        V v4 = mobileOrderWebViewActivity.binding;
        if (v4 == null) {
            C1346t.w("binding");
            v4 = null;
        }
        MobileOrderWebView webView = v4.z;
        C1346t.e(webView, "webView");
        webView.setVisibility(!mobileOrderWebViewActivity.shouldShowErrorContent ? 0 : 8);
        V v5 = mobileOrderWebViewActivity.binding;
        if (v5 == null) {
            C1346t.w("binding");
            v5 = null;
        }
        RelativeLayout relativeLayoutB = v5.w.b();
        C1346t.e(relativeLayoutB, "getRoot(...)");
        relativeLayoutB.setVisibility(mobileOrderWebViewActivity.shouldShowErrorContent ? 0 : 8);
        V v6 = mobileOrderWebViewActivity.binding;
        if (v6 == null) {
            C1346t.w("binding");
        } else {
            v2 = v6;
        }
        Toolbar toolbar = v2.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setVisibility(mobileOrderWebViewActivity.shouldShowErrorContent ? 0 : 8);
        f.a.Q0(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(MobileOrderWebViewActivity mobileOrderWebViewActivity, int i, int i2) {
        V v = mobileOrderWebViewActivity.binding;
        V v2 = null;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        ProgressBar progressBar = v.x;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(i < i2 ? 0 : 8);
        V v3 = mobileOrderWebViewActivity.binding;
        if (v3 == null) {
            C1346t.w("binding");
        } else {
            v2 = v3;
        }
        v2.x.setProgress(i);
        return G.a;
    }

    private final void G5() throws IOException {
        String strA;
        String str;
        String strX5 = x5();
        if (strX5 == null || (strA = s.H(y0.a(O7.y0.I), "${orderId}", strX5, false, 4, null)) == null) {
            strA = y0.a(O7.y0.I);
        }
        String strA5 = A5();
        if (C1346t.a(strA5, y0.a(O7.y0.J))) {
            str = "DisneyMobileOrder_StoreSelect";
        } else if (C1346t.a(strA5, y0.a(O7.y0.H))) {
            str = "DisneyMobileOrder_TimeSelect";
        } else {
            if (!C1346t.a(strA5, strA)) {
                String strA6 = A5();
                if (strA6 != null) {
                    p066w8.d.c(w5(), new ActionCreate[]{v5().h(strA6)}, null, null, 6, null);
                    return;
                }
                return;
            }
            str = "DisneyMobileOrder_Detail";
        }
        X2().w1(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5(MobileOrderWebViewActivity mobileOrderWebViewActivity, Long l) {
        mobileOrderWebViewActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void M5() {
        String string = getString(R.string.mobile_order_on_android_button_selected_script);
        C1346t.e(string, "getString(...)");
        V v = this.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.evaluateJavascript(string, new ValueCallback() { // from class: x9.I
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.N5((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity] */
    /* JADX WARN: Type inference failed for: r4v3, types: [jp.tokyodisneyresort.portalapp.ui.details.DetailActivity$a] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.content.Context, androidx.activity.ComponentActivity] */
    /* JADX WARN: Type inference failed for: r5v6 */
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
    public static final G O5(MobileOrderWebViewActivity mobileOrderWebViewActivity, v vVar) {
        ?? r1;
        ?? r5;
        C1346t.f(vVar, "<destruct>");
        Restaurant restaurant = (Restaurant) vVar.a();
        H.a aVar = (H.a) vVar.b();
        Boolean bool = (Boolean) vVar.c();
        if (aVar != null && bool != null) {
            int i = c.a[aVar.ordinal()];
            V v = null;
            if (i == 1) {
                ?? r2 = mobileOrderWebViewActivity;
                if (restaurant != null) {
                    String string = r2.getString(R.string.mobile_order_show_map_script_succeeded);
                    C1346t.e(string, "getString(...)");
                    V v2 = ((MobileOrderWebViewActivity) r2).binding;
                    if (v2 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v2;
                    }
                    v.z.evaluateJavascript(string, new ValueCallback() { // from class: x9.C
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.P5((String) obj);
                        }
                    });
                    r2.startActivity(DetailMapActivity.INSTANCE.a(r2, restaurant.getId(), h.e, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? n.e.b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
                    r1 = r2;
                } else {
                    String string2 = r2.getString(R.string.mobile_order_show_map_script_failed);
                    C1346t.e(string2, "getString(...)");
                    V v3 = ((MobileOrderWebViewActivity) r2).binding;
                    if (v3 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v3;
                    }
                    v.z.evaluateJavascript(string2, new ValueCallback() { // from class: x9.E
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.Q5((String) obj);
                        }
                    });
                    r1 = r2;
                }
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (restaurant != null) {
                    String string3 = mobileOrderWebViewActivity.getString(R.string.mobile_order_show_facility_detail_succeeded_script);
                    C1346t.e(string3, "getString(...)");
                    V v4 = ((MobileOrderWebViewActivity) mobileOrderWebViewActivity).binding;
                    if (v4 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v4;
                    }
                    v.z.evaluateJavascript(string3, new ValueCallback() { // from class: x9.F
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.R5((String) obj);
                        }
                    });
                    ?? r6 = mobileOrderWebViewActivity;
                    r6.startActivityForResult(DetailActivity.INSTANCE.a(r6, restaurant.getId(), h.e, false, null, bool.booleanValue(), true, n.c.b), 1001);
                    r5 = r6;
                } else {
                    ?? r3 = mobileOrderWebViewActivity;
                    String string4 = r3.getString(R.string.mobile_order_show_facility_detail_failed_script);
                    C1346t.e(string4, "getString(...)");
                    V v5 = ((MobileOrderWebViewActivity) r3).binding;
                    if (v5 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v5;
                    }
                    v.z.evaluateJavascript(string4, new ValueCallback() { // from class: x9.G
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.S5((String) obj);
                        }
                    });
                    r1 = r3;
                }
                p066w8.d.c(r5.w5(), new ActionCreate[]{r5.v5().j()}, null, null, 6, null);
            }
            r5 = r1;
            p066w8.d.c(r5.w5(), new ActionCreate[]{r5.v5().j()}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G T5(MobileOrderWebViewActivity mobileOrderWebViewActivity, q qVar) {
        C1346t.f(qVar, "<destruct>");
        Boolean bool = (Boolean) qVar.a();
        bool.booleanValue();
        Boolean bool2 = (Boolean) qVar.b();
        bool2.booleanValue();
        String string = mobileOrderWebViewActivity.getString(R.string.mobile_order_request_entrance_park_script, bool, bool2);
        C1346t.e(string, "getString(...)");
        V v = mobileOrderWebViewActivity.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.evaluateJavascript(string, new ValueCallback() { // from class: x9.V
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.U5((String) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G V5(MobileOrderWebViewActivity mobileOrderWebViewActivity, b8.b it) {
        C1346t.f(it, "it");
        if (it.e() == null) {
            mobileOrderWebViewActivity.Z5(b8.a.e);
        } else if (it.a().isEmpty() || it.b() == null || it.c() == null) {
            mobileOrderWebViewActivity.Z5(b8.a.b);
        } else {
            mobileOrderWebViewActivity.startActivityForResult(MobileOrderConflictActivity.INSTANCE.a(mobileOrderWebViewActivity, it.d(), it.e().a4(), it.b(), it.c()), 1002);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W5(MobileOrderWebViewActivity mobileOrderWebViewActivity, MobileOrderOrderInfo mobileOrderOrderInfo) {
        mobileOrderWebViewActivity.X2().w1("DisneyMobileOrder_Detail");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X5(MobileOrderWebViewActivity mobileOrderWebViewActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        p066w8.s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        p066w8.u uVar = p066w8.u.FULL_SCREEN;
        if (displayType == uVar && progress == p066w8.s.REQUESTING) {
            mobileOrderWebViewActivity.x4(mobileOrderWebViewActivity);
        } else if (displayType == uVar && progress == p066w8.s.SUCCEEDED) {
            mobileOrderWebViewActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y5(MobileOrderWebViewActivity mobileOrderWebViewActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        mobileOrderWebViewActivity.M5();
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z5(b8.a result) {
        String string = result == b8.a.e ? getString(R.string.mobile_order_show_conflict_script_failed) : getString(R.string.mobile_order_show_conflict_script_succeed, Integer.valueOf(result.b()));
        C1346t.c(string);
        V v = this.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.evaluateJavascript(string, new ValueCallback() { // from class: x9.K
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.a6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String b6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        return mobileOrderWebViewActivity.getIntent().getStringExtra("key_mobile_order_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        mobileOrderWebViewActivity.h6();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d6(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v = mobileOrderWebViewActivity.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.evaluateJavascript(str, new ValueCallback() { // from class: x9.J
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.e6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f6(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v = mobileOrderWebViewActivity.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.evaluateJavascript(str, new ValueCallback() { // from class: x9.L
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.g6((String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i6(h0 resultType, String addedOrderId) {
        Intent intent = new Intent();
        intent.putExtra("key_mobile_order_result", resultType);
        if (addedOrderId != null) {
            intent.putExtra("key_mobile_order_id", addedOrderId);
        }
        setResult(-1, intent);
    }

    static /* synthetic */ void j6(MobileOrderWebViewActivity mobileOrderWebViewActivity, h0 h0Var, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        mobileOrderWebViewActivity.i6(h0Var, str);
    }

    private final void k6() {
        V v = this.binding;
        V v2 = null;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.y.x(R.menu.toolbar_close_button_right);
        V v3 = this.binding;
        if (v3 == null) {
            C1346t.w("binding");
        } else {
            v2 = v3;
        }
        v2.y.setOnMenuItemClickListener(new Toolbar.h() { // from class: x9.X
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return MobileOrderWebViewActivity.l6(this.a, menuItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l6(MobileOrderWebViewActivity mobileOrderWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        mobileOrderWebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void n6(MobileOrderWebViewActivity mobileOrderWebViewActivity, c.a it) {
        String string;
        C1346t.f(it, "it");
        mobileOrderWebViewActivity.o();
        V v = null;
        if (it.b() == -1) {
            Intent intentA = it.a();
            ArrayList<String> stringArrayListExtra = intentA != null ? intentA.getStringArrayListExtra("key_result_selected_tickets") : null;
            p066w8.d.c(mobileOrderWebViewActivity.w5(), new ActionCreate[]{mobileOrderWebViewActivity.v5().k(stringArrayListExtra != null ? stringArrayListExtra.size() : 0)}, null, null, 6, null);
            String strV0 = stringArrayListExtra != null ? C1321q.v0(stringArrayListExtra, ",", null, null, 0, null, null, 62, null) : null;
            string = (strV0 == null || s.i0(strV0)) ? mobileOrderWebViewActivity.getString(R.string.mobile_order_show_ticket_select_failed_script) : mobileOrderWebViewActivity.getString(R.string.mobile_order_show_ticket_select_succeed_script, strV0);
        } else {
            string = mobileOrderWebViewActivity.getString(R.string.mobile_order_show_ticket_select_failed_script);
        }
        C1346t.c(string);
        V v2 = mobileOrderWebViewActivity.binding;
        if (v2 == null) {
            C1346t.w("binding");
        } else {
            v = v2;
        }
        v.z.evaluateJavascript(string, new ValueCallback() { // from class: x9.U
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.o6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void o5(final MobileOrderWebViewActivity mobileOrderWebViewActivity, final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        mobileOrderWebViewActivity.o();
        String errorTag = actionError.getErrorTag();
        if (C1346t.a(errorTag, "ERROR_TAG_DISPATCH_CHECK_CONFLICT")) {
            mobileOrderWebViewActivity.Z5(b8.a.e);
        } else if (C1346t.a(errorTag, "ERROR_TAG_DISPATCH_UPDATE_ORDER")) {
            K.s(mobileOrderWebViewActivity, actionError.getError(), new Ka.a() { // from class: x9.S
                @Override // Ka.a
                public final Object invoke() {
                    return MobileOrderWebViewActivity.p5();
                }
            }, new Ka.a() { // from class: x9.T
                @Override // Ka.a
                public final Object invoke() {
                    return MobileOrderWebViewActivity.q5(this.a, actionError);
                }
            }, L.SNACKBAR, null, false, 96, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n p6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        Serializable serializableExtra = mobileOrderWebViewActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(MobileOrderWebViewActivity mobileOrderWebViewActivity, B8.b bVar) {
        p066w8.d dVarW5 = mobileOrderWebViewActivity.w5();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarW5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String q6(MobileOrderWebViewActivity mobileOrderWebViewActivity) {
        return mobileOrderWebViewActivity.getIntent().getStringExtra("site_id_type");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r5(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R.string.mobile_order_request_access_token_failed_script) : getString(R.string.mobile_order_request_access_token_succeeded_script, swId, accessToken);
        C1346t.c(string);
        V v = this.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.post(new Runnable() { // from class: x9.H
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderWebViewActivity.t5(this.a, string);
            }
        });
    }

    static /* synthetic */ void s5(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        mobileOrderWebViewActivity.r5(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t5(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
        V v = mobileOrderWebViewActivity.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.evaluateJavascript(str, new ValueCallback() { // from class: x9.W
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MobileOrderWebViewActivity.u5((String) obj);
            }
        });
    }

    private final String x5() {
        return (String) this.orderId.getValue();
    }

    private final n z5() {
        return (n) this.transitionType.getValue();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void I0(String orderId) {
        C1346t.f(orderId, "orderId");
        j6(this, h0.MOBILE_ORDER_CHANGED, null, 2, null);
        finish();
    }

    @Override // L8.InterfaceC0380v
    public boolean J(InterfaceC0380v.a launchType, Object launchInfo) {
        C1346t.f(launchType, "launchType");
        C1346t.f(launchInfo, "launchInfo");
        if (launchType != InterfaceC0380v.a.DEEP_LINK_MOBILE_ORDER_DETAIL) {
            return true;
        }
        V v = null;
        String str = launchInfo instanceof String ? (String) launchInfo : null;
        boolean zA = str != null ? true ^ C1346t.a(str, x5()) : true;
        if (!zA && this.shouldShowErrorContent) {
            V v2 = this.binding;
            if (v2 == null) {
                C1346t.w("binding");
            } else {
                v = v2;
            }
            v.z.reload();
        }
        return zA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void K0(String facilityCode, String orderId) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(orderId, "orderId");
        Integer num = (Integer) y5().W().e();
        this.startTicketSelectForResult.a(MobileOrderTicketSelectActivity.INSTANCE.a(this, facilityCode, num != null ? num.intValue() : 0, orderId));
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void N0(TokenCallbackData data) {
        C1346t.f(data, "data");
        s5(this, null, null, 3, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void P(String facilityCode) {
        C1346t.f(facilityCode, "facilityCode");
        p066w8.d.c(w5(), new ActionCreate[]{v5().i(facilityCode, H.a.SHOW_MAP, false)}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void Q0() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void S(String fullPathUrl) {
        C1346t.f(fullPathUrl, "fullPathUrl");
        startActivityForResult(Companion.b(INSTANCE, this, fullPathUrl, n.c.b, null, null, 24, null), 1003);
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void W(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.d(this, updateProfileCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void X(String facilityCode, boolean canOrder) {
        C1346t.f(facilityCode, "facilityCode");
        p066w8.d.c(w5(), new ActionCreate[]{v5().i(facilityCode, H.a.SHOW_FACILITY_DETAIL, canOrder)}, null, null, 6, null);
    }

    @Override // I8.q0
    /* JADX INFO: renamed from: Z2, reason: from getter */
    public boolean getNeedFetchWhenMobileOrderCancel() {
        return this.needFetchWhenMobileOrderCancel;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void a() {
        l0.a.b(new b(), new Ka.a() { // from class: x9.v
            @Override // Ka.a
            public final Object invoke() {
                return MobileOrderWebViewActivity.c6(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void c() {
        startActivityForResult(CreditInfoActivity.Companion.b(CreditInfoActivity.INSTANCE, this, null, 2, null), 1000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void e() {
        LatLng latlng = ((LocationState) Y2().getStore().b()).getLatlng();
        double d2 = latlng.a;
        final String string = (d2 == 0.0d || latlng.b == 0.0d) ? getString(R.string.mobile_order_on_request_location_failed) : getString(R.string.mobile_order_on_request_location_succeeded, String.valueOf(d2), String.valueOf(latlng.b));
        C1346t.c(string);
        V v = this.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.post(new Runnable() { // from class: x9.s
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderWebViewActivity.f6(this.a, string);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void f0(String facilityCode, String hourFrom, String hourTo, String orderId) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(hourFrom, "hourFrom");
        C1346t.f(hourTo, "hourTo");
        C1346t.f(orderId, "orderId");
        p066w8.d.c(w5(), new ActionCreate[]{v5().e(orderId, facilityCode, hourFrom, hourTo)}, null, "ERROR_TAG_DISPATCH_CHECK_CONFLICT", 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarZ5 = z5();
        if (nVarZ5 != null) {
            nVarZ5.a(this);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void g() {
        p066w8.d.c(w5(), new ActionCreate[]{v5().f()}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void g0() {
        j6(this, h0.MOBILE_ORDER_CANCELED, null, 2, null);
        finish();
    }

    public void h6() {
        InterfaceC1284h0.b.g(this);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void j(TokenCallbackData data) {
        C1346t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        r5(swid, token2 != null ? token2.getAccessToken() : null);
    }

    public void m6(Context context, FragmentManager fragmentManager) {
        InterfaceC1284h0.b.h(this, context, fragmentManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        V v = null;
        switch (requestCode) {
            case 1000:
                if (resultCode == -1) {
                    String string = getString(R.string.mobile_order_credit_edit_succeeded_script);
                    C1346t.e(string, "getString(...)");
                    V v2 = this.binding;
                    if (v2 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v2;
                    }
                    v.z.evaluateJavascript(string, new ValueCallback() { // from class: x9.x
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.H5((String) obj);
                        }
                    });
                    break;
                } else if (resultCode == 0) {
                    String string2 = getString(R.string.mobile_order_credit_edit_failed_script);
                    C1346t.e(string2, "getString(...)");
                    V v3 = this.binding;
                    if (v3 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v3;
                    }
                    v.z.evaluateJavascript(string2, new ValueCallback() { // from class: x9.y
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.I5((String) obj);
                        }
                    });
                    break;
                }
                break;
            case 1001:
                if (resultCode == -1) {
                    String string3 = getString(R.string.mobile_order_show_facility_detail_next_tapped_script);
                    C1346t.e(string3, "getString(...)");
                    V v4 = this.binding;
                    if (v4 == null) {
                        C1346t.w("binding");
                    } else {
                        v = v4;
                    }
                    v.z.evaluateJavascript(string3, new ValueCallback() { // from class: x9.z
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            MobileOrderWebViewActivity.J5((String) obj);
                        }
                    });
                }
                break;
            case 1002:
                Z5(resultCode == -1 ? b8.a.c : b8.a.d);
                break;
            case 1003:
                Serializable serializableExtra = data != null ? data.getSerializableExtra("key_mobile_order_result") : null;
                h0 h0Var = serializableExtra instanceof h0 ? (h0) serializableExtra : null;
                int i = h0Var != null ? c.b[h0Var.ordinal()] : -1;
                if (i == 1 || i == 2) {
                    i6(h0Var, data.getStringExtra("key_mobile_order_id"));
                    Tb.c<R> cVarF = Tb.c.y(getResources().getInteger(android.R.integer.config_longAnimTime), TimeUnit.MILLISECONDS).f(new C0());
                    final Ka.l lVar = new Ka.l() { // from class: x9.A
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return MobileOrderWebViewActivity.K5(this.a, (Long) obj);
                        }
                    };
                    cVarF.v(new Xb.b() { // from class: x9.B
                        @Override // Xb.b
                        public final void a(Object obj) {
                            MobileOrderWebViewActivity.L5(lVar, obj);
                        }
                    });
                    break;
                } else if (i == 3) {
                    w5().b(new ActionCreate[]{v5().g()}, p066w8.u.FULL_SCREEN, "ERROR_TAG_DISPATCH_UPDATE_ORDER");
                    j6(this, h0Var, null, 2, null);
                    f.a.P0(b8.h.a);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_mobile_order_web_view);
        n nVarZ5 = z5();
        if (nVarZ5 != null) {
            nVarZ5.c(this);
        }
        V v = this.binding;
        ViewDataBinding viewDataBinding = null;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        MobileOrderWebView webView = v.z;
        C1346t.e(webView, "webView");
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 == null) {
            C1346t.w("binding");
        } else {
            viewDataBinding = viewDataBinding2;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        M.c(webView, viewO);
        androidx.activity.D.b(getOnBackPressedDispatcher(), (m) null, false, new Ka.l() { // from class: x9.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.Y5(this.a, (B) obj);
            }
        }, 3, (Object) null);
        C1960z0.z(C1960z0.k(y5().X(), y5().S(), y5().T()), this, new Ka.l() { // from class: x9.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.O5(this.a, (v) obj);
            }
        });
        C1960z0.z(y5().Y(), this, new Ka.l() { // from class: x9.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.T5(this.a, (q) obj);
            }
        });
        C1960z0.z(y5().U(), this, new Ka.l() { // from class: x9.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.V5(this.a, (b8.b) obj);
            }
        });
        C1960z0.z(y5().V(), this, new Ka.l() { // from class: x9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.W5(this.a, (MobileOrderOrderInfo) obj);
            }
        });
        C1960z0.z(y5().f(), this, new Ka.l() { // from class: x9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderWebViewActivity.X5(this.a, (RequestStatus) obj);
            }
        });
        B5();
        G5();
    }

    protected void onDestroy() {
        super.onDestroy();
        f.a.Q0(false);
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        y5().a().o(this);
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        y5().a().i(this, this.actionsErrorObserver);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void t0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.f(this, updateProfileCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void u(String orderId) {
        C1346t.f(orderId, "orderId");
        i6(h0.MOBILE_ORDER_ADDED, orderId);
        finish();
    }

    @Override // I8.q0
    public void u3(t event) {
        C1346t.f(event, "event");
        boolean zA = C1346t.a(event.getOrderId(), x5());
        if (!this.shouldShowErrorContent || !zA) {
            if (zA) {
                return;
            }
            super.u3(event);
        } else {
            V v = this.binding;
            if (v == null) {
                C1346t.w("binding");
                v = null;
            }
            v.z.reload();
        }
    }

    public final P1 v5() {
        P1 p1 = this.actionCreator;
        if (p1 != null) {
            return p1;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d w5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView.a
    public void y0() {
        final String string = getString(R.string.mobile_order_request_language_script, B7.a.a.k(this));
        C1346t.e(string, "getString(...)");
        V v = this.binding;
        if (v == null) {
            C1346t.w("binding");
            v = null;
        }
        v.z.post(new Runnable() { // from class: x9.w
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderWebViewActivity.d6(this.a, string);
            }
        });
    }

    public final MobileOrderScreenStore y5() {
        MobileOrderScreenStore mobileOrderScreenStore = this.sharedStore;
        if (mobileOrderScreenStore != null) {
            return mobileOrderScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    /* JADX INFO: compiled from: MobileOrderWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(MobileOrderWebViewActivity mobileOrderWebViewActivity, String str) {
            V v = mobileOrderWebViewActivity.binding;
            if (v == null) {
                C1346t.w("binding");
                v = null;
            }
            v.z.evaluateJavascript(str, new ValueCallback() { // from class: x9.g0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MobileOrderWebViewActivity.b.e((String) obj);
                }
            });
        }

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
        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d || state == P.a) {
                final String string = MobileOrderWebViewActivity.this.getString(R.string.mobile_order_request_access_token_failed_script);
                C1346t.e(string, "getString(...)");
                V v = MobileOrderWebViewActivity.this.binding;
                if (v == null) {
                    C1346t.w("binding");
                    v = null;
                }
                MobileOrderWebView mobileOrderWebView = v.z;
                final MobileOrderWebViewActivity mobileOrderWebViewActivity = MobileOrderWebViewActivity.this;
                mobileOrderWebView.post(new Runnable() { // from class: x9.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MobileOrderWebViewActivity.b.d(mobileOrderWebViewActivity, string);
                    }
                });
                androidx.fragment.app.u uVar = MobileOrderWebViewActivity.this;
                FragmentManager supportFragmentManager = uVar.getSupportFragmentManager();
                C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                uVar.m6(uVar, supportFragmentManager);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u5(String str) {
    }
}
