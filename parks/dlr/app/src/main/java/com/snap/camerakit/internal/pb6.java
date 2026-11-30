package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pb6 extends ys {
    public final int b;

    public pb6(int i) {
        super(i);
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.ys
    public final int a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pb6) && this.b == ((pb6) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return uh0.a(new StringBuilder("Custom(maxCount="), this.b, ')');
    }
}
