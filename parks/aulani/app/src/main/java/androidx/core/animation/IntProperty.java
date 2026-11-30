package androidx.core.animation;

import android.util.Property;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    public abstract void setValue(T t, int i);

    public IntProperty(String str) {
        super(Integer.class, str);
    }

    public IntProperty() {
        super(Integer.class, "");
    }

    @Override // android.util.Property
    public final void set(T t, Integer num) {
        setValue(t, num.intValue());
    }
}
