package com.disney.wdpro.self_encode_core.extensions;

import android.nfc.tech.IsoDep;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.self_encode_core.encode.LogData;
import com.disney.wdpro.self_encode_core.encode.SelfEncodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: IsoDep.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0002"}, d2 = {"notNull", "Landroid/nfc/tech/IsoDep;", "self-encode-core_release"}, k = 2, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IsoDepKt {
    public static final IsoDep notNull(IsoDep isoDep) throws SelfEncodeException {
        if (isoDep != null) {
            return isoDep;
        }
        throw new SelfEncodeException(LogData.INSTANCE.incompatibleNfcTag());
    }
}
