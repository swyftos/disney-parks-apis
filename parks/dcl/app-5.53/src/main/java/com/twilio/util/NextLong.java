package com.twilio.util;

import kotlin.Metadata;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicLong;

/* JADX INFO: compiled from: NextLong.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0005\u001a\u00020\u0006H\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/twilio/util/NextLong;", "", "()V", "counter", "Lkotlinx/atomicfu/AtomicLong;", "invoke", "", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NextLong {
    public static final NextLong INSTANCE = new NextLong();
    private static final AtomicLong counter = AtomicFU.atomic(0);

    private NextLong() {
    }

    public final long invoke() {
        return counter.incrementAndGet();
    }
}
