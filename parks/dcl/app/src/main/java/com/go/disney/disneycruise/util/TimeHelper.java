package com.go.disney.disneycruise.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/util/TimeHelper;", "", "<init>", "()V", "now", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TimeHelper {
    public static final TimeHelper INSTANCE = new TimeHelper();

    private TimeHelper() {
    }

    public final long now() {
        return System.currentTimeMillis();
    }
}
