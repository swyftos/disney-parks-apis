package com.disney.wdpro.support.badging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/badging/h;", "", "", "subscriber", "", "messages", "badgeMessageString", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "I", "b", "()I", "d", "(I)V", "a", "setBadgeMessageString", "(Ljava/lang/String;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    public static final int $stable = 8;

    @Nullable
    private String badgeMessageString;
    private int messages;

    @NotNull
    private final String subscriber;

    public h(@NotNull String str, int i, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "subscriber");
        this.subscriber = str;
        this.messages = i;
        this.badgeMessageString = str2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBadgeMessageString() {
        return this.badgeMessageString;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMessages() {
        return this.messages;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubscriber() {
        return this.subscriber;
    }

    public final void d(int i) {
        this.messages = i;
    }
}
