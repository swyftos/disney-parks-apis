package r3;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import j3.SpanStyle;
import j3.UrlAnnotation;
import j3.i3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import n3.a0;
import n3.i0;
import n3.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lj3/e;", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "Lr3/y;", "urlSpanCache", "Landroid/text/SpannableString;", "b", "(Lj3/e;Lx3/d;Ln3/m$b;Lr3/y;)Landroid/text/SpannableString;", "Lj3/p2;", "spanStyle", "", "start", "end", "", "a", "(Landroid/text/SpannableString;Lj3/p2;IILx3/d;Ln3/m$b;)V", "Lj3/e$d;", "Lj3/p;", "Lj3/p$b;", "c", "(Lj3/e$d;)Lj3/e$d;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAccessibilitySpannableString.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,198:1\n35#2,5:199\n35#2,5:204\n35#2,5:209\n35#2,5:214\n*S KotlinDebug\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n*L\n59#1:199,5\n66#1:204,5\n76#1:209,5\n85#1:214,5\n*E\n"})
public final class a {
    private static final void a(SpannableString spannableString, SpanStyle spanStyle, int i6, int i7, x3.d dVar, n3.m.b bVar) {
        s3.d.n(spannableString, spanStyle.g(), i6, i7);
        s3.d.s(spannableString, spanStyle.getFontSize(), dVar, i6, i7);
        if (spanStyle.getFontWeight() != null || spanStyle.getFontStyle() != null) {
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            z fontStyle = spanStyle.getFontStyle();
            spannableString.setSpan(new StyleSpan(n3.f.c(fontWeight, fontStyle != null ? fontStyle.getValue() : z.INSTANCE.b())), i6, i7, 33);
        }
        if (spanStyle.getFontFamily() != null) {
            if (spanStyle.getFontFamily() instanceof i0) {
                spannableString.setSpan(new TypefaceSpan(((i0) spanStyle.getFontFamily()).getName()), i6, i7, 33);
            } else {
                n3.m fontFamily = spanStyle.getFontFamily();
                a0 fontSynthesis = spanStyle.getFontSynthesis();
                Object value = n3.m.b.b(bVar, fontFamily, null, 0, fontSynthesis != null ? fontSynthesis.getValue() : a0.INSTANCE.a(), 6, null).getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(o.f21474a.a((Typeface) value), i6, i7, 33);
            }
        }
        if (spanStyle.getTextDecoration() != null) {
            u3.k textDecoration = spanStyle.getTextDecoration();
            u3.k.Companion companion = u3.k.INSTANCE;
            if (textDecoration.d(companion.d())) {
                spannableString.setSpan(new UnderlineSpan(), i6, i7, 33);
            }
            if (spanStyle.getTextDecoration().d(companion.b())) {
                spannableString.setSpan(new StrikethroughSpan(), i6, i7, 33);
            }
        }
        if (spanStyle.getTextGeometricTransform() != null) {
            spannableString.setSpan(new ScaleXSpan(spanStyle.getTextGeometricTransform().getScaleX()), i6, i7, 33);
        }
        s3.d.w(spannableString, spanStyle.getLocaleList(), i6, i7);
        s3.d.j(spannableString, spanStyle.getBackground(), i6, i7);
    }

    @NotNull
    public static final SpannableString b(@NotNull j3.e eVar, @NotNull x3.d dVar, @NotNull n3.m.b bVar, @NotNull y yVar) {
        SpannableString spannableString = new SpannableString(eVar.getText());
        List<j3.e.Range<SpanStyle>> listI = eVar.i();
        if (listI != null) {
            int size = listI.size();
            for (int i6 = 0; i6 < size; i6++) {
                j3.e.Range<SpanStyle> range = listI.get(i6);
                a(spannableString, SpanStyle.b(range.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), range.getStart(), range.getEnd(), dVar, bVar);
            }
        }
        List<j3.e.Range<i3>> listM = eVar.m(0, eVar.length());
        int size2 = listM.size();
        for (int i7 = 0; i7 < size2; i7++) {
            j3.e.Range<i3> range2 = listM.get(i7);
            spannableString.setSpan(s3.f.a(range2.a()), range2.getStart(), range2.getEnd(), 33);
        }
        List<j3.e.Range<UrlAnnotation>> listN = eVar.n(0, eVar.length());
        int size3 = listN.size();
        for (int i8 = 0; i8 < size3; i8++) {
            j3.e.Range<UrlAnnotation> range3 = listN.get(i8);
            spannableString.setSpan(yVar.c(range3.a()), range3.getStart(), range3.getEnd(), 33);
        }
        List<j3.e.Range<j3.p>> listE = eVar.e(0, eVar.length());
        int size4 = listE.size();
        for (int i9 = 0; i9 < size4; i9++) {
            j3.e.Range<j3.p> range4 = listE.get(i9);
            if (range4.h() != range4.f()) {
                j3.p pVarG = range4.g();
                if ((pVarG instanceof j3.p.b) && ((j3.p.b) pVarG).getLinkInteractionListener() == null) {
                    spannableString.setSpan(yVar.b(c(range4)), range4.h(), range4.f(), 33);
                } else {
                    spannableString.setSpan(yVar.a(range4), range4.h(), range4.f(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final j3.e.Range<j3.p.b> c(j3.e.Range<j3.p> range) {
        j3.p pVarG = range.g();
        Intrinsics.checkNotNull(pVarG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new j3.e.Range<>((j3.p.b) pVarG, range.h(), range.f());
    }
}
