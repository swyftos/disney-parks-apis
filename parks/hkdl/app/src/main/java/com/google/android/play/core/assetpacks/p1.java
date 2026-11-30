package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class p1 extends OutputStream {
    private final t2 a = new t2();
    private final File b;
    private final o3 c;
    private long d;
    private long e;
    private FileOutputStream f;
    private u3 g;

    p1(File file, o3 o3Var) {
        this.b = file;
        this.c = o3Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IllegalAccessException, IOException, InvocationTargetException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IllegalAccessException, IOException, InvocationTargetException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IllegalAccessException, IOException, InvocationTargetException {
        byte[] bArr2;
        int i3;
        while (i2 > 0) {
            if (this.d == 0 && this.e == 0) {
                int iB = this.a.b(bArr, i, i2);
                if (iB == -1) {
                    return;
                }
                i += iB;
                i2 -= iB;
                u3 u3VarC = this.a.c();
                this.g = u3VarC;
                if (u3VarC.d()) {
                    this.d = 0L;
                    this.c.l(this.g.f(), 0, this.g.f().length);
                    this.e = this.g.f().length;
                } else if (this.g.h() && !this.g.g()) {
                    this.c.j(this.g.f());
                    File file = new File(this.b, this.g.c());
                    file.getParentFile().mkdirs();
                    this.d = this.g.b();
                    this.f = new FileOutputStream(file);
                } else {
                    byte[] bArrF = this.g.f();
                    this.c.l(bArrF, 0, bArrF.length);
                    this.d = this.g.b();
                }
            }
            int i4 = i;
            int iMin = i2;
            if (this.g.g()) {
                i2 = iMin;
                i = i4;
            } else {
                if (this.g.d()) {
                    bArr2 = bArr;
                    this.c.e(this.e, bArr2, i4, iMin);
                    i3 = iMin;
                    this.e += (long) i3;
                } else {
                    bArr2 = bArr;
                    i3 = iMin;
                    if (this.g.h()) {
                        iMin = (int) Math.min(i3, this.d);
                        this.f.write(bArr2, i4, iMin);
                        long j = this.d - ((long) iMin);
                        this.d = j;
                        if (j == 0) {
                            this.f.close();
                        }
                    } else {
                        iMin = (int) Math.min(i3, this.d);
                        this.c.e((((long) this.g.f().length) + this.g.b()) - this.d, bArr2, i4, iMin);
                        this.d -= (long) iMin;
                    }
                }
                i = i4 + iMin;
                i2 = i3 - iMin;
                bArr = bArr2;
            }
        }
    }
}
