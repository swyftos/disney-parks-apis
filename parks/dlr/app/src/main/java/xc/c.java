package xc;

import ae.k;
import ae.n;
import ae.p;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ld.k0;
import ld.o;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJI\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\u0011\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lxc/c;", "", "<init>", "()V", "", "url", "Lld/o;", "response", "", "d", "(Ljava/lang/String;Lld/o;)Ljava/util/Map;", "Ljava/io/InputStream;", "metadata", "e", "(Ljava/lang/String;Ljava/io/InputStream;Ljava/util/Map;)Ljava/util/Map;", "Lkotlin/Function1;", "", "completionCallback", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "a", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(c cVar, String str, Function1 function1, o oVar) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(function1, "$completionCallback");
        Map<String, Object> mapD = cVar.d(str, oVar);
        if (oVar != null) {
            oVar.close();
        }
        function1.invoke(mapD);
    }

    private final Map<String, Object> d(String url, o response) {
        if (response == null) {
            t.e("Configuration", "ConfigurationDownloader", "Received a null response.", new Object[0]);
            return null;
        }
        int responseCode = response.getResponseCode();
        if (responseCode != 200) {
            if (responseCode != 304) {
                t.a("Configuration", "ConfigurationDownloader", "Download result :" + response.getResponseCode(), new Object[0]);
                return null;
            }
            t.a("Configuration", "ConfigurationDownloader", "Configuration from " + url + " has not been modified. Fetching from cache.", new Object[0]);
            md.c cVar = k0.f().b().get("config", url);
            return e(url, cVar != null ? cVar.getData() : null, cVar != null ? cVar.getMetadata() : null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strB = response.b("Last-Modified");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(\"GMT\")");
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        Date dateI = n.i(strB, timeZone, locale);
        if (dateI == null) {
            dateI = new Date(0L);
        }
        linkedHashMap.put("Last-Modified", String.valueOf(dateI.getTime()));
        String strB2 = response.b("ETag");
        if (strB2 == null) {
            strB2 = "";
        }
        linkedHashMap.put("ETag", strB2);
        return e(url, response.getInputStream(), linkedHashMap);
    }

    private final Map<String, Object> e(String url, InputStream response, Map<String, String> metadata) {
        String strA = k.a(response);
        if (strA == null) {
            return null;
        }
        if (strA.length() == 0) {
            t.a("Configuration", "ConfigurationDownloader", "Downloaded configuration is empty.", new Object[0]);
            return MapsKt.emptyMap();
        }
        try {
            Map<String, Object> mapC = com.adobe.marketing.mobile.internal.util.h.c(new JSONObject(new JSONTokener(strA)));
            byte[] bytes = strA.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            k0.f().b().b("config", url, new md.a(new ByteArrayInputStream(bytes), md.b.e(), metadata));
            return mapC;
        } catch (JSONException e) {
            t.a("Configuration", "ConfigurationDownloader", "Exception processing downloaded configuration " + e, new Object[0]);
            return null;
        }
    }

    public final void b(@NotNull final String url, @NotNull final Function1<? super Map<String, ? extends Object>, Unit> completionCallback) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(completionCallback, "completionCallback");
        if (!p.a(url)) {
            completionCallback.invoke((Object) null);
            return;
        }
        md.c cVar = k0.f().b().get("config", url);
        HashMap map = new HashMap();
        if (cVar != null) {
            Map<String, String> metadata = cVar.getMetadata();
            if (metadata == null || (str = metadata.get("ETag")) == null) {
                str = "";
            }
            map.put("If-None-Match", str);
            Map<String, String> metadata2 = cVar.getMetadata();
            String str2 = metadata2 != null ? metadata2.get("Last-Modified") : null;
            long j = 0;
            if (str2 != null) {
                try {
                    j = Long.parseLong(str2);
                } catch (NumberFormatException unused) {
                }
            }
            TimeZone timeZone = TimeZone.getTimeZone("GMT");
            Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(\"GMT\")");
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            map.put("If-Modified-Since", n.g(j, timeZone, locale));
        }
        k0.f().h().a(new x(url, r.GET, null, map, 10, 10), new w() { // from class: xc.b
            @Override // ld.w
            public final void a(o oVar) {
                c.c(this.a, url, completionCallback, oVar);
            }
        });
    }
}
