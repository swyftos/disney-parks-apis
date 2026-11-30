package androidx.core.animation;

import android.annotation.SuppressLint;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    public abstract void setValue(T t, float f);

    public FloatProperty() {
        super(Float.class, "");
    }

    @Override // android.util.Property
    public final void set(T t, @SuppressLint({"AutoBoxing"}) Float f) {
        setValue(t, f.floatValue());
    }
}
