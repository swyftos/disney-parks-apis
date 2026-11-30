package com.disney.wdpro.sag.store_list_uplift.domain.usecase.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListExpandableCta;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListHeaderModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreSection;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/GetParticipantStoresModel;", "", "header", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "storeSections", "", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreSection;", "expandedCta", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "collapsedCta", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;Ljava/util/List;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;)V", "getHeader", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "getStoreSections", "()Ljava/util/List;", "getExpandedCta", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "getCollapsedCta", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetParticipantStoresModel {
    public static final int $stable = 8;

    @NotNull
    private final StoreListExpandableCta collapsedCta;

    @NotNull
    private final StoreListExpandableCta expandedCta;

    @NotNull
    private final StoreListHeaderModel header;

    @NotNull
    private final List<StoreSection> storeSections;

    public GetParticipantStoresModel(@NotNull StoreListHeaderModel storeListHeaderModel, @NotNull List<StoreSection> list, @NotNull StoreListExpandableCta storeListExpandableCta, @NotNull StoreListExpandableCta storeListExpandableCta2) {
        Intrinsics.checkNotNullParameter(storeListHeaderModel, "header");
        Intrinsics.checkNotNullParameter(list, "storeSections");
        Intrinsics.checkNotNullParameter(storeListExpandableCta, "expandedCta");
        Intrinsics.checkNotNullParameter(storeListExpandableCta2, "collapsedCta");
        this.header = storeListHeaderModel;
        this.storeSections = list;
        this.expandedCta = storeListExpandableCta;
        this.collapsedCta = storeListExpandableCta2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetParticipantStoresModel copy$default(GetParticipantStoresModel getParticipantStoresModel, StoreListHeaderModel storeListHeaderModel, List list, StoreListExpandableCta storeListExpandableCta, StoreListExpandableCta storeListExpandableCta2, int i, Object obj) {
        if ((i & 1) != 0) {
            storeListHeaderModel = getParticipantStoresModel.header;
        }
        if ((i & 2) != 0) {
            list = getParticipantStoresModel.storeSections;
        }
        if ((i & 4) != 0) {
            storeListExpandableCta = getParticipantStoresModel.expandedCta;
        }
        if ((i & 8) != 0) {
            storeListExpandableCta2 = getParticipantStoresModel.collapsedCta;
        }
        return getParticipantStoresModel.copy(storeListHeaderModel, list, storeListExpandableCta, storeListExpandableCta2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StoreListHeaderModel getHeader() {
        return this.header;
    }

    @NotNull
    public final List<StoreSection> component2() {
        return this.storeSections;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StoreListExpandableCta getExpandedCta() {
        return this.expandedCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StoreListExpandableCta getCollapsedCta() {
        return this.collapsedCta;
    }

    @NotNull
    public final GetParticipantStoresModel copy(@NotNull StoreListHeaderModel header, @NotNull List<StoreSection> storeSections, @NotNull StoreListExpandableCta expandedCta, @NotNull StoreListExpandableCta collapsedCta) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(storeSections, "storeSections");
        Intrinsics.checkNotNullParameter(expandedCta, "expandedCta");
        Intrinsics.checkNotNullParameter(collapsedCta, "collapsedCta");
        return new GetParticipantStoresModel(header, storeSections, expandedCta, collapsedCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetParticipantStoresModel)) {
            return false;
        }
        GetParticipantStoresModel getParticipantStoresModel = (GetParticipantStoresModel) other;
        return Intrinsics.areEqual(this.header, getParticipantStoresModel.header) && Intrinsics.areEqual(this.storeSections, getParticipantStoresModel.storeSections) && Intrinsics.areEqual(this.expandedCta, getParticipantStoresModel.expandedCta) && Intrinsics.areEqual(this.collapsedCta, getParticipantStoresModel.collapsedCta);
    }

    @NotNull
    public final StoreListExpandableCta getCollapsedCta() {
        return this.collapsedCta;
    }

    @NotNull
    public final StoreListExpandableCta getExpandedCta() {
        return this.expandedCta;
    }

    @NotNull
    public final StoreListHeaderModel getHeader() {
        return this.header;
    }

    @NotNull
    public final List<StoreSection> getStoreSections() {
        return this.storeSections;
    }

    public int hashCode() {
        return (((((this.header.hashCode() * 31) + this.storeSections.hashCode()) * 31) + this.expandedCta.hashCode()) * 31) + this.collapsedCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetParticipantStoresModel(header=" + this.header + ", storeSections=" + this.storeSections + ", expandedCta=" + this.expandedCta + ", collapsedCta=" + this.collapsedCta + ")";
    }
}
