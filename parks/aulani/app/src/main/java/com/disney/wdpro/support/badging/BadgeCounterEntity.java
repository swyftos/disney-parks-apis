package com.disney.wdpro.support.badging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeCounterEntity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "", "subscriber", "", "messages", "", "badgeMessageString", "(Ljava/lang/String;ILjava/lang/String;)V", "getBadgeMessageString", "()Ljava/lang/String;", "setBadgeMessageString", "(Ljava/lang/String;)V", "getMessages", "()I", "setMessages", "(I)V", "getSubscriber", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BadgeCounterEntity {
    private String badgeMessageString;
    private int messages;
    private final String subscriber;

    public BadgeCounterEntity(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "subscriber");
        this.subscriber = str;
        this.messages = i;
        this.badgeMessageString = str2;
    }

    public final String getBadgeMessageString() {
        return this.badgeMessageString;
    }

    public final int getMessages() {
        return this.messages;
    }

    public final String getSubscriber() {
        return this.subscriber;
    }

    public final void setBadgeMessageString(String str) {
        this.badgeMessageString = str;
    }

    public final void setMessages(int i) {
        this.messages = i;
    }
}
