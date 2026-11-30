package com.looksery.sdk.media.leasing;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public interface CodecLeaser {
    CodecLease acquire(CodecLeaseRequest codecLeaseRequest, long j, TimeUnit timeUnit);
}
