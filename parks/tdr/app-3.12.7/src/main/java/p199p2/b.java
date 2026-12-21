package p199p2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p329z2.h;

/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<s> f49858a = new ArrayList();

    void a(s sVar) {
        this.f49858a.add(sVar);
    }

    public void b(Path path) {
        for (int size = this.f49858a.size() - 1; size >= 0; size--) {
            h.b(path, this.f49858a.get(size));
        }
    }
}
