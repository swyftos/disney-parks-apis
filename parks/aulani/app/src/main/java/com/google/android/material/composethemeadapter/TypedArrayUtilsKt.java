package com.google.android.material.composethemeadapter;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.shape.CutCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.TypedArrayKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TypedArrayUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0002\u001a*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u001a4\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000\u001a+\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u001bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0016\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004H\u0000\u001a\u0016\u0010#\u001a\u0004\u0018\u00010$*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004H\u0000\u001a3\u0010%\u001a\u00020&*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010'\u001a\u00020&H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b(\u0010)\u001a!\u0010*\u001a\u0004\u0018\u00010&*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0000ø\u0001\u0001\u001a\u0016\u0010+\u001a\u0004\u0018\u00010\u0019*\u00020,2\u0006\u0010-\u001a\u00020\u0004H\u0003\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0019\u0010\u0003\u001a\u00020\u0004*\u00020\u00028Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006."}, d2 = {"tempTypedValue", "Ljava/lang/ThreadLocal;", "Landroid/util/TypedValue;", "complexUnitCompat", "", "getComplexUnitCompat", "(Landroid/util/TypedValue;)I", "fontWeightOf", "Landroidx/compose/ui/text/font/FontWeight;", "weight", "parseShapeAppearance", "Landroidx/compose/foundation/shape/CornerBasedShape;", "context", "Landroid/content/Context;", "id", "fallbackShape", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "textStyleFromTextAppearance", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "setTextColors", "", "defaultFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "getComposeColor", "Landroidx/compose/ui/graphics/Color;", "Landroid/content/res/TypedArray;", FirebaseAnalytics.Param.INDEX, "fallbackColor", "getComposeColor-mxwnekA", "(Landroid/content/res/TypedArray;IJ)J", "getCornerSizeOrNull", "Landroidx/compose/foundation/shape/CornerSize;", "getFontFamilyOrNull", "Lcom/google/android/material/composethemeadapter/FontFamilyWithWeight;", "getTextUnit", "Landroidx/compose/ui/unit/TextUnit;", "fallback", "getTextUnit-lGoEivg", "(Landroid/content/res/TypedArray;ILandroidx/compose/ui/unit/Density;J)J", "getTextUnitOrNull", "parseXmlFontFamily", "Landroid/content/res/Resources;", "resourceId", "materialLib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TypedArrayUtilsKt {
    private static final ThreadLocal<TypedValue> tempTypedValue = new ThreadLocal<>();

    /* JADX WARN: Code duplicated, block: B:81:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0190  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5  */
    public static final TextStyle textStyleFromTextAppearance(Context context, Density density, int i, boolean z, FontFamily fontFamily) {
        TypedArray typedArray;
        long jM52getComposeColormxwnekA$default;
        FontFamily fontFamily2;
        int i2;
        FontWeight fontWeight;
        FontWeight weight;
        long jM52getComposeColormxwnekA$default2;
        Shadow shadow;
        long em;
        FontFamily fontFamily3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(density, "density");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.ComposeThemeAdapterTextAppearance);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…emeAdapterTextAppearance)");
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.ComposeThemeAdapterTextAppearance_android_textStyle, -1);
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ComposeThemeAdapterTextAppearance_android_textFontWeight, -1);
        int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.ComposeThemeAdapterTextAppearance_android_typeface, -1);
        FontFamilyWithWeight fontFamilyOrNull = getFontFamilyOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTextAppearance_fontFamily);
        if (fontFamilyOrNull == null) {
            fontFamilyOrNull = getFontFamilyOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTextAppearance_android_fontFamily);
        }
        FontFamilyWithWeight fontFamilyWithWeight = fontFamilyOrNull;
        if (z) {
            typedArray = typedArrayObtainStyledAttributes;
            jM52getComposeColormxwnekA$default = m52getComposeColormxwnekA$default(typedArray, R.styleable.ComposeThemeAdapterTextAppearance_android_textColor, 0L, 2, null);
        } else {
            typedArray = typedArrayObtainStyledAttributes;
            jM52getComposeColormxwnekA$default = Color.Companion.getUnspecified-0d7_KjU();
        }
        long j = jM52getComposeColormxwnekA$default;
        TypedArray typedArray2 = typedArray;
        long jM54getTextUnitlGoEivg$default = m54getTextUnitlGoEivg$default(typedArray2, R.styleable.ComposeThemeAdapterTextAppearance_android_textSize, density, 0L, 4, null);
        TextUnit textUnitOrNull = getTextUnitOrNull(typedArray2, R.styleable.ComposeThemeAdapterTextAppearance_lineHeight, density);
        long j2 = (textUnitOrNull == null && (textUnitOrNull = getTextUnitOrNull(typedArray2, R.styleable.ComposeThemeAdapterTextAppearance_android_lineHeight, density)) == null) ? TextUnit.Companion.getUnspecified-XSAIIZE() : textUnitOrNull.unbox-impl();
        if (fontFamily == null) {
            if (fontFamilyWithWeight != null) {
                fontFamily3 = fontFamilyWithWeight.getFontFamily();
            } else if (i5 == 1) {
                fontFamily3 = (FontFamily) FontFamily.Companion.getSansSerif();
            } else if (i5 == 2) {
                fontFamily3 = (FontFamily) FontFamily.Companion.getSerif();
            } else if (i5 == 3) {
                fontFamily3 = (FontFamily) FontFamily.Companion.getMonospace();
            } else {
                fontFamily2 = null;
            }
            fontFamily2 = fontFamily3;
        } else {
            fontFamily2 = fontFamily;
        }
        if ((i3 & 2) != 0) {
            i2 = FontStyle.Companion.getItalic-_-LCdwA();
        } else {
            i2 = FontStyle.Companion.getNormal-_-LCdwA();
        }
        int i6 = i2;
        if (i4 >= 0 && i4 < 150) {
            weight = FontWeight.Companion.getW100();
        } else if (150 <= i4 && i4 < 250) {
            weight = FontWeight.Companion.getW200();
        } else if (250 <= i4 && i4 < 350) {
            weight = FontWeight.Companion.getW300();
        } else if (350 <= i4 && i4 < 450) {
            weight = FontWeight.Companion.getW400();
        } else if (450 <= i4 && i4 < 550) {
            weight = FontWeight.Companion.getW500();
        } else if (550 <= i4 && i4 < 650) {
            weight = FontWeight.Companion.getW600();
        } else if (650 <= i4 && i4 < 750) {
            weight = FontWeight.Companion.getW700();
        } else if (750 <= i4 && i4 < 850) {
            weight = FontWeight.Companion.getW800();
        } else if (850 <= i4 && i4 < 1000) {
            weight = FontWeight.Companion.getW900();
        } else if ((1 & i3) != 0) {
            weight = FontWeight.Companion.getBold();
        } else {
            if (fontFamilyWithWeight != null) {
                weight = fontFamilyWithWeight.getWeight();
            } else {
                fontWeight = null;
            }
            String string = typedArray2.getString(R.styleable.ComposeThemeAdapterTextAppearance_android_fontFeatureSettings);
            jM52getComposeColormxwnekA$default2 = m52getComposeColormxwnekA$default(typedArray2, R.styleable.ComposeThemeAdapterTextAppearance_android_shadowColor, 0L, 2, null);
            if (Color.equals-impl0(jM52getComposeColormxwnekA$default2, Color.Companion.getUnspecified-0d7_KjU())) {
                shadow = null;
            } else {
                shadow = new Shadow(jM52getComposeColormxwnekA$default2, OffsetKt.Offset(typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_shadowDx, 0.0f), typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_shadowDy, 0.0f)), typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_shadowRadius, 0.0f), (DefaultConstructorMarker) null);
            }
            if (typedArray2.hasValue(R.styleable.ComposeThemeAdapterTextAppearance_android_letterSpacing)) {
                em = TextUnitKt.getEm(typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_letterSpacing, 0.0f));
            } else {
                em = TextUnitKt.getEm(0);
            }
            TextStyle textStyle = new TextStyle(j, jM54getTextUnitlGoEivg$default, fontWeight, FontStyle.box-impl(i6), (FontSynthesis) null, fontFamily2, string, em, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow, (TextAlign) null, (TextDirection) null, j2, (TextIndent) null, 188176, (DefaultConstructorMarker) null);
            typedArray2.recycle();
            return textStyle;
        }
        fontWeight = weight;
        String string2 = typedArray2.getString(R.styleable.ComposeThemeAdapterTextAppearance_android_fontFeatureSettings);
        jM52getComposeColormxwnekA$default2 = m52getComposeColormxwnekA$default(typedArray2, R.styleable.ComposeThemeAdapterTextAppearance_android_shadowColor, 0L, 2, null);
        if (Color.equals-impl0(jM52getComposeColormxwnekA$default2, Color.Companion.getUnspecified-0d7_KjU())) {
            shadow = new Shadow(jM52getComposeColormxwnekA$default2, OffsetKt.Offset(typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_shadowDx, 0.0f), typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_shadowDy, 0.0f)), typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_shadowRadius, 0.0f), (DefaultConstructorMarker) null);
        } else {
            shadow = null;
        }
        if (typedArray2.hasValue(R.styleable.ComposeThemeAdapterTextAppearance_android_letterSpacing)) {
            em = TextUnitKt.getEm(typedArray2.getFloat(R.styleable.ComposeThemeAdapterTextAppearance_android_letterSpacing, 0.0f));
        } else {
            em = TextUnitKt.getEm(0);
        }
        TextStyle textStyle2 = new TextStyle(j, jM54getTextUnitlGoEivg$default, fontWeight, FontStyle.box-impl(i6), (FontSynthesis) null, fontFamily2, string2, em, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow, (TextAlign) null, (TextDirection) null, j2, (TextIndent) null, 188176, (DefaultConstructorMarker) null);
        typedArray2.recycle();
        return textStyle2;
    }

    public static final CornerBasedShape parseShapeAppearance(Context context, int i, CornerBasedShape cornerBasedShape, LayoutDirection layoutDirection) {
        CornerBasedShape roundedCornerShape;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cornerBasedShape, "fallbackShape");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.ComposeThemeAdapterShapeAppearance);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…meAdapterShapeAppearance)");
        CornerSize cornerSizeOrNull = getCornerSizeOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterShapeAppearance_cornerSize);
        CornerSize cornerSizeOrNull2 = getCornerSizeOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterShapeAppearance_cornerSizeTopLeft);
        CornerSize cornerSizeOrNull3 = getCornerSizeOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterShapeAppearance_cornerSizeTopRight);
        CornerSize cornerSizeOrNull4 = getCornerSizeOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterShapeAppearance_cornerSizeBottomLeft);
        CornerSize cornerSizeOrNull5 = getCornerSizeOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterShapeAppearance_cornerSizeBottomRight);
        boolean z = layoutDirection == LayoutDirection.Rtl;
        CornerSize topStart = z ? cornerSizeOrNull3 : cornerSizeOrNull2;
        if (!z) {
            cornerSizeOrNull2 = cornerSizeOrNull3;
        }
        CornerSize cornerSize = z ? cornerSizeOrNull5 : cornerSizeOrNull4;
        if (!z) {
            cornerSizeOrNull4 = cornerSizeOrNull5;
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.ComposeThemeAdapterShapeAppearance_cornerFamily, 0);
        if (i2 == 0) {
            if (topStart == null) {
                topStart = cornerSizeOrNull == null ? cornerBasedShape.getTopStart() : cornerSizeOrNull;
            }
            if (cornerSizeOrNull2 == null) {
                cornerSizeOrNull2 = cornerSizeOrNull == null ? cornerBasedShape.getTopEnd() : cornerSizeOrNull;
            }
            if (cornerSizeOrNull4 == null) {
                cornerSizeOrNull4 = cornerSizeOrNull == null ? cornerBasedShape.getBottomEnd() : cornerSizeOrNull;
            }
            if (cornerSize != null) {
                cornerSizeOrNull = cornerSize;
            } else if (cornerSizeOrNull == null) {
                cornerSizeOrNull = cornerBasedShape.getBottomStart();
            }
            roundedCornerShape = new RoundedCornerShape(topStart, cornerSizeOrNull2, cornerSizeOrNull4, cornerSizeOrNull);
        } else if (i2 == 1) {
            if (topStart == null) {
                topStart = cornerSizeOrNull == null ? cornerBasedShape.getTopStart() : cornerSizeOrNull;
            }
            if (cornerSizeOrNull2 == null) {
                cornerSizeOrNull2 = cornerSizeOrNull == null ? cornerBasedShape.getTopEnd() : cornerSizeOrNull;
            }
            if (cornerSizeOrNull4 == null) {
                cornerSizeOrNull4 = cornerSizeOrNull == null ? cornerBasedShape.getBottomEnd() : cornerSizeOrNull;
            }
            if (cornerSize != null) {
                cornerSizeOrNull = cornerSize;
            } else if (cornerSizeOrNull == null) {
                cornerSizeOrNull = cornerBasedShape.getBottomStart();
            }
            roundedCornerShape = (CornerBasedShape) new CutCornerShape(topStart, cornerSizeOrNull2, cornerSizeOrNull4, cornerSizeOrNull);
        } else {
            throw new IllegalArgumentException("Unknown cornerFamily set in ShapeAppearance");
        }
        typedArrayObtainStyledAttributes.recycle();
        return roundedCornerShape;
    }

    /* JADX INFO: renamed from: getComposeColor-mxwnekA$default, reason: not valid java name */
    public static /* synthetic */ long m52getComposeColormxwnekA$default(TypedArray typedArray, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = Color.Companion.getUnspecified-0d7_KjU();
        }
        return m51getComposeColormxwnekA(typedArray, i, j);
    }

    /* JADX INFO: renamed from: getComposeColor-mxwnekA, reason: not valid java name */
    public static final long m51getComposeColormxwnekA(TypedArray typedArray, int i, long j) {
        Intrinsics.checkNotNullParameter(typedArray, "$this$getComposeColor");
        return typedArray.hasValue(i) ? ColorKt.Color(TypedArrayKt.getColorOrThrow(typedArray, i)) : j;
    }

    public static final FontFamilyWithWeight getFontFamilyOrNull(TypedArray typedArray, int i) {
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        ThreadLocal<TypedValue> threadLocal = tempTypedValue;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        if (typedArray.getValue(i, typedValue2) && typedValue2.type == 3) {
            CharSequence charSequence = typedValue2.string;
            if (Intrinsics.areEqual(charSequence, "sans-serif")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getSansSerif(), null, 2, null);
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-thin")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getSansSerif(), FontWeight.Companion.getThin());
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-light")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getSansSerif(), FontWeight.Companion.getLight());
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-medium")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getSansSerif(), FontWeight.Companion.getMedium());
            }
            if (Intrinsics.areEqual(charSequence, "sans-serif-black")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getSansSerif(), FontWeight.Companion.getBlack());
            }
            if (Intrinsics.areEqual(charSequence, "serif")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getSerif(), null, 2, null);
            }
            if (Intrinsics.areEqual(charSequence, "cursive")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getCursive(), null, 2, null);
            }
            if (Intrinsics.areEqual(charSequence, "monospace")) {
                return new FontFamilyWithWeight(FontFamily.Companion.getMonospace(), null, 2, null);
            }
            if (typedValue2.resourceId != 0) {
                CharSequence charSequence2 = typedValue2.string;
                Intrinsics.checkNotNullExpressionValue(charSequence2, "tv.string");
                if (StringsKt.startsWith$default(charSequence2, "res/", false, 2, (Object) null)) {
                    CharSequence charSequence3 = typedValue2.string;
                    Intrinsics.checkNotNullExpressionValue(charSequence3, "tv.string");
                    if (StringsKt.endsWith$default(charSequence3, ".xml", false, 2, (Object) null)) {
                        Resources resources = typedArray.getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "resources");
                        FontFamily xmlFontFamily = parseXmlFontFamily(resources, typedValue2.resourceId);
                        if (xmlFontFamily != null) {
                            return new FontFamilyWithWeight(xmlFontFamily, null, 2, null);
                        }
                        return null;
                    }
                    return new FontFamilyWithWeight(FontKt.toFontFamily(FontKt.Font-YpTlLL0$default(typedValue2.resourceId, (FontWeight) null, 0, 0, 14, (Object) null)), null, 2, null);
                }
            }
        }
        return null;
    }

    private static final FontFamily parseXmlFontFamily(Resources resources, int i) {
        XmlResourceParser xml = resources.getXml(i);
        Intrinsics.checkNotNullExpressionValue(xml, "getXml(resourceId)");
        try {
            FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry = FontResourcesParserCompat.parse(xml, resources);
            if (!(fontFamilyFilesResourceEntry instanceof FontResourcesParserCompat.FontFamilyFilesResourceEntry)) {
                return null;
            }
            FontResourcesParserCompat.FontFileResourceEntry[] entries = fontFamilyFilesResourceEntry.getEntries();
            Intrinsics.checkNotNullExpressionValue(entries, "result.entries");
            FontResourcesParserCompat.FontFileResourceEntry[] fontFileResourceEntryArr = entries;
            ArrayList arrayList = new ArrayList(fontFileResourceEntryArr.length);
            for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFileResourceEntryArr) {
                arrayList.add(FontKt.Font-YpTlLL0$default(fontFileResourceEntry.getResourceId(), fontWeightOf(fontFileResourceEntry.getWeight()), fontFileResourceEntry.isItalic() ? FontStyle.Companion.getItalic-_-LCdwA() : FontStyle.Companion.getNormal-_-LCdwA(), 0, 8, (Object) null));
            }
            return FontFamilyKt.FontFamily(arrayList);
        } finally {
            xml.close();
        }
    }

    private static final FontWeight fontWeightOf(int i) {
        if (i >= 0 && i < 150) {
            return FontWeight.Companion.getW100();
        }
        if (150 <= i && i < 250) {
            return FontWeight.Companion.getW200();
        }
        if (250 <= i && i < 350) {
            return FontWeight.Companion.getW300();
        }
        if (350 <= i && i < 450) {
            return FontWeight.Companion.getW400();
        }
        if (450 <= i && i < 550) {
            return FontWeight.Companion.getW500();
        }
        if (550 <= i && i < 650) {
            return FontWeight.Companion.getW600();
        }
        if (650 <= i && i < 750) {
            return FontWeight.Companion.getW700();
        }
        if (750 <= i && i < 850) {
            return FontWeight.Companion.getW800();
        }
        if (850 <= i && i < 1000) {
            return FontWeight.Companion.getW900();
        }
        return FontWeight.Companion.getW400();
    }

    /* JADX INFO: renamed from: getTextUnit-lGoEivg$default, reason: not valid java name */
    public static /* synthetic */ long m54getTextUnitlGoEivg$default(TypedArray typedArray, int i, Density density, long j, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = TextUnit.Companion.getUnspecified-XSAIIZE();
        }
        return m53getTextUnitlGoEivg(typedArray, i, density, j);
    }

    /* JADX INFO: renamed from: getTextUnit-lGoEivg, reason: not valid java name */
    public static final long m53getTextUnitlGoEivg(TypedArray typedArray, int i, Density density, long j) {
        Intrinsics.checkNotNullParameter(typedArray, "$this$getTextUnit");
        Intrinsics.checkNotNullParameter(density, "density");
        TextUnit textUnitOrNull = getTextUnitOrNull(typedArray, i, density);
        return textUnitOrNull != null ? textUnitOrNull.unbox-impl() : j;
    }

    public static final TextUnit getTextUnitOrNull(TypedArray typedArray, int i, Density density) {
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        Intrinsics.checkNotNullParameter(density, "density");
        ThreadLocal<TypedValue> threadLocal = tempTypedValue;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        if (!typedArray.getValue(i, typedValue2) || typedValue2.type != 5) {
            return null;
        }
        int complexUnit = typedValue2.getComplexUnit();
        if (complexUnit == 1) {
            return TextUnit.box-impl(TextUnitKt.getEm(TypedValue.complexToFloat(typedValue2.data)));
        }
        if (complexUnit == 2) {
            return TextUnit.box-impl(TextUnitKt.getSp(TypedValue.complexToFloat(typedValue2.data)));
        }
        return TextUnit.box-impl(density.toSp-kPz2Gy4(typedArray.getDimension(i, 0.0f)));
    }

    public static final CornerSize getCornerSizeOrNull(TypedArray typedArray, int i) {
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        ThreadLocal<TypedValue> threadLocal = tempTypedValue;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        if (!typedArray.getValue(i, typedValue2)) {
            return null;
        }
        int i2 = typedValue2.type;
        if (i2 != 5) {
            if (i2 != 6) {
                return null;
            }
            return CornerSizeKt.CornerSize(typedValue2.getFraction(1.0f, 1.0f));
        }
        int complexUnit = typedValue2.getComplexUnit();
        if (complexUnit == 0) {
            return CornerSizeKt.CornerSize(TypedValue.complexToFloat(typedValue2.data));
        }
        if (complexUnit == 1) {
            return CornerSizeKt.CornerSize-0680j_4(Dp.constructor-impl(TypedValue.complexToFloat(typedValue2.data)));
        }
        return CornerSizeKt.CornerSize(typedArray.getDimensionPixelSize(i, 0));
    }

    private static final int getComplexUnitCompat(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }
}
