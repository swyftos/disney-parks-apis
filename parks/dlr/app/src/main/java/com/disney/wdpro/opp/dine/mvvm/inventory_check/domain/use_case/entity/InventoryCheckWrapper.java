package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/entity/InventoryCheckWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "halfStackDialogModel", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemsUnavailable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "vnItemsUnavailable", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/List;)V", "getHalfStackDialogModel", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "getThrowable", "()Ljava/lang/Throwable;", "getItemsUnavailable", "()Ljava/util/List;", "getVnItemsUnavailable", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InventoryCheckWrapper {
    public static final int $stable = 8;

    @Nullable
    private final MobileOrderInventoryCheckDialogModel halfStackDialogModel;

    @NotNull
    private final List<String> itemsUnavailable;

    @Nullable
    private final Throwable throwable;

    @NotNull
    private final List<String> vnItemsUnavailable;

    public InventoryCheckWrapper() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InventoryCheckWrapper copy$default(InventoryCheckWrapper inventoryCheckWrapper, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, Throwable th, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            mobileOrderInventoryCheckDialogModel = inventoryCheckWrapper.halfStackDialogModel;
        }
        if ((i & 2) != 0) {
            th = inventoryCheckWrapper.throwable;
        }
        if ((i & 4) != 0) {
            list = inventoryCheckWrapper.itemsUnavailable;
        }
        if ((i & 8) != 0) {
            list2 = inventoryCheckWrapper.vnItemsUnavailable;
        }
        return inventoryCheckWrapper.copy(mobileOrderInventoryCheckDialogModel, th, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MobileOrderInventoryCheckDialogModel getHalfStackDialogModel() {
        return this.halfStackDialogModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final List<String> component3() {
        return this.itemsUnavailable;
    }

    @NotNull
    public final List<String> component4() {
        return this.vnItemsUnavailable;
    }

    @NotNull
    public final InventoryCheckWrapper copy(@Nullable MobileOrderInventoryCheckDialogModel halfStackDialogModel, @Nullable Throwable throwable, @NotNull List<String> itemsUnavailable, @NotNull List<String> vnItemsUnavailable) {
        Intrinsics.checkNotNullParameter(itemsUnavailable, "itemsUnavailable");
        Intrinsics.checkNotNullParameter(vnItemsUnavailable, "vnItemsUnavailable");
        return new InventoryCheckWrapper(halfStackDialogModel, throwable, itemsUnavailable, vnItemsUnavailable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryCheckWrapper)) {
            return false;
        }
        InventoryCheckWrapper inventoryCheckWrapper = (InventoryCheckWrapper) other;
        return Intrinsics.areEqual(this.halfStackDialogModel, inventoryCheckWrapper.halfStackDialogModel) && Intrinsics.areEqual(this.throwable, inventoryCheckWrapper.throwable) && Intrinsics.areEqual(this.itemsUnavailable, inventoryCheckWrapper.itemsUnavailable) && Intrinsics.areEqual(this.vnItemsUnavailable, inventoryCheckWrapper.vnItemsUnavailable);
    }

    @Nullable
    public final MobileOrderInventoryCheckDialogModel getHalfStackDialogModel() {
        return this.halfStackDialogModel;
    }

    @NotNull
    public final List<String> getItemsUnavailable() {
        return this.itemsUnavailable;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final List<String> getVnItemsUnavailable() {
        return this.vnItemsUnavailable;
    }

    public int hashCode() {
        MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel = this.halfStackDialogModel;
        int iHashCode = (mobileOrderInventoryCheckDialogModel == null ? 0 : mobileOrderInventoryCheckDialogModel.hashCode()) * 31;
        Throwable th = this.throwable;
        return ((((iHashCode + (th != null ? th.hashCode() : 0)) * 31) + this.itemsUnavailable.hashCode()) * 31) + this.vnItemsUnavailable.hashCode();
    }

    @NotNull
    public String toString() {
        return "InventoryCheckWrapper(halfStackDialogModel=" + this.halfStackDialogModel + ", throwable=" + this.throwable + ", itemsUnavailable=" + this.itemsUnavailable + ", vnItemsUnavailable=" + this.vnItemsUnavailable + ")";
    }

    public InventoryCheckWrapper(@Nullable MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, @Nullable Throwable th, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "itemsUnavailable");
        Intrinsics.checkNotNullParameter(list2, "vnItemsUnavailable");
        this.halfStackDialogModel = mobileOrderInventoryCheckDialogModel;
        this.throwable = th;
        this.itemsUnavailable = list;
        this.vnItemsUnavailable = list2;
    }

    public /* synthetic */ InventoryCheckWrapper(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, Throwable th, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mobileOrderInventoryCheckDialogModel, (i & 2) != 0 ? null : th, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
