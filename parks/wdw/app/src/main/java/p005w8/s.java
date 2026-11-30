package p005w8;

import a6.b;
import a6.d;
import androidx.security.crypto.MasterKey;
import androidx.view.e1;
import androidx.view.x1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.f0;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import n1.b3;
import n1.h0;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004w5.w2;
import v1.v;
import x1.k;
import z5.CreationExtras;
import z5.c;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\b\u001a\u00020\u0004*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lu8/f0;", "Lx1/k;", "saveableStateHolder", "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "content", "d", "(Lu8/f0;Lx1/k;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "f", "(Lx1/k;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "NavBackStackEntryProviderKt")
@SourceDebugExtension({"SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/NavBackStackEntryProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,91:1\n1225#2,6:92\n134#3:98\n128#3,11:99\n139#3,4:113\n32#4:110\n69#4,2:111\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/NavBackStackEntryProviderKt\n*L\n62#1:92,6\n62#1:98\n62#1:99,11\n62#1:113,4\n62#1:110\n62#1:111,2\n*E\n"})
public final class s {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {
        final /* synthetic */ k a;
        final /* synthetic */ Function2<m, Integer, Unit> b;

        a(k kVar, Function2<? super m, ? super Integer, Unit> function2) {
            this.a = kVar;
            this.b = function2;
        }

        public final void a(m mVar, int i) {
            if ((i & 3) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1808964477, i, -1, "androidx.navigation.compose.LocalOwnersProvider.<anonymous> (NavBackStackEntryProvider.kt:55)");
            }
            s.f(this.a, this.b, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void d(@NotNull final f0 f0Var, @NotNull final k kVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(233973821);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(f0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(kVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(233973821, i2, -1, "androidx.navigation.compose.LocalOwnersProvider (NavBackStackEntryProvider.kt:49)");
            }
            h0.d(new x2[]{b.a.d(f0Var), w2.c().d(f0Var), p002o9.w2.c().d(f0Var)}, v.e(1808964477, true, new a(kVar, function2), mVarA, 54), mVarA, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w8.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.e(f0Var, kVar, function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(f0 f0Var, k kVar, Function2 function2, int i, m mVar, int i2) {
        d(f0Var, kVar, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(final k kVar, final Function2<? super m, ? super Integer, Unit> function2, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(832919318);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(832919318, i2, -1, "androidx.navigation.compose.SaveableStateProvider (NavBackStackEntryProvider.kt:60)");
            }
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: w8.q
                    public final Object invoke(Object obj) {
                        return s.g((CreationExtras) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            x1 x1VarC = b.a.c(mVarA, 6);
            if (x1VarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(p005w8.a.class);
            c cVar = new c();
            cVar.a(Reflection.getOrCreateKotlinClass(p005w8.a.class), function1);
            p005w8.a aVar = (p005w8.a) d.c(orCreateKotlinClass, x1VarC, null, cVar.b(), x1VarC instanceof androidx.view.s ? ((androidx.view.s) x1VarC).getDefaultViewModelCreationExtras() : CreationExtras.b.c, mVarA, 0, 0);
            aVar.t(new x8.c<>(kVar));
            kVar.c(aVar.getId(), function2, mVarA, ((i2 << 6) & 896) | (i2 & 112));
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w8.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.h(kVar, function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p005w8.a g(CreationExtras creationExtras) {
        return new p005w8.a(e1.b(creationExtras));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(k kVar, Function2 function2, int i, m mVar, int i2) {
        f(kVar, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
