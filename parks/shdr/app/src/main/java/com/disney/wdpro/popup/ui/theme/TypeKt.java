package com.disney.wdpro.popup.ui.theme;

import androidx.compose.material.Typography;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.SystemFontFamily;
import androidx.compose.ui.unit.TextUnitKt;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class TypeKt {
    private static final Typography Typography;

    static {
        Color.Companion companion = Color.Companion;
        long jM522getWhite0d7_KjU = companion.m522getWhite0d7_KjU();
        FontFamily.Companion companion2 = FontFamily.Companion;
        SystemFontFamily systemFontFamily = companion2.getDefault();
        FontWeight.Companion companion3 = FontWeight.Companion;
        TextStyle textStyle = new TextStyle(jM522getWhite0d7_KjU, TextUnitKt.getSp(16), companion3.getBold(), null, null, systemFontFamily, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, null, TextUnitKt.getSp(22), null, 196440, null);
        long jColor = ColorKt.Color(4280032833L);
        FontFamily FontFamily = FontFamilyKt.FontFamily(FontKt.m1174FontYpTlLL0$default(R.font.shdr_mulan_normal, null, 0, 0, 14, null));
        TextStyle textStyle2 = new TextStyle(jColor, TextUnitKt.getSp(18), companion3.getSemiBold(), null, null, FontFamily, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, null, TextUnitKt.getSp(24), null, 196440, null);
        long jM522getWhite0d7_KjU2 = companion.m522getWhite0d7_KjU();
        SystemFontFamily systemFontFamily2 = companion2.getDefault();
        TextStyle textStyle3 = new TextStyle(jM522getWhite0d7_KjU2, TextUnitKt.getSp(16), companion3.getNormal(), null, null, systemFontFamily2, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, null, TextUnitKt.getSp(24), null, 196440, null);
        TextStyle textStyle4 = new TextStyle(companion.m522getWhite0d7_KjU(), TextUnitKt.getSp(14), companion3.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, null, TextUnitKt.getSp(28), null, 196472, null);
        long jColor2 = ColorKt.Color(4282993511L);
        FontFamily FontFamily2 = FontFamilyKt.FontFamily(FontKt.m1174FontYpTlLL0$default(R.font.shdr_mulan_normal, null, 0, 0, 14, null));
        Typography = new Typography(null, null, null, null, null, null, textStyle, textStyle2, textStyle3, textStyle4, new TextStyle(jColor2, TextUnitKt.getSp(14), companion3.getNormal(), null, null, FontFamily2, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, null, TextUnitKt.getSp(20), null, 196440, null), new TextStyle(companion.m522getWhite0d7_KjU(), TextUnitKt.getSp(16), companion3.getSemiBold(), null, null, FontFamilyKt.FontFamily(FontKt.m1174FontYpTlLL0$default(R.font.shdr_mulan_normal, null, 0, 0, 14, null)), null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262104, null), null, null, 12351, null);
    }

    public static final Typography getTypography() {
        return Typography;
    }
}
