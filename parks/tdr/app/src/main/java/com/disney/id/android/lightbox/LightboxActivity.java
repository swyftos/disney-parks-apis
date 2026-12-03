package com.disney.id.android.lightbox;

import V3.C0717d;
import Xa.J;
import Xa.L;
import Xa.q0;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.Z;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import org.json.JSONObject;
import za.G;

/* JADX INFO: compiled from: LightboxActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\"\u0010#\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010*\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010F¨\u0006L"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxActivity;", "Landroidx/appcompat/app/c;", "Lcom/disney/id/android/lightbox/k$c;", "<init>", "()V", "", "margin", "Lza/G;", "C1", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "M", "Y", "", "showBack", "preventBack", "m0", "(ZZ)V", "", "url", "a0", "(Ljava/lang/String;)V", "d", "LY3/a;", "c", "LY3/a;", "x1", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "y1", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lb4/n;", "e", "Lb4/n;", "z1", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/lightbox/r;", "f", "Lcom/disney/id/android/lightbox/r;", "A1", "()Lcom/disney/id/android/lightbox/r;", "setWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/r;)V", "webViewFactory", "LW3/a;", "g", "LW3/a;", "binding", "Lcom/disney/id/android/lightbox/k;", "h", "Lcom/disney/id/android/lightbox/k;", "webView", "i", "Z", "j", "I", "baseUiState", "k", "statusBarHeight", "l", "a", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public class LightboxActivity extends androidx.appcompat.app.c implements k.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f16364m = LightboxActivity.class.getSimpleName();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f16365n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f16366o;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public r webViewFactory;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private W3.a binding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private k webView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean preventBack;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int baseUiState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int statusBarHeight;

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.LightboxActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightboxActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxActivity$a;", "", "<init>", "()V", "isPresentingLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "", "isPresenting", "Z", "a", "()Z", "c", "(Z)V", "", "ACTION_NAME_EXTRA", "Ljava/lang/String;", "CONFIGS_EXTRA", "EVENT_ID_EXTRA", "FORCE_VERSION_EXTRA", "PAGE_EXTRA", "", "STANDARD_BACKGROUND_DIM_AMOUNT", "F", "kotlin.jvm.PlatformType", "TAG", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final boolean a() {
            return LightboxActivity.f16366o;
        }

        public final Object b() {
            return LightboxActivity.f16365n;
        }

        public final void c(boolean z4) {
            LightboxActivity.f16366o = z4;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LightboxActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.lightbox.LightboxActivity$onDestroy$1", f = "LightboxActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class b extends kotlin.coroutines.jvm.internal.l implements Ka.p<J, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16376j;

        b(Ca.e<? super b> eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i() {
            Companion companion = LightboxActivity.INSTANCE;
            synchronized (companion.b()) {
                companion.c(false);
                G g5 = G.a;
            }
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return LightboxActivity.this.new b(eVar);
        }

        public final Object invoke(J j5, Ca.e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f16376j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
            LightboxActivity.this.runOnUiThread(new Runnable() { // from class: com.disney.id.android.lightbox.h
                @Override // java.lang.Runnable
                public final void run() {
                    LightboxActivity.b.i();
                }
            });
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LightboxActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/id/android/lightbox/LightboxActivity$c", "Lcom/disney/id/android/lightbox/c$a;", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements C1130c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f16378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightboxActivity f16379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16380c;

        c(Uri uri, LightboxActivity lightboxActivity, TrackerEventKey trackerEventKey) {
            this.f16378a = uri;
            this.f16379b = lightboxActivity;
            this.f16380c = trackerEventKey;
        }

        @Override // com.disney.id.android.lightbox.C1130c.a
        public void a() {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", this.f16378a);
                intent.setFlags(268435456);
                this.f16379b.startActivity(intent);
                b4.n.a.a(this.f16379b.z1(), this.f16380c, false, null, null, null, false, 62, null);
            } catch (ActivityNotFoundException e5) {
                Y3.a aVarX1 = this.f16379b.x1();
                String str = LightboxActivity.f16364m;
                kotlin.jvm.internal.t.e(str, "TAG");
                aVarX1.e(str, "Failed to open URL.", e5);
                b4.k kVarH = this.f16379b.z1().h(this.f16380c);
                if (kVarH != null) {
                    kVarH.a("BROWSER_LAUNCH_FAILURE", "CLIENT_FAILURE", e5.getMessage());
                }
                b4.n.a.a(this.f16379b.z1(), this.f16380c, false, null, null, null, false, 62, null);
            }
        }

        @Override // com.disney.id.android.lightbox.C1130c.a
        public void b() {
            b4.k kVarH = this.f16379b.z1().h(this.f16380c);
            if (kVarH != null) {
                kVarH.a(OneIDError.USER_CANCELLED, "FAILURE_BY_DESIGN", null);
            }
            b4.n.a.a(this.f16379b.z1(), this.f16380c, false, null, null, null, false, 62, null);
        }
    }

    public LightboxActivity() {
        C0717d.a().w(this);
        k kVar = null;
        k kVarC = r.c(A1(), null, 1, null);
        if (kVarC == null) {
            Y3.a aVarX1 = x1();
            String str = f16364m;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.b(aVarX1, str, "Unable to get webView", null, 4, null);
        } else {
            kVar = kVarC;
        }
        this.webView = kVar;
        this.statusBarHeight = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets B1(LightboxActivity lightboxActivity, View view, WindowInsets windowInsets) {
        kotlin.jvm.internal.t.f(lightboxActivity, "this$0");
        kotlin.jvm.internal.t.f(view, "<anonymous parameter 0>");
        kotlin.jvm.internal.t.f(windowInsets, "insets");
        if (lightboxActivity.statusBarHeight == -1) {
            lightboxActivity.C1(windowInsets.getSystemWindowInsetTop());
        }
        lightboxActivity.statusBarHeight = windowInsets.getSystemWindowInsetTop();
        return windowInsets;
    }

    private final void C1(int margin) {
        W3.a aVar = this.binding;
        W3.a aVar2 = null;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar = null;
        }
        ViewGroup.LayoutParams layoutParams = aVar.f4725c.getLayoutParams();
        kotlin.jvm.internal.t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = margin;
        W3.a aVar3 = this.binding;
        if (aVar3 == null) {
            kotlin.jvm.internal.t.w("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.f4725c.setLayoutParams(layoutParams2);
    }

    public final r A1() {
        r rVar = this.webViewFactory;
        if (rVar != null) {
            return rVar;
        }
        kotlin.jvm.internal.t.w("webViewFactory");
        return null;
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void M() {
        W3.a aVar = this.binding;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar = null;
        }
        aVar.f4727e.setVisibility(0);
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void Y() {
        W3.a aVar = this.binding;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar = null;
        }
        aVar.f4727e.setVisibility(4);
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void a0(String url) {
        kotlin.jvm.internal.t.f(url, "url");
        TrackerEventKey trackerEventKeyB = b4.n.a.b(z1(), null, b4.c.f13425X, y1().get(), "url(" + url + ")", null, 17, null);
        Uri uri = Uri.parse(url);
        C1130c.Companion companion = C1130c.INSTANCE;
        kotlin.jvm.internal.t.e(uri, "uri");
        companion.a(uri, new c(uri, this, trackerEventKeyB)).N(getSupportFragmentManager(), "BPD");
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void d() {
        finish();
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void m0(boolean showBack, boolean preventBack) {
        this.preventBack = preventBack;
        W3.a aVar = null;
        if (showBack) {
            W3.a aVar2 = this.binding;
            if (aVar2 == null) {
                kotlin.jvm.internal.t.w("binding");
            } else {
                aVar = aVar2;
            }
            aVar.f4725c.setSystemUiVisibility(this.baseUiState);
            C1(0);
            return;
        }
        W3.a aVar3 = this.binding;
        if (aVar3 == null) {
            kotlin.jvm.internal.t.w("binding");
        } else {
            aVar = aVar3;
        }
        aVar.f4725c.setSystemUiVisibility(2818);
        C1(this.statusBarHeight);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        W3.a aVar = this.binding;
        W3.a aVar2 = null;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar = null;
        }
        WebView webView = (WebView) aVar.f4725c.findViewWithTag("EXTRA_WEBVIEW");
        if (webView != null) {
            W3.a aVar3 = this.binding;
            if (aVar3 == null) {
                kotlin.jvm.internal.t.w("binding");
            } else {
                aVar2 = aVar3;
            }
            aVar2.f4725c.removeView(webView);
            webView.loadUrl("about:blank");
            return;
        }
        if (this.preventBack) {
            return;
        }
        k kVar = this.webView;
        if (kVar != null) {
            kVar.d();
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.ActivityC0848u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        Bundle extras;
        String string2;
        String string3;
        super.onCreate(savedInstanceState);
        W3.a aVarC = W3.a.c(getLayoutInflater());
        kotlin.jvm.internal.t.e(aVarC, "inflate(layoutInflater)");
        this.binding = aVarC;
        b4.k kVarH = null;
        if (aVarC == null) {
            kotlin.jvm.internal.t.w("binding");
            aVarC = null;
        }
        setContentView(aVarC.b());
        Y3.a aVarX1 = x1();
        String str = f16364m;
        kotlin.jvm.internal.t.e(str, "TAG");
        String str2 = str;
        Y3.a.C0062a.a(aVarX1, str2, "adding webview", null, 4, null);
        k kVar = this.webView;
        if (kVar != null) {
            kVar.setHolder(this);
        }
        W3.a aVar = this.binding;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar = null;
        }
        this.baseUiState = aVar.f4725c.getSystemUiVisibility();
        W3.a aVar2 = this.binding;
        if (aVar2 == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar2 = null;
        }
        aVar2.f4725c.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.disney.id.android.lightbox.g
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return LightboxActivity.B1(this.f16414a, view, windowInsets);
            }
        });
        W3.a aVar3 = this.binding;
        if (aVar3 == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar3 = null;
        }
        FrameLayout frameLayout = aVar3.f4725c;
        Object obj = this.webView;
        kotlin.jvm.internal.t.d(obj, "null cannot be cast to non-null type android.webkit.WebView");
        frameLayout.addView((WebView) obj);
        W3.a aVar4 = this.binding;
        if (aVar4 == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar4 = null;
        }
        aVar4.f4727e.bringToFront();
        Bundle extras2 = getIntent().getExtras();
        if (((String) (extras2 != null ? extras2.get("forceVersion") : null)) != null) {
            W3.a aVar5 = this.binding;
            if (aVar5 == null) {
                kotlin.jvm.internal.t.w("binding");
                aVar5 = null;
            }
            aVar5.f4724b.bringToFront();
            W3.a aVar6 = this.binding;
            if (aVar6 == null) {
                kotlin.jvm.internal.t.w("binding");
                aVar6 = null;
            }
            aVar6.f4724b.setVisibility(0);
            Y3.a aVarX2 = x1();
            kotlin.jvm.internal.t.e(str2, "TAG");
            Y3.a.C0062a.b(aVarX2, str2, "UI version has been overridden. \nPlease remove forceUIVersion metadata before shipping your app. \nforceUIVersion metadata can be found in app manifest xml.", null, 4, null);
            str2 = str2;
        }
        Bundle extras3 = getIntent().getExtras();
        k.b bVar = (k.b) (extras3 != null ? extras3.get("page") : null);
        if (bVar == null) {
            throw new IllegalArgumentException("Page must be provided");
        }
        Bundle extras4 = getIntent().getExtras();
        bVar.k((extras4 == null || (string3 = extras4.getString("optionalConfigs", null)) == null) ? null : new OptionalConfigs(new JSONObject(string3)));
        Bundle extras5 = getIntent().getExtras();
        if (extras5 != null && (string = extras5.getString("eventId")) != null && (extras = getIntent().getExtras()) != null && (string2 = extras.getString("actionName")) != null) {
            b4.n nVarZ1 = z1();
            kotlin.jvm.internal.t.e(string2, "actionName");
            kVarH = nVarZ1.h(new TrackerEventKey(string, string2));
        }
        if (kVarH == null) {
            String str3 = str2;
            Y3.a aVarX3 = x1();
            kotlin.jvm.internal.t.e(str3, "TAG");
            Y3.a.C0062a.d(aVarX3, str3, "Lightbox launched without a tracking event active", null, 4, null);
        }
        k kVar2 = this.webView;
        if (kVar2 != null) {
            kVar2.b(bVar, kVarH);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC0848u, android.app.Activity
    protected void onDestroy() {
        k kVar = this.webView;
        if (kVar != null) {
            k.a.b(kVar, k.b.READY, null, 2, null);
        }
        Y3.a aVarX1 = x1();
        String str = f16364m;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarX1, str, "removing webview", null, 4, null);
        W3.a aVar = this.binding;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("binding");
            aVar = null;
        }
        FrameLayout frameLayout = aVar.f4725c;
        Object obj = this.webView;
        kotlin.jvm.internal.t.d(obj, "null cannot be cast to non-null type android.webkit.WebView");
        frameLayout.removeView((WebView) obj);
        k kVar2 = this.webView;
        if (kVar2 != null) {
            kVar2.setHolder(null);
        }
        super.onDestroy();
        Xa.g.b(q0.a, (Ca.i) null, (L) null, new b(null), 3, (Object) null);
    }

    public final Y3.a x1() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final Z y1() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final b4.n z1() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }
}
