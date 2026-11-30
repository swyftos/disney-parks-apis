package f4;

import android.annotation.SuppressLint;
import android.util.Property;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class k<T> extends Property<T, Float> {
    public k() {
        super(Float.class, "");
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void set(T t6, @SuppressLint({"AutoBoxing"}) Float f6) {
        b(t6, f6.floatValue());
    }

    public abstract void b(T t6, float f6);
}
