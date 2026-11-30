package p004q8;

import androidx.compose.runtime.Composer;
import androidx.lifecycle.e1;
import androidx.lifecycle.s;
import androidx.view.f0;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import k1.b0;
import k1.d3;
import k1.h2;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import p001h9.g2;
import q5.p;
import s1.v;
import t5.a;
import t5.c;
import u1.k;
import u5.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\b\u001a\u00020\u0004*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/navigation/f0;", "Lu1/k;", "saveableStateHolder", "Lkotlin/Function0;", "", "content", d.a, "(Landroidx/navigation/f0;Lu1/k;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "f", "(Lu1/k;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "NavBackStackEntryProviderKt")
@SourceDebugExtension({"SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/NavBackStackEntryProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,91:1\n1225#2,6:92\n134#3:98\n128#3,11:99\n139#3,4:113\n32#4:110\n69#4,2:111\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/NavBackStackEntryProviderKt\n*L\n62#1:92,6\n62#1:98\n62#1:99,11\n62#1:113,4\n62#1:110\n62#1:111,2\n*E\n"})
public final class r {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ k a;
        final /* synthetic */ Function2<Composer, Integer, Unit> b;

        a(k kVar, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.a = kVar;
            this.b = function2;
        }

        public final void a(Composer composer, int i) {
            if ((i & 3) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1808964477, i, -1, "androidx.navigation.compose.LocalOwnersProvider.<anonymous> (NavBackStackEntryProvider.kt:55)");
            }
            r.f(this.a, this.b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void d(final f0 f0Var, final k kVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(233973821);
        if ((i & 6) == 0) {
            i2 = (composerD.R(f0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(kVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? 256 : BmTrackAnimation.TRACK_MOVE_FORWARD;
        }
        if ((i2 & 147) == 146 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(233973821, i2, -1, "androidx.navigation.compose.LocalOwnersProvider (NavBackStackEntryProvider.kt:49)");
            }
            b0.d(new h2[]{b.a.d(f0Var), p.c().d(f0Var), g2.c().d(f0Var)}, v.e(1808964477, true, new a(kVar, function2), composerD, 54), composerD, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q8.o
                public final Object invoke(Object obj, Object obj2) {
                    return r.e(f0Var, kVar, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(f0 f0Var, k kVar, Function2 function2, int i, Composer composer, int i2) {
        d(f0Var, kVar, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(final k kVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(832919318);
        if ((i & 6) == 0) {
            i2 = (composerD.R(kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(832919318, i2, -1, "androidx.navigation.compose.SaveableStateProvider (NavBackStackEntryProvider.kt:60)");
            }
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: q8.p
                    public final Object invoke(Object obj) {
                        return r.g((a) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            s sVarC = b.a.c(composerD, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(p004q8.a.class);
            c cVar = new c();
            cVar.a(Reflection.getOrCreateKotlinClass(p004q8.a.class), function1);
            p004q8.a aVar = (p004q8.a) u5.d.c(orCreateKotlinClass, sVarC, (String) null, cVar.b(), sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
            aVar.G(new r8.c<>(kVar));
            kVar.e(aVar.getId(), function2, composerD, ((i2 << 6) & 896) | (i2 & 112));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q8.q
                public final Object invoke(Object obj, Object obj2) {
                    return r.h(kVar, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p004q8.a g(t5.a aVar) {
        return new p004q8.a(e1.b(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(k kVar, Function2 function2, int i, Composer composer, int i2) {
        f(kVar, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
