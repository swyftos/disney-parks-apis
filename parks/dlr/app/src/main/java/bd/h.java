package bd;

import com.adobe.marketing.mobile.internal.util.q;
import kd.a0;
import kd.y;
import kd.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lbd/h;", "", "<init>", "()V", "Lkd/y;", "transformer", "", "f", "(Lkd/y;)V", "h", "Lkd/a0;", "m", "()Lkd/a0;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h {

    @NotNull
    public static final h a = new h();

    private h() {
    }

    private final void f(y transformer) {
        transformer.b("urlenc", new z() { // from class: bd.g
            @Override // kd.z
            public final Object transform(Object obj) {
                return h.g(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Object obj) {
        return obj instanceof String ? q.a((String) obj) : obj;
    }

    private final void h(y transformer) {
        transformer.b("int", new z() { // from class: bd.c
            @Override // kd.z
            public final Object transform(Object obj) {
                return h.i(obj);
            }
        });
        transformer.b("string", new z() { // from class: bd.d
            @Override // kd.z
            public final Object transform(Object obj) {
                return h.j(obj);
            }
        });
        transformer.b("double", new z() { // from class: bd.e
            @Override // kd.z
            public final Object transform(Object obj) {
                return h.k(obj);
            }
        });
        transformer.b("bool", new z() { // from class: bd.f
            @Override // kd.z
            public final Object transform(Object obj) {
                return h.l(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(Object obj) {
        if (obj instanceof String) {
            Intrinsics.checkNotNullExpressionValue(obj, "value");
            Integer intOrNull = StringsKt.toIntOrNull((String) obj);
            return intOrNull == null ? obj : intOrNull;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "value");
        return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(Object obj) {
        if (obj instanceof String) {
            Intrinsics.checkNotNullExpressionValue(obj, "value");
            Double doubleOrNull = StringsKt.toDoubleOrNull((String) obj);
            return doubleOrNull == null ? obj : doubleOrNull;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "value");
        return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(Object obj) {
        if (obj instanceof String) {
            return Boolean.valueOf(Boolean.parseBoolean((String) obj));
        }
        if (!(obj instanceof Number)) {
            return obj;
        }
        Number number = (Number) obj;
        return Boolean.valueOf(number.longValue() == 1 && number.doubleValue() == 1.0d);
    }

    @NotNull
    public final a0 m() {
        y yVar = new y();
        f(yVar);
        h(yVar);
        return yVar;
    }
}
