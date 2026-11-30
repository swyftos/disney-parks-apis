package com.google.accompanist.appcompattheme;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.TypedArrayKt;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TypedArrayUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a+\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0000\u001a\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0003\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"tempTypedValue", "Ljava/lang/ThreadLocal;", "Landroid/util/TypedValue;", "fontWeightOf", "Landroidx/compose/ui/text/font/FontWeight;", "weight", "", "getComposeColor", "Landroidx/compose/ui/graphics/Color;", "Landroid/content/res/TypedArray;", "index", "fallbackColor", "getComposeColor-mxwnekA", "(Landroid/content/res/TypedArray;IJ)J", "getFontFamilyOrNull", "Lcom/google/accompanist/appcompattheme/FontFamilyWithWeight;", "parseXmlFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "Landroid/content/res/Resources;", "resourceId", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TypedArrayUtilsKt {
    private static final ThreadLocal<TypedValue> tempTypedValue = new ThreadLocal<>();

    /* JADX INFO: renamed from: getComposeColor-mxwnekA$default, reason: not valid java name */
    public static /* synthetic */ long m189getComposeColormxwnekA$default(TypedArray typedArray, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = Color.Companion.getUnspecified-0d7_KjU();
        }
        return m188getComposeColormxwnekA(typedArray, i, j);
    }

    /* JADX INFO: renamed from: getComposeColor-mxwnekA, reason: not valid java name */
    public static final long m188getComposeColormxwnekA(TypedArray typedArray, int i, long j) {
        Intrinsics.checkNotNullParameter(typedArray, "$this$getComposeColor");
        return typedArray.hasValue(i) ? androidx.compose.ui.graphics.ColorKt.Color(TypedArrayKt.getColorOrThrow(typedArray, i)) : j;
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
            if (Intrinsics.areEqual(charSequence, C.SANS_SERIF_NAME)) {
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
            if (Intrinsics.areEqual(charSequence, C.SERIF_NAME)) {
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
                if (StringsKt.startsWith$default(charSequence2, "res/font", false, 2, (Object) null)) {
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
}
