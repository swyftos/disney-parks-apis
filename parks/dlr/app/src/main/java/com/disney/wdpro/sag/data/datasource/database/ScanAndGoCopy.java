package com.disney.wdpro.sag.data.datasource.database;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.model.GuestMetadata;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u0001:$\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy;", "", "<init>", "()V", "screens", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$Screens;", "getScreens", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$Screens;", "Screens", "BagScreenCopy", "OrderSummaryScreenCopy", "DisneyVisaDisclaimer", "CheckoutScreenCopy", "ConfirmationScreenCopy", "ConfirmationHeaderCopy", "ConfirmationDescriptionCopy", "ConfirmationPaymentCopy", "ConfirmationErrorBannerCopy", "AddItemScreensCopy", "ScannerScreenCopy", "ManualEntryScreenCopy", "AddItemErrors", "PriceCheckerScreensCopy", "ScannerErrors", "TutorialScreenCopy", "TutorialSteps", "PurchaseHistory", "PurchaseHistoryEmpty", "StoreSelection", "StoreSelectionGroups", "StoreListUnderAge", "LocationValidatorCopy", "LocationServicesOffCopy", "PreciseLocationOffCopy", "LocationServicesNotInRangeCopy", "StoreListUpLiftCopy", "StoreListUpLiftStoreCard", "StoreListUpLiftParticipantStores", "StoreListUpLiftNeedHelp", "StoreListUpLiftError", "StoreListUpLiftNeedHelpItem", "StoreListUpLiftExpandCollapseLocations", "StoreListUpLiftExpandCollapseItem", "StoreListUpLiftSavedItemsDialog", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoCopy {
    public static final int $stable = 8;

    @Nullable
    private final Screens screens;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemErrors;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "barcodeNotFound", "getBarcodeNotFound", "maxQuantity", "getMaxQuantity", "alcoholOrTobacco", "getAlcoholOrTobacco", "connectivity", "getConnectivity", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class AddItemErrors {
        public static final int $stable = 0;

        @Nullable
        private final String alcoholOrTobacco;

        @Nullable
        private final String barcodeNotFound;

        @Nullable
        private final String connectivity;

        @Nullable
        private final String maxQuantity;

        @Nullable
        private final String title;

        @Nullable
        public final String getAlcoholOrTobacco() {
            return this.alcoholOrTobacco;
        }

        @Nullable
        public final String getBarcodeNotFound() {
            return this.barcodeNotFound;
        }

        @Nullable
        public final String getConnectivity() {
            return this.connectivity;
        }

        @Nullable
        public final String getMaxQuantity() {
            return this.maxQuantity;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy;", "", "<init>", "()V", "bubbleBagIcon", "", "getBubbleBagIcon", "()Ljava/lang/String;", "scanner", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerScreenCopy;", "getScanner", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerScreenCopy;", "manualEntry", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ManualEntryScreenCopy;", "getManualEntry", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ManualEntryScreenCopy;", "addItemErrors", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemErrors;", "getAddItemErrors", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemErrors;", "toast", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy$Toast;", "getToast", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy$Toast;", "Toast", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class AddItemScreensCopy {
        public static final int $stable = 0;

        @Nullable
        private final AddItemErrors addItemErrors;

        @Nullable
        private final String bubbleBagIcon;

        @Nullable
        private final ManualEntryScreenCopy manualEntry;

        @Nullable
        private final ScannerScreenCopy scanner;

        @Nullable
        private final Toast toast;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy$Toast;", "", "<init>", "()V", "cta", "", "getCta", "()Ljava/lang/String;", "disclaimerText", "getDisclaimerText", "ctaItemAdded", "getCtaItemAdded", "iconItemAdded", "getIconItemAdded", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Toast {
            public static final int $stable = 0;

            @Nullable
            private final String cta;

            @Nullable
            private final String ctaItemAdded;

            @Nullable
            private final String disclaimerText;

            @Nullable
            private final String iconItemAdded;

            @Nullable
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            public final String getCtaItemAdded() {
                return this.ctaItemAdded;
            }

            @Nullable
            public final String getDisclaimerText() {
                return this.disclaimerText;
            }

            @Nullable
            public final String getIconItemAdded() {
                return this.iconItemAdded;
            }
        }

        @Nullable
        public final AddItemErrors getAddItemErrors() {
            return this.addItemErrors;
        }

        @Nullable
        public final String getBubbleBagIcon() {
            return this.bubbleBagIcon;
        }

        @Nullable
        public final ManualEntryScreenCopy getManualEntry() {
            return this.manualEntry;
        }

        @Nullable
        public final ScannerScreenCopy getScanner() {
            return this.scanner;
        }

        @Nullable
        public final Toast getToast() {
            return this.toast;
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\b456789:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0013R\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010*\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0013R\u0013\u0010,\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0013R\u0013\u0010.\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0013R\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006<"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy;", "", "<init>", "()V", "removeItemDialog", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$RemoveDialogCopy;", "getRemoveItemDialog", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$RemoveDialogCopy;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagItemCopy;", "getItem", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagItemCopy;", "cell", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$CellCopy;", "getCell", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$CellCopy;", "checkout", "", "getCheckout", "()Ljava/lang/String;", "disclaimer", "getDisclaimer", "empty", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagEmptyCopy;", "getEmpty", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagEmptyCopy;", "feesDisclaimer", "getFeesDisclaimer", "leaveDialog", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$LeaveDialogCopy;", "getLeaveDialog", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$LeaveDialogCopy;", "loaders", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$LoadersCopy;", "getLoaders", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$LoadersCopy;", "navBarTitle", "getNavBarTitle", "restoreDialog", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$RestoreDialogCopy;", "getRestoreDialog", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$RestoreDialogCopy;", "scanCTA", "getScanCTA", "subtotal", "getSubtotal", "whereIsMyDiscount", "getWhereIsMyDiscount", "bagErrors", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagErrorsCopy;", "getBagErrors", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagErrorsCopy;", "RemoveDialogCopy", "BagItemCopy", "CellCopy", "BagEmptyCopy", "LeaveDialogCopy", "LoadersCopy", "RestoreDialogCopy", "BagErrorsCopy", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class BagScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final BagErrorsCopy bagErrors;

        @Nullable
        private final CellCopy cell;

        @Nullable
        private final String checkout;

        @Nullable
        private final String disclaimer;

        @Nullable
        private final BagEmptyCopy empty;

        @Nullable
        private final String feesDisclaimer;

        @Nullable
        private final BagItemCopy item;

        @Nullable
        private final LeaveDialogCopy leaveDialog;

        @Nullable
        private final LoadersCopy loaders;

        @Nullable
        private final String navBarTitle;

        @Nullable
        private final RemoveDialogCopy removeItemDialog;

        @Nullable
        private final RestoreDialogCopy restoreDialog;

        @Nullable
        private final String scanCTA;

        @Nullable
        private final String subtotal;

        @Nullable
        private final String whereIsMyDiscount;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagEmptyCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "viewTutorial", "getViewTutorial", "scanCTA", "getScanCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class BagEmptyCopy {
            public static final int $stable = 0;

            @Nullable
            private final String description;

            @Nullable
            private final String scanCTA;

            @Nullable
            private final String title;

            @Nullable
            private final String viewTutorial;

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getScanCTA() {
                return this.scanCTA;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            public final String getViewTutorial() {
                return this.viewTutorial;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagErrorsCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "retryMessage", "getRetryMessage", "locationNotAvailable", "getLocationNotAvailable", "findAnotherStoreCta", "getFindAnotherStoreCta", "privacyErrorTitle", "getPrivacyErrorTitle", "privacyErrorMessage", "getPrivacyErrorMessage", "locationPermissionDenied", "getLocationPermissionDenied", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class BagErrorsCopy {
            public static final int $stable = 0;

            @Nullable
            private final String findAnotherStoreCta;

            @Nullable
            private final String locationNotAvailable;

            @Nullable
            private final String locationPermissionDenied;

            @Nullable
            private final String privacyErrorMessage;

            @Nullable
            private final String privacyErrorTitle;

            @Nullable
            private final String retryMessage;

            @Nullable
            private final String title;

            @Nullable
            public final String getFindAnotherStoreCta() {
                return this.findAnotherStoreCta;
            }

            @Nullable
            public final String getLocationNotAvailable() {
                return this.locationNotAvailable;
            }

            @Nullable
            public final String getLocationPermissionDenied() {
                return this.locationPermissionDenied;
            }

            @Nullable
            public final String getPrivacyErrorMessage() {
                return this.privacyErrorMessage;
            }

            @Nullable
            public final String getPrivacyErrorTitle() {
                return this.privacyErrorTitle;
            }

            @Nullable
            public final String getRetryMessage() {
                return this.retryMessage;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$BagItemCopy;", "", "<init>", "()V", "maxQuantityMessage", "", "getMaxQuantityMessage", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class BagItemCopy {
            public static final int $stable = 0;

            @Nullable
            private final String maxQuantityMessage;

            @Nullable
            public final String getMaxQuantityMessage() {
                return this.maxQuantityMessage;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$CellCopy;", "", "<init>", "()V", "deleteCTA", "", "getDeleteCTA", "()Ljava/lang/String;", "quantity", "getQuantity", "swipeToDeleteCTA", "getSwipeToDeleteCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CellCopy {
            public static final int $stable = 0;

            @Nullable
            private final String deleteCTA;

            @Nullable
            private final String quantity;

            @Nullable
            private final String swipeToDeleteCTA;

            @Nullable
            public final String getDeleteCTA() {
                return this.deleteCTA;
            }

            @Nullable
            public final String getQuantity() {
                return this.quantity;
            }

            @Nullable
            public final String getSwipeToDeleteCTA() {
                return this.swipeToDeleteCTA;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$LeaveDialogCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "confirmCTA", "getConfirmCTA", "denyCTA", "getDenyCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LeaveDialogCopy {
            public static final int $stable = 0;

            @Nullable
            private final String confirmCTA;

            @Nullable
            private final String denyCTA;

            @Nullable
            private final String message;

            @Nullable
            private final String title;

            @Nullable
            public final String getConfirmCTA() {
                return this.confirmCTA;
            }

            @Nullable
            public final String getDenyCTA() {
                return this.denyCTA;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$LoadersCopy;", "", "<init>", "()V", "addItem", "", "getAddItem", "()Ljava/lang/String;", "calculate", "getCalculate", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LoadersCopy {
            public static final int $stable = 0;

            @Nullable
            private final String addItem;

            @Nullable
            private final String calculate;

            @Nullable
            public final String getAddItem() {
                return this.addItem;
            }

            @Nullable
            public final String getCalculate() {
                return this.calculate;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$RemoveDialogCopy;", "", "<init>", "()V", "dismissIcon", "", "getDismissIcon", "()Ljava/lang/String;", "title", "getTitle", "cancelCTA", "getCancelCTA", "removeCTA", "getRemoveCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RemoveDialogCopy {
            public static final int $stable = 0;

            @Nullable
            private final String cancelCTA;

            @Nullable
            private final String dismissIcon;

            @Nullable
            private final String removeCTA;

            @Nullable
            private final String title;

            @Nullable
            public final String getCancelCTA() {
                return this.cancelCTA;
            }

            @Nullable
            public final String getDismissIcon() {
                return this.dismissIcon;
            }

            @Nullable
            public final String getRemoveCTA() {
                return this.removeCTA;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy$RestoreDialogCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "confirmCTA", "getConfirmCTA", "denyCTA", "getDenyCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RestoreDialogCopy {
            public static final int $stable = 0;

            @Nullable
            private final String confirmCTA;

            @Nullable
            private final String denyCTA;

            @Nullable
            private final String message;

            @Nullable
            private final String title;

            @Nullable
            public final String getConfirmCTA() {
                return this.confirmCTA;
            }

            @Nullable
            public final String getDenyCTA() {
                return this.denyCTA;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Nullable
        public final BagErrorsCopy getBagErrors() {
            return this.bagErrors;
        }

        @Nullable
        public final CellCopy getCell() {
            return this.cell;
        }

        @Nullable
        public final String getCheckout() {
            return this.checkout;
        }

        @Nullable
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        public final BagEmptyCopy getEmpty() {
            return this.empty;
        }

        @Nullable
        public final String getFeesDisclaimer() {
            return this.feesDisclaimer;
        }

        @Nullable
        public final BagItemCopy getItem() {
            return this.item;
        }

        @Nullable
        public final LeaveDialogCopy getLeaveDialog() {
            return this.leaveDialog;
        }

        @Nullable
        public final LoadersCopy getLoaders() {
            return this.loaders;
        }

        @Nullable
        public final String getNavBarTitle() {
            return this.navBarTitle;
        }

        @Nullable
        public final RemoveDialogCopy getRemoveItemDialog() {
            return this.removeItemDialog;
        }

        @Nullable
        public final RestoreDialogCopy getRestoreDialog() {
            return this.restoreDialog;
        }

        @Nullable
        public final String getScanCTA() {
            return this.scanCTA;
        }

        @Nullable
        public final String getSubtotal() {
            return this.subtotal;
        }

        @Nullable
        public final String getWhereIsMyDiscount() {
            return this.whereIsMyDiscount;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u00040123B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007¨\u00064"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "summary", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Summary;", "getSummary", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Summary;", "originalPrice", "getOriginalPrice", "totalDiscount", "getTotalDiscount", "taxes", "getTaxes", "totalTitle", "getTotalTitle", "subTotal", "getSubTotal", "discount", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Discount;", "getDiscount", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Discount;", "officialCardTitle", "getOfficialCardTitle", "prices", "getPrices", "itemCount", "getItemCount", "purchaseButton", "getPurchaseButton", "paymentHeaderTitle", "getPaymentHeaderTitle", "errors", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Errors;", "getErrors", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Errors;", "retryButton", "getRetryButton", "payments", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$PaymentTypes;", "getPayments", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$PaymentTypes;", "feesSectionTitle", "getFeesSectionTitle", "Summary", "Errors", "Discount", "PaymentTypes", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CheckoutScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final Discount discount;

        @Nullable
        private final Errors errors;

        @Nullable
        private final String feesSectionTitle;

        @Nullable
        private final String itemCount;

        @Nullable
        private final String officialCardTitle;

        @Nullable
        private final String originalPrice;

        @Nullable
        private final String paymentHeaderTitle;

        @Nullable
        private final PaymentTypes payments;

        @Nullable
        private final String prices;

        @Nullable
        private final String purchaseButton;

        @Nullable
        private final String retryButton;

        @Nullable
        private final String subTotal;

        @Nullable
        private final Summary summary;

        @Nullable
        private final String taxes;

        @Nullable
        private final String title;

        @Nullable
        private final String totalDiscount;

        @Nullable
        private final String totalTitle;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Discount;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "termsAndConditionsRange", "getTermsAndConditionsRange", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Discount {
            public static final int $stable = 0;

            @Nullable
            private final String description;

            @Nullable
            private final String termsAndConditionsRange;

            @Nullable
            private final String title;

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getTermsAndConditionsRange() {
                return this.termsAndConditionsRange;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Errors;", "", "<init>", "()V", "orderError", "", "getOrderError", "()Ljava/lang/String;", "title", "getTitle", "payment", "getPayment", "description", "getDescription", "message", "getMessage", "cta", "getCta", "sessionExpired", "getSessionExpired", "tryAgain", "getTryAgain", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Errors {
            public static final int $stable = 0;

            @Nullable
            private final String cta;

            @Nullable
            private final String description;

            @Nullable
            private final String message;

            @Nullable
            private final String orderError;

            @Nullable
            private final String payment;

            @Nullable
            private final String sessionExpired;

            @Nullable
            private final String title;

            @Nullable
            private final String tryAgain;

            @Nullable
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getOrderError() {
                return this.orderError;
            }

            @Nullable
            public final String getPayment() {
                return this.payment;
            }

            @Nullable
            public final String getSessionExpired() {
                return this.sessionExpired;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            public final String getTryAgain() {
                return this.tryAgain;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$PaymentTypes;", "", "<init>", "()V", "paymentTitle", "", "getPaymentTitle", "()Ljava/lang/String;", "creditCard", "getCreditCard", "debitCard", "getDebitCard", "disneyGiftCard", "getDisneyGiftCard", "disneyRewardsRedemptionCard", "getDisneyRewardsRedemptionCard", "disneyVisaCard", "getDisneyVisaCard", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class PaymentTypes {
            public static final int $stable = 0;

            @Nullable
            private final String creditCard;

            @Nullable
            private final String debitCard;

            @Nullable
            private final String disneyGiftCard;

            @Nullable
            private final String disneyRewardsRedemptionCard;

            @Nullable
            private final String disneyVisaCard;

            @Nullable
            private final String paymentTitle;

            @Nullable
            public final String getCreditCard() {
                return this.creditCard;
            }

            @Nullable
            public final String getDebitCard() {
                return this.debitCard;
            }

            @Nullable
            public final String getDisneyGiftCard() {
                return this.disneyGiftCard;
            }

            @Nullable
            public final String getDisneyRewardsRedemptionCard() {
                return this.disneyRewardsRedemptionCard;
            }

            @Nullable
            public final String getDisneyVisaCard() {
                return this.disneyVisaCard;
            }

            @Nullable
            public final String getPaymentTitle() {
                return this.paymentTitle;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy$Summary;", "", "<init>", "()V", "items", "", "getItems", "()Ljava/lang/String;", ScanAndGoApiPathConstants.PATH_ITEM, "getItem", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Summary {
            public static final int $stable = 0;

            @Nullable
            private final String item;

            @Nullable
            private final String items;

            @Nullable
            public final String getItem() {
                return this.item;
            }

            @Nullable
            public final String getItems() {
                return this.items;
            }
        }

        @Nullable
        public final Discount getDiscount() {
            return this.discount;
        }

        @Nullable
        public final Errors getErrors() {
            return this.errors;
        }

        @Nullable
        public final String getFeesSectionTitle() {
            return this.feesSectionTitle;
        }

        @Nullable
        public final String getItemCount() {
            return this.itemCount;
        }

        @Nullable
        public final String getOfficialCardTitle() {
            return this.officialCardTitle;
        }

        @Nullable
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        public final String getPaymentHeaderTitle() {
            return this.paymentHeaderTitle;
        }

        @Nullable
        public final PaymentTypes getPayments() {
            return this.payments;
        }

        @Nullable
        public final String getPrices() {
            return this.prices;
        }

        @Nullable
        public final String getPurchaseButton() {
            return this.purchaseButton;
        }

        @Nullable
        public final String getRetryButton() {
            return this.retryButton;
        }

        @Nullable
        public final String getSubTotal() {
            return this.subTotal;
        }

        @Nullable
        public final Summary getSummary() {
            return this.summary;
        }

        @Nullable
        public final String getTaxes() {
            return this.taxes;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTotalDiscount() {
            return this.totalDiscount;
        }

        @Nullable
        public final String getTotalTitle() {
            return this.totalTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationDescriptionCopy;", "", "<init>", "()V", "currentTime", "", "getCurrentTime", "()Ljava/lang/String;", "purchased", "getPurchased", "orderId", "getOrderId", "totalItems", "getTotalItems", "totalPrice", "getTotalPrice", GuestMetadata.EMAIL, "getEmail", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConfirmationDescriptionCopy {
        public static final int $stable = 0;

        @Nullable
        private final String currentTime;

        @Nullable
        private final String email;

        @Nullable
        private final String orderId;

        @Nullable
        private final String purchased;

        @Nullable
        private final String totalItems;

        @Nullable
        private final String totalPrice;

        @Nullable
        public final String getCurrentTime() {
            return this.currentTime;
        }

        @Nullable
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        public final String getPurchased() {
            return this.purchased;
        }

        @Nullable
        public final String getTotalItems() {
            return this.totalItems;
        }

        @Nullable
        public final String getTotalPrice() {
            return this.totalPrice;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationErrorBannerCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConfirmationErrorBannerCopy {
        public static final int $stable = 0;

        @Nullable
        private final String detail;

        @Nullable
        private final String title;

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationHeaderCopy;", "", "<init>", "()V", "thankYou", "", "getThankYou", "()Ljava/lang/String;", "showThisCode", "getShowThisCode", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConfirmationHeaderCopy {
        public static final int $stable = 0;

        @Nullable
        private final String showThisCode;

        @Nullable
        private final String thankYou;

        @Nullable
        public final String getShowThisCode() {
            return this.showThisCode;
        }

        @Nullable
        public final String getThankYou() {
            return this.thankYou;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationPaymentCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "originalPrice", "getOriginalPrice", "totalDiscount", "getTotalDiscount", "subTotal", "getSubTotal", "tax", "getTax", "totalPaymentDue", "getTotalPaymentDue", "prices", "getPrices", "itemCount", "getItemCount", "gift", "getGift", "reward", "getReward", "cardFormat", "getCardFormat", "placedOn", "getPlacedOn", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConfirmationPaymentCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cardFormat;

        @Nullable
        private final String gift;

        @Nullable
        private final String itemCount;

        @Nullable
        private final String originalPrice;

        @Nullable
        private final String placedOn;

        @Nullable
        private final String prices;

        @Nullable
        private final String reward;

        @Nullable
        private final String subTotal;

        @Nullable
        private final String tax;

        @Nullable
        private final String title;

        @Nullable
        private final String totalDiscount;

        @Nullable
        private final String totalPaymentDue;

        @Nullable
        public final String getCardFormat() {
            return this.cardFormat;
        }

        @Nullable
        public final String getGift() {
            return this.gift;
        }

        @Nullable
        public final String getItemCount() {
            return this.itemCount;
        }

        @Nullable
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        public final String getPlacedOn() {
            return this.placedOn;
        }

        @Nullable
        public final String getPrices() {
            return this.prices;
        }

        @Nullable
        public final String getReward() {
            return this.reward;
        }

        @Nullable
        public final String getSubTotal() {
            return this.subTotal;
        }

        @Nullable
        public final String getTax() {
            return this.tax;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTotalDiscount() {
            return this.totalDiscount;
        }

        @Nullable
        public final String getTotalPaymentDue() {
            return this.totalPaymentDue;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationScreenCopy;", "", "<init>", "()V", "headerDisclaimer", "", "getHeaderDisclaimer", "()Ljava/lang/String;", "title", "getTitle", "orderDetailTitle", "getOrderDetailTitle", "imDoneButton", "getImDoneButton", "header", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationHeaderCopy;", "getHeader", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationHeaderCopy;", "description", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationDescriptionCopy;", "getDescription", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationDescriptionCopy;", "payment", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationPaymentCopy;", "getPayment", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationPaymentCopy;", "errorBanner", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationErrorBannerCopy;", "getErrorBanner", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationErrorBannerCopy;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConfirmationScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final ConfirmationDescriptionCopy description;

        @Nullable
        private final ConfirmationErrorBannerCopy errorBanner;

        @Nullable
        private final ConfirmationHeaderCopy header;

        @Nullable
        private final String headerDisclaimer;

        @Nullable
        private final String imDoneButton;

        @Nullable
        private final String orderDetailTitle;

        @Nullable
        private final ConfirmationPaymentCopy payment;

        @Nullable
        private final String title;

        @Nullable
        public final ConfirmationDescriptionCopy getDescription() {
            return this.description;
        }

        @Nullable
        public final ConfirmationErrorBannerCopy getErrorBanner() {
            return this.errorBanner;
        }

        @Nullable
        public final ConfirmationHeaderCopy getHeader() {
            return this.header;
        }

        @Nullable
        public final String getHeaderDisclaimer() {
            return this.headerDisclaimer;
        }

        @Nullable
        public final String getImDoneButton() {
            return this.imDoneButton;
        }

        @Nullable
        public final String getOrderDetailTitle() {
            return this.orderDetailTitle;
        }

        @Nullable
        public final ConfirmationPaymentCopy getPayment() {
            return this.payment;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$DisneyVisaDisclaimer;", "", "<init>", "()V", "checkoutVisaNoSelectedDiscountReminder", "", "getCheckoutVisaNoSelectedDiscountReminder", "()Ljava/lang/String;", "checkoutVisaUnSelectedDiscountRemovalReminder", "getCheckoutVisaUnSelectedDiscountRemovalReminder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DisneyVisaDisclaimer {
        public static final int $stable = 0;

        @Nullable
        private final String checkoutVisaNoSelectedDiscountReminder;

        @Nullable
        private final String checkoutVisaUnSelectedDiscountRemovalReminder;

        @Nullable
        public final String getCheckoutVisaNoSelectedDiscountReminder() {
            return this.checkoutVisaNoSelectedDiscountReminder;
        }

        @Nullable
        public final String getCheckoutVisaUnSelectedDiscountRemovalReminder() {
            return this.checkoutVisaUnSelectedDiscountRemovalReminder;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationServicesNotInRangeCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "defaultStore", "getDefaultStore", "cta", "getCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LocationServicesNotInRangeCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String defaultStore;

        @Nullable
        private final String detail;

        @Nullable
        private final String title;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getDefaultStore() {
            return this.defaultStore;
        }

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationServicesOffCopy;", "", "<init>", "()V", "navigationTitle", "", "getNavigationTitle", "()Ljava/lang/String;", "title", "getTitle", "detail", "getDetail", "cta", "getCta", "settingsCta", "getSettingsCta", "cancelCta", "getCancelCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LocationServicesOffCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cancelCta;

        @Nullable
        private final String cta;

        @Nullable
        private final String detail;

        @Nullable
        private final String navigationTitle;

        @Nullable
        private final String settingsCta;

        @Nullable
        private final String title;

        @Nullable
        public final String getCancelCta() {
            return this.cancelCta;
        }

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getNavigationTitle() {
            return this.navigationTitle;
        }

        @Nullable
        public final String getSettingsCta() {
            return this.settingsCta;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationValidatorCopy;", "", "<init>", "()V", "locationServicesOff", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationServicesOffCopy;", "getLocationServicesOff", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationServicesOffCopy;", "preciseLocationOff", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PreciseLocationOffCopy;", "getPreciseLocationOff", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PreciseLocationOffCopy;", "locationServicesNotInRange", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationServicesNotInRangeCopy;", "getLocationServicesNotInRange", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationServicesNotInRangeCopy;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LocationValidatorCopy {
        public static final int $stable = 0;

        @Nullable
        private final LocationServicesNotInRangeCopy locationServicesNotInRange;

        @Nullable
        private final LocationServicesOffCopy locationServicesOff;

        @Nullable
        private final PreciseLocationOffCopy preciseLocationOff;

        @Nullable
        public final LocationServicesNotInRangeCopy getLocationServicesNotInRange() {
            return this.locationServicesNotInRange;
        }

        @Nullable
        public final LocationServicesOffCopy getLocationServicesOff() {
            return this.locationServicesOff;
        }

        @Nullable
        public final PreciseLocationOffCopy getPreciseLocationOff() {
            return this.preciseLocationOff;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ManualEntryScreenCopy;", "", "<init>", "()V", "mainTitle", "", "getMainTitle", "()Ljava/lang/String;", "mainText", "getMainText", "textFieldPlaceholder", "getTextFieldPlaceholder", "barcodeLength", "getBarcodeLength", "scanBarcodeCTA", "getScanBarcodeCTA", "submitCTA", "getSubmitCTA", "loaderText", "getLoaderText", "invalidBarcodeText", "getInvalidBarcodeText", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ManualEntryScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String barcodeLength;

        @Nullable
        private final String invalidBarcodeText;

        @Nullable
        private final String loaderText;

        @Nullable
        private final String mainText;

        @Nullable
        private final String mainTitle;

        @Nullable
        private final String scanBarcodeCTA;

        @Nullable
        private final String submitCTA;

        @Nullable
        private final String textFieldPlaceholder;

        @Nullable
        public final String getBarcodeLength() {
            return this.barcodeLength;
        }

        @Nullable
        public final String getInvalidBarcodeText() {
            return this.invalidBarcodeText;
        }

        @Nullable
        public final String getLoaderText() {
            return this.loaderText;
        }

        @Nullable
        public final String getMainText() {
            return this.mainText;
        }

        @Nullable
        public final String getMainTitle() {
            return this.mainTitle;
        }

        @Nullable
        public final String getScanBarcodeCTA() {
            return this.scanBarcodeCTA;
        }

        @Nullable
        public final String getSubmitCTA() {
            return this.submitCTA;
        }

        @Nullable
        public final String getTextFieldPlaceholder() {
            return this.textFieldPlaceholder;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$OrderSummaryScreenCopy;", "", "<init>", "()V", "disneyVisaDisclaimers", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$DisneyVisaDisclaimer;", "getDisneyVisaDisclaimers", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$DisneyVisaDisclaimer;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class OrderSummaryScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final DisneyVisaDisclaimer disneyVisaDisclaimers;

        @Nullable
        public final DisneyVisaDisclaimer getDisneyVisaDisclaimers() {
            return this.disneyVisaDisclaimers;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PreciseLocationOffCopy;", "", "<init>", "()V", "navigationTitle", "", "getNavigationTitle", "()Ljava/lang/String;", "title", "getTitle", "detail", "getDetail", "cta", "getCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PreciseLocationOffCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String detail;

        @Nullable
        private final String navigationTitle;

        @Nullable
        private final String title;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getNavigationTitle() {
            return this.navigationTitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005 !\"#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy;", "", "<init>", "()V", "errorBanner", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$ErrorBanner;", "getErrorBanner", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$ErrorBanner;", "featureDisabled", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$FeatureDisabled;", "getFeatureDisabled", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$FeatureDisabled;", "interstital", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$Interstital;", "getInterstital", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$Interstital;", "scanner", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerScreenCopy;", "getScanner", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerScreenCopy;", "manualEntry", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ManualEntryScreenCopy;", "getManualEntry", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ManualEntryScreenCopy;", "priceCheckItemErrors", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$PriceCheckItemErrors;", "getPriceCheckItemErrors", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$PriceCheckItemErrors;", "toast", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$PriceCheckToast;", "getToast", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$PriceCheckToast;", "ErrorBanner", "FeatureDisabled", "Interstital", "PriceCheckItemErrors", "PriceCheckToast", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PriceCheckerScreensCopy {
        public static final int $stable = 0;

        @Nullable
        private final ErrorBanner errorBanner;

        @Nullable
        private final FeatureDisabled featureDisabled;

        @Nullable
        private final Interstital interstital;

        @Nullable
        private final ManualEntryScreenCopy manualEntry;

        @Nullable
        private final PriceCheckItemErrors priceCheckItemErrors;

        @Nullable
        private final ScannerScreenCopy scanner;

        @Nullable
        private final PriceCheckToast toast;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$ErrorBanner;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorBanner {
            public static final int $stable = 0;

            @Nullable
            private final String detail;

            @Nullable
            private final String title;

            @Nullable
            public final String getDetail() {
                return this.detail;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$FeatureDisabled;", "", "<init>", "()V", "mainTitle", "", "getMainTitle", "()Ljava/lang/String;", "title", "getTitle", "detail", "getDetail", "cta", "getCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class FeatureDisabled {
            public static final int $stable = 0;

            @Nullable
            private final String cta;

            @Nullable
            private final String detail;

            @Nullable
            private final String mainTitle;

            @Nullable
            private final String title;

            @Nullable
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            public final String getDetail() {
                return this.detail;
            }

            @Nullable
            public final String getMainTitle() {
                return this.mainTitle;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$Interstital;", "", "<init>", "()V", "mainTitle", "", "getMainTitle", "()Ljava/lang/String;", "loaderText", "getLoaderText", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Interstital {
            public static final int $stable = 0;

            @Nullable
            private final String loaderText;

            @Nullable
            private final String mainTitle;

            @Nullable
            public final String getLoaderText() {
                return this.loaderText;
            }

            @Nullable
            public final String getMainTitle() {
                return this.mainTitle;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$PriceCheckItemErrors;", "", "<init>", "()V", "barcodeNotFound", "", "getBarcodeNotFound", "()Ljava/lang/String;", "connectivity", "getConnectivity", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class PriceCheckItemErrors {
            public static final int $stable = 0;

            @Nullable
            private final String barcodeNotFound;

            @Nullable
            private final String connectivity;

            @Nullable
            public final String getBarcodeNotFound() {
                return this.barcodeNotFound;
            }

            @Nullable
            public final String getConnectivity() {
                return this.connectivity;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy$PriceCheckToast;", "", "<init>", "()V", "detailText", "", "getDetailText", "()Ljava/lang/String;", "cta", "getCta", "icon", "getIcon", "disclaimerText", "getDisclaimerText", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class PriceCheckToast {
            public static final int $stable = 0;

            @Nullable
            private final String cta;

            @Nullable
            private final String detailText;

            @Nullable
            private final String disclaimerText;

            @Nullable
            private final String icon;

            @Nullable
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            public final String getDetailText() {
                return this.detailText;
            }

            @Nullable
            public final String getDisclaimerText() {
                return this.disclaimerText;
            }

            @Nullable
            public final String getIcon() {
                return this.icon;
            }
        }

        @Nullable
        public final ErrorBanner getErrorBanner() {
            return this.errorBanner;
        }

        @Nullable
        public final FeatureDisabled getFeatureDisabled() {
            return this.featureDisabled;
        }

        @Nullable
        public final Interstital getInterstital() {
            return this.interstital;
        }

        @Nullable
        public final ManualEntryScreenCopy getManualEntry() {
            return this.manualEntry;
        }

        @Nullable
        public final PriceCheckItemErrors getPriceCheckItemErrors() {
            return this.priceCheckItemErrors;
        }

        @Nullable
        public final ScannerScreenCopy getScanner() {
            return this.scanner;
        }

        @Nullable
        public final PriceCheckToast getToast() {
            return this.toast;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistory;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "footerMessage", "getFooterMessage", "viewDetailsCta", "getViewDetailsCta", "empty", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistoryEmpty;", "getEmpty", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistoryEmpty;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PurchaseHistory {
        public static final int $stable = 0;

        @Nullable
        private final PurchaseHistoryEmpty empty;

        @Nullable
        private final String footerMessage;

        @Nullable
        private final String header;

        @Nullable
        private final String viewDetailsCta;

        @Nullable
        public final PurchaseHistoryEmpty getEmpty() {
            return this.empty;
        }

        @Nullable
        public final String getFooterMessage() {
            return this.footerMessage;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getViewDetailsCta() {
            return this.viewDetailsCta;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistoryEmpty;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PurchaseHistoryEmpty {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final String title;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors;", "", "<init>", "()V", "flash", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors$FlashScannerError;", "getFlash", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors$FlashScannerError;", "scanner", "getScanner", "cameraDisabled", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors$CameraDisabled;", "getCameraDisabled", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors$CameraDisabled;", "FlashScannerError", "CameraDisabled", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ScannerErrors {
        public static final int $stable = 0;

        @Nullable
        private final CameraDisabled cameraDisabled;

        @Nullable
        private final FlashScannerError flash;

        @Nullable
        private final FlashScannerError scanner;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors$CameraDisabled;", "", "<init>", "()V", "alertTitle", "", "getAlertTitle", "()Ljava/lang/String;", "alertDetail", "getAlertDetail", "alertDismissCTA", "getAlertDismissCTA", "alertSettingsCTA", "getAlertSettingsCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CameraDisabled {
            public static final int $stable = 0;

            @Nullable
            private final String alertDetail;

            @Nullable
            private final String alertDismissCTA;

            @Nullable
            private final String alertSettingsCTA;

            @Nullable
            private final String alertTitle;

            @Nullable
            public final String getAlertDetail() {
                return this.alertDetail;
            }

            @Nullable
            public final String getAlertDismissCTA() {
                return this.alertDismissCTA;
            }

            @Nullable
            public final String getAlertSettingsCTA() {
                return this.alertSettingsCTA;
            }

            @Nullable
            public final String getAlertTitle() {
                return this.alertTitle;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors$FlashScannerError;", "", "<init>", "()V", "bannerTitle", "", "getBannerTitle", "()Ljava/lang/String;", "bannerDetail", "getBannerDetail", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class FlashScannerError {
            public static final int $stable = 0;

            @Nullable
            private final String bannerDetail;

            @Nullable
            private final String bannerTitle;

            @Nullable
            public final String getBannerDetail() {
                return this.bannerDetail;
            }

            @Nullable
            public final String getBannerTitle() {
                return this.bannerTitle;
            }
        }

        @Nullable
        public final CameraDisabled getCameraDisabled() {
            return this.cameraDisabled;
        }

        @Nullable
        public final FlashScannerError getFlash() {
            return this.flash;
        }

        @Nullable
        public final FlashScannerError getScanner() {
            return this.scanner;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerScreenCopy;", "", "<init>", "()V", "mainTitle", "", "getMainTitle", "()Ljava/lang/String;", "loaderText", "getLoaderText", "enterBarcodeCTA", "getEnterBarcodeCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ScannerScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String enterBarcodeCTA;

        @Nullable
        private final String loaderText;

        @Nullable
        private final String mainTitle;

        @Nullable
        public final String getEnterBarcodeCTA() {
            return this.enterBarcodeCTA;
        }

        @Nullable
        public final String getLoaderText() {
            return this.loaderText;
        }

        @Nullable
        public final String getMainTitle() {
            return this.mainTitle;
        }
    }

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$Screens;", "", "<init>", "()V", "orderSummary", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$OrderSummaryScreenCopy;", "getOrderSummary", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$OrderSummaryScreenCopy;", "addItem", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy;", "getAddItem", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy;", "priceChecker", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy;", "getPriceChecker", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy;", "scannerErrors", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors;", "getScannerErrors", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors;", "tutorial", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$TutorialScreenCopy;", "getTutorial", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$TutorialScreenCopy;", "confirmation", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationScreenCopy;", "getConfirmation", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationScreenCopy;", "bag", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy;", "getBag", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy;", "purchaseHistory", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistory;", "getPurchaseHistory", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistory;", "storeSelection", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelection;", "getStoreSelection", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelection;", "checkout", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy;", "getCheckout", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy;", "locationValidator", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationValidatorCopy;", "getLocationValidator", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationValidatorCopy;", "storeListUpLift", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftCopy;", "getStoreListUpLift", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftCopy;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Screens {
        public static final int $stable = 8;

        @Nullable
        private final AddItemScreensCopy addItem;

        @Nullable
        private final BagScreenCopy bag;

        @Nullable
        private final CheckoutScreenCopy checkout;

        @Nullable
        private final ConfirmationScreenCopy confirmation;

        @Nullable
        private final LocationValidatorCopy locationValidator;

        @Nullable
        private final OrderSummaryScreenCopy orderSummary;

        @Nullable
        private final PriceCheckerScreensCopy priceChecker;

        @Nullable
        private final PurchaseHistory purchaseHistory;

        @Nullable
        private final ScannerErrors scannerErrors;

        @Nullable
        private final StoreListUpLiftCopy storeListUpLift;

        @Nullable
        private final StoreSelection storeSelection;

        @Nullable
        private final TutorialScreenCopy tutorial;

        @Nullable
        public final AddItemScreensCopy getAddItem() {
            return this.addItem;
        }

        @Nullable
        public final BagScreenCopy getBag() {
            return this.bag;
        }

        @Nullable
        public final CheckoutScreenCopy getCheckout() {
            return this.checkout;
        }

        @Nullable
        public final ConfirmationScreenCopy getConfirmation() {
            return this.confirmation;
        }

        @Nullable
        public final LocationValidatorCopy getLocationValidator() {
            return this.locationValidator;
        }

        @Nullable
        public final OrderSummaryScreenCopy getOrderSummary() {
            return this.orderSummary;
        }

        @Nullable
        public final PriceCheckerScreensCopy getPriceChecker() {
            return this.priceChecker;
        }

        @Nullable
        public final PurchaseHistory getPurchaseHistory() {
            return this.purchaseHistory;
        }

        @Nullable
        public final ScannerErrors getScannerErrors() {
            return this.scannerErrors;
        }

        @Nullable
        public final StoreListUpLiftCopy getStoreListUpLift() {
            return this.storeListUpLift;
        }

        @Nullable
        public final StoreSelection getStoreSelection() {
            return this.storeSelection;
        }

        @Nullable
        public final TutorialScreenCopy getTutorial() {
            return this.tutorial;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUnderAge;", "", "<init>", "()V", "message", "", "getMessage", "()Ljava/lang/String;", "title", "getTitle", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUnderAge {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final String title;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "closeIcon", "getCloseIcon", "youAreHereTitle", "getYouAreHereTitle", "storeCard", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftStoreCard;", "getStoreCard", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftStoreCard;", "participantStores", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftParticipantStores;", "getParticipantStores", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftParticipantStores;", "expandCollapseLocations", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftExpandCollapseLocations;", "getExpandCollapseLocations", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftExpandCollapseLocations;", "needHelp", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftNeedHelp;", "getNeedHelp", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftNeedHelp;", "savedItemsDialog", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftSavedItemsDialog;", "getSavedItemsDialog", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftSavedItemsDialog;", "error", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftError;", "getError", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftError;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftCopy {
        public static final int $stable = 8;

        @Nullable
        private final String closeIcon;

        @Nullable
        private final StoreListUpLiftError error;

        @Nullable
        private final StoreListUpLiftExpandCollapseLocations expandCollapseLocations;

        @Nullable
        private final StoreListUpLiftNeedHelp needHelp;

        @Nullable
        private final StoreListUpLiftParticipantStores participantStores;

        @Nullable
        private final StoreListUpLiftSavedItemsDialog savedItemsDialog;

        @Nullable
        private final StoreListUpLiftStoreCard storeCard;

        @Nullable
        private final String title;

        @Nullable
        private final String youAreHereTitle;

        @Nullable
        public final String getCloseIcon() {
            return this.closeIcon;
        }

        @Nullable
        public final StoreListUpLiftError getError() {
            return this.error;
        }

        @Nullable
        public final StoreListUpLiftExpandCollapseLocations getExpandCollapseLocations() {
            return this.expandCollapseLocations;
        }

        @Nullable
        public final StoreListUpLiftNeedHelp getNeedHelp() {
            return this.needHelp;
        }

        @Nullable
        public final StoreListUpLiftParticipantStores getParticipantStores() {
            return this.participantStores;
        }

        @Nullable
        public final StoreListUpLiftSavedItemsDialog getSavedItemsDialog() {
            return this.savedItemsDialog;
        }

        @Nullable
        public final StoreListUpLiftStoreCard getStoreCard() {
            return this.storeCard;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getYouAreHereTitle() {
            return this.youAreHereTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftError;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "cta", "getCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftError {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String message;

        @Nullable
        private final String title;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftExpandCollapseItem;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "icon", "getIcon", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftExpandCollapseItem {
        public static final int $stable = 0;

        @Nullable
        private final String icon;

        @Nullable
        private final String title;

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftExpandCollapseLocations;", "", "<init>", "()V", "expand", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftExpandCollapseItem;", "getExpand", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftExpandCollapseItem;", "collapse", "getCollapse", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftExpandCollapseLocations {
        public static final int $stable = 0;

        @Nullable
        private final StoreListUpLiftExpandCollapseItem collapse;

        @Nullable
        private final StoreListUpLiftExpandCollapseItem expand;

        @Nullable
        public final StoreListUpLiftExpandCollapseItem getCollapse() {
            return this.collapse;
        }

        @Nullable
        public final StoreListUpLiftExpandCollapseItem getExpand() {
            return this.expand;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftNeedHelp;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "items", "", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftNeedHelpItem;", "getItems", "()Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftNeedHelp {
        public static final int $stable = 8;

        @Nullable
        private final List<StoreListUpLiftNeedHelpItem> items;

        @Nullable
        private final String title;

        @Nullable
        public final List<StoreListUpLiftNeedHelpItem> getItems() {
            return this.items;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftNeedHelpItem;", "", "<init>", "()V", "label", "", "getLabel", "()Ljava/lang/String;", "icon", "getIcon", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftNeedHelpItem {
        public static final int $stable = 0;

        @Nullable
        private final String icon;

        @Nullable
        private final String label;

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getLabel() {
            return this.label;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftParticipantStores;", "", "<init>", "()V", "titleParticipant", "", "getTitleParticipant", "()Ljava/lang/String;", "titleOtherParticipant", "getTitleOtherParticipant", "description", "getDescription", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftParticipantStores {
        public static final int $stable = 0;

        @Nullable
        private final String description;

        @Nullable
        private final String titleOtherParticipant;

        @Nullable
        private final String titleParticipant;

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getTitleOtherParticipant() {
            return this.titleOtherParticipant;
        }

        @Nullable
        public final String getTitleParticipant() {
            return this.titleParticipant;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftSavedItemsDialog;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "noCTA", "getNoCTA", "yesCTA", "getYesCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftSavedItemsDialog {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final String noCTA;

        @Nullable
        private final String title;

        @Nullable
        private final String yesCTA;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getNoCTA() {
            return this.noCTA;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getYesCTA() {
            return this.yesCTA;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftStoreCard;", "", "<init>", "()V", "availableHoursLine", "", "getAvailableHoursLine", "()Ljava/lang/String;", "startScanningCTA", "getStartScanningCTA", "availableHoursTypes", "", "getAvailableHoursTypes", "()Ljava/util/Map;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreListUpLiftStoreCard {
        public static final int $stable = 8;

        @Nullable
        private final String availableHoursLine;

        @Nullable
        private final Map<String, String> availableHoursTypes;

        @Nullable
        private final String startScanningCTA;

        @Nullable
        public final String getAvailableHoursLine() {
            return this.availableHoursLine;
        }

        @Nullable
        public final Map<String, String> getAvailableHoursTypes() {
            return this.availableHoursTypes;
        }

        @Nullable
        public final String getStartScanningCTA() {
            return this.startScanningCTA;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelection;", "", "<init>", "()V", "groups", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelectionGroups;", "getGroups", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelectionGroups;", "secondaryText", "", "getSecondaryText", "()Ljava/lang/String;", "title", "getTitle", "underage", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUnderAge;", "getUnderage", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUnderAge;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreSelection {
        public static final int $stable = 0;

        @Nullable
        private final StoreSelectionGroups groups;

        @Nullable
        private final String secondaryText;

        @Nullable
        private final String title;

        @Nullable
        private final StoreListUnderAge underage;

        @Nullable
        public final StoreSelectionGroups getGroups() {
            return this.groups;
        }

        @Nullable
        public final String getSecondaryText() {
            return this.secondaryText;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final StoreListUnderAge getUnderage() {
            return this.underage;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelectionGroups;", "", "<init>", "()V", "storesNearMe", "", "getStoresNearMe", "()Ljava/lang/String;", "unavailable", "getUnavailable", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreSelectionGroups {
        public static final int $stable = 0;

        @Nullable
        private final String storesNearMe;

        @Nullable
        private final String unavailable;

        @Nullable
        public final String getStoresNearMe() {
            return this.storesNearMe;
        }

        @Nullable
        public final String getUnavailable() {
            return this.unavailable;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$TutorialScreenCopy;", "", "<init>", "()V", "pages", "", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$TutorialSteps;", "getPages", "()Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class TutorialScreenCopy {
        public static final int $stable = 8;

        @Nullable
        private final List<TutorialSteps> pages;

        @Nullable
        public final List<TutorialSteps> getPages() {
            return this.pages;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$TutorialSteps;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "primaryCTA", "getPrimaryCTA", "secondaryCTA", "getSecondaryCTA", "primaryCTAAccessibilityLabel", "getPrimaryCTAAccessibilityLabel", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class TutorialSteps {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final String primaryCTA;

        @Nullable
        private final String primaryCTAAccessibilityLabel;

        @Nullable
        private final String secondaryCTA;

        @Nullable
        private final String title;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getPrimaryCTA() {
            return this.primaryCTA;
        }

        @Nullable
        public final String getPrimaryCTAAccessibilityLabel() {
            return this.primaryCTAAccessibilityLabel;
        }

        @Nullable
        public final String getSecondaryCTA() {
            return this.secondaryCTA;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Nullable
    public final Screens getScreens() {
        return this.screens;
    }
}
