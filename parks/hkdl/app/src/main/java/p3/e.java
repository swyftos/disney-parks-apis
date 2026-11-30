package p3;

import android.graphics.Typeface;
import androidx.compose.ui.graphics.i0;
import e2.k;
import g3.SpanStyle;
import k3.FontWeight;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.LocaleList;
import o3.i;
import r3.TextGeometricTransform;
import r3.u;
import u3.v;
import u3.x;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\f*\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lo3/i;", "Lg3/j2;", "style", "Lkotlin/Function4;", "Lk3/l;", "Lk3/d0;", "Lk3/y;", "Lk3/z;", "Landroid/graphics/Typeface;", "resolveTypeface", "Lu3/d;", "density", "", "requiresLetterSpacing", "a", "(Lo3/i;Lg3/j2;Lkotlin/jvm/functions/Function4;Lu3/d;Z)Lg3/j2;", "Lu3/v;", "letterSpacing", "Landroidx/compose/ui/graphics/i0;", "background", "Lr3/a;", "baselineShift", "c", "(JZJLr3/a;)Lg3/j2;", "Lr3/u;", "textMotion", "", "e", "(Lo3/i;Lr3/u;)V", "d", "(Lg3/j2;)Z", "", "blurRadius", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPaintExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPaintExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/TextPaintExtensions_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class e {
    public static final SpanStyle a(i iVar, SpanStyle spanStyle, Function4<? super l, ? super FontWeight, ? super y, ? super z, ? extends Typeface> function4, u3.d dVar, boolean z6) {
        long jG = v.g(spanStyle.getFontSize());
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            iVar.setTextSize(dVar.u1(spanStyle.getFontSize()));
        } else if (x.g(jG, companion.a())) {
            iVar.setTextSize(iVar.getTextSize() * v.h(spanStyle.getFontSize()));
        }
        if (d(spanStyle)) {
            l fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            y fontStyle = spanStyle.getFontStyle();
            y yVarC = y.c(fontStyle != null ? fontStyle.getValue() : y.INSTANCE.b());
            z fontSynthesis = spanStyle.getFontSynthesis();
            iVar.setTypeface((Typeface) function4.invoke(fontFamily, fontWeight, yVarC, z.e(fontSynthesis != null ? fontSynthesis.getValue() : z.INSTANCE.a())));
        }
        if (spanStyle.getLocaleList() != null && !Intrinsics.areEqual(spanStyle.getLocaleList(), LocaleList.INSTANCE.a())) {
            a.f20898a.b(iVar, spanStyle.getLocaleList());
        }
        if (spanStyle.getFontFeatureSettings() != null && !Intrinsics.areEqual(spanStyle.getFontFeatureSettings(), "")) {
            iVar.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !Intrinsics.areEqual(spanStyle.getTextGeometricTransform(), TextGeometricTransform.INSTANCE.a())) {
            iVar.setTextScaleX(iVar.getTextScaleX() * spanStyle.getTextGeometricTransform().getScaleX());
            iVar.setTextSkewX(iVar.getTextSkewX() + spanStyle.getTextGeometricTransform().getSkewX());
        }
        iVar.h(spanStyle.g());
        iVar.f(spanStyle.f(), k.INSTANCE.a(), spanStyle.c());
        iVar.j(spanStyle.getShadow());
        iVar.k(spanStyle.getTextDecoration());
        iVar.i(spanStyle.getDrawStyle());
        if (x.g(v.g(spanStyle.getLetterSpacing()), companion.b()) && v.h(spanStyle.getLetterSpacing()) != 0.0f) {
            float textSize = iVar.getTextSize() * iVar.getTextScaleX();
            float fU1 = dVar.u1(spanStyle.getLetterSpacing());
            if (textSize != 0.0f) {
                iVar.setLetterSpacing(fU1 / textSize);
            }
        } else if (x.g(v.g(spanStyle.getLetterSpacing()), companion.a())) {
            iVar.setLetterSpacing(v.h(spanStyle.getLetterSpacing()));
        }
        return c(spanStyle.getLetterSpacing(), z6, spanStyle.getBackground(), spanStyle.getBaselineShift());
    }

    public static final float b(float f6) {
        if (f6 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f6;
    }

    private static final SpanStyle c(long j6, boolean z6, long j7, r3.a aVar) {
        long jI = j7;
        boolean z7 = false;
        boolean z8 = z6 && x.g(v.g(j6), x.INSTANCE.b()) && v.h(j6) != 0.0f;
        i0.Companion companion = i0.INSTANCE;
        boolean z9 = (i0.r(jI, companion.i()) || i0.r(jI, companion.h())) ? false : true;
        if (aVar != null) {
            if (!r3.a.e(aVar.getMultiplier(), r3.a.INSTANCE.a())) {
                z7 = true;
            }
        }
        if (!z8 && !z9 && !z7) {
            return null;
        }
        long jA = z8 ? j6 : v.INSTANCE.a();
        if (!z9) {
            jI = companion.i();
        }
        return new SpanStyle(0L, 0L, null, null, null, null, null, jA, z7 ? aVar : null, null, null, jI, null, null, null, null, 63103, null);
    }

    public static final boolean d(SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.getFontStyle() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    public static final void e(i iVar, u uVar) {
        if (uVar == null) {
            uVar = u.INSTANCE.a();
        }
        iVar.setFlags(uVar.getSubpixelTextPositioning() ? iVar.getFlags() | 128 : iVar.getFlags() & (-129));
        int linearity = uVar.getLinearity();
        u.b.Companion companion = u.b.INSTANCE;
        if (u.b.g(linearity, companion.b())) {
            iVar.setFlags(iVar.getFlags() | 64);
            iVar.setHinting(0);
        } else if (u.b.g(linearity, companion.a())) {
            iVar.getFlags();
            iVar.setHinting(1);
        } else if (!u.b.g(linearity, companion.c())) {
            iVar.getFlags();
        } else {
            iVar.getFlags();
            iVar.setHinting(0);
        }
    }
}
