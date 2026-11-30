package fb0;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class y {
    private final Object a;
    private final Field b;
    private final Class c;

    y(Object obj, Field field, Class cls) {
        this.a = obj;
        this.b = field;
        this.c = cls;
    }

    public final Object a() {
        try {
            return this.c.cast(this.b.get(this.a));
        } catch (Exception e) {
            throw new a0(String.format("Failed to get value of field %s of type %s on object of type %s", this.b.getName(), this.a.getClass().getName(), this.c.getName()), e);
        }
    }

    protected final Field b() {
        return this.b;
    }

    public final void c(Object obj) {
        try {
            this.b.set(this.a, obj);
        } catch (Exception e) {
            throw new a0(String.format("Failed to set value of field %s of type %s on object of type %s", this.b.getName(), this.a.getClass().getName(), this.c.getName()), e);
        }
    }
}
