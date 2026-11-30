package z2;

import cj.c;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000 \u00142\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001d\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Loi/f;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "className", "<init>", "(Ljava/lang/String;)V", "any", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/lang/Object;)Z", "name", "Ljava/lang/reflect/Field;", "a", "(Ljava/lang/String;)Ljava/lang/reflect/Field;", "Ljava/lang/String;", "Ljava/lang/Class;", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "clazz", "c", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class f {

    @NotNull
    private static final c d = new c("ReflectionBaseGetter");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String className;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Class<?> clazz;

    public f(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "className");
        this.className = str;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Class.forName(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            d.i(th3, "Class not loaded.");
        }
        this.clazz = (Class) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final Field a(String name) {
        Object obj;
        Field declaredField;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.Companion;
            Class<?> cls = this.clazz;
            if (cls == null || (declaredField = cls.getDeclaredField(name)) == null) {
                declaredField = null;
            } else {
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(name)");
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
            }
            obj = Result.constructor-impl(declaredField);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            d.i(th3, "Field not found: " + name + '.');
        }
        return (Field) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean b(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        Class<?> cls = this.clazz;
        return cls != null && cls.isInstance(any);
    }
}
