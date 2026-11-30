package androidx.core.animation;

/* JADX INFO: loaded from: classes.dex */
public abstract class TypeConverter<T, V> {
    private final Class<V> mToClass;

    public abstract V convert(T t);

    Class<V> getTargetType() {
        return this.mToClass;
    }
}
