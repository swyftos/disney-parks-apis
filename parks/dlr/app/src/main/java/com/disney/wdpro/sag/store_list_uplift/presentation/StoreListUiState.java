package com.disney.wdpro.sag.store_list_uplift.presentation;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.components.FullScreenErrorModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState;", "", "Loading", "Content", "Error", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState$Content;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState$Error;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState$Loading;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface StoreListUiState {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState$Content;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState;", "screenModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;)V", "getScreenModel", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Content implements StoreListUiState {
        public static final int $stable = 8;

        @NotNull
        private final StoreListScreenModel screenModel;

        public Content(@NotNull StoreListScreenModel storeListScreenModel) {
            Intrinsics.checkNotNullParameter(storeListScreenModel, "screenModel");
            this.screenModel = storeListScreenModel;
        }

        public static /* synthetic */ Content copy$default(Content content, StoreListScreenModel storeListScreenModel, int i, Object obj) {
            if ((i & 1) != 0) {
                storeListScreenModel = content.screenModel;
            }
            return content.copy(storeListScreenModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StoreListScreenModel getScreenModel() {
            return this.screenModel;
        }

        @NotNull
        public final Content copy(@NotNull StoreListScreenModel screenModel) {
            Intrinsics.checkNotNullParameter(screenModel, "screenModel");
            return new Content(screenModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Content) && Intrinsics.areEqual(this.screenModel, ((Content) other).screenModel);
        }

        @NotNull
        public final StoreListScreenModel getScreenModel() {
            return this.screenModel;
        }

        public int hashCode() {
            return this.screenModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(screenModel=" + this.screenModel + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState$Error;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState;", "errorModel", "Lcom/disney/wdpro/sag/common/components/FullScreenErrorModel;", "<init>", "(Lcom/disney/wdpro/sag/common/components/FullScreenErrorModel;)V", "getErrorModel", "()Lcom/disney/wdpro/sag/common/components/FullScreenErrorModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Error implements StoreListUiState {
        public static final int $stable = 0;

        @NotNull
        private final FullScreenErrorModel errorModel;

        public Error(@NotNull FullScreenErrorModel fullScreenErrorModel) {
            Intrinsics.checkNotNullParameter(fullScreenErrorModel, "errorModel");
            this.errorModel = fullScreenErrorModel;
        }

        public static /* synthetic */ Error copy$default(Error error, FullScreenErrorModel fullScreenErrorModel, int i, Object obj) {
            if ((i & 1) != 0) {
                fullScreenErrorModel = error.errorModel;
            }
            return error.copy(fullScreenErrorModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FullScreenErrorModel getErrorModel() {
            return this.errorModel;
        }

        @NotNull
        public final Error copy(@NotNull FullScreenErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            return new Error(errorModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.errorModel, ((Error) other).errorModel);
        }

        @NotNull
        public final FullScreenErrorModel getErrorModel() {
            return this.errorModel;
        }

        public int hashCode() {
            return this.errorModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(errorModel=" + this.errorModel + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState$Loading;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Loading implements StoreListUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -1060879445;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }
}
