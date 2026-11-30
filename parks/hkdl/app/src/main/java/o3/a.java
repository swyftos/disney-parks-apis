package o3;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import g3.SpanStyle;
import g3.UrlAnnotation;
import g3.b3;
import java.util.List;
import k3.FontWeight;
import k3.h0;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lg3/e;", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "Lo3/v;", "urlSpanCache", "Landroid/text/SpannableString;", "b", "(Lg3/e;Lu3/d;Lk3/l$b;Lo3/v;)Landroid/text/SpannableString;", "Lg3/j2;", "spanStyle", "", "start", "end", "", "a", "(Landroid/text/SpannableString;Lg3/j2;IILu3/d;Lk3/l$b;)V", "Lg3/e$d;", "Lg3/k;", "Lg3/k$b;", "c", "(Lg3/e$d;)Lg3/e$d;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAccessibilitySpannableString.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,198:1\n35#2,5:199\n35#2,5:204\n35#2,5:209\n35#2,5:214\n*S KotlinDebug\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n*L\n59#1:199,5\n66#1:204,5\n76#1:209,5\n85#1:214,5\n*E\n"})
public final class a {
    private static final void a(SpannableString spannableString, SpanStyle spanStyle, int i6, int i7, u3.d dVar, k3.l.b bVar) {
        p3.d.n(spannableString, spanStyle.g(), i6, i7);
        p3.d.s(spannableString, spanStyle.getFontSize(), dVar, i6, i7);
        if (spanStyle.getFontWeight() != null || spanStyle.getFontStyle() != null) {
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            y fontStyle = spanStyle.getFontStyle();
            spannableString.setSpan(new StyleSpan(k3.f.c(fontWeight, fontStyle != null ? fontStyle.getValue() : y.INSTANCE.b())), i6, i7, 33);
        }
        if (spanStyle.getFontFamily() != null) {
            if (spanStyle.getFontFamily() instanceof h0) {
                spannableString.setSpan(new TypefaceSpan(((h0) spanStyle.getFontFamily()).getName()), i6, i7, 33);
            } else {
                k3.l fontFamily = spanStyle.getFontFamily();
                z fontSynthesis = spanStyle.getFontSynthesis();
                Object value = k3.l.b.a(bVar, fontFamily, null, 0, fontSynthesis != null ? fontSynthesis.getValue() : z.INSTANCE.a(), 6, null).getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(l.f20778a.a((Typeface) value), i6, i7, 33);
            }
        }
        if (spanStyle.getTextDecoration() != null) {
            r3.k textDecoration = spanStyle.getTextDecoration();
            r3.k.Companion companion = r3.k.INSTANCE;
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
        p3.d.w(spannableString, spanStyle.getLocaleList(), i6, i7);
        p3.d.j(spannableString, spanStyle.getBackground(), i6, i7);
    }

    public static final SpannableString b(g3.e eVar, u3.d dVar, k3.l.b bVar, v vVar) {
        SpannableString spannableString = new SpannableString(eVar.getText());
        List<g3.e.Range<SpanStyle>> listI = eVar.i();
        if (listI != null) {
            int size = listI.size();
            for (int i6 = 0; i6 < size; i6++) {
                g3.e.Range<SpanStyle> range = listI.get(i6);
                a(spannableString, SpanStyle.b(range.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), range.getStart(), range.getEnd(), dVar, bVar);
            }
        }
        List<g3.e.Range<b3>> listM = eVar.m(0, eVar.length());
        int size2 = listM.size();
        for (int i7 = 0; i7 < size2; i7++) {
            g3.e.Range<b3> range2 = listM.get(i7);
            spannableString.setSpan(p3.f.a(range2.a()), range2.getStart(), range2.getEnd(), 33);
        }
        List<g3.e.Range<UrlAnnotation>> listN = eVar.n(0, eVar.length());
        int size3 = listN.size();
        for (int i8 = 0; i8 < size3; i8++) {
            g3.e.Range<UrlAnnotation> range3 = listN.get(i8);
            spannableString.setSpan(vVar.c(range3.a()), range3.getStart(), range3.getEnd(), 33);
        }
        List<g3.e.Range<g3.k>> listE = eVar.e(0, eVar.length());
        int size4 = listE.size();
        for (int i9 = 0; i9 < size4; i9++) {
            g3.e.Range<g3.k> range4 = listE.get(i9);
            if (range4.h() != range4.f()) {
                g3.k kVarG = range4.g();
                if ((kVarG instanceof g3.k.b) && ((g3.k.b) kVarG).getLinkInteractionListener() == null) {
                    spannableString.setSpan(vVar.b(c(range4)), range4.h(), range4.f(), 33);
                } else {
                    spannableString.setSpan(vVar.a(range4), range4.h(), range4.f(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final g3.e.Range<g3.k.b> c(g3.e.Range<g3.k> range) {
        g3.k kVarG = range.g();
        Intrinsics.checkNotNull(kVarG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new g3.e.Range<>((g3.k.b) kVarG, range.h(), range.f());
    }
}
