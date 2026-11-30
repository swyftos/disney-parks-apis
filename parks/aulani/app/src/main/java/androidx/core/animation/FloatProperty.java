package androidx.core.animation;

import android.util.Property;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    public abstract void setValue(T t, float f);

    public FloatProperty(String str) {
        super(Float.class, str);
    }

    public FloatProperty() {
        super(Float.class, "");
    }

    @Override // android.util.Property
    public final void set(T t, Float f) {
        setValue(t, f.floatValue());
    }
}
