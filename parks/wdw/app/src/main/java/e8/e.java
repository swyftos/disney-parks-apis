package e8;

import com.google.common.base.s;
import h6.c0;
import j7.r;
import j7.t;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
final class e {
    private final f a = new f();
    private final c0 b = new c0(new byte[65025], 0);
    private int c = -1;
    private int d;
    private boolean e;

    e() {
    }

    private int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            f fVar = this.a;
            if (i5 >= fVar.g) {
                break;
            }
            int[] iArr = fVar.j;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public f b() {
        return this.a;
    }

    public c0 c() {
        return this.b;
    }

    public boolean d(r rVar) throws IOException {
        int i;
        s.y(rVar != null);
        if (this.e) {
            this.e = false;
            this.b.b0(0);
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.a.c(rVar) || !this.a.a(rVar, true)) {
                    return false;
                }
                f fVar = this.a;
                int iA = fVar.h;
                if ((fVar.b & 1) == 1 && this.b.j() == 0) {
                    iA += a(0);
                    i = this.d;
                } else {
                    i = 0;
                }
                if (!t.f(rVar, iA)) {
                    return false;
                }
                this.c = i;
            }
            int iA2 = a(this.c);
            int i2 = this.c + this.d;
            if (iA2 > 0) {
                c0 c0Var = this.b;
                c0Var.d(c0Var.j() + iA2);
                if (!t.e(rVar, this.b.f(), this.b.j(), iA2)) {
                    return false;
                }
                c0 c0Var2 = this.b;
                c0Var2.e0(c0Var2.j() + iA2);
                this.e = this.a.j[i2 + (-1)] != 255;
            }
            if (i2 == this.a.g) {
                i2 = -1;
            }
            this.c = i2;
        }
        return true;
    }

    public void e() {
        this.a.b();
        this.b.b0(0);
        this.c = -1;
        this.e = false;
    }

    public void f() {
        if (this.b.f().length == 65025) {
            return;
        }
        c0 c0Var = this.b;
        c0Var.d0(Arrays.copyOf(c0Var.f(), Math.max(65025, this.b.j())), this.b.j());
    }
}
