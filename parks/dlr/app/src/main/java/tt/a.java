package tt;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.b;
import rt.NfcDecodedReadResult;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Ltt/a;", "Lqt/b;", "<init>", "()V", "Landroid/nfc/tech/IsoDep;", "isoDep", StringUtils.EMPTY, "e", "(Landroid/nfc/tech/IsoDep;)Ljava/lang/String;", "Landroid/nfc/Tag;", "tag", "Lrt/a;", "d", "(Landroid/nfc/Tag;)Lrt/a;", "Companion", "a", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {

    @NotNull
    private static final byte[] DESFIRE_GET_STRING = {-112, -67, 0, 0, 7, 1, 0, 0, 0, 0, 0, 0, 0};

    @NotNull
    private static final byte[] DESFIRE_SELECT = {-112, 90, 0, 0, 3, 39, -31, 120, 0};

    private final String e(IsoDep isoDep) {
        byte[] bArr = new byte[8];
        try {
            Result.Companion companion = Result.Companion;
            byte[] bArrTransceive = isoDep.transceive(DESFIRE_GET_STRING);
            Intrinsics.checkNotNull(bArrTransceive);
            ArraysKt.copyInto$default(bArrTransceive, bArr, 0, 0, 8, 6, (Object) null);
            ArraysKt.reverse(bArr);
            return String.valueOf(Long.parseLong(c(bArr), CharsKt.checkRadix(16)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            if (th2 == null) {
                return StringUtils.EMPTY;
            }
            th2.printStackTrace();
            return StringUtils.EMPTY;
        }
    }

    @Nullable
    public final NfcDecodedReadResult d(@NotNull Tag tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IsoDep isoDep = IsoDep.get(tag);
        try {
            Result.Companion companion = Result.Companion;
            try {
                isoDep.connect();
                isoDep.transceive(DESFIRE_SELECT);
                Intrinsics.checkNotNull(isoDep);
                NfcDecodedReadResult nfcDecodedReadResult = new NfcDecodedReadResult(e(isoDep));
                CloseableKt.closeFinally(isoDep, (Throwable) null);
                return nfcDecodedReadResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(isoDep, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            Throwable th4 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th3)));
            if (th4 != null) {
                th4.printStackTrace();
            }
            return null;
        }
    }
}
