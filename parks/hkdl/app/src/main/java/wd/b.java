package wd;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b {
    private final List<u> a = new ArrayList();

    void a(u uVar) {
        this.a.add(uVar);
    }

    public void b(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            ie.l.b(path, this.a.get(size));
        }
    }
}
