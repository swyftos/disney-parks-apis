package com.disney.wdpro.eservices_ui.resort.utils;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/SystemClockImpl;", "Lcom/disney/wdpro/eservices_ui/resort/utils/SystemClock;", "<init>", "()V", "getCurrentTimeInMillis", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SystemClockImpl implements SystemClock {
    @Override // com.disney.wdpro.eservices_ui.resort.utils.SystemClock
    public long getCurrentTimeInMillis() {
        return System.currentTimeMillis();
    }
}
