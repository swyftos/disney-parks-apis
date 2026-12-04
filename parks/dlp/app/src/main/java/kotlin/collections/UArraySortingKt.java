package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-oBK06Vg", "sortArray--nroSd4", "sortArray-Aa5vz7o", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UArraySortingKt {
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m342partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM239getw2LRezQ = UByteArray.m239getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM239getw2LRezQ = UByteArray.m239getw2LRezQ(bArr, i) & UByte.MAX_VALUE;
                i3 = bM239getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM239getw2LRezQ, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m239getw2LRezQ(bArr, i2) & UByte.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM239getw2LRezQ2 = UByteArray.m239getw2LRezQ(bArr, i);
                UByteArray.m244setVurrAj0(bArr, i, UByteArray.m239getw2LRezQ(bArr, i2));
                UByteArray.m244setVurrAj0(bArr, i2, bM239getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m346quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM342partition4UcCI2c = m342partition4UcCI2c(bArr, i, i2);
        int i3 = iM342partition4UcCI2c - 1;
        if (i < i3) {
            m346quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM342partition4UcCI2c < i2) {
            m346quickSort4UcCI2c(bArr, iM342partition4UcCI2c, i2);
        }
    }

    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m343partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM314getMh2AYeg = UShortArray.m314getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM314getMh2AYeg = UShortArray.m314getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM314getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM314getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m314getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM314getMh2AYeg2 = UShortArray.m314getMh2AYeg(sArr, i);
                UShortArray.m319set01HTLdE(sArr, i, UShortArray.m314getMh2AYeg(sArr, i2));
                UShortArray.m319set01HTLdE(sArr, i2, sM314getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m347quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM343partitionAa5vz7o = m343partitionAa5vz7o(sArr, i, i2);
        int i3 = iM343partitionAa5vz7o - 1;
        if (i < i3) {
            m347quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM343partitionAa5vz7o < i2) {
            m347quickSortAa5vz7o(sArr, iM343partitionAa5vz7o, i2);
        }
    }

    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m344partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM264getpVg5ArA = UIntArray.m264getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m264getpVg5ArA(iArr, i), iM264getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m264getpVg5ArA(iArr, i2), iM264getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM264getpVg5ArA2 = UIntArray.m264getpVg5ArA(iArr, i);
                UIntArray.m269setVXSXFK8(iArr, i, UIntArray.m264getpVg5ArA(iArr, i2));
                UIntArray.m269setVXSXFK8(iArr, i2, iM264getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m348quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM344partitionoBK06Vg = m344partitionoBK06Vg(iArr, i, i2);
        int i3 = iM344partitionoBK06Vg - 1;
        if (i < i3) {
            m348quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM344partitionoBK06Vg < i2) {
            m348quickSortoBK06Vg(iArr, iM344partitionoBK06Vg, i2);
        }
    }

    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m341partitionnroSd4(long[] jArr, int i, int i2) {
        long jM289getsVKNKU = ULongArray.m289getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m289getsVKNKU(jArr, i), jM289getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m289getsVKNKU(jArr, i2), jM289getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM289getsVKNKU2 = ULongArray.m289getsVKNKU(jArr, i);
                ULongArray.m294setk8EXiF4(jArr, i, ULongArray.m289getsVKNKU(jArr, i2));
                ULongArray.m294setk8EXiF4(jArr, i2, jM289getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m345quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM341partitionnroSd4 = m341partitionnroSd4(jArr, i, i2);
        int i3 = iM341partitionnroSd4 - 1;
        if (i < i3) {
            m345quickSortnroSd4(jArr, i, i3);
        }
        if (iM341partitionnroSd4 < i2) {
            m345quickSortnroSd4(jArr, iM341partitionnroSd4, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m350sortArray4UcCI2c(@NotNull byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m346quickSort4UcCI2c(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m351sortArrayAa5vz7o(@NotNull short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m347quickSortAa5vz7o(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m352sortArrayoBK06Vg(@NotNull int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m348quickSortoBK06Vg(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m349sortArraynroSd4(@NotNull long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m345quickSortnroSd4(array, i, i2 - 1);
    }
}
