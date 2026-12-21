package io.realm.internal;

import io.realm.RealmFieldType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ColumnInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f34821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, a> f34822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, String> f34823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34824d;

    protected c(int i10) {
        this(i10, true);
    }

    protected final long a(String str, String str2, OsObjectSchemaInfo osObjectSchemaInfo) {
        Property propertyC = osObjectSchemaInfo.c(str2);
        a aVar = new a(propertyC);
        this.f34821a.put(str, aVar);
        this.f34822b.put(str2, aVar);
        this.f34823c.put(str, str2);
        return propertyC.c();
    }

    protected abstract void b(c cVar, c cVar2);

    public void c(c cVar) {
        if (!this.f34824d) {
            throw new UnsupportedOperationException("Attempt to modify an immutable ColumnInfo");
        }
        if (cVar == null) {
            throw new NullPointerException("Attempt to copy null ColumnInfo");
        }
        this.f34821a.clear();
        this.f34821a.putAll(cVar.f34821a);
        this.f34822b.clear();
        this.f34822b.putAll(cVar.f34822b);
        this.f34823c.clear();
        this.f34823c.putAll(cVar.f34823c);
        b(cVar, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ColumnInfo[");
        sb2.append("mutable=" + this.f34824d);
        sb2.append(",");
        boolean z10 = false;
        if (this.f34821a != null) {
            sb2.append("JavaFieldNames=[");
            boolean z11 = false;
            for (Map.Entry<String, a> entry : this.f34821a.entrySet()) {
                if (z11) {
                    sb2.append(",");
                }
                sb2.append(entry.getKey());
                sb2.append("->");
                sb2.append(entry.getValue());
                z11 = true;
            }
            sb2.append("]");
        }
        if (this.f34822b != null) {
            sb2.append(", InternalFieldNames=[");
            for (Map.Entry<String, a> entry2 : this.f34822b.entrySet()) {
                if (z10) {
                    sb2.append(",");
                }
                sb2.append(entry2.getKey());
                sb2.append("->");
                sb2.append(entry2.getValue());
                z10 = true;
            }
            sb2.append("]");
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected c(c cVar, boolean z10) {
        this(cVar == null ? 0 : cVar.f34821a.size(), z10);
        if (cVar != null) {
            this.f34821a.putAll(cVar.f34821a);
        }
    }

    /* JADX INFO: compiled from: ColumnInfo.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f34825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RealmFieldType f34826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f34827c;

        private a(long j10, RealmFieldType realmFieldType, String str) {
            this.f34825a = j10;
            this.f34826b = realmFieldType;
            this.f34827c = str;
        }

        public String toString() {
            return "ColumnDetails[" + this.f34825a + ", " + this.f34826b + ", " + this.f34827c + "]";
        }

        a(Property property) {
            this(property.c(), property.e(), property.d());
        }
    }

    private c(int i10, boolean z10) {
        this.f34821a = new HashMap(i10);
        this.f34822b = new HashMap(i10);
        this.f34823c = new HashMap(i10);
        this.f34824d = z10;
    }
}
