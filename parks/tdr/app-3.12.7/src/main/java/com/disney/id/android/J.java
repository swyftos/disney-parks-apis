package com.disney.id.android;

import U3.C1869d;
import android.content.Context;
import com.disney.id.android.tracker.TrackerEventKey;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDSCALPBundle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00104\u001a\u00020.8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010C\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010I\u001a\u00020D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010E\u001a\u0004\b6\u0010F\"\u0004\bG\u0010HR\"\u0010P\u001a\u00020J8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010W\u001a\u0004\u0018\u00010Q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bR\u0010T\"\u0004\bU\u0010VR\"\u0010^\u001a\u00020X8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b)\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006_"}, d2 = {"Lcom/disney/id/android/J;", "Lcom/disney/id/android/W;", "<init>", "()V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "Lcom/disney/id/android/e;", "a", "(Lcom/disney/id/android/tracker/TrackerEventKey;LCa/e;)Ljava/lang/Object;", "", "new", "previousLightboxReadyState", "b", "(Lcom/disney/id/android/tracker/TrackerEventKey;ZZ)Z", "configData", "c", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/e;LCa/e;)Ljava/lang/Object;", "LX3/a;", "LX3/a;", "i", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "l", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "LS3/a;", "LS3/a;", "e", "()LS3/a;", "setBundler$OneID_release", "(LS3/a;)V", "bundler", "Lcom/disney/id/android/Y;", "d", "Lcom/disney/id/android/Y;", "k", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Lcom/disney/id/android/k;", "Lcom/disney/id/android/k;", "g", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "La4/n;", "f", "La4/n;", "m", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/m;", "Lcom/disney/id/android/m;", "h", "()Lcom/disney/id/android/m;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/m;)V", "initializationCallbackHolder", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "setContext$OneID_release", "(Landroid/content/Context;)V", "context", "Lcom/disney/id/android/lightbox/r;", "Lcom/disney/id/android/lightbox/r;", "o", "()Lcom/disney/id/android/lightbox/r;", "setWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/r;)V", "webViewFactory", "Lcom/disney/id/android/lightbox/k;", "j", "Lcom/disney/id/android/lightbox/k;", "()Lcom/disney/id/android/lightbox/k;", "setOneIDWebView$OneID_release", "(Lcom/disney/id/android/lightbox/k;)V", "oneIDWebView", "", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "version", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class J implements W {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f25684m = J.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public S3.a bundler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Y scalpController;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2542k guestHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2549m initializationCallbackHolder;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Context context;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public com.disney.id.android.lightbox.r webViewFactory;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private com.disney.id.android.lightbox.k oneIDWebView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public String version;

    /* JADX INFO: renamed from: com.disney.id.android.J$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneIDSCALPBundle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/J$a;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final String a() {
            return J.f25684m;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OneIDSCALPBundle.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/id/android/J$b", "LS3/a$b;", "", "new", "Lza/G;", "a", "(Z)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "b", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b implements S3.a.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f25697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ConfigData f25698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ca.e<Boolean> f25699d;

        /* JADX WARN: Multi-variable type inference failed */
        b(TrackerEventKey trackerEventKey, ConfigData configData, Ca.e<? super Boolean> eVar) {
            this.f25697b = trackerEventKey;
            this.f25698c = configData;
            this.f25699d = eVar;
        }

        @Override // S3.a.b
        public void a(boolean z10) {
            X3.a aVarI = J.this.i();
            String TAG = J.INSTANCE.a();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarI, TAG, "Bundler worker download complete // new = " + z10, null, 4, null);
            J.this.b(this.f25697b, z10, this.f25698c.getPreviousState());
            Ca.e<Boolean> eVar = this.f25699d;
            p337za.r.Companion companion = p337za.r.INSTANCE;
            eVar.resumeWith(p337za.r.b(Boolean.TRUE));
        }

        @Override // S3.a.b
        public void b(TrackerEventKey transactionEventKey) {
            C4448t.f(transactionEventKey, "transactionEventKey");
            X3.a aVarI = J.this.i();
            String TAG = J.INSTANCE.a();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarI, TAG, "Bundler worker download failed", null, 4, null);
            a4.n.a.a(J.this.m(), transactionEventKey, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", null, false, 48, null);
            a4.n.a.a(J.this.m(), this.f25697b, false, null, "SERVICE_INTERACTION_ERROR", "bundle(error)", false, 32, null);
            Ca.e<Boolean> eVar = this.f25699d;
            p337za.r.Companion companion = p337za.r.INSTANCE;
            eVar.resumeWith(p337za.r.b(Boolean.FALSE));
        }
    }

    /* JADX INFO: compiled from: OneIDSCALPBundle.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/id/android/J$c", "Lcom/disney/id/android/Y$a;", "", "useVersion", "bundlerURL", "Lza/G;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "error", "b", "(Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/String;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements Y.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f25701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ca.e<ConfigData> f25702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f25703d;

        /* JADX WARN: Multi-variable type inference failed */
        c(TrackerEventKey trackerEventKey, Ca.e<? super ConfigData> eVar, boolean z10) {
            this.f25701b = trackerEventKey;
            this.f25702c = eVar;
            this.f25703d = z10;
        }

        @Override // com.disney.id.android.Y.a
        public void a(String useVersion, String bundlerURL) {
            C4448t.f(useVersion, "useVersion");
            C4448t.f(bundlerURL, "bundlerURL");
            X3.a aVarI = J.this.i();
            String TAG = J.INSTANCE.a();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarI, TAG, "SCALP load complete // useVersion = " + useVersion + " // url = " + bundlerURL, null, 4, null);
            J.this.p(useVersion);
            p005a4.k kVarH = J.this.m().h(this.f25701b);
            if (kVarH != null) {
                kVarH.a(null, null, "scalp(success)");
            }
            try {
                Ca.e<ConfigData> eVar = this.f25702c;
                p337za.r.Companion companion = p337za.r.INSTANCE;
                eVar.resumeWith(p337za.r.b(new ConfigData(useVersion, bundlerURL, this.f25703d)));
            } catch (IllegalStateException unused) {
                a4.n.a.d(J.this.m(), this.f25701b.getId(), false, p005a4.c.f14666n0, J.this.l().get(), "CLIENT_FAILURE", "EXTRA_RESUME", "scalp(successblock)", null, true, 130, null);
                X3.a aVarI2 = J.this.i();
                String TAG2 = J.INSTANCE.a();
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarI2, TAG2, "SCALP coroutine double resume trapped // success block", null, 4, null);
            }
        }

        @Override // com.disney.id.android.Y.a
        public void b(TrackerEventKey transactionEventKey, String error) {
            C4448t.f(transactionEventKey, "transactionEventKey");
            C4448t.f(error, "error");
            X3.a aVarI = J.this.i();
            String TAG = J.INSTANCE.a();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarI, TAG, "SCALP load failed // resetting lightboxReady to " + this.f25703d, null, 4, null);
            com.disney.id.android.lightbox.k oneIDWebView = J.this.getOneIDWebView();
            if (oneIDWebView != null) {
                oneIDWebView.setLightboxReady(this.f25703d);
            }
            a4.n.a.a(J.this.m(), transactionEventKey, false, null, null, null, false, 62, null);
            InterfaceC2549m interfaceC2549mH = J.this.h();
            P p10 = P.PermanentFailure;
            interfaceC2549mH.e(p10);
            TrackerEventKey trackerEventKey = J.this.h().getTrackerEventKey();
            if ((trackerEventKey != null ? trackerEventKey.getId() : null) != null) {
                p005a4.n nVarM = J.this.m();
                TrackerEventKey trackerEventKey2 = J.this.h().getTrackerEventKey();
                C4448t.c(trackerEventKey2);
                a4.n.a.a(nVarM, trackerEventKey2, false, null, "SERVICE_INTERACTION_ERROR", "oneidstate(" + p10 + ")", false, 36, null);
                J.this.h().f(null);
            }
            a4.n.a.a(J.this.m(), transactionEventKey, false, null, "SERVICE_INTERACTION_ERROR", "scalp(" + error + ")", false, 32, null);
            try {
                Ca.e<ConfigData> eVar = this.f25702c;
                p337za.r.Companion companion = p337za.r.INSTANCE;
                eVar.resumeWith(p337za.r.b(p337za.s.a(new Throwable("SCALP load failed // " + error))));
            } catch (IllegalStateException unused) {
                a4.n.a.d(J.this.m(), transactionEventKey.getId(), false, p005a4.c.f14666n0, J.this.l().get(), "CLIENT_FAILURE", "EXTRA_RESUME", "scalp(errorblock)", null, true, 130, null);
                X3.a aVarI2 = J.this.i();
                String TAG2 = J.INSTANCE.a();
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarI2, TAG2, "SCALP coroutine double resume trapped // error block", null, 4, null);
            }
        }
    }

    public J() {
        C1869d.a().x(this);
        com.disney.id.android.lightbox.k kVar = null;
        com.disney.id.android.lightbox.k kVarC = com.disney.id.android.lightbox.r.c(o(), null, 1, null);
        if (kVarC == null) {
            X3.a aVarI = i();
            String TAG = f25684m;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.b(aVarI, TAG, "Unable to get webView", null, 4, null);
        } else {
            kVar = kVarC;
        }
        this.oneIDWebView = kVar;
    }

    @Override // com.disney.id.android.W
    public Object a(TrackerEventKey trackerEventKey, Ca.e<? super ConfigData> eVar) throws Throwable {
        Profile profile;
        Ca.k kVar = new Ca.k(Da.b.c(eVar));
        TrackerEventKey trackerEventKeyC = a4.n.a.c(m(), trackerEventKey.getId(), p005a4.c.f14674r0, l().get(), "from(sdkinit)", null, 16, null);
        Guest guest = g().get();
        String ageBand = (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand();
        com.disney.id.android.lightbox.k kVar2 = this.oneIDWebView;
        k().g(trackerEventKeyC.getId(), f(), ageBand, new c(trackerEventKeyC, kVar, kVar2 != null ? kVar2.getLightboxReady() : false));
        Object objA = kVar.a();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    @Override // com.disney.id.android.W
    public boolean b(TrackerEventKey conversationEventKey, boolean z10, boolean previousLightboxReadyState) {
        Context contextF;
        com.disney.id.android.lightbox.k kVar;
        boolean zA;
        boolean z11;
        com.disney.id.android.lightbox.k kVar2;
        com.disney.id.android.lightbox.k kVar3;
        C4448t.f(conversationEventKey, "conversationEventKey");
        p005a4.k kVarH = m().h(conversationEventKey);
        p(e().b());
        com.disney.id.android.lightbox.k kVar4 = this.oneIDWebView;
        if (kVar4 != null) {
            kVar4.f(n());
        }
        if (z10 || (kVar2 = this.oneIDWebView) == null) {
            X3.a aVarI = i();
            String TAG = f25684m;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarI, TAG, "Bundler telling webview to load bundle", null, 4, null);
            if (kVarH != null) {
                kVarH.a(null, null, "bundle(loading)");
            }
            contextF = f();
            kVar = this.oneIDWebView;
            if (kVar != null) {
                zA = com.disney.id.android.lightbox.k.a.a(kVar, contextF, conversationEventKey, false, 4, null);
            } else {
                zA = false;
            }
            z11 = zA;
        } else {
            z11 = true;
            if (kVar2.getBundleLoaded()) {
                X3.a aVarI2 = i();
                String TAG2 = f25684m;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarI2, TAG2, "Bundler resetting lightboxReady to " + previousLightboxReadyState, null, 4, null);
                if (kVarH != null) {
                    kVarH.a(null, null, "bundle(loaded)");
                }
                com.disney.id.android.lightbox.k kVar5 = this.oneIDWebView;
                if (kVar5 != null) {
                    kVar5.setLightboxReady(previousLightboxReadyState);
                }
                com.disney.id.android.lightbox.k kVar6 = this.oneIDWebView;
                if (kVar6 != null && kVar6.getLightboxReady() && (kVar3 = this.oneIDWebView) != null) {
                    kVar3.e();
                }
                a4.n.a.a(m(), conversationEventKey, false, null, null, null, false, 62, null);
            } else {
                X3.a aVarI3 = i();
                String TAG3 = f25684m;
                C4448t.e(TAG3, "TAG");
                X3.a.C0149a.a(aVarI3, TAG3, "Bundler telling webview to load bundle", null, 4, null);
                if (kVarH != null) {
                    kVarH.a(null, null, "bundle(loading)");
                }
                contextF = f();
                kVar = this.oneIDWebView;
                if (kVar != null) {
                    zA = com.disney.id.android.lightbox.k.a.a(kVar, contextF, conversationEventKey, false, 4, null);
                } else {
                    zA = false;
                }
                z11 = zA;
            }
        }
        if (z11 && h().getCurrentState() != P.Renewing) {
            InterfaceC2549m interfaceC2549mH = h();
            P p10 = P.Ready;
            interfaceC2549mH.e(p10);
            TrackerEventKey trackerEventKey = h().getTrackerEventKey();
            if ((trackerEventKey != null ? trackerEventKey.getId() : null) != null) {
                p005a4.n nVarM = m();
                TrackerEventKey trackerEventKey2 = h().getTrackerEventKey();
                C4448t.c(trackerEventKey2);
                a4.n.a.a(nVarM, trackerEventKey2, false, null, null, "oneidstate(" + p10 + ")", false, 44, null);
                h().f(null);
            }
        }
        return z11;
    }

    @Override // com.disney.id.android.W
    public Object c(TrackerEventKey trackerEventKey, ConfigData configData, Ca.e<? super Boolean> eVar) throws Throwable {
        Ca.k kVar = new Ca.k(Da.b.c(eVar));
        b bVar = new b(trackerEventKey, configData, kVar);
        X3.a aVarI = i();
        String TAG = f25684m;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarI, TAG, "Attempting to initialize bundler // userVersion =" + configData.getUseVersion() + ", URL = " + configData.getBundlerURL(), null, 4, null);
        e().a(trackerEventKey.getId(), configData.getUseVersion(), configData.getBundlerURL(), bVar);
        Object objA = kVar.a();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA;
    }

    public final S3.a e() {
        S3.a aVar = this.bundler;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("bundler");
        return null;
    }

    public final Context f() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        C4448t.w("context");
        return null;
    }

    public final InterfaceC2542k g() {
        InterfaceC2542k interfaceC2542k = this.guestHandler;
        if (interfaceC2542k != null) {
            return interfaceC2542k;
        }
        C4448t.w("guestHandler");
        return null;
    }

    public final InterfaceC2549m h() {
        InterfaceC2549m interfaceC2549m = this.initializationCallbackHolder;
        if (interfaceC2549m != null) {
            return interfaceC2549m;
        }
        C4448t.w("initializationCallbackHolder");
        return null;
    }

    public final X3.a i() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final com.disney.id.android.lightbox.k getOneIDWebView() {
        return this.oneIDWebView;
    }

    public final Y k() {
        Y y10 = this.scalpController;
        if (y10 != null) {
            return y10;
        }
        C4448t.w("scalpController");
        return null;
    }

    public final Z l() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final p005a4.n m() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }

    public final String n() {
        String str = this.version;
        if (str != null) {
            return str;
        }
        C4448t.w("version");
        return null;
    }

    public final com.disney.id.android.lightbox.r o() {
        com.disney.id.android.lightbox.r rVar = this.webViewFactory;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("webViewFactory");
        return null;
    }

    public final void p(String str) {
        C4448t.f(str, "<set-?>");
        this.version = str;
    }
}
