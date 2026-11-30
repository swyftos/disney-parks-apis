package com.snap.camerakit.internal;

import java.io.OutputStream;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class re3 extends OutputStream {
    public final ArrayList a = new ArrayList();
    public gm b;
    public final /* synthetic */ ja4 c;

    public re3(ja4 ja4Var) {
        this.c = ja4Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        gm gmVar = this.b;
        if (gmVar == null || gmVar.b <= 0) {
            write(new byte[]{(byte) i}, 0, 1);
            return;
        }
        gmVar.a.b0((byte) i);
        gmVar.b--;
        gmVar.c++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        if (this.b == null) {
            this.c.g.getClass();
            gm gmVar = new gm(new ox3(), Math.min(1048576, Math.max(ConstantsKt.DEFAULT_BLOCK_SIZE, i2)));
            this.b = gmVar;
            this.a.add(gmVar);
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, this.b.b);
            if (iMin == 0) {
                int iMax = Math.max(i2, this.b.c * 2);
                this.c.g.getClass();
                gm gmVar2 = new gm(new ox3(), Math.min(1048576, Math.max(ConstantsKt.DEFAULT_BLOCK_SIZE, iMax)));
                this.b = gmVar2;
                this.a.add(gmVar2);
            } else {
                gm gmVar3 = this.b;
                gmVar3.a.W(bArr, i, iMin);
                gmVar3.b -= iMin;
                gmVar3.c += iMin;
                i += iMin;
                i2 -= iMin;
            }
        }
    }
}
