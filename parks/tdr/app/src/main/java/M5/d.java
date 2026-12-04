package M5;

import L5.C0223g;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetaDataStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class d {
    private static final Charset b = Charset.forName("UTF-8");
    private final Q5.f a;

    /* JADX INFO: compiled from: MetaDataStore.java */
    class a extends JSONObject {
        final /* synthetic */ String a;

        a(String str) throws JSONException {
            this.a = str;
            put("userId", str);
        }
    }

    public d(Q5.f fVar) {
        this.a = fVar;
    }

    private static Map<String, String> d(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, j(jSONObject, next));
        }
        return map;
    }

    private String e(String str) throws JSONException {
        return j(new JSONObject(str), "userId");
    }

    private static void h(File file) {
        if (file.exists() && file.delete()) {
            I5.f.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    private static String i(String str) throws JSONException {
        return new a(str).toString();
    }

    private static String j(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public File a(String str) {
        return this.a.o(str, "internal-keys");
    }

    public File b(String str) {
        return this.a.o(str, "keys");
    }

    public File c(String str) {
        return this.a.o(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    Map<String, String> f(String str, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        Exception e;
        File fileA = z != 0 ? a(str) : b(str);
        if (!fileA.exists() || fileA.length() == 0) {
            h(fileA);
            return Collections.EMPTY_MAP;
        }
        ?? r9 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(fileA);
                try {
                    Map<String, String> mapD = d(C0223g.B(fileInputStream));
                    C0223g.e(fileInputStream, "Failed to close user metadata file.");
                    return mapD;
                } catch (Exception e2) {
                    e = e2;
                    I5.f.f().l("Error deserializing user metadata.", e);
                    h(fileA);
                    C0223g.e(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                }
            } catch (Throwable th) {
                th = th;
                r9 = z;
                C0223g.e(r9, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e3) {
            fileInputStream = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            C0223g.e(r9, "Failed to close user metadata file.");
            throw th;
        }
    }

    public String g(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileC = c(str);
        FileInputStream fileInputStream2 = null;
        if (!fileC.exists() || fileC.length() == 0) {
            I5.f.f().b("No userId set for session " + str);
            h(fileC);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileC);
            try {
                try {
                    String strE = e(C0223g.B(fileInputStream));
                    I5.f.f().b("Loaded userId " + strE + " for session " + str);
                    C0223g.e(fileInputStream, "Failed to close user metadata file.");
                    return strE;
                } catch (Exception e) {
                    e = e;
                    I5.f.f().l("Error deserializing user metadata.", e);
                    h(fileC);
                    C0223g.e(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                C0223g.e(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C0223g.e(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public void k(String str, String str2) throws Throwable {
        File fileC = c(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strI = i(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), b));
                try {
                    bufferedWriter2.write(strI);
                    bufferedWriter2.flush();
                    C0223g.e(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    I5.f.f().l("Error serializing user metadata.", e);
                    C0223g.e(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    C0223g.e(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
