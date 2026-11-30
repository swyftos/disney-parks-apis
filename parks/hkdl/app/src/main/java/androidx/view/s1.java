package androidx.view;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00002\u001d\b\u0002\u0010\n\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\r\u0012\u000b\u0012\u0002\b\u00030\b¢\u0006\u0002\b\t0\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "T", "Landroidx/navigation/q1;", "Lkotlin/reflect/KClass;", "route", "startDestination", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/c2;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builder", "a", "(Landroidx/navigation/q1;Lkotlin/reflect/KClass;Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavGraphBuilderKt")
final /* synthetic */ class s1 {
    public static final <T> void a(q1 q1Var, KClass<T> kClass, Object obj, Map<KType, c2<?>> map, Function1<? super q1, Unit> function1) {
        Intrinsics.checkNotNullParameter(q1Var, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "route");
        Intrinsics.checkNotNullParameter(obj, "startDestination");
        Intrinsics.checkNotNullParameter(map, "typeMap");
        Intrinsics.checkNotNullParameter(function1, "builder");
        q1 q1Var2 = new q1(q1Var.getProvider(), obj, kClass, map);
        function1.invoke(q1Var2);
        q1Var.j(q1Var2);
    }
}
