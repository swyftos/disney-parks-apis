package p002o9;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h0;
import n9.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: o9.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ln1/w2;", "Ln9/j;", "a", "Ln1/w2;", "c", "()Ln1/w2;", "LocalSavedStateRegistryOwner", "savedstate-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "LocalSavedStateRegistryOwnerKt")
@SourceDebugExtension({"SMAP\nLocalSavedStateRegistryOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSavedStateRegistryOwner.android.kt\nandroidx/savedstate/compose/LocalSavedStateRegistryOwnerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,68:1\n12574#2,2:69\n*S KotlinDebug\n*F\n+ 1 LocalSavedStateRegistryOwner.android.kt\nandroidx/savedstate/compose/LocalSavedStateRegistryOwnerKt\n*L\n51#1:69,2\n*E\n"})
public final class w2 {

    @NotNull
    private static final n1.w2<j> a;

    static {
        Object obj;
        n1.w2 w2Var;
        try {
            Result.Companion companion = Result.Companion;
            ClassLoader classLoader = j.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof n1.w2) {
                        w2Var = (n1.w2) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof Deprecated)) {
                    i++;
                }
                w2Var = null;
                break;
            }
            obj = Result.constructor-impl(w2Var);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        n1.w2<j> w2VarJ = (n1.w2) (Result.isFailure-impl(obj) ? null : obj);
        if (w2VarJ == null) {
            w2VarJ = h0.j(new Function0() { // from class: o9.a
                public final Object invoke() {
                    return w2.b();
                }
            });
        }
        a = w2VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j b() {
        throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
    }

    @NotNull
    public static final n1.w2<j> c() {
        return a;
    }
}
