package p082q2;

import A2.h;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<s> f19421a = new ArrayList();

    void a(s sVar) {
        this.f19421a.add(sVar);
    }

    public void b(Path path) {
        for (int size = this.f19421a.size() - 1; size >= 0; size--) {
            h.b(path, this.f19421a.get(size));
        }
    }
}
