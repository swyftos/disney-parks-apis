package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fg2 implements Iterator {
    public String b;
    public final CharSequence c;
    public final zh d;
    public final /* synthetic */ sq2 g;
    public g32 a = g32.NOT_READY;
    public int e = 0;
    public int f = IntCompanionObject.MAX_VALUE;

    public fg2(sq2 sq2Var, q03 q03Var, CharSequence charSequence) {
        this.g = sq2Var;
        this.d = q03Var.a;
        this.c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        g32 g32Var = this.a;
        g32 g32Var2 = g32.FAILED;
        if (g32Var == g32Var2) {
            throw new IllegalStateException();
        }
        int i = xi1.a[g32Var.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            this.a = g32Var2;
            int i2 = this.e;
            while (true) {
                int length = this.e;
                if (length == -1) {
                    this.a = g32.DONE;
                    string = null;
                    break;
                }
                v7 v7Var = this.g.a;
                CharSequence charSequence = this.c;
                int length2 = charSequence.length();
                gt0.g(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (v7Var.a(charSequence.charAt(length))) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = this.c.length();
                    this.e = -1;
                } else {
                    this.e = length + 1;
                }
                int i3 = this.e;
                if (i3 != i2) {
                    while (i2 < length && this.d.a(this.c.charAt(i2))) {
                        i2++;
                    }
                    while (length > i2 && this.d.a(this.c.charAt(length - 1))) {
                        length--;
                    }
                    int i4 = this.f;
                    if (i4 == 1) {
                        length = this.c.length();
                        this.e = -1;
                        while (length > i2 && this.d.a(this.c.charAt(length - 1))) {
                            length--;
                        }
                    } else {
                        this.f = i4 - 1;
                    }
                    string = this.c.subSequence(i2, length).toString();
                    break;
                }
                int i5 = i3 + 1;
                this.e = i5;
                if (i5 > this.c.length()) {
                    this.e = -1;
                }
            }
            this.b = string;
            if (this.a != g32.DONE) {
                this.a = g32.READY;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = g32.NOT_READY;
        String str = this.b;
        this.b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
