package P5;

import I5.C0879g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: compiled from: CachedSettingsIo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f9781a;

    public a(N5.f fVar) {
        this.f9781a = fVar.e("com.crashlytics.settings.json");
    }

    private File a() {
        return this.f9781a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONObject b() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        F5.f.f().b("Checking for cached settings...");
        Eb.f fVar = 0;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileA = a();
                if (fileA.exists()) {
                    fileInputStream = new FileInputStream(fileA);
                    try {
                        jSONObject = new JSONObject(C0879g.B(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e10) {
                        e = e10;
                        F5.f.f().e("Failed to fetch cached settings", e);
                        C0879g.e(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    F5.f.f().i("Settings file does not exist.");
                    jSONObject = null;
                }
                C0879g.e(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th) {
                th = th;
                fVar = "Checking for cached settings...";
                C0879g.e(fVar, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C0879g.e(fVar, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void c(long j10, JSONObject jSONObject) throws Throwable {
        F5.f.f().i("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j10);
                FileWriter fileWriter2 = new FileWriter(a());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    C0879g.e(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e10) {
                    e = e10;
                    fileWriter = fileWriter2;
                    F5.f.f().e("Failed to cache settings", e);
                    C0879g.e(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    C0879g.e(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
