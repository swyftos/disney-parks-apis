package p008n1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H ¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000f\u0010\rJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ln1/w2;", "T", "Ln1/d0;", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Ln1/x2;", "value", "Ln1/a5;", "f", "(Ln1/x2;)Ln1/a5;", "c", "(Ljava/lang/Object;)Ln1/x2;", "d", "e", "previous", "b", "(Ln1/x2;Ln1/a5;)Ln1/a5;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class w2<T> extends d0<T> {
    public w2(@NotNull Function0<? extends T> function0) {
        super(function0, null);
    }

    private final a5<T> f(x2<T> value) {
        if (!value.getIsDynamic()) {
            if (value.c() != null) {
                return new ComputedValueHolder(value.c());
            }
            return value.f() != null ? new DynamicValueHolder(value.f()) : new StaticValueHolder(value.d());
        }
        b2<T> b2VarF = value.f();
        if (b2VarF == null) {
            T tG = value.g();
            i4<T> i4VarE = value.e();
            if (i4VarE == null) {
                i4VarE = j4.q();
            }
            b2VarF = j4.h(tG, i4VarE);
        }
        return new DynamicValueHolder(b2VarF);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r5
  0x0034: PHI (r5v2 java.lang.Object) = (r5v5 java.lang.Object), (r5v6 java.lang.Object) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p008n1.d0
    @NotNull
    public a5<T> b(@NotNull x2<T> value, @Nullable a5<T> previous) {
        ComputedValueHolder computedValueHolder;
        StaticValueHolder staticValueHolder;
        DynamicValueHolder dynamicValueHolder = null;
        if (previous instanceof DynamicValueHolder) {
            if (value.getIsDynamic()) {
                dynamicValueHolder = (DynamicValueHolder) previous;
                dynamicValueHolder.b().setValue(value.d());
            }
        } else if (previous instanceof StaticValueHolder) {
            if (value.j()) {
                staticValueHolder = (StaticValueHolder) previous;
                if (Intrinsics.areEqual(value.d(), staticValueHolder.b())) {
                    Object obj = computedValueHolder;
                    obj = staticValueHolder;
                    dynamicValueHolder = (a5<T>) obj;
                }
            }
        } else if (previous instanceof ComputedValueHolder) {
            computedValueHolder = (ComputedValueHolder) previous;
            if (value.c() == computedValueHolder.b()) {
                Object obj2 = computedValueHolder;
                obj2 = staticValueHolder;
                dynamicValueHolder = (a5<T>) obj2;
            }
        }
        return dynamicValueHolder == null ? f(value) : dynamicValueHolder;
    }

    @NotNull
    public abstract x2<T> c(T value);

    @NotNull
    public final x2<T> d(T value) {
        return c(value);
    }

    @NotNull
    public final x2<T> e(T value) {
        return c(value).h();
    }
}
