package d70;

import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class c {
    public static final Set<vd0.a> AZTEC_FORMATS;
    public static final Set<vd0.a> DATA_MATRIX_FORMATS;
    private static final Map<String, Set<vd0.a>> FORMATS_FOR_MODE;
    public static final Set<vd0.a> INDUSTRIAL_FORMATS;
    private static final Set<vd0.a> ONE_D_FORMATS;
    public static final Set<vd0.a> PDF417_FORMATS;
    public static final Set<vd0.a> PRODUCT_FORMATS;
    public static final Set<vd0.a> QR_CODE_FORMATS;

    static {
        EnumSet enumSetOf = EnumSet.of(vd0.a.QR_CODE);
        QR_CODE_FORMATS = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(vd0.a.DATA_MATRIX);
        DATA_MATRIX_FORMATS = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(vd0.a.AZTEC);
        AZTEC_FORMATS = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(vd0.a.PDF_417);
        PDF417_FORMATS = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(vd0.a.UPC_A, vd0.a.UPC_E, vd0.a.EAN_13, vd0.a.EAN_8, vd0.a.RSS_14, vd0.a.RSS_EXPANDED);
        PRODUCT_FORMATS = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(vd0.a.CODE_39, vd0.a.CODE_93, vd0.a.CODE_128, vd0.a.ITF, vd0.a.CODABAR);
        INDUSTRIAL_FORMATS = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        ONE_D_FORMATS = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        FORMATS_FOR_MODE = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }
}
