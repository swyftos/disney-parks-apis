package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/QueuedByStatus;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "InQueue", "Summoned", "Released", "Backup", "Multiple", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum QueuedByStatus implements Serializable {
    Empty,
    InQueue,
    Summoned,
    Released,
    Backup,
    Multiple;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<QueuedByStatus> getEntries() {
        return $ENTRIES;
    }
}
