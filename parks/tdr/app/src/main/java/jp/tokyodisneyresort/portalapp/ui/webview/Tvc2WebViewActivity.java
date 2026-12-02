package jp.tokyodisneyresort.portalapp.ui.webview;

import B8.b;
import D8.User;
import I8.q0;
import Ka.p;
import L8.Y;
import O7.y0;
import U7.C1960z0;
import U7.l1;
import U7.t1;
import Ua.s;
import Y8.ShowBeforeLoginDialogEvent;
import Z7.g;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.f;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.l0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p068wa.C1682t;
import p068wa.D;
import p068wa.P0;
import p070x8.O3;
import p079za.G;
import p079za.k;
import p079za.l;
import w7.V;

/* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002%\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010I\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010I\u001a\u0004\b]\u0010KR\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010I\u001a\u0004\ba\u0010bR\u0016\u0010f\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010eR\u001d\u0010j\u001a\u0004\u0018\u00010g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010I\u001a\u0004\bh\u0010iR\u001d\u0010o\u001a\u0004\u0018\u00010k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010I\u001a\u0004\bm\u0010nR\u001d\u0010s\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010I\u001a\u0004\bq\u0010rR\u001d\u0010v\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010I\u001a\u0004\bu\u0010rR\u001d\u0010y\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010I\u001a\u0004\bx\u0010rR\u001b\u0010}\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010I\u001a\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "Ljp/tokyodisneyresort/portalapp/utils/h0;", "<init>", "()V", "Lza/G;", "D5", "", "url", "P5", "(Ljava/lang/String;)V", "swId", "accessToken", "f5", "(Ljava/lang/String;Ljava/lang/String;)V", "k5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "receiptNo", "c0", "x", "Q", "B", "A", "b", "i0", "s", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;", "type", "i", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;)V", "Lcom/disney/id/android/TokenCallbackData;", "data", "j", "(Lcom/disney/id/android/TokenCallbackData;)V", "N0", "Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "y5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;)V", "store", "Lx8/O3;", "G", "Lx8/O3;", "o5", "()Lx8/O3;", "setActionCreator", "(Lx8/O3;)V", "actionCreator", "Lw8/d;", "H", "Lw8/d;", "q5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Landroid/widget/RelativeLayout;", "I", "Lza/k;", "p5", "()Landroid/widget/RelativeLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "J", "z5", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroid/widget/ProgressBar;", "V", "u5", "()Landroid/widget/ProgressBar;", "progressBar", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;", "W", "C5", "()Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;", "webView", "X", "r5", "errorContent", "Landroid/widget/Button;", "Y", "w5", "()Landroid/widget/Button;", "retry", "", "Z", "shouldShowErrorContent", "LO7/y0;", "x5", "()LO7/y0;", "siteId", "Ljava/util/Date;", "j0", "B5", "()Ljava/util/Date;", "useDate", "k0", "s5", "()Ljava/lang/String;", "facilityCode", "l0", "A5", "tvc2RequestedUrl", "m0", "v5", "reservationUrl", "n0", "t5", "()Z", "fromDebugRoom", "Landroid/content/Intent;", "o0", "Landroid/content/Intent;", "resultIntent", "p0", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Tvc2WebViewActivity extends q0 implements Tvc2WebView.c, InterfaceC1284h0 {

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashMap<String, String> q0;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public Tvc2WebViewScreenStore store;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public O3 actionCreator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private Intent resultIntent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k container = C1287j.d(this, R.id.container);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k toolbar = C1287j.d(this, R.id.toolbar);

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k progressBar = C1287j.d(this, R.id.progress_bar);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k webView = C1287j.d(this, R.id.web_view);

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k errorContent = C1287j.d(this, R.id.error_content);

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final k retry = C1287j.d(this, R.id.retry);

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final k siteId = l.a(new Ka.a() { // from class: wa.k1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.a6(this.a);
        }
    });

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final k useDate = l.a(new Ka.a() { // from class: wa.l1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.c6(this.a);
        }
    });

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final k facilityCode = l.a(new Ka.a() { // from class: wa.m1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.j5(this.a);
        }
    });

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final k tvc2RequestedUrl = l.a(new Ka.a() { // from class: wa.n1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.b6(this.a);
        }
    });

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final k reservationUrl = l.a(new Ka.a() { // from class: wa.o1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.Y5(this.a);
        }
    });

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final k fromDebugRoom = l.a(new Ka.a() { // from class: wa.p1
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(Tvc2WebViewActivity.n5(this.a));
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0016¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LO7/y0;", "siteIdType", "Ljava/util/Date;", "useDate", "", "facilityCode", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LO7/y0;Ljava/util/Date;Ljava/lang/String;)Landroid/content/Intent;", "reservationUrl", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "url", "d", "(Landroid/content/Context;Ljava/lang/String;LO7/y0;)Landroid/content/Intent;", "KEY_SITE_ID", "Ljava/lang/String;", "KEY_USE_DATE", "KEY_FACILITY_CODE", "KEY_RESERVATION_URL", "KEY_TVC2_REQUESTED_URL", "", "ACTIVITY_FINISH_DELAY", "J", "KEY_RESULT_NEW_RESERVATION_RECEIPT_NO", "KEY_RESULT_TICKET_CHANGE_RECEIPT_NO", "KEY_RESULT_DID_CANCEL", "KEY_FROM_DEBUG_ROOM", "debugUrl", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, y0 y0Var, Date date, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                date = null;
            }
            if ((i & 8) != 0) {
                str = null;
            }
            return companion.a(context, y0Var, date, str);
        }

        public final Intent a(Context context, y0 siteIdType, Date useDate, String facilityCode) {
            C1346t.f(context, "context");
            C1346t.f(siteIdType, "siteIdType");
            Intent intent = new Intent(context, (Class<?>) Tvc2WebViewActivity.class);
            intent.putExtra("key_site_id", (Serializable) siteIdType);
            intent.putExtra("key_use_date", useDate);
            intent.putExtra("key_facility_code", facilityCode);
            return intent;
        }

        public final Intent c(Context context, String reservationUrl) {
            C1346t.f(context, "context");
            C1346t.f(reservationUrl, "reservationUrl");
            Intent intent = new Intent(context, (Class<?>) Tvc2WebViewActivity.class);
            intent.putExtra("key_reservation_url", reservationUrl);
            return intent;
        }

        public final Intent d(Context context, String url, y0 siteIdType) {
            C1346t.f(context, "context");
            C1346t.f(url, "url");
            Intent intent = new Intent(context, (Class<?>) Tvc2WebViewActivity.class);
            intent.putExtra("key_tvc2_requested_url", url);
            intent.putExtra("key_site_id", (Serializable) siteIdType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {
        public b() {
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
        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d || state == P.a) {
                u uVar = Tvc2WebViewActivity.this;
                FragmentManager supportFragmentManager = uVar.getSupportFragmentManager();
                C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                uVar.Z5(uVar, supportFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Tvc2WebView.b.values().length];
            try {
                iArr[Tvc2WebView.b.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Tvc2WebView.b.CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Tvc2WebView.b.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ String b;

        public d(String str) {
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (Tvc2WebViewActivity.this.C5().canGoBack()) {
                Tvc2WebViewActivity.this.C5().reload();
            } else {
                Tvc2WebViewActivity.this.P5(this.b);
            }
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        map.put("X-PORTAL-AUTH", "cid1234567890:ctoken1234567890");
        q0 = map;
    }

    private final String A5() {
        return (String) this.tvc2RequestedUrl.getValue();
    }

    private final Date B5() {
        return (Date) this.useDate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Tvc2WebView C5() {
        return (Tvc2WebView) this.webView.getValue();
    }

    private final void D5() {
        String strA;
        if (A5() != null) {
            strA = A5();
        } else if (v5() != null) {
            strA = v5();
        } else if (t5()) {
            strA = "https://172.17.2.229/sp/";
        } else {
            y0 y0VarX5 = x5();
            strA = y0VarX5 != null ? U7.y0.a(y0VarX5) : null;
        }
        if (strA == null) {
            strA = "";
        }
        Uri uri = Uri.parse(strA);
        C1346t.c(uri);
        String strB = l1.b(uri);
        t1.b(C5());
        CookieManager.getInstance().setAcceptThirdPartyCookies(C5(), true);
        final Tvc2WebView tvc2WebViewC5 = C5();
        tvc2WebViewC5.setJsListener(this);
        final D d2 = new D();
        d2.D(l1.k(uri));
        d2.C(l1.g(uri));
        d2.A(new Ka.a() { // from class: wa.V0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.J5(this.a);
            }
        });
        d2.u(new Ka.a() { // from class: wa.W0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.K5(this.a);
            }
        });
        d2.v(new Ka.l() { // from class: wa.X0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.E5(this.a, (String) obj);
            }
        });
        d2.w(new Ka.l() { // from class: wa.Y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.F5(this.a, (String) obj);
            }
        });
        d2.t(new Ka.l() { // from class: wa.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.G5(tvc2WebViewC5, this, (Uri) obj);
            }
        });
        d2.y(new Ka.l() { // from class: wa.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Tvc2WebViewActivity.I5(d2, tvc2WebViewC5, (Uri) obj));
            }
        });
        tvc2WebViewC5.setWebViewClient(d2);
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: wa.c1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Tvc2WebViewActivity.L5(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c1682t.m(new Ka.l() { // from class: wa.d1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.M5(this.a, (String) obj);
            }
        });
        tvc2WebViewC5.setWebChromeClient(c1682t);
        w5().setOnClickListener(new d(strB));
        if (t5()) {
            C5().loadUrl(strB, q0);
            return;
        }
        if (strB.length() == 0) {
            Y yB = Y.INSTANCE.b(new Ka.l() { // from class: wa.e1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Tvc2WebViewActivity.N5(this.a, (Y.a) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: wa.f1
                @Override // Ka.a
                public final Object invoke() {
                    return Tvc2WebViewActivity.O5(this.a);
                }
            });
            yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            P5(strB);
            X2().R1(x5());
            x4(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E5(Tvc2WebViewActivity tvc2WebViewActivity, String str) {
        tvc2WebViewActivity.u5().setProgress(0);
        tvc2WebViewActivity.u5().setVisibility(8);
        tvc2WebViewActivity.C5().setVisibility(!tvc2WebViewActivity.shouldShowErrorContent ? 0 : 8);
        tvc2WebViewActivity.r5().setVisibility(tvc2WebViewActivity.shouldShowErrorContent ? 0 : 8);
        tvc2WebViewActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(Tvc2WebViewActivity tvc2WebViewActivity, String it) {
        C1346t.f(it, "it");
        Iterator it2 = V.a.c(it).iterator();
        while (it2.hasNext()) {
            tvc2WebViewActivity.X2().w1((String) it2.next());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(Tvc2WebView tvc2WebView, final Tvc2WebViewActivity tvc2WebViewActivity, final Uri it) {
        C1346t.f(it, "it");
        P0 p0 = P0.a;
        Context context = tvc2WebView.getContext();
        C1346t.e(context, "getContext(...)");
        p0.n(context, new Ka.a() { // from class: wa.i1
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.H5(this.a, it);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G H5(Tvc2WebViewActivity tvc2WebViewActivity, Uri uri) {
        tvc2WebViewActivity.startActivity(new Intent("android.intent.action.VIEW", uri));
        tvc2WebViewActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I5(D d2, Tvc2WebView tvc2WebView, Uri uri) {
        boolean z;
        C1346t.f(uri, "uri");
        List listN = C1321q.n("itg", "stg1", "stg2", "stg3");
        if (listN != null && listN.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = listN.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (C1346t.a("prd", (String) it.next())) {
                z = true;
                break;
            }
        }
        String strK = l1.k(uri);
        String strG = l1.g(uri);
        if (!z || s.i0(strK) || s.i0(strG)) {
            return false;
        }
        d2.D(l1.k(uri));
        d2.C(l1.g(uri));
        tvc2WebView.loadUrl(l1.b(uri));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.shouldShowErrorContent = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.shouldShowErrorContent = true;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L5(Tvc2WebViewActivity tvc2WebViewActivity, int i, int i2) {
        tvc2WebViewActivity.u5().setVisibility(i < i2 ? 0 : 8);
        tvc2WebViewActivity.u5().setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M5(Tvc2WebViewActivity tvc2WebViewActivity, String title) {
        C1346t.f(title, "title");
        tvc2WebViewActivity.z5().setTitle(title);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G N5(Tvc2WebViewActivity tvc2WebViewActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(tvc2WebViewActivity.getString(R.string.label_web_view_url_not_found_error));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P5(String url) {
        Tvc2WebView tvc2WebViewC5 = C5();
        P0 p0 = P0.a;
        tvc2WebViewC5.loadUrl(p0.f(url, x5(), B5(), s5()), v5() != null ? p0.j() : p0.i(x5(), s5(), B5()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q5(Tvc2WebViewActivity tvc2WebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        tvc2WebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G R5(Tvc2WebViewActivity tvc2WebViewActivity, g it) {
        C1346t.f(it, "it");
        String string = tvc2WebViewActivity.getString(R.string.tvc_callback_on_request_auth_succeeded, it.a(), C1346t.a(it.d(), "NOT_INITIALIZED_TOKEN") ? "" : it.d());
        C1346t.e(string, "getString(...)");
        tvc2WebViewActivity.C5().evaluateJavascript(string, new ValueCallback() { // from class: wa.h1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                Tvc2WebViewActivity.S5((String) obj);
            }
        });
        p066w8.d.c(tvc2WebViewActivity.q5(), new ActionCreate[]{tvc2WebViewActivity.o5().b()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G T5(final Tvc2WebViewActivity tvc2WebViewActivity, final B8.b it) {
        C1346t.f(it, "it");
        tvc2WebViewActivity.o();
        K.s(tvc2WebViewActivity, it.getError(), new Ka.a() { // from class: wa.U0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.V5();
            }
        }, new Ka.a() { // from class: wa.T0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.U5(this.a, it);
            }
        }, L.SNACKBAR, null, false, 96, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U5(Tvc2WebViewActivity tvc2WebViewActivity, B8.b bVar) {
        p066w8.d dVarQ5 = tvc2WebViewActivity.q5();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarQ5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.X5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String Y5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getStringExtra("key_reservation_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final y0 a6(Tvc2WebViewActivity tvc2WebViewActivity) {
        y0 serializableExtra = tvc2WebViewActivity.getIntent().getSerializableExtra("key_site_id");
        if (serializableExtra instanceof y0) {
            return serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String b6(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getStringExtra("key_tvc2_requested_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Date c6(Tvc2WebViewActivity tvc2WebViewActivity) {
        return (Date) tvc2WebViewActivity.getIntent().getSerializableExtra("key_use_date");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f5(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R.string.api_callback_on_request_access_token_failed) : getString(R.string.api_callback_on_request_access_token_succeeded, swId, accessToken);
        C1346t.c(string);
        C5().post(new Runnable() { // from class: wa.S0
            @Override // java.lang.Runnable
            public final void run() {
                Tvc2WebViewActivity.h5(this.a, string);
            }
        });
    }

    static /* synthetic */ void g5(Tvc2WebViewActivity tvc2WebViewActivity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        tvc2WebViewActivity.f5(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h5(Tvc2WebViewActivity tvc2WebViewActivity, String str) {
        tvc2WebViewActivity.C5().evaluateJavascript(str, new ValueCallback() { // from class: wa.j1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                Tvc2WebViewActivity.i5((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String j5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getStringExtra("key_facility_code");
    }

    private final void k5() {
        Tb.c<R> cVarF = Tb.c.y(3000L, TimeUnit.MILLISECONDS).f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: wa.r1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.l5(this.a, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: wa.R0
            @Override // Xb.b
            public final void a(Object obj) {
                Tvc2WebViewActivity.m5(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(Tvc2WebViewActivity tvc2WebViewActivity, Long l) {
        tvc2WebViewActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean n5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getBooleanExtra("key_from_debug_room", false);
    }

    private final RelativeLayout p5() {
        return (RelativeLayout) this.container.getValue();
    }

    private final RelativeLayout r5() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    private final String s5() {
        return (String) this.facilityCode.getValue();
    }

    private final boolean t5() {
        return ((Boolean) this.fromDebugRoom.getValue()).booleanValue();
    }

    private final ProgressBar u5() {
        return (ProgressBar) this.progressBar.getValue();
    }

    private final String v5() {
        return (String) this.reservationUrl.getValue();
    }

    private final Button w5() {
        return (Button) this.retry.getValue();
    }

    private final y0 x5() {
        return (y0) this.siteId.getValue();
    }

    private final OlcToolbar z5() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void A() {
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void B(String receiptNo) {
        C1346t.f(receiptNo, "receiptNo");
        Intent intent = new Intent();
        intent.putExtra("key_result_did_cancel", receiptNo);
        this.resultIntent = intent;
        k5();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void N0(TokenCallbackData data) {
        C1346t.f(data, "data");
        g5(this, null, null, 3, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void Q() {
        Intent intent = new Intent();
        intent.putExtra("key_result_did_cancel", "");
        this.resultIntent = intent;
        k5();
    }

    @Override // I8.q0
    public View V2() {
        return p5();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void W(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.d(this, updateProfileCallbackData);
    }

    public void X5() {
        InterfaceC1284h0.b.g(this);
    }

    public void Z5(Context context, FragmentManager fragmentManager) {
        InterfaceC1284h0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void a() {
        l0.a.b(new b(), new Ka.a() { // from class: wa.g1
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.W5(this.a);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void b() {
        X8.a.a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void c0(String receiptNo) {
        C1346t.f(receiptNo, "receiptNo");
        Intent intent = new Intent();
        intent.putExtra("key_result_new_reservation_receipt_no", receiptNo);
        this.resultIntent = intent;
        k5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        Intent intent = this.resultIntent;
        if (intent != null) {
            setResult(-1, intent);
        }
        super/*android.app.Activity*/.finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void i(String receiptNo, Tvc2WebView.b type) {
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(type, "type");
        int i = c.a[type.ordinal()];
        if (i == 1) {
            c0(receiptNo);
        } else if (i == 2) {
            x(receiptNo);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            B(receiptNo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void i0(String url) {
        C1346t.f(url, "url");
        startActivity(INSTANCE.d(this, url, x5()));
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void j(TokenCallbackData data) {
        C1346t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        f5(swid, token2 != null ? token2.getAccessToken() : null);
    }

    public final O3 o5() {
        O3 o3 = this.actionCreator;
        if (o3 != null) {
            return o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        f.g(this, R.layout.activity_tvc2_web_view);
        z5().x(R.menu.toolbar_close_button_right);
        z5().setOnMenuItemClickListener(new Toolbar.h() { // from class: wa.q1
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return Tvc2WebViewActivity.Q5(this.a, menuItem);
            }
        });
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        if (!(loginSession != null ? loginSession.f() : false) && x5() != y0.k) {
            finish();
        } else {
            D5();
            w7.d.a.k(this, w7.b.N0);
        }
    }

    protected void onDestroy() {
        t1.a(C5());
        super.onDestroy();
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        C1960z0.z(y5().D(), this, new Ka.l() { // from class: wa.Q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.R5(this.a, (g) obj);
            }
        });
        C1960z0.z(y5().a(), this, new Ka.l() { // from class: wa.b1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.T5(this.a, (b) obj);
            }
        });
    }

    protected void onStop() {
        super.onStop();
        A4();
    }

    public final p066w8.d q5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void s() {
        p066w8.d.c(q5(), new ActionCreate[]{o5().c()}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void t0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.f(this, updateProfileCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void x(String receiptNo) {
        C1346t.f(receiptNo, "receiptNo");
        Intent intent = new Intent();
        intent.putExtra("key_result_ticket_change_receipt_no", receiptNo);
        this.resultIntent = intent;
        k5();
    }

    public final Tvc2WebViewScreenStore y5() {
        Tvc2WebViewScreenStore tvc2WebViewScreenStore = this.store;
        if (tvc2WebViewScreenStore != null) {
            return tvc2WebViewScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(String str) {
    }
}
