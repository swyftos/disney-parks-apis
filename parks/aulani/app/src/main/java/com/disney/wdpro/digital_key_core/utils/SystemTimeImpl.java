package com.disney.wdpro.digital_key_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: SystemTimeImpl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/SystemTimeImpl;", "Lcom/disney/wdpro/digital_key_core/utils/SystemTime;", "()V", "getCurrentTimeInMillis", "", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SystemTimeImpl implements SystemTime {
    @Inject
    public SystemTimeImpl() {
    }

    @Override // com.disney.wdpro.digital_key_core.utils.SystemTime
    public long getCurrentTimeInMillis() {
        return System.currentTimeMillis();
    }
}
