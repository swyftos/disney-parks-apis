package ok;

import a0.e0;
import a0.l;
import a0.o;
import a0.v2;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.c4;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.u3;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.platform.g1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import g3.f0;
import g3.g0;
import g3.u;
import gl.ComponentThemes;
import gl.NavigationBarTheme;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.p0;
import n1.b3;
import n1.e4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z1;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.r;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"/\u0010\u0018\u001a\u00020\n*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015*\u0004\b\u0016\u0010\u0017¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, d2 = {"Lok/k;", "model", "Landroidx/compose/ui/e;", "modifier", C4Constants.LogDomain.DEFAULT, "showGradient", C4Constants.LogDomain.DEFAULT, "e", "(Lok/k;Landroidx/compose/ui/e;ZLn1/m;II)V", "Lg3/f0;", C4Constants.LogDomain.DEFAULT, "b", "Lg3/f0;", "getGradientAlphaKey", "()Lg3/f0;", "GradientAlphaKey", "Lg3/g0;", "<set-?>", "getGradientAlpha", "(Lg3/g0;)F", "l", "(Lg3/g0;F)V", "getGradientAlpha$delegate", "(Lg3/g0;)Ljava/lang/Object;", "gradientAlpha", C4Constants.LogDomain.DEFAULT, "totalHeightPx", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaBottomNavigation.kt\ncom/disney/components/molecules/VistaBottomNavigationKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,116:1\n75#2:117\n75#2:118\n113#3:119\n1#4:120\n1282#5,6:121\n1282#5,6:127\n1282#5,6:133\n1282#5,6:139\n1282#5,6:145\n70#6:151\n68#6,8:152\n77#6:190\n80#7,6:160\n87#7,3:175\n90#7,2:184\n94#7:189\n391#8,9:166\n400#8,3:186\n4360#9,6:178\n78#10:191\n111#10,2:192\n59#11:194\n90#12:195\n*S KotlinDebug\n*F\n+ 1 VistaBottomNavigation.kt\ncom/disney/components/molecules/VistaBottomNavigationKt\n*L\n57#1:117\n59#1:118\n60#1:119\n63#1:121,6\n65#1:127,6\n66#1:133,6\n103#1:139,6\n107#1:145,6\n100#1:151\n100#1:152,8\n100#1:190\n100#1:160,6\n100#1:175,3\n100#1:184,2\n100#1:189\n100#1:166,9\n100#1:186,3\n100#1:178,6\n63#1:191\n63#1:192,2\n103#1:194\n103#1:195\n*E\n"})
public final class e {
    static final /* synthetic */ KProperty<Object>[] a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, "gradientAlpha", "getGradientAlpha(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1))};

    @NotNull
    private static final f0<Float> b = new f0<>("GradientAlpha", (Function2) null, 2, (DefaultConstructorMarker) null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.components.molecules.VistaBottomNavigationKt$VistaBottomNavigation$1$1", f = "VistaBottomNavigation.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ a0.b<Float, o> p;
        final /* synthetic */ boolean q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0.b<Float, o> bVar, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = bVar;
            this.q = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, o> bVar = this.p;
                Float fBoxFloat = Boxing.boxFloat(this.q ? 1.0f : 0.0f);
                v2 v2VarL = l.l(100, 0, (e0) null, 6, (Object) null);
                this.o = 1;
                if (a0.b.g(bVar, fBoxFloat, v2VarL, (Object) null, (Function1) null, this, 12, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02df  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:105:0x0312  */
    /* JADX WARN: Code duplicated, block: B:107:0x0317  */
    /* JADX WARN: Code duplicated, block: B:110:0x0322  */
    /* JADX WARN: Code duplicated, block: B:111:0x032e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x010d  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0117  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:76:0x013d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x015e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0232  */
    /* JADX WARN: Code duplicated, block: B:85:0x0243  */
    /* JADX WARN: Code duplicated, block: B:88:0x0273  */
    /* JADX WARN: Code duplicated, block: B:90:0x0279  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c0  */
    public static final void e(@NotNull final VistaNavigationBarModel vistaNavigationBarModel, @Nullable androidx.compose.ui.e eVar, boolean z, @Nullable m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        androidx.compose.ui.e eVar3;
        final boolean z4;
        w3 w3VarC;
        Function2 function2;
        NavigationBarTheme navigationBar;
        int iR1;
        int iC;
        Object objN;
        m.a aVar;
        final z1 z1Var;
        Object objN2;
        final a0.b bVar;
        boolean z5;
        boolean z6;
        Object objN3;
        androidx.compose.ui.e eVarB;
        Object objN4;
        boolean zP;
        Object objN5;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        float f;
        float fCoerceIn;
        float f2;
        Intrinsics.checkNotNullParameter(vistaNavigationBarModel, "model");
        m mVarA2 = mVar.A(59254074);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(vistaNavigationBarModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (mVarA2.t(z2)) {
                        i5 = CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA2.e(z3, i3 & 1)) {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (w.P()) {
                        w.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
                    }
                    navigationBar = ((ComponentThemes) mVarA2.l(n1.j.o())).getNavigationBar();
                    if (navigationBar == null) {
                        if (w.P()) {
                            w.X();
                        }
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            return;
                        }
                        final androidx.compose.ui.e eVar4 = eVar3;
                        final boolean z7 = z2;
                        function2 = new Function2() { // from class: ok.a
                            public final Object invoke(Object obj, Object obj2) {
                                return e.f(vistaNavigationBarModel, eVar4, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        };
                    } else {
                        x3.d dVar = (x3.d) mVarA2.l(g1.f());
                        float fH = x3.h.h(8);
                        iR1 = dVar.r1(fH);
                        iC = c4.d(u3.a, mVarA2, 6).c(dVar);
                        objN = mVarA2.N();
                        aVar = m.a;
                        if (objN == aVar.a()) {
                            objN = e4.a(0);
                            mVarA2.G(objN);
                        }
                        z1Var = (z1) objN;
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            if (z2) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            objN2 = a0.c.b(f2, 0.0f, 2, (Object) null);
                            mVarA2.G(objN2);
                        }
                        bVar = (a0.b) objN2;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        boolean zP2 = mVarA2.P(bVar);
                        if ((i3 & 896) == 256) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z5 | zP2;
                        objN3 = mVarA2.N();
                        if (z6 || objN3 == aVar.a()) {
                            objN3 = new a(bVar, z2, null);
                            mVarA2.G(objN3);
                        }
                        z0.g(boolValueOf, (Function2) objN3, mVarA2, (i3 >> 6) & 14);
                        if (((Number) bVar.n()).floatValue() > 0.0f) {
                            if (h(z1Var) > 0) {
                                f = 0.0f;
                                fCoerceIn = RangesKt.coerceIn((iR1 + (((h(z1Var) - iR1) - iC) * 0.25f)) / h(z1Var), 0.0f, 1.0f);
                            } else {
                                f = 0.0f;
                                fCoerceIn = 0.3f;
                            }
                            eVarB = androidx.compose.foundation.h.b(androidx.compose.ui.e.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.m(i0.q(navigationBar.a().get(0).getColor(), i0.t(navigationBar.a().get(0).getColor()) * ((Number) bVar.n()).floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
                        } else {
                            eVarB = androidx.compose.ui.e.a;
                        }
                        androidx.compose.ui.e eVarH = i3.h(eVar3, 0.0f, 1, (Object) null);
                        objN4 = mVarA2.N();
                        if (objN4 == aVar.a()) {
                            objN4 = new Function1() { // from class: ok.b
                                public final Object invoke(Object obj) {
                                    return e.j(z1Var, (r) obj);
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarR = p2.r(a4.b(s.a(eVarH, (Function1) objN4).then(eVarB)), 0.0f, fH, 0.0f, 0.0f, 13, (Object) null);
                        zP = mVarA2.P(bVar);
                        objN5 = mVarA2.N();
                        if (zP || objN5 == aVar.a()) {
                            objN5 = new Function1() { // from class: ok.c
                                public final Object invoke(Object obj) {
                                    return e.k(bVar, (g0) obj);
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        androidx.compose.ui.e eVarF = u.f(eVarR, false, (Function1) objN5, 1, (Object) null);
                        d0 d0VarI = q.i(b2.e.a.e(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarF);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                        j.e(vistaNavigationBarModel, mVarA2, i3 & 14);
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                    }
                    w3VarC.a(function2);
                }
                mVarA2.n();
                eVar3 = eVar2;
                z4 = z2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar5 = eVar3;
                    function2 = new Function2() { // from class: ok.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.g(vistaNavigationBarModel, eVar5, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3VarC.a(function2);
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (w.P()) {
                    w.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
                }
                navigationBar = ((ComponentThemes) mVarA2.l(n1.j.o())).getNavigationBar();
                if (navigationBar == null) {
                    if (w.P()) {
                        w.X();
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        return;
                    }
                    final androidx.compose.ui.e eVar6 = eVar3;
                    final boolean z8 = z2;
                    function2 = new Function2() { // from class: ok.a
                        public final Object invoke(Object obj, Object obj2) {
                            return e.f(vistaNavigationBarModel, eVar6, z8, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    x3.d dVar2 = (x3.d) mVarA2.l(g1.f());
                    float fH2 = x3.h.h(8);
                    iR1 = dVar2.r1(fH2);
                    iC = c4.d(u3.a, mVarA2, 6).c(dVar2);
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = e4.a(0);
                        mVarA2.G(objN);
                    }
                    z1Var = (z1) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objN2 = a0.c.b(f2, 0.0f, 2, (Object) null);
                        mVarA2.G(objN2);
                    }
                    bVar = (a0.b) objN2;
                    Boolean boolValueOf2 = Boolean.valueOf(z2);
                    boolean zP3 = mVarA2.P(bVar);
                    if ((i3 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zP3;
                    objN3 = mVarA2.N();
                    if (z6) {
                        objN3 = new a(bVar, z2, null);
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new a(bVar, z2, null);
                        mVarA2.G(objN3);
                    }
                    z0.g(boolValueOf2, (Function2) objN3, mVarA2, (i3 >> 6) & 14);
                    if (((Number) bVar.n()).floatValue() > 0.0f) {
                        if (h(z1Var) > 0) {
                            f = 0.0f;
                            fCoerceIn = RangesKt.coerceIn((iR1 + (((h(z1Var) - iR1) - iC) * 0.25f)) / h(z1Var), 0.0f, 1.0f);
                        } else {
                            f = 0.0f;
                            fCoerceIn = 0.3f;
                        }
                        eVarB = androidx.compose.foundation.h.b(androidx.compose.ui.e.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.m(i0.q(navigationBar.a().get(0).getColor(), i0.t(navigationBar.a().get(0).getColor()) * ((Number) bVar.n()).floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
                    } else {
                        eVarB = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarH2 = i3.h(eVar3, 0.0f, 1, (Object) null);
                    objN4 = mVarA2.N();
                    if (objN4 == aVar.a()) {
                        objN4 = new Function1() { // from class: ok.b
                            public final Object invoke(Object obj) {
                                return e.j(z1Var, (r) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarR2 = p2.r(a4.b(s.a(eVarH2, (Function1) objN4).then(eVarB)), 0.0f, fH2, 0.0f, 0.0f, 13, (Object) null);
                    zP = mVarA2.P(bVar);
                    objN5 = mVarA2.N();
                    if (zP) {
                        objN5 = new Function1() { // from class: ok.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (g0) obj);
                            }
                        };
                        mVarA2.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: ok.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (g0) obj);
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    androidx.compose.ui.e eVarF2 = u.f(eVarR2, false, (Function1) objN5, 1, (Object) null);
                    d0 d0VarI2 = q.i(b2.e.a.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarF2);
                    z2.g.a aVar3 = z2.g.k0;
                    function0A = aVar3.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI2, aVar3.e());
                    z4.b(mVarA, i0VarF2, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar3.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                    j.e(vistaNavigationBarModel, mVarA2, i3 & 14);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                }
                w3VarC.a(function2);
            }
            mVarA2.n();
            eVar3 = eVar2;
            z4 = z2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar7 = eVar3;
                function2 = new Function2() { // from class: ok.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(vistaNavigationBarModel, eVar7, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3VarC.a(function2);
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (mVarA2.t(z2)) {
                    i5 = CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (w.P()) {
                    w.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
                }
                navigationBar = ((ComponentThemes) mVarA2.l(n1.j.o())).getNavigationBar();
                if (navigationBar == null) {
                    if (w.P()) {
                        w.X();
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        return;
                    }
                    final androidx.compose.ui.e eVar8 = eVar3;
                    final boolean z9 = z2;
                    function2 = new Function2() { // from class: ok.a
                        public final Object invoke(Object obj, Object obj2) {
                            return e.f(vistaNavigationBarModel, eVar8, z9, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    x3.d dVar3 = (x3.d) mVarA2.l(g1.f());
                    float fH3 = x3.h.h(8);
                    iR1 = dVar3.r1(fH3);
                    iC = c4.d(u3.a, mVarA2, 6).c(dVar3);
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = e4.a(0);
                        mVarA2.G(objN);
                    }
                    z1Var = (z1) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objN2 = a0.c.b(f2, 0.0f, 2, (Object) null);
                        mVarA2.G(objN2);
                    }
                    bVar = (a0.b) objN2;
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    boolean zP4 = mVarA2.P(bVar);
                    if ((i3 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zP4;
                    objN3 = mVarA2.N();
                    if (z6) {
                        objN3 = new a(bVar, z2, null);
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new a(bVar, z2, null);
                        mVarA2.G(objN3);
                    }
                    z0.g(boolValueOf3, (Function2) objN3, mVarA2, (i3 >> 6) & 14);
                    if (((Number) bVar.n()).floatValue() > 0.0f) {
                        if (h(z1Var) > 0) {
                            f = 0.0f;
                            fCoerceIn = RangesKt.coerceIn((iR1 + (((h(z1Var) - iR1) - iC) * 0.25f)) / h(z1Var), 0.0f, 1.0f);
                        } else {
                            f = 0.0f;
                            fCoerceIn = 0.3f;
                        }
                        eVarB = androidx.compose.foundation.h.b(androidx.compose.ui.e.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.m(i0.q(navigationBar.a().get(0).getColor(), i0.t(navigationBar.a().get(0).getColor()) * ((Number) bVar.n()).floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
                    } else {
                        eVarB = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarH3 = i3.h(eVar3, 0.0f, 1, (Object) null);
                    objN4 = mVarA2.N();
                    if (objN4 == aVar.a()) {
                        objN4 = new Function1() { // from class: ok.b
                            public final Object invoke(Object obj) {
                                return e.j(z1Var, (r) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarR3 = p2.r(a4.b(s.a(eVarH3, (Function1) objN4).then(eVarB)), 0.0f, fH3, 0.0f, 0.0f, 13, (Object) null);
                    zP = mVarA2.P(bVar);
                    objN5 = mVarA2.N();
                    if (zP) {
                        objN5 = new Function1() { // from class: ok.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (g0) obj);
                            }
                        };
                        mVarA2.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: ok.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (g0) obj);
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    androidx.compose.ui.e eVarF3 = u.f(eVarR3, false, (Function1) objN5, 1, (Object) null);
                    d0 d0VarI3 = q.i(b2.e.a.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarF3);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI3, aVar4.e());
                    z4.b(mVarA, i0VarF3, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar4.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                    j.e(vistaNavigationBarModel, mVarA2, i3 & 14);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                }
                w3VarC.a(function2);
            }
            mVarA2.n();
            eVar3 = eVar2;
            z4 = z2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar9 = eVar3;
                function2 = new Function2() { // from class: ok.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(vistaNavigationBarModel, eVar9, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3VarC.a(function2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA2.e(z3, i3 & 1)) {
            if (i6 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                z2 = true;
            }
            if (w.P()) {
                w.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
            }
            navigationBar = ((ComponentThemes) mVarA2.l(n1.j.o())).getNavigationBar();
            if (navigationBar == null) {
                if (w.P()) {
                    w.X();
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    return;
                }
                final androidx.compose.ui.e eVar10 = eVar3;
                final boolean z10 = z2;
                function2 = new Function2() { // from class: ok.a
                    public final Object invoke(Object obj, Object obj2) {
                        return e.f(vistaNavigationBarModel, eVar10, z10, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                };
            } else {
                x3.d dVar4 = (x3.d) mVarA2.l(g1.f());
                float fH4 = x3.h.h(8);
                iR1 = dVar4.r1(fH4);
                iC = c4.d(u3.a, mVarA2, 6).c(dVar4);
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = e4.a(0);
                    mVarA2.G(objN);
                }
                z1Var = (z1) objN;
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    if (z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objN2 = a0.c.b(f2, 0.0f, 2, (Object) null);
                    mVarA2.G(objN2);
                }
                bVar = (a0.b) objN2;
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                boolean zP5 = mVarA2.P(bVar);
                if ((i3 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zP5;
                objN3 = mVarA2.N();
                if (z6) {
                    objN3 = new a(bVar, z2, null);
                    mVarA2.G(objN3);
                } else {
                    objN3 = new a(bVar, z2, null);
                    mVarA2.G(objN3);
                }
                z0.g(boolValueOf4, (Function2) objN3, mVarA2, (i3 >> 6) & 14);
                if (((Number) bVar.n()).floatValue() > 0.0f) {
                    if (h(z1Var) > 0) {
                        f = 0.0f;
                        fCoerceIn = RangesKt.coerceIn((iR1 + (((h(z1Var) - iR1) - iC) * 0.25f)) / h(z1Var), 0.0f, 1.0f);
                    } else {
                        f = 0.0f;
                        fCoerceIn = 0.3f;
                    }
                    eVarB = androidx.compose.foundation.h.b(androidx.compose.ui.e.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.m(i0.q(navigationBar.a().get(0).getColor(), i0.t(navigationBar.a().get(0).getColor()) * ((Number) bVar.n()).floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.m(i0.q(navigationBar.a().get(1).getColor(), ((Number) bVar.n()).floatValue() * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
                } else {
                    eVarB = androidx.compose.ui.e.a;
                }
                androidx.compose.ui.e eVarH4 = i3.h(eVar3, 0.0f, 1, (Object) null);
                objN4 = mVarA2.N();
                if (objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: ok.b
                        public final Object invoke(Object obj) {
                            return e.j(z1Var, (r) obj);
                        }
                    };
                    mVarA2.G(objN4);
                }
                androidx.compose.ui.e eVarR4 = p2.r(a4.b(s.a(eVarH4, (Function1) objN4).then(eVarB)), 0.0f, fH4, 0.0f, 0.0f, 13, (Object) null);
                zP = mVarA2.P(bVar);
                objN5 = mVarA2.N();
                if (zP) {
                    objN5 = new Function1() { // from class: ok.c
                        public final Object invoke(Object obj) {
                            return e.k(bVar, (g0) obj);
                        }
                    };
                    mVarA2.G(objN5);
                } else {
                    objN5 = new Function1() { // from class: ok.c
                        public final Object invoke(Object obj) {
                            return e.k(bVar, (g0) obj);
                        }
                    };
                    mVarA2.G(objN5);
                }
                androidx.compose.ui.e eVarF4 = u.f(eVarR4, false, (Function1) objN5, 1, (Object) null);
                d0 d0VarI4 = q.i(b2.e.a.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarF4);
                z2.g.a aVar5 = z2.g.k0;
                function0A = aVar5.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI4, aVar5.e());
                z4.b(mVarA, i0VarF4, aVar5.g());
                function2B = aVar5.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar5.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
                j.e(vistaNavigationBarModel, mVarA2, i3 & 14);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            }
            w3VarC.a(function2);
        }
        mVarA2.n();
        eVar3 = eVar2;
        z4 = z2;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar11 = eVar3;
            function2 = new Function2() { // from class: ok.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.g(vistaNavigationBarModel, eVar11, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(VistaNavigationBarModel vistaNavigationBarModel, androidx.compose.ui.e eVar, boolean z, int i, int i2, m mVar, int i3) {
        e(vistaNavigationBarModel, eVar, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(VistaNavigationBarModel vistaNavigationBarModel, androidx.compose.ui.e eVar, boolean z, int i, int i2, m mVar, int i3) {
        e(vistaNavigationBarModel, eVar, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final int h(z1 z1Var) {
        return z1Var.c();
    }

    private static final void i(z1 z1Var, int i) {
        z1Var.f(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(z1 z1Var, r rVar) {
        i(z1Var, (int) (rVar.j() & 4294967295L));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(a0.b bVar, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.w0(g0Var, "vistaBottomNavigation");
        l(g0Var, ((Number) bVar.n()).floatValue());
        return Unit.INSTANCE;
    }

    public static final void l(@NotNull g0 g0Var, float f) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        b.f(g0Var, a[0], Float.valueOf(f));
    }
}
