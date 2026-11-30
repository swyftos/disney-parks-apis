package kotlin.collections;

import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: aulani-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UArraySortingKt {
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m536partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM152getw2LRezQ = UByteArray.m152getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM152getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m152getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m152getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM152getw2LRezQ2 = UByteArray.m152getw2LRezQ(bArr, i);
                UByteArray.m157setVurrAj0(bArr, i, UByteArray.m152getw2LRezQ(bArr, i2));
                UByteArray.m157setVurrAj0(bArr, i2, bM152getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m540quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM536partition4UcCI2c = m536partition4UcCI2c(bArr, i, i2);
        int i3 = iM536partition4UcCI2c - 1;
        if (i < i3) {
            m540quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM536partition4UcCI2c < i2) {
            m540quickSort4UcCI2c(bArr, iM536partition4UcCI2c, i2);
        }
    }

    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m537partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM415getMh2AYeg = UShortArray.m415getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM415getMh2AYeg = UShortArray.m415getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM415getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM415getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m415getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM415getMh2AYeg2 = UShortArray.m415getMh2AYeg(sArr, i);
                UShortArray.m420set01HTLdE(sArr, i, UShortArray.m415getMh2AYeg(sArr, i2));
                UShortArray.m420set01HTLdE(sArr, i2, sM415getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m541quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM537partitionAa5vz7o = m537partitionAa5vz7o(sArr, i, i2);
        int i3 = iM537partitionAa5vz7o - 1;
        if (i < i3) {
            m541quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM537partitionAa5vz7o < i2) {
            m541quickSortAa5vz7o(sArr, iM537partitionAa5vz7o, i2);
        }
    }

    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m538partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM231getpVg5ArA = UIntArray.m231getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m231getpVg5ArA(iArr, i), iM231getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m231getpVg5ArA(iArr, i2), iM231getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM231getpVg5ArA2 = UIntArray.m231getpVg5ArA(iArr, i);
                UIntArray.m236setVXSXFK8(iArr, i, UIntArray.m231getpVg5ArA(iArr, i2));
                UIntArray.m236setVXSXFK8(iArr, i2, iM231getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m542quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM538partitionoBK06Vg = m538partitionoBK06Vg(iArr, i, i2);
        int i3 = iM538partitionoBK06Vg - 1;
        if (i < i3) {
            m542quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM538partitionoBK06Vg < i2) {
            m542quickSortoBK06Vg(iArr, iM538partitionoBK06Vg, i2);
        }
    }

    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m535partitionnroSd4(long[] jArr, int i, int i2) {
        long jM310getsVKNKU = ULongArray.m310getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m310getsVKNKU(jArr, i), jM310getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m310getsVKNKU(jArr, i2), jM310getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM310getsVKNKU2 = ULongArray.m310getsVKNKU(jArr, i);
                ULongArray.m315setk8EXiF4(jArr, i, ULongArray.m310getsVKNKU(jArr, i2));
                ULongArray.m315setk8EXiF4(jArr, i2, jM310getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m539quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM535partitionnroSd4 = m535partitionnroSd4(jArr, i, i2);
        int i3 = iM535partitionnroSd4 - 1;
        if (i < i3) {
            m539quickSortnroSd4(jArr, i, i3);
        }
        if (iM535partitionnroSd4 < i2) {
            m539quickSortnroSd4(jArr, iM535partitionnroSd4, i2);
        }
    }

    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m544sortArray4UcCI2c(byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m540quickSort4UcCI2c(array, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m545sortArrayAa5vz7o(short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m541quickSortAa5vz7o(array, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m546sortArrayoBK06Vg(int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m542quickSortoBK06Vg(array, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m543sortArraynroSd4(long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m539quickSortnroSd4(array, i, i2 - 1);
    }
}
