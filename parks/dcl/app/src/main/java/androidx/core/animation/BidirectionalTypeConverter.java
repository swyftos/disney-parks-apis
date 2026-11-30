package androidx.core.animation;

/* JADX INFO: loaded from: classes.dex */
public abstract class BidirectionalTypeConverter<T, V> extends TypeConverter<T, V> {
    public abstract T convertBack(V v);
}
