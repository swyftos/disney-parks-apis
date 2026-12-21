package io.realm.internal;

import io.realm.Z;
import io.realm.exceptions.RealmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ColumnIndices.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends Z>, c> f34817a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, c> f34818b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f34819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final OsSchemaInfo f34820d;

    public b(p pVar, OsSchemaInfo osSchemaInfo) {
        this.f34819c = pVar;
        this.f34820d = osSchemaInfo;
    }

    public c a(Class<? extends Z> cls) {
        c cVar = this.f34817a.get(cls);
        if (cVar != null) {
            return cVar;
        }
        c cVarD = this.f34819c.d(cls, this.f34820d);
        this.f34817a.put(cls, cVarD);
        return cVarD;
    }

    public c b(String str) {
        c cVarA = this.f34818b.get(str);
        if (cVarA == null) {
            for (Class<? extends Z> cls : this.f34819c.k()) {
                if (this.f34819c.m(cls).equals(str)) {
                    cVarA = a(cls);
                    this.f34818b.put(str, cVarA);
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
        for (Map.Entry<Class<? extends Z>, c> entry : this.f34817a.entrySet()) {
            entry.getValue().c(this.f34819c.d(entry.getKey(), this.f34820d));
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ColumnIndices[");
        boolean z10 = false;
        for (Map.Entry<Class<? extends Z>, c> entry : this.f34817a.entrySet()) {
            if (z10) {
                sb2.append(",");
            }
            sb2.append(entry.getKey().getSimpleName());
            sb2.append("->");
            sb2.append(entry.getValue());
            z10 = true;
        }
        sb2.append("]");
        return sb2.toString();
    }
}
