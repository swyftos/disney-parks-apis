package io.realm.internal;

import io.realm.Z;
import io.realm.exceptions.RealmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ColumnIndices.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private final Map<Class<? extends Z>, c> a = new ConcurrentHashMap();
    private final Map<String, c> b = new HashMap();
    private final p c;
    private final OsSchemaInfo d;

    public b(p pVar, OsSchemaInfo osSchemaInfo) {
        this.c = pVar;
        this.d = osSchemaInfo;
    }

    public c a(Class<? extends Z> cls) {
        c cVar = this.a.get(cls);
        if (cVar != null) {
            return cVar;
        }
        c cVarD = this.c.d(cls, this.d);
        this.a.put(cls, cVarD);
        return cVarD;
    }

    public c b(String str) {
        c cVarA = this.b.get(str);
        if (cVarA == null) {
            for (Class<? extends Z> cls : this.c.k()) {
                if (this.c.m(cls).equals(str)) {
                    cVarA = a(cls);
                    this.b.put(str, cVarA);
                    break;
                }
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new RealmException(String.format(Locale.US, "'%s' doesn't exist in current schema.", str));
    }

    public void c() {
        for (Map.Entry<Class<? extends Z>, c> entry : this.a.entrySet()) {
            entry.getValue().c(this.c.d(entry.getKey(), this.d));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ColumnIndices[");
        boolean z = false;
        for (Map.Entry<Class<? extends Z>, c> entry : this.a.entrySet()) {
            if (z) {
                sb.append(",");
            }
            sb.append(entry.getKey().getSimpleName());
            sb.append("->");
            sb.append(entry.getValue());
            z = true;
        }
        sb.append("]");
        return sb.toString();
    }
}
