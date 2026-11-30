package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ>\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", "Leq/n;", "headerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "locations", "emptyListMessage", "<init>", "(Ljava/lang/String;Leq/n;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Leq/n;", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Leq/n;Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Leq/n;", "getHeaderModel", "Ljava/util/List;", "getLocations", "getEmptyListMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderListSectionModel {
    public static final int $stable = 8;

    @NotNull
    private final String emptyListMessage;

    @NotNull
    private final eq.n headerModel;

    @NotNull
    private final String id;

    @NotNull
    private final List<MobileOrderLocationCardModel> locations;

    public MobileOrderListSectionModel(@NotNull String str, @NotNull eq.n nVar, @NotNull List<MobileOrderLocationCardModel> list, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(nVar, "headerModel");
        Intrinsics.checkNotNullParameter(list, "locations");
        Intrinsics.checkNotNullParameter(str2, "emptyListMessage");
        this.id = str;
        this.headerModel = nVar;
        this.locations = list;
        this.emptyListMessage = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderListSectionModel copy$default(MobileOrderListSectionModel mobileOrderListSectionModel, String str, eq.n nVar, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderListSectionModel.id;
        }
        if ((i & 2) != 0) {
            nVar = mobileOrderListSectionModel.headerModel;
        }
        if ((i & 4) != 0) {
            list = mobileOrderListSectionModel.locations;
        }
        if ((i & 8) != 0) {
            str2 = mobileOrderListSectionModel.emptyListMessage;
        }
        return mobileOrderListSectionModel.copy(str, nVar, list, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final eq.n getHeaderModel() {
        return this.headerModel;
    }

    @NotNull
    public final List<MobileOrderLocationCardModel> component3() {
        return this.locations;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmptyListMessage() {
        return this.emptyListMessage;
    }

    @NotNull
    public final MobileOrderListSectionModel copy(@NotNull String id, @NotNull eq.n headerModel, @NotNull List<MobileOrderLocationCardModel> locations, @NotNull String emptyListMessage) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(emptyListMessage, "emptyListMessage");
        return new MobileOrderListSectionModel(id, headerModel, locations, emptyListMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderListSectionModel)) {
            return false;
        }
        MobileOrderListSectionModel mobileOrderListSectionModel = (MobileOrderListSectionModel) other;
        return Intrinsics.areEqual(this.id, mobileOrderListSectionModel.id) && Intrinsics.areEqual(this.headerModel, mobileOrderListSectionModel.headerModel) && Intrinsics.areEqual(this.locations, mobileOrderListSectionModel.locations) && Intrinsics.areEqual(this.emptyListMessage, mobileOrderListSectionModel.emptyListMessage);
    }

    @NotNull
    public final String getEmptyListMessage() {
        return this.emptyListMessage;
    }

    @NotNull
    public final eq.n getHeaderModel() {
        return this.headerModel;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<MobileOrderLocationCardModel> getLocations() {
        return this.locations;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.headerModel.hashCode()) * 31) + this.locations.hashCode()) * 31) + this.emptyListMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderListSectionModel(id=" + this.id + ", headerModel=" + this.headerModel + ", locations=" + this.locations + ", emptyListMessage=" + this.emptyListMessage + ")";
    }
}
