package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class in4 {
    public static final /* synthetic */ int e = 0;
    public final int a;
    public final int b;
    public final int c;
    public final float d;

    static {
        new jq();
    }

    public in4(int i, int i2, int i3, float f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof in4) {
            in4 in4Var = (in4) obj;
            if (this.a == in4Var.a && this.b == in4Var.b && this.c == in4Var.c && this.d == in4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.d) + ((((((this.a + n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER) * 31) + this.b) * 31) + this.c) * 31);
    }
}
