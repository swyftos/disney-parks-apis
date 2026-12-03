package J3;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p116x3.k;

/* JADX INFO: compiled from: GifDrawableEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements k<c> {
    @Override // p116x3.k
    public p116x3.c a(p116x3.h hVar) {
        return p116x3.c.SOURCE;
    }

    @Override // p116x3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(p126z3.c<c> cVar, File file, p116x3.h hVar) throws Throwable {
        try {
            R3.a.f(cVar.get().c(), file);
            return true;
        } catch (IOException e5) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e5);
            return false;
        }
    }
}
