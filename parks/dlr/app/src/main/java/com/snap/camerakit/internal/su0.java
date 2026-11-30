package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class su0 implements Iterator {
    public int a = 0;
    public long b;
    public int c;
    public final /* synthetic */ l41 d;

    public su0(l41 l41Var) {
        this.d = l41Var;
        this.b = l41Var.g.a;
        this.c = l41Var.j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        l41 l41Var = this.d;
        if (l41Var.k) {
            throw new IllegalStateException("closed");
        }
        if (l41Var.j == this.c) {
            return this.a != l41Var.f;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() throws IOException {
        ek0 ek0Var;
        l41 l41Var = this.d;
        if (l41Var.k) {
            throw new IllegalStateException("closed");
        }
        if (l41Var.j != this.c) {
            throw new ConcurrentModificationException();
        }
        int i = l41Var.f;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        if (this.a >= i) {
            throw new NoSuchElementException();
        }
        long j = this.b;
        if (j == 0) {
            ek0Var = ek0.c;
        } else {
            l41Var.q(j, l41Var.i, 4);
            ek0Var = new ek0(l41.a(l41Var.i, 0), j);
        }
        byte[] bArr = new byte[ek0Var.b];
        long jD = this.d.D(ek0Var.a + 4);
        this.b = jD;
        this.d.q(jD, bArr, ek0Var.b);
        this.b = this.d.D(ek0Var.a + 4 + ((long) ek0Var.b));
        this.a++;
        return bArr;
    }

    @Override // java.util.Iterator
    public final void remove() throws IOException {
        l41 l41Var = this.d;
        if (l41Var.j != this.c) {
            throw new ConcurrentModificationException();
        }
        int i = l41Var.f;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        if (this.a != 1) {
            throw new UnsupportedOperationException("Removal is only permitted from the head.");
        }
        if (1 == i) {
            if (l41Var.k) {
                throw new IllegalStateException("closed");
            }
            l41Var.m(4096L, 0, 0L, 0L);
            l41Var.a.seek(l41Var.d);
            l41Var.a.write(l41.l, 0, ConstantsKt.DEFAULT_BLOCK_SIZE - l41Var.d);
            l41Var.f = 0;
            ek0 ek0Var = ek0.c;
            l41Var.g = ek0Var;
            l41Var.h = ek0Var;
            if (l41Var.e > 4096) {
                l41Var.a.setLength(4096L);
                l41Var.a.getChannel().force(true);
            }
            l41Var.e = 4096L;
            l41Var.j++;
        } else {
            if (i == 0) {
                throw new NoSuchElementException();
            }
            if (1 > i) {
                throw new IllegalArgumentException("Cannot remove more elements (1) than present in queue (" + l41Var.f + ").");
            }
            ek0 ek0Var2 = l41Var.g;
            long j = ek0Var2.a;
            int i2 = ek0Var2.b;
            long j2 = i2 + 4;
            long jD = l41Var.D(4 + j + ((long) i2));
            l41Var.q(jD, l41Var.i, 4);
            int iA = l41.a(l41Var.i, 0);
            l41Var.m(l41Var.e, l41Var.f - 1, jD, l41Var.h.a);
            l41Var.f--;
            l41Var.j++;
            l41Var.g = new ek0(iA, jD);
            while (j2 > 0) {
                byte[] bArr = l41.l;
                int iMin = (int) Math.min(j2, ConstantsKt.DEFAULT_BLOCK_SIZE);
                l41Var.K(j, bArr, iMin);
                long j3 = iMin;
                j2 -= j3;
                j += j3;
            }
        }
        this.c = this.d.j;
        this.a--;
    }
}
