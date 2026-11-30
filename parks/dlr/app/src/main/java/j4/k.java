package j4;

import android.annotation.SuppressLint;
import android.util.Property;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class k<T> extends Property<T, Float> {
    public k() {
        super(Float.class, "");
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void set(T t5, @SuppressLint({"AutoBoxing"}) Float f6) {
        b(t5, f6.floatValue());
    }

    public abstract void b(T t5, float f6);
}
