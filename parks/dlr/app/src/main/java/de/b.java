package de;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class b {
    private final List<u> a = new ArrayList();

    void a(u uVar) {
        this.a.add(uVar);
    }

    public void b(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            pe.l.b(path, this.a.get(size));
        }
    }
}
