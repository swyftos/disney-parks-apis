package com.disney.wdpro.hawkeye.headless.nfc.readers.isodep;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions;
import com.disney.wdpro.hawkeye.headless.nfc.readers.NfcDecodedReadResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: IsoDepReader.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/readers/isodep/IsoDepReader;", "Lcom/disney/wdpro/hawkeye/headless/nfc/extensions/ReaderExtensions;", "()V", "readGuestId", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/NfcDecodedReadResult;", "tag", "Landroid/nfc/Tag;", "readMagicBand", "", "isoDep", "Landroid/nfc/tech/IsoDep;", "Companion", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IsoDepReader implements ReaderExtensions {
    private static final byte[] DESFIRE_GET_STRING = {-112, -67, 0, 0, 7, 1, 0, 0, 0, 0, 0, 0, 0};
    private static final byte[] DESFIRE_SELECT = {-112, 90, 0, 0, 3, 39, -31, 120, 0};

    @Override // com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions
    public String bytesToHex(byte[] bArr) {
        return ReaderExtensions.DefaultImpls.bytesToHex(this, bArr);
    }

    public final NfcDecodedReadResult readGuestId(Tag tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IsoDep isoDep = IsoDep.get(tag);
        try {
            Result.Companion companion = Result.Companion;
            IsoDepReader isoDepReader = this;
            IsoDep isoDep2 = isoDep;
            try {
                isoDep.connect();
                isoDep.transceive(DESFIRE_SELECT);
                Intrinsics.checkNotNullExpressionValue(isoDep, "isoDep");
                NfcDecodedReadResult nfcDecodedReadResult = new NfcDecodedReadResult(readMagicBand(isoDep));
                CloseableKt.closeFinally(isoDep2, (Throwable) null);
                return nfcDecodedReadResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(isoDep2, th);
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

    private final String readMagicBand(IsoDep isoDep) {
        byte[] bArr = new byte[8];
        try {
            Result.Companion companion = Result.Companion;
            IsoDepReader isoDepReader = this;
            byte[] bArrTransceive = isoDep.transceive(DESFIRE_GET_STRING);
            Intrinsics.checkNotNullExpressionValue(bArrTransceive, "result");
            ArraysKt.copyInto$default(bArrTransceive, bArr, 0, 0, 8, 6, (Object) null);
            ArraysKt.reverse(bArr);
            return String.valueOf(Long.parseLong(bytesToHex(bArr), CharsKt.checkRadix(16)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            if (th2 != null) {
                th2.printStackTrace();
                return "";
            }
            return "";
        }
    }
}
