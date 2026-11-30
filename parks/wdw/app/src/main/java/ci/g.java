package ci;

import ak.dc;
import ak.ik;
import ak.qb;
import android.app.Application;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001$B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\rH\u0001¢\u0006\u0004\b#\u0010\u0014R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010*R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,¨\u0006/"}, d2 = {"Lci/g;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tagId", "packageName", "userId", "Lak/dc;", "tagDownloader", "Lfj/e;", "deviceInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lak/dc;Lfj/e;)V", "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "onTagDownloaded", "Lkotlin/Function1;", "onFetchLocalTag", "f", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "n", "()V", ResidentOffersDataFactory.EMPTY_STRING, "isLocal", "m", "(Z)V", "Landroid/webkit/WebView;", "view", "tagData", "h", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "j", "k", "(Landroid/webkit/WebView;)V", "webView", "e", "l", "a", "Ljava/lang/String;", "b", "c", "d", "Lak/dc;", "Lfj/e;", "Lcj/c;", "Lcj/c;", "logger", "g", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String tagId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String packageName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final dc tagDownloader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final fj.e deviceInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: ci.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lci/g$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "b", "()Ljava/lang/String;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b() {
            JsonConfig.ProjectConfiguration projectConfigurationB;
            JsonConfig.WebView webView;
            pi.a aVarA = pi.a.INSTANCE.a();
            zi.b configuration = aVarA != null ? aVarA.getConfiguration() : null;
            if (configuration == null || (projectConfigurationB = configuration.b()) == null || (webView = projectConfigurationB.getWebView()) == null) {
                return null;
            }
            return webView.getTagId();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(g gVar) {
            super(0, gVar, g.class, "logTagNotAvailable", "logTagNotAvailable$library_release()V", 0);
        }

        public final Object invoke() {
            ((g) ((CallableReference) this).receiver).l();
            return Unit.INSTANCE;
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public final /* synthetic */ WebView p;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(WebView webView, String str) {
            super(0);
            this.p = webView;
            this.q = str;
        }

        public final Object invoke() {
            g.this.j(this.p, this.q);
            return Unit.INSTANCE;
        }
    }

    public static final class d extends Lambda implements Function1<String, Unit> {
        public final /* synthetic */ WebView p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(WebView webView) {
            super(1);
            this.p = webView;
        }

        public final Object invoke(Object obj) {
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "data");
            g.this.h(this.p, str);
            return Unit.INSTANCE;
        }
    }

    public g() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str) {
    }

    private final void f(String tagId, Function0<Unit> onTagDownloaded, Function1<? super String, Unit> onFetchLocalTag) {
        dc dcVar = this.tagDownloader;
        String str = this.packageName;
        String str2 = this.userId;
        b bVar = new b(this);
        dcVar.getClass();
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(onTagDownloaded, "onDownloaded");
        Intrinsics.checkNotNullParameter(onFetchLocalTag, "onFetchLocalTag");
        Intrinsics.checkNotNullParameter(bVar, "onTagNotAvailable");
        i.d(dcVar.d, (CoroutineContext) null, (r0) null, new qb(dcVar, tagId, str2, str, bVar, onFetchLocalTag, onTagDownloaded, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(String str) {
    }

    private final void m(boolean isLocal) {
        fj.d dVarC;
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("injectionType", isLocal ? "local" : "remote")});
        fj.e eVar = this.deviceInfo;
        mapMutableMapOf.put("connectionType", String.valueOf((eVar == null || (dVarC = eVar.c()) == null) ? -1 : dVarC.getValue()));
        tj.a.a.d("tag_injection", mapMutableMapOf);
    }

    private final void n() {
        fj.d dVarC;
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("tagAvailable", String.valueOf(this.tagId != null))});
        fj.e eVar = this.deviceInfo;
        mapMutableMapOf.put("connectionType", String.valueOf((eVar == null || (dVarC = eVar.c()) == null) ? -1 : dVarC.getValue()));
        tj.a.a.d("tag_injection", mapMutableMapOf);
    }

    public final void e(@Nullable WebView webView) {
        if (webView != null) {
            webView.evaluateJavascript("window.CS_isWebView = true;", new ValueCallback() { // from class: ci.f
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    g.d((String) obj);
                }
            });
        }
    }

    public final void h(@Nullable WebView view, @NotNull String tagData) {
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        this.logger.k("Injecting local tag into the WebView");
        m(true);
        e(view);
        if (view != null) {
            view.evaluateJavascript("\n            if (!Array.from(document.getElementsByTagName(\"script\")).some(script => {\n            const src = script.src;\n            return src && src.includes(\"contentsquare.net\") && /t.*\\\\.contentsquare\\\\.net/.test(src);\n        })) {\n            window._uxa = window._uxa || [];           \n            window._uxa.push(['setOption', 'isWebView', true]);\n            " + tagData + "\n        }", new ValueCallback() { // from class: ci.e
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    g.g((String) obj);
                }
            });
        }
    }

    public final void j(@Nullable WebView view, @NotNull String tagId) {
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        this.logger.k("Injecting tag into the WebView");
        m(false);
        e(view);
        if (view != null) {
            view.evaluateJavascript("(function () {\n    window._uxa = window._uxa || [];\n    window._uxa.push(['setOption', 'isWebView', true]);\n\n    var newScriptSrc = \"https://t.contentsquare.net/uxa/" + tagId + ".js\";\n    // match any subdomain of contentsquare.net in the old script's src\n    var oldScriptRegex = /https?:\\/\\/.*\\.contentsquare\\.net\\/wvt\\/web-view\\.js/;\n\n    var scripts = document.getElementsByTagName(\"script\");\n\n    // Remove old script if it matches the regex\n    for (var i = 0; i < scripts.length; i++) {\n        if (oldScriptRegex.test(scripts[i].src)) {\n            scripts[i].parentNode.removeChild(scripts[i]);\n            break; // Assuming there's only one instance of the old script\n        }\n    }\n\n    // Check if new script already exists\n    var scriptExists = Array.from(scripts).some(script => script.src === newScriptSrc);\n\n    // Inject new script if it doesn't exist\n    if (!scriptExists) {\n        var mt = document.createElement(\"script\");\n        mt.type = \"text/javascript\";\n        mt.async = true;\n        mt.src = newScriptSrc;\n        document.getElementsByTagName(\"head\")[0].appendChild(mt);\n    }\n})();", new ValueCallback() { // from class: ci.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    g.i((String) obj);
                }
            });
        }
    }

    public final void k(@Nullable WebView view) {
        Unit unit;
        String str = this.tagId;
        if (str != null) {
            if (str.length() <= 0 || Intrinsics.areEqual(str, "null")) {
                l();
            } else {
                f(str, new c(view, str), new d(view));
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            l();
        }
    }

    public final void l() {
        this.logger.k("Tracking tag is null or not available!");
        n();
    }

    public g(@Nullable String str, @NotNull String str2, @Nullable String str3, @NotNull dc dcVar, @Nullable fj.e eVar) {
        Intrinsics.checkNotNullParameter(str2, "packageName");
        Intrinsics.checkNotNullParameter(dcVar, "tagDownloader");
        this.tagId = str;
        this.packageName = str2;
        this.userId = str3;
        this.tagDownloader = dcVar;
        this.deviceInfo = eVar;
        this.logger = new cj.c("CsWebViewTagInjector");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ g(String str, String str2, String str3, dc dcVar, fj.e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        fj.e eVar2;
        ik ikVarF;
        Application applicationB;
        str = (i & 1) != 0 ? INSTANCE.b() : str;
        if ((i & 2) != 0) {
            wj.b bVarI = wj.b.i();
            str2 = (bVarI == null || (applicationB = bVarI.b()) == null) ? null : applicationB.getPackageName();
            if (str2 == null) {
                str2 = ResidentOffersDataFactory.EMPTY_STRING;
            }
        }
        if ((i & 4) != 0) {
            wj.c cVarC = wj.c.c();
            str3 = (cVarC == null || (ikVarF = cVarC.f()) == null) ? null : ikVarF.a();
        }
        dcVar = (i & 8) != 0 ? new dc() : dcVar;
        if ((i & 16) == 0) {
            eVar2 = eVar;
        } else {
            pi.a aVarA = pi.a.INSTANCE.a();
            if (aVarA != null) {
                eVar = aVarA.e();
                eVar2 = eVar;
            } else {
                eVar2 = null;
            }
        }
        this(str, str2, str3, dcVar, eVar2);
    }
}
