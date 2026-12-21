package com.disney.id.android;

import U3.C1869d;
import Ua.C1878d;
import Xa.C2042c0;
import Xa.C2057k;
import android.content.Context;
import android.content.res.Resources;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.properties.ObservableProperty;

/* JADX INFO: compiled from: OneIDSCALPController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 )2\u00020\u0001:\u0002\u001d4B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ%\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b%\u0010\u001eJ/\u0010)\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n\u0018\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n\u0018\u0001`(H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0004H\u0000¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0004H\u0000¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0016¢\u0006\u0004\b4\u00103R/\u00108\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R:\u0010B\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u000105\u0012\u0006\u0012\u0004\u0018\u000105\u0012\u0004\u0012\u00020\f\u0018\u00010<8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010I\u001a\u00020C8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b2\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010P\u001a\u00020J8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010_\u001a\u00020Y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010f\u001a\u00020`8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010o\u001a\u0004\bp\u0010$\"\u0004\bq\u0010\u000eR$\u0010t\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010o\u001a\u0004\br\u0010$\"\u0004\bs\u0010\u000eR\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\"\u0010}\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bz\u0010o\u001a\u0004\b{\u0010$\"\u0004\b|\u0010\u000eR&\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b~\u0010x\u001a\u0004\b\u007f\u0010\u001e\"\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010x\u001a\u0005\b\u0083\u0001\u0010\u001e\"\u0005\bu\u0010\u0081\u0001R%\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b\b\u0010x\u001a\u0004\bR\u0010\u001e\"\u0005\bh\u0010\u0081\u0001R\u0019\u0010\u0087\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\r\u0010\u0086\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/id/android/M;", "Lcom/disney/id/android/Y;", "<init>", "()V", "", "version", "ageBand", "Lza/q;", "p", "(Ljava/lang/String;Ljava/lang/String;)Lza/q;", "Lorg/json/JSONObject;", "mobileConfig", "Lza/G;", "q", "(Lorg/json/JSONObject;)V", "config", "E", "forceVersion", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "conversationId", "Landroid/content/Context;", "context", "Lcom/disney/id/android/Y$a;", "listener", "g", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/Y$a;)V", "a", "()Ljava/lang/String;", "i", "textId", "f", "(Ljava/lang/String;)Ljava/lang/String;", "t", "()Lorg/json/JSONObject;", "v", "Ljava/util/HashMap;", "Lcom/disney/id/android/a;", "Lkotlin/collections/HashMap;", "r", "()Ljava/util/HashMap;", "languagePref", "Ljava/io/InputStream;", "F", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;", "D", "(Landroid/content/Context;Ljava/lang/String;)V", "", "c", "()Z", "b", "Lcom/disney/id/android/Y$b;", "<set-?>", "Lkotlin/properties/d;", "isLoaded", "()Lcom/disney/id/android/Y$b;", "G", "(Lcom/disney/id/android/Y$b;)V", "Lkotlin/Function2;", "LKa/p;", "y", "()LKa/p;", "setOnLoadedChanged", "(LKa/p;)V", "onLoadedChanged", "LW3/c;", "LW3/c;", "z", "()LW3/c;", "setOneIDStorage$OneID_release", "(LW3/c;)V", "oneIDStorage", "LX3/a;", "LX3/a;", "x", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/f;", "e", "Lcom/disney/id/android/f;", "u", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "B", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "La4/n;", "La4/n;", "C", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/X;", "h", "Lcom/disney/id/android/X;", "A", "()Lcom/disney/id/android/X;", "setScalpConfigHandler$OneID_release", "(Lcom/disney/id/android/X;)V", "scalpConfigHandler", "Lorg/json/JSONObject;", "getMobileConfig$OneID_release", "setMobileConfig$OneID_release", "getSiteConfig$OneID_release", "setSiteConfig$OneID_release", "siteConfig", "k", "Lcom/disney/id/android/Y$a;", "l", "Ljava/lang/String;", "previouslyUsedLanguageCode", "m", "w", "H", "localizedStrings", "n", "getAgeBand", "setAgeBand", "(Ljava/lang/String;)V", "o", "s", "assertedCountry", "Lcom/disney/id/android/M$b;", "Lcom/disney/id/android/M$b;", "configCallback", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class M implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p144kotlin.properties.d isLoaded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Ka.p<? super Y.b, ? super Y.b, p337za.G> onLoadedChanged;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.c oneIDStorage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2537f configHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X scalpConfigHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private JSONObject mobileConfig;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private JSONObject siteConfig;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Y.a listener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String previouslyUsedLanguageCode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public JSONObject localizedStrings;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String ageBand;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String assertedCountry;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String forceVersion;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private b configCallback;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final /* synthetic */ Qa.m<Object>[] f25706s = {p144kotlin.jvm.internal.O.d(new p144kotlin.jvm.internal.A(M.class, "isLoaded", "isLoaded()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", 0))};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f25707t = M.class.getSimpleName();

    /* JADX INFO: compiled from: OneIDSCALPController.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/M$b;", "LY3/a$a;", "Lcom/disney/id/android/M;", "controller", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "<init>", "(Lcom/disney/id/android/M;Lcom/disney/id/android/tracker/TrackerEventKey;)V", "Lorg/json/JSONObject;", "config", "Lza/G;", "b", "(Lorg/json/JSONObject;)V", "", "error", "a", "(Ljava/lang/String;)V", "Lcom/disney/id/android/M;", "c", "()Lcom/disney/id/android/M;", "Lcom/disney/id/android/tracker/TrackerEventKey;", "getTransactionEventKey", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    private static final class b implements Y3.a.InterfaceC0152a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final M controller;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final TrackerEventKey transactionEventKey;

        /* JADX INFO: compiled from: OneIDSCALPController.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneIDSCALPController$SCALPListener$onConfigLoadFailure$1", f = "OneIDSCALPController.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super p337za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f25727j;

            a(Ca.e<? super a> eVar) {
                super(2, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
                return b.this.new a(eVar);
            }

            @Override // Ka.p
            public final Object invoke(Xa.L l10, Ca.e<? super p337za.G> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f25727j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                b.this.getController().G(Y.b.FailedToDownload);
                return p337za.G.f62060a;
            }
        }

        public b(M controller, TrackerEventKey transactionEventKey) {
            C4448t.f(controller, "controller");
            C4448t.f(transactionEventKey, "transactionEventKey");
            this.controller = controller;
            this.transactionEventKey = transactionEventKey;
        }

        @Override // Y3.a.InterfaceC0152a
        public void a(String error) {
            C4448t.f(error, "error");
            X3.a aVarX = this.controller.x();
            String TAG = M.f25707t;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.b(aVarX, TAG, error, null, 4, null);
            p005a4.k kVarH = this.controller.C().h(this.transactionEventKey);
            Y.a aVar = null;
            if (kVarH != null) {
                kVarH.a(null, null, "error(" + error + ")");
            }
            C2057k.d(Xa.M.a(C2042c0.c()), null, null, new a(null), 3, null);
            Y.a aVar2 = this.controller.listener;
            if (aVar2 == null) {
                C4448t.w("listener");
            } else {
                aVar = aVar2;
            }
            aVar.b(this.transactionEventKey, error);
        }

        @Override // Y3.a.InterfaceC0152a
        public void b(JSONObject config) {
            C4448t.f(config, "config");
            this.controller.E(config);
            this.controller.q(config);
            a4.n.a.a(this.controller.C(), this.transactionEventKey, false, null, null, null, false, 62, null);
            Y.a aVar = this.controller.listener;
            if (aVar == null) {
                C4448t.w("listener");
                aVar = null;
            }
            aVar.a(this.controller.a(), this.controller.i());
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final M getController() {
            return this.controller;
        }
    }

    /* JADX INFO: compiled from: OneIDSCALPController.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneIDSCALPController$populateController$2", f = "OneIDSCALPController.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super p337za.G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25729j;

        c(Ca.e<? super c> eVar) {
            super(2, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
            return M.this.new c(eVar);
        }

        @Override // Ka.p
        public final Object invoke(Xa.L l10, Ca.e<? super p337za.G> eVar) {
            return ((c) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f25729j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            M.this.G(Y.b.Downloaded);
            return p337za.G.f62060a;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/M$d", "Lkotlin/properties/b;", "LQa/m;", "property", "oldValue", "newValue", "Lza/G;", "afterChange", "(LQa/m;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class d extends ObservableProperty<Y.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ M f25731a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, M m10) {
            super(obj);
            this.f25731a = m10;
        }

        @Override // p144kotlin.properties.ObservableProperty
        protected void afterChange(Qa.m<?> property, Y.b oldValue, Y.b newValue) {
            C4448t.f(property, "property");
            Y.b bVar = newValue;
            Y.b bVar2 = oldValue;
            Ka.p<Y.b, Y.b, p337za.G> pVarY = this.f25731a.y();
            if (pVarY != null) {
                pVarY.invoke(bVar2, bVar);
            }
        }
    }

    public M() {
        p144kotlin.properties.a aVar = p144kotlin.properties.a.f47295a;
        this.isLoaded = new d(null, this);
        C1869d.a().z(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(JSONObject config) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        this.mobileConfig = config;
        this.siteConfig = config.optJSONObject("siteConfig");
        A().b(v());
        JSONObject jSONObjectOptJSONObject3 = config.optJSONObject("l10n");
        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("mobile")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) != null) {
            H(jSONObjectOptJSONObject2);
        }
        C().d(a());
        C2057k.d(Xa.M.a(C2042c0.c()), null, null, new c(null), 3, null);
    }

    private final p337za.q<String, String> p(String version, String ageBand) {
        C2535d c2535d = u().get();
        String str = "mobileConfig:" + version + ":" + c2535d.getClientId() + ":" + c2535d.getEnvironment().name() + ":" + c2535d.getLanguage() + ":" + ageBand + ":" + getAssertedCountry();
        return new p337za.q<>(str, str + ":ts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(JSONObject mobileConfig) {
        String version = mobileConfig.optString("useVersion", "vx");
        C4448t.e(version, "version");
        p337za.q<String, String> qVarP = p(version, this.ageBand);
        String strA = qVarP.a();
        z().putLong(qVarP.b(), new Date().getTime());
        W3.c cVarZ = z();
        String string = mobileConfig.toString();
        C4448t.e(string, "mobileConfig.toString()");
        cVarZ.putString(strA, string);
    }

    public final X A() {
        X x10 = this.scalpConfigHandler;
        if (x10 != null) {
            return x10;
        }
        C4448t.w("scalpConfigHandler");
        return null;
    }

    public final Z B() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final p005a4.n C() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }

    public final void D(Context context, String languagePref) throws IOException {
        JSONObject jSONObjectOptJSONObject;
        C4448t.f(context, "context");
        C4448t.f(languagePref, "languagePref");
        InputStream inputStreamF = F(context, languagePref);
        if (inputStreamF == null) {
            inputStreamF = F(context, "en-US");
        }
        if (inputStreamF != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamF, C1878d.UTF_8), 8192);
            try {
                String strC = Ia.k.c(bufferedReader);
                Ia.b.a(bufferedReader, null);
                if (strC.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(strC).optJSONObject("mobile");
                        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("message")) == null) {
                            return;
                        }
                        C4448t.e(jSONObjectOptJSONObject, "optJSONObject(L10N_MESSAGE_KEY)");
                        H(jSONObjectOptJSONObject);
                    } catch (JSONException e10) {
                        X3.a aVarX = x();
                        String TAG = f25707t;
                        C4448t.e(TAG, "TAG");
                        aVarX.c(TAG, "Unable to serialize locally stored text file to JSON", e10);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(bufferedReader, th);
                    throw th2;
                }
            }
        }
    }

    public final InputStream F(Context context, String languagePref) {
        C4448t.f(context, "context");
        C4448t.f(languagePref, "languagePref");
        p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
        String str = String.format(Locale.US, "did_%s", Arrays.copyOf(new Object[]{languagePref}, 1));
        C4448t.e(str, "format(locale, format, *args)");
        String strG = Ua.s.G(str, '-', '_', false, 4, null);
        Locale ROOT = Locale.ROOT;
        C4448t.e(ROOT, "ROOT");
        String lowerCase = strG.toLowerCase(ROOT);
        C4448t.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        try {
            return context.getResources().openRawResource(context.getResources().getIdentifier(lowerCase, "raw", context.getPackageName()));
        } catch (Resources.NotFoundException e10) {
            X3.a aVarX = x();
            String TAG = f25707t;
            C4448t.e(TAG, "TAG");
            aVarX.c(TAG, "Unable to find resource stream for language: " + languagePref, e10);
            return null;
        } catch (Exception e11) {
            X3.a aVarX2 = x();
            String TAG2 = f25707t;
            C4448t.e(TAG2, "TAG");
            aVarX2.c(TAG2, "Error opening stream for language: " + languagePref, e11);
            return null;
        }
    }

    public void G(Y.b bVar) {
        this.isLoaded.setValue(this, f25706s[0], bVar);
    }

    public final void H(JSONObject jSONObject) {
        C4448t.f(jSONObject, "<set-?>");
        this.localizedStrings = jSONObject;
    }

    @Override // com.disney.id.android.Y
    public String a() {
        String strC;
        JSONObject jSONObject = this.mobileConfig;
        return (jSONObject == null || (strC = com.disney.id.android.extensions.a.c(jSONObject, "useVersion")) == null) ? "v2" : strC;
    }

    @Override // com.disney.id.android.Y
    public boolean b() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (z().getBoolean("notificationExpiredEnabled", false)) {
            return true;
        }
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("session")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("expiredNotification")) == null) {
            return false;
        }
        return jSONObjectOptJSONObject2.optBoolean("enabled");
    }

    @Override // com.disney.id.android.Y
    public boolean c() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("uiConfig")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("touchId")) == null) {
            return false;
        }
        return jSONObjectOptJSONObject2.optBoolean("enabled");
    }

    @Override // com.disney.id.android.Y
    public String d(String ageBand, String forceVersion) {
        p337za.q<String, String> qVarP = p("v2", ageBand);
        String strA = qVarP.a();
        String strB = qVarP.b();
        p337za.q<String, String> qVarP2 = p("v4", ageBand);
        String strA2 = qVarP2.a();
        String strB2 = qVarP2.b();
        boolean zContains = z().contains(strA);
        boolean zContains2 = z().contains(strA2);
        if (C4448t.a(forceVersion, "v2")) {
            zContains2 = false;
        } else if (C4448t.a(forceVersion, "v4")) {
            zContains = false;
        }
        if (!zContains2 || !zContains) {
            if (zContains2) {
                return "v4";
            }
            if (zContains) {
                return "v2";
            }
            return null;
        }
        Long lA = z().a(strB, -2L);
        C4448t.d(lA, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = lA.longValue();
        Long lA2 = z().a(strB2, -1L);
        C4448t.d(lA2, "null cannot be cast to non-null type kotlin.Long");
        return lA2.longValue() >= jLongValue ? "v4" : "v2";
    }

    @Override // com.disney.id.android.Y
    /* JADX INFO: renamed from: e, reason: from getter */
    public String getForceVersion() {
        return this.forceVersion;
    }

    @Override // com.disney.id.android.Y
    public String f(String textId) {
        C4448t.f(textId, "textId");
        String strOptString = w().optString(textId, textId);
        C4448t.e(strOptString, "localizedStrings.optString(textId, textId)");
        return strOptString;
    }

    @Override // com.disney.id.android.Y
    public void g(String conversationId, Context context, String ageBand, Y.a listener) throws IOException {
        C4448t.f(context, "context");
        C4448t.f(listener, "listener");
        this.ageBand = ageBand;
        this.listener = listener;
        C2535d c2535d = u().get();
        String language = c2535d.getLanguage();
        String str = this.previouslyUsedLanguageCode;
        if (str == null || !C4448t.a(str, language)) {
            D(context, language);
            this.previouslyUsedLanguageCode = language;
        }
        Y3.a aVar = new Y3.a(c2535d.getClientId(), c2535d.getEnvironment().toString(), language, ageBand, getAssertedCountry(), getForceVersion(), context);
        TrackerEventKey trackerEventKeyC = a4.n.a.c(C(), conversationId, p005a4.c.f14688y0, B().get(), null, null, 24, null);
        b bVar = new b(this, trackerEventKeyC);
        this.configCallback = bVar;
        aVar.b(bVar, trackerEventKeyC);
    }

    @Override // com.disney.id.android.Y
    public void h(String str) {
        this.forceVersion = str;
    }

    @Override // com.disney.id.android.Y
    public String i() {
        String str = EnvironmentConfiguration.INSTANCE.a(u().get().getEnvironment()).getBundlerURL() + "/v2";
        JSONObject jSONObject = this.mobileConfig;
        String strOptString = jSONObject != null ? jSONObject.optString("bundlerURL", str) : null;
        return strOptString == null ? str : strOptString;
    }

    @Override // com.disney.id.android.Y
    public void j(String version, String ageBand) {
        C4448t.f(version, "version");
        String strA = W3.c.a.a(z(), p(version, ageBand).a(), null, 2, null);
        if (strA != null) {
            E(new JSONObject(strA));
            this.ageBand = ageBand;
        }
    }

    @Override // com.disney.id.android.Y
    public void k(String str) {
        this.assertedCountry = str;
    }

    public HashMap<EnumC2532a, JSONObject> r() {
        JSONObject jSONObjectOptJSONObject;
        HashMap<EnumC2532a, JSONObject> map = new HashMap<>();
        JSONObject jSONObjectT = t();
        if (jSONObjectT != null && (jSONObjectOptJSONObject = jSONObjectT.optJSONObject("ageBands")) != null) {
            EnumC2532a enumC2532a = EnumC2532a.ADULT;
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(enumC2532a.getValue());
            if (jSONObjectOptJSONObject2 != null) {
                C4448t.e(jSONObjectOptJSONObject2, "optJSONObject(AgeBand.ADULT.value)");
                map.put(enumC2532a, jSONObjectOptJSONObject2);
            }
            EnumC2532a enumC2532a2 = EnumC2532a.TEEN;
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(enumC2532a2.getValue());
            if (jSONObjectOptJSONObject3 != null) {
                C4448t.e(jSONObjectOptJSONObject3, "optJSONObject(AgeBand.TEEN.value)");
                map.put(enumC2532a2, jSONObjectOptJSONObject3);
            }
            EnumC2532a enumC2532a3 = EnumC2532a.CHILD;
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(enumC2532a3.getValue());
            if (jSONObjectOptJSONObject4 != null) {
                C4448t.e(jSONObjectOptJSONObject4, "optJSONObject(AgeBand.CHILD.value)");
                map.put(enumC2532a3, jSONObjectOptJSONObject4);
            }
        }
        if (map.size() > 0) {
            return map;
        }
        return null;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public String getAssertedCountry() {
        return this.assertedCountry;
    }

    public JSONObject t() {
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject != null) {
            return jSONObject.optJSONObject("compliance");
        }
        return null;
    }

    public final InterfaceC2537f u() {
        InterfaceC2537f interfaceC2537f = this.configHandler;
        if (interfaceC2537f != null) {
            return interfaceC2537f;
        }
        C4448t.w("configHandler");
        return null;
    }

    public String v() {
        HashMap<EnumC2532a, JSONObject> mapR = r();
        if (mapR == null) {
            return null;
        }
        JSONObject jSONObject = mapR.get(EnumC2532a.ADULT);
        if (jSONObject != null) {
            C4448t.e(jSONObject, "ageBands[AgeBand.ADULT]");
            String strC = com.disney.id.android.extensions.a.c(jSONObject, "country");
            if (strC != null) {
                return strC;
            }
        }
        JSONObject jSONObject2 = mapR.get(EnumC2532a.TEEN);
        if (jSONObject2 != null) {
            C4448t.e(jSONObject2, "ageBands[AgeBand.TEEN]");
            String strC2 = com.disney.id.android.extensions.a.c(jSONObject2, "country");
            if (strC2 != null) {
                return strC2;
            }
        }
        JSONObject jSONObject3 = mapR.get(EnumC2532a.CHILD);
        if (jSONObject3 == null) {
            return null;
        }
        C4448t.e(jSONObject3, "ageBands[AgeBand.CHILD]");
        String strC3 = com.disney.id.android.extensions.a.c(jSONObject3, "country");
        if (strC3 != null) {
            return strC3;
        }
        return null;
    }

    public final JSONObject w() {
        JSONObject jSONObject = this.localizedStrings;
        if (jSONObject != null) {
            return jSONObject;
        }
        C4448t.w("localizedStrings");
        return null;
    }

    public final X3.a x() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public Ka.p<Y.b, Y.b, p337za.G> y() {
        return this.onLoadedChanged;
    }

    public final W3.c z() {
        W3.c cVar = this.oneIDStorage;
        if (cVar != null) {
            return cVar;
        }
        C4448t.w("oneIDStorage");
        return null;
    }
}
