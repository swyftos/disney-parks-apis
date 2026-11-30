package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.graphics.Bitmap;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\r\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\r\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001e\u001a\u00020\r\u0012\b\b\u0002\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010E\u001a\u00020\rHÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\t\u0010G\u001a\u00020\u0010HÆ\u0003J\t\u0010H\u001a\u00020\u0012HÆ\u0003J\t\u0010I\u001a\u00020\u0014HÆ\u0003J\t\u0010J\u001a\u00020\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0019HÆ\u0003J\t\u0010N\u001a\u00020\rHÆ\u0003J\t\u0010O\u001a\u00020\rHÆ\u0003J\t\u0010P\u001a\u00020\rHÆ\u0003J\t\u0010Q\u001a\u00020\u0010HÆ\u0003J\t\u0010R\u001a\u00020\rHÆ\u0003J\t\u0010S\u001a\u00020\rHÆ\u0003Jí\u0001\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u001f\u001a\u00020\rHÆ\u0001J\u0013\u0010U\u001a\u00020\r2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\u0010HÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010,R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001a\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010,R\u0011\u0010\u001b\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010,R\u0011\u0010\u001c\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u0011\u0010\u001d\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010\u001e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0011\u0010\u001f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b=\u0010,¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "instruction", "orderVnId", "locationId", "materialState", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/GetPickupMaterialState;", "qrPayload", "qrBitmap", "Landroid/graphics/Bitmap;", "isLoading", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loadFailed", "refreshIntervalSeconds", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "barcodeWidthRatio", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "panelStyle", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/FoodPodInlinePanelStyle;", "isRefreshCycle", "inlineErrorTitle", "inlineErrorBody", "denySurface", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DenySurface;", "showGenerateButton", "showChangeArrivalWindowButton", "showCancelButton", WasabiAnalyticsHelper.KEY_ORDER_STATE, "arrivalWindowActive", "orderCancellable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/GetPickupMaterialState;Ljava/lang/String;Landroid/graphics/Bitmap;ZZIDLcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/FoodPodInlinePanelStyle;ZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DenySurface;ZZZIZZ)V", "getHeaderTitle", "()Ljava/lang/String;", "getInstruction", "getOrderVnId", "getLocationId", "getMaterialState", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/GetPickupMaterialState;", "getQrPayload", "getQrBitmap", "()Landroid/graphics/Bitmap;", "()Z", "getLoadFailed", "getRefreshIntervalSeconds", "()I", "getBarcodeWidthRatio", "()D", "getPanelStyle", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/FoodPodInlinePanelStyle;", "getInlineErrorTitle", "getInlineErrorBody", "getDenySurface", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DenySurface;", "getShowGenerateButton", "getShowChangeArrivalWindowButton", "getShowCancelButton", "getOrderState", "getArrivalWindowActive", "getOrderCancellable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VendedOrderDetailsUiState {
    public static final int $stable = 8;
    private final boolean arrivalWindowActive;
    private final double barcodeWidthRatio;

    @NotNull
    private final DenySurface denySurface;

    @NotNull
    private final String headerTitle;

    @Nullable
    private final String inlineErrorBody;

    @Nullable
    private final String inlineErrorTitle;

    @NotNull
    private final String instruction;
    private final boolean isLoading;
    private final boolean isRefreshCycle;
    private final boolean loadFailed;

    @NotNull
    private final String locationId;

    @NotNull
    private final GetPickupMaterialState materialState;
    private final boolean orderCancellable;
    private final int orderState;

    @NotNull
    private final String orderVnId;

    @NotNull
    private final FoodPodInlinePanelStyle panelStyle;

    @Nullable
    private final Bitmap qrBitmap;

    @Nullable
    private final String qrPayload;
    private final int refreshIntervalSeconds;
    private final boolean showCancelButton;
    private final boolean showChangeArrivalWindowButton;
    private final boolean showGenerateButton;

    public VendedOrderDetailsUiState() {
        this(null, null, null, null, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194303, null);
    }

    public static /* synthetic */ VendedOrderDetailsUiState copy$default(VendedOrderDetailsUiState vendedOrderDetailsUiState, String str, String str2, String str3, String str4, GetPickupMaterialState getPickupMaterialState, String str5, Bitmap bitmap, boolean z, boolean z2, int i, double d, FoodPodInlinePanelStyle foodPodInlinePanelStyle, boolean z3, String str6, String str7, DenySurface denySurface, boolean z4, boolean z5, boolean z6, int i2, boolean z7, boolean z8, int i3, Object obj) {
        boolean z9;
        boolean z10;
        String str8 = (i3 & 1) != 0 ? vendedOrderDetailsUiState.headerTitle : str;
        String str9 = (i3 & 2) != 0 ? vendedOrderDetailsUiState.instruction : str2;
        String str10 = (i3 & 4) != 0 ? vendedOrderDetailsUiState.orderVnId : str3;
        String str11 = (i3 & 8) != 0 ? vendedOrderDetailsUiState.locationId : str4;
        GetPickupMaterialState getPickupMaterialState2 = (i3 & 16) != 0 ? vendedOrderDetailsUiState.materialState : getPickupMaterialState;
        String str12 = (i3 & 32) != 0 ? vendedOrderDetailsUiState.qrPayload : str5;
        Bitmap bitmap2 = (i3 & 64) != 0 ? vendedOrderDetailsUiState.qrBitmap : bitmap;
        boolean z11 = (i3 & 128) != 0 ? vendedOrderDetailsUiState.isLoading : z;
        boolean z12 = (i3 & 256) != 0 ? vendedOrderDetailsUiState.loadFailed : z2;
        int i4 = (i3 & 512) != 0 ? vendedOrderDetailsUiState.refreshIntervalSeconds : i;
        double d2 = (i3 & 1024) != 0 ? vendedOrderDetailsUiState.barcodeWidthRatio : d;
        FoodPodInlinePanelStyle foodPodInlinePanelStyle2 = (i3 & 2048) != 0 ? vendedOrderDetailsUiState.panelStyle : foodPodInlinePanelStyle;
        boolean z13 = (i3 & 4096) != 0 ? vendedOrderDetailsUiState.isRefreshCycle : z3;
        String str13 = str8;
        String str14 = (i3 & 8192) != 0 ? vendedOrderDetailsUiState.inlineErrorTitle : str6;
        String str15 = (i3 & 16384) != 0 ? vendedOrderDetailsUiState.inlineErrorBody : str7;
        DenySurface denySurface2 = (i3 & 32768) != 0 ? vendedOrderDetailsUiState.denySurface : denySurface;
        boolean z14 = (i3 & 65536) != 0 ? vendedOrderDetailsUiState.showGenerateButton : z4;
        boolean z15 = (i3 & 131072) != 0 ? vendedOrderDetailsUiState.showChangeArrivalWindowButton : z5;
        boolean z16 = (i3 & 262144) != 0 ? vendedOrderDetailsUiState.showCancelButton : z6;
        int i5 = (i3 & 524288) != 0 ? vendedOrderDetailsUiState.orderState : i2;
        boolean z17 = (i3 & 1048576) != 0 ? vendedOrderDetailsUiState.arrivalWindowActive : z7;
        if ((i3 & 2097152) != 0) {
            z10 = z17;
            z9 = vendedOrderDetailsUiState.orderCancellable;
        } else {
            z9 = z8;
            z10 = z17;
        }
        return vendedOrderDetailsUiState.copy(str13, str9, str10, str11, getPickupMaterialState2, str12, bitmap2, z11, z12, i4, d2, foodPodInlinePanelStyle2, z13, str14, str15, denySurface2, z14, z15, z16, i5, z10, z9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getBarcodeWidthRatio() {
        return this.barcodeWidthRatio;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final FoodPodInlinePanelStyle getPanelStyle() {
        return this.panelStyle;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsRefreshCycle() {
        return this.isRefreshCycle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getInlineErrorTitle() {
        return this.inlineErrorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getInlineErrorBody() {
        return this.inlineErrorBody;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final DenySurface getDenySurface() {
        return this.denySurface;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShowGenerateButton() {
        return this.showGenerateButton;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowChangeArrivalWindowButton() {
        return this.showChangeArrivalWindowButton;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getShowCancelButton() {
        return this.showCancelButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstruction() {
        return this.instruction;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getOrderState() {
        return this.orderState;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getArrivalWindowActive() {
        return this.arrivalWindowActive;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getOrderCancellable() {
        return this.orderCancellable;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderVnId() {
        return this.orderVnId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GetPickupMaterialState getMaterialState() {
        return this.materialState;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQrPayload() {
        return this.qrPayload;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Bitmap getQrBitmap() {
        return this.qrBitmap;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getLoadFailed() {
        return this.loadFailed;
    }

    @NotNull
    public final VendedOrderDetailsUiState copy(@NotNull String headerTitle, @NotNull String instruction, @NotNull String orderVnId, @NotNull String locationId, @NotNull GetPickupMaterialState materialState, @Nullable String qrPayload, @Nullable Bitmap qrBitmap, boolean isLoading, boolean loadFailed, int refreshIntervalSeconds, double barcodeWidthRatio, @NotNull FoodPodInlinePanelStyle panelStyle, boolean isRefreshCycle, @Nullable String inlineErrorTitle, @Nullable String inlineErrorBody, @NotNull DenySurface denySurface, boolean showGenerateButton, boolean showChangeArrivalWindowButton, boolean showCancelButton, int orderState, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(materialState, "materialState");
        Intrinsics.checkNotNullParameter(panelStyle, "panelStyle");
        Intrinsics.checkNotNullParameter(denySurface, "denySurface");
        return new VendedOrderDetailsUiState(headerTitle, instruction, orderVnId, locationId, materialState, qrPayload, qrBitmap, isLoading, loadFailed, refreshIntervalSeconds, barcodeWidthRatio, panelStyle, isRefreshCycle, inlineErrorTitle, inlineErrorBody, denySurface, showGenerateButton, showChangeArrivalWindowButton, showCancelButton, orderState, arrivalWindowActive, orderCancellable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendedOrderDetailsUiState)) {
            return false;
        }
        VendedOrderDetailsUiState vendedOrderDetailsUiState = (VendedOrderDetailsUiState) other;
        return Intrinsics.areEqual(this.headerTitle, vendedOrderDetailsUiState.headerTitle) && Intrinsics.areEqual(this.instruction, vendedOrderDetailsUiState.instruction) && Intrinsics.areEqual(this.orderVnId, vendedOrderDetailsUiState.orderVnId) && Intrinsics.areEqual(this.locationId, vendedOrderDetailsUiState.locationId) && Intrinsics.areEqual(this.materialState, vendedOrderDetailsUiState.materialState) && Intrinsics.areEqual(this.qrPayload, vendedOrderDetailsUiState.qrPayload) && Intrinsics.areEqual(this.qrBitmap, vendedOrderDetailsUiState.qrBitmap) && this.isLoading == vendedOrderDetailsUiState.isLoading && this.loadFailed == vendedOrderDetailsUiState.loadFailed && this.refreshIntervalSeconds == vendedOrderDetailsUiState.refreshIntervalSeconds && Double.compare(this.barcodeWidthRatio, vendedOrderDetailsUiState.barcodeWidthRatio) == 0 && this.panelStyle == vendedOrderDetailsUiState.panelStyle && this.isRefreshCycle == vendedOrderDetailsUiState.isRefreshCycle && Intrinsics.areEqual(this.inlineErrorTitle, vendedOrderDetailsUiState.inlineErrorTitle) && Intrinsics.areEqual(this.inlineErrorBody, vendedOrderDetailsUiState.inlineErrorBody) && this.denySurface == vendedOrderDetailsUiState.denySurface && this.showGenerateButton == vendedOrderDetailsUiState.showGenerateButton && this.showChangeArrivalWindowButton == vendedOrderDetailsUiState.showChangeArrivalWindowButton && this.showCancelButton == vendedOrderDetailsUiState.showCancelButton && this.orderState == vendedOrderDetailsUiState.orderState && this.arrivalWindowActive == vendedOrderDetailsUiState.arrivalWindowActive && this.orderCancellable == vendedOrderDetailsUiState.orderCancellable;
    }

    public final boolean getArrivalWindowActive() {
        return this.arrivalWindowActive;
    }

    public final double getBarcodeWidthRatio() {
        return this.barcodeWidthRatio;
    }

    @NotNull
    public final DenySurface getDenySurface() {
        return this.denySurface;
    }

    @NotNull
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @Nullable
    public final String getInlineErrorBody() {
        return this.inlineErrorBody;
    }

    @Nullable
    public final String getInlineErrorTitle() {
        return this.inlineErrorTitle;
    }

    @NotNull
    public final String getInstruction() {
        return this.instruction;
    }

    public final boolean getLoadFailed() {
        return this.loadFailed;
    }

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final GetPickupMaterialState getMaterialState() {
        return this.materialState;
    }

    public final boolean getOrderCancellable() {
        return this.orderCancellable;
    }

    public final int getOrderState() {
        return this.orderState;
    }

    @NotNull
    public final String getOrderVnId() {
        return this.orderVnId;
    }

    @NotNull
    public final FoodPodInlinePanelStyle getPanelStyle() {
        return this.panelStyle;
    }

    @Nullable
    public final Bitmap getQrBitmap() {
        return this.qrBitmap;
    }

    @Nullable
    public final String getQrPayload() {
        return this.qrPayload;
    }

    public final int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    public final boolean getShowCancelButton() {
        return this.showCancelButton;
    }

    public final boolean getShowChangeArrivalWindowButton() {
        return this.showChangeArrivalWindowButton;
    }

    public final boolean getShowGenerateButton() {
        return this.showGenerateButton;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.headerTitle.hashCode() * 31) + this.instruction.hashCode()) * 31) + this.orderVnId.hashCode()) * 31) + this.locationId.hashCode()) * 31) + this.materialState.hashCode()) * 31;
        String str = this.qrPayload;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Bitmap bitmap = this.qrBitmap;
        int iHashCode3 = (((((((((((((iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.loadFailed)) * 31) + Integer.hashCode(this.refreshIntervalSeconds)) * 31) + Double.hashCode(this.barcodeWidthRatio)) * 31) + this.panelStyle.hashCode()) * 31) + Boolean.hashCode(this.isRefreshCycle)) * 31;
        String str2 = this.inlineErrorTitle;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inlineErrorBody;
        return ((((((((((((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.denySurface.hashCode()) * 31) + Boolean.hashCode(this.showGenerateButton)) * 31) + Boolean.hashCode(this.showChangeArrivalWindowButton)) * 31) + Boolean.hashCode(this.showCancelButton)) * 31) + Integer.hashCode(this.orderState)) * 31) + Boolean.hashCode(this.arrivalWindowActive)) * 31) + Boolean.hashCode(this.orderCancellable);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isRefreshCycle() {
        return this.isRefreshCycle;
    }

    @NotNull
    public String toString() {
        return "VendedOrderDetailsUiState(headerTitle=" + this.headerTitle + ", instruction=" + this.instruction + ", orderVnId=" + this.orderVnId + ", locationId=" + this.locationId + ", materialState=" + this.materialState + ", qrPayload=" + this.qrPayload + ", qrBitmap=" + this.qrBitmap + ", isLoading=" + this.isLoading + ", loadFailed=" + this.loadFailed + ", refreshIntervalSeconds=" + this.refreshIntervalSeconds + ", barcodeWidthRatio=" + this.barcodeWidthRatio + ", panelStyle=" + this.panelStyle + ", isRefreshCycle=" + this.isRefreshCycle + ", inlineErrorTitle=" + this.inlineErrorTitle + ", inlineErrorBody=" + this.inlineErrorBody + ", denySurface=" + this.denySurface + ", showGenerateButton=" + this.showGenerateButton + ", showChangeArrivalWindowButton=" + this.showChangeArrivalWindowButton + ", showCancelButton=" + this.showCancelButton + ", orderState=" + this.orderState + ", arrivalWindowActive=" + this.arrivalWindowActive + ", orderCancellable=" + this.orderCancellable + ")";
    }

    public VendedOrderDetailsUiState(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull GetPickupMaterialState getPickupMaterialState, @Nullable String str5, @Nullable Bitmap bitmap, boolean z, boolean z2, int i, double d, @NotNull FoodPodInlinePanelStyle foodPodInlinePanelStyle, boolean z3, @Nullable String str6, @Nullable String str7, @NotNull DenySurface denySurface, boolean z4, boolean z5, boolean z6, int i2, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(str, "headerTitle");
        Intrinsics.checkNotNullParameter(str2, "instruction");
        Intrinsics.checkNotNullParameter(str3, "orderVnId");
        Intrinsics.checkNotNullParameter(str4, "locationId");
        Intrinsics.checkNotNullParameter(getPickupMaterialState, "materialState");
        Intrinsics.checkNotNullParameter(foodPodInlinePanelStyle, "panelStyle");
        Intrinsics.checkNotNullParameter(denySurface, "denySurface");
        this.headerTitle = str;
        this.instruction = str2;
        this.orderVnId = str3;
        this.locationId = str4;
        this.materialState = getPickupMaterialState;
        this.qrPayload = str5;
        this.qrBitmap = bitmap;
        this.isLoading = z;
        this.loadFailed = z2;
        this.refreshIntervalSeconds = i;
        this.barcodeWidthRatio = d;
        this.panelStyle = foodPodInlinePanelStyle;
        this.isRefreshCycle = z3;
        this.inlineErrorTitle = str6;
        this.inlineErrorBody = str7;
        this.denySurface = denySurface;
        this.showGenerateButton = z4;
        this.showChangeArrivalWindowButton = z5;
        this.showCancelButton = z6;
        this.orderState = i2;
        this.arrivalWindowActive = z7;
        this.orderCancellable = z8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VendedOrderDetailsUiState(String str, String str2, String str3, String str4, GetPickupMaterialState getPickupMaterialState, String str5, Bitmap bitmap, boolean z, boolean z2, int i, double d, FoodPodInlinePanelStyle foodPodInlinePanelStyle, boolean z3, String str6, String str7, DenySurface denySurface, boolean z4, boolean z5, boolean z6, int i2, boolean z7, boolean z8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = i3 & 1;
        String str8 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this(i4 != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i3 & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i3 & 4) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, (i3 & 8) == 0 ? str4 : str8, (i3 & 16) != 0 ? GetPickupMaterialState.Idle.INSTANCE : getPickupMaterialState, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? null : bitmap, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? 0 : i, (i3 & 1024) != 0 ? 0.75d : d, (i3 & 2048) != 0 ? FoodPodInlinePanelStyle.HIDDEN : foodPodInlinePanelStyle, (i3 & 4096) != 0 ? false : z3, (i3 & 8192) != 0 ? null : str6, (i3 & 16384) != 0 ? null : str7, (i3 & 32768) != 0 ? DenySurface.NONE : denySurface, (i3 & 65536) != 0 ? false : z4, (i3 & 131072) != 0 ? false : z5, (i3 & 262144) != 0 ? false : z6, (i3 & 524288) != 0 ? -1 : i2, (i3 & 1048576) != 0 ? false : z7, (i3 & 2097152) != 0 ? false : z8);
    }
}
