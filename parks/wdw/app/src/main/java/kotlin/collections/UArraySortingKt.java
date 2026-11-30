package kotlin.collections;

import com.snap.camerakit.internal.n36;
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

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0081\u0080\u0004¢\u0006\u0004\b\u001e\u0010\u000b\u001a)\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0081\u0080\u0004¢\u0006\u0004\b\u001f\u0010\u0010\u001a)\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0081\u0080\u0004¢\u0006\u0004\b \u0010\u0015\u001a)\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0081\u0080\u0004¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m462partitionnroSd4(long[] jArr, int i, int i2) {
        long jM241getsVKNKU = ULongArray.m241getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m241getsVKNKU(jArr, i), jM241getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m241getsVKNKU(jArr, i2), jM241getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM241getsVKNKU2 = ULongArray.m241getsVKNKU(jArr, i);
                ULongArray.m246setk8EXiF4(jArr, i, ULongArray.m241getsVKNKU(jArr, i2));
                ULongArray.m246setk8EXiF4(jArr, i2, jM241getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m463partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM83getw2LRezQ = UByteArray.m83getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM83getw2LRezQ = UByteArray.m83getw2LRezQ(bArr, i) & UByte.MAX_VALUE;
                i3 = bM83getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM83getw2LRezQ, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m83getw2LRezQ(bArr, i2) & UByte.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM83getw2LRezQ2 = UByteArray.m83getw2LRezQ(bArr, i);
                UByteArray.m88setVurrAj0(bArr, i, UByteArray.m83getw2LRezQ(bArr, i2));
                UByteArray.m88setVurrAj0(bArr, i2, bM83getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m464partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM346getMh2AYeg = UShortArray.m346getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM346getMh2AYeg = UShortArray.m346getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM346getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM346getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m346getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM346getMh2AYeg2 = UShortArray.m346getMh2AYeg(sArr, i);
                UShortArray.m351set01HTLdE(sArr, i, UShortArray.m346getMh2AYeg(sArr, i2));
                UShortArray.m351set01HTLdE(sArr, i2, sM346getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m465partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM162getpVg5ArA = UIntArray.m162getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m162getpVg5ArA(iArr, i), iM162getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m162getpVg5ArA(iArr, i2), iM162getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM162getpVg5ArA2 = UIntArray.m162getpVg5ArA(iArr, i);
                UIntArray.m167setVXSXFK8(iArr, i, UIntArray.m162getpVg5ArA(iArr, i2));
                UIntArray.m167setVXSXFK8(iArr, i2, iM162getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m466quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM462partitionnroSd4 = m462partitionnroSd4(jArr, i, i2);
        int i3 = iM462partitionnroSd4 - 1;
        if (i < i3) {
            m466quickSortnroSd4(jArr, i, i3);
        }
        if (iM462partitionnroSd4 < i2) {
            m466quickSortnroSd4(jArr, iM462partitionnroSd4, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m467quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM463partition4UcCI2c = m463partition4UcCI2c(bArr, i, i2);
        int i3 = iM463partition4UcCI2c - 1;
        if (i < i3) {
            m467quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM463partition4UcCI2c < i2) {
            m467quickSort4UcCI2c(bArr, iM463partition4UcCI2c, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m468quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM464partitionAa5vz7o = m464partitionAa5vz7o(sArr, i, i2);
        int i3 = iM464partitionAa5vz7o - 1;
        if (i < i3) {
            m468quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM464partitionAa5vz7o < i2) {
            m468quickSortAa5vz7o(sArr, iM464partitionAa5vz7o, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m469quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM465partitionoBK06Vg = m465partitionoBK06Vg(iArr, i, i2);
        int i3 = iM465partitionoBK06Vg - 1;
        if (i < i3) {
            m469quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM465partitionoBK06Vg < i2) {
            m469quickSortoBK06Vg(iArr, iM465partitionoBK06Vg, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m470sortArraynroSd4(@NotNull long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(jArr, "$v$c$kotlin-ULongArray$-array$0");
        m466quickSortnroSd4(jArr, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m471sortArray4UcCI2c(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "$v$c$kotlin-UByteArray$-array$0");
        m467quickSort4UcCI2c(bArr, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m472sortArrayAa5vz7o(@NotNull short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(sArr, "$v$c$kotlin-UShortArray$-array$0");
        m468quickSortAa5vz7o(sArr, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m473sortArrayoBK06Vg(@NotNull int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "$v$c$kotlin-UIntArray$-array$0");
        m469quickSortoBK06Vg(iArr, i, i2 - 1);
    }
}
