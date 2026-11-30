package p009p0;

import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i1;
import b1.a1;
import j3.SpanStyle;
import j3.TextLayoutResult;
import j3.d3;
import j3.e;
import j3.e3;
import j3.f3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.ImeOptions;
import o3.TextFieldValue;
import o3.TransformedText;
import o3.b1;
import o3.i0;
import o3.j;
import o3.m;
import o3.v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.r;
import x2.s;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lp0/s3;", "", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p0.s3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010#\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$JG\u0010+\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020.H\u0001¢\u0006\u0004\b/\u00100JC\u00109\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\b\u00108\u001a\u0004\u0018\u00010'H\u0001¢\u0006\u0004\b9\u0010:JC\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u000b\u001a\u00020.2\u0006\u00105\u001a\u0002042\u0006\u0010\t\u001a\u00020\b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\b=\u0010>JW\u0010E\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bE\u0010FJW\u0010G\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bG\u0010FJ3\u0010H\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bH\u0010IJ\u001d\u0010M\u001a\u00020K2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lp0/s3$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lj3/e3;", "range", "Lo3/i0;", "offsetMapping", "Lj3/b3;", "textLayoutResult", "Landroidx/compose/ui/graphics/i1;", "paint", "", "e", "(Landroidx/compose/ui/graphics/c0;JLo3/i0;Lj3/b3;Landroidx/compose/ui/graphics/i1;)V", "Lp0/k3;", "textDelegate", "Lx3/b;", "constraints", "Lx3/t;", "layoutDirection", "prevResultText", "Lkotlin/Triple;", "", "f", "(Lp0/k3;JLx3/t;Lj3/b3;)Lkotlin/Triple;", "Lo3/t0;", "value", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "highlightPaint", "Landroidx/compose/ui/graphics/i0;", "selectionBackgroundColor", "d", "(Landroidx/compose/ui/graphics/c0;Lo3/t0;JJLo3/i0;Lj3/b3;Landroidx/compose/ui/graphics/i1;J)V", "Lx2/r;", "layoutCoordinates", "Lo3/b1;", "textInputSession", "", "hasFocus", "g", "(Lo3/t0;Lp0/k3;Lj3/b3;Lx2/r;Lo3/b1;ZLo3/i0;)V", "textFieldValue", "Lp0/z4;", "o", "(Lo3/b1;Lo3/t0;Lo3/i0;Lp0/z4;)V", "", "Lo3/j;", "ops", "Lo3/m;", "editProcessor", "Lkotlin/Function1;", "onValueChange", "session", "j", "(Ljava/util/List;Lo3/m;Lkotlin/jvm/functions/Function1;Lo3/b1;)V", "Lh2/e;", "position", "n", "(JLp0/z4;Lo3/m;Lo3/i0;Lkotlin/jvm/functions/Function1;)V", "Lo3/v0;", "textInputService", "Lo3/u;", "imeOptions", "Lo3/t;", "onImeActionPerformed", "l", "(Lo3/v0;Lo3/t0;Lo3/m;Lo3/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lo3/b1;", "k", "i", "(Lo3/b1;Lo3/m;Lkotlin/jvm/functions/Function1;)V", "compositionRange", "Lo3/c1;", "transformed", "c", "(JLo3/c1;)Lo3/c1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,455:1\n54#2:456\n59#2:458\n85#3:457\n90#3:459\n1#4:460\n640#5:461\n*S KotlinDebug\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n*L\n111#1:456\n111#1:458\n111#1:457\n111#1:459\n150#1:461\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: p0.s3$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0252a implements Function1<e1, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f20943a;

            C0252a(r rVar) {
                this.f20943a = rVar;
            }

            public final void a(float[] fArr) {
                if (this.f20943a.t()) {
                    s.d(this.f20943a).a0(this.f20943a, fArr);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((e1) obj).getValues());
                return Unit.INSTANCE;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void e(c0 canvas, long range, i0 offsetMapping, TextLayoutResult textLayoutResult, i1 paint) {
            int iOriginalToTransformed = offsetMapping.originalToTransformed(e3.l(range));
            int iOriginalToTransformed2 = offsetMapping.originalToTransformed(e3.k(range));
            if (iOriginalToTransformed != iOriginalToTransformed2) {
                canvas.w(textLayoutResult.z(iOriginalToTransformed, iOriginalToTransformed2), paint);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x3.r h(k3 k3Var) {
            return x3.r.b(t3.b(k3Var.getStyle(), k3Var.getDensity(), k3Var.getFontFamilyResolver(), null, 0, 24, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit m(m mVar, Function1 function1, Ref.ObjectRef objectRef, List list) {
            s3.INSTANCE.j(list, mVar, function1, (b1) objectRef.element);
            return Unit.INSTANCE;
        }

        @NotNull
        public final TransformedText c(long compositionRange, @NotNull TransformedText transformed) {
            int iOriginalToTransformed = transformed.getOffsetMapping().originalToTransformed(e3.n(compositionRange));
            int iOriginalToTransformed2 = transformed.getOffsetMapping().originalToTransformed(e3.i(compositionRange));
            int iMin = Math.min(iOriginalToTransformed, iOriginalToTransformed2);
            int iMax = Math.max(iOriginalToTransformed, iOriginalToTransformed2);
            e.b bVar = new e.b(transformed.getText());
            bVar.f(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.INSTANCE.d(), null, null, null, 61439, null), iMin, iMax);
            return new TransformedText(bVar.x(), transformed.getOffsetMapping());
        }

        @JvmStatic
        public final void d(@NotNull c0 canvas, @NotNull TextFieldValue value, long selectionPreviewHighlightRange, long deletionPreviewHighlightRange, @NotNull i0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull i1 highlightPaint, long selectionBackgroundColor) {
            if (!e3.h(selectionPreviewHighlightRange)) {
                highlightPaint.l(selectionBackgroundColor);
                e(canvas, selectionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!e3.h(deletionPreviewHighlightRange)) {
                androidx.compose.ui.graphics.i0 i0VarM = androidx.compose.ui.graphics.i0.m(textLayoutResult.getLayoutInput().getStyle().h());
                if (i0VarM.getValue() == 16) {
                    i0VarM = null;
                }
                long value2 = i0VarM != null ? i0VarM.getValue() : androidx.compose.ui.graphics.i0.INSTANCE.a();
                highlightPaint.l(androidx.compose.ui.graphics.i0.q(value2, androidx.compose.ui.graphics.i0.t(value2) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                e(canvas, deletionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!e3.h(value.getSelection())) {
                highlightPaint.l(selectionBackgroundColor);
                e(canvas, value.getSelection(), offsetMapping, textLayoutResult, highlightPaint);
            }
            d3.f16915a.a(canvas, textLayoutResult);
        }

        @JvmStatic
        @NotNull
        public final Triple<Integer, Integer, TextLayoutResult> f(@NotNull k3 textDelegate, long constraints, @NotNull t layoutDirection, @Nullable TextLayoutResult prevResultText) {
            TextLayoutResult textLayoutResultL = textDelegate.l(constraints, layoutDirection, prevResultText);
            return new Triple<>(Integer.valueOf((int) (textLayoutResultL.getSize() >> 32)), Integer.valueOf((int) (textLayoutResultL.getSize() & 4294967295L)), textLayoutResultL);
        }

        @JvmStatic
        public final void g(@NotNull TextFieldValue value, @NotNull final k3 textDelegate, @NotNull TextLayoutResult textLayoutResult, @NotNull r layoutCoordinates, @NotNull b1 textInputSession, boolean hasFocus, @NotNull i0 offsetMapping) {
            if (hasFocus) {
                textInputSession.c(t3.c(textLayoutResult, layoutCoordinates, offsetMapping.originalToTransformed(e3.k(value.getSelection())), new Function0() { // from class: p0.r3
                    public final Object invoke() {
                        return s3.Companion.h(textDelegate);
                    }
                }));
            }
        }

        @JvmStatic
        public final void i(@NotNull b1 textInputSession, @NotNull m editProcessor, @NotNull Function1<? super TextFieldValue, Unit> onValueChange) {
            onValueChange.invoke(TextFieldValue.h(editProcessor.getMBufferState(), null, 0L, null, 3, null));
            textInputSession.a();
        }

        @JvmStatic
        public final void j(@NotNull List<? extends j> ops, @NotNull m editProcessor, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, @Nullable b1 session) {
            TextFieldValue textFieldValueB = editProcessor.b(ops);
            if (session != null) {
                session.d(null, textFieldValueB);
            }
            onValueChange.invoke(textFieldValueB);
        }

        @JvmStatic
        @NotNull
        public final b1 k(@NotNull v0 textInputService, @NotNull TextFieldValue value, @NotNull m editProcessor, @NotNull ImeOptions imeOptions, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, @NotNull Function1<? super o3.t, Unit> onImeActionPerformed) {
            return l(textInputService, value, editProcessor, imeOptions, onValueChange, onImeActionPerformed);
        }

        @JvmStatic
        @NotNull
        public final b1 l(@NotNull v0 textInputService, @NotNull TextFieldValue value, @NotNull final m editProcessor, @NotNull ImeOptions imeOptions, @NotNull final Function1<? super TextFieldValue, Unit> onValueChange, @NotNull Function1<? super o3.t, Unit> onImeActionPerformed) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            b1 b1VarD = textInputService.d(value, imeOptions, new Function1() { // from class: p0.q3
                public final Object invoke(Object obj) {
                    return s3.Companion.m(editProcessor, onValueChange, objectRef, (List) obj);
                }
            }, onImeActionPerformed);
            objectRef.element = b1VarD;
            return b1VarD;
        }

        @JvmStatic
        public final void n(long position, @NotNull z4 textLayoutResult, @NotNull m editProcessor, @NotNull i0 offsetMapping, @NotNull Function1<? super TextFieldValue, Unit> onValueChange) {
            onValueChange.invoke(TextFieldValue.h(editProcessor.getMBufferState(), null, f3.a(offsetMapping.transformedToOriginal(z4.e(textLayoutResult, position, false, 2, null))), null, 5, null));
        }

        @JvmStatic
        public final void o(@NotNull b1 textInputSession, @NotNull TextFieldValue textFieldValue, @NotNull i0 offsetMapping, @NotNull z4 textLayoutResult) {
            r decorationBoxCoordinates;
            r innerTextFieldCoordinates = textLayoutResult.getInnerTextFieldCoordinates();
            if (innerTextFieldCoordinates == null || !innerTextFieldCoordinates.t() || (decorationBoxCoordinates = textLayoutResult.getDecorationBoxCoordinates()) == null) {
                return;
            }
            textInputSession.e(textFieldValue, offsetMapping, textLayoutResult.getValue(), new C0252a(innerTextFieldCoordinates), a1.b(innerTextFieldCoordinates), innerTextFieldCoordinates.M(decorationBoxCoordinates, false));
        }

        private Companion() {
        }
    }
}
