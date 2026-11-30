package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r90 extends rj0 {
    @Override // com.snap.camerakit.internal.rj0
    public final void a(String str, String str2, Object... objArr) {
        vc0.j(str, "tag");
        vc0.j(objArr, "args");
        for (rj0 rj0Var : fu0.b) {
            rj0Var.a(str, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.snap.camerakit.internal.rj0
    public final void b(String str, Throwable th, String str2, Object... objArr) {
        vc0.j(objArr, "args");
        for (rj0 rj0Var : fu0.b) {
            rj0Var.b(str, th, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.snap.camerakit.internal.rj0
    public final void c(String str, String str2, Object... objArr) {
        vc0.j(objArr, "args");
        for (rj0 rj0Var : fu0.b) {
            rj0Var.c(str, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.snap.camerakit.internal.rj0
    public final void d(String str, Throwable th, String str2, Object... objArr) {
        vc0.j(str, "tag");
        vc0.j(objArr, "args");
        for (rj0 rj0Var : fu0.b) {
            rj0Var.d(str, th, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.snap.camerakit.internal.rj0
    public final void e(String str, String str2, Object... objArr) {
        vc0.j(objArr, "args");
        for (rj0 rj0Var : fu0.b) {
            rj0Var.e(str, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.snap.camerakit.internal.rj0
    public final void f(String str, String str2, Object... objArr) {
        vc0.j(objArr, "args");
        for (rj0 rj0Var : fu0.b) {
            rj0Var.f(str, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }
}
