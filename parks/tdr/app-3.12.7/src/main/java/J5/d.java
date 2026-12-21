package J5;

import I5.C0879g;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f4231b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N5.f f4232a;

    /* JADX INFO: compiled from: MetaDataStore.java */
    class a extends JSONObject {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4233a;

        a(String str) throws JSONException {
            this.f4233a = str;
            put("userId", str);
        }
    }

    public d(N5.f fVar) {
        this.f4232a = fVar;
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
            F5.f.f().g("Deleted corrupt file: " + file.getAbsolutePath());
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
        return this.f4232a.o(str, "internal-keys");
    }

    public File b(String str) {
        return this.f4232a.o(str, "keys");
    }

    public File c(String str) {
        return this.f4232a.o(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    Map<String, String> f(String str, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        Exception e10;
        File fileA = z10 != 0 ? a(str) : b(str);
        if (!fileA.exists() || fileA.length() == 0) {
            h(fileA);
            return Collections.EMPTY_MAP;
        }
        ?? r10 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(fileA);
                try {
                    Map<String, String> mapD = d(C0879g.B(fileInputStream));
                    C0879g.e(fileInputStream, "Failed to close user metadata file.");
                    return mapD;
                } catch (Exception e11) {
                    e10 = e11;
                    F5.f.f().l("Error deserializing user metadata.", e10);
                    h(fileA);
                    C0879g.e(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                }
            } catch (Throwable th) {
                th = th;
                r10 = z10;
                C0879g.e(r10, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e12) {
            fileInputStream = null;
            e10 = e12;
        } catch (Throwable th2) {
            th = th2;
            C0879g.e(r10, "Failed to close user metadata file.");
            throw th;
        }
    }

    public String g(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileC = c(str);
        FileInputStream fileInputStream2 = null;
        if (!fileC.exists() || fileC.length() == 0) {
            F5.f.f().b("No userId set for session " + str);
            h(fileC);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileC);
            try {
                try {
                    String strE = e(C0879g.B(fileInputStream));
                    F5.f.f().b("Loaded userId " + strE + " for session " + str);
                    C0879g.e(fileInputStream, "Failed to close user metadata file.");
                    return strE;
                } catch (Exception e10) {
                    e = e10;
                    F5.f.f().l("Error deserializing user metadata.", e);
                    h(fileC);
                    C0879g.e(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                C0879g.e(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C0879g.e(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public void k(String str, String str2) throws Throwable {
        File fileC = c(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strI = i(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), f4231b));
                try {
                    bufferedWriter2.write(strI);
                    bufferedWriter2.flush();
                    C0879g.e(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e10) {
                    e = e10;
                    bufferedWriter = bufferedWriter2;
                    F5.f.f().l("Error serializing user metadata.", e);
                    C0879g.e(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    C0879g.e(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
