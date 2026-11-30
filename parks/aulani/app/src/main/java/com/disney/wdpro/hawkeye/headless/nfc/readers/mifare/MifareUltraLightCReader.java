package com.disney.wdpro.hawkeye.headless.nfc.readers.mifare;

import android.nfc.Tag;
import android.nfc.tech.MifareUltralight;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions;
import com.disney.wdpro.hawkeye.headless.nfc.readers.NfcDecodedReadResult;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: MifareUltraLightCReader.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/readers/mifare/MifareUltraLightCReader;", "Lcom/disney/wdpro/hawkeye/headless/nfc/extensions/ReaderExtensions;", "()V", "convertPageDataToPublicId", "", Guest.DATA, "", "readGuestId", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/NfcDecodedReadResult;", "tag", "Landroid/nfc/Tag;", "readPageBytes", "block", "mifare", "Landroid/nfc/tech/MifareUltralight;", "Companion", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MifareUltraLightCReader implements ReaderExtensions {
    private static final int MULC_UID_PAGE = 16;

    @Override // com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions
    public String bytesToHex(byte[] bArr) {
        return ReaderExtensions.DefaultImpls.bytesToHex(this, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    public final NfcDecodedReadResult readGuestId(Tag tag) {
        Object obj;
        Throwable th;
        Intrinsics.checkNotNullParameter(tag, "tag");
        MifareUltralight mifareUltralight = MifareUltralight.get(tag);
        try {
            Result.Companion companion = Result.Companion;
            MifareUltraLightCReader mifareUltraLightCReader = this;
            MifareUltralight mifareUltralight2 = mifareUltralight;
            try {
                mifareUltralight.connect();
                MifareUltraLightC mifareUltraLightC = new MifareUltraLightC();
                mifareUltraLightC.createHeader(16);
                mifareUltraLightC.setPageIndex1(16);
                int pageIndex1 = mifareUltraLightC.getPageIndex1();
                Intrinsics.checkNotNullExpressionValue(mifareUltralight, "mifare");
                mifareUltraLightC.setPageByteValue1(readPageBytes(pageIndex1, mifareUltralight));
                byte[] pageByteValue1 = mifareUltraLightC.getPageByteValue1();
                Integer numValueOf = pageByteValue1 == null ? null : Integer.valueOf(convertPageDataToPublicId(pageByteValue1));
                if (numValueOf == null) {
                    CloseableKt.closeFinally(mifareUltralight2, (Throwable) null);
                    return null;
                }
                mifareUltraLightC.setPageConversion1(numValueOf.intValue());
                NfcDecodedReadResult nfcDecodedReadResult = new NfcDecodedReadResult(String.valueOf(mifareUltraLightC.getPageConversion1()));
                CloseableKt.closeFinally(mifareUltralight2, (Throwable) null);
                obj = Result.constructor-impl(nfcDecodedReadResult);
                if (Result.isSuccess-impl(obj)) {
                    return (NfcDecodedReadResult) obj;
                }
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    th.printStackTrace();
                }
                return null;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(mifareUltralight2, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        Result.Companion companion3 = Result.Companion;
        obj = Result.constructor-impl(ResultKt.createFailure(th4));
        if (Result.isSuccess-impl(obj)) {
            return (NfcDecodedReadResult) obj;
        }
        th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            th.printStackTrace();
        }
        return null;
    }

    private final byte[] readPageBytes(int block, MifareUltralight mifare) throws IOException {
        byte[] pages = mifare.readPages(block);
        Intrinsics.checkNotNullExpressionValue(pages, "mifare.readPages(block)");
        return pages;
    }

    private final int convertPageDataToPublicId(byte[] data) {
        byte[] bArrCopyOf = Arrays.copyOf(data, 8);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        try {
            ArraysKt.reverse(bArrCopyOf);
            return (int) Long.parseLong(bytesToHex(bArrCopyOf), CharsKt.checkRadix(16));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
