package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.b;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.n3;
import com.baidu.location.LocationConst;
import e2.e;
import e2.g;
import g2.c;
import g2.f;
import g3.TextLayoutResult;
import g3.x2;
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
import l3.TextFieldValue;
import l3.i0;
import p008k1.Function0;
import y0.y;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lo0/s2;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Ll3/t0;", "value", "Ll3/i0;", "offsetMapping", "Landroidx/compose/ui/graphics/a0;", "cursorBrush", "", "enabled", "a", "(Landroidx/compose/ui/Modifier;Lo0/s2;Ll3/t0;Ll3/i0;Landroidx/compose/ui/graphics/a0;Z)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o3 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldCursor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt$cursor$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,103:1\n75#2:104\n75#2:112\n1282#3,6:105\n1282#3,6:113\n1282#3,6:119\n640#4:111\n57#5:125\n60#6:126\n53#6,3:129\n53#6,3:133\n22#7:127\n30#8:128\n30#8:132\n*S KotlinDebug\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt$cursor$1\n*L\n47#1:104\n55#1:112\n48#1:105,6\n59#1:113,6\n62#1:119,6\n50#1:111\n77#1:125\n77#1:126\n89#1:129,3\n90#1:133,3\n77#1:127\n89#1:128\n90#1:132\n*E\n"})
    static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0 f20252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s2 f20253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f20254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i0 f20255d;

        /* JADX INFO: renamed from: o0.o3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
        static final class C0255a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20256j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ y f20257k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0255a(y yVar, Continuation<? super C0255a> continuation) {
                super(2, continuation);
                this.f20257k = yVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0255a(this.f20257k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f20256j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    y yVar = this.f20257k;
                    this.f20256j = 1;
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
            this.f20252a = a0Var;
            this.f20253b = s2Var;
            this.f20254c = textFieldValue;
            this.f20255d = i0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(y yVar, i0 i0Var, TextFieldValue textFieldValue, s2 s2Var, a0 a0Var, c cVar) {
            g gVar;
            TextLayoutResult value;
            cVar.M0();
            float fD = yVar.d();
            if (fD != 0.0f) {
                int iB = i0Var.b(x2.n(textFieldValue.getSelection()));
                z4 z4VarN = s2Var.n();
                if (z4VarN == null || (value = z4VarN.getValue()) == null || (gVar = value.e(iB)) == null) {
                    gVar = new g(0.0f, 0.0f, 0.0f, 0.0f);
                }
                float fCoerceAtLeast = RangesKt.coerceAtLeast((float) Math.floor(cVar.V1(p3.a())), 1.0f);
                float f6 = fCoerceAtLeast / 2;
                float fCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(gVar.getLeft() + f6, Float.intBitsToFloat((int) (cVar.b() >> 32)) - f6), f6);
                float fFloor = ((int) fCoerceAtLeast) % 2 == 1 ? ((float) Math.floor(fCoerceAtLeast2)) + 0.5f : (float) Math.rint(fCoerceAtLeast2);
                f.x0(cVar, a0Var, e.e((((long) Float.floatToRawIntBits(gVar.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), e.e((((long) Float.floatToRawIntBits(gVar.getBottom())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), fCoerceAtLeast, 0, null, fD, null, 0, 432, null);
            }
            return Unit.INSTANCE;
        }

        public final Modifier b(Modifier modifier, Composer composer, int i6) {
            Modifier modifierD;
            composer.v(-84507373);
            if (d.P()) {
                d.Y(-84507373, i6, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:46)");
            }
            boolean zBooleanValue = ((Boolean) composer.p(g1.e())).booleanValue();
            boolean zW = composer.w(zBooleanValue);
            Object objO = composer.O();
            if (zW || objO == Composer.INSTANCE.a()) {
                objO = new y(zBooleanValue);
                composer.I(objO);
            }
            final y yVar = (y) objO;
            a0 a0Var = this.f20252a;
            boolean z6 = ((a0Var instanceof SolidColor) && ((SolidColor) a0Var).getValue() == 16) ? false : true;
            if (((n3) composer.p(g1.t())).b() && this.f20253b.h() && x2.h(this.f20254c.getSelection()) && z6) {
                composer.v(-707487962);
                g3.e text = this.f20254c.getText();
                x2 x2VarB = x2.b(this.f20254c.getSelection());
                boolean zR = composer.R(yVar);
                Object objO2 = composer.O();
                if (zR || objO2 == Composer.INSTANCE.a()) {
                    objO2 = new C0255a(yVar, null);
                    composer.I(objO2);
                }
                Function0.f(text, x2VarB, (Function2) objO2, composer, 0);
                boolean zR2 = composer.R(yVar) | composer.R(this.f20255d) | composer.changed(this.f20254c) | composer.R(this.f20253b) | composer.changed(this.f20252a);
                final i0 i0Var = this.f20255d;
                final TextFieldValue textFieldValue = this.f20254c;
                final s2 s2Var = this.f20253b;
                final a0 a0Var2 = this.f20252a;
                Object objO3 = composer.O();
                if (zR2 || objO3 == Composer.INSTANCE.a()) {
                    Object obj = new Function1() { // from class: o0.n3
                        public final Object invoke(Object obj2) {
                            return o3.a.c(yVar, i0Var, textFieldValue, s2Var, a0Var2, (c) obj2);
                        }
                    };
                    composer.I(obj);
                    objO3 = obj;
                }
                modifierD = b.d(modifier, (Function1) objO3);
                composer.t();
            } else {
                composer.v(-705473241);
                composer.t();
                modifierD = Modifier.INSTANCE;
            }
            if (d.P()) {
                d.X();
            }
            composer.t();
            return modifierD;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier a(Modifier modifier, s2 s2Var, TextFieldValue textFieldValue, i0 i0Var, a0 a0Var, boolean z6) {
        return z6 ? androidx.compose.ui.c.c(modifier, null, new a(a0Var, s2Var, textFieldValue, i0Var), 1, null) : modifier;
    }
}
