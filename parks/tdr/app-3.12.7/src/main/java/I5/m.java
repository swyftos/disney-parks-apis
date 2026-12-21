package I5;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: CrashlyticsFileMarker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N5.f f2924b;

    public m(String str, N5.f fVar) {
        this.f2923a = str;
        this.f2924b = fVar;
    }

    private File b() {
        return this.f2924b.e(this.f2923a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e10) {
            F5.f.f().e("Error creating marker: " + this.f2923a, e10);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
