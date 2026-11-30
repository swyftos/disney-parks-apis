package kotlin;

import androidx.compose.foundation.layout.q;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.focus.l;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.platform.g1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.y0;
import p002g3.g0;
import p002g3.u;
import p008n1.e4;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z1;
import p008n1.z4;
import t2.c;
import t2.j0;
import t2.t0;
import x2.d0;
import x2.r;
import x2.s;
import x3.d;
import x3.p;
import z2.g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aN\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u000f\u001a\u00020\u0005*\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c²\u0006\u000e\u0010\u001a\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"", "expanded", "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/e;", "modifier", "Lc1/o2;", "Lkotlin/ExtensionFunctionType;", "content", "j", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lkotlin/Function0;", "", "menuLabel", "v", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Landroidx/compose/ui/e;", "Lx3/p;", "windowBounds", "Lx2/r;", "coordinates", "", "verticalMarginInPx", "onHeightUpdate", "y", "(Lx3/p;Lx2/r;ILkotlin/jvm/functions/Function1;)V", "width", "menuHeight", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ExposedDropdownMenu_androidKt")
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenu_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,671:1\n75#2:672\n1282#3,6:673\n1282#3,6:679\n1282#3,6:686\n1282#3,6:692\n1282#3,6:698\n1282#3,6:704\n1282#3,6:710\n1282#3,6:757\n1282#3,6:763\n1#4:685\n70#5:716\n67#5,9:717\n77#5:756\n79#6,6:726\n86#6,3:741\n89#6,2:750\n93#6:755\n347#7,9:732\n356#7,3:752\n4206#8,6:744\n78#9:769\n111#9,2:770\n78#9:772\n111#9,2:773\n54#10:775\n85#11:776\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenu_androidKt\n*L\n96#1:672\n98#1:673,6\n99#1:679,6\n101#1:686,6\n104#1:692,6\n117#1:698,6\n121#1:704,6\n133#1:710,6\n141#1:757,6\n143#1:763,6\n119#1:716\n119#1:717,9\n119#1:756\n119#1:726,6\n119#1:741,3\n119#1:750,2\n119#1:755\n119#1:732,9\n119#1:752,3\n119#1:744,6\n98#1:769\n98#1:770,2\n99#1:772\n99#1:773,2\n122#1:775\n122#1:776\n*E\n"})
public final class b3 {

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"c1/b3$a", "Lc1/o2;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends o2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f8524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z1 f8525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z1 f8526c;

        a(d dVar, z1 z1Var, z1 z1Var2) {
            this.f8524a = dVar;
            this.f8525b = z1Var;
            this.f8526c = z1Var2;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f8527a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$1$1", f = "ExposedDropdownMenu.kt", i = {0}, l = {450, 451}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8528o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f8529p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f8530q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8530q = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8530q, continuation);
                aVar.f8529p = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
            
                if (r11 == r0) goto L16;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.f8528o
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L24
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.throwOnFailure(r11)
                    r7 = r10
                    goto L4c
                L13:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1b:
                    java.lang.Object r1 = r10.f8529p
                    t2.c r1 = (t2.c) r1
                    kotlin.ResultKt.throwOnFailure(r11)
                    r7 = r10
                    goto L3e
                L24:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = r10.f8529p
                    r4 = r11
                    t2.c r4 = (t2.c) r4
                    t2.q r6 = t2.q.Initial
                    r10.f8529p = r4
                    r10.f8528o = r3
                    r5 = 0
                    r8 = 1
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = p001d0.e2.f(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L3d
                    goto L4b
                L3d:
                    r1 = r4
                L3e:
                    t2.q r10 = t2.q.Initial
                    r11 = 0
                    r7.f8529p = r11
                    r7.f8528o = r2
                    java.lang.Object r11 = p001d0.e2.s(r1, r10, r7)
                    if (r11 != r0) goto L4c
                L4b:
                    return r0
                L4c:
                    t2.a0 r11 = (t2.PointerInputChange) r11
                    if (r11 == 0) goto L55
                    kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r7.f8530q
                    r10.invoke()
                L55:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: c1.b3.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(Function0<Unit> function0) {
            this.f8527a = function0;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objD = y0.d(j0Var, new a(this.f8527a, null), continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0208  */
    /* JADX WARN: Code duplicated, block: B:106:0x0230  */
    /* JADX WARN: Code duplicated, block: B:107:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x023f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0267  */
    /* JADX WARN: Code duplicated, block: B:120:0x027b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0281  */
    /* JADX WARN: Code duplicated, block: B:125:0x028a  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:71:0x011d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    /* JADX WARN: Code duplicated, block: B:82:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0177  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:91:0x0187  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d9  */
    public static final void j(final boolean z5, @NotNull final Function1<? super Boolean, Unit> function1, @Nullable e eVar, @NotNull final Function3<? super o2, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        boolean z6;
        w3 w3VarC;
        d dVar;
        final ta taVarH;
        Object objN;
        m.Companion companion;
        final z1 z1Var;
        Object objN2;
        final z1 z1Var2;
        final int iR1;
        Object objN3;
        final z2.z1 z1Var3;
        boolean zChanged;
        Object objN4;
        Object objN5;
        final k kVar;
        boolean zP;
        Object obj;
        final ta taVar;
        final int i10;
        final z1 z1Var4;
        boolean z7;
        int i11;
        boolean z8;
        boolean z9;
        Object objN6;
        int iA;
        Function0<g> function0A;
        m mVarA;
        Function2<g, Integer, Unit> function2B;
        boolean z10;
        Object objN7;
        boolean zP2;
        Object objN8;
        m mVarA2 = mVar.A(-1337700255);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i12 = i7 & 4;
        if (i12 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA2.P(function3)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                if (i12 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (w.P()) {
                    w.Y(-1337700255, i8, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:94)");
                }
                dVar = (d) mVarA2.l(g1.f());
                taVarH = r2.h(mVarA2, 0);
                objN = mVarA2.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = e4.a(0);
                    mVarA2.G(objN);
                }
                z1Var = (z1) objN;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = e4.a(0);
                    mVarA2.G(objN2);
                }
                z1Var2 = (z1) objN2;
                iR1 = dVar.r1(i4.n());
                objN3 = mVarA2.N();
                if (objN3 == companion.a()) {
                    objN3 = new z2.z1();
                    mVarA2.G(objN3);
                }
                z1Var3 = (z2.z1) objN3;
                zChanged = mVarA2.changed(dVar) | mVarA2.w(t(z1Var2)) | mVarA2.w(k(z1Var));
                objN4 = mVarA2.N();
                if (zChanged || objN4 == companion.a()) {
                    objN4 = new a(dVar, z1Var2, z1Var);
                    mVarA2.G(objN4);
                }
                a aVar = (a) objN4;
                objN5 = mVarA2.N();
                if (objN5 == companion.a()) {
                    objN5 = new k();
                    mVarA2.G(objN5);
                }
                kVar = (k) objN5;
                zP = mVarA2.P(z1Var3) | mVarA2.P(taVarH) | mVarA2.w(iR1);
                Object objN9 = mVarA2.N();
                if (!zP || objN9 == companion.a()) {
                    obj = new Function1() { // from class: c1.s2
                        public final Object invoke(Object obj2) {
                            return b3.l(z1Var3, taVarH, iR1, z1Var, z1Var2, (r) obj2);
                        }
                    };
                    taVar = taVarH;
                    i10 = iR1;
                    z1Var4 = z1Var2;
                    mVarA2.G(obj);
                } else {
                    z1Var4 = z1Var2;
                    obj = objN9;
                    taVar = taVarH;
                    i10 = iR1;
                }
                e eVarA = o.a(eVar2, (Function1) obj);
                if ((i8 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                i11 = i8 & 14;
                int i13 = i8;
                if (i11 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | z7;
                objN6 = mVarA2.N();
                if (z9 || objN6 == companion.a()) {
                    objN6 = new Function0() { // from class: c1.t2
                        public final Object invoke() {
                            return b3.n(function1, z5);
                        }
                    };
                    mVarA2.G(objN6);
                }
                e eVarA2 = l.a(v(eVarA, (Function0) objN6, r7.a(q7.INSTANCE.d(), mVarA2, 6)), kVar);
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                iA = h.a(mVarA2, 0);
                i0 i0VarF = mVarA2.f();
                e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA2);
                g.Companion companion2 = g.INSTANCE;
                function0A = companion2.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                e eVar3 = eVar2;
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                function3.invoke(aVar, mVarA2, Integer.valueOf((i13 >> 6) & 112));
                mVarA2.i();
                if (i11 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objN7 = mVarA2.N();
                if (z10 || objN7 == companion.a()) {
                    objN7 = new Function0() { // from class: c1.u2
                        public final Object invoke() {
                            return b3.o(z5, kVar);
                        }
                    };
                    mVarA2.G(objN7);
                }
                p008n1.Function0.i((Function0) objN7, mVarA2, 0);
                zP2 = mVarA2.P(taVar) | mVarA2.P(z1Var3) | mVarA2.w(i10);
                objN8 = mVarA2.N();
                if (zP2 || objN8 == companion.a()) {
                    objN8 = new Function0() { // from class: c1.v2
                        public final Object invoke() {
                            return b3.q(taVar, z1Var3, i10, z1Var4);
                        }
                    };
                    mVarA2.G(objN8);
                }
                r2.c((Function0) objN8, mVarA2, 0);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
            } else {
                mVarA2.n();
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final e eVar4 = eVar2;
                w3VarC.a(new Function2() { // from class: c1.w2
                    public final Object invoke(Object obj2, Object obj3) {
                        return b3.s(z5, function1, eVar4, function3, i6, i7, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA2.P(function3)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA2.e(z6, i8 & 1)) {
            if (i12 != 0) {
                eVar2 = e.INSTANCE;
            }
            if (w.P()) {
                w.Y(-1337700255, i8, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:94)");
            }
            dVar = (d) mVarA2.l(g1.f());
            taVarH = r2.h(mVarA2, 0);
            objN = mVarA2.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = e4.a(0);
                mVarA2.G(objN);
            }
            z1Var = (z1) objN;
            objN2 = mVarA2.N();
            if (objN2 == companion.a()) {
                objN2 = e4.a(0);
                mVarA2.G(objN2);
            }
            z1Var2 = (z1) objN2;
            iR1 = dVar.r1(i4.n());
            objN3 = mVarA2.N();
            if (objN3 == companion.a()) {
                objN3 = new z2.z1();
                mVarA2.G(objN3);
            }
            z1Var3 = (z2.z1) objN3;
            zChanged = mVarA2.changed(dVar) | mVarA2.w(t(z1Var2)) | mVarA2.w(k(z1Var));
            objN4 = mVarA2.N();
            if (zChanged) {
                objN4 = new a(dVar, z1Var2, z1Var);
                mVarA2.G(objN4);
            } else {
                objN4 = new a(dVar, z1Var2, z1Var);
                mVarA2.G(objN4);
            }
            a aVar2 = (a) objN4;
            objN5 = mVarA2.N();
            if (objN5 == companion.a()) {
                objN5 = new k();
                mVarA2.G(objN5);
            }
            kVar = (k) objN5;
            zP = mVarA2.P(z1Var3) | mVarA2.P(taVarH) | mVarA2.w(iR1);
            Object objN10 = mVarA2.N();
            if (zP) {
                obj = new Function1() { // from class: c1.s2
                    public final Object invoke(Object obj2) {
                        return b3.l(z1Var3, taVarH, iR1, z1Var, z1Var2, (r) obj2);
                    }
                };
                taVar = taVarH;
                i10 = iR1;
                z1Var4 = z1Var2;
                mVarA2.G(obj);
            } else {
                obj = new Function1() { // from class: c1.s2
                    public final Object invoke(Object obj2) {
                        return b3.l(z1Var3, taVarH, iR1, z1Var, z1Var2, (r) obj2);
                    }
                };
                taVar = taVarH;
                i10 = iR1;
                z1Var4 = z1Var2;
                mVarA2.G(obj);
            }
            e eVarA3 = o.a(eVar2, (Function1) obj);
            if ((i8 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            i11 = i8 & 14;
            int i14 = i8;
            if (i11 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z8 | z7;
            objN6 = mVarA2.N();
            if (z9) {
                objN6 = new Function0() { // from class: c1.t2
                    public final Object invoke() {
                        return b3.n(function1, z5);
                    }
                };
                mVarA2.G(objN6);
            } else {
                objN6 = new Function0() { // from class: c1.t2
                    public final Object invoke() {
                        return b3.n(function1, z5);
                    }
                };
                mVarA2.G(objN6);
            }
            e eVarA4 = l.a(v(eVarA3, (Function0) objN6, r7.a(q7.INSTANCE.d(), mVarA2, 6)), kVar);
            d0 d0VarI2 = q.i(b2.e.INSTANCE.o(), false);
            iA = h.a(mVarA2, 0);
            i0 i0VarF2 = mVarA2.f();
            e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA4);
            g.Companion companion3 = g.INSTANCE;
            function0A = companion3.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            e eVar5 = eVar2;
            z4.b(mVarA, d0VarI2, companion3.e());
            z4.b(mVarA, i0VarF2, companion3.g());
            function2B = companion3.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion3.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3814a;
            function3.invoke(aVar2, mVarA2, Integer.valueOf((i14 >> 6) & 112));
            mVarA2.i();
            if (i11 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objN7 = mVarA2.N();
            if (z10) {
                objN7 = new Function0() { // from class: c1.u2
                    public final Object invoke() {
                        return b3.o(z5, kVar);
                    }
                };
                mVarA2.G(objN7);
            } else {
                objN7 = new Function0() { // from class: c1.u2
                    public final Object invoke() {
                        return b3.o(z5, kVar);
                    }
                };
                mVarA2.G(objN7);
            }
            p008n1.Function0.i((Function0) objN7, mVarA2, 0);
            zP2 = mVarA2.P(taVar) | mVarA2.P(z1Var3) | mVarA2.w(i10);
            objN8 = mVarA2.N();
            if (zP2) {
                objN8 = new Function0() { // from class: c1.v2
                    public final Object invoke() {
                        return b3.q(taVar, z1Var3, i10, z1Var4);
                    }
                };
                mVarA2.G(objN8);
            } else {
                objN8 = new Function0() { // from class: c1.v2
                    public final Object invoke() {
                        return b3.q(taVar, z1Var3, i10, z1Var4);
                    }
                };
                mVarA2.G(objN8);
            }
            r2.c((Function0) objN8, mVarA2, 0);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar5;
        } else {
            mVarA2.n();
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final e eVar6 = eVar2;
            w3VarC.a(new Function2() { // from class: c1.w2
                public final Object invoke(Object obj2, Object obj3) {
                    return b3.s(z5, function1, eVar6, function3, i6, i7, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final int k(z1 z1Var) {
        return z1Var.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(z2.z1 z1Var, ta taVar, int i6, z1 z1Var2, final z1 z1Var3, r rVar) {
        p(z1Var2, (int) (rVar.a() >> 32));
        z1Var.b(rVar);
        y(taVar.a(), (r) z1Var.a(), i6, new Function1() { // from class: c1.y2
            public final Object invoke(Object obj) {
                return b3.m(z1Var3, ((Integer) obj).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(z1 z1Var, int i6) {
        u(z1Var, i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, boolean z5) {
        function1.invoke(Boolean.valueOf(!z5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z5, k kVar) {
        if (z5) {
            k.g(kVar, 0, 1, null);
        }
        return Unit.INSTANCE;
    }

    private static final void p(z1 z1Var, int i6) {
        z1Var.f(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(ta taVar, z2.z1 z1Var, int i6, final z1 z1Var2) {
        y(taVar.a(), (r) z1Var.a(), i6, new Function1() { // from class: c1.x2
            public final Object invoke(Object obj) {
                return b3.r(z1Var2, ((Integer) obj).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(z1 z1Var, int i6) {
        u(z1Var, i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(boolean z5, Function1 function1, e eVar, Function3 function3, int i6, int i7, m mVar, int i8) {
        j(z5, function1, eVar, function3, mVar, p008n1.b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final int t(z1 z1Var) {
        return z1Var.c();
    }

    private static final void u(z1 z1Var, int i6) {
        z1Var.f(i6);
    }

    private static final e v(e eVar, final Function0<Unit> function0, final String str) {
        return u.f(t0.c(eVar, function0, new b(function0)), false, new Function1() { // from class: c1.z2
            public final Object invoke(Object obj) {
                return b3.w(str, function0, (g0) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String str, final Function0 function0, g0 g0Var) {
        p002g3.d0.f0(g0Var, str);
        p002g3.d0.C(g0Var, null, new Function0() { // from class: c1.a3
            public final Object invoke() {
                return Boolean.valueOf(b3.x(function0));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(Function0 function0) {
        function0.invoke();
        return true;
    }

    private static final void y(p pVar, r rVar, int i6, Function1<? super Integer, Unit> function1) {
        if (rVar == null) {
            return;
        }
        function1.invoke(Integer.valueOf(((int) Math.max(s.c(rVar).getTop() - pVar.getTop(), (pVar.getBottom() - pVar.getTop()) - s.c(rVar).getBottom())) - i6));
    }
}
