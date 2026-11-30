package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jg1 {
    public static final Logger c = Logger.getLogger(jg1.class.getName());
    public static final xg d = new xg();
    public static final p66 e;
    public static final /* synthetic */ boolean f = true;
    public Object[] a;
    public int b;

    static {
        p66 p66Var = fd.c;
        if (p66Var.b != null) {
            p66Var = new p66(p66Var.a, null);
        }
        e = p66Var;
    }

    public jg1(byte[]... bArr) {
        int length = bArr.length / 2;
        if (f || (bArr.length & 1) == 0) {
            this.b = length;
            this.a = bArr;
        } else {
            throw new AssertionError("Odd number of key-value pairs " + bArr.length);
        }
    }

    public final void a(hm0 hm0Var) {
        if (this.b == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                Arrays.fill(this.a, i2 * 2, i3 * 2, (Object) null);
                this.b = i2;
                return;
            }
            int i4 = i * 2;
            if (!Arrays.equals(hm0Var.b, (byte[]) this.a[i4])) {
                Object[] objArr = this.a;
                int i5 = i2 * 2;
                objArr[i5] = (byte[]) objArr[i4];
                Object obj = objArr[i4 + 1];
                if (objArr instanceof byte[][]) {
                    Object[] objArr2 = new Object[objArr.length];
                    int i6 = this.b;
                    if (i6 != 0) {
                        System.arraycopy(objArr, 0, objArr2, 0, i6 * 2);
                    }
                    this.a = objArr2;
                }
                this.a[i5 + 1] = obj;
                i2++;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void b(hm0 hm0Var, Object obj) {
        Object[] objArr;
        int i;
        gt0.a(hm0Var, "key");
        gt0.a(obj, "value");
        int i2 = this.b;
        int i3 = i2 * 2;
        if (i3 == 0) {
            objArr = new Object[Math.max(i2 * 4, 8)];
            i = this.b;
            if (i != 0) {
                System.arraycopy(this.a, 0, objArr, 0, i * 2);
            }
            this.a = objArr;
        } else {
            Object[] objArr2 = this.a;
            if (i3 == (objArr2 != null ? objArr2.length : 0)) {
                objArr = new Object[Math.max(i2 * 4, 8)];
                i = this.b;
                if (i != 0) {
                    System.arraycopy(this.a, 0, objArr, 0, i * 2);
                }
                this.a = objArr;
            }
        }
        int i4 = this.b * 2;
        this.a[i4] = hm0Var.b;
        this.a[i4 + 1] = hm0Var.b(obj);
        this.b++;
    }

    public final void c(jg1 jg1Var) {
        int i = jg1Var.b;
        if (i == 0) {
            return;
        }
        Object[] objArr = this.a;
        int length = objArr != null ? objArr.length : 0;
        int i2 = this.b;
        int i3 = i2 * 2;
        int i4 = length - i3;
        if (i2 == 0 || i4 < i * 2) {
            Object[] objArr2 = new Object[(i * 2) + i3];
            if (i2 != 0) {
                System.arraycopy(objArr, 0, objArr2, 0, i3);
            }
            this.a = objArr2;
        }
        System.arraycopy(jg1Var.a, 0, this.a, this.b * 2, jg1Var.b * 2);
        this.b += jg1Var.b;
    }

    public final Object d(hm0 hm0Var) {
        for (int i = this.b - 1; i >= 0; i--) {
            int i2 = i * 2;
            if (Arrays.equals(hm0Var.b, (byte[]) this.a[i2])) {
                Object obj = this.a[i2 + 1];
                if (obj instanceof byte[]) {
                    return hm0Var.a((byte[]) obj);
                }
                obj.getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.b; i++) {
            if (i != 0) {
                sb.append(',');
            }
            int i2 = i * 2;
            byte[] bArr = (byte[]) this.a[i2];
            Charset charset = ox0.a;
            String str = new String(bArr, charset);
            sb.append(str);
            sb.append('=');
            if (str.endsWith("-bin")) {
                p66 p66Var = e;
                Object obj = this.a[i2 + 1];
                if (!(obj instanceof byte[])) {
                    lr3.a(obj);
                    throw null;
                }
                sb.append(p66Var.c((byte[]) obj));
            } else {
                Object obj2 = this.a[i2 + 1];
                if (!(obj2 instanceof byte[])) {
                    lr3.a(obj2);
                    throw null;
                }
                sb.append(new String((byte[]) obj2, charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public jg1() {
    }
}
