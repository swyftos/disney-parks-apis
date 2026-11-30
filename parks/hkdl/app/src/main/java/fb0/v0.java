package fb0;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class v0 {
    protected final Set a = new HashSet();

    public final synchronized void a(ab0.a aVar) {
        this.a.add(aVar);
    }

    public final synchronized void b(ab0.a aVar) {
        this.a.remove(aVar);
    }
}
