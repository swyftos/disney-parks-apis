package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "Ljava/io/Serializable;", "conflictType", "", "guestIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getConflictType", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Conflict implements Serializable {

    @NotNull
    public static final String UNKNOWN_CONFLICT_TYPE = "UNKNOWN";

    @NotNull
    private final String conflictType;

    @NotNull
    private final List<String> guestIds;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public Conflict() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final String getConflictType() {
        String str = this.conflictType;
        return str == null ? UNKNOWN_CONFLICT_TYPE : str;
    }

    @NotNull
    public final List<String> getGuestIds() {
        List<String> list = this.guestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public Conflict(@NotNull String str, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "conflictType");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        this.conflictType = str;
        this.guestIds = list;
    }

    public /* synthetic */ Conflict(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UNKNOWN_CONFLICT_TYPE : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
