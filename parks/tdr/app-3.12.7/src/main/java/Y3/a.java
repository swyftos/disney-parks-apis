package Y3;

import U3.C1869d;
import Ua.s;
import android.content.Context;
import com.disney.id.android.Z;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p005a4.k;
import p005a4.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.E;
import p314y0.e;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010$\u001a\n !*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\u001b\u0010#R\"\u0010+\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(\"\u0004\b)\u0010*R\"\u00102\u001a\u00020,8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b\u001c\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010A\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b\u001a\u0010>\"\u0004\b?\u0010@¨\u0006B"}, d2 = {"LY3/a;", "", "", "clientId", "environment", "languageCode", "ageBand", "countryCode", "forceVersion", "Landroid/content/Context;", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "LY3/a$a;", "listener", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "Lza/G;", "b", "(LY3/a$a;Lcom/disney/id/android/tracker/TrackerEventKey;)V", "loadLangPref", "loadAgeBand", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "e", "f", "g", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "kotlin.jvm.PlatformType", "h", "()Ljava/lang/String;", "TAG", "Lcom/disney/id/android/services/BundlerService;", "i", "Lcom/disney/id/android/services/BundlerService;", "()Lcom/disney/id/android/services/BundlerService;", "setBundlerService$OneID_release", "(Lcom/disney/id/android/services/BundlerService;)V", "bundlerService", "La4/n;", "j", "La4/n;", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "k", "Lcom/disney/id/android/Z;", "getSwid$OneID_release", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "LX3/a;", "l", "LX3/a;", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String clientId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String environment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String languageCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String ageBand;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String countryCode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String forceVersion;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public BundlerService bundlerService;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public n tracker;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: Y3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LY3/a$a;", "", "Lorg/json/JSONObject;", "config", "Lza/G;", "b", "(Lorg/json/JSONObject;)V", "", "error", "a", "(Ljava/lang/String;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface InterfaceC0152a {
        void a(String error);

        void b(JSONObject config);
    }

    /* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Y3/a$b", "Lretrofit2/Callback;", "Lqb/E;", "Lretrofit2/Call;", "call", "Lretrofit2/Response;", "response", "Lza/G;", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "", "t", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b implements Callback<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0152a f13601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f13602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f13603c;

        b(InterfaceC0152a interfaceC0152a, TrackerEventKey trackerEventKey, a aVar) {
            this.f13601a = interfaceC0152a;
            this.f13602b = trackerEventKey;
            this.f13603c = aVar;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<E> call, Throwable t10) {
            k kVarH;
            C4448t.f(call, "call");
            C4448t.f(t10, "t");
            if (this.f13602b != null && (kVarH = this.f13603c.f().h(this.f13602b)) != null) {
                kVarH.a(null, null, "throwable(" + t10.getMessage() + ")");
            }
            X3.a aVarC = this.f13603c.c();
            String TAG = this.f13603c.getTAG();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.b(aVarC, TAG, "This is throwable message: " + t10.getLocalizedMessage(), null, 4, null);
            if (t10 instanceof IOException) {
                X3.a aVarC2 = this.f13603c.c();
                String TAG2 = this.f13603c.getTAG();
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.b(aVarC2, TAG2, "A connection error occurred", null, 4, null);
            } else {
                X3.a aVarC3 = this.f13603c.c();
                String TAG3 = this.f13603c.getTAG();
                C4448t.e(TAG3, "TAG");
                X3.a.C0149a.b(aVarC3, TAG3, "Call Failed", null, 4, null);
            }
            InterfaceC0152a interfaceC0152a = this.f13601a;
            if (interfaceC0152a != null) {
                String localizedMessage = t10.getLocalizedMessage();
                if (localizedMessage != null) {
                    t10 = localizedMessage;
                }
                interfaceC0152a.a(String.valueOf(t10));
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<E> call, Response<E> response) {
            k kVarH;
            C4448t.f(call, "call");
            C4448t.f(response, "response");
            E eBody = response.body();
            if (eBody != null) {
                InterfaceC0152a interfaceC0152a = this.f13601a;
                if (interfaceC0152a != null) {
                    interfaceC0152a.b(new JSONObject(eBody.string()));
                    return;
                }
                return;
            }
            if (this.f13602b != null && (kVarH = this.f13603c.f().h(this.f13602b)) != null) {
                kVarH.a(null, null, "Site Config Returning Null");
            }
            InterfaceC0152a interfaceC0152a2 = this.f13601a;
            if (interfaceC0152a2 != null) {
                interfaceC0152a2.a("Site Config Returning Null");
            }
        }
    }

    public a(String clientId, String environment, String languageCode, String str, String str2, String str3, Context context) {
        C4448t.f(clientId, "clientId");
        C4448t.f(environment, "environment");
        C4448t.f(languageCode, "languageCode");
        C4448t.f(context, "context");
        this.clientId = clientId;
        this.environment = environment;
        this.languageCode = languageCode;
        this.ageBand = str;
        this.countryCode = str2;
        this.forceVersion = str3;
        this.context = context;
        C1869d.a().h(this);
        this.TAG = a.class.getSimpleName();
    }

    public final BundlerService a() {
        BundlerService bundlerService = this.bundlerService;
        if (bundlerService != null) {
            return bundlerService;
        }
        C4448t.w("bundlerService");
        return null;
    }

    public final void b(InterfaceC0152a listener, TrackerEventKey transactionEventKey) {
        a().getSiteConfig(d(this.languageCode, this.ageBand, this.countryCode, this.forceVersion)).enqueue(new b(listener, transactionEventKey, this));
    }

    public final X3.a c() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public final String d(String loadLangPref, String loadAgeBand, String countryCode, String forceVersion) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://");
        String str = this.environment;
        Locale ROOT = Locale.ROOT;
        String lowerCase = str.toLowerCase(ROOT);
        C4448t.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        switch (lowerCase) {
            case "qa":
            case "dev":
                sb2.append("uiv4-qa");
                break;
            case "stg":
                sb2.append("stg.cdn");
                break;
            case "val":
                sb2.append("uiv4-val");
                break;
            case "edna":
                sb2.append("edna.cdn");
                break;
            default:
                sb2.append("cdn");
                break;
        }
        sb2.append(".registerdisney.go.com/v4/config/mobile/");
        sb2.append(this.clientId);
        sb2.append('-');
        if (s.z(this.environment, "stg", true)) {
            sb2.append("STAGE");
        } else if (s.z(this.environment, "edna", true)) {
            sb2.append("QA");
        } else {
            String str2 = this.environment;
            C4448t.e(ROOT, "ROOT");
            String upperCase = str2.toUpperCase(ROOT);
            C4448t.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            sb2.append(upperCase);
        }
        sb2.append('/');
        sb2.append(loadLangPref);
        HashMap map = new HashMap();
        if (loadAgeBand != null) {
            map.put("ageBand", loadAgeBand);
        }
        if (countryCode != null) {
            map.put("countryCode", countryCode);
        }
        if (forceVersion != null) {
            map.put("forceVersion", forceVersion);
        }
        map.put("version", "v4");
        if (!map.isEmpty()) {
            sb2.append('?');
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                sb2.append(str3);
                sb2.append('=');
                sb2.append(str4);
                sb2.append('&');
            }
            sb2.deleteCharAt(sb2.length() - 1);
        }
        String string = sb2.toString();
        C4448t.e(string, "builder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    public final n f() {
        n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
