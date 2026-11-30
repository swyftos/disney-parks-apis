package com.disney.wdpro.scanner.zxing.client.managers;

import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.google.zxing.a;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DecodeFormatManager {
    public static final Set<a> AZTEC_FORMATS;
    public static final Set<a> DATA_MATRIX_FORMATS;
    private static final Map<String, Set<a>> FORMATS_FOR_MODE;
    public static final Set<a> INDUSTRIAL_FORMATS;
    private static final Set<a> ONE_D_FORMATS;
    public static final Set<a> PDF417_FORMATS;
    public static final Set<a> PRODUCT_FORMATS;
    public static final Set<a> QR_CODE_FORMATS;

    static {
        EnumSet enumSetOf = EnumSet.of(a.QR_CODE);
        QR_CODE_FORMATS = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(a.DATA_MATRIX);
        DATA_MATRIX_FORMATS = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(a.AZTEC);
        AZTEC_FORMATS = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(a.PDF_417);
        PDF417_FORMATS = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(a.UPC_A, a.UPC_E, a.EAN_13, a.EAN_8, a.RSS_14, a.RSS_EXPANDED);
        PRODUCT_FORMATS = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(a.CODE_39, a.CODE_93, a.CODE_128, a.ITF, a.CODABAR);
        INDUSTRIAL_FORMATS = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        ONE_D_FORMATS = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        FORMATS_FOR_MODE = map;
        map.put(Constants.ONE_D_MODE, enumSetCopyOf);
        map.put(Constants.PRODUCT_MODE, enumSetOf5);
        map.put(Constants.QR_CODE_MODE, enumSetOf);
        map.put(Constants.DATA_MATRIX_MODE, enumSetOf2);
        map.put(Constants.AZTEC_MODE, enumSetOf3);
        map.put(Constants.PDF417_MODE, enumSetOf4);
    }

    private DecodeFormatManager() {
    }
}
