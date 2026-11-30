package gd;

import com.adobe.marketing.mobile.internal.util.g;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.k0;
import ed.t;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import td.l;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class a {
    private final String a;

    a(String str) {
        this.a = str;
    }

    private boolean a(String str, String str2) {
        return (m.a(str) || m.a(str2)) ? false : true;
    }

    private boolean d(fd.a aVar, String str, String str2) {
        if (aVar != null && !m.a(str2)) {
            HashMap map = new HashMap();
            map.put("pathToFile", str);
            Date dateC = aVar.b().c();
            if (dateC != null) {
                map.put("expiryInMillis", String.valueOf(dateC.getTime()));
            }
            if (aVar.c() != null) {
                map.putAll(aVar.c());
            }
            try {
                return g.h(new File(str2), new ByteArrayInputStream(JSONObjectInstrumentation.toString(new JSONObject(map)).getBytes(StandardCharsets.UTF_8)), false);
            } catch (Exception e) {
                t.a("Services", "CacheFileManager", "Cannot create cache metadata %s", e);
            }
        }
        return false;
    }

    File b(String str) {
        if (m.a(str)) {
            return null;
        }
        File fileS = k0.f().e().s();
        if (!g.e(fileS)) {
            t.a("Services", "CacheFileManager", "App cache directory is not writable.", new Object[0]);
            return null;
        }
        File file = new File(fileS, this.a + File.separator + str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        t.a("Services", "CacheFileManager", "Cannot create cache bucket.", new Object[0]);
        return null;
    }

    boolean c(String str, String str2, fd.a aVar) {
        if (!a(str, str2)) {
            return false;
        }
        String strG = g(str, str2);
        if (strG == null) {
            t.a("Services", "CacheFileManager", "Entry location for cache name: [%s], cache key [%s] is null.", str, str2);
            return false;
        }
        if (!g.h(new File(strG), aVar.a(), false)) {
            t.a("Services", "CacheFileManager", "Failed to save cache file for cache name: [%s], cache key [%s].", str, str2);
            return false;
        }
        if (d(aVar, strG, i(str, str2))) {
            return true;
        }
        t.a("Services", "CacheFileManager", "Failed to save metadata forcache name: [%s], cache key [%s].", str, str2);
        g.b(new File(strG), true);
        return false;
    }

    boolean e(String str, String str2) {
        if (!a(str, str2)) {
            return false;
        }
        File fileF = f(str, str2);
        if (fileF == null) {
            t.a("Services", "CacheFileManager", "Cannot delete cache file. No file to delete.", new Object[0]);
            return true;
        }
        if (!g.b(fileF, true)) {
            t.a("Services", "CacheFileManager", "Failed to delete cache file for cache name [%s], key: [%s]", str, str2);
            return false;
        }
        String strI = i(str, str2);
        if (strI != null) {
            t.a("Services", "CacheFileManager", "Failed to delete cache metadata file for cache name [%s], key: [%s]", str, str2);
            g.b(new File(strI), true);
        }
        return true;
    }

    File f(String str, String str2) {
        String strG = g(str, str2);
        if (strG == null) {
            return null;
        }
        File file = new File(strG);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    String g(String str, String str2) {
        if (!a(str, str2)) {
            return null;
        }
        String strA = l.a(str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(k0.f().e().s().getPath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(this.a);
        sb2.append(str3);
        sb2.append(str);
        sb2.append(str3);
        sb2.append(strA);
        return sb2.toString();
    }

    Map<String, String> h(String str, String str2) {
        if (!a(str, str2)) {
            return null;
        }
        String strI = i(str, str2);
        if (strI == null) {
            t.a("Services", "CacheFileManager", "Metadata location forcache name: [%s], cache key [%s] is null.", str, str2);
            return null;
        }
        String strG = g.g(new File(strI));
        if (strG == null) {
            t.a("Services", "CacheFileManager", "Metadata stored forcache name: [%s], cache key [%s] is null.", str, str2);
            return null;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(new JSONTokener(strG));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException e) {
            t.a("Services", "CacheFileManager", "Cannot create cache metadata forcache name: [%s], cache key: [%s] due to %s", str, str2, e.getMessage());
            return null;
        }
    }

    String i(String str, String str2) {
        if (!a(str, str2)) {
            return null;
        }
        return g(str, str2) + "_metadata.txt";
    }
}
