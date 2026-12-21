package com.appdynamics.eumagent.runtime.p000private;

import android.database.sqlite.SQLiteDatabase;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ag {
    public final SQLiteDatabase a;
    final String b;
    private final int c;
    private final o.a d;

    public ag(ah ahVar, String str, o.a aVar, int i) {
        this.d = aVar;
        this.a = ahVar.getWritableDatabase();
        this.c = i;
        this.b = str;
    }

    public final boolean a(List<h> list) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator<h> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (ah.a(this.a, this.b, it.next())) {
                z = true;
            }
        }
        if (z) {
            ah.a(this.a, this.b, this.c);
        }
        return list.isEmpty() || z;
    }

    public final List<o> a(int i) {
        try {
            return ah.a(this.a, this.b, i, this.d);
        } catch (IllegalStateException e) {
            ADLog.logAgentError("Failed to read persisted beacons", e);
            ah.a(this.a, this.b);
            return new ArrayList();
        }
    }
}
