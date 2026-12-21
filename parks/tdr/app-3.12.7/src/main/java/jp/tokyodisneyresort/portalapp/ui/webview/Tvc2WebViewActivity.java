package jp.tokyodisneyresort.portalapp.ui.webview;

import A8.b;
import H8.p0;
import K8.Z;
import Ka.p;
import L7.y0;
import Ua.s;
import X8.ShowBeforeLoginDialogEvent;
import Y7.LoginSession;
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
import com.disney.id.android.Guest;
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
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p243s7.V;
import p283v8.ActionCreate;
import p285va.C5399t;
import p285va.D;
import p285va.P0;
import p296w8.C5574p4;
import p311xa.A0;
import p311xa.Z0;
import p311xa.n1;
import p311xa.v1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002%\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010I\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010I\u001a\u0004\b]\u0010KR\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010I\u001a\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001d\u0010k\u001a\u0004\u0018\u00010h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010I\u001a\u0004\bi\u0010jR\u001d\u0010p\u001a\u0004\u0018\u00010l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010I\u001a\u0004\bn\u0010oR\u001d\u0010t\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010I\u001a\u0004\br\u0010sR\u001d\u0010w\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010I\u001a\u0004\bv\u0010sR\u001d\u0010y\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010I\u001a\u0004\bx\u0010sR\u001b\u0010}\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010I\u001a\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "Ljp/tokyodisneyresort/portalapp/utils/j0;", "<init>", "()V", "Lza/G;", "B5", "", "url", "N5", "(Ljava/lang/String;)V", "swId", "accessToken", "d5", "(Ljava/lang/String;Ljava/lang/String;)V", "i5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "receiptNo", "e0", "y", "N", "D", "C", "b", "l0", "t", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;", "type", "j", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;)V", "Lcom/disney/id/android/TokenCallbackData;", Guest.DATA, "k", "(Lcom/disney/id/android/TokenCallbackData;)V", "M0", "Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "E", "Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "w5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/Tvc2WebViewScreenStore;)V", "store", "Lw8/p4;", "F", "Lw8/p4;", "m5", "()Lw8/p4;", "setActionCreator", "(Lw8/p4;)V", "actionCreator", "Lv8/d;", "G", "Lv8/d;", "o5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Landroid/widget/RelativeLayout;", "H", "Lza/k;", "n5", "()Landroid/widget/RelativeLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "I", "x5", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroid/widget/ProgressBar;", "J", "s5", "()Landroid/widget/ProgressBar;", "progressBar", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;", "V", "A5", "()Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;", "webView", "W", "p5", "errorContent", "Landroid/widget/Button;", "X", "u5", "()Landroid/widget/Button;", "retry", "", "Y", "Z", "shouldShowErrorContent", "LL7/y0;", "v5", "()LL7/y0;", "siteId", "Ljava/util/Date;", "i0", "z5", "()Ljava/util/Date;", "useDate", "j0", "q5", "()Ljava/lang/String;", "facilityCode", "k0", "y5", "tvc2RequestedUrl", "t5", "reservationUrl", "m0", "r5", "()Z", "fromDebugRoom", "Landroid/content/Intent;", "n0", "Landroid/content/Intent;", "resultIntent", "o0", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tvc2WebViewActivity extends p0 implements Tvc2WebView.c, InterfaceC4379j0 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final HashMap<String, String> f46755p0;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public Tvc2WebViewScreenStore store;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public C5574p4 actionCreator;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private Intent resultIntent;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k container = C4382l.d(this, R$id.container);

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k toolbar = C4382l.d(this, R$id.toolbar);

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k progressBar = C4382l.d(this, R$id.progress_bar);

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k webView = C4382l.d(this, R$id.web_view);

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k errorContent = C4382l.d(this, R$id.error_content);

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final k retry = C4382l.d(this, R$id.retry);

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private final k siteId = l.a(new Ka.a() { // from class: va.k1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.Y5(this.f57606a);
        }
    });

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final k useDate = l.a(new Ka.a() { // from class: va.l1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.a6(this.f57609a);
        }
    });

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final k facilityCode = l.a(new Ka.a() { // from class: va.m1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.h5(this.f57613a);
        }
    });

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private final k tvc2RequestedUrl = l.a(new Ka.a() { // from class: va.n1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.Z5(this.f57616a);
        }
    });

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private final k reservationUrl = l.a(new Ka.a() { // from class: va.o1
        @Override // Ka.a
        public final Object invoke() {
            return Tvc2WebViewActivity.W5(this.f57617a);
        }
    });

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private final k fromDebugRoom = l.a(new Ka.a() { // from class: va.p1
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(Tvc2WebViewActivity.l5(this.f57618a));
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0016¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LL7/y0;", "siteIdType", "Ljava/util/Date;", "useDate", "", "facilityCode", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LL7/y0;Ljava/util/Date;Ljava/lang/String;)Landroid/content/Intent;", "reservationUrl", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "url", "d", "(Landroid/content/Context;Ljava/lang/String;LL7/y0;)Landroid/content/Intent;", "KEY_SITE_ID", "Ljava/lang/String;", "KEY_USE_DATE", "KEY_FACILITY_CODE", "KEY_RESERVATION_URL", "KEY_TVC2_REQUESTED_URL", "", "ACTIVITY_FINISH_DELAY", "J", "KEY_RESULT_NEW_RESERVATION_RECEIPT_NO", "KEY_RESULT_TICKET_CHANGE_RECEIPT_NO", "KEY_RESULT_DID_CANCEL", "KEY_FROM_DEBUG_ROOM", "debugUrl", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, y0 y0Var, Date date, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                date = null;
            }
            if ((i10 & 8) != 0) {
                str = null;
            }
            return companion.a(context, y0Var, date, str);
        }

        public final Intent a(Context context, y0 siteIdType, Date useDate, String facilityCode) {
            C4448t.f(context, "context");
            C4448t.f(siteIdType, "siteIdType");
            Intent intent = new Intent(context, (Class<?>) Tvc2WebViewActivity.class);
            intent.putExtra("key_site_id", siteIdType);
            intent.putExtra("key_use_date", useDate);
            intent.putExtra("key_facility_code", facilityCode);
            return intent;
        }

        public final Intent c(Context context, String reservationUrl) {
            C4448t.f(context, "context");
            C4448t.f(reservationUrl, "reservationUrl");
            Intent intent = new Intent(context, (Class<?>) Tvc2WebViewActivity.class);
            intent.putExtra("key_reservation_url", reservationUrl);
            return intent;
        }

        public final Intent d(Context context, String url, y0 siteIdType) {
            C4448t.f(context, "context");
            C4448t.f(url, "url");
            Intent intent = new Intent(context, (Class<?>) Tvc2WebViewActivity.class);
            intent.putExtra("key_tvc2_requested_url", url);
            intent.putExtra("key_site_id", siteIdType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebViewActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (state == P.PermanentFailure || state == P.Initializing) {
                Tvc2WebViewActivity tvc2WebViewActivity = Tvc2WebViewActivity.this;
                FragmentManager supportFragmentManager = tvc2WebViewActivity.getSupportFragmentManager();
                C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                tvc2WebViewActivity.X5(tvc2WebViewActivity, supportFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: Tvc2WebViewActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46774a;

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
            f46774a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f46776b;

        public d(String str) {
            this.f46776b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (Tvc2WebViewActivity.this.A5().canGoBack()) {
                Tvc2WebViewActivity.this.A5().reload();
            } else {
                Tvc2WebViewActivity.this.N5(this.f46776b);
            }
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        map.put("X-PORTAL-AUTH", "cid1234567890:ctoken1234567890");
        f46755p0 = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Tvc2WebView A5() {
        return (Tvc2WebView) this.webView.getValue();
    }

    private final void B5() {
        String strA;
        if (y5() != null) {
            strA = y5();
        } else if (t5() != null) {
            strA = t5();
        } else if (r5()) {
            strA = "https://172.17.2.229/sp/";
        } else {
            y0 y0VarV5 = v5();
            strA = y0VarV5 != null ? Z0.a(y0VarV5) : null;
        }
        if (strA == null) {
            strA = "";
        }
        Uri uri = Uri.parse(strA);
        C4448t.c(uri);
        String strB = n1.b(uri);
        v1.b(A5());
        CookieManager.getInstance().setAcceptThirdPartyCookies(A5(), true);
        final Tvc2WebView tvc2WebViewA5 = A5();
        tvc2WebViewA5.setJsListener(this);
        final D d10 = new D();
        d10.D(n1.k(uri));
        d10.C(n1.g(uri));
        d10.A(new Ka.a() { // from class: va.V0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.H5(this.f57564a);
            }
        });
        d10.u(new Ka.a() { // from class: va.W0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.I5(this.f57566a);
            }
        });
        d10.v(new Ka.l() { // from class: va.X0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.C5(this.f57568a, (String) obj);
            }
        });
        d10.w(new Ka.l() { // from class: va.Y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.D5(this.f57569a, (String) obj);
            }
        });
        d10.t(new Ka.l() { // from class: va.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.E5(tvc2WebViewA5, this, (Uri) obj);
            }
        });
        d10.y(new Ka.l() { // from class: va.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Tvc2WebViewActivity.G5(d10, tvc2WebViewA5, (Uri) obj));
            }
        });
        tvc2WebViewA5.setWebViewClient(d10);
        C5399t c5399t = new C5399t();
        c5399t.l(new p() { // from class: va.c1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Tvc2WebViewActivity.J5(this.f57583a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c5399t.m(new Ka.l() { // from class: va.d1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.K5(this.f57586a, (String) obj);
            }
        });
        tvc2WebViewA5.setWebChromeClient(c5399t);
        u5().setOnClickListener(new d(strB));
        if (r5()) {
            A5().loadUrl(strB, f46755p0);
            return;
        }
        if (strB.length() == 0) {
            Z zB = Z.INSTANCE.b(new Ka.l() { // from class: va.e1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Tvc2WebViewActivity.L5(this.f57588a, (Z.a) obj);
                }
            });
            zB.g0(new Ka.a() { // from class: va.f1
                @Override // Ka.a
                public final Object invoke() {
                    return Tvc2WebViewActivity.M5(this.f57591a);
                }
            });
            zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            N5(strB);
            W2().S1(v5());
            v4(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C5(Tvc2WebViewActivity tvc2WebViewActivity, String str) {
        tvc2WebViewActivity.s5().setProgress(0);
        tvc2WebViewActivity.s5().setVisibility(8);
        tvc2WebViewActivity.A5().setVisibility(!tvc2WebViewActivity.shouldShowErrorContent ? 0 : 8);
        tvc2WebViewActivity.p5().setVisibility(tvc2WebViewActivity.shouldShowErrorContent ? 0 : 8);
        tvc2WebViewActivity.q();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D5(Tvc2WebViewActivity tvc2WebViewActivity, String it) {
        C4448t.f(it, "it");
        Iterator<T> it2 = V.f51380a.b(it).iterator();
        while (it2.hasNext()) {
            U.x1(tvc2WebViewActivity.W2(), (String) it2.next(), null, 2, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E5(Tvc2WebView tvc2WebView, final Tvc2WebViewActivity tvc2WebViewActivity, final Uri it) {
        C4448t.f(it, "it");
        P0 p10 = P0.f57553a;
        Context context = tvc2WebView.getContext();
        C4448t.e(context, "getContext(...)");
        p10.n(context, new Ka.a() { // from class: va.i1
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.F5(this.f57599a, it);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(Tvc2WebViewActivity tvc2WebViewActivity, Uri uri) {
        tvc2WebViewActivity.startActivity(new Intent("android.intent.action.VIEW", uri));
        tvc2WebViewActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G5(D d10, Tvc2WebView tvc2WebView, Uri uri) {
        boolean z10;
        C4448t.f(uri, "uri");
        List listN = C4423q.n("itg", "stg1", "stg2", "stg3");
        if (listN != null && listN.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = listN.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (C4448t.a("prd", (String) it.next())) {
                z10 = true;
                break;
            }
        }
        String strK = n1.k(uri);
        String strG = n1.g(uri);
        if (!z10 || s.i0(strK) || s.i0(strG)) {
            return false;
        }
        d10.D(n1.k(uri));
        d10.C(n1.g(uri));
        tvc2WebView.loadUrl(n1.b(uri));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.shouldShowErrorContent = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.shouldShowErrorContent = true;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J5(Tvc2WebViewActivity tvc2WebViewActivity, int i10, int i11) {
        tvc2WebViewActivity.s5().setVisibility(i10 < i11 ? 0 : 8);
        tvc2WebViewActivity.s5().setProgress(i10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5(Tvc2WebViewActivity tvc2WebViewActivity, String title) {
        C4448t.f(title, "title");
        tvc2WebViewActivity.x5().setTitle(title);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L5(Tvc2WebViewActivity tvc2WebViewActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(tvc2WebViewActivity.getString(R$string.label_web_view_url_not_found_error));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N5(String url) {
        Tvc2WebView tvc2WebViewA5 = A5();
        P0 p10 = P0.f57553a;
        tvc2WebViewA5.loadUrl(p10.f(url, v5(), z5(), q5()), t5() != null ? p10.j() : p10.i(v5(), q5(), z5()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O5(Tvc2WebViewActivity tvc2WebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.close) {
            return false;
        }
        tvc2WebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P5(Tvc2WebViewActivity tvc2WebViewActivity, LoginSession it) {
        C4448t.f(it, "it");
        String string = tvc2WebViewActivity.getString(R$string.tvc_callback_on_request_auth_succeeded, it.getCognitoId(), C4448t.a(it.getToken(), "NOT_INITIALIZED_TOKEN") ? "" : it.getToken());
        C4448t.e(string, "getString(...)");
        tvc2WebViewActivity.A5().evaluateJavascript(string, new ValueCallback() { // from class: va.h1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                Tvc2WebViewActivity.Q5((String) obj);
            }
        });
        p283v8.d.c(tvc2WebViewActivity.o5(), new ActionCreate[]{tvc2WebViewActivity.m5().b()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R5(final Tvc2WebViewActivity tvc2WebViewActivity, final A8.b it) {
        C4448t.f(it, "it");
        tvc2WebViewActivity.q();
        M.s(tvc2WebViewActivity, it.getError(), new Ka.a() { // from class: va.U0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.T5();
            }
        }, new Ka.a() { // from class: va.T0
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.S5(this.f57560a, it);
            }
        }, N.SNACKBAR, null, false, 96, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S5(Tvc2WebViewActivity tvc2WebViewActivity, A8.b bVar) {
        p283v8.d dVarO5 = tvc2WebViewActivity.o5();
        ActionCreate[] bVarArrA = bVar.getActions();
        p283v8.d.c(dVarO5, (ActionCreate[]) Arrays.copyOf(bVarArrA, bVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U5(Tvc2WebViewActivity tvc2WebViewActivity) {
        tvc2WebViewActivity.V5();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String W5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getStringExtra("key_reservation_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y0 Y5(Tvc2WebViewActivity tvc2WebViewActivity) {
        Serializable serializableExtra = tvc2WebViewActivity.getIntent().getSerializableExtra("key_site_id");
        if (serializableExtra instanceof y0) {
            return (y0) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getStringExtra("key_tvc2_requested_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Date a6(Tvc2WebViewActivity tvc2WebViewActivity) {
        return (Date) tvc2WebViewActivity.getIntent().getSerializableExtra("key_use_date");
    }

    private final void d5(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R$string.api_callback_on_request_access_token_failed) : getString(R$string.api_callback_on_request_access_token_succeeded, swId, accessToken);
        C4448t.c(string);
        A5().post(new Runnable() { // from class: va.S0
            @Override // java.lang.Runnable
            public final void run() {
                Tvc2WebViewActivity.f5(this.f57557a, string);
            }
        });
    }

    static /* synthetic */ void e5(Tvc2WebViewActivity tvc2WebViewActivity, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        tvc2WebViewActivity.d5(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f5(Tvc2WebViewActivity tvc2WebViewActivity, String str) {
        tvc2WebViewActivity.A5().evaluateJavascript(str, new ValueCallback() { // from class: va.j1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                Tvc2WebViewActivity.g5((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getStringExtra("key_facility_code");
    }

    private final void i5() {
        Tb.c<R> cVarF = Tb.c.y(3000L, TimeUnit.MILLISECONDS).f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: va.r1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.j5(this.f57623a, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: va.R0
            @Override // Xb.b
            public final void a(Object obj) {
                Tvc2WebViewActivity.k5(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(Tvc2WebViewActivity tvc2WebViewActivity, Long l10) {
        tvc2WebViewActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l5(Tvc2WebViewActivity tvc2WebViewActivity) {
        return tvc2WebViewActivity.getIntent().getBooleanExtra("key_from_debug_room", false);
    }

    private final RelativeLayout n5() {
        return (RelativeLayout) this.container.getValue();
    }

    private final RelativeLayout p5() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    private final String q5() {
        return (String) this.facilityCode.getValue();
    }

    private final boolean r5() {
        return ((Boolean) this.fromDebugRoom.getValue()).booleanValue();
    }

    private final ProgressBar s5() {
        return (ProgressBar) this.progressBar.getValue();
    }

    private final String t5() {
        return (String) this.reservationUrl.getValue();
    }

    private final Button u5() {
        return (Button) this.retry.getValue();
    }

    private final y0 v5() {
        return (y0) this.siteId.getValue();
    }

    private final OlcToolbar x5() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    private final String y5() {
        return (String) this.tvc2RequestedUrl.getValue();
    }

    private final Date z5() {
        return (Date) this.useDate.getValue();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void C() {
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void D(String receiptNo) {
        C4448t.f(receiptNo, "receiptNo");
        Intent intent = new Intent();
        intent.putExtra("key_result_did_cancel", receiptNo);
        this.resultIntent = intent;
        i5();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void M0(TokenCallbackData data) {
        C4448t.f(data, "data");
        e5(this, null, null, 3, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void N() {
        Intent intent = new Intent();
        intent.putExtra("key_result_did_cancel", "");
        this.resultIntent = intent;
        i5();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void S(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC4379j0.b.d(this, updateProfileCallbackData);
    }

    @Override // H8.p0
    public View U2() {
        return n5();
    }

    public void V5() {
        InterfaceC4379j0.b.g(this);
    }

    public void X5(Context context, FragmentManager fragmentManager) {
        InterfaceC4379j0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void a() {
        n0.f46936a.b(new b(), new Ka.a() { // from class: va.g1
            @Override // Ka.a
            public final Object invoke() {
                return Tvc2WebViewActivity.U5(this.f57594a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void b() {
        W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(null, 1, 0 == true ? 1 : 0));
        finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void e0(String receiptNo) {
        C4448t.f(receiptNo, "receiptNo");
        Intent intent = new Intent();
        intent.putExtra("key_result_new_reservation_receipt_no", receiptNo);
        this.resultIntent = intent;
        i5();
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = this.resultIntent;
        if (intent != null) {
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void j(String receiptNo, Tvc2WebView.b type) {
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(type, "type");
        int i10 = c.f46774a[type.ordinal()];
        if (i10 == 1) {
            e0(receiptNo);
        } else if (i10 == 2) {
            y(receiptNo);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            D(receiptNo);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void k(TokenCallbackData data) {
        C4448t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        d5(swid, token2 != null ? token2.getAccessToken() : null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void l0(String url) {
        C4448t.f(url, "url");
        startActivity(INSTANCE.d(this, url, v5()));
    }

    public final C5574p4 m5() {
        C5574p4 c5574p4 = this.actionCreator;
        if (c5574p4 != null) {
            return c5574p4;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d o5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        f.g(this, R$layout.activity_tvc2_web_view);
        x5().x(R$menu.toolbar_close_button_right);
        x5().setOnMenuItemClickListener(new Toolbar.h() { // from class: va.q1
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return Tvc2WebViewActivity.O5(this.f57621a, menuItem);
            }
        });
        LoginSession gVarG = f3().getUserStore().b().getLoginSession();
        if (!(gVarG != null ? gVarG.f() : false) && v5() != y0.TVC2_ABOUT_LOGIN) {
            finish();
        } else {
            B5();
            C4877d.f51552a.k(this, EnumC4875b.EC_WEBVIEW);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        v1.a(A5());
        super.onDestroy();
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        A0.z(w5().D(), this, new Ka.l() { // from class: va.Q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.P5(this.f57555a, (LoginSession) obj);
            }
        });
        A0.z(w5().a(), this, new Ka.l() { // from class: va.b1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Tvc2WebViewActivity.R5(this.f57577a, (b) obj);
            }
        });
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void t() {
        p283v8.d.c(o5(), new ActionCreate[]{m5().c()}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void v0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC4379j0.b.f(this, updateProfileCallbackData);
    }

    public final Tvc2WebViewScreenStore w5() {
        Tvc2WebViewScreenStore tvc2WebViewScreenStore = this.store;
        if (tvc2WebViewScreenStore != null) {
            return tvc2WebViewScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebView.c
    public void y(String receiptNo) {
        C4448t.f(receiptNo, "receiptNo");
        Intent intent = new Intent();
        intent.putExtra("key_result_ticket_change_receipt_no", receiptNo);
        this.resultIntent = intent;
        i5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g5(String str) {
    }
}
