package p009o0;

import a1.a1;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i1;
import g3.SpanStyle;
import g3.TextLayoutResult;
import g3.e;
import g3.w2;
import g3.x2;
import g3.y2;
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
import l3.ImeOptions;
import l3.TextFieldValue;
import l3.TransformedText;
import l3.b1;
import l3.i0;
import l3.j;
import l3.m;
import l3.v0;
import r3.k;
import u2.r;
import u2.s;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lo0/s3;", "", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o0.s3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010#\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$JG\u0010+\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020.H\u0001¢\u0006\u0004\b/\u00100JC\u00109\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\b\u00108\u001a\u0004\u0018\u00010'H\u0001¢\u0006\u0004\b9\u0010:JC\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u000b\u001a\u00020.2\u0006\u00105\u001a\u0002042\u0006\u0010\t\u001a\u00020\b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\b=\u0010>JW\u0010E\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bE\u0010FJW\u0010G\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bG\u0010FJ3\u0010H\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bH\u0010IJ\u001d\u0010M\u001a\u00020K2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lo0/s3$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lg3/x2;", "range", "Ll3/i0;", "offsetMapping", "Lg3/u2;", "textLayoutResult", "Landroidx/compose/ui/graphics/i1;", "paint", "", "e", "(Landroidx/compose/ui/graphics/c0;JLl3/i0;Lg3/u2;Landroidx/compose/ui/graphics/i1;)V", "Lo0/k3;", "textDelegate", "Lu3/b;", "constraints", "Lu3/t;", "layoutDirection", "prevResultText", "Lkotlin/Triple;", "", "f", "(Lo0/k3;JLu3/t;Lg3/u2;)Lkotlin/Triple;", "Ll3/t0;", "value", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "highlightPaint", "Landroidx/compose/ui/graphics/i0;", "selectionBackgroundColor", "d", "(Landroidx/compose/ui/graphics/c0;Ll3/t0;JJLl3/i0;Lg3/u2;Landroidx/compose/ui/graphics/i1;J)V", "Lu2/r;", "layoutCoordinates", "Ll3/b1;", "textInputSession", "", "hasFocus", "g", "(Ll3/t0;Lo0/k3;Lg3/u2;Lu2/r;Ll3/b1;ZLl3/i0;)V", "textFieldValue", "Lo0/z4;", "o", "(Ll3/b1;Ll3/t0;Ll3/i0;Lo0/z4;)V", "", "Ll3/j;", "ops", "Ll3/m;", "editProcessor", "Lkotlin/Function1;", "onValueChange", "session", "j", "(Ljava/util/List;Ll3/m;Lkotlin/jvm/functions/Function1;Ll3/b1;)V", "Le2/e;", "position", "n", "(JLo0/z4;Ll3/m;Ll3/i0;Lkotlin/jvm/functions/Function1;)V", "Ll3/v0;", "textInputService", "Ll3/u;", "imeOptions", "Ll3/t;", "onImeActionPerformed", "l", "(Ll3/v0;Ll3/t0;Ll3/m;Ll3/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ll3/b1;", "k", "i", "(Ll3/b1;Ll3/m;Lkotlin/jvm/functions/Function1;)V", "compositionRange", "Ll3/c1;", "transformed", "c", "(JLl3/c1;)Ll3/c1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,455:1\n54#2:456\n59#2:458\n85#3:457\n90#3:459\n1#4:460\n640#5:461\n*S KotlinDebug\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n*L\n111#1:456\n111#1:458\n111#1:457\n111#1:459\n150#1:461\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: o0.s3$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0260a implements Function1<e1, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f20447a;

            C0260a(r rVar) {
                this.f20447a = rVar;
            }

            public final void a(float[] fArr) {
                if (this.f20447a.t()) {
                    s.d(this.f20447a).i0(this.f20447a, fArr);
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
            int iB = offsetMapping.b(x2.l(range));
            int iB2 = offsetMapping.b(x2.k(range));
            if (iB != iB2) {
                canvas.x(textLayoutResult.z(iB, iB2), paint);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u3.r h(k3 k3Var) {
            return u3.r.b(t3.b(k3Var.getStyle(), k3Var.getDensity(), k3Var.getFontFamilyResolver(), null, 0, 24, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit m(m mVar, Function1 function1, Ref.ObjectRef objectRef, List list) {
            s3.INSTANCE.j(list, mVar, function1, (b1) objectRef.element);
            return Unit.INSTANCE;
        }

        public final TransformedText c(long compositionRange, TransformedText transformed) {
            int iB = transformed.getOffsetMapping().b(x2.n(compositionRange));
            int iB2 = transformed.getOffsetMapping().b(x2.i(compositionRange));
            int iMin = Math.min(iB, iB2);
            int iMax = Math.max(iB, iB2);
            e.b bVar = new e.b(transformed.getText());
            bVar.e(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.INSTANCE.d(), null, null, null, 61439, null), iMin, iMax);
            return new TransformedText(bVar.w(), transformed.getOffsetMapping());
        }

        @JvmStatic
        public final void d(c0 canvas, TextFieldValue value, long selectionPreviewHighlightRange, long deletionPreviewHighlightRange, i0 offsetMapping, TextLayoutResult textLayoutResult, i1 highlightPaint, long selectionBackgroundColor) {
            if (!x2.h(selectionPreviewHighlightRange)) {
                highlightPaint.o(selectionBackgroundColor);
                e(canvas, selectionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!x2.h(deletionPreviewHighlightRange)) {
                androidx.compose.ui.graphics.i0 i0VarL = androidx.compose.ui.graphics.i0.l(textLayoutResult.getLayoutInput().getStyle().h());
                if (i0VarL.getValue() == 16) {
                    i0VarL = null;
                }
                long value2 = i0VarL != null ? i0VarL.getValue() : androidx.compose.ui.graphics.i0.INSTANCE.a();
                highlightPaint.o(androidx.compose.ui.graphics.i0.p(value2, androidx.compose.ui.graphics.i0.s(value2) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                e(canvas, deletionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!x2.h(value.getSelection())) {
                highlightPaint.o(selectionBackgroundColor);
                e(canvas, value.getSelection(), offsetMapping, textLayoutResult, highlightPaint);
            }
            w2.f15850a.a(canvas, textLayoutResult);
        }

        @JvmStatic
        public final Triple<Integer, Integer, TextLayoutResult> f(k3 textDelegate, long constraints, t layoutDirection, TextLayoutResult prevResultText) {
            TextLayoutResult textLayoutResultL = textDelegate.l(constraints, layoutDirection, prevResultText);
            return new Triple<>(Integer.valueOf((int) (textLayoutResultL.getSize() >> 32)), Integer.valueOf((int) (textLayoutResultL.getSize() & 4294967295L)), textLayoutResultL);
        }

        @JvmStatic
        public final void g(TextFieldValue value, final k3 textDelegate, TextLayoutResult textLayoutResult, r layoutCoordinates, b1 textInputSession, boolean hasFocus, i0 offsetMapping) {
            if (hasFocus) {
                textInputSession.c(t3.c(textLayoutResult, layoutCoordinates, offsetMapping.b(x2.k(value.getSelection())), new Function0() { // from class: o0.r3
                    public final Object invoke() {
                        return s3.Companion.h(textDelegate);
                    }
                }));
            }
        }

        @JvmStatic
        public final void i(b1 textInputSession, m editProcessor, Function1<? super TextFieldValue, Unit> onValueChange) {
            onValueChange.invoke(TextFieldValue.h(editProcessor.getMBufferState(), null, 0L, null, 3, null));
            textInputSession.a();
        }

        @JvmStatic
        public final void j(List<? extends j> ops, m editProcessor, Function1<? super TextFieldValue, Unit> onValueChange, b1 session) {
            TextFieldValue textFieldValueB = editProcessor.b(ops);
            if (session != null) {
                session.d(null, textFieldValueB);
            }
            onValueChange.invoke(textFieldValueB);
        }

        @JvmStatic
        public final b1 k(v0 textInputService, TextFieldValue value, m editProcessor, ImeOptions imeOptions, Function1<? super TextFieldValue, Unit> onValueChange, Function1<? super l3.t, Unit> onImeActionPerformed) {
            return l(textInputService, value, editProcessor, imeOptions, onValueChange, onImeActionPerformed);
        }

        @JvmStatic
        public final b1 l(v0 textInputService, TextFieldValue value, final m editProcessor, ImeOptions imeOptions, final Function1<? super TextFieldValue, Unit> onValueChange, Function1<? super l3.t, Unit> onImeActionPerformed) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            b1 b1VarD = textInputService.d(value, imeOptions, new Function1() { // from class: o0.q3
                public final Object invoke(Object obj) {
                    return s3.Companion.m(editProcessor, onValueChange, objectRef, (List) obj);
                }
            }, onImeActionPerformed);
            objectRef.element = b1VarD;
            return b1VarD;
        }

        @JvmStatic
        public final void n(long position, z4 textLayoutResult, m editProcessor, i0 offsetMapping, Function1<? super TextFieldValue, Unit> onValueChange) {
            onValueChange.invoke(TextFieldValue.h(editProcessor.getMBufferState(), null, y2.a(offsetMapping.a(z4.e(textLayoutResult, position, false, 2, null))), null, 5, null));
        }

        @JvmStatic
        public final void o(b1 textInputSession, TextFieldValue textFieldValue, i0 offsetMapping, z4 textLayoutResult) {
            r decorationBoxCoordinates;
            r innerTextFieldCoordinates = textLayoutResult.getInnerTextFieldCoordinates();
            if (innerTextFieldCoordinates == null || !innerTextFieldCoordinates.t() || (decorationBoxCoordinates = textLayoutResult.getDecorationBoxCoordinates()) == null) {
                return;
            }
            textInputSession.e(textFieldValue, offsetMapping, textLayoutResult.getValue(), new C0260a(innerTextFieldCoordinates), a1.b(innerTextFieldCoordinates), innerTextFieldCoordinates.b0(decorationBoxCoordinates, false));
        }

        private Companion() {
        }
    }
}
