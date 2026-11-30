package sd0;

import com.google.protobuf.Field;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class u {
    public static int a(int i) {
        switch (i) {
            case UNKNOWN_PREFIX_VALUE:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return 9;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return 10;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return 11;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
            default:
                return 0;
            case 16:
                return 17;
        }
    }
}
