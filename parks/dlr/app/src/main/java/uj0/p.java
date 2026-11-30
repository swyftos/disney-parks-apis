package uj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.v2;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import g3.g0;
import i1.q0;
import i1.r0;
import i1.z7;
import java.util.List;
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
import n1.b3;
import n1.i0;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004xi0.m2;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aC\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aI\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lvi0/l;", "globalState", "Lkotlin/Function0;", "", "navigateBack", "navigateToChatFeed", "Lck0/a;", "preChatMode", "Luj0/i;", "sharedViewModel", "g", "(Lvi0/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lck0/a;Luj0/i;Ln1/m;I)V", "Luj0/q;", "viewMode", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "visibleFields", "", "displayValidationErrors", "onSubmitForm", "m", "(Luj0/q;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,212:1\n7#2,4:213\n68#3:217\n57#3,10:218\n1282#4,6:228\n1282#4,6:238\n1282#4,6:356\n1282#4,6:374\n1282#4,6:380\n1282#4,6:386\n1282#4,6:392\n85#5:234\n85#5:235\n85#5:236\n75#6:237\n87#7:244\n84#7,9:245\n87#7:281\n83#7,10:282\n94#7:369\n94#7:373\n80#8,6:254\n87#8,3:269\n90#8,2:278\n80#8,6:292\n87#8,3:307\n90#8,2:316\n80#8,6:329\n87#8,3:344\n90#8,2:353\n94#8:364\n94#8:368\n94#8:372\n391#9,9:260\n400#9:280\n391#9,9:298\n400#9:318\n391#9,9:335\n400#9:355\n401#9,2:362\n401#9,2:366\n401#9,2:370\n4360#10,6:272\n4360#10,6:310\n4360#10,6:347\n99#11:319\n96#11,9:320\n106#11:365\n*S KotlinDebug\n*F\n+ 1 PreChatScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatScreenKt\n*L\n49#1:213,4\n47#1:217\n47#1:218,10\n79#1:228,6\n111#1:238,6\n135#1:356,6\n183#1:374,6\n184#1:380,6\n207#1:386,6\n208#1:392,6\n69#1:234\n70#1:235\n72#1:236\n105#1:237\n108#1:244\n108#1:245,9\n113#1:281\n113#1:282,10\n113#1:369\n108#1:373\n108#1:254,6\n108#1:269,3\n108#1:278,2\n113#1:292,6\n113#1:307,3\n113#1:316,2\n121#1:329,6\n121#1:344,3\n121#1:353,2\n121#1:364\n113#1:368\n108#1:372\n108#1:260,9\n108#1:280\n113#1:298,9\n113#1:318\n121#1:335,9\n121#1:355\n121#1:362,2\n113#1:366,2\n108#1:370,2\n108#1:272,6\n113#1:310,6\n121#1:347,6\n121#1:319\n121#1:320,9\n121#1:365\n*E\n"})
public final class p {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"uj0/p$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 PreChatScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatScreenKt\n*L\n1#1,11:1\n50#2,5:12\n65#2:17\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ i b;
        final /* synthetic */ n1.a c;
        final /* synthetic */ vi0.l d;
        final /* synthetic */ boolean e;
        final /* synthetic */ Function0 f;

        public a(i iVar, n1.a aVar, vi0.l lVar, boolean z, Function0 function0) {
            this.b = iVar;
            this.c = aVar;
            this.d = lVar;
            this.e = z;
            this.f = function0;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, z5.a aVar) {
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
                this.b.q(i.a.Unsubmitted);
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                this.b.q(i.a.Submitted);
            }
            this.c.invoke();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final void g(@NotNull final vi0.l lVar, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final n1.a aVar, @NotNull final i iVar, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function0, "navigateBack");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(aVar, "preChatMode");
        Intrinsics.checkNotNullParameter(iVar, "sharedViewModel");
        n1.m mVarA = mVar.A(2074779452);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.w(aVar.ordinal()) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? mVarA.changed(iVar) : mVarA.P(iVar) ? 16384 : 8192;
        }
        int i3 = i2;
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (w.P()) {
                w.Y(2074779452, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatRoute (PreChatScreen.kt:42)");
            }
            a aVar2 = new a(iVar, aVar, lVar, aVar == n1.a.SubmissionReceipt, function1);
            s sVarC = a6.b.a.c(mVarA, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            r1 r1VarC = a6.d.c(Reflection.getOrCreateKotlinClass(r.class), sVarC, (String) null, aVar2, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
            mVarA = mVarA;
            final r rVar = (r) r1VarC;
            v4 v4VarA = w5.a.a(rVar.s(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA2 = w5.a.a(rVar.t(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA3 = w5.a.a(rVar.r(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            q qVarH = h(v4VarA);
            List<FormField> listI = i(v4VarA2);
            boolean zJ = j(v4VarA3);
            boolean zP = mVarA.P(rVar);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: uj0.j
                    public final Object invoke() {
                        return p.k(rVar);
                    }
                };
                mVarA.G(objN);
            }
            m(qVarH, listI, zJ, function0, (Function0) objN, mVarA, (i3 << 6) & 7168);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uj0.k
                public final Object invoke(Object obj, Object obj2) {
                    return p.l(lVar, function0, function1, aVar, iVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final q h(v4<? extends q> v4Var) {
        return (q) v4Var.getValue();
    }

    private static final List<FormField> i(v4<? extends List<? extends FormField>> v4Var) {
        return (List) v4Var.getValue();
    }

    private static final boolean j(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(r rVar) {
        rVar.w();
        rVar.v();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(vi0.l lVar, Function0 function0, Function0 function1, n1.a aVar, i iVar, int i, n1.m mVar, int i2) {
        g(lVar, function0, function1, aVar, iVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void m(@NotNull final q qVar, @NotNull final List<? extends FormField> list, final boolean z, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        l2.d dVarC;
        Intrinsics.checkNotNullParameter(qVar, "viewMode");
        Intrinsics.checkNotNullParameter(list, "visibleFields");
        Intrinsics.checkNotNullParameter(function0, "navigateBack");
        Intrinsics.checkNotNullParameter(function1, "onSubmitForm");
        n1.m mVarA = mVar.A(-1705530660);
        if ((i & 6) == 0) {
            i2 = (mVarA.w(qVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (w.P()) {
                w.Y(-1705530660, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatScreen (PreChatScreen.kt:92)");
            }
            int i3 = ui0.h.r;
            if (qVar != q.ConversationStart) {
                mVarA.s(-415508);
                dVarC = zj0.k.k(z7.a, mVarA, z7.b).k(mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-351927);
                dVarC = zj0.k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                mVarA.q();
            }
            m2.w(i3, function0, dVarC, null, zj0.k.j(z7.a, mVarA, z7.b).getPreChat().getPrechatBackground(), v.e(-1239458261, true, new Function3() { // from class: uj0.l
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p.n(list, z, qVar, function1, (Function1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 >> 6) & 112) | 196608, 8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return p.q(qVar, list, z, function0, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit n(List list, boolean z, q qVar, final Function0 function0, Function1 function1, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(function1, "$unused$var$");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1239458261, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatScreen.<anonymous> (PreChatScreen.kt:104)");
            }
            final v2 v2Var = (v2) mVar.l(g1.p());
            final String strA = e3.h.a(ui0.h.q, mVar, 0);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zChanged = mVar.changed(strA);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: uj0.n
                    public final Object invoke(Object obj) {
                        return p.o(strA, (g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar, false, (Function1) objN, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, aVar);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA2, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            h.o(g0Var.a(aVar, 1.0f, true), list, z, qVar, mVar, 0, 0);
            if (qVar != q.SubmissionReceipt) {
                mVar.s(-247081395);
                androidx.compose.ui.e eVarN = p2.n(aVar, zj0.a.c.a.b());
                d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVar, 0);
                int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
                i0 i0VarF3 = mVar.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar, eVarN);
                Function0 function0A3 = aVar3.a();
                if (mVar.B() == null) {
                    n1.h.d();
                }
                mVar.k();
                if (mVar.z()) {
                    mVar.T(function0A3);
                } else {
                    mVar.g();
                }
                n1.m mVarA3 = z4.a(mVar);
                z4.b(mVarA3, d0VarB, aVar3.e());
                z4.b(mVarA3, i0VarF3, aVar3.g());
                Function2 function2B3 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE3, aVar3.f());
                g3 g3Var = g3.a;
                String strA2 = e3.h.a(ui0.h.Z0, mVar, 0);
                z7 z7Var = z7.a;
                int i2 = z7.b;
                long prechatButton = zj0.k.j(z7Var, mVar, i2).getPreChat().getPrechatButton();
                long prechatButtonText = zj0.k.j(z7Var, mVar, i2).getPreChat().getPrechatButtonText();
                r0 r0Var = r0.a;
                int i3 = r0.r;
                q0 q0Var = new q0(prechatButton, prechatButtonText, r0Var.a(mVar, i3).e(), r0Var.a(mVar, i3).f(), (DefaultConstructorMarker) null);
                j3.g3 g3VarC = z7Var.e(mVar, i2).C();
                t tVarA = androidx.compose.foundation.u.a(zj0.a.f.a.a(), zj0.k.j(z7Var, mVar, i2).getCommon().getButtonBorder());
                boolean zChanged2 = mVar.changed(v2Var) | mVar.changed(function0);
                Object objN2 = mVar.N();
                if (zChanged2 || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: uj0.o
                        public final Object invoke() {
                            return p.p(v2Var, function0);
                        }
                    };
                    mVar.G(objN2);
                }
                p004xi0.d.d(null, strA2, false, q0Var, g3VarC, null, tVarA, false, null, (Function0) objN2, mVar, 0, 421);
                mVar.i();
            } else {
                mVar.s(-252115733);
            }
            mVar.q();
            mVar.i();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(v2 v2Var, Function0 function0) {
        if (v2Var != null) {
            v2Var.hide();
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(q qVar, List list, boolean z, Function0 function0, Function0 function1, int i, n1.m mVar, int i2) {
        m(qVar, list, z, function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
