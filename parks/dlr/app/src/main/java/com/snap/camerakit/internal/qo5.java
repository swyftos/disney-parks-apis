package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qo5 {
    public final ArrayList a = new ArrayList(20);

    public final ff a() {
        return new ff((String[]) this.a.toArray(new String[0]));
    }

    public final qo5 b(String str) {
        int i = 0;
        while (i < this.a.size()) {
            if (str.equalsIgnoreCase((String) this.a.get(i))) {
                this.a.remove(i);
                this.a.remove(i);
                i -= 2;
            }
            i += 2;
        }
        return this;
    }

    public final void c(String str, String str2) {
        vc0.j(str2, "value");
        o86.b(str);
        o86.c(str2, str);
        b(str);
        this.a.add(str);
        this.a.add(rn.v(str2).toString());
    }
}
