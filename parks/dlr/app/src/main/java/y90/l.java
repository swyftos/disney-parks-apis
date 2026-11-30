package y90;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class l implements d {
    private final float a;

    public l(float f) {
        this.a = f;
    }

    private static float b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // y90.d
    public float a(RectF rectF) {
        return this.a * b(rectF);
    }

    public float c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.a == ((l) obj).a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }

    public String toString() {
        return ((int) (c() * 100.0f)) + "%";
    }
}
