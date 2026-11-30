package p004q8;

import androidx.compose.animation.h;
import androidx.compose.animation.j;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.view.c2;
import androidx.view.e1;
import androidx.view.f0;
import androidx.view.q1;
import androidx.view.u;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import s1.v;
import y.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aª\u0002\u0010\u001b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0012\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\b¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0014\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\b¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\b¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\b¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0018\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\b¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0002\b\u0011¢\u0006\u0004\b\u001b\u0010\u001c\u001aÉ\u0002\u0010$\u001a\u00020\n\"\b\b\u0000\u0010\u001e*\u00020\u001d*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u001d\b\u0002\u0010#\u001a\u0017\u0012\u0004\u0012\u00020!\u0012\r\u0012\u000b\u0012\u0002\b\u00030\"¢\u0006\u0002\b\u00100 2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0012\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u000b\u0012\t\u0018\u00010\u000f¢\u0006\u0002\b\u0010\u0018\u00010\b¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0014\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u000b\u0012\t\u0018\u00010\u0013¢\u0006\u0002\b\u0010\u0018\u00010\b¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u000b\u0012\t\u0018\u00010\u000f¢\u0006\u0002\b\u0010\u0018\u00010\b¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u000b\u0012\t\u0018\u00010\u0013¢\u0006\u0002\b\u0010\u0018\u00010\b¢\u0006\u0002\b\u00112(\b\u0002\u0010\u0018\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u000b\u0012\t\u0018\u00010\u0017¢\u0006\u0002\b\u0010\u0018\u00010\b¢\u0006\u0002\b\u00112\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0002\b\u0011¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/navigation/q1;", "", "route", "", "Landroidx/navigation/u;", "arguments", "Landroidx/navigation/e1;", "deepLinks", "Lkotlin/Function1;", "Landroidx/navigation/f0;", "", "content", "b", "(Landroidx/navigation/q1;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/animation/d;", "Landroidx/compose/animation/h;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ExtensionFunctionType;", "enterTransition", "Landroidx/compose/animation/j;", "exitTransition", "popEnterTransition", "popExitTransition", "Ly/u;", "sizeTransform", "Lkotlin/Function2;", "Ly/b;", "a", "(Landroidx/navigation/q1;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "T", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/c2;", "typeMap", "c", "(Landroidx/navigation/q1;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraphBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,736:1\n115#2:737\n115#2:742\n115#2:747\n115#2:752\n115#2:763\n115#2:768\n1863#3,2:738\n1863#3,2:740\n1863#3,2:743\n1863#3,2:745\n1863#3,2:748\n1863#3,2:750\n1863#3,2:753\n1863#3,2:755\n1863#3,2:757\n1863#3,2:759\n1863#3,2:761\n1863#3,2:764\n1863#3,2:766\n1863#3,2:770\n1#4:769\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n*L\n56#1:737\n106#1:742\n158#1:747\n265#1:752\n669#1:763\n727#1:768\n59#1:738,2\n62#1:740,2\n108#1:743,2\n109#1:745,2\n160#1:748,2\n161#1:750,2\n271#1:753,2\n400#1:755,2\n401#1:757,2\n518#1:759,2\n635#1:761,2\n675#1:764,2\n676#1:766,2\n733#1:770,2\n*E\n"})
public final class s {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<b, f0, Composer, Integer, Unit> {
        final /* synthetic */ Function3<f0, Composer, Integer, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super f0, ? super Composer, ? super Integer, Unit> function3) {
            this.a = function3;
        }

        public final void a(b bVar, f0 f0Var, Composer composer, int i) {
            if (d.P()) {
                d.Y(-1516831465, i, -1, "androidx.navigation.compose.composable.<anonymous> (NavGraphBuilder.kt:55)");
            }
            this.a.invoke(f0Var, composer, Integer.valueOf((i >> 3) & 14));
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((b) obj, (f0) obj2, (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(q1 q1Var, String str, List<u> list, List<e1> list2, Function1<androidx.compose.animation.d<f0>, h> function1, Function1<androidx.compose.animation.d<f0>, j> function2, Function1<androidx.compose.animation.d<f0>, h> function3, Function1<androidx.compose.animation.d<f0>, j> function4, Function1<androidx.compose.animation.d<f0>, y.u> function5, Function4<? super b, ? super f0, ? super Composer, ? super Integer, Unit> function6) {
        f fVar = new f((e) q1Var.getProvider().d(e.class), str, function6);
        for (u uVar : list) {
            fVar.a(uVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String(), uVar.getArgument());
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            fVar.c((e1) it.next());
        }
        fVar.h(function1);
        fVar.i(function2);
        fVar.j(function3);
        fVar.k(function4);
        fVar.l(function5);
        q1Var.j(fVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of composable builder that supports AnimatedContent")
    public static final /* synthetic */ void b(q1 q1Var, String str, List list, List list2, Function3 function3) {
        e.b bVar = new e.b((e) q1Var.getProvider().d(e.class), v.c(-1516831465, true, new a(function3)));
        bVar.E(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            bVar.c(uVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String(), uVar.getArgument());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            bVar.d((e1) it2.next());
        }
        q1Var.g(bVar);
    }

    public static final <T> void c(q1 q1Var, KClass<T> kClass, Map<KType, c2<?>> map, List<e1> list, Function1<? super androidx.compose.animation.d<f0>, h> function1, Function1<? super androidx.compose.animation.d<f0>, j> function2, Function1<? super androidx.compose.animation.d<f0>, h> function3, Function1<? super androidx.compose.animation.d<f0>, j> function4, Function1<? super androidx.compose.animation.d<f0>, y.u> function5, Function4<? super b, ? super f0, ? super Composer, ? super Integer, Unit> function6) {
        f fVar = new f((e) q1Var.getProvider().d(e.class), kClass, map, function6);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            fVar.c((e1) it.next());
        }
        fVar.h(function1);
        fVar.i(function2);
        fVar.j(function3);
        fVar.k(function4);
        fVar.l(function5);
        q1Var.j(fVar);
    }

    public static /* synthetic */ void d(q1 q1Var, String str, List list, List list2, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function4 function6, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list3 = list;
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list4 = list2;
        Function1 function7 = (i & 8) != 0 ? null : function1;
        Function1 function8 = (i & 16) != 0 ? null : function2;
        a(q1Var, str, list3, list4, function7, function8, (i & 32) != 0 ? function7 : function3, (i & 64) != 0 ? function8 : function4, (i & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0 ? null : function5, function6);
    }

    public static /* synthetic */ void e(q1 q1Var, String str, List list, List list2, Function3 function3, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        b(q1Var, str, list, list2, function3);
    }
}
