package p009p0;

import j3.Placeholder;
import j3.TextLayoutInput;
import j3.TextLayoutResult;
import j3.TextStyle;
import j3.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;
import u3.v;
import x3.b;
import x3.d;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ao\u0010\u0017\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lj3/b3;", "Lj3/e;", "text", "Lj3/g3;", "style", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "", "maxLines", "", "softWrap", "Lu3/v;", "overflow", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "Ln3/m$b;", "fontFamilyResolver", "Lx3/b;", "constraints", "a", "(Lj3/b3;Lj3/e;Lj3/g3;Ljava/util/List;IZILx3/d;Lx3/t;Ln3/m$b;J)Z", "offset", "", "b", "(Lj3/b3;I)F", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y4 {
    public static final boolean a(@NotNull TextLayoutResult textLayoutResult, @NotNull e eVar, @NotNull TextStyle textStyle, @NotNull List<e.Range<Placeholder>> list, int i6, boolean z5, int i7, @NotNull d dVar, @NotNull t tVar, @NotNull m.b bVar, long j6) {
        TextLayoutInput layoutInput = textLayoutResult.getLayoutInput();
        if (textLayoutResult.getMultiParagraph().getIntrinsics().c() || !Intrinsics.areEqual(layoutInput.getText(), eVar) || !layoutInput.getStyle().H(textStyle) || !Intrinsics.areEqual(layoutInput.g(), list) || layoutInput.getMaxLines() != i6 || layoutInput.getSoftWrap() != z5 || !v.g(layoutInput.getOverflow(), i7) || !Intrinsics.areEqual(layoutInput.getDensity(), dVar) || layoutInput.getLayoutDirection() != tVar || !Intrinsics.areEqual(layoutInput.getFontFamilyResolver(), bVar) || b.n(j6) != b.n(layoutInput.getConstraints())) {
            return false;
        }
        if (z5 || v.g(i7, v.INSTANCE.b())) {
            return b.l(j6) == b.l(layoutInput.getConstraints()) && b.k(j6) == b.k(layoutInput.getConstraints());
        }
        return true;
    }

    public static final float b(@NotNull TextLayoutResult textLayoutResult, int i6) {
        if (i6 < 0 || textLayoutResult.getLayoutInput().getText().length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(textLayoutResult.getMultiParagraph().s(i6), Math.min(textLayoutResult.getMultiParagraph().getMaxLines() - 1, textLayoutResult.getMultiParagraph().getLineCount() - 1));
        if (i6 > j3.t.r(textLayoutResult.getMultiParagraph(), iMin, false, 2, null)) {
            return 0.0f;
        }
        return textLayoutResult.getMultiParagraph().u(iMin);
    }
}
