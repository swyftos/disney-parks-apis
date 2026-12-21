package I3;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p291w3.k;

/* JADX INFO: compiled from: GifDrawableEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements k<c> {
    @Override // p291w3.k
    public p291w3.c a(p291w3.h hVar) {
        return p291w3.c.SOURCE;
    }

    @Override // p291w3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(p317y3.c<c> cVar, File file, p291w3.h hVar) throws Throwable {
        try {
            Q3.a.f(cVar.get().c(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            return false;
        }
    }
}
