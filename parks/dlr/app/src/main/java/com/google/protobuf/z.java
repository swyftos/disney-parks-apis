package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class z {
    private static volatile boolean b = false;
    private static boolean c = true;
    private static volatile z d;
    static final z e = new z(true);
    private final Map<a, GeneratedMessageLite.d<?, ?>> a;

    private static final class a {
        private final Object a;
        private final int b;

        a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    z() {
        this.a = new HashMap();
    }

    public static z b() {
        z zVarA;
        if (!c) {
            return e;
        }
        z zVar = d;
        if (zVar != null) {
            return zVar;
        }
        synchronized (z.class) {
            try {
                zVarA = d;
                if (zVarA == null) {
                    zVarA = y.a();
                    d = zVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVarA;
    }

    public static boolean c() {
        return b;
    }

    public <ContainingType extends k1> GeneratedMessageLite.d<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (GeneratedMessageLite.d) this.a.get(new a(containingtype, i));
    }

    z(z zVar) {
        if (zVar == e) {
            this.a = Collections.EMPTY_MAP;
        } else {
            this.a = Collections.unmodifiableMap(zVar.a);
        }
    }

    z(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
