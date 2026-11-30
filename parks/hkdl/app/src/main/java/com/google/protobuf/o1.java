package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class o1 extends m1<n1, n1> {
    o1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public n1 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(n1 n1Var) {
        return n1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(n1 n1Var) {
        return n1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public n1 k(n1 n1Var, n1 n1Var2) {
        if (n1.c().equals(n1Var2)) {
            return n1Var;
        }
        return n1.c().equals(n1Var) ? n1.j(n1Var, n1Var2) : n1Var.i(n1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public n1 n() {
        return n1.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, n1 n1Var) {
        p(obj, n1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, n1 n1Var) {
        ((GeneratedMessageLite) obj).unknownFields = n1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public n1 r(n1 n1Var) {
        n1Var.h();
        return n1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(n1 n1Var, t1 t1Var) throws IOException {
        n1Var.p(t1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(n1 n1Var, t1 t1Var) throws IOException {
        n1Var.r(t1Var);
    }

    @Override // com.google.protobuf.m1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // com.google.protobuf.m1
    boolean q(e1 e1Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(n1 n1Var, int i, int i2) {
        n1Var.n(s1.c(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(n1 n1Var, int i, long j) {
        n1Var.n(s1.c(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(n1 n1Var, int i, n1 n1Var2) {
        n1Var.n(s1.c(i, 3), n1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(n1 n1Var, int i, h hVar) {
        n1Var.n(s1.c(i, 2), hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(n1 n1Var, int i, long j) {
        n1Var.n(s1.c(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.m1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public n1 f(Object obj) {
        n1 n1VarG = g(obj);
        if (n1VarG != n1.c()) {
            return n1VarG;
        }
        n1 n1VarK = n1.k();
        p(obj, n1VarK);
        return n1VarK;
    }
}
