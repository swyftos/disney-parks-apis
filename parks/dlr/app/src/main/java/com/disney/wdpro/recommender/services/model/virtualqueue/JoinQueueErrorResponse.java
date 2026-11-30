package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038F¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\"\u0010\u000e\u001a\u00020\r8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;", "Lcom/disney/wdpro/httpclient/i0;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;", "responseStatus", "", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;", "conflicts", "", "invalidGuestIds", "notInParkGuestIds", "alreadyInQueueGuestIds", "notLinkedGuestIds", "", "httpStatus", "<init>", "(Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;", "getResponseStatus", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;", "Ljava/util/List;", "getConflicts", "()Ljava/util/List;", "getInvalidGuestIds", "getNotInParkGuestIds", "getAlreadyInQueueGuestIds", "getNotLinkedGuestIds", "I", "getHttpStatus", "()I", "setHttpStatus", "(I)V", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class JoinQueueErrorResponse extends i0 implements Serializable {

    @NotNull
    private final List<String> alreadyInQueueGuestIds;

    @NotNull
    private final List<PositionsConflict> conflicts;
    private int httpStatus;

    @NotNull
    private final List<String> invalidGuestIds;

    @NotNull
    private final List<String> notInParkGuestIds;

    @NotNull
    private final List<String> notLinkedGuestIds;

    @NotNull
    private final JoinQueueResponseStatus responseStatus;

    public JoinQueueErrorResponse() {
        this(null, null, null, null, null, null, 0, 127, null);
    }

    @NotNull
    public final List<String> getAlreadyInQueueGuestIds() {
        List<String> list = this.alreadyInQueueGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<PositionsConflict> getConflicts() {
        List<PositionsConflict> list = this.conflicts;
        return list == null ? CollectionsKt.emptyList() : list;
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
    public final JoinQueueResponseStatus getResponseStatus() {
        JoinQueueResponseStatus joinQueueResponseStatus = this.responseStatus;
        return joinQueueResponseStatus == null ? JoinQueueResponseStatus.INVALID_QUEUE : joinQueueResponseStatus;
    }

    public final void setHttpStatus(int i) {
        this.httpStatus = i;
    }

    public JoinQueueErrorResponse(@NotNull JoinQueueResponseStatus joinQueueResponseStatus, @NotNull List<PositionsConflict> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, @NotNull List<String> list5, int i) {
        Intrinsics.checkNotNullParameter(joinQueueResponseStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(list, "conflicts");
        Intrinsics.checkNotNullParameter(list2, "invalidGuestIds");
        Intrinsics.checkNotNullParameter(list3, "notInParkGuestIds");
        Intrinsics.checkNotNullParameter(list4, "alreadyInQueueGuestIds");
        Intrinsics.checkNotNullParameter(list5, "notLinkedGuestIds");
        this.responseStatus = joinQueueResponseStatus;
        this.conflicts = list;
        this.invalidGuestIds = list2;
        this.notInParkGuestIds = list3;
        this.alreadyInQueueGuestIds = list4;
        this.notLinkedGuestIds = list5;
        this.httpStatus = i;
    }

    public /* synthetic */ JoinQueueErrorResponse(JoinQueueResponseStatus joinQueueResponseStatus, List list, List list2, List list3, List list4, List list5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? JoinQueueResponseStatus.INVALID_QUEUE : joinQueueResponseStatus, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 64) != 0 ? 0 : i);
    }
}
