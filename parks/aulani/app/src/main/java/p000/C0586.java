package p000;

import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.bouncycastle.util.encoders.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖϖχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u000f\b\u0016\u0018\u0000 .2\u00020\u0001:\u0001.BA\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\"\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016J\"\u0010$\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020\"H\u0002J\u0014\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u001dH\u0002J\u0012\u0010'\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\"\u0010*\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016J4\u0010*\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016J,\u0010*\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016J4\u0010,\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/http/HttpClientImpl;", "Lcom/assaabloy/mobilekeys/api/internal/http/HttpClient;", "pinning", "", "Lcom/assaabloy/mobilekeys/api/tsm/Environment;", "connectTimeout", "", "readTimeout", "writeTimeout", "enablePlainText", "", "(Ljava/util/List;IIIZ)V", "LOGGER", "Lorg/slf4j/Logger;", "cookieJar", "com/assaabloy/mobilekeys/api/internal/http/HttpClientImpl$cookieJar$1", "Lcom/assaabloy/mobilekeys/api/internal/http/HttpClientImpl$cookieJar$1;", "okHttpClient", "Lokhttp3/OkHttpClient;", "handleResponse", "Lcom/assaabloy/mobilekeys/api/internal/http/HttpClientResponse;", "response", "Lokhttp3/Response;", "url", "Ljava/net/URL;", "logResponse", "", "responseCode", "responseContent", "", "makeRequest", "Lkotlin/Function0;", "requestUrl", "httpMethod", "Lcom/assaabloy/mobilekeys/api/internal/http/HttpClient$HttpMethod;", "authorization", "obfuscateSentRequestLog", "content", "removeDataFromPayload", "removeSensitiveDataFromJsonObject", "jsonObject", "Lcom/google/gson/JsonObject;", "sendRequest", "contentType", "setupConnection", "Lokhttp3/Call;", "Companion", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public class C0586 implements InterfaceC0605 {

    /* JADX INFO: renamed from: п043F043Fп043Fп043F, reason: contains not printable characters */
    public static final int f2671043F043F043F043F = 5000;

    /* JADX INFO: renamed from: п043Fпп043Fп043F, reason: contains not printable characters */
    public static final int f2673043F043F043F = 6000;

    /* JADX INFO: renamed from: пп043Fп043Fп043F, reason: contains not printable characters */
    public static final int f2675043F043F043F = 15000;

    /* JADX INFO: renamed from: п043F043F043F043Fп043F, reason: contains not printable characters */
    private final OkHttpClient f2678043F043F043F043F043F;

    /* JADX INFO: renamed from: п043Fппп043F043F, reason: contains not printable characters */
    private final C0589 f2679043F043F043F;

    /* JADX INFO: renamed from: ппппп043F043F, reason: contains not printable characters */
    private final Logger f2680043F043F;

    /* JADX INFO: renamed from: пппп043Fп043F, reason: contains not printable characters */
    public static final String f2677043F043F = C0441.m1559040F040F040F("y\n\u000b\b\u0006\u0001\u007f\u0014\n\u0011\u0011R\u000f\u0019\u0016\u0016", (char) (C0418.m1516046D046D046D() ^ 1672317603), (char) (C0418.m1516046D046D046D() ^ 1672317494));

    /* JADX INFO: renamed from: пп043F043F043Fп043F, reason: contains not printable characters */
    public static final C0587 f2674043F043F043F043F = new C0587(null);

    /* JADX INFO: renamed from: ппп043F043Fп043F, reason: contains not printable characters */
    private static final Charset f2676043F043F043F = Charset.forName(C0441.m1559040F040F040F("LL?'3", (char) (C0420.m1522046D046D() ^ 831683061), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));

    /* JADX INFO: renamed from: п043Fп043F043Fп043F, reason: contains not printable characters */
    private static final MediaType f2672043F043F043F043F = MediaType.parse(C0441.m1559040F040F040F("gwxusnm\u0002w~~@|\u0007\u0004\u0004Q7{\u0002{\u000e\u0010\u0003\u0013\\\u0016\u0016\tP\\", (char) (C0418.m1516046D046D046D() ^ 1672317621), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖϖχχ$ϖχχϖϖχχ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/http/HttpClientImpl$Companion;", "", "()V", "DEFAULT_CONNECT_TIMEOUT", "", "DEFAULT_CONTENT_TYPE", "", "DEFAULT_READ_TIMEOUT", "DEFAULT_WRITE_TIMEOUT", "JSON", "Lokhttp3/MediaType;", "UTF_8", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
    public static final class C0587 {
        private C0587() {
        }

        public /* synthetic */ C0587(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖϖχχ$ϖχϖχϖχχ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/assaabloy/mobilekeys/api/internal/http/HttpClientResponse;", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0588 extends Lambda implements Function0<C0578> {

        /* JADX INFO: renamed from: п043Fп043Fп043F043F, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC0605.EnumC0606 f2682043F043F043F043F;

        /* JADX INFO: renamed from: пп043F043Fп043F043F, reason: contains not printable characters */
        public final /* synthetic */ String f2683043F043F043F043F;

        /* JADX INFO: renamed from: ппп043Fп043F043F, reason: contains not printable characters */
        public final /* synthetic */ String f2684043F043F043F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0588(String str, InterfaceC0605.EnumC0606 enumC0606, String str2) {
            super(0);
            this.f2684043F043F043F = str;
            this.f2682043F043F043F043F = enumC0606;
            this.f2683043F043F043F043F = str2;
        }

        /* JADX INFO: renamed from: Њ040AЊЊ040A040A040A, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final C0578 invoke() {
            return C0586.this.mo2266040A040A040A040A(this.f2684043F043F043F, this.f2682043F043F043F043F, this.f2683043F043F043F043F);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖϖχχ$ϖϖϖχϖχχ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"com/assaabloy/mobilekeys/api/internal/http/HttpClientImpl$cookieJar$1", "Lokhttp3/CookieJar;", "cookieStore", "Ljava/util/HashMap;", "", "", "Lokhttp3/Cookie;", "loadForRequest", "url", "Lokhttp3/HttpUrl;", "saveFromResponse", "", "cookies", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
    public static final class C0589 implements CookieJar {

        /* JADX INFO: renamed from: пп043Fпп043F043F, reason: contains not printable characters */
        private final HashMap<String, List<Cookie>> f2685043F043F043F = new HashMap<>();

        public List<Cookie> loadForRequest(HttpUrl url) {
            Intrinsics.checkParameterIsNotNull(url, C0441.m1557040F040F040F040F("trm", (char) (C0421.m1523046D046D046D046D() ^ (-2116079843)), (char) (C0420.m1522046D046D() ^ 831683013), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
            List<Cookie> list = this.f2685043F043F043F.get(url.host());
            return list != null ? list : new ArrayList();
        }

        public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
            Intrinsics.checkParameterIsNotNull(url, C0441.m1557040F040F040F040F("\u0019C1", (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0418.m1516046D046D046D() ^ 1672317638), (char) (C0419.m1520046D046D046D() ^ 402053597)));
            Intrinsics.checkParameterIsNotNull(cookies, C0441.m1557040F040F040F040F("\"-,'$\u001f,", (char) (C0420.m1522046D046D() ^ 831682849), (char) (C0420.m1522046D046D() ^ 831682911), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            HashMap<String, List<Cookie>> map = this.f2685043F043F043F;
            String strHost = url.host();
            Intrinsics.checkExpressionValueIsNotNull(strHost, C0441.m1559040F040F040F("vrk,eknn!!", (char) (C0420.m1522046D046D() ^ 831683006), (char) (C0419.m1520046D046D046D() ^ 402053592)));
            map.put(strHost, cookies);
        }
    }

    public C0586() {
        this(null, 0, 0, 0, false, 31, null);
    }

    public C0586(List<? extends Environment> list) {
        this(list, 0, 0, 0, false, 30, null);
    }

    public C0586(List<? extends Environment> list, int i) {
        this(list, i, 0, 0, false, 28, null);
    }

    public C0586(List<? extends Environment> list, int i, int i2) {
        this(list, i, i2, 0, false, 24, null);
    }

    public C0586(List<? extends Environment> list, int i, int i2, int i3) {
        this(list, i, i2, i3, false, 16, null);
    }

    public C0586(List<? extends Environment> list, int i, int i2, int i3, boolean z) {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0586.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2680043F043F = logger;
        C0589 c0589 = new C0589();
        this.f2679043F043F043F = c0589;
        ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).build();
        OkHttpClient.Builder builderCookieJar = new OkHttpClient.Builder().connectTimeout(i, TimeUnit.MILLISECONDS).readTimeout(i2, TimeUnit.MILLISECONDS).writeTimeout(i3, TimeUnit.MILLISECONDS).followRedirects(true).followSslRedirects(true).retryOnConnectionFailure(true).cookieJar(c0589);
        if (!z) {
            builderCookieJar.connectionSpecs(CollectionsKt.listOf(connectionSpecBuild));
        }
        if (list != null) {
            CertificatePinner.Builder builder = new CertificatePinner.Builder();
            for (Environment environment : list) {
                builder.add(environment.host(), new String[]{environment.publicKey()});
            }
            builderCookieJar.certificatePinner(builder.build());
        }
        OkHttpClient okHttpClientBuild = builderCookieJar.build();
        Intrinsics.checkExpressionValueIsNotNull(okHttpClientBuild, C0441.m1559040F040F040F("E'uMNwm@eXV1s!iZ\u0012\u0003Bi,", (char) (C0418.m1516046D046D046D() ^ 1672317652), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        this.f2678043F043F043F043F043F = okHttpClientBuild;
    }

    public /* synthetic */ C0586(List list, int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : list, (i4 & 2) != 0 ? f2673043F043F043F : i, (i4 & 4) != 0 ? f2675043F043F043F : i2, (i4 & 8) != 0 ? f2671043F043F043F043F : i3, (i4 & 16) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: Њ040A040AЊ040A040A040A, reason: contains not printable characters */
    private final void m2258040A040A040A040A040A(URL url, int i, String str) {
        Object string;
        Object objValueOf;
        if (C0578.m2249046C046C(i)) {
            string = Integer.valueOf(i);
            objValueOf = url.toString();
        } else {
            string = url.toString();
            objValueOf = Integer.valueOf(i);
        }
        new Object[]{string, objValueOf, str};
    }

    /* JADX INFO: renamed from: Њ040AЊ040A040A040A040A, reason: contains not printable characters */
    private final String m2259040A040A040A040A040A(String str) {
        Object objFromJson;
        if (str != null) {
            boolean zContains = StringsKt.contains(str, EndpointApiProperty.ACCESS_TOKEN.toString(), true);
            if (StringsKt.contains(str, EndpointApiProperty.PUSH_ID.toString(), true) || zContains) {
                try {
                    Gson gson = new Gson();
                    if (gson instanceof Gson) {
                        objFromJson = GsonInstrumentation.fromJson(gson, str, JsonElement.class);
                    } else {
                        objFromJson = gson.fromJson(str, JsonElement.class);
                    }
                    Intrinsics.checkExpressionValueIsNotNull(objFromJson, C0441.m1557040F040F040F040F("\u0011>;;uw}7DBA\u001fIFF\u0001=JJQCMT\r\u0002-WTT,TNWPZa()S]Sfg#`XnZ#", (char) (C0421.m1523046D046D046D046D() ^ (-2116079634)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
                    JsonObject asJsonObject = ((JsonElement) objFromJson).getAsJsonObject();
                    JsonElement jsonElement = asJsonObject.get(C0441.m1559040F040F040F("YZVVJVWKFS", (char) (C0420.m1522046D046D() ^ 831683018), (char) (C0419.m1520046D046D046D() ^ 402053592)));
                    m2260040A040A040A040A040A(jsonElement != null ? jsonElement.getAsJsonObject() : null);
                    return asJsonObject.toString();
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ЊЊ040A040A040A040A040A, reason: contains not printable characters */
    private final void m2260040A040A040A040A040A(JsonObject jsonObject) {
        if (jsonObject != null) {
            jsonObject.remove(EndpointApiProperty.ACCESS_TOKEN.toString());
            jsonObject.remove(EndpointApiProperty.PUSH_ID.toString());
        }
    }

    /* JADX INFO: renamed from: ЊЊ040AЊ040A040A040A, reason: contains not printable characters */
    private final C0578 m2261040A040A040A040A(Response response, URL url) throws C0554, IOException {
        int iCode = response.code();
        ResponseBody responseBodyBody = response.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        m2258040A040A040A040A040A(url, iCode, strString);
        if (iCode != 503) {
            return new C0578(iCode, strString);
        }
        throw new C0554(C0441.m1557040F040F040F040F("x\n\u0013\u0016Atrk=\u000f\u0001\u000f\u000f\u000b\u0006{y4HBD", (char) (C0418.m1516046D046D046D() ^ 1672317596), (char) (C0419.m1520046D046D046D() ^ 402053610), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
    }

    /* JADX INFO: renamed from: ЊЊЊ040A040A040A040A, reason: contains not printable characters */
    private final void m2262040A040A040A040A(String str, String str2, InterfaceC0605.EnumC0606 enumC0606) {
        new Object[]{enumC0606.name(), str, m2259040A040A040A040A040A(str2)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: Ѭ046CѬѬѬѬѬ, reason: contains not printable characters */
    private final Call m2263046C(InterfaceC0605.EnumC0606 enumC0606, URL url, String str, String str2, String str3) throws TypeCastException {
        RequestBody requestBodyCreate;
        Request.Builder builderAddHeader = new Request.Builder().url(url).addHeader(C0441.m1559040F040F040F("Domrbjo'Mqg[", (char) (C0420.m1522046D046D() ^ 831682942), (char) (C0418.m1516046D046D046D() ^ 1672317491)), str).addHeader(C0441.m1559040F040F040F("|\u001e\u001d\u001e(+", (char) (C0418.m1516046D046D046D() ^ 1672317589), (char) (C0420.m1522046D046D() ^ 831682819)), str);
        if (enumC0606 == InterfaceC0605.EnumC0606.f2727043F043F043F || str2 == null) {
            requestBodyCreate = null;
        } else {
            requestBodyCreate = RequestBody.create((str2.length() != 0 && Intrinsics.areEqual(str, C0441.m1557040F040F040F040F("+\u0016l.MWmh[HR\u0013~6\u001a{", (char) (C0418.m1516046D046D046D() ^ 1672317614), (char) (C0419.m1520046D046D046D() ^ 402053378), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))))) ? f2672043F043F043F043F : MediaType.parse(str), str2);
        }
        builderAddHeader.method(enumC0606.name(), requestBodyCreate);
        if (str3 != null) {
            builderAddHeader.addHeader(C0441.m1557040F040F040F040F("\u0015HJ-79Ss=OG{}", (char) (C0419.m1520046D046D046D() ^ 402053488), (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0420.m1522046D046D() ^ 831682822)), str3);
        } else if (url.getUserInfo() != null) {
            String userInfo = url.getUserInfo();
            Intrinsics.checkExpressionValueIsNotNull(userInfo, C0441.m1557040F040F040F040F("\u001bq\u0004R]]eT7\u001dr1", (char) (C0419.m1520046D046D046D() ^ 402053622), (char) (C0419.m1520046D046D046D() ^ 402053384), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            Charset charset = f2676043F043F043F;
            Intrinsics.checkExpressionValueIsNotNull(charset, C0441.m1559040F040F040F("\u0014\u0012\u0003\u001br", (char) (C0418.m1516046D046D046D() ^ 1672317579), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
            if (userInfo == null) {
                throw new TypeCastException(C0441.m1557040F040F040F040F("jpfe\u0018ZWcbbf\u0011RT\u000ePM^^\t\\V\u0006SSQ\u000fOUKJ|PTJ>wA7K5\u0001>2>6{ @=37/", (char) (C0419.m1520046D046D046D() ^ 402053561), (char) (C0419.m1520046D046D046D() ^ 402053626), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            }
            byte[] bytes = userInfo.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1557040F040F040F040F("\u0015bWYd\u0012Tg\u0015`XnZ(g]ke-Sutlrl/5on~M\u0006\u0002s\u00038tzt\u0007\t{\fA", (char) (C0419.m1520046D046D046D() ^ 402053472), (char) (C0421.m1523046D046D046D046D() ^ (-2116079851)), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
            byte[] bArrEncode = Base64.encode(bytes);
            StringBuilder sbAppend = new StringBuilder().append(C0441.m1559040F040F040F("Xx\f\u0003};", (char) (C0420.m1522046D046D() ^ 831683035), (char) (C0419.m1520046D046D046D() ^ 402053586)));
            Intrinsics.checkExpressionValueIsNotNull(bArrEncode, C0441.m1557040F040F040F040F(";;NA\u0013\u0012$NDQGII", (char) (C0420.m1522046D046D() ^ 831682831), (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
            Intrinsics.checkExpressionValueIsNotNull(charset, C0441.m1557040F040F040F040F("UUHb<", (char) (C0420.m1522046D046D() ^ 831683062), (char) (C0418.m1516046D046D046D() ^ 1672317619), (char) (C0420.m1522046D046D() ^ 831682816)));
            builderAddHeader.addHeader(C0441.m1559040F040F040F("\n=;.46,<\"4(-+", (char) (C0418.m1516046D046D046D() ^ 1672317650), (char) (C0419.m1520046D046D046D() ^ 402053599)), sbAppend.append(new String(bArrEncode, charset)).toString());
        }
        Request requestBuild = !(builderAddHeader instanceof Request.Builder) ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
        OkHttpClient okHttpClient = this.f2678043F043F043F043F043F;
        Call callNewCall = !(okHttpClient instanceof OkHttpClient) ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
        Intrinsics.checkExpressionValueIsNotNull(callNewCall, C0441.m1557040F040F040F040F("ilS\u0017hT?D/%\u0004[:-\u0003i8d\u0011BI$p^s\u0004\u007f\u0015.", (char) (C0421.m1523046D046D046D046D() ^ (-2116079780)), (char) (C0420.m1522046D046D() ^ 831682869), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        return callNewCall;
    }

    @Override // p000.InterfaceC0605
    /* JADX INFO: renamed from: Њ040A040A040AЊ040A040A, reason: contains not printable characters */
    public C0578 mo2264040A040A040A040A040A(String str, String str2, InterfaceC0605.EnumC0606 enumC0606, String str3) throws C0554 {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F(";0>4&6I,;7", (char) (C0419.m1520046D046D046D() ^ 402053612), (char) (C0418.m1516046D046D046D() ^ 1672317623), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        Intrinsics.checkParameterIsNotNull(enumC0606, C0441.m1557040F040F040F040F("S`a^<UeZbX", (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0420.m1522046D046D() ^ 831682957), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        return mo2267040A040A040A(str, C0441.m1559040F040F040F("Scda_ZYmcjj,hroo", (char) (C0418.m1516046D046D046D() ^ 1672317540), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))), str2, enumC0606, str3);
    }

    @Override // p000.InterfaceC0605
    /* JADX INFO: renamed from: Њ040AЊ040AЊ040A040A, reason: contains not printable characters */
    public Function0<C0578> mo2265040A040A040A040A(String str, InterfaceC0605.EnumC0606 enumC0606, String str2) throws C0554 {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("UGRUDQQ1MF", (char) (C0419.m1520046D046D046D() ^ 402053441), (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(enumC0606, C0441.m1559040F040F040F("mz{xVo\u007ft|r", (char) (C0419.m1520046D046D046D() ^ 402053623), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        return new C0588(str, enumC0606, str2);
    }

    @Override // p000.InterfaceC0605
    /* JADX INFO: renamed from: ЊЊ040A040AЊ040A040A, reason: contains not printable characters */
    public C0578 mo2266040A040A040A040A(String str, InterfaceC0605.EnumC0606 enumC0606, String str2) throws C0554 {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("\t|\n\u000f\u007f\u000f\u0011r\u0011\f", (char) (C0420.m1522046D046D() ^ 831682955), (char) (C0420.m1522046D046D() ^ 831682953), (char) (C0420.m1522046D046D() ^ 831682816)));
        Intrinsics.checkParameterIsNotNull(enumC0606, C0441.m1557040F040F040F040F("\u0014:WS5\u0012c#gF", (char) (C0419.m1520046D046D046D() ^ 402053490), (char) (C0420.m1522046D046D() ^ 831682965), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        return mo2267040A040A040A(str, C0441.m1559040F040F040F("\u0006\u0014\u0013\u000e\n\u0003\u007f\u0012\u0006\u000b\tH\u0003\u000b\u0006\u0004", (char) (C0419.m1520046D046D046D() ^ 402053544), (char) (C0420.m1522046D046D() ^ 831682820)), null, enumC0606, str2);
    }

    @Override // p000.InterfaceC0605
    /* JADX INFO: renamed from: ЊЊЊЊ040A040A040A, reason: contains not printable characters */
    public C0578 mo2267040A040A040A(String str, String str2, String str3, InterfaceC0605.EnumC0606 enumC0606, String str4) throws C0554 {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("\u001f\u0011\u001c\u001f\u000e\u001b\u001bz\u0017\u0010", (char) (C0421.m1523046D046D046D046D() ^ (-2116079796)), (char) (C0420.m1522046D046D() ^ 831682819)));
        Intrinsics.checkParameterIsNotNull(str2, C0441.m1559040F040F040F("x\u0006\u0006\rv\u0001\bh\u0017\u000f\u0005", (char) (C0421.m1523046D046D046D046D() ^ (-2116079695)), (char) (C0420.m1522046D046D() ^ 831682817)));
        Intrinsics.checkParameterIsNotNull(enumC0606, C0441.m1557040F040F040F040F("\u001b&% {\u0013!\u0014\u001a\u000e", (char) (C0421.m1523046D046D046D046D() ^ (-2116079802)), (char) (C0419.m1520046D046D046D() ^ 402053581), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        m2262040A040A040A040A(str, str3, enumC0606);
        try {
            URL url = new URL(str);
            Response responseExecute = m2263046C(enumC0606, url, str2, str3, str4).execute();
            Intrinsics.checkExpressionValueIsNotNull(responseExecute, C0441.m1559040F040F040F("%\u0017$ \u001e\u001c \u0011", (char) (C0420.m1522046D046D() ^ 831683045), (char) (C0420.m1522046D046D() ^ 831682819)));
            return m2261040A040A040A040A(responseExecute, url);
        } catch (Exception e) {
            throw new C0554(e.getMessage(), e);
        }
    }
}
