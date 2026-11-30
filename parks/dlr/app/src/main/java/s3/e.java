package s3;

import android.graphics.Typeface;
import androidx.compose.ui.graphics.i0;
import j3.SpanStyle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import n3.a0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;
import r3.k;
import u3.TextGeometricTransform;
import u3.u;
import x3.v;
import x3.x;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\f*\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lr3/k;", "Lj3/p2;", "style", "Lkotlin/Function4;", "Ln3/m;", "Ln3/e0;", "Ln3/z;", "Ln3/a0;", "Landroid/graphics/Typeface;", "resolveTypeface", "Lx3/d;", "density", "", "requiresLetterSpacing", "a", "(Lr3/k;Lj3/p2;Lkotlin/jvm/functions/Function4;Lx3/d;Z)Lj3/p2;", "Lx3/v;", "letterSpacing", "Landroidx/compose/ui/graphics/i0;", "background", "Lu3/a;", "baselineShift", "c", "(JZJLu3/a;)Lj3/p2;", "Lu3/u;", "textMotion", "", "e", "(Lr3/k;Lu3/u;)V", "d", "(Lj3/p2;)Z", "", "blurRadius", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPaintExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPaintExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/TextPaintExtensions_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class e {
    @Nullable
    public static final SpanStyle a(@NotNull k kVar, @NotNull SpanStyle spanStyle, @NotNull Function4<? super m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> function4, @NotNull x3.d dVar, boolean z5) {
        long jG = v.g(spanStyle.getFontSize());
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            kVar.setTextSize(dVar.v1(spanStyle.getFontSize()));
        } else if (x.g(jG, companion.a())) {
            kVar.setTextSize(kVar.getTextSize() * v.h(spanStyle.getFontSize()));
        }
        if (d(spanStyle)) {
            m fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            z fontStyle = spanStyle.getFontStyle();
            z zVarC = z.c(fontStyle != null ? fontStyle.getValue() : z.INSTANCE.b());
            a0 fontSynthesis = spanStyle.getFontSynthesis();
            kVar.setTypeface((Typeface) function4.invoke(fontFamily, fontWeight, zVarC, a0.e(fontSynthesis != null ? fontSynthesis.getValue() : a0.INSTANCE.a())));
        }
        if (spanStyle.getLocaleList() != null && !Intrinsics.areEqual(spanStyle.getLocaleList(), LocaleList.INSTANCE.a())) {
            a.f21721a.b(kVar, spanStyle.getLocaleList());
        }
        if (spanStyle.getFontFeatureSettings() != null && !Intrinsics.areEqual(spanStyle.getFontFeatureSettings(), "")) {
            kVar.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !Intrinsics.areEqual(spanStyle.getTextGeometricTransform(), TextGeometricTransform.INSTANCE.a())) {
            kVar.setTextScaleX(kVar.getTextScaleX() * spanStyle.getTextGeometricTransform().getScaleX());
            kVar.setTextSkewX(kVar.getTextSkewX() + spanStyle.getTextGeometricTransform().getSkewX());
        }
        kVar.h(spanStyle.g());
        kVar.f(spanStyle.f(), h2.k.INSTANCE.a(), spanStyle.c());
        kVar.j(spanStyle.getShadow());
        kVar.k(spanStyle.getTextDecoration());
        kVar.i(spanStyle.getDrawStyle());
        if (x.g(v.g(spanStyle.getLetterSpacing()), companion.b()) && v.h(spanStyle.getLetterSpacing()) != 0.0f) {
            float textSize = kVar.getTextSize() * kVar.getTextScaleX();
            float fV1 = dVar.v1(spanStyle.getLetterSpacing());
            if (textSize != 0.0f) {
                kVar.setLetterSpacing(fV1 / textSize);
            }
        } else if (x.g(v.g(spanStyle.getLetterSpacing()), companion.a())) {
            kVar.setLetterSpacing(v.h(spanStyle.getLetterSpacing()));
        }
        return c(spanStyle.getLetterSpacing(), z5, spanStyle.getBackground(), spanStyle.getBaselineShift());
    }

    public static final float b(float f6) {
        if (f6 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f6;
    }

    private static final SpanStyle c(long j6, boolean z5, long j7, u3.a aVar) {
        long j8 = j7;
        boolean z6 = false;
        boolean z7 = z5 && x.g(v.g(j6), x.INSTANCE.b()) && v.h(j6) != 0.0f;
        i0.Companion companion = i0.INSTANCE;
        boolean z8 = (i0.s(j8, companion.j()) || i0.s(j8, companion.i())) ? false : true;
        if (aVar != null) {
            if (!u3.a.g(aVar.getMultiplier(), u3.a.INSTANCE.a())) {
                z6 = true;
            }
        }
        if (!z7 && !z8 && !z6) {
            return null;
        }
        long jA = z7 ? j6 : v.INSTANCE.a();
        if (!z8) {
            j8 = companion.j();
        }
        return new SpanStyle(0L, 0L, null, null, null, null, null, jA, z6 ? aVar : null, null, null, j8, null, null, null, null, 63103, null);
    }

    public static final boolean d(@NotNull SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.getFontStyle() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    public static final void e(@NotNull k kVar, @Nullable u uVar) {
        if (uVar == null) {
            uVar = u.INSTANCE.a();
        }
        kVar.setFlags(uVar.getSubpixelTextPositioning() ? kVar.getFlags() | 128 : kVar.getFlags() & (-129));
        int linearity = uVar.getLinearity();
        u.b.Companion companion = u.b.INSTANCE;
        if (u.b.g(linearity, companion.b())) {
            kVar.setFlags(kVar.getFlags() | 64);
            kVar.setHinting(0);
        } else if (u.b.g(linearity, companion.a())) {
            kVar.getFlags();
            kVar.setHinting(1);
        } else if (!u.b.g(linearity, companion.c())) {
            kVar.getFlags();
        } else {
            kVar.getFlags();
            kVar.setHinting(0);
        }
    }
}
