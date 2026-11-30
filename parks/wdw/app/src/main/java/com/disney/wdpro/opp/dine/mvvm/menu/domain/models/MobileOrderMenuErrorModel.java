package com.disney.wdpro.opp.dine.mvvm.menu.domain.models;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderMenuErrorModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorModel", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;)V", "getHeader", "()Ljava/lang/String;", "getErrorModel", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderMenuErrorModel {
    public static final int $stable = 8;

    @NotNull
    private final MenuErrorRecyclerModel errorModel;

    @NotNull
    private final String header;

    public MobileOrderMenuErrorModel(@NotNull String str, @NotNull MenuErrorRecyclerModel menuErrorRecyclerModel) {
        Intrinsics.checkNotNullParameter(str, "header");
        Intrinsics.checkNotNullParameter(menuErrorRecyclerModel, "errorModel");
        this.header = str;
        this.errorModel = menuErrorRecyclerModel;
    }

    public static /* synthetic */ MobileOrderMenuErrorModel copy$default(MobileOrderMenuErrorModel mobileOrderMenuErrorModel, String str, MenuErrorRecyclerModel menuErrorRecyclerModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderMenuErrorModel.header;
        }
        if ((i & 2) != 0) {
            menuErrorRecyclerModel = mobileOrderMenuErrorModel.errorModel;
        }
        return mobileOrderMenuErrorModel.copy(str, menuErrorRecyclerModel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MenuErrorRecyclerModel getErrorModel() {
        return this.errorModel;
    }

    @NotNull
    public final MobileOrderMenuErrorModel copy(@NotNull String header, @NotNull MenuErrorRecyclerModel errorModel) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        return new MobileOrderMenuErrorModel(header, errorModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderMenuErrorModel)) {
            return false;
        }
        MobileOrderMenuErrorModel mobileOrderMenuErrorModel = (MobileOrderMenuErrorModel) other;
        return Intrinsics.areEqual(this.header, mobileOrderMenuErrorModel.header) && Intrinsics.areEqual(this.errorModel, mobileOrderMenuErrorModel.errorModel);
    }

    @NotNull
    public final MenuErrorRecyclerModel getErrorModel() {
        return this.errorModel;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    public int hashCode() {
        return (this.header.hashCode() * 31) + this.errorModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderMenuErrorModel(header=" + this.header + ", errorModel=" + this.errorModel + ")";
    }
}
