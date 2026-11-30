package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001as\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"ceilToIntPx", "", "", "updateTextDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "current", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxLines", "minLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "updateTextDelegate-rm0N8CA", "(Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZIIILjava/util/List;)Landroidx/compose/foundation/text/TextDelegate;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextDelegateKt {
    public static final int ceilToIntPx(float r2) {
        return Math.round((float) Math.ceil(r2));
    }

    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA$default, reason: not valid java name */
    public static /* synthetic */ TextDelegate m1603updateTextDelegaterm0N8CA$default(TextDelegate r1, AnnotatedString r2, TextStyle r3, Density r4, FontFamily.Resolver r5, boolean r6, int r7, int r8, int r9, List r10, int r11, Object r12) {
        if ((r11 & 32) == 0) goto L6;
        r6 = true;
    L6:
        if ((r11 & 64) == 0) goto L9;
        r7 = TextOverflow.Companion.getClip-gIe3tQ8();
    L9:
        if ((r11 & 128) == 0) goto L12;
        r8 = Integer.MAX_VALUE;
    L12:
        if ((r11 & 256) == 0) goto L15;
        r9 = 1;
    L15:
        return m1602updateTextDelegaterm0N8CA(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA, reason: not valid java name */
    public static final TextDelegate m1602updateTextDelegaterm0N8CA(TextDelegate r12, AnnotatedString r13, TextStyle r14, Density r15, FontFamily.Resolver r16, boolean r17, int r18, int r19, int r20, List<AnnotatedString.Range<Placeholder>> r21) {
        if (Intrinsics.areEqual(r12.getText(), r13) == true) goto L5;
    L27:
        boolean r6 = r17;
    L28:
        int r7 = r18;
    L29:
        int r4 = r19;
    L30:
        int r5 = r20;
    L31:
        List<AnnotatedString.Range<Placeholder>> r10 = r21;
    L33:
        return new TextDelegate(r13, r14, r4, r5, r6, r7, r15, r16, r10, null);
    L5:
        if (Intrinsics.areEqual(r12.getStyle(), r14) == false) goto L27;
        r6 = r17;
        if (r12.getSoftWrap() != r6) goto L28;
        r7 = r18;
        if (TextOverflow.equals-impl0(r12.m1600getOverflowgIe3tQ8(), r7) == false) goto L25;
        r4 = r19;
        if (r12.getMaxLines() != r4) goto L24;
        r5 = r20;
        if (r12.getMinLines() == r5) goto L15;
    L23:
        r16 = r16;
        goto L31
    L15:
        if (Intrinsics.areEqual(r12.getDensity(), r15) == false) goto L23;
        r10 = r21;
        if (Intrinsics.areEqual(r12.getPlaceholders(), r10) == false) goto L22;
        r16 = r16;
        if (r12.getFontFamilyResolver() != r16) goto L33;
        return r12;
    L22:
        r16 = r16;
        goto L33
    L24:
        r16 = r16;
        goto L30
    L25:
        r16 = r16;
        goto L29
    }
}
