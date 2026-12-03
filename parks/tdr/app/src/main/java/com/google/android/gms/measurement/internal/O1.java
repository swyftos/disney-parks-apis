package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.D6;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class O1 implements D6 {
    final /* synthetic */ Q1 a;

    O1(Q1 q1) {
        this.a = q1;
    }

    @Override // com.google.android.gms.internal.measurement.D6
    public final void a(int i, String str, List list, boolean z, boolean z2) {
        C1401q1 c1401q1Q;
        int i2 = i - 1;
        if (i2 == 0) {
            c1401q1Q = this.a.a.b().q();
        } else if (i2 != 1) {
            if (i2 == 3) {
                c1401q1Q = this.a.a.b().v();
            } else if (i2 != 4) {
                c1401q1Q = this.a.a.b().u();
            } else if (z) {
                c1401q1Q = this.a.a.b().y();
            } else {
                c1401q1Q = !z2 ? this.a.a.b().x() : this.a.a.b().w();
            }
        } else if (z) {
            c1401q1Q = this.a.a.b().t();
        } else {
            c1401q1Q = !z2 ? this.a.a.b().s() : this.a.a.b().r();
        }
        int size = list.size();
        if (size == 1) {
            c1401q1Q.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c1401q1Q.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c1401q1Q.a(str);
        } else {
            c1401q1Q.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
