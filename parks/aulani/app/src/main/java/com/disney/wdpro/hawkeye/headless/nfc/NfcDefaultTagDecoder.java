package com.disney.wdpro.hawkeye.headless.nfc;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import android.nfc.tech.NfcA;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.hawkeye.headless.nfc.readers.NfcDecodedReadResult;
import com.disney.wdpro.hawkeye.headless.nfc.readers.common.NFCReaderResponse;
import com.disney.wdpro.hawkeye.headless.nfc.readers.isodep.IsoDepReader;
import com.disney.wdpro.hawkeye.headless.nfc.readers.mifare.MifareUltraLightCReader;
import com.disney.wdpro.hawkeye.headless.nfc.readers.ndef.NdefReader;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NfcTagDecoder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcDefaultTagDecoder;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;", "()V", "decodeGuestId", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/common/NFCReaderResponse;", "tag", "Landroid/nfc/Tag;", "techSortPriority", "", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NfcDefaultTagDecoder implements NfcTagDecoder {
    @Override // com.disney.wdpro.hawkeye.headless.nfc.NfcTagDecoder
    public NFCReaderResponse decodeGuestId(Tag tag, List<String> techSortPriority) {
        NFCReaderResponse.Pid pid;
        String id;
        String id2;
        Intrinsics.checkNotNullParameter(techSortPriority, "techSortPriority");
        if (tag != null) {
            List<String> list = techSortPriority;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(obj, Integer.valueOf(techSortPriority.indexOf((String) obj)));
            }
            final LinkedHashMap linkedHashMap2 = linkedHashMap;
            String[] techList = tag.getTechList();
            Intrinsics.checkNotNullExpressionValue(techList, "tag.techList");
            for (String str : ArraysKt.sortedWith(techList, new Comparator() { // from class: com.disney.wdpro.hawkeye.headless.nfc.NfcDefaultTagDecoder$decodeGuestId$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Integer num = (Integer) linkedHashMap2.get((String) t);
                    Integer numValueOf = Integer.valueOf(num == null ? Integer.MAX_VALUE : num.intValue());
                    Integer num2 = (Integer) linkedHashMap2.get((String) t2);
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
                }
            })) {
                Log.d("NFC", str);
                String str2 = "";
                if (Intrinsics.areEqual(str, MifareUltralight.class.getName())) {
                    NfcDecodedReadResult guestId = new MifareUltraLightCReader().readGuestId(tag);
                    if (guestId != null && (id2 = guestId.getId()) != null) {
                        str2 = id2;
                    }
                    pid = new NFCReaderResponse.Pid(str2);
                } else if (Intrinsics.areEqual(str, Ndef.class.getName())) {
                    String guestId2 = new NdefReader().readGuestId(tag);
                    pid = new NFCReaderResponse.Vid(guestId2 != null ? guestId2 : "");
                } else if (Intrinsics.areEqual(str, IsoDep.class.getName())) {
                    NfcDecodedReadResult guestId3 = new IsoDepReader().readGuestId(tag);
                    if (guestId3 != null && (id = guestId3.getId()) != null) {
                        str2 = id;
                    }
                    pid = new NFCReaderResponse.Pid(str2);
                } else if (Intrinsics.areEqual(str, NfcA.class.getName())) {
                    pid = new NFCReaderResponse.Pid("");
                } else {
                    pid = new NFCReaderResponse.Pid("");
                }
                if (pid instanceof NFCReaderResponse.Pid) {
                    if (((NFCReaderResponse.Pid) pid).getPid().length() > 0) {
                        return pid;
                    }
                } else if ((pid instanceof NFCReaderResponse.Vid) && ((NFCReaderResponse.Vid) pid).getVid().length() > 0) {
                    return pid;
                }
            }
        }
        return new NFCReaderResponse.Failure("Tag is null");
    }
}
