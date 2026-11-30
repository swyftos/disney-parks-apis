package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import hq.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderListSectionResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "successfulResponseModel", "Lhq/e;", "errorScreenModel", "<init>", "(Ljava/util/List;Lhq/e;)V", "component1", "()Ljava/util/List;", "component2", "()Lhq/e;", "copy", "(Ljava/util/List;Lhq/e;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderListSectionResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "()Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSuccessfulResponseModel", "Lhq/e;", "getErrorScreenModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderListSectionResponse {
    public static final int $stable = 8;

    @Nullable
    private final e errorScreenModel;

    @NotNull
    private final List<MobileOrderListSectionModel> successfulResponseModel;

    /* JADX WARN: Illegal instructions before constructor call */
    public MobileOrderListSectionResponse() {
        List list = null;
        this(list, list, 3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderListSectionResponse copy$default(MobileOrderListSectionResponse mobileOrderListSectionResponse, List list, e eVar, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mobileOrderListSectionResponse.successfulResponseModel;
        }
        if ((i & 2) != 0) {
            eVar = mobileOrderListSectionResponse.errorScreenModel;
        }
        return mobileOrderListSectionResponse.copy(list, eVar);
    }

    @NotNull
    public final List<MobileOrderListSectionModel> component1() {
        return this.successfulResponseModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final e getErrorScreenModel() {
        return this.errorScreenModel;
    }

    @NotNull
    public final MobileOrderListSectionResponse copy(@NotNull List<MobileOrderListSectionModel> successfulResponseModel, @Nullable e errorScreenModel) {
        Intrinsics.checkNotNullParameter(successfulResponseModel, "successfulResponseModel");
        return new MobileOrderListSectionResponse(successfulResponseModel, errorScreenModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderListSectionResponse)) {
            return false;
        }
        MobileOrderListSectionResponse mobileOrderListSectionResponse = (MobileOrderListSectionResponse) other;
        return Intrinsics.areEqual(this.successfulResponseModel, mobileOrderListSectionResponse.successfulResponseModel) && Intrinsics.areEqual(this.errorScreenModel, mobileOrderListSectionResponse.errorScreenModel);
    }

    @Nullable
    public final e getErrorScreenModel() {
        return this.errorScreenModel;
    }

    @NotNull
    public final List<MobileOrderListSectionModel> getSuccessfulResponseModel() {
        return this.successfulResponseModel;
    }

    public int hashCode() {
        int iHashCode = this.successfulResponseModel.hashCode() * 31;
        e eVar = this.errorScreenModel;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "MobileOrderListSectionResponse(successfulResponseModel=" + this.successfulResponseModel + ", errorScreenModel=" + this.errorScreenModel + ")";
    }

    public MobileOrderListSectionResponse(@NotNull List<MobileOrderListSectionModel> list, @Nullable e eVar) {
        Intrinsics.checkNotNullParameter(list, "successfulResponseModel");
        this.successfulResponseModel = list;
        this.errorScreenModel = eVar;
    }

    public /* synthetic */ MobileOrderListSectionResponse(List list, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : eVar);
    }
}
