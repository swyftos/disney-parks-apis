package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class p {
    private static volatile p b;
    static final p c = new p(true);
    private final Map<a, y.e<?, ?>> a;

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
        if (c1.d) {
            return c;
        }
        p pVar = b;
        if (pVar != null) {
            return pVar;
        }
        synchronized (p.class) {
            try {
                pVarA = b;
                if (pVarA == null) {
                    pVarA = o.a();
                    b = pVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVarA;
    }

    public <ContainingType extends s0> y.e<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (y.e) this.a.get(new a(containingtype, i));
    }

    p(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
