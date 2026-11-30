package q5;

import androidx.p001lifecycle.e0;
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
import p008k1.b0;
import p008k1.g2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lk1/g2;", "Landroidx/lifecycle/e0;", "a", "Lk1/g2;", "c", "()Lk1/g2;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "LocalLifecycleOwnerKt")
@SourceDebugExtension({"SMAP\nLocalLifecycleOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalLifecycleOwner.android.kt\nandroidx/lifecycle/compose/LocalLifecycleOwnerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,66:1\n12574#2,2:67\n*S KotlinDebug\n*F\n+ 1 LocalLifecycleOwner.android.kt\nandroidx/lifecycle/compose/LocalLifecycleOwnerKt\n*L\n49#1:67,2\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<e0> f21225a;

    static {
        Object obj;
        g2 g2Var;
        try {
            Result.Companion companion = Result.Companion;
            ClassLoader classLoader = e0.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof g2) {
                        g2Var = (g2) objInvoke;
                        break;
                    }
                } else if (!(annotations[i6] instanceof Deprecated)) {
                    i6++;
                }
                g2Var = null;
                break;
            }
            obj = Result.constructor-impl(g2Var);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        g2<e0> g2VarJ = (g2) (Result.isFailure-impl(obj) ? null : obj);
        if (g2VarJ == null) {
            g2VarJ = b0.j(new Function0() { // from class: q5.o
                public final Object invoke() {
                    return p.b();
                }
            });
        }
        f21225a = g2VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 b() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    public static final g2<e0> c() {
        return f21225a;
    }
}
