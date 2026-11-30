package vc;

import com.adobe.marketing.mobile.AdobeCallback;
import ed.k0;
import ed.o;
import ed.r;
import ed.t;
import ed.w;
import ed.x;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import td.k;
import td.m;
import td.n;
import td.p;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c {
    private final String a;
    private final d b;

    public c(String str) {
        this(str, new d());
    }

    public static /* synthetic */ void a(c cVar, String str, AdobeCallback adobeCallback, o oVar) {
        a aVarE = cVar.e(str, oVar);
        if (oVar != null) {
            oVar.close();
        }
        adobeCallback.b(aVarE);
    }

    private Map<String, String> b(fd.c cVar) {
        HashMap map = new HashMap();
        if (cVar == null) {
            return map;
        }
        Map<String, String> metadata = cVar.getMetadata();
        String str = metadata == null ? "" : metadata.get("ETag");
        map.put("If-None-Match", str != null ? str : "");
        String str2 = metadata == null ? null : metadata.get("Last-Modified");
        long j = 0;
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
            }
        }
        map.put("If-Modified-Since", n.g(j, TimeZone.getTimeZone("GMT"), Locale.US));
        return map;
    }

    private HashMap<String, String> c(o oVar) {
        HashMap<String, String> map = new HashMap<>();
        Date dateI = n.i(oVar.b("Last-Modified"), TimeZone.getTimeZone("GMT"), Locale.US);
        map.put("Last-Modified", dateI == null ? String.valueOf(new Date(0L).getTime()) : String.valueOf(dateI.getTime()));
        String strB = oVar.b("ETag");
        if (strB == null) {
            strB = "";
        }
        map.put("ETag", strB);
        return map;
    }

    private a d(String str, InputStream inputStream, Map<String, String> map) {
        if (inputStream == null) {
            t.a("RulesLoader", this.a, "Zip content stream is null", new Object[0]);
            return new a(null, a.EnumC0103a.NO_DATA);
        }
        if (!this.b.b(str)) {
            t.a("RulesLoader", this.a, "Cannot access application cache directory to create temp dir.", new Object[0]);
            return new a(null, a.EnumC0103a.CANNOT_CREATE_TEMP_DIR);
        }
        if (!this.b.f(str, inputStream)) {
            t.a("RulesLoader", this.a, "Cannot read response content into temp dir.", new Object[0]);
            return new a(null, a.EnumC0103a.CANNOT_STORE_IN_TEMP_DIR);
        }
        String strG = this.b.g(str);
        if (strG == null) {
            t.a("RulesLoader", this.a, "Failed to extract rules response zip into temp dir.", new Object[0]);
            return new a(null, a.EnumC0103a.ZIP_EXTRACTION_FAILED);
        }
        if (!k0.f().b().b(this.a, str, new fd.a(new ByteArrayInputStream(strG.getBytes(StandardCharsets.UTF_8)), fd.b.e(), map))) {
            t.a("RulesLoader", this.a, "Could not cache rules from source %s", str);
        }
        this.b.c(str);
        return new a(strG, a.EnumC0103a.SUCCESS);
    }

    private a e(String str, o oVar) {
        if (oVar == null) {
            t.e("RulesLoader", this.a, "Received null response.", new Object[0]);
            return new a(null, a.EnumC0103a.NO_DATA);
        }
        int iC = oVar.c();
        if (iC == 200) {
            return d(str, oVar.getInputStream(), c(oVar));
        }
        if (iC == 304) {
            return new a(null, a.EnumC0103a.NOT_MODIFIED);
        }
        t.e("RulesLoader", this.a, "Received download response: %s", Integer.valueOf(oVar.c()));
        return new a(null, a.EnumC0103a.NO_DATA);
    }

    public a f(String str) {
        if (m.a(str)) {
            new a(null, a.EnumC0103a.INVALID_SOURCE);
        }
        InputStream asset = k0.f().e().getAsset(str);
        if (asset != null) {
            return d(str, asset, new HashMap());
        }
        t.e("RulesLoader", this.a, "Provided asset: %s is invalid.", str);
        return new a(null, a.EnumC0103a.INVALID_SOURCE);
    }

    public a g(String str) {
        if (m.a(str)) {
            return new a(null, a.EnumC0103a.INVALID_SOURCE);
        }
        fd.c cVar = k0.f().b().get(this.a, str);
        return cVar == null ? new a(null, a.EnumC0103a.NO_DATA) : new a(k.a(cVar.getData()), a.EnumC0103a.SUCCESS);
    }

    public void h(final String str, final AdobeCallback<a> adobeCallback) {
        if (!p.a(str)) {
            t.e("RulesLoader", this.a, "Provided download url: %s is null or empty. ", str);
            adobeCallback.b(new a(null, a.EnumC0103a.INVALID_SOURCE));
        } else {
            k0.f().h().a(new x(str, r.GET, null, b(k0.f().b().get(this.a, str)), 10, 10), new w() { // from class: vc.b
                @Override // ed.w
                public final void a(o oVar) {
                    c.a(this.a, str, adobeCallback, oVar);
                }
            });
        }
    }

    c(String str, d dVar) {
        if (m.a(str)) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.a = str;
        this.b = dVar;
    }
}
