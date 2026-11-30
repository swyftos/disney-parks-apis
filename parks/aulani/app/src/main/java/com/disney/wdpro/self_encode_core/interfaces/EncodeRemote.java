package com.disney.wdpro.self_encode_core.interfaces;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeEventsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: EncodeRemote.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/self_encode_core/interfaces/EncodeRemote;", "", "retrieveTrackInfo", "", SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, "", "updateEncodingStatus", "encodingStatus", "Lcom/disney/wdpro/self_encode_core/interfaces/EncodingStatus;", MessagingConstants.Inbox.UIKeys.MESSAGE, "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface EncodeRemote {
    void retrieveTrackInfo(String muId);

    void updateEncodingStatus(String muId, EncodingStatus encodingStatus, String message);
}
