package c6;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {
    public static void a(g gVar) {
        if (gVar != null) {
            try {
                gVar.close();
            } catch (IOException unused) {
            }
        }
    }
}
