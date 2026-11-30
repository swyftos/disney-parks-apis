package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class n2 implements i1 {
    private final a2 a;
    private final boolean b;
    private final int[] c;
    private final e0[] d;
    private final k1 e;

    public static final class a {
        private final List<e0> a;
        private a2 b;
        private boolean c;
        private boolean d;
        private int[] e = null;
        private Object f;

        public a(int i) {
            this.a = new ArrayList(i);
        }

        public n2 a() {
            if (this.c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.c = true;
            Collections.sort(this.a);
            return new n2(this.b, this.d, this.e, (e0[]) this.a.toArray(new e0[0]), this.f);
        }

        public void b(int[] iArr) {
            this.e = iArr;
        }

        public void c(Object obj) {
            this.f = obj;
        }

        public void d(e0 e0Var) {
            if (this.c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.a.add(e0Var);
        }

        public void e(boolean z) {
            this.d = z;
        }

        public void f(a2 a2Var) {
            this.b = (a2) m0.b(a2Var, "syntax");
        }
    }

    n2(a2 a2Var, boolean z, int[] iArr, e0[] e0VarArr, Object obj) {
        this.a = a2Var;
        this.b = z;
        this.c = iArr;
        this.d = e0VarArr;
        this.e = (k1) m0.b(obj, "defaultInstance");
    }

    public static a f(int i) {
        return new a(i);
    }

    @Override // com.google.protobuf.i1
    public boolean a() {
        return this.b;
    }

    @Override // com.google.protobuf.i1
    public k1 b() {
        return this.e;
    }

    @Override // com.google.protobuf.i1
    public a2 c() {
        return this.a;
    }

    public int[] d() {
        return this.c;
    }

    public e0[] e() {
        return this.d;
    }
}
