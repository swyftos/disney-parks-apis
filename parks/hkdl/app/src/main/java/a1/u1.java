package a1;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import g3.TextLayoutResult;
import g3.x2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p008k1.d3;
import p009o0.a3;
import p009o0.k3;
import p009o0.m3;
import p009o0.s2;
import p009o0.z4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "isStartHandle", "Lr3/i;", "direction", "La1/n1;", "manager", "", "b", "(ZLr3/i;La1/n1;Landroidx/compose/runtime/Composer;I)V", "e", "(La1/n1;Z)Z", "Lu3/r;", "magnifierSize", "Le2/e;", "d", "(La1/n1;J)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1348:1\n1282#2,6:1349\n1282#2,6:1355\n1282#2,6:1361\n65#3:1367\n60#4:1368\n85#4:1371\n53#4,3:1373\n22#5:1369\n54#6:1370\n30#7:1372\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n*L\n1251#1:1349,6\n1254#1:1355,6\n1260#1:1361,6\n1311#1:1367\n1311#1:1368\n1331#1:1371\n1341#1:1373,3\n1311#1:1369\n1331#1:1370\n1341#1:1372\n*E\n"})
public final class u1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n1 f309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f310b;

        a(n1 n1Var, boolean z6) {
            this.f309a = n1Var;
            this.f310b = z6;
        }

        @Override // a1.r
        public final long a() {
            return this.f309a.W(this.f310b);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m3 f311a;

        b(m3 m3Var) {
            this.f311a = m3Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(q2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = a3.g(j0Var, this.f311a, continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f312a;

        static {
            int[] iArr = new int[p009o0.y1.values().length];
            try {
                iArr[p009o0.y1.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p009o0.y1.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p009o0.y1.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f312a = iArr;
        }
    }

    public static final void b(final boolean z6, final r3.i iVar, final n1 n1Var, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1344558920);
        if ((i6 & 6) == 0) {
            i7 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.z(iVar.ordinal()) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(n1Var) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1344558920, i7, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1249)");
            }
            int i8 = i7 & 14;
            boolean zChanged = (i8 == 4) | composerD.changed(n1Var);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = n1Var.l0(z6);
                composerD.I(objO);
            }
            m3 m3Var = (m3) objO;
            boolean zR = composerD.R(n1Var) | (i8 == 4);
            Object objO2 = composerD.O();
            if (zR || objO2 == Composer.INSTANCE.a()) {
                objO2 = new a(n1Var, z6);
                composerD.I(objO2);
            }
            r rVar = (r) objO2;
            boolean zM = x2.m(n1Var.k0().getSelection());
            float fV = n1Var.V(z6);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zR2 = composerD.R(m3Var);
            Object objO3 = composerD.O();
            if (zR2 || objO3 == Composer.INSTANCE.a()) {
                objO3 = new b(m3Var);
                composerD.I(objO3);
            }
            g.g(rVar, z6, iVar, zM, 0L, fV, q2.t0.c(companion, m3Var, (PointerInputEventHandler) objO3), composerD, (i7 << 3) & 1008, 16);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: a1.t1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.c(z6, iVar, n1Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(boolean z6, r3.i iVar, n1 n1Var, int i6, Composer composer, int i7) {
        b(z6, iVar, n1Var, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long d(n1 n1Var, long j6) throws NoWhenBranchMatchedException {
        int iN;
        z4 z4VarN;
        k3 textDelegate;
        g3.e text;
        e2.e eVarP = n1Var.P();
        if (eVarP == null) {
            return e2.e.INSTANCE.b();
        }
        long packedValue = eVarP.getPackedValue();
        g3.e eVarI0 = n1Var.i0();
        if (eVarI0 == null || eVarI0.length() == 0) {
            return e2.e.INSTANCE.b();
        }
        p009o0.y1 y1VarR = n1Var.R();
        int i6 = y1VarR == null ? -1 : c.f312a[y1VarR.ordinal()];
        if (i6 == -1) {
            return e2.e.INSTANCE.b();
        }
        if (i6 == 1 || i6 == 2) {
            iN = x2.n(n1Var.k0().getSelection());
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iN = x2.i(n1Var.k0().getSelection());
        }
        s2 state = n1Var.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String();
        if (state == null || (z4VarN = state.n()) == null) {
            return e2.e.INSTANCE.b();
        }
        s2 state2 = n1Var.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String();
        if (state2 == null || (textDelegate = state2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return e2.e.INSTANCE.b();
        }
        int iCoerceIn = RangesKt.coerceIn(n1Var.getOffsetMapping().b(iN), 0, text.length());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (z4VarN.j(packedValue) >> 32));
        TextLayoutResult value = z4VarN.getValue();
        int iQ = value.q(iCoerceIn);
        float fS = value.s(iQ);
        float fT = value.t(iQ);
        float fCoerceIn = RangesKt.coerceIn(fIntBitsToFloat, Math.min(fS, fT), Math.max(fS, fT));
        if (!u3.r.e(j6, u3.r.INSTANCE.a()) && Math.abs(fIntBitsToFloat - fCoerceIn) > ((int) (j6 >> 32)) / 2) {
            return e2.e.INSTANCE.b();
        }
        float fV = value.v(iQ);
        return e2.e.e((((long) Float.floatToRawIntBits(fCoerceIn)) << 32) | (((long) Float.floatToRawIntBits(((value.m(iQ) - fV) / 2) + fV)) & 4294967295L));
    }

    public static final boolean e(n1 n1Var, boolean z6) {
        u2.r rVarM;
        e2.g gVarB;
        s2 state = n1Var.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String();
        if (state == null || (rVarM = state.m()) == null || (gVarB = a1.b(rVarM)) == null) {
            return false;
        }
        return a1.a(gVarB, n1Var.W(z6));
    }
}
