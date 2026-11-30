package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdobeErrorExt.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/AdobeErrorExt;", "Lcom/adobe/marketing/mobile/AdobeError;", "errorName", "", NewRelicUtils.CODE_KEY, "", "(Ljava/lang/String;I)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AdobeErrorExt extends AdobeError {
    public static final int $stable = 0;
    public static final AdobeError INVALID_REQUEST = new AdobeErrorExt("general.invalid.request", 6);

    public AdobeErrorExt(String str, int i) {
        super(str, i);
    }
}
