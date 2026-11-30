package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class x extends z {
    static final x j = new x(true);
    public static final /* synthetic */ int k = 0;
    private final Map<String, b> f;
    private final Map<String, b> g;
    private final Map<a, b> h;
    private final Map<a, b> i;

    private static final class a {
        private final q.b a;
        private final int b;

        a(q.b bVar, int i) {
            this.a = bVar;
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
            return (this.a.hashCode() * 65535) + this.b;
        }
    }

    public static final class b {
        public final q.g a;
        public final h1 b;
    }

    private x() {
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashMap();
    }

    public static x e() {
        return j;
    }

    public b d(q.b bVar, int i) {
        return this.h.get(new a(bVar, i));
    }

    x(boolean z) {
        super(z.e);
        Map map = Collections.EMPTY_MAP;
        this.f = map;
        this.g = map;
        this.h = map;
        this.i = map;
    }
}
