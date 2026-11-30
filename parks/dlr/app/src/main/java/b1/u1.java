package b1;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import j3.TextLayoutResult;
import j3.e3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;
import p009p0.a3;
import p009p0.k3;
import p009p0.m3;
import p009p0.s2;
import p009p0.z4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "isStartHandle", "Lu3/i;", "direction", "Lb1/n1;", "manager", "", "b", "(ZLu3/i;Lb1/n1;Ln1/m;I)V", "e", "(Lb1/n1;Z)Z", "Lx3/r;", "magnifierSize", "Lh2/e;", "d", "(Lb1/n1;J)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1348:1\n1282#2,6:1349\n1282#2,6:1355\n1282#2,6:1361\n65#3:1367\n60#4:1368\n85#4:1371\n53#4,3:1373\n22#5:1369\n54#6:1370\n30#7:1372\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n*L\n1251#1:1349,6\n1254#1:1355,6\n1260#1:1361,6\n1311#1:1367\n1311#1:1368\n1331#1:1371\n1341#1:1373,3\n1311#1:1369\n1331#1:1370\n1341#1:1372\n*E\n"})
public final class u1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n1 f8305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8306b;

        a(n1 n1Var, boolean z5) {
            this.f8305a = n1Var;
            this.f8306b = z5;
        }

        @Override // b1.r
        public final long a() {
            return this.f8305a.W(this.f8306b);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m3 f8307a;

        b(m3 m3Var) {
            this.f8307a = m3Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = a3.g(j0Var, this.f8307a, continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8308a;

        static {
            int[] iArr = new int[p009p0.y1.values().length];
            try {
                iArr[p009p0.y1.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p009p0.y1.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p009p0.y1.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8308a = iArr;
        }
    }

    public static final void b(final boolean z5, @NotNull final u3.i iVar, @NotNull final n1 n1Var, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1344558920);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.w(iVar.ordinal()) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(n1Var) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1344558920, i7, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1249)");
            }
            int i8 = i7 & 14;
            boolean zChanged = (i8 == 4) | mVarA.changed(n1Var);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = n1Var.l0(z5);
                mVarA.G(objN);
            }
            m3 m3Var = (m3) objN;
            boolean zP = mVarA.P(n1Var) | (i8 == 4);
            Object objN2 = mVarA.N();
            if (zP || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new a(n1Var, z5);
                mVarA.G(objN2);
            }
            r rVar = (r) objN2;
            boolean zM = e3.m(n1Var.k0().getSelection());
            float fV = n1Var.V(z5);
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zP2 = mVarA.P(m3Var);
            Object objN3 = mVarA.N();
            if (zP2 || objN3 == p008n1.m.INSTANCE.a()) {
                objN3 = new b(m3Var);
                mVarA.G(objN3);
            }
            g.g(rVar, z5, iVar, zM, 0L, fV, t2.t0.c(companion, m3Var, (PointerInputEventHandler) objN3), mVarA, (i7 << 3) & 1008, 16);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: b1.t1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.c(z5, iVar, n1Var, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(boolean z5, u3.i iVar, n1 n1Var, int i6, p008n1.m mVar, int i7) {
        b(z5, iVar, n1Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long d(@NotNull n1 n1Var, long j6) throws NoWhenBranchMatchedException {
        int iN;
        z4 z4VarN;
        k3 textDelegate;
        j3.e text;
        h2.e eVarP = n1Var.P();
        if (eVarP == null) {
            return h2.e.INSTANCE.b();
        }
        long packedValue = eVarP.getPackedValue();
        j3.e eVarI0 = n1Var.i0();
        if (eVarI0 == null || eVarI0.length() == 0) {
            return h2.e.INSTANCE.b();
        }
        p009p0.y1 y1VarR = n1Var.R();
        int i6 = y1VarR == null ? -1 : c.f8308a[y1VarR.ordinal()];
        if (i6 == -1) {
            return h2.e.INSTANCE.b();
        }
        if (i6 == 1 || i6 == 2) {
            iN = e3.n(n1Var.k0().getSelection());
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iN = e3.i(n1Var.k0().getSelection());
        }
        s2 state = n1Var.getState();
        if (state == null || (z4VarN = state.n()) == null) {
            return h2.e.INSTANCE.b();
        }
        s2 state2 = n1Var.getState();
        if (state2 == null || (textDelegate = state2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return h2.e.INSTANCE.b();
        }
        int iCoerceIn = RangesKt.coerceIn(n1Var.getOffsetMapping().originalToTransformed(iN), 0, text.length());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (z4VarN.j(packedValue) >> 32));
        TextLayoutResult value = z4VarN.getValue();
        int iQ = value.q(iCoerceIn);
        float fS = value.s(iQ);
        float fT = value.t(iQ);
        float fCoerceIn = RangesKt.coerceIn(fIntBitsToFloat, Math.min(fS, fT), Math.max(fS, fT));
        if (!x3.r.e(j6, x3.r.INSTANCE.a()) && Math.abs(fIntBitsToFloat - fCoerceIn) > ((int) (j6 >> 32)) / 2) {
            return h2.e.INSTANCE.b();
        }
        float fV = value.v(iQ);
        return h2.e.e((((long) Float.floatToRawIntBits(fCoerceIn)) << 32) | (((long) Float.floatToRawIntBits(((value.m(iQ) - fV) / 2) + fV)) & 4294967295L));
    }

    public static final boolean e(@NotNull n1 n1Var, boolean z5) {
        x2.r rVarM;
        h2.g gVarB;
        s2 state = n1Var.getState();
        if (state == null || (rVarM = state.m()) == null || (gVarB = a1.b(rVarM)) == null) {
            return false;
        }
        return a1.a(gVarB, n1Var.W(z5));
    }
}
