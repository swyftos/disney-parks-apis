package pa0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class c implements d {
    private final float a;

    public c(float f) {
        this.a = f;
    }

    private static float b(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // pa0.d
    public float a(RectF rectF) {
        return n4.a.b(this.a, 0.0f, b(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }
}
