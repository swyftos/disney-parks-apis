package com.adobe.marketing.mobile.assurance.internal;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/h;", "", "<init>", "()V", "", "b", "I", "a", "()I", "CONNECTION_TIMEOUT_MS", "c", "READ_TIMEOUT_MS", "", "d", "J", "()J", "STATUS_CHECK_DELAY_MS", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h {

    @NotNull
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final int CONNECTION_TIMEOUT_MS;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final int READ_TIMEOUT_MS;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final long STATUS_CHECK_DELAY_MS;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        CONNECTION_TIMEOUT_MS = (int) timeUnit.toMillis(5L);
        READ_TIMEOUT_MS = (int) timeUnit.toMillis(5L);
        STATUS_CHECK_DELAY_MS = timeUnit.toMillis(2L);
    }

    private h() {
    }

    public final int a() {
        return CONNECTION_TIMEOUT_MS;
    }

    public final int b() {
        return READ_TIMEOUT_MS;
    }

    public final long c() {
        return STATUS_CHECK_DELAY_MS;
    }
}
