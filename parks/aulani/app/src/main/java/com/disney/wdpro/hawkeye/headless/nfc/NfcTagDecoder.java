package com.disney.wdpro.hawkeye.headless.nfc;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.hawkeye.headless.nfc.readers.common.NFCReaderResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: NfcTagDecoder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;", "", "decodeGuestId", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/common/NFCReaderResponse;", "tag", "Landroid/nfc/Tag;", "techSortPriority", "", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface NfcTagDecoder {
    NFCReaderResponse decodeGuestId(Tag tag, List<String> techSortPriority);

    /* JADX INFO: compiled from: NfcTagDecoder.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NFCReaderResponse decodeGuestId$default(NfcTagDecoder nfcTagDecoder, Tag tag, List list, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeGuestId");
            }
            if ((i & 2) != 0) {
                list = CollectionsKt.listOf(new String[]{MifareUltralight.class.getName(), IsoDep.class.getName(), Ndef.class.getName()});
            }
            return nfcTagDecoder.decodeGuestId(tag, list);
        }
    }
}
