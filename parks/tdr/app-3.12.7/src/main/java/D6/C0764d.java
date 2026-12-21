package D6;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: D6.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0764d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p007a6.b f1543a;

    public C0764d(p007a6.b bVar) {
        this.f1543a = bVar;
    }

    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.f1543a.get();
    }
}
