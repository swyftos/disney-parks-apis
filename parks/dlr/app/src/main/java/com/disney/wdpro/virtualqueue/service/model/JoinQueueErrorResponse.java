package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0081\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038F¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\u0010\u001a\u00020\u000e8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;", "Lcom/disney/wdpro/httpclient/i0;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponseStatus;", "responseStatus", "", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "conflicts", "", "invalidGuestIds", "notInParkGuestIds", "alreadyInQueueGuestIds", "notLinkedGuestIds", "", "", "errorData", "httpStatus", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponseStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;I)V", "Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponseStatus;", "getResponseStatus", "()Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponseStatus;", "Ljava/util/List;", "getConflicts", "()Ljava/util/List;", "getInvalidGuestIds", "getNotInParkGuestIds", "getAlreadyInQueueGuestIds", "getNotLinkedGuestIds", "Ljava/util/Map;", "getErrorData", "()Ljava/util/Map;", "I", "getHttpStatus", "()I", "setHttpStatus", "(I)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JoinQueueErrorResponse extends i0 implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<String> alreadyInQueueGuestIds;

    @NotNull
    private final List<Conflict> conflicts;

    @NotNull
    private final Map<String, Integer> errorData;
    private int httpStatus;

    @NotNull
    private final List<String> invalidGuestIds;

    @NotNull
    private final List<String> notInParkGuestIds;

    @NotNull
    private final List<String> notLinkedGuestIds;

    @NotNull
    private final JoinQueueErrorResponseStatus responseStatus;

    public JoinQueueErrorResponse() {
        this(null, null, null, null, null, null, null, 0, 255, null);
    }

    @NotNull
    public final List<String> getAlreadyInQueueGuestIds() {
        List<String> list = this.alreadyInQueueGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<Conflict> getConflicts() {
        List<Conflict> list = this.conflicts;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final Map<String, Integer> getErrorData() {
        Map<String, Integer> map = this.errorData;
        return map == null ? MapsKt.emptyMap() : map;
    }

    public final int getHttpStatus() {
        return this.httpStatus;
    }

    @NotNull
    public final List<String> getInvalidGuestIds() {
        List<String> list = this.invalidGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<String> getNotInParkGuestIds() {
        List<String> list = this.notInParkGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<String> getNotLinkedGuestIds() {
        List<String> list = this.notLinkedGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final JoinQueueErrorResponseStatus getResponseStatus() {
        JoinQueueErrorResponseStatus joinQueueErrorResponseStatus = this.responseStatus;
        return joinQueueErrorResponseStatus == null ? JoinQueueErrorResponseStatus.INVALID_QUEUE : joinQueueErrorResponseStatus;
    }

    public final void setHttpStatus(int i) {
        this.httpStatus = i;
    }

    public JoinQueueErrorResponse(@NotNull JoinQueueErrorResponseStatus joinQueueErrorResponseStatus, @NotNull List<Conflict> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, @NotNull List<String> list5, @NotNull Map<String, Integer> map, int i) {
        Intrinsics.checkNotNullParameter(joinQueueErrorResponseStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(list, "conflicts");
        Intrinsics.checkNotNullParameter(list2, "invalidGuestIds");
        Intrinsics.checkNotNullParameter(list3, "notInParkGuestIds");
        Intrinsics.checkNotNullParameter(list4, "alreadyInQueueGuestIds");
        Intrinsics.checkNotNullParameter(list5, "notLinkedGuestIds");
        Intrinsics.checkNotNullParameter(map, "errorData");
        this.responseStatus = joinQueueErrorResponseStatus;
        this.conflicts = list;
        this.invalidGuestIds = list2;
        this.notInParkGuestIds = list3;
        this.alreadyInQueueGuestIds = list4;
        this.notLinkedGuestIds = list5;
        this.errorData = map;
        this.httpStatus = i;
    }

    public /* synthetic */ JoinQueueErrorResponse(JoinQueueErrorResponseStatus joinQueueErrorResponseStatus, List list, List list2, List list3, List list4, List list5, Map map, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? JoinQueueErrorResponseStatus.INVALID_QUEUE : joinQueueErrorResponseStatus, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 64) != 0 ? MapsKt.emptyMap() : map, (i2 & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? 0 : i);
    }
}
