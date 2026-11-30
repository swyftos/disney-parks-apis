package com.snap.camerakit.internal;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c63 implements yd1 {
    public final yd1 a;
    public final pm0 b;

    public c63(pm0 pm0Var, yd1 yd1Var) {
        this.a = yd1Var;
        this.b = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() throws IOException {
        File file = (File) this.a.get();
        Map map = (Map) this.b.a;
        vc0.j(file, "storageDirectory");
        vc0.j(map, "eventHandlers");
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iA = i45.a(t26.e(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            d85 d85Var = (d85) entry.getValue();
            if (!file.exists() && !file.mkdirs()) {
                throw new IOException("Failed to create event queue storage directory at: " + file);
            }
            f8 f8Var = new f8(d85Var);
            String strConcat = d85Var.a.concat("-queue.bin");
            File file2 = new File(file, strConcat);
            linkedHashMap.put(cls, new an2(d85Var.a, new File(file, strConcat + ".lock"), new t16(new mb6(file2, f8Var), file2, d85Var)));
        }
        return linkedHashMap;
    }
}
