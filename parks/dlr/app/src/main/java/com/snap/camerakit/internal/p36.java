package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p36 extends fj1 {
    public static final o34 e = new o34();
    public static final sf4 f = new sf4();
    public static final sp4 g = new sp4();
    public static final rz4 h = new rz4();
    public static final r95 i = new r95();
    public final ArrayDeque a;
    public ArrayDeque b;
    public int c;
    public boolean d;

    public p36(int i2) {
        new ArrayDeque(2);
        this.a = new ArrayDeque(i2);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final int D() {
        return K(e, 1, null, 0);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final int H() {
        return this.c;
    }

    public final int K(rj5 rj5Var, int i2, Object obj, int i3) {
        try {
            return O(rj5Var, i2, obj, i3);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final int O(ot5 ot5Var, int i2, Object obj, int i3) throws IOException {
        a(i2);
        if (!this.a.isEmpty() && ((fj1) this.a.peek()).H() == 0) {
            if (this.d) {
                this.b.add((fj1) this.a.remove());
                fj1 fj1Var = (fj1) this.a.peek();
                if (fj1Var != null) {
                    fj1Var.q();
                }
            } else {
                ((fj1) this.a.remove()).close();
            }
        }
        while (i2 > 0 && !this.a.isEmpty()) {
            fj1 fj1Var2 = (fj1) this.a.peek();
            int iMin = Math.min(i2, fj1Var2.H());
            i3 = ot5Var.a(fj1Var2, iMin, obj, i3);
            i2 -= iMin;
            this.c -= iMin;
            if (((fj1) this.a.peek()).H() == 0) {
                if (this.d) {
                    this.b.add((fj1) this.a.remove());
                    fj1 fj1Var3 = (fj1) this.a.peek();
                    if (fj1Var3 != null) {
                        fj1Var3.q();
                    }
                } else {
                    ((fj1) this.a.remove()).close();
                }
            }
        }
        if (i2 <= 0) {
            return i3;
        }
        throw new AssertionError("Failed executing read operation");
    }

    public final void P(fj1 fj1Var) throws IOException {
        boolean z = this.d && this.a.isEmpty();
        if (fj1Var instanceof p36) {
            p36 p36Var = (p36) fj1Var;
            while (!p36Var.a.isEmpty()) {
                this.a.add((fj1) p36Var.a.remove());
            }
            this.c += p36Var.c;
            p36Var.c = 0;
            p36Var.close();
        } else {
            this.a.add(fj1Var);
            this.c = fj1Var.H() + this.c;
        }
        if (z) {
            ((fj1) this.a.peek()).q();
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void b(OutputStream outputStream, int i2) throws IOException {
        O(i, i2, outputStream, 0);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void c(ByteBuffer byteBuffer) {
        K(h, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // com.snap.camerakit.internal.fj1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (!this.a.isEmpty()) {
            ((fj1) this.a.remove()).close();
        }
        if (this.b != null) {
            while (!this.b.isEmpty()) {
                ((fj1) this.b.remove()).close();
            }
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void m(byte[] bArr, int i2, int i3) {
        K(g, i3, bArr, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.snap.camerakit.internal.fj1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.snap.camerakit.internal.fj1] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.snap.camerakit.internal.p36] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.snap.camerakit.internal.p36] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.snap.camerakit.internal.fj1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fj1 n(int i2) throws IOException {
        fj1 fj1VarN;
        int i3;
        fj1 fj1VarN2;
        ?? r1;
        ?? r0;
        if (i2 <= 0) {
            return la0.a;
        }
        a(i2);
        this.c -= i2;
        ?? r2 = 0;
        ?? p36Var = 0;
        while (true) {
            fj1 fj1Var = (fj1) this.a.peek();
            int iH = fj1Var.H();
            if (iH > i2) {
                fj1VarN2 = fj1Var.n(i2);
                i3 = 0;
            } else {
                if (this.d) {
                    fj1VarN = fj1Var.n(iH);
                    if (this.d) {
                        this.b.add((fj1) this.a.remove());
                        fj1 fj1Var2 = (fj1) this.a.peek();
                        if (fj1Var2 != null) {
                            fj1Var2.q();
                        }
                    } else {
                        ((fj1) this.a.remove()).close();
                    }
                } else {
                    fj1VarN = (fj1) this.a.poll();
                }
                fj1 fj1Var3 = fj1VarN;
                i3 = i2 - iH;
                fj1VarN2 = fj1Var3;
            }
            if (r2 == 0) {
                r0 = fj1VarN2;
            } else {
                if (p36Var == 0) {
                    p36Var = new p36(i3 != 0 ? Math.min(this.a.size() + 2, 16) : 2);
                    p36Var.P(r2);
                    r2 = p36Var;
                }
                p36Var.P(fj1VarN2);
                r0 = r2;
                r1 = p36Var;
            }
            if (i3 <= 0) {
                break;
            }
            r1 = p36Var;
            i2 = i3;
            r2 = r0;
            p36Var = r1;
        }
        return r0;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void q() throws IOException {
        if (this.b == null) {
            this.b = new ArrayDeque(Math.min(this.a.size(), 16));
        }
        while (!this.b.isEmpty()) {
            ((fj1) this.b.remove()).close();
        }
        this.d = true;
        fj1 fj1Var = (fj1) this.a.peek();
        if (fj1Var != null) {
            fj1Var.q();
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void reset() {
        if (!this.d) {
            throw new InvalidMarkException();
        }
        fj1 fj1Var = (fj1) this.a.peek();
        if (fj1Var != null) {
            int iH = fj1Var.H();
            fj1Var.reset();
            this.c = (fj1Var.H() - iH) + this.c;
        }
        while (true) {
            fj1 fj1Var2 = (fj1) this.b.pollLast();
            if (fj1Var2 == null) {
                return;
            }
            fj1Var2.reset();
            this.a.addFirst(fj1Var2);
            this.c = fj1Var2.H() + this.c;
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void u(int i2) {
        K(f, i2, null, 0);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final boolean w() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (!((fj1) it.next()).w()) {
                return false;
            }
        }
        return true;
    }

    public p36() {
        new ArrayDeque(2);
        this.a = new ArrayDeque();
    }
}
