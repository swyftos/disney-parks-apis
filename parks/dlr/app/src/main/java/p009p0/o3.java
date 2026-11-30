package p009p0;

import androidx.compose.ui.draw.b;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.p3;
import h2.g;
import j2.c;
import j2.f;
import j3.TextLayoutResult;
import j3.e3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import o3.TextFieldValue;
import o3.i0;
import org.jetbrains.annotations.NotNull;
import p008n1.Function0;
import p008n1.m;
import p008n1.w;
import z0.y;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "Lp0/s2;", "state", "Lo3/t0;", "value", "Lo3/i0;", "offsetMapping", "Landroidx/compose/ui/graphics/a0;", "cursorBrush", "", "enabled", "a", "(Landroidx/compose/ui/e;Lp0/s2;Lo3/t0;Lo3/i0;Landroidx/compose/ui/graphics/a0;Z)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o3 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldCursor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt$cursor$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,103:1\n75#2:104\n75#2:112\n1282#3,6:105\n1282#3,6:113\n1282#3,6:119\n640#4:111\n57#5:125\n60#6:126\n53#6,3:129\n53#6,3:133\n22#7:127\n30#8:128\n30#8:132\n*S KotlinDebug\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt$cursor$1\n*L\n47#1:104\n55#1:112\n48#1:105,6\n59#1:113,6\n62#1:119,6\n50#1:111\n77#1:125\n77#1:126\n89#1:129,3\n90#1:133,3\n77#1:127\n89#1:128\n90#1:132\n*E\n"})
    static final class a implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0 f20748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s2 f20749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f20750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i0 f20751d;

        /* JADX INFO: renamed from: p0.o3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
        static final class C0247a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f20752o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ y f20753p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0247a(y yVar, Continuation<? super C0247a> continuation) {
                super(2, continuation);
                this.f20753p = yVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0247a(this.f20753p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f20752o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    y yVar = this.f20753p;
                    this.f20752o = 1;
                    if (yVar.f(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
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

        a(a0 a0Var, s2 s2Var, TextFieldValue textFieldValue, i0 i0Var) {
            this.f20748a = a0Var;
            this.f20749b = s2Var;
            this.f20750c = textFieldValue;
            this.f20751d = i0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(y yVar, i0 i0Var, TextFieldValue textFieldValue, s2 s2Var, a0 a0Var, c cVar) {
            g gVar;
            TextLayoutResult value;
            cVar.O0();
            float fD = yVar.d();
            if (fD != 0.0f) {
                int iOriginalToTransformed = i0Var.originalToTransformed(e3.n(textFieldValue.getSelection()));
                z4 z4VarN = s2Var.n();
                if (z4VarN == null || (value = z4VarN.getValue()) == null || (gVar = value.e(iOriginalToTransformed)) == null) {
                    gVar = new g(0.0f, 0.0f, 0.0f, 0.0f);
                }
                float fCoerceAtLeast = RangesKt.coerceAtLeast((float) Math.floor(cVar.T1(p3.a())), 1.0f);
                float f6 = fCoerceAtLeast / 2;
                float fCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(gVar.getLeft() + f6, Float.intBitsToFloat((int) (cVar.b() >> 32)) - f6), f6);
                float fFloor = ((int) fCoerceAtLeast) % 2 == 1 ? ((float) Math.floor(fCoerceAtLeast2)) + 0.5f : (float) Math.rint(fCoerceAtLeast2);
                f.T0(cVar, a0Var, h2.e.e((((long) Float.floatToRawIntBits(gVar.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), h2.e.e((((long) Float.floatToRawIntBits(gVar.getBottom())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), fCoerceAtLeast, 0, null, fD, null, 0, 432, null);
            }
            return Unit.INSTANCE;
        }

        public final e b(e eVar, m mVar, int i6) {
            e eVarD;
            mVar.s(-84507373);
            if (w.P()) {
                w.Y(-84507373, i6, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:46)");
            }
            boolean zBooleanValue = ((Boolean) mVar.l(g1.e())).booleanValue();
            boolean zT = mVar.t(zBooleanValue);
            Object objN = mVar.N();
            if (zT || objN == m.INSTANCE.a()) {
                objN = new y(zBooleanValue);
                mVar.G(objN);
            }
            final y yVar = (y) objN;
            a0 a0Var = this.f20748a;
            boolean z5 = ((a0Var instanceof SolidColor) && ((SolidColor) a0Var).getValue() == 16) ? false : true;
            if (((p3) mVar.l(g1.t())).b() && this.f20749b.h() && e3.h(this.f20750c.getSelection()) && z5) {
                mVar.s(-707487962);
                j3.e text = this.f20750c.getText();
                e3 e3VarB = e3.b(this.f20750c.getSelection());
                boolean zP = mVar.P(yVar);
                Object objN2 = mVar.N();
                if (zP || objN2 == m.INSTANCE.a()) {
                    objN2 = new C0247a(yVar, null);
                    mVar.G(objN2);
                }
                Function0.f(text, e3VarB, (Function2) objN2, mVar, 0);
                boolean zP2 = mVar.P(yVar) | mVar.P(this.f20751d) | mVar.changed(this.f20750c) | mVar.P(this.f20749b) | mVar.changed(this.f20748a);
                final i0 i0Var = this.f20751d;
                final TextFieldValue textFieldValue = this.f20750c;
                final s2 s2Var = this.f20749b;
                final a0 a0Var2 = this.f20748a;
                Object objN3 = mVar.N();
                if (zP2 || objN3 == m.INSTANCE.a()) {
                    Object obj = new Function1() { // from class: p0.n3
                        public final Object invoke(Object obj2) {
                            return o3.a.c(yVar, i0Var, textFieldValue, s2Var, a0Var2, (c) obj2);
                        }
                    };
                    mVar.G(obj);
                    objN3 = obj;
                }
                eVarD = b.d(eVar, (Function1) objN3);
                mVar.q();
            } else {
                mVar.s(-705473241);
                mVar.q();
                eVarD = e.INSTANCE;
            }
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarD;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final e a(@NotNull e eVar, @NotNull s2 s2Var, @NotNull TextFieldValue textFieldValue, @NotNull i0 i0Var, @NotNull a0 a0Var, boolean z5) {
        return z5 ? androidx.compose.ui.c.c(eVar, null, new a(a0Var, s2Var, textFieldValue, i0Var), 1, null) : eVar;
    }
}
