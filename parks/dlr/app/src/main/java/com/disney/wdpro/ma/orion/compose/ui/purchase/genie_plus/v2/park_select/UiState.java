package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "", "<init>", "()V", "ParksWithCtaState", "ContentFailure", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ContentFailure;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class UiState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ContentFailure;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContentFailure extends UiState {
        public static final int $stable = 0;

        @NotNull
        public static final ContentFailure INSTANCE = new ContentFailure();

        private ContentFailure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "items", "", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "defaultOption", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "continueCTAConfig", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "getDefaultOption", "()Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "getContinueCTAConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ParksWithCtaState extends UiState {
        public static final int $stable = 8;

        @NotNull
        private final ParkSelectContinueCTAComposableConfig continueCTAConfig;

        @Nullable
        private final ParkSelectItem.AvailablePark defaultOption;

        @NotNull
        private final List<ParkSelectItem> items;

        @NotNull
        private final TextWithAccessibility screenTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ParksWithCtaState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends ParkSelectItem> list, @Nullable ParkSelectItem.AvailablePark availablePark, @NotNull ParkSelectContinueCTAComposableConfig parkSelectContinueCTAComposableConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(parkSelectContinueCTAComposableConfig, "continueCTAConfig");
            this.screenTitle = textWithAccessibility;
            this.items = list;
            this.defaultOption = availablePark;
            this.continueCTAConfig = parkSelectContinueCTAComposableConfig;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParksWithCtaState copy$default(ParksWithCtaState parksWithCtaState, TextWithAccessibility textWithAccessibility, List list, ParkSelectItem.AvailablePark availablePark, ParkSelectContinueCTAComposableConfig parkSelectContinueCTAComposableConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = parksWithCtaState.screenTitle;
            }
            if ((i & 2) != 0) {
                list = parksWithCtaState.items;
            }
            if ((i & 4) != 0) {
                availablePark = parksWithCtaState.defaultOption;
            }
            if ((i & 8) != 0) {
                parkSelectContinueCTAComposableConfig = parksWithCtaState.continueCTAConfig;
            }
            return parksWithCtaState.copy(textWithAccessibility, list, availablePark, parkSelectContinueCTAComposableConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final List<ParkSelectItem> component2() {
            return this.items;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ParkSelectItem.AvailablePark getDefaultOption() {
            return this.defaultOption;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ParkSelectContinueCTAComposableConfig getContinueCTAConfig() {
            return this.continueCTAConfig;
        }

        @NotNull
        public final ParksWithCtaState copy(@NotNull TextWithAccessibility screenTitle, @NotNull List<? extends ParkSelectItem> items, @Nullable ParkSelectItem.AvailablePark defaultOption, @NotNull ParkSelectContinueCTAComposableConfig continueCTAConfig) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(continueCTAConfig, "continueCTAConfig");
            return new ParksWithCtaState(screenTitle, items, defaultOption, continueCTAConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParksWithCtaState)) {
                return false;
            }
            ParksWithCtaState parksWithCtaState = (ParksWithCtaState) other;
            return Intrinsics.areEqual(this.screenTitle, parksWithCtaState.screenTitle) && Intrinsics.areEqual(this.items, parksWithCtaState.items) && Intrinsics.areEqual(this.defaultOption, parksWithCtaState.defaultOption) && Intrinsics.areEqual(this.continueCTAConfig, parksWithCtaState.continueCTAConfig);
        }

        @NotNull
        public final ParkSelectContinueCTAComposableConfig getContinueCTAConfig() {
            return this.continueCTAConfig;
        }

        @Nullable
        public final ParkSelectItem.AvailablePark getDefaultOption() {
            return this.defaultOption;
        }

        @NotNull
        public final List<ParkSelectItem> getItems() {
            return this.items;
        }

        @NotNull
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            int iHashCode = ((this.screenTitle.hashCode() * 31) + this.items.hashCode()) * 31;
            ParkSelectItem.AvailablePark availablePark = this.defaultOption;
            return ((iHashCode + (availablePark == null ? 0 : availablePark.hashCode())) * 31) + this.continueCTAConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "ParksWithCtaState(screenTitle=" + this.screenTitle + ", items=" + this.items + ", defaultOption=" + this.defaultOption + ", continueCTAConfig=" + this.continueCTAConfig + ")";
        }
    }

    public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UiState() {
    }
}
