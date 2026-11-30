package com.disney.wdpro.paymentsui.barcodescanner.client;

import android.content.Intent;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class DecodeFormatManager {
    static final Set<com.google.zxing.a> AZTEC_FORMATS;
    private static final Pattern COMMA_PATTERN = Pattern.compile(",");
    static final Set<com.google.zxing.a> DATA_MATRIX_FORMATS;
    private static final Map<String, Set<com.google.zxing.a>> FORMATS_FOR_MODE;
    static final Set<com.google.zxing.a> INDUSTRIAL_FORMATS;
    private static final Set<com.google.zxing.a> ONE_D_FORMATS;
    static final Set<com.google.zxing.a> PDF417_FORMATS;
    static final Set<com.google.zxing.a> PRODUCT_FORMATS;
    static final Set<com.google.zxing.a> QR_CODE_FORMATS;

    static {
        EnumSet enumSetOf = EnumSet.of(com.google.zxing.a.QR_CODE);
        QR_CODE_FORMATS = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(com.google.zxing.a.DATA_MATRIX);
        DATA_MATRIX_FORMATS = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(com.google.zxing.a.AZTEC);
        AZTEC_FORMATS = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(com.google.zxing.a.PDF_417);
        PDF417_FORMATS = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(com.google.zxing.a.UPC_A, com.google.zxing.a.UPC_E, com.google.zxing.a.EAN_13, com.google.zxing.a.EAN_8, com.google.zxing.a.RSS_14, com.google.zxing.a.RSS_EXPANDED);
        PRODUCT_FORMATS = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(com.google.zxing.a.CODE_39, com.google.zxing.a.CODE_93, com.google.zxing.a.CODE_128, com.google.zxing.a.ITF, com.google.zxing.a.CODABAR);
        INDUSTRIAL_FORMATS = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        ONE_D_FORMATS = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        FORMATS_FOR_MODE = map;
        map.put(DpayBarcodeIntents.Scan.ONE_D_MODE, enumSetCopyOf);
        map.put(DpayBarcodeIntents.Scan.PRODUCT_MODE, enumSetOf5);
        map.put(DpayBarcodeIntents.Scan.QR_CODE_MODE, enumSetOf);
        map.put(DpayBarcodeIntents.Scan.DATA_MATRIX_MODE, enumSetOf2);
        map.put(DpayBarcodeIntents.Scan.AZTEC_MODE, enumSetOf3);
        map.put(DpayBarcodeIntents.Scan.PDF417_MODE, enumSetOf4);
    }

    private DecodeFormatManager() {
    }

    public static Set<com.google.zxing.a> parseDecodeFormats(Intent intent) {
        String stringExtra = intent.getStringExtra(DpayBarcodeIntents.Scan.FORMATS);
        return parseDecodeFormats(stringExtra != null ? Arrays.asList(COMMA_PATTERN.split(stringExtra)) : null, intent.getStringExtra(DpayBarcodeIntents.Scan.MODE));
    }

    private static Set<com.google.zxing.a> parseDecodeFormats(Iterable<String> iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(com.google.zxing.a.class);
            try {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(com.google.zxing.a.valueOf(it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return FORMATS_FOR_MODE.get(str);
        }
        return null;
    }
}
