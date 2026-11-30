package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningBannerCopyModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "description", "addItemCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getAddItemCTA", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanCartWarningBannerCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String addItemCTA;

    @NotNull
    private final String description;

    @NotNull
    private final String title;

    public DinePlanCartWarningBannerCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "addItemCTA");
        this.title = str;
        this.description = str2;
        this.addItemCTA = str3;
    }

    public static /* synthetic */ DinePlanCartWarningBannerCopyModel copy$default(DinePlanCartWarningBannerCopyModel dinePlanCartWarningBannerCopyModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dinePlanCartWarningBannerCopyModel.title;
        }
        if ((i & 2) != 0) {
            str2 = dinePlanCartWarningBannerCopyModel.description;
        }
        if ((i & 4) != 0) {
            str3 = dinePlanCartWarningBannerCopyModel.addItemCTA;
        }
        return dinePlanCartWarningBannerCopyModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddItemCTA() {
        return this.addItemCTA;
    }

    @NotNull
    public final DinePlanCartWarningBannerCopyModel copy(@NotNull String title, @NotNull String description, @NotNull String addItemCTA) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(addItemCTA, "addItemCTA");
        return new DinePlanCartWarningBannerCopyModel(title, description, addItemCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanCartWarningBannerCopyModel)) {
            return false;
        }
        DinePlanCartWarningBannerCopyModel dinePlanCartWarningBannerCopyModel = (DinePlanCartWarningBannerCopyModel) other;
        return Intrinsics.areEqual(this.title, dinePlanCartWarningBannerCopyModel.title) && Intrinsics.areEqual(this.description, dinePlanCartWarningBannerCopyModel.description) && Intrinsics.areEqual(this.addItemCTA, dinePlanCartWarningBannerCopyModel.addItemCTA);
    }

    @NotNull
    public final String getAddItemCTA() {
        return this.addItemCTA;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.addItemCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanCartWarningBannerCopyModel(title=" + this.title + ", description=" + this.description + ", addItemCTA=" + this.addItemCTA + ")";
    }
}
