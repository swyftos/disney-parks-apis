package j6;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public final class i {
    public static void a(f fVar) {
        if (fVar != null) {
            try {
                fVar.close();
            } catch (IOException unused) {
            }
        }
    }
}
