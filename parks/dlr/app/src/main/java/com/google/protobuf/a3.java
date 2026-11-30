package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class a3 extends w2<x2, x2.b> {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public x2 g(Object obj) {
        return ((k0) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(x2 x2Var) {
        return x2Var.getSerializedSize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(x2 x2Var) {
        return x2Var.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public x2 k(x2 x2Var, x2 x2Var2) {
        return x2Var.toBuilder().p(x2Var2).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public x2.b n() {
        return x2.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, x2.b bVar) {
        ((k0) obj).unknownFields = bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, x2 x2Var) {
        ((k0) obj).unknownFields = x2Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public x2 r(x2.b bVar) {
        return bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(x2 x2Var, f3 f3Var) throws IOException {
        x2Var.m(f3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(x2 x2Var, f3 f3Var) throws IOException {
        x2Var.n(f3Var);
    }

    @Override // com.google.protobuf.w2
    void j(Object obj) {
    }

    @Override // com.google.protobuf.w2
    boolean q(f2 f2Var) {
        return f2Var.L();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(x2.b bVar, int i, int i2) {
        bVar.i(i, x2.c.t().b(i2).g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(x2.b bVar, int i, long j) {
        bVar.i(i, x2.c.t().c(j).g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(x2.b bVar, int i, x2 x2Var) {
        bVar.i(i, x2.c.t().d(x2Var).g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(x2.b bVar, int i, j jVar) {
        bVar.i(i, x2.c.t().e(jVar).g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(x2.b bVar, int i, long j) {
        bVar.i(i, x2.c.t().f(j).g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.w2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public x2.b f(Object obj) {
        return ((k0) obj).unknownFields.toBuilder();
    }
}
