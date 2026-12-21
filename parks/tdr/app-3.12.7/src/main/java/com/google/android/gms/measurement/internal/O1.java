package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.D6;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O1 implements D6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Q1 f29676a;

    O1(Q1 q10) {
        this.f29676a = q10;
    }

    @Override // com.google.android.gms.internal.measurement.D6
    public final void a(int i10, String str, List list, boolean z10, boolean z11) {
        C3190q1 c3190q1Q;
        int i11 = i10 - 1;
        if (i11 == 0) {
            c3190q1Q = this.f29676a.f30193a.b().q();
        } else if (i11 != 1) {
            if (i11 == 3) {
                c3190q1Q = this.f29676a.f30193a.b().v();
            } else if (i11 != 4) {
                c3190q1Q = this.f29676a.f30193a.b().u();
            } else if (z10) {
                c3190q1Q = this.f29676a.f30193a.b().y();
            } else {
                c3190q1Q = !z11 ? this.f29676a.f30193a.b().x() : this.f29676a.f30193a.b().w();
            }
        } else if (z10) {
            c3190q1Q = this.f29676a.f30193a.b().t();
        } else {
            c3190q1Q = !z11 ? this.f29676a.f30193a.b().s() : this.f29676a.f30193a.b().r();
        }
        int size = list.size();
        if (size == 1) {
            c3190q1Q.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c3190q1Q.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c3190q1Q.a(str);
        } else {
            c3190q1Q.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
