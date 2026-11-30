package kotlin;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.internal.InlineOnly;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\u0088\u0004¢\u0006\u0002\u0010\u0003\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0087\u0088\u0004¢\u0006\u0002\u0010\u0005\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\u0006H\u0087\u0088\u0004¢\u0006\u0002\u0010\u0007\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\bH\u0087\u0088\u0004¢\u0006\u0002\u0010\t\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0087\u0088\u0004¢\u0006\u0002\u0010\u000b\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\fH\u0087\u0088\u0004¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"toUInt", "Lkotlin/UInt;", Utils.Str.EMPTY_STRING, "(B)I", Utils.Str.EMPTY_STRING, "(S)I", Utils.Str.EMPTY_STRING, "(I)I", Utils.Str.EMPTY_STRING, "(J)I", Utils.Str.EMPTY_STRING, "(F)I", Utils.Str.EMPTY_STRING, "(D)I", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class UIntKt {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int toUInt(byte b) {
        return UInt.m101constructorimpl(b);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int toUInt(short s) {
        return UInt.m101constructorimpl(s);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int toUInt(int i) {
        return UInt.m101constructorimpl(i);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int toUInt(long j) {
        return UInt.m101constructorimpl((int) j);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int toUInt(float f) {
        return UnsignedKt.doubleToUInt(f);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int toUInt(double d) {
        return UnsignedKt.doubleToUInt(d);
    }
}
