package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jp5 implements Iterator, y12 {
    public int a = -1;
    public int b;
    public int c;
    public ev2 d;
    public int e;
    public final /* synthetic */ pz5 f;

    public jp5(pz5 pz5Var) {
        this.f = pz5Var;
        int i = pz5Var.b;
        int length = pz5Var.a.length();
        if (length < 0) {
            throw new IllegalArgumentException(ax3.a("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
        }
        if (i < 0) {
            i = 0;
        } else if (i > length) {
            i = length;
        }
        this.b = i;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0050  */
    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Code duplicated, block: B:18:0x0085  */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
    public final void a() {
        y56 y56Var;
        int i = this.c;
        if (i < 0) {
            this.a = 0;
            this.d = null;
            return;
        }
        pz5 pz5Var = this.f;
        int i2 = pz5Var.c;
        if (i2 > 0) {
            int i3 = this.e + 1;
            this.e = i3;
            if (i3 >= i2) {
                int i4 = this.b;
                String str = this.f.a;
                vc0.j(str, "<this>");
                this.d = new ev2(i4, str.length() - 1);
                this.c = -1;
            } else if (i > pz5Var.a.length()) {
                int i5 = this.b;
                String str2 = this.f.a;
                vc0.j(str2, "<this>");
                this.d = new ev2(i5, str2.length() - 1);
                this.c = -1;
            } else {
                pz5 pz5Var2 = this.f;
                y56Var = (y56) pz5Var2.d.a(pz5Var2.a, Integer.valueOf(this.c));
                if (y56Var == null) {
                    int i6 = this.b;
                    String str3 = this.f.a;
                    vc0.j(str3, "<this>");
                    this.d = new ev2(i6, str3.length() - 1);
                    this.c = -1;
                } else {
                    int iIntValue = ((Number) y56Var.a).intValue();
                    int iIntValue2 = ((Number) y56Var.b).intValue();
                    this.d = qy1.b(this.b, iIntValue);
                    int i7 = iIntValue + iIntValue2;
                    this.b = i7;
                    this.c = i7 + (iIntValue2 == 0 ? 1 : 0);
                }
            }
        } else if (i > pz5Var.a.length()) {
            int i8 = this.b;
            String str4 = this.f.a;
            vc0.j(str4, "<this>");
            this.d = new ev2(i8, str4.length() - 1);
            this.c = -1;
        } else {
            pz5 pz5Var3 = this.f;
            y56Var = (y56) pz5Var3.d.a(pz5Var3.a, Integer.valueOf(this.c));
            if (y56Var == null) {
                int i9 = this.b;
                String str5 = this.f.a;
                vc0.j(str5, "<this>");
                this.d = new ev2(i9, str5.length() - 1);
                this.c = -1;
            } else {
                int iIntValue3 = ((Number) y56Var.a).intValue();
                int iIntValue4 = ((Number) y56Var.b).intValue();
                this.d = qy1.b(this.b, iIntValue3);
                int i10 = iIntValue3 + iIntValue4;
                this.b = i10;
                this.c = i10 + (iIntValue4 == 0 ? 1 : 0);
            }
        }
        this.a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == -1) {
            a();
        }
        return this.a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.a == -1) {
            a();
        }
        if (this.a == 0) {
            throw new NoSuchElementException();
        }
        ev2 ev2Var = this.d;
        vc0.g(ev2Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.d = null;
        this.a = -1;
        return ev2Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
