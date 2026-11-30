package gb0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes30.dex */
public final class a implements d {
    private final float a;

    public a(float f) {
        this.a = f;
    }

    @Override // gb0.d
    public float a(RectF rectF) {
        return this.a;
    }

    public float b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.a == ((a) obj).a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }

    public String toString() {
        return b() + "px";
    }
}
