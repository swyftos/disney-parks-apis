package vk;

import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.y3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.platform.g1;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.e0;
import d3.f0;
import d3.u;
import k1.c0;
import k1.d3;
import k1.h3;
import k1.k2;
import k1.m1;
import k1.q0;
import k1.q3;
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
import u2.d0;
import u3.r;
import z.l;
import z.o;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"/\u0010\u0018\u001a\u00020\n*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015*\u0004\b\u0016\u0010\u0017¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, d2 = {"Lvk/k;", "model", "Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "showGradient", C4Constants.LogDomain.DEFAULT, "e", "(Lvk/k;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Ld3/e0;", C4Constants.LogDomain.DEFAULT, "b", "Ld3/e0;", "getGradientAlphaKey", "()Ld3/e0;", "GradientAlphaKey", "Ld3/f0;", "<set-?>", "getGradientAlpha", "(Ld3/f0;)F", "l", "(Ld3/f0;F)V", "getGradientAlpha$delegate", "(Ld3/f0;)Ljava/lang/Object;", "gradientAlpha", C4Constants.LogDomain.DEFAULT, "totalHeightPx", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaBottomNavigation.kt\ncom/disney/components/molecules/VistaBottomNavigationKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,116:1\n75#2:117\n75#2:118\n113#3:119\n1#4:120\n1282#5,6:121\n1282#5,6:127\n1282#5,6:133\n1282#5,6:139\n1282#5,6:145\n70#6:151\n68#6,8:152\n77#6:190\n80#7,6:160\n87#7,3:175\n90#7,2:184\n94#7:189\n391#8,9:166\n400#8,3:186\n4360#9,6:178\n78#10:191\n111#10,2:192\n59#11:194\n90#12:195\n*S KotlinDebug\n*F\n+ 1 VistaBottomNavigation.kt\ncom/disney/components/molecules/VistaBottomNavigationKt\n*L\n57#1:117\n59#1:118\n60#1:119\n63#1:121,6\n65#1:127,6\n66#1:133,6\n103#1:139,6\n107#1:145,6\n100#1:151\n100#1:152,8\n100#1:190\n100#1:160,6\n100#1:175,3\n100#1:184,2\n100#1:189\n100#1:166,9\n100#1:186,3\n100#1:178,6\n63#1:191\n63#1:192,2\n103#1:194\n103#1:195\n*E\n"})
public final class e {
    static final /* synthetic */ KProperty<Object>[] a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, "gradientAlpha", "getGradientAlpha(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1))};
    private static final e0<Float> b = new e0<>("GradientAlpha", (Function2) null, 2, (DefaultConstructorMarker) null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.components.molecules.VistaBottomNavigationKt$VistaBottomNavigation$1$1", f = "VistaBottomNavigation.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ z.b<Float, o> k;
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z.b<Float, o> bVar, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = bVar;
            this.l = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.k;
                Float fBoxFloat = Boxing.boxFloat(this.l ? 1.0f : BitmapDescriptorFactory.HUE_RED);
                u2 u2VarL = l.l(100, 0, (z.e0) null, 6, (Object) null);
                this.j = 1;
                if (z.b.f(bVar, fBoxFloat, u2VarL, (Object) null, (Function1) null, this, 12, (Object) null) == coroutine_suspended) {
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
    public static final void e(final VistaNavigationBarModel vistaNavigationBarModel, Modifier modifier, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        Modifier modifier3;
        final boolean z4;
        d3 d3VarF;
        Function2 function2;
        om.e eVarA;
        int iO1;
        int iD;
        Object objO;
        Composer.a aVar;
        final m1 m1Var;
        Object objO2;
        final z.b bVar;
        boolean z5;
        boolean z6;
        Object objO3;
        Modifier modifierB;
        Object objO4;
        boolean zR;
        Object objO5;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        float f;
        float fCoerceIn;
        float f2;
        Intrinsics.checkNotNullParameter(vistaNavigationBarModel, "model");
        Composer composerD = composer.D(59254074);
        if ((i & 6) == 0) {
            i3 = (composerD.R(vistaNavigationBarModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerD.w(z2)) {
                        i5 = 256;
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
                if (composerD.g(z3, i3 & 1)) {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
                    }
                    eVarA = ((om.a) composerD.p(mm.j.o())).a();
                    if (eVarA == null) {
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            return;
                        }
                        final Modifier modifier4 = modifier3;
                        final boolean z7 = z2;
                        function2 = new Function2() { // from class: vk.a
                            public final Object invoke(Object obj, Object obj2) {
                                return e.f(vistaNavigationBarModel, modifier4, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    } else {
                        u3.d dVar = (u3.d) composerD.p(g1.f());
                        float fH = u3.h.h(8);
                        iO1 = dVar.o1(fH);
                        iD = a4.c(s3.a, composerD, 6).d(dVar);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = h3.a(0);
                            composerD.I(objO);
                        }
                        m1Var = (m1) objO;
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            if (z2) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            objO2 = z.c.b(f2, BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                            composerD.I(objO2);
                        }
                        bVar = (z.b) objO2;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        boolean zR2 = composerD.R(bVar);
                        if ((i3 & 896) == 256) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z5 | zR2;
                        objO3 = composerD.O();
                        if (z6 || objO3 == aVar.a()) {
                            objO3 = new a(bVar, z2, null);
                            composerD.I(objO3);
                        }
                        q0.g(boolValueOf, (Function2) objO3, composerD, (i3 >> 6) & 14);
                        if (((Number) bVar.m()).floatValue() > BitmapDescriptorFactory.HUE_RED) {
                            if (h(m1Var) > 0) {
                                f = 0.0f;
                                fCoerceIn = RangesKt.coerceIn((iO1 + (((h(m1Var) - iO1) - iD) * 0.25f)) / h(m1Var), BitmapDescriptorFactory.HUE_RED, 1.0f);
                            } else {
                                f = 0.0f;
                                fCoerceIn = 0.3f;
                            }
                            modifierB = androidx.compose.foundation.h.b(Modifier.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.l(i0.p(((om.d) eVarA.a().get(0)).a(), i0.s(((om.d) eVarA.a().get(0)).a()) * ((Number) bVar.m()).floatValue(), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null)))}, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0, 14, (Object) null), (x1) null, BitmapDescriptorFactory.HUE_RED, 6, (Object) null);
                        } else {
                            modifierB = Modifier.a;
                        }
                        Modifier modifierH = g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        objO4 = composerD.O();
                        if (objO4 == aVar.a()) {
                            objO4 = new Function1() { // from class: vk.b
                                public final Object invoke(Object obj) {
                                    return e.j(m1Var, (r) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Modifier modifierR = o2.r(y3.b(s.a(modifierH, (Function1) objO4).then(modifierB)), BitmapDescriptorFactory.HUE_RED, fH, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                        zR = composerD.R(bVar);
                        objO5 = composerD.O();
                        if (zR || objO5 == aVar.a()) {
                            objO5 = new Function1() { // from class: vk.c
                                public final Object invoke(Object obj) {
                                    return e.k(bVar, (f0) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Modifier modifierF = u.f(modifierR, false, (Function1) objO5, 1, (Object) null);
                        d0 d0VarI = p.i(y1.e.a.e(), false);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
                        w2.g.a aVar2 = w2.g.y0;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI, aVar2.e());
                        q3.b(composerA, c0VarI, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar2.f());
                        v vVar = v.a;
                        j.e(vistaNavigationBarModel, composerD, i3 & 14);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    }
                    d3VarF.a(function2);
                }
                composerD.r();
                modifier3 = modifier2;
                z4 = z2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier5 = modifier3;
                    function2 = new Function2() { // from class: vk.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.g(vistaNavigationBarModel, modifier5, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    d3VarF.a(function2);
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
                }
                eVarA = ((om.a) composerD.p(mm.j.o())).a();
                if (eVarA == null) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        return;
                    }
                    final Modifier modifier6 = modifier3;
                    final boolean z8 = z2;
                    function2 = new Function2() { // from class: vk.a
                        public final Object invoke(Object obj, Object obj2) {
                            return e.f(vistaNavigationBarModel, modifier6, z8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    u3.d dVar2 = (u3.d) composerD.p(g1.f());
                    float fH2 = u3.h.h(8);
                    iO1 = dVar2.o1(fH2);
                    iD = a4.c(s3.a, composerD, 6).d(dVar2);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = h3.a(0);
                        composerD.I(objO);
                    }
                    m1Var = (m1) objO;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objO2 = z.c.b(f2, BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                        composerD.I(objO2);
                    }
                    bVar = (z.b) objO2;
                    Boolean boolValueOf2 = Boolean.valueOf(z2);
                    boolean zR3 = composerD.R(bVar);
                    if ((i3 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zR3;
                    objO3 = composerD.O();
                    if (z6) {
                        objO3 = new a(bVar, z2, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new a(bVar, z2, null);
                        composerD.I(objO3);
                    }
                    q0.g(boolValueOf2, (Function2) objO3, composerD, (i3 >> 6) & 14);
                    if (((Number) bVar.m()).floatValue() > BitmapDescriptorFactory.HUE_RED) {
                        if (h(m1Var) > 0) {
                            f = 0.0f;
                            fCoerceIn = RangesKt.coerceIn((iO1 + (((h(m1Var) - iO1) - iD) * 0.25f)) / h(m1Var), BitmapDescriptorFactory.HUE_RED, 1.0f);
                        } else {
                            f = 0.0f;
                            fCoerceIn = 0.3f;
                        }
                        modifierB = androidx.compose.foundation.h.b(Modifier.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.l(i0.p(((om.d) eVarA.a().get(0)).a(), i0.s(((om.d) eVarA.a().get(0)).a()) * ((Number) bVar.m()).floatValue(), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null)))}, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0, 14, (Object) null), (x1) null, BitmapDescriptorFactory.HUE_RED, 6, (Object) null);
                    } else {
                        modifierB = Modifier.a;
                    }
                    Modifier modifierH2 = g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: vk.b
                            public final Object invoke(Object obj) {
                                return e.j(m1Var, (r) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierR2 = o2.r(y3.b(s.a(modifierH2, (Function1) objO4).then(modifierB)), BitmapDescriptorFactory.HUE_RED, fH2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                    zR = composerD.R(bVar);
                    objO5 = composerD.O();
                    if (zR) {
                        objO5 = new Function1() { // from class: vk.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: vk.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifierF2 = u.f(modifierR2, false, (Function1) objO5, 1, (Object) null);
                    d0 d0VarI2 = p.i(y1.e.a.e(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
                    w2.g.a aVar3 = w2.g.y0;
                    function0A = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI2, aVar3.e());
                    q3.b(composerA, c0VarI2, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar3.f());
                    v vVar2 = v.a;
                    j.e(vistaNavigationBarModel, composerD, i3 & 14);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                }
                d3VarF.a(function2);
            }
            composerD.r();
            modifier3 = modifier2;
            z4 = z2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier7 = modifier3;
                function2 = new Function2() { // from class: vk.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(vistaNavigationBarModel, modifier7, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                d3VarF.a(function2);
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (composerD.w(z2)) {
                    i5 = 256;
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
            if (composerD.g(z3, i3 & 1)) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
                }
                eVarA = ((om.a) composerD.p(mm.j.o())).a();
                if (eVarA == null) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        return;
                    }
                    final Modifier modifier8 = modifier3;
                    final boolean z9 = z2;
                    function2 = new Function2() { // from class: vk.a
                        public final Object invoke(Object obj, Object obj2) {
                            return e.f(vistaNavigationBarModel, modifier8, z9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    u3.d dVar3 = (u3.d) composerD.p(g1.f());
                    float fH3 = u3.h.h(8);
                    iO1 = dVar3.o1(fH3);
                    iD = a4.c(s3.a, composerD, 6).d(dVar3);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = h3.a(0);
                        composerD.I(objO);
                    }
                    m1Var = (m1) objO;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objO2 = z.c.b(f2, BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                        composerD.I(objO2);
                    }
                    bVar = (z.b) objO2;
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    boolean zR4 = composerD.R(bVar);
                    if ((i3 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zR4;
                    objO3 = composerD.O();
                    if (z6) {
                        objO3 = new a(bVar, z2, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new a(bVar, z2, null);
                        composerD.I(objO3);
                    }
                    q0.g(boolValueOf3, (Function2) objO3, composerD, (i3 >> 6) & 14);
                    if (((Number) bVar.m()).floatValue() > BitmapDescriptorFactory.HUE_RED) {
                        if (h(m1Var) > 0) {
                            f = 0.0f;
                            fCoerceIn = RangesKt.coerceIn((iO1 + (((h(m1Var) - iO1) - iD) * 0.25f)) / h(m1Var), BitmapDescriptorFactory.HUE_RED, 1.0f);
                        } else {
                            f = 0.0f;
                            fCoerceIn = 0.3f;
                        }
                        modifierB = androidx.compose.foundation.h.b(Modifier.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.l(i0.p(((om.d) eVarA.a().get(0)).a(), i0.s(((om.d) eVarA.a().get(0)).a()) * ((Number) bVar.m()).floatValue(), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null)))}, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0, 14, (Object) null), (x1) null, BitmapDescriptorFactory.HUE_RED, 6, (Object) null);
                    } else {
                        modifierB = Modifier.a;
                    }
                    Modifier modifierH3 = g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: vk.b
                            public final Object invoke(Object obj) {
                                return e.j(m1Var, (r) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierR3 = o2.r(y3.b(s.a(modifierH3, (Function1) objO4).then(modifierB)), BitmapDescriptorFactory.HUE_RED, fH3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                    zR = composerD.R(bVar);
                    objO5 = composerD.O();
                    if (zR) {
                        objO5 = new Function1() { // from class: vk.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: vk.c
                            public final Object invoke(Object obj) {
                                return e.k(bVar, (f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifierF3 = u.f(modifierR3, false, (Function1) objO5, 1, (Object) null);
                    d0 d0VarI3 = p.i(y1.e.a.e(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierF3);
                    w2.g.a aVar4 = w2.g.y0;
                    function0A = aVar4.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI3, aVar4.e());
                    q3.b(composerA, c0VarI3, aVar4.g());
                    function2B = aVar4.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar4.f());
                    v vVar3 = v.a;
                    j.e(vistaNavigationBarModel, composerD, i3 & 14);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                }
                d3VarF.a(function2);
            }
            composerD.r();
            modifier3 = modifier2;
            z4 = z2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier9 = modifier3;
                function2 = new Function2() { // from class: vk.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(vistaNavigationBarModel, modifier9, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                d3VarF.a(function2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            if (i6 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                z2 = true;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(59254074, i3, -1, "com.disney.components.molecules.VistaBottomNavigation (VistaBottomNavigation.kt:55)");
            }
            eVarA = ((om.a) composerD.p(mm.j.o())).a();
            if (eVarA == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    return;
                }
                final Modifier modifier10 = modifier3;
                final boolean z10 = z2;
                function2 = new Function2() { // from class: vk.a
                    public final Object invoke(Object obj, Object obj2) {
                        return e.f(vistaNavigationBarModel, modifier10, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
            } else {
                u3.d dVar4 = (u3.d) composerD.p(g1.f());
                float fH4 = u3.h.h(8);
                iO1 = dVar4.o1(fH4);
                iD = a4.c(s3.a, composerD, 6).d(dVar4);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = h3.a(0);
                    composerD.I(objO);
                }
                m1Var = (m1) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    if (z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objO2 = z.c.b(f2, BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    composerD.I(objO2);
                }
                bVar = (z.b) objO2;
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                boolean zR5 = composerD.R(bVar);
                if ((i3 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zR5;
                objO3 = composerD.O();
                if (z6) {
                    objO3 = new a(bVar, z2, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new a(bVar, z2, null);
                    composerD.I(objO3);
                }
                q0.g(boolValueOf4, (Function2) objO3, composerD, (i3 >> 6) & 14);
                if (((Number) bVar.m()).floatValue() > BitmapDescriptorFactory.HUE_RED) {
                    if (h(m1Var) > 0) {
                        f = 0.0f;
                        fCoerceIn = RangesKt.coerceIn((iO1 + (((h(m1Var) - iO1) - iD) * 0.25f)) / h(m1Var), BitmapDescriptorFactory.HUE_RED, 1.0f);
                    } else {
                        f = 0.0f;
                        fCoerceIn = 0.3f;
                    }
                    modifierB = androidx.compose.foundation.h.b(Modifier.a, a0.a.j(a0.b, new Pair[]{TuplesKt.to(Float.valueOf(f), i0.l(i0.p(((om.d) eVarA.a().get(0)).a(), i0.s(((om.d) eVarA.a().get(0)).a()) * ((Number) bVar.m()).floatValue(), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(fCoerceIn), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), i0.l(i0.p(((om.d) eVarA.a().get(1)).a(), ((Number) bVar.m()).floatValue() * 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null)))}, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0, 14, (Object) null), (x1) null, BitmapDescriptorFactory.HUE_RED, 6, (Object) null);
                } else {
                    modifierB = Modifier.a;
                }
                Modifier modifierH4 = g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = new Function1() { // from class: vk.b
                        public final Object invoke(Object obj) {
                            return e.j(m1Var, (r) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierR4 = o2.r(y3.b(s.a(modifierH4, (Function1) objO4).then(modifierB)), BitmapDescriptorFactory.HUE_RED, fH4, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                zR = composerD.R(bVar);
                objO5 = composerD.O();
                if (zR) {
                    objO5 = new Function1() { // from class: vk.c
                        public final Object invoke(Object obj) {
                            return e.k(bVar, (f0) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: vk.c
                        public final Object invoke(Object obj) {
                            return e.k(bVar, (f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Modifier modifierF4 = u.f(modifierR4, false, (Function1) objO5, 1, (Object) null);
                d0 d0VarI4 = p.i(y1.e.a.e(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF4);
                w2.g.a aVar5 = w2.g.y0;
                function0A = aVar5.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI4, aVar5.e());
                q3.b(composerA, c0VarI4, aVar5.g());
                function2B = aVar5.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar5.f());
                v vVar4 = v.a;
                j.e(vistaNavigationBarModel, composerD, i3 & 14);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            d3VarF.a(function2);
        }
        composerD.r();
        modifier3 = modifier2;
        z4 = z2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier11 = modifier3;
            function2 = new Function2() { // from class: vk.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.g(vistaNavigationBarModel, modifier11, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(VistaNavigationBarModel vistaNavigationBarModel, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        e(vistaNavigationBarModel, modifier, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(VistaNavigationBarModel vistaNavigationBarModel, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        e(vistaNavigationBarModel, modifier, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final int h(m1 m1Var) {
        return m1Var.c();
    }

    private static final void i(m1 m1Var, int i) {
        m1Var.g(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(m1 m1Var, r rVar) {
        i(m1Var, (int) (rVar.j() & 4294967295L));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(z.b bVar, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.s0(f0Var, "vistaBottomNavigation");
        l(f0Var, ((Number) bVar.m()).floatValue());
        return Unit.INSTANCE;
    }

    public static final void l(f0 f0Var, float f) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        b.f(f0Var, a[0], Float.valueOf(f));
    }
}
