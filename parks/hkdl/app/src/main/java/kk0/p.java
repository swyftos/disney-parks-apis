package kk0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.t2;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import g1.r0;
import g1.s0;
import g1.u7;
import g3.z2;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.m2;
import k1.n3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import s1.v;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aC\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aI\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Llj0/l;", "globalState", "Lkotlin/Function0;", "", "navigateBack", "navigateToChatFeed", "Lsk0/a;", "preChatMode", "Lkk0/i;", "sharedViewModel", "g", "(Llj0/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lsk0/a;Lkk0/i;Landroidx/compose/runtime/Composer;I)V", "Lkk0/q;", "viewMode", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "visibleFields", "", "displayValidationErrors", "onSubmitForm", "m", "(Lkk0/q;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,212:1\n7#2,4:213\n68#3:217\n57#3,10:218\n1282#4,6:228\n1282#4,6:238\n1282#4,6:356\n1282#4,6:374\n1282#4,6:380\n1282#4,6:386\n1282#4,6:392\n85#5:234\n85#5:235\n85#5:236\n75#6:237\n87#7:244\n84#7,9:245\n87#7:281\n83#7,10:282\n94#7:369\n94#7:373\n80#8,6:254\n87#8,3:269\n90#8,2:278\n80#8,6:292\n87#8,3:307\n90#8,2:316\n80#8,6:329\n87#8,3:344\n90#8,2:353\n94#8:364\n94#8:368\n94#8:372\n391#9,9:260\n400#9:280\n391#9,9:298\n400#9:318\n391#9,9:335\n400#9:355\n401#9,2:362\n401#9,2:366\n401#9,2:370\n4360#10,6:272\n4360#10,6:310\n4360#10,6:347\n99#11:319\n96#11,9:320\n106#11:365\n*S KotlinDebug\n*F\n+ 1 PreChatScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatScreenKt\n*L\n49#1:213,4\n47#1:217\n47#1:218,10\n79#1:228,6\n111#1:238,6\n135#1:356,6\n183#1:374,6\n184#1:380,6\n207#1:386,6\n208#1:392,6\n69#1:234\n70#1:235\n72#1:236\n105#1:237\n108#1:244\n108#1:245,9\n113#1:281\n113#1:282,10\n113#1:369\n108#1:373\n108#1:254,6\n108#1:269,3\n108#1:278,2\n113#1:292,6\n113#1:307,3\n113#1:316,2\n121#1:329,6\n121#1:344,3\n121#1:353,2\n121#1:364\n113#1:368\n108#1:372\n108#1:260,9\n108#1:280\n113#1:298,9\n113#1:318\n121#1:335,9\n121#1:355\n121#1:362,2\n113#1:366,2\n108#1:370,2\n108#1:272,6\n113#1:310,6\n121#1:347,6\n121#1:319\n121#1:320,9\n121#1:365\n*E\n"})
public final class p {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"kk0/p$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 PreChatScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatScreenKt\n*L\n1#1,11:1\n50#2,5:12\n65#2:17\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ i b;
        final /* synthetic */ p000sk0.a c;
        final /* synthetic */ lj0.l d;
        final /* synthetic */ boolean e;
        final /* synthetic */ Function0 f;

        public a(i iVar, p000sk0.a aVar, lj0.l lVar, boolean z, Function0 function0) {
            this.b = iVar;
            this.c = aVar;
            this.d = lVar;
            this.e = z;
            this.f = function0;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, t5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, t5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new r(this.b, q.valueOf(this.c.name()), this.d.i(), new b(this.e, this.b, this.f));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function0<Unit> {
        final /* synthetic */ boolean a;
        final /* synthetic */ i b;
        final /* synthetic */ Function0<Unit> c;

        b(boolean z, i iVar, Function0<Unit> function0) {
            this.a = z;
            this.b = iVar;
            this.c = function0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a() throws NoWhenBranchMatchedException {
            boolean z = this.a;
            if (z) {
                this.b.z(i.a.Unsubmitted);
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                this.b.z(i.a.Submitted);
            }
            this.c.invoke();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final void g(final lj0.l lVar, final Function0<Unit> function0, final Function0<Unit> function1, final p000sk0.a aVar, final i iVar, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function0, "navigateBack");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(aVar, "preChatMode");
        Intrinsics.checkNotNullParameter(iVar, "sharedViewModel");
        Composer composerD = composer.D(2074779452);
        if ((i & 6) == 0) {
            i2 = (composerD.R(lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.z(aVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? composerD.changed(iVar) : composerD.R(iVar) ? 16384 : 8192;
        }
        int i3 = i2;
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2074779452, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatRoute (PreChatScreen.kt:42)");
            }
            a aVar2 = new a(iVar, aVar, lVar, aVar == p000sk0.a.SubmissionReceipt, function1);
            s sVarC = u5.b.a.c(composerD, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            r1 r1VarC = u5.d.c(Reflection.getOrCreateKotlinClass(r.class), sVarC, (String) null, aVar2, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
            composerD = composerD;
            final r rVar = (r) r1VarC;
            n3 n3VarA = q5.a.a(rVar.F(), (e0) null, (u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA2 = q5.a.a(rVar.G(), (e0) null, (u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA3 = q5.a.a(rVar.E(), (e0) null, (u.b) null, (CoroutineContext) null, composerD, 0, 7);
            q qVarH = h(n3VarA);
            List<FormField> listI = i(n3VarA2);
            boolean zJ = j(n3VarA3);
            boolean zR = composerD.R(rVar);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: kk0.j
                    public final Object invoke() {
                        return p.k(rVar);
                    }
                };
                composerD.I(objO);
            }
            m(qVarH, listI, zJ, function0, (Function0) objO, composerD, (i3 << 6) & 7168);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: kk0.k
                public final Object invoke(Object obj, Object obj2) {
                    return p.l(lVar, function0, function1, aVar, iVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final q h(n3<? extends q> n3Var) {
        return (q) n3Var.getValue();
    }

    private static final List<FormField> i(n3<? extends List<? extends FormField>> n3Var) {
        return (List) n3Var.getValue();
    }

    private static final boolean j(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(r rVar) {
        rVar.J();
        rVar.I();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(lj0.l lVar, Function0 function0, Function0 function1, p000sk0.a aVar, i iVar, int i, Composer composer, int i2) {
        g(lVar, function0, function1, aVar, iVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void m(final q qVar, final List<? extends FormField> list, final boolean z, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        i2.d dVarC;
        Intrinsics.checkNotNullParameter(qVar, "viewMode");
        Intrinsics.checkNotNullParameter(list, "visibleFields");
        Intrinsics.checkNotNullParameter(function0, "navigateBack");
        Intrinsics.checkNotNullParameter(function1, "onSubmitForm");
        Composer composerD = composer.D(-1705530660);
        if ((i & 6) == 0) {
            i2 = (composerD.z(qVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1705530660, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatScreen (PreChatScreen.kt:92)");
            }
            int i3 = kj0.h.r;
            if (qVar != q.ConversationStart) {
                composerD.v(-415508);
                dVarC = pk0.k.k(u7.a, composerD, u7.b).k(composerD, 0);
                composerD.t();
            } else {
                composerD.v(-351927);
                dVarC = pk0.k.k(u7.a, composerD, u7.b).c(composerD, 0);
                composerD.t();
            }
            m2.w(i3, function0, dVarC, null, pk0.k.j(u7.a, composerD, u7.b).getPreChat().getPrechatBackground(), v.e(-1239458261, true, new Function3() { // from class: kk0.l
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p.n(list, z, qVar, function1, (Function1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 6) & 112) | 196608, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: kk0.m
                public final Object invoke(Object obj, Object obj2) {
                    return p.q(qVar, list, z, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit n(List list, boolean z, q qVar, final Function0 function0, Function1 function1, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(function1, "$unused$var$");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1239458261, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatScreen.<anonymous> (PreChatScreen.kt:104)");
            }
            final t2 t2Var = (t2) composer.p(g1.p());
            final String strA = b3.h.a(kj0.h.q, composer, 0);
            Modifier.a aVar = Modifier.a;
            boolean zChanged = composer.changed(strA);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: kk0.n
                    public final Object invoke(Object obj) {
                        return p.o(strA, (f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = d3.u.f(aVar, false, (Function1) objO, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarA = b0.a(mVarK, aVar2.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            d0 d0VarA2 = b0.a(iVar.k(), aVar2.k(), composer, 0);
            int iHashCode2 = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, aVar);
            Function0 function0A2 = aVar3.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            h.o(f0Var.a(aVar, 1.0f, true), list, z, qVar, composer, 0, 0);
            if (qVar != q.SubmissionReceipt) {
                composer.v(-247081395);
                Modifier modifierN = o2.n(aVar, pk0.a.c.a.b());
                d0 d0VarB = b3.b(iVar.j(), aVar2.l(), composer, 0);
                int iHashCode3 = Long.hashCode(k1.g.b(composer, 0));
                c0 c0VarI3 = composer.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composer, modifierN);
                Function0 function0A3 = aVar3.a();
                if (composer.E() == null) {
                    k1.g.d();
                }
                composer.n();
                if (composer.C()) {
                    composer.V(function0A3);
                } else {
                    composer.j();
                }
                Composer composerA3 = q3.a(composer);
                q3.b(composerA3, d0VarB, aVar3.e());
                q3.b(composerA3, c0VarI3, aVar3.g());
                Function2 function2B3 = aVar3.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar3.f());
                f3 f3Var = f3.a;
                String strA2 = b3.h.a(kj0.h.Z0, composer, 0);
                u7 u7Var = u7.a;
                int i2 = u7.b;
                long prechatButton = pk0.k.j(u7Var, composer, i2).getPreChat().getPrechatButton();
                long prechatButtonText = pk0.k.j(u7Var, composer, i2).getPreChat().getPrechatButtonText();
                s0 s0Var = s0.a;
                int i3 = s0.r;
                r0 r0Var = new r0(prechatButton, prechatButtonText, s0Var.a(composer, i3).e(), s0Var.a(composer, i3).f(), (DefaultConstructorMarker) null);
                z2 z2VarA = u7Var.e(composer, i2).A();
                t tVarA = androidx.compose.foundation.u.a(pk0.a.f.a.a(), pk0.k.j(u7Var, composer, i2).getCommon().getButtonBorder());
                boolean zChanged2 = composer.changed(t2Var) | composer.changed(function0);
                Object objO2 = composer.O();
                if (zChanged2 || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: kk0.o
                        public final Object invoke() {
                            return p.p(t2Var, function0);
                        }
                    };
                    composer.I(objO2);
                }
                k1.d.d(null, strA2, false, r0Var, z2VarA, null, tVarA, false, null, (Function0) objO2, composer, 0, 421);
                composer.l();
            } else {
                composer.v(-252115733);
            }
            composer.t();
            composer.l();
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(t2 t2Var, Function0 function0) {
        if (t2Var != null) {
            t2Var.hide();
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(q qVar, List list, boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        m(qVar, list, z, function0, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
