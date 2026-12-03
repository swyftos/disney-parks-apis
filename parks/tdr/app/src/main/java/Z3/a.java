package Z3;

import Ua.s;
import V3.C0717d;
import android.content.Context;
import b4.k;
import b4.n;
import com.disney.id.android.Z;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import org.json.JSONObject;
import p123z0.e;
import qb.E;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010$\u001a\n !*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\u001b\u0010#R\"\u0010+\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(\"\u0004\b)\u0010*R\"\u00102\u001a\u00020,8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b\u001c\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010A\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b\u001a\u0010>\"\u0004\b?\u0010@¨\u0006B"}, d2 = {"LZ3/a;", "", "", "clientId", "environment", "languageCode", "ageBand", "countryCode", "forceVersion", "Landroid/content/Context;", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "LZ3/a$a;", "listener", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "Lza/G;", "b", "(LZ3/a$a;Lcom/disney/id/android/tracker/TrackerEventKey;)V", "loadLangPref", "loadAgeBand", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "e", "f", "g", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "kotlin.jvm.PlatformType", "h", "()Ljava/lang/String;", "TAG", "Lcom/disney/id/android/services/BundlerService;", "i", "Lcom/disney/id/android/services/BundlerService;", "()Lcom/disney/id/android/services/BundlerService;", "setBundlerService$OneID_release", "(Lcom/disney/id/android/services/BundlerService;)V", "bundlerService", "Lb4/n;", "j", "Lb4/n;", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "k", "Lcom/disney/id/android/Z;", "getSwid$OneID_release", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "LY3/a;", "l", "LY3/a;", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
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
    @o7.a
    public BundlerService bundlerService;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public n tracker;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: Z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LZ3/a$a;", "", "Lorg/json/JSONObject;", "config", "Lza/G;", "b", "(Lorg/json/JSONObject;)V", "", "error", "a", "(Ljava/lang/String;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface InterfaceC0064a {
        void a(String error);

        void b(JSONObject config);
    }

    /* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Z3/a$b", "Lretrofit2/Callback;", "Lqb/E;", "Lretrofit2/Call;", "call", "Lretrofit2/Response;", "response", "Lza/G;", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "", "t", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b implements Callback<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0064a f5434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f5435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f5436c;

        b(InterfaceC0064a interfaceC0064a, TrackerEventKey trackerEventKey, a aVar) {
            this.f5434a = interfaceC0064a;
            this.f5435b = trackerEventKey;
            this.f5436c = aVar;
        }

        public void onFailure(Call<E> call, Throwable t5) {
            k kVarH;
            t.f(call, "call");
            t.f(t5, "t");
            if (this.f5435b != null && (kVarH = this.f5436c.f().h(this.f5435b)) != null) {
                kVarH.a(null, null, "throwable(" + t5.getMessage() + ")");
            }
            Y3.a aVarC = this.f5436c.c();
            String tag = this.f5436c.getTAG();
            t.e(tag, "TAG");
            Y3.a.C0062a.b(aVarC, tag, "This is throwable message: " + t5.getLocalizedMessage(), null, 4, null);
            if (t5 instanceof IOException) {
                Y3.a aVarC2 = this.f5436c.c();
                String tag2 = this.f5436c.getTAG();
                t.e(tag2, "TAG");
                Y3.a.C0062a.b(aVarC2, tag2, "A connection error occurred", null, 4, null);
            } else {
                Y3.a aVarC3 = this.f5436c.c();
                String tag3 = this.f5436c.getTAG();
                t.e(tag3, "TAG");
                Y3.a.C0062a.b(aVarC3, tag3, "Call Failed", null, 4, null);
            }
            InterfaceC0064a interfaceC0064a = this.f5434a;
            if (interfaceC0064a != null) {
                String localizedMessage = t5.getLocalizedMessage();
                if (localizedMessage != null) {
                    t5 = localizedMessage;
                }
                interfaceC0064a.a(String.valueOf(t5));
            }
        }

        public void onResponse(Call<E> call, Response<E> response) {
            k kVarH;
            t.f(call, "call");
            t.f(response, "response");
            E e5 = (E) response.body();
            if (e5 != null) {
                InterfaceC0064a interfaceC0064a = this.f5434a;
                if (interfaceC0064a != null) {
                    interfaceC0064a.b(new JSONObject(e5.string()));
                    return;
                }
                return;
            }
            if (this.f5435b != null && (kVarH = this.f5436c.f().h(this.f5435b)) != null) {
                kVarH.a(null, null, "Site Config Returning Null");
            }
            InterfaceC0064a interfaceC0064a2 = this.f5434a;
            if (interfaceC0064a2 != null) {
                interfaceC0064a2.a("Site Config Returning Null");
            }
        }
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, Context context) {
        t.f(str, "clientId");
        t.f(str2, "environment");
        t.f(str3, "languageCode");
        t.f(context, "context");
        this.clientId = str;
        this.environment = str2;
        this.languageCode = str3;
        this.ageBand = str4;
        this.countryCode = str5;
        this.forceVersion = str6;
        this.context = context;
        C0717d.a().c(this);
        this.TAG = a.class.getSimpleName();
    }

    public final BundlerService a() {
        BundlerService bundlerService = this.bundlerService;
        if (bundlerService != null) {
            return bundlerService;
        }
        t.w("bundlerService");
        return null;
    }

    public final void b(InterfaceC0064a listener, TrackerEventKey transactionEventKey) {
        a().getSiteConfig(d(this.languageCode, this.ageBand, this.countryCode, this.forceVersion)).enqueue(new b(listener, transactionEventKey, this));
    }

    public final Y3.a c() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        t.w("logger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public final String d(String loadLangPref, String loadAgeBand, String countryCode, String forceVersion) {
        StringBuilder sb = new StringBuilder();
        sb.append("https://");
        String str = this.environment;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        t.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        switch (lowerCase) {
            case "qa":
            case "dev":
                sb.append("uiv4-qa");
                break;
            case "stg":
                sb.append("stg.cdn");
                break;
            case "val":
                sb.append("uiv4-val");
                break;
            case "edna":
                sb.append("edna.cdn");
                break;
            default:
                sb.append("cdn");
                break;
        }
        sb.append(".registerdisney.go.com/v4/config/mobile/");
        sb.append(this.clientId);
        sb.append('-');
        if (s.z(this.environment, "stg", true)) {
            sb.append("STAGE");
        } else if (s.z(this.environment, "edna", true)) {
            sb.append("QA");
        } else {
            String str2 = this.environment;
            t.e(locale, "ROOT");
            String upperCase = str2.toUpperCase(locale);
            t.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            sb.append(upperCase);
        }
        sb.append('/');
        sb.append(loadLangPref);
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
            sb.append('?');
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                sb.append(str3);
                sb.append('=');
                sb.append(str4);
                sb.append('&');
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        t.e(string, "builder.toString()");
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
        t.w("tracker");
        return null;
    }
}
