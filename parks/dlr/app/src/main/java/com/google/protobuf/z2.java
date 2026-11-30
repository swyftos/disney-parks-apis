package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class z2 extends w2<y2, y2> {
    z2() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public y2 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(y2 y2Var) {
        return y2Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(y2 y2Var) {
        return y2Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public y2 k(y2 y2Var, y2 y2Var2) {
        if (y2.c().equals(y2Var2)) {
            return y2Var;
        }
        return y2.c().equals(y2Var) ? y2.j(y2Var, y2Var2) : y2Var.i(y2Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public y2 n() {
        return y2.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, y2 y2Var) {
        p(obj, y2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, y2 y2Var) {
        ((GeneratedMessageLite) obj).unknownFields = y2Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public y2 r(y2 y2Var) {
        y2Var.h();
        return y2Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(y2 y2Var, f3 f3Var) throws IOException {
        y2Var.p(f3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(y2 y2Var, f3 f3Var) throws IOException {
        y2Var.r(f3Var);
    }

    @Override // com.google.protobuf.w2
    void j(Object obj) {
        g(obj).h();
    }

    @Override // com.google.protobuf.w2
    boolean q(f2 f2Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(y2 y2Var, int i, int i2) {
        y2Var.n(e3.c(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(y2 y2Var, int i, long j) {
        y2Var.n(e3.c(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(y2 y2Var, int i, y2 y2Var2) {
        y2Var.n(e3.c(i, 3), y2Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(y2 y2Var, int i, j jVar) {
        y2Var.n(e3.c(i, 2), jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(y2 y2Var, int i, long j) {
        y2Var.n(e3.c(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public y2 f(Object obj) {
        y2 y2VarG = g(obj);
        if (y2VarG != y2.c()) {
            return y2VarG;
        }
        y2 y2VarK = y2.k();
        p(obj, y2VarK);
        return y2VarK;
    }
}
