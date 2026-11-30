package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class p {
    private static boolean b = true;
    private static volatile p c;
    static final p d = new p(true);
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

    p() {
        this.a = new HashMap();
    }

    public static p b() {
        p pVarA;
        if (!b) {
            return d;
        }
        p pVar = c;
        if (pVar != null) {
            return pVar;
        }
        synchronized (p.class) {
            try {
                pVarA = c;
                if (pVarA == null) {
                    pVarA = o.a();
                    c = pVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVarA;
    }

    public <ContainingType extends q0> GeneratedMessageLite.d<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (GeneratedMessageLite.d) this.a.get(new a(containingtype, i));
    }

    p(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
