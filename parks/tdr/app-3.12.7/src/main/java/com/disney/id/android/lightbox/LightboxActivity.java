package com.disney.id.android.lightbox;

import U3.C1869d;
import Xa.C2057k;
import Xa.C2073s0;
import Xa.L;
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
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: LightboxActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\"\u0010#\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010*\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010F¨\u0006L"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxActivity;", "Landroidx/appcompat/app/c;", "Lcom/disney/id/android/lightbox/k$c;", "<init>", "()V", "", "margin", "Lza/G;", "C1", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "K", "Y", "", "showBack", "preventBack", "n0", "(ZZ)V", "", "url", "b0", "(Ljava/lang/String;)V", "d", "LX3/a;", "c", "LX3/a;", "x1", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "y1", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "La4/n;", "e", "La4/n;", "z1", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/lightbox/r;", "f", "Lcom/disney/id/android/lightbox/r;", "A1", "()Lcom/disney/id/android/lightbox/r;", "setWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/r;)V", "webViewFactory", "LV3/a;", "g", "LV3/a;", "binding", "Lcom/disney/id/android/lightbox/k;", "h", "Lcom/disney/id/android/lightbox/k;", "webView", "i", "Z", "j", "I", "baseUiState", "k", "statusBarHeight", "l", "a", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public class LightboxActivity extends androidx.appcompat.app.c implements k.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f25842m = LightboxActivity.class.getSimpleName();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f25843n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f25844o;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r webViewFactory;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private V3.a binding;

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
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxActivity$a;", "", "<init>", "()V", "isPresentingLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "", "isPresenting", "Z", "a", "()Z", "c", "(Z)V", "", "ACTION_NAME_EXTRA", "Ljava/lang/String;", "CONFIGS_EXTRA", "EVENT_ID_EXTRA", "FORCE_VERSION_EXTRA", "PAGE_EXTRA", "", "STANDARD_BACKGROUND_DIM_AMOUNT", "F", "kotlin.jvm.PlatformType", "TAG", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final boolean a() {
            return LightboxActivity.f25844o;
        }

        public final Object b() {
            return LightboxActivity.f25843n;
        }

        public final void c(boolean z10) {
            LightboxActivity.f25844o = z10;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LightboxActivity.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.lightbox.LightboxActivity$onDestroy$1", f = "LightboxActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class b extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<L, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25854j;

        b(Ca.e<? super b> eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k() {
            Companion companion = LightboxActivity.INSTANCE;
            synchronized (companion.b()) {
                companion.c(false);
                G g10 = G.f62060a;
            }
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return LightboxActivity.this.new b(eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, Ca.e<? super G> eVar) {
            return ((b) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f25854j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            LightboxActivity.this.runOnUiThread(new Runnable() { // from class: com.disney.id.android.lightbox.h
                @Override // java.lang.Runnable
                public final void run() {
                    LightboxActivity.b.k();
                }
            });
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LightboxActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/id/android/lightbox/LightboxActivity$c", "Lcom/disney/id/android/lightbox/c$a;", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements C2546c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f25856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightboxActivity f25857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f25858c;

        c(Uri uri, LightboxActivity lightboxActivity, TrackerEventKey trackerEventKey) {
            this.f25856a = uri;
            this.f25857b = lightboxActivity;
            this.f25858c = trackerEventKey;
        }

        @Override // com.disney.id.android.lightbox.C2546c.a
        public void a() {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", this.f25856a);
                intent.setFlags(268435456);
                this.f25857b.startActivity(intent);
                a4.n.a.a(this.f25857b.z1(), this.f25858c, false, null, null, null, false, 62, null);
            } catch (ActivityNotFoundException e10) {
                X3.a aVarX1 = this.f25857b.x1();
                String TAG = LightboxActivity.f25842m;
                C4448t.e(TAG, "TAG");
                aVarX1.e(TAG, "Failed to open URL.", e10);
                p005a4.k kVarH = this.f25857b.z1().h(this.f25858c);
                if (kVarH != null) {
                    kVarH.a("BROWSER_LAUNCH_FAILURE", "CLIENT_FAILURE", e10.getMessage());
                }
                a4.n.a.a(this.f25857b.z1(), this.f25858c, false, null, null, null, false, 62, null);
            }
        }

        @Override // com.disney.id.android.lightbox.C2546c.a
        public void b() {
            p005a4.k kVarH = this.f25857b.z1().h(this.f25858c);
            if (kVarH != null) {
                kVarH.a(OneIDError.USER_CANCELLED, "FAILURE_BY_DESIGN", null);
            }
            a4.n.a.a(this.f25857b.z1(), this.f25858c, false, null, null, null, false, 62, null);
        }
    }

    public LightboxActivity() {
        C1869d.a().w(this);
        k kVar = null;
        k kVarC = r.c(A1(), null, 1, null);
        if (kVarC == null) {
            X3.a aVarX1 = x1();
            String TAG = f25842m;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.b(aVarX1, TAG, "Unable to get webView", null, 4, null);
        } else {
            kVar = kVarC;
        }
        this.webView = kVar;
        this.statusBarHeight = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets B1(LightboxActivity this$0, View view, WindowInsets insets) {
        C4448t.f(this$0, "this$0");
        C4448t.f(view, "<anonymous parameter 0>");
        C4448t.f(insets, "insets");
        if (this$0.statusBarHeight == -1) {
            this$0.C1(insets.getSystemWindowInsetTop());
        }
        this$0.statusBarHeight = insets.getSystemWindowInsetTop();
        return insets;
    }

    private final void C1(int margin) {
        V3.a aVar = this.binding;
        V3.a aVar2 = null;
        if (aVar == null) {
            C4448t.w("binding");
            aVar = null;
        }
        ViewGroup.LayoutParams layoutParams = aVar.f11918c.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = margin;
        V3.a aVar3 = this.binding;
        if (aVar3 == null) {
            C4448t.w("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.f11918c.setLayoutParams(layoutParams2);
    }

    public final r A1() {
        r rVar = this.webViewFactory;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("webViewFactory");
        return null;
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void K() {
        V3.a aVar = this.binding;
        if (aVar == null) {
            C4448t.w("binding");
            aVar = null;
        }
        aVar.f11920e.setVisibility(0);
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void Y() {
        V3.a aVar = this.binding;
        if (aVar == null) {
            C4448t.w("binding");
            aVar = null;
        }
        aVar.f11920e.setVisibility(4);
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void b0(String url) {
        C4448t.f(url, "url");
        TrackerEventKey trackerEventKeyB = a4.n.a.b(z1(), null, p005a4.c.f14646X, y1().get(), "url(" + url + ")", null, 17, null);
        Uri uri = Uri.parse(url);
        C2546c.Companion companion = C2546c.INSTANCE;
        C4448t.e(uri, "uri");
        companion.a(uri, new c(uri, this, trackerEventKeyB)).L(getSupportFragmentManager(), "BPD");
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void d() {
        finish();
    }

    @Override // com.disney.id.android.lightbox.k.c
    public void n0(boolean showBack, boolean preventBack) {
        this.preventBack = preventBack;
        V3.a aVar = null;
        if (showBack) {
            V3.a aVar2 = this.binding;
            if (aVar2 == null) {
                C4448t.w("binding");
            } else {
                aVar = aVar2;
            }
            aVar.f11918c.setSystemUiVisibility(this.baseUiState);
            C1(0);
            return;
        }
        V3.a aVar3 = this.binding;
        if (aVar3 == null) {
            C4448t.w("binding");
        } else {
            aVar = aVar3;
        }
        aVar.f11918c.setSystemUiVisibility(2818);
        C1(this.statusBarHeight);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        V3.a aVar = this.binding;
        V3.a aVar2 = null;
        if (aVar == null) {
            C4448t.w("binding");
            aVar = null;
        }
        WebView webView = (WebView) aVar.f11918c.findViewWithTag("EXTRA_WEBVIEW");
        if (webView != null) {
            V3.a aVar3 = this.binding;
            if (aVar3 == null) {
                C4448t.w("binding");
            } else {
                aVar2 = aVar3;
            }
            aVar2.f11918c.removeView(webView);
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

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        Bundle extras;
        String actionName;
        String string2;
        super.onCreate(savedInstanceState);
        V3.a aVarC = V3.a.c(getLayoutInflater());
        C4448t.e(aVarC, "inflate(layoutInflater)");
        this.binding = aVarC;
        p005a4.k kVarH = null;
        if (aVarC == null) {
            C4448t.w("binding");
            aVarC = null;
        }
        setContentView(aVarC.b());
        X3.a aVarX1 = x1();
        String TAG = f25842m;
        C4448t.e(TAG, "TAG");
        String TAG2 = TAG;
        X3.a.C0149a.a(aVarX1, TAG2, "adding webview", null, 4, null);
        k kVar = this.webView;
        if (kVar != null) {
            kVar.setHolder(this);
        }
        V3.a aVar = this.binding;
        if (aVar == null) {
            C4448t.w("binding");
            aVar = null;
        }
        this.baseUiState = aVar.f11918c.getSystemUiVisibility();
        V3.a aVar2 = this.binding;
        if (aVar2 == null) {
            C4448t.w("binding");
            aVar2 = null;
        }
        aVar2.f11918c.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.disney.id.android.lightbox.g
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return LightboxActivity.B1(this.f25892a, view, windowInsets);
            }
        });
        V3.a aVar3 = this.binding;
        if (aVar3 == null) {
            C4448t.w("binding");
            aVar3 = null;
        }
        FrameLayout frameLayout = aVar3.f11918c;
        Object obj = this.webView;
        C4448t.d(obj, "null cannot be cast to non-null type android.webkit.WebView");
        frameLayout.addView((WebView) obj);
        V3.a aVar4 = this.binding;
        if (aVar4 == null) {
            C4448t.w("binding");
            aVar4 = null;
        }
        aVar4.f11920e.bringToFront();
        Bundle extras2 = getIntent().getExtras();
        if (((String) (extras2 != null ? extras2.get("forceVersion") : null)) != null) {
            V3.a aVar5 = this.binding;
            if (aVar5 == null) {
                C4448t.w("binding");
                aVar5 = null;
            }
            aVar5.f11917b.bringToFront();
            V3.a aVar6 = this.binding;
            if (aVar6 == null) {
                C4448t.w("binding");
                aVar6 = null;
            }
            aVar6.f11917b.setVisibility(0);
            X3.a aVarX2 = x1();
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.b(aVarX2, TAG2, "UI version has been overridden. \nPlease remove forceUIVersion metadata before shipping your app. \nforceUIVersion metadata can be found in app manifest xml.", null, 4, null);
            TAG2 = TAG2;
        }
        Bundle extras3 = getIntent().getExtras();
        k.b bVar = (k.b) (extras3 != null ? extras3.get("page") : null);
        if (bVar == null) {
            throw new IllegalArgumentException("Page must be provided");
        }
        Bundle extras4 = getIntent().getExtras();
        bVar.k((extras4 == null || (string2 = extras4.getString("optionalConfigs", null)) == null) ? null : new OptionalConfigs(new JSONObject(string2)));
        Bundle extras5 = getIntent().getExtras();
        if (extras5 != null && (string = extras5.getString("eventId")) != null && (extras = getIntent().getExtras()) != null && (actionName = extras.getString("actionName")) != null) {
            p005a4.n nVarZ1 = z1();
            C4448t.e(actionName, "actionName");
            kVarH = nVarZ1.h(new TrackerEventKey(string, actionName));
        }
        if (kVarH == null) {
            String TAG3 = TAG2;
            X3.a aVarX3 = x1();
            C4448t.e(TAG3, "TAG");
            X3.a.C0149a.d(aVarX3, TAG3, "Lightbox launched without a tracking event active", null, 4, null);
        }
        k kVar2 = this.webView;
        if (kVar2 != null) {
            kVar2.b(bVar, kVarH);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        k kVar = this.webView;
        if (kVar != null) {
            k.a.b(kVar, k.b.READY, null, 2, null);
        }
        X3.a aVarX1 = x1();
        String TAG = f25842m;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarX1, TAG, "removing webview", null, 4, null);
        V3.a aVar = this.binding;
        if (aVar == null) {
            C4448t.w("binding");
            aVar = null;
        }
        FrameLayout frameLayout = aVar.f11918c;
        Object obj = this.webView;
        C4448t.d(obj, "null cannot be cast to non-null type android.webkit.WebView");
        frameLayout.removeView((WebView) obj);
        k kVar2 = this.webView;
        if (kVar2 != null) {
            kVar2.setHolder(null);
        }
        super.onDestroy();
        C2057k.b(C2073s0.f13443a, null, null, new b(null), 3, null);
    }

    public final X3.a x1() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final Z y1() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final p005a4.n z1() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
