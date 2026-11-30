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

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m7871partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM7487getw2LRezQ = UByteArray.m7487getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM7487getw2LRezQ = UByteArray.m7487getw2LRezQ(bArr, i) & UByte.MAX_VALUE;
                i3 = bM7487getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM7487getw2LRezQ, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m7487getw2LRezQ(bArr, i2) & UByte.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM7487getw2LRezQ2 = UByteArray.m7487getw2LRezQ(bArr, i);
                UByteArray.m7492setVurrAj0(bArr, i, UByteArray.m7487getw2LRezQ(bArr, i2));
                UByteArray.m7492setVurrAj0(bArr, i2, bM7487getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m7875quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM7871partition4UcCI2c = m7871partition4UcCI2c(bArr, i, i2);
        int i3 = iM7871partition4UcCI2c - 1;
        if (i < i3) {
            m7875quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM7871partition4UcCI2c < i2) {
            m7875quickSort4UcCI2c(bArr, iM7871partition4UcCI2c, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m7872partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM7750getMh2AYeg = UShortArray.m7750getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM7750getMh2AYeg = UShortArray.m7750getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM7750getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM7750getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m7750getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM7750getMh2AYeg2 = UShortArray.m7750getMh2AYeg(sArr, i);
                UShortArray.m7755set01HTLdE(sArr, i, UShortArray.m7750getMh2AYeg(sArr, i2));
                UShortArray.m7755set01HTLdE(sArr, i2, sM7750getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m7876quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM7872partitionAa5vz7o = m7872partitionAa5vz7o(sArr, i, i2);
        int i3 = iM7872partitionAa5vz7o - 1;
        if (i < i3) {
            m7876quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM7872partitionAa5vz7o < i2) {
            m7876quickSortAa5vz7o(sArr, iM7872partitionAa5vz7o, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m7873partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM7566getpVg5ArA = UIntArray.m7566getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m7566getpVg5ArA(iArr, i), iM7566getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m7566getpVg5ArA(iArr, i2), iM7566getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM7566getpVg5ArA2 = UIntArray.m7566getpVg5ArA(iArr, i);
                UIntArray.m7571setVXSXFK8(iArr, i, UIntArray.m7566getpVg5ArA(iArr, i2));
                UIntArray.m7571setVXSXFK8(iArr, i2, iM7566getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m7877quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM7873partitionoBK06Vg = m7873partitionoBK06Vg(iArr, i, i2);
        int i3 = iM7873partitionoBK06Vg - 1;
        if (i < i3) {
            m7877quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM7873partitionoBK06Vg < i2) {
            m7877quickSortoBK06Vg(iArr, iM7873partitionoBK06Vg, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m7870partitionnroSd4(long[] jArr, int i, int i2) {
        long jM7645getsVKNKU = ULongArray.m7645getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m7645getsVKNKU(jArr, i), jM7645getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m7645getsVKNKU(jArr, i2), jM7645getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM7645getsVKNKU2 = ULongArray.m7645getsVKNKU(jArr, i);
                ULongArray.m7650setk8EXiF4(jArr, i, ULongArray.m7645getsVKNKU(jArr, i2));
                ULongArray.m7650setk8EXiF4(jArr, i2, jM7645getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m7874quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM7870partitionnroSd4 = m7870partitionnroSd4(jArr, i, i2);
        int i3 = iM7870partitionnroSd4 - 1;
        if (i < i3) {
            m7874quickSortnroSd4(jArr, i, i3);
        }
        if (iM7870partitionnroSd4 < i2) {
            m7874quickSortnroSd4(jArr, iM7870partitionnroSd4, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m7879sortArray4UcCI2c(byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m7875quickSort4UcCI2c(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m7880sortArrayAa5vz7o(short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m7876quickSortAa5vz7o(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m7881sortArrayoBK06Vg(int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m7877quickSortoBK06Vg(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m7878sortArraynroSd4(long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m7874quickSortnroSd4(array, i, i2 - 1);
    }
}
