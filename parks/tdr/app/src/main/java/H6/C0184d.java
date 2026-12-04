package H6;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: H6.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0184d {
    private final p008d6.b a;

    public C0184d(p008d6.b bVar) {
        this.a = bVar;
    }

    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.a.get();
    }
}
