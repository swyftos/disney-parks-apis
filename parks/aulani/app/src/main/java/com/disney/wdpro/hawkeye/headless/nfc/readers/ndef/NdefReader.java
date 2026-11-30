package com.disney.wdpro.hawkeye.headless.nfc.readers.ndef;

import android.net.Uri;
import android.nfc.NdefRecord;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: NdefReader.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/readers/ndef/NdefReader;", "Lcom/disney/wdpro/hawkeye/headless/nfc/extensions/ReaderExtensions;", "()V", "readGuestId", "", "tag", "Landroid/nfc/Tag;", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NdefReader implements ReaderExtensions {
    @Override // com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions
    public String bytesToHex(byte[] bArr) {
        return ReaderExtensions.DefaultImpls.bytesToHex(this, bArr);
    }

    public final String readGuestId(Tag tag) {
        Object obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Ndef ndef = Ndef.get(tag);
        if (ndef == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            NdefReader ndefReader = this;
            NdefRecord[] records = ndef.getCachedNdefMessage().getRecords();
            Intrinsics.checkNotNullExpressionValue(records, "records");
            byte[] payload = ((NdefRecord) ArraysKt.first(records)).getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "records.first().payload");
            obj = Result.constructor-impl(Uri.parse(new String(payload, Charsets.UTF_8)).getQueryParameter("vid"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            return (String) obj;
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        return null;
    }
}
