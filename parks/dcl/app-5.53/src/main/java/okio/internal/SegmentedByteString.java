package okio.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import okio.Buffer;
import okio.ByteString;
import okio.C0060SegmentedByteString;
import okio.Segment;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;
import org.jivesoftware.smackx.xdata.FormField;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a-\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0017\u0010\u000e\u001a\u00020\u000f*\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0080\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u000b*\u00020\bH\u0080\b\u001a%\u0010\u001e\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a]\u0010!\u001a\u00020\u0007*\u00020\b2K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0080\bø\u0001\u0000\u001aj\u0010!\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0082\b\u001a\u0014\u0010'\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, d2 = {"binarySearch", HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, FormField.Value.ELEMENT, "fromIndex", "toIndex", "commonCopyInto", HttpUrl.FRAGMENT_ENCODE_SET, "Lokio/SegmentedByteString;", Range.ATTR_OFFSET, "target", HttpUrl.FRAGMENT_ENCODE_SET, "targetOffset", "byteCount", "commonEquals", HttpUrl.FRAGMENT_ENCODE_SET, "other", HttpUrl.FRAGMENT_ENCODE_SET, "commonGetSize", "commonHashCode", "commonInternalGet", HttpUrl.FRAGMENT_ENCODE_SET, "pos", "commonRangeEquals", "otherOffset", "Lokio/ByteString;", "commonSubstring", "beginIndex", "endIndex", "commonToByteArray", "commonWrite", "buffer", "Lokio/Buffer;", "forEachSegment", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "data", "segment", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-SegmentedByteString")
@SourceDebugExtension({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n63#1,12:252\n85#1,14:264\n85#1,14:278\n85#1,14:292\n85#1,14:306\n63#1,12:320\n1#2:251\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n*L\n147#1:252,12\n160#1:264,14\n182#1:278,14\n202#1:292,14\n219#1:306,14\n239#1:320,12\n*E\n"})
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final int segment(C0060SegmentedByteString c0060SegmentedByteString, int i) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c0060SegmentedByteString.getDirectory(), i + 1, 0, c0060SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public static final void forEachSegment(C0060SegmentedByteString c0060SegmentedByteString, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(function3, "action");
        int length = c0060SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c0060SegmentedByteString.getDirectory()[length + i];
            int i4 = c0060SegmentedByteString.getDirectory()[i];
            function3.invoke(c0060SegmentedByteString.getSegments()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final void commonWrite(C0060SegmentedByteString c0060SegmentedByteString, Buffer buffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i3 = i + i2;
        int iSegment = segment(c0060SegmentedByteString, i);
        while (i < i3) {
            int i4 = iSegment == 0 ? 0 : c0060SegmentedByteString.getDirectory()[iSegment - 1];
            int i5 = c0060SegmentedByteString.getDirectory()[iSegment] - i4;
            int i6 = c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            Segment segment = new Segment(c0060SegmentedByteString.getSegments()[iSegment], i7, i7 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                Intrinsics.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.checkNotNull(segment3);
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i2));
    }

    private static final void forEachSegment(C0060SegmentedByteString c0060SegmentedByteString, int i, int i2, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        int iSegment = segment(c0060SegmentedByteString, i);
        while (i < i2) {
            int i3 = iSegment == 0 ? 0 : c0060SegmentedByteString.getDirectory()[iSegment - 1];
            int i4 = c0060SegmentedByteString.getDirectory()[iSegment] - i3;
            int i5 = c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i2, i4 + i3) - i;
            function3.invoke(c0060SegmentedByteString.getSegments()[iSegment], Integer.valueOf(i5 + (i - i3)), Integer.valueOf(iMin));
            i += iMin;
            iSegment++;
        }
    }

    public static final ByteString commonSubstring(C0060SegmentedByteString c0060SegmentedByteString, int i, int i2) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c0060SegmentedByteString, i2);
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i + " < 0").toString());
        }
        if (iResolveDefaultParameter > c0060SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c0060SegmentedByteString.size() + ')').toString());
        }
        int i3 = iResolveDefaultParameter - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i).toString());
        }
        if (i == 0 && iResolveDefaultParameter == c0060SegmentedByteString.size()) {
            return c0060SegmentedByteString;
        }
        if (i == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0060SegmentedByteString, i);
        int iSegment2 = segment(c0060SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) ArraysKt.copyOfRange(c0060SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i4 = iSegment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c0060SegmentedByteString.getDirectory()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + i4];
                if (i4 == iSegment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iSegment != 0 ? c0060SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i - i7);
        return new C0060SegmentedByteString(bArr, iArr);
    }

    public static final byte commonInternalGet(C0060SegmentedByteString c0060SegmentedByteString, int i) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length - 1], i, 1L);
        int iSegment = segment(c0060SegmentedByteString, i);
        return c0060SegmentedByteString.getSegments()[iSegment][(i - (iSegment == 0 ? 0 : c0060SegmentedByteString.getDirectory()[iSegment - 1])) + c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final int commonGetSize(C0060SegmentedByteString c0060SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        return c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length - 1];
    }

    public static final byte[] commonToByteArray(C0060SegmentedByteString c0060SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        byte[] bArr = new byte[c0060SegmentedByteString.size()];
        int length = c0060SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c0060SegmentedByteString.getDirectory()[length + i];
            int i5 = c0060SegmentedByteString.getDirectory()[i];
            int i6 = i5 - i2;
            ArraysKt.copyInto(c0060SegmentedByteString.getSegments()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final boolean commonRangeEquals(C0060SegmentedByteString c0060SegmentedByteString, int i, ByteString byteString, int i2, int i3) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "other");
        if (i < 0 || i > c0060SegmentedByteString.size() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0060SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0060SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0060SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c0060SegmentedByteString.getSegments()[iSegment], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final boolean commonRangeEquals(C0060SegmentedByteString c0060SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(bArr, "other");
        if (i < 0 || i > c0060SegmentedByteString.size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0060SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0060SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0060SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c0060SegmentedByteString.getSegments()[iSegment], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final void commonCopyInto(C0060SegmentedByteString c0060SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(bArr, "target");
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c0060SegmentedByteString.size(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int iSegment = segment(c0060SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0060SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0060SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0060SegmentedByteString.getDirectory()[c0060SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            int i8 = i7 + (i - i5);
            ArraysKt.copyInto(c0060SegmentedByteString.getSegments()[iSegment], bArr, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C0060SegmentedByteString c0060SegmentedByteString, Object obj) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        if (obj == c0060SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0060SegmentedByteString.size() && c0060SegmentedByteString.rangeEquals(0, byteString, 0, c0060SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonHashCode(C0060SegmentedByteString c0060SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c0060SegmentedByteString, "<this>");
        int hashCode = c0060SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c0060SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c0060SegmentedByteString.getDirectory()[length + i];
            int i5 = c0060SegmentedByteString.getDirectory()[i];
            byte[] bArr = c0060SegmentedByteString.getSegments()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c0060SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }
}
