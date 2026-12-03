package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class n0 extends l0<m0, m0> {
    n0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public m0 g(Object obj) {
        return ((AbstractC0825w) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(m0 m0Var) {
        return m0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(m0 m0Var) {
        return m0Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public m0 k(m0 m0Var, m0 m0Var2) {
        if (m0.c().equals(m0Var2)) {
            return m0Var;
        }
        return m0.c().equals(m0Var) ? m0.j(m0Var, m0Var2) : m0Var.i(m0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public m0 n() {
        return m0.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, m0 m0Var) {
        p(obj, m0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, m0 m0Var) {
        ((AbstractC0825w) obj).unknownFields = m0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public m0 r(m0 m0Var) {
        m0Var.h();
        return m0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(m0 m0Var, r0 r0Var) throws IOException {
        m0Var.p(r0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(m0 m0Var, r0 r0Var) throws IOException {
        m0Var.r(r0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    void j(Object obj) {
        g(obj).h();
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    boolean q(e0 e0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(m0 m0Var, int i5, int i6) {
        m0Var.n(q0.c(i5, 5), Integer.valueOf(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(m0 m0Var, int i5, long j5) {
        m0Var.n(q0.c(i5, 1), Long.valueOf(j5));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(m0 m0Var, int i5, m0 m0Var2) {
        m0Var.n(q0.c(i5, 3), m0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(m0 m0Var, int i5, AbstractC0810g abstractC0810g) {
        m0Var.n(q0.c(i5, 2), abstractC0810g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(m0 m0Var, int i5, long j5) {
        m0Var.n(q0.c(i5, 0), Long.valueOf(j5));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.l0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public m0 f(Object obj) {
        m0 m0VarG = g(obj);
        if (m0VarG != m0.c()) {
            return m0VarG;
        }
        m0 m0VarK = m0.k();
        p(obj, m0VarK);
        return m0VarK;
    }
}
