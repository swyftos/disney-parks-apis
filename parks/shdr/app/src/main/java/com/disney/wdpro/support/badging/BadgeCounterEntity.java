package com.disney.wdpro.support.badging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "", "subscriber", "", "messages", "", "<init>", "(Ljava/lang/String;I)V", "getSubscriber", "()Ljava/lang/String;", "getMessages", "()I", "setMessages", "(I)V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BadgeCounterEntity {
    private int messages;
    private final String subscriber;

    public BadgeCounterEntity(String subscriber, int i) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.subscriber = subscriber;
        this.messages = i;
    }

    public final int getMessages() {
        return this.messages;
    }

    public final String getSubscriber() {
        return this.subscriber;
    }

    public final void setMessages(int i) {
        this.messages = i;
    }
}
