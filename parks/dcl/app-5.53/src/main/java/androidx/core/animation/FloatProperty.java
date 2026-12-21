package androidx.core.animation;

import android.annotation.SuppressLint;
import android.util.Property;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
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
