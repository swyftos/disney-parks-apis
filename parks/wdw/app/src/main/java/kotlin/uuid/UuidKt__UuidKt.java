package kotlin.uuid;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.HexExtensionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\n\u001a\n\u0010\u0003\u001a\u00020\u0004H\u0081\u0080\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0081\u0080\u0004\u001a\u0016\u0010\b\u001a\u00020\t*\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001H\u0080\u0080\u0004\u001a.\u0010\u000b\u001a\u00020\f*\u00020\t2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0081\u0080\u0004\u001a\u001e\u0010\u0011\u001a\u00020\f*\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\tH\u0080\u0080\u0004\u001a\u0012\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0081\u0080\u0004\u001a\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0081\u0080\u0004\u001af\u0010\u0017\u001a\u00020\f*\u00020\u00152\u0006\u0010\n\u001a\u00020\u00012K\u0010\u0018\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0019H\u0080\u0088\u0004ø\u0001\u0000\u001ab\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152K\u0010\u0018\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f0\u0019H\u0081\u0088\u0004ø\u0001\u0000\u001a\u0012\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0015H\u0081\u0080\u0004\u001a\u0014\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u0015H\u0081\u0080\u0004\u001ab\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00152K\u0010\u0018\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u001f0\u0019H\u0081\u0088\u0004ø\u0001\u0000\u001a\u001b\u0010$\u001a\u00020\u0015*\u00020\u00152\u0006\u0010%\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b&\u001a\u001b\u0010$\u001a\u00020\u0015*\u00020\u00072\u0006\u0010'\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b&\u001a\"\u0010(\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0001H\u0080\u0080\u0004\"\u000f\u0010\u0000\u001a\u00020\u0001X\u0082Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010\u0002\u001a\u00020\u0001X\u0082Ô\b¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"UUID_HEX_LENGTH", "", "UUID_HEX_DASH_LENGTH", "secureRandomUuid", "Lkotlin/uuid/Uuid;", "uuidFromRandomBytes", "randomBytes", "", "getLongAtCommonImpl", "", "index", "formatBytesIntoCommonImpl", "", "dst", "dstOffset", "startIndex", "endIndex", "setLongAtCommonImpl", "value", "uuidParseHexDashCommonImpl", "hexDashString", "", "uuidParseHexDashOrNullCommonImpl", "uuidCheckHyphenAt", "onError", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "inputString", "errorDescription", "errorPosition", "", "uuidParseHexCommonImpl", "hexString", "uuidParseHexOrNullCommonImpl", "errorIndex", "truncateForErrorMessage", "maxLength", "truncateForErrorMessage$UuidKt__UuidKt", "maxSize", "uuidThrowUnexpectedCharacterException", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension({"SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n+ 2 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n1#1,1056:1\n897#1,5:1057\n902#1:1071\n889#1,2:1072\n903#1:1074\n904#1:1081\n889#1,2:1082\n905#1:1084\n906#1:1091\n889#1,2:1092\n907#1:1094\n908#1:1101\n889#1,2:1102\n909#1:1104\n911#1,3:1111\n897#1,5:1114\n902#1:1128\n889#1,2:1129\n903#1:1131\n904#1:1138\n889#1,2:1139\n905#1:1141\n906#1:1148\n889#1,2:1149\n907#1:1151\n908#1:1158\n889#1,2:1159\n909#1:1161\n911#1,3:1168\n889#1,2:1180\n889#1,2:1191\n889#1,2:1202\n889#1,2:1213\n943#1:1224\n944#1:1234\n945#1:1241\n943#1:1242\n944#1:1252\n945#1:1259\n1201#2,3:1062\n1229#2,5:1065\n1205#2:1070\n1229#2,5:1075\n1205#2:1080\n1229#2,5:1085\n1205#2:1090\n1229#2,5:1095\n1205#2:1100\n1229#2,5:1105\n1205#2:1110\n1201#2,3:1119\n1229#2,5:1122\n1205#2:1127\n1229#2,5:1132\n1205#2:1137\n1229#2,5:1142\n1205#2:1147\n1229#2,5:1152\n1205#2:1157\n1229#2,5:1162\n1205#2:1167\n1201#2,3:1171\n1229#2,5:1174\n1205#2:1179\n1201#2,3:1182\n1229#2,5:1185\n1205#2:1190\n1201#2,3:1193\n1229#2,5:1196\n1205#2:1201\n1201#2,3:1204\n1229#2,5:1207\n1205#2:1212\n1201#2,3:1215\n1229#2,5:1218\n1205#2:1223\n1201#2,3:1225\n1229#2,5:1228\n1205#2:1233\n1229#2,5:1235\n1205#2:1240\n1201#2,3:1243\n1229#2,5:1246\n1205#2:1251\n1229#2,5:1253\n1205#2:1258\n1201#2,3:1260\n1229#2,5:1263\n1205#2:1268\n1201#2,3:1269\n1229#2,5:1272\n1205#2:1277\n*S KotlinDebug\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n*L\n873#1:1057,5\n873#1:1071\n873#1:1072,2\n873#1:1074\n873#1:1081\n873#1:1082,2\n873#1:1084\n873#1:1091\n873#1:1092,2\n873#1:1094\n873#1:1101\n873#1:1102,2\n873#1:1104\n873#1:1111,3\n880#1:1114,5\n880#1:1128\n880#1:1129,2\n880#1:1131\n880#1:1138\n880#1:1139,2\n880#1:1141\n880#1:1148\n880#1:1149,2\n880#1:1151\n880#1:1158\n880#1:1159,2\n880#1:1161\n880#1:1168,3\n902#1:1180,2\n904#1:1191,2\n906#1:1202,2\n908#1:1213,2\n925#1:1224\n925#1:1234\n925#1:1241\n932#1:1242\n932#1:1252\n932#1:1259\n873#1:1062,3\n873#1:1065,5\n873#1:1070\n873#1:1075,5\n873#1:1080\n873#1:1085,5\n873#1:1090\n873#1:1095,5\n873#1:1100\n873#1:1105,5\n873#1:1110\n880#1:1119,3\n880#1:1122,5\n880#1:1127\n880#1:1132,5\n880#1:1137\n880#1:1142,5\n880#1:1147\n880#1:1152,5\n880#1:1157\n880#1:1162,5\n880#1:1167\n901#1:1171,3\n901#1:1174,5\n901#1:1179\n903#1:1182,3\n903#1:1185,5\n903#1:1190\n905#1:1193,3\n905#1:1196,5\n905#1:1201\n907#1:1204,3\n907#1:1207,5\n907#1:1212\n909#1:1215,3\n909#1:1218,5\n909#1:1223\n925#1:1225,3\n925#1:1228,5\n925#1:1233\n925#1:1235,5\n925#1:1240\n932#1:1243,3\n932#1:1246,5\n932#1:1251\n932#1:1253,5\n932#1:1258\n943#1:1260,3\n943#1:1263,5\n943#1:1268\n944#1:1269,3\n944#1:1272,5\n944#1:1277\n*E\n"})
class UuidKt__UuidKt extends UuidKt__UuidJVMKt {
    private static final int UUID_HEX_DASH_LENGTH = 36;
    private static final int UUID_HEX_LENGTH = 32;

    @ExperimentalUuidApi
    public static final void formatBytesIntoCommonImpl(long j, @NotNull byte[] bArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bArr, "dst");
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = HexExtensionsKt.getBYTE_TO_LOWER_CASE_HEX_DIGITS()[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static final long getLongAtCommonImpl(@NotNull byte[] bArr, int i) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return (((long) bArr[i + 7]) & 255) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
    }

    @ExperimentalUuidApi
    @NotNull
    public static final Uuid secureRandomUuid() {
        byte[] bArr = new byte[16];
        UuidKt__UuidJVMKt.secureRandomBytes(bArr);
        return uuidFromRandomBytes(bArr);
    }

    public static final void setLongAtCommonImpl(@NotNull byte[] bArr, int i, long j) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i2 = 7;
        while (-1 < i2) {
            bArr[i] = (byte) (j >> (i2 << 3));
            i2--;
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String truncateForErrorMessage$UuidKt__UuidKt(String str, int i) {
        if (str.length() <= i) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append("...");
        return sb.toString();
    }

    public static final void uuidCheckHyphenAt(@NotNull String str, int i, @NotNull Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(function3, "onError");
        if (str.charAt(i) != '-') {
            function3.invoke(str, "'-' (hyphen)", Integer.valueOf(i));
        }
    }

    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidFromRandomBytes(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "randomBytes");
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & 63);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        return Uuid.Companion.fromByteArray(bArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidParseHexCommonImpl(@NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "hexString");
        int i = 0;
        long j = 0;
        while (true) {
            if (i >= 16) {
                long j2 = 0;
                for (int i2 = 16; i2 < 32; i2++) {
                    long j3 = j2 << 4;
                    char cCharAt = str.charAt(i2);
                    if ((cCharAt >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt] < 0) {
                        uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i2);
                        throw new KotlinNothingValueException();
                    }
                    j2 = j3 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt];
                }
                return Uuid.Companion.fromLongs(j, j2);
            }
            long j4 = j << 4;
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2] < 0) {
                uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i);
                throw new KotlinNothingValueException();
            }
            j = j4 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2];
            i++;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidParseHexDashCommonImpl(@NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "hexDashString");
        long j = 0;
        for (int i = 0; i < 8; i++) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt] < 0) {
                uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i);
                throw new KotlinNothingValueException();
            }
            j = j2 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt];
        }
        if (str.charAt(8) != '-') {
            uuidThrowUnexpectedCharacterException(str, "'-' (hyphen)", 8);
            throw new KotlinNothingValueException();
        }
        long j3 = 0;
        for (int i2 = 9; i2 < 13; i2++) {
            long j4 = j3 << 4;
            char cCharAt2 = str.charAt(i2);
            if ((cCharAt2 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2] < 0) {
                uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i2);
                throw new KotlinNothingValueException();
            }
            j3 = j4 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2];
        }
        if (str.charAt(13) != '-') {
            uuidThrowUnexpectedCharacterException(str, "'-' (hyphen)", 13);
            throw new KotlinNothingValueException();
        }
        long j5 = 0;
        for (int i3 = 14; i3 < 18; i3++) {
            long j6 = j5 << 4;
            char cCharAt3 = str.charAt(i3);
            if ((cCharAt3 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt3] < 0) {
                uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i3);
                throw new KotlinNothingValueException();
            }
            j5 = j6 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt3];
        }
        if (str.charAt(18) != '-') {
            uuidThrowUnexpectedCharacterException(str, "'-' (hyphen)", 18);
            throw new KotlinNothingValueException();
        }
        long j7 = 0;
        for (int i4 = 19; i4 < 23; i4++) {
            long j8 = j7 << 4;
            char cCharAt4 = str.charAt(i4);
            if ((cCharAt4 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt4] < 0) {
                uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i4);
                throw new KotlinNothingValueException();
            }
            j7 = j8 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt4];
        }
        if (str.charAt(23) != '-') {
            uuidThrowUnexpectedCharacterException(str, "'-' (hyphen)", 23);
            throw new KotlinNothingValueException();
        }
        long j9 = 0;
        for (int i5 = 24; i5 < UUID_HEX_DASH_LENGTH; i5++) {
            long j10 = j9 << 4;
            char cCharAt5 = str.charAt(i5);
            if ((cCharAt5 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt5] < 0) {
                uuidThrowUnexpectedCharacterException(str, "a hexadecimal digit", i5);
                throw new KotlinNothingValueException();
            }
            j9 = j10 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt5];
        }
        return Uuid.Companion.fromLongs((j << 32) | (j3 << 16) | j5, (j7 << 48) | j9);
    }

    @ExperimentalUuidApi
    @Nullable
    public static final Uuid uuidParseHexDashOrNullCommonImpl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "hexDashString");
        long j = 0;
        for (int i = 0; i < 8; i++) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt] < 0) {
                return null;
            }
            j = j2 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt];
        }
        if (str.charAt(8) != '-') {
            return null;
        }
        long j3 = 0;
        for (int i2 = 9; i2 < 13; i2++) {
            long j4 = j3 << 4;
            char cCharAt2 = str.charAt(i2);
            if ((cCharAt2 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2] < 0) {
                return null;
            }
            j3 = j4 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2];
        }
        if (str.charAt(13) != '-') {
            return null;
        }
        long j5 = 0;
        for (int i3 = 14; i3 < 18; i3++) {
            long j6 = j5 << 4;
            char cCharAt3 = str.charAt(i3);
            if ((cCharAt3 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt3] < 0) {
                return null;
            }
            j5 = j6 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt3];
        }
        if (str.charAt(18) != '-') {
            return null;
        }
        long j7 = 0;
        for (int i4 = 19; i4 < 23; i4++) {
            long j8 = j7 << 4;
            char cCharAt4 = str.charAt(i4);
            if ((cCharAt4 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt4] < 0) {
                return null;
            }
            j7 = j8 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt4];
        }
        if (str.charAt(23) != '-') {
            return null;
        }
        long j9 = 0;
        for (int i5 = 24; i5 < UUID_HEX_DASH_LENGTH; i5++) {
            long j10 = j9 << 4;
            char cCharAt5 = str.charAt(i5);
            if ((cCharAt5 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt5] < 0) {
                return null;
            }
            j9 = j10 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt5];
        }
        return Uuid.Companion.fromLongs((j << 32) | (j3 << 16) | j5, (j7 << 48) | j9);
    }

    @ExperimentalUuidApi
    @Nullable
    public static final Uuid uuidParseHexOrNullCommonImpl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "hexString");
        int i = 0;
        long j = 0;
        while (true) {
            if (i >= 16) {
                long j2 = 0;
                for (int i2 = 16; i2 < 32; i2++) {
                    long j3 = j2 << 4;
                    char cCharAt = str.charAt(i2);
                    if ((cCharAt >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt] < 0) {
                        return null;
                    }
                    j2 = j3 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt];
                }
                return Uuid.Companion.fromLongs(j, j2);
            }
            long j4 = j << 4;
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2] < 0) {
                return null;
            }
            j = j4 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2];
            i++;
        }
    }

    @NotNull
    public static final Void uuidThrowUnexpectedCharacterException(@NotNull String str, @NotNull String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "inputString");
        Intrinsics.checkNotNullParameter(str2, "errorDescription");
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i + ", but was '" + str.charAt(i) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String truncateForErrorMessage$UuidKt__UuidKt(byte[] bArr, int i) {
        return ArraysKt.joinToString$default(bArr, (CharSequence) null, "[", "]", i, (CharSequence) null, (Function1) null, 49, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidParseHexCommonImpl(@NotNull String str, @NotNull Function3 function3) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "hexString");
        Intrinsics.checkNotNullParameter(function3, "onError");
        int i = 0;
        long j = 0;
        while (true) {
            if (i < 16) {
                long j2 = j << 4;
                char cCharAt = str.charAt(i);
                if ((cCharAt >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt] < 0) {
                    function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i));
                    throw new KotlinNothingValueException();
                }
                j = j2 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt];
                i++;
            } else {
                long j3 = 0;
                for (int i2 = 16; i2 < 32; i2++) {
                    long j4 = j3 << 4;
                    char cCharAt2 = str.charAt(i2);
                    if ((cCharAt2 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2] < 0) {
                        function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i2));
                        throw new KotlinNothingValueException();
                    }
                    j3 = j4 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2];
                }
                return Uuid.Companion.fromLongs(j, j3);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidParseHexDashCommonImpl(@NotNull String str, @NotNull Function3 function3) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "hexDashString");
        Intrinsics.checkNotNullParameter(function3, "onError");
        long j = 0;
        for (int i = 0; i < 8; i++) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt] < 0) {
                function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i));
                throw new KotlinNothingValueException();
            }
            j = j2 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt];
        }
        if (str.charAt(8) != '-') {
            function3.invoke(str, "'-' (hyphen)", 8);
        }
        long j3 = 0;
        for (int i2 = 9; i2 < 13; i2++) {
            long j4 = j3 << 4;
            char cCharAt2 = str.charAt(i2);
            if ((cCharAt2 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2] < 0) {
                function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i2));
                throw new KotlinNothingValueException();
            }
            j3 = j4 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt2];
        }
        if (str.charAt(13) != '-') {
            function3.invoke(str, "'-' (hyphen)", 13);
        }
        long j5 = 0;
        for (int i3 = 14; i3 < 18; i3++) {
            long j6 = j5 << 4;
            char cCharAt3 = str.charAt(i3);
            if ((cCharAt3 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt3] < 0) {
                function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i3));
                throw new KotlinNothingValueException();
            }
            j5 = j6 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt3];
        }
        if (str.charAt(18) != '-') {
            function3.invoke(str, "'-' (hyphen)", 18);
        }
        long j7 = 0;
        for (int i4 = 19; i4 < 23; i4++) {
            long j8 = j7 << 4;
            char cCharAt4 = str.charAt(i4);
            if ((cCharAt4 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt4] < 0) {
                function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i4));
                throw new KotlinNothingValueException();
            }
            j7 = j8 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt4];
        }
        if (str.charAt(23) != '-') {
            function3.invoke(str, "'-' (hyphen)", 23);
        }
        long j9 = 0;
        for (int i5 = 24; i5 < UUID_HEX_DASH_LENGTH; i5++) {
            long j10 = j9 << 4;
            char cCharAt5 = str.charAt(i5);
            if ((cCharAt5 >>> '\b') != 0 || HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt5] < 0) {
                function3.invoke(str, "a hexadecimal digit", Integer.valueOf(i5));
                throw new KotlinNothingValueException();
            }
            j9 = j10 | HexExtensionsKt.access$getHEX_DIGITS_TO_LONG_DECIMAL$p()[cCharAt5];
        }
        return Uuid.Companion.fromLongs((j << 32) | (j3 << 16) | j5, (j7 << 48) | j9);
    }
}
