package p009o0;

import g3.Placeholder;
import g3.TextLayoutInput;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.e;
import g3.o;
import java.util.List;
import k3.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r3.v;
import u3.b;
import u3.d;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ao\u0010\u0017\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lg3/u2;", "Lg3/e;", "text", "Lg3/z2;", "style", "", "Lg3/e$d;", "Lg3/e0;", "placeholders", "", "maxLines", "", "softWrap", "Lr3/v;", "overflow", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "Lk3/l$b;", "fontFamilyResolver", "Lu3/b;", "constraints", "a", "(Lg3/u2;Lg3/e;Lg3/z2;Ljava/util/List;IZILu3/d;Lu3/t;Lk3/l$b;J)Z", "offset", "", "b", "(Lg3/u2;I)F", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y4 {
    public static final boolean a(TextLayoutResult textLayoutResult, e eVar, TextStyle textStyle, List<e.Range<Placeholder>> list, int i6, boolean z6, int i7, d dVar, t tVar, l.b bVar, long j6) {
        TextLayoutInput layoutInput = textLayoutResult.getLayoutInput();
        if (textLayoutResult.getMultiParagraph().getIntrinsics().c() || !Intrinsics.areEqual(layoutInput.getText(), eVar) || !layoutInput.getStyle().H(textStyle) || !Intrinsics.areEqual(layoutInput.g(), list) || layoutInput.getMaxLines() != i6 || layoutInput.getSoftWrap() != z6 || !v.g(layoutInput.getOverflow(), i7) || !Intrinsics.areEqual(layoutInput.getDensity(), dVar) || layoutInput.getLayoutDirection() != tVar || !Intrinsics.areEqual(layoutInput.getFontFamilyResolver(), bVar) || b.n(j6) != b.n(layoutInput.getConstraints())) {
            return false;
        }
        if (z6 || v.g(i7, v.INSTANCE.b())) {
            return b.l(j6) == b.l(layoutInput.getConstraints()) && b.k(j6) == b.k(layoutInput.getConstraints());
        }
        return true;
    }

    public static final float b(TextLayoutResult textLayoutResult, int i6) {
        if (i6 < 0 || textLayoutResult.getLayoutInput().getText().length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(textLayoutResult.getMultiParagraph().s(i6), Math.min(textLayoutResult.getMultiParagraph().getMaxLines() - 1, textLayoutResult.getMultiParagraph().getLineCount() - 1));
        if (i6 > o.r(textLayoutResult.getMultiParagraph(), iMin, false, 2, null)) {
            return 0.0f;
        }
        return textLayoutResult.getMultiParagraph().u(iMin);
    }
}
