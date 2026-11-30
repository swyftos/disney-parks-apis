package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0004HÆ\u0003J\t\u00102\u001a\u00020\u0004HÆ\u0003J\t\u00103\u001a\u00020\u0004HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0010HÆ\u0003J\t\u00109\u001a\u00020\u0012HÆ\u0003J\t\u0010:\u001a\u00020\u0014HÆ\u0003J\t\u0010;\u001a\u00020\u0004HÆ\u0003J\t\u0010<\u001a\u00020\u0017HÆ\u0003J«\u0001\u0010=\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010>\u001a\u00020\u00172\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020-HÖ\u0001J\t\u0010A\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010+R\u0011\u0010,\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u0006B"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemId", "itemName", "itemPrice", "itemImage", "itemModifiers", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModifierModel;", "itemComboModifiers", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemComboModifierModel;", "itemPromos", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemPromoModel;", "itemSummary", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemSummaryModel;", "swipeToRemove", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/SwipeToRemoveCopy;", "stepperConfiguration", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;", "itemPriceForAccessibility", "isComboMeal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemSummaryModel;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/SwipeToRemoveCopy;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;Ljava/lang/String;Z)V", "getUuids", "()Ljava/util/List;", "getItemId", "()Ljava/lang/String;", "getItemName", "getItemPrice", "getItemImage", "getItemModifiers", "getItemComboModifiers", "getItemPromos", "getItemSummary", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemSummaryModel;", "getSwipeToRemove", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/SwipeToRemoveCopy;", "getStepperConfiguration", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;", "getItemPriceForAccessibility", "()Z", "quantity", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getQuantity", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartItemModel {
    public static final int $stable = 8;
    private final boolean isComboMeal;

    @Nullable
    private final List<MobileOrderCartItemComboModifierModel> itemComboModifiers;

    @NotNull
    private final String itemId;

    @Nullable
    private final String itemImage;

    @Nullable
    private final List<MobileOrderCartItemModifierModel> itemModifiers;

    @NotNull
    private final String itemName;

    @NotNull
    private final String itemPrice;

    @NotNull
    private final String itemPriceForAccessibility;

    @Nullable
    private final List<MobileOrderCartItemPromoModel> itemPromos;

    @NotNull
    private final MobileOrderCartItemSummaryModel itemSummary;

    @NotNull
    private final MobileOrderCartStepperModel stepperConfiguration;

    @NotNull
    private final SwipeToRemoveCopy swipeToRemove;

    @NotNull
    private final List<String> uuids;

    public MobileOrderCartItemModel(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable List<MobileOrderCartItemModifierModel> list2, @Nullable List<MobileOrderCartItemComboModifierModel> list3, @Nullable List<MobileOrderCartItemPromoModel> list4, @NotNull MobileOrderCartItemSummaryModel mobileOrderCartItemSummaryModel, @NotNull SwipeToRemoveCopy swipeToRemoveCopy, @NotNull MobileOrderCartStepperModel mobileOrderCartStepperModel, @NotNull String str5, boolean z) {
        Intrinsics.checkNotNullParameter(list, "uuids");
        Intrinsics.checkNotNullParameter(str, "itemId");
        Intrinsics.checkNotNullParameter(str2, "itemName");
        Intrinsics.checkNotNullParameter(str3, "itemPrice");
        Intrinsics.checkNotNullParameter(mobileOrderCartItemSummaryModel, "itemSummary");
        Intrinsics.checkNotNullParameter(swipeToRemoveCopy, "swipeToRemove");
        Intrinsics.checkNotNullParameter(mobileOrderCartStepperModel, "stepperConfiguration");
        Intrinsics.checkNotNullParameter(str5, "itemPriceForAccessibility");
        this.uuids = list;
        this.itemId = str;
        this.itemName = str2;
        this.itemPrice = str3;
        this.itemImage = str4;
        this.itemModifiers = list2;
        this.itemComboModifiers = list3;
        this.itemPromos = list4;
        this.itemSummary = mobileOrderCartItemSummaryModel;
        this.swipeToRemove = swipeToRemoveCopy;
        this.stepperConfiguration = mobileOrderCartStepperModel;
        this.itemPriceForAccessibility = str5;
        this.isComboMeal = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderCartItemModel copy$default(MobileOrderCartItemModel mobileOrderCartItemModel, List list, String str, String str2, String str3, String str4, List list2, List list3, List list4, MobileOrderCartItemSummaryModel mobileOrderCartItemSummaryModel, SwipeToRemoveCopy swipeToRemoveCopy, MobileOrderCartStepperModel mobileOrderCartStepperModel, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mobileOrderCartItemModel.uuids;
        }
        return mobileOrderCartItemModel.copy(list, (i & 2) != 0 ? mobileOrderCartItemModel.itemId : str, (i & 4) != 0 ? mobileOrderCartItemModel.itemName : str2, (i & 8) != 0 ? mobileOrderCartItemModel.itemPrice : str3, (i & 16) != 0 ? mobileOrderCartItemModel.itemImage : str4, (i & 32) != 0 ? mobileOrderCartItemModel.itemModifiers : list2, (i & 64) != 0 ? mobileOrderCartItemModel.itemComboModifiers : list3, (i & 128) != 0 ? mobileOrderCartItemModel.itemPromos : list4, (i & 256) != 0 ? mobileOrderCartItemModel.itemSummary : mobileOrderCartItemSummaryModel, (i & 512) != 0 ? mobileOrderCartItemModel.swipeToRemove : swipeToRemoveCopy, (i & 1024) != 0 ? mobileOrderCartItemModel.stepperConfiguration : mobileOrderCartStepperModel, (i & 2048) != 0 ? mobileOrderCartItemModel.itemPriceForAccessibility : str5, (i & 4096) != 0 ? mobileOrderCartItemModel.isComboMeal : z);
    }

    @NotNull
    public final List<String> component1() {
        return this.uuids;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SwipeToRemoveCopy getSwipeToRemove() {
        return this.swipeToRemove;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MobileOrderCartStepperModel getStepperConfiguration() {
        return this.stepperConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getItemPriceForAccessibility() {
        return this.itemPriceForAccessibility;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsComboMeal() {
        return this.isComboMeal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemPrice() {
        return this.itemPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemImage() {
        return this.itemImage;
    }

    @Nullable
    public final List<MobileOrderCartItemModifierModel> component6() {
        return this.itemModifiers;
    }

    @Nullable
    public final List<MobileOrderCartItemComboModifierModel> component7() {
        return this.itemComboModifiers;
    }

    @Nullable
    public final List<MobileOrderCartItemPromoModel> component8() {
        return this.itemPromos;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MobileOrderCartItemSummaryModel getItemSummary() {
        return this.itemSummary;
    }

    @NotNull
    public final MobileOrderCartItemModel copy(@NotNull List<String> uuids, @NotNull String itemId, @NotNull String itemName, @NotNull String itemPrice, @Nullable String itemImage, @Nullable List<MobileOrderCartItemModifierModel> itemModifiers, @Nullable List<MobileOrderCartItemComboModifierModel> itemComboModifiers, @Nullable List<MobileOrderCartItemPromoModel> itemPromos, @NotNull MobileOrderCartItemSummaryModel itemSummary, @NotNull SwipeToRemoveCopy swipeToRemove, @NotNull MobileOrderCartStepperModel stepperConfiguration, @NotNull String itemPriceForAccessibility, boolean isComboMeal) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(itemPrice, "itemPrice");
        Intrinsics.checkNotNullParameter(itemSummary, "itemSummary");
        Intrinsics.checkNotNullParameter(swipeToRemove, "swipeToRemove");
        Intrinsics.checkNotNullParameter(stepperConfiguration, "stepperConfiguration");
        Intrinsics.checkNotNullParameter(itemPriceForAccessibility, "itemPriceForAccessibility");
        return new MobileOrderCartItemModel(uuids, itemId, itemName, itemPrice, itemImage, itemModifiers, itemComboModifiers, itemPromos, itemSummary, swipeToRemove, stepperConfiguration, itemPriceForAccessibility, isComboMeal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartItemModel)) {
            return false;
        }
        MobileOrderCartItemModel mobileOrderCartItemModel = (MobileOrderCartItemModel) other;
        return Intrinsics.areEqual(this.uuids, mobileOrderCartItemModel.uuids) && Intrinsics.areEqual(this.itemId, mobileOrderCartItemModel.itemId) && Intrinsics.areEqual(this.itemName, mobileOrderCartItemModel.itemName) && Intrinsics.areEqual(this.itemPrice, mobileOrderCartItemModel.itemPrice) && Intrinsics.areEqual(this.itemImage, mobileOrderCartItemModel.itemImage) && Intrinsics.areEqual(this.itemModifiers, mobileOrderCartItemModel.itemModifiers) && Intrinsics.areEqual(this.itemComboModifiers, mobileOrderCartItemModel.itemComboModifiers) && Intrinsics.areEqual(this.itemPromos, mobileOrderCartItemModel.itemPromos) && Intrinsics.areEqual(this.itemSummary, mobileOrderCartItemModel.itemSummary) && Intrinsics.areEqual(this.swipeToRemove, mobileOrderCartItemModel.swipeToRemove) && Intrinsics.areEqual(this.stepperConfiguration, mobileOrderCartItemModel.stepperConfiguration) && Intrinsics.areEqual(this.itemPriceForAccessibility, mobileOrderCartItemModel.itemPriceForAccessibility) && this.isComboMeal == mobileOrderCartItemModel.isComboMeal;
    }

    @Nullable
    public final List<MobileOrderCartItemComboModifierModel> getItemComboModifiers() {
        return this.itemComboModifiers;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    public final String getItemImage() {
        return this.itemImage;
    }

    @Nullable
    public final List<MobileOrderCartItemModifierModel> getItemModifiers() {
        return this.itemModifiers;
    }

    @NotNull
    public final String getItemName() {
        return this.itemName;
    }

    @NotNull
    public final String getItemPrice() {
        return this.itemPrice;
    }

    @NotNull
    public final String getItemPriceForAccessibility() {
        return this.itemPriceForAccessibility;
    }

    @Nullable
    public final List<MobileOrderCartItemPromoModel> getItemPromos() {
        return this.itemPromos;
    }

    @NotNull
    public final MobileOrderCartItemSummaryModel getItemSummary() {
        return this.itemSummary;
    }

    public final int getQuantity() {
        return this.uuids.size();
    }

    @NotNull
    public final MobileOrderCartStepperModel getStepperConfiguration() {
        return this.stepperConfiguration;
    }

    @NotNull
    public final SwipeToRemoveCopy getSwipeToRemove() {
        return this.swipeToRemove;
    }

    @NotNull
    public final List<String> getUuids() {
        return this.uuids;
    }

    public int hashCode() {
        int iHashCode = ((((((this.uuids.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.itemName.hashCode()) * 31) + this.itemPrice.hashCode()) * 31;
        String str = this.itemImage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<MobileOrderCartItemModifierModel> list = this.itemModifiers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<MobileOrderCartItemComboModifierModel> list2 = this.itemComboModifiers;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<MobileOrderCartItemPromoModel> list3 = this.itemPromos;
        return ((((((((((iHashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.itemSummary.hashCode()) * 31) + this.swipeToRemove.hashCode()) * 31) + this.stepperConfiguration.hashCode()) * 31) + this.itemPriceForAccessibility.hashCode()) * 31) + Boolean.hashCode(this.isComboMeal);
    }

    public final boolean isComboMeal() {
        return this.isComboMeal;
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartItemModel(uuids=" + this.uuids + ", itemId=" + this.itemId + ", itemName=" + this.itemName + ", itemPrice=" + this.itemPrice + ", itemImage=" + this.itemImage + ", itemModifiers=" + this.itemModifiers + ", itemComboModifiers=" + this.itemComboModifiers + ", itemPromos=" + this.itemPromos + ", itemSummary=" + this.itemSummary + ", swipeToRemove=" + this.swipeToRemove + ", stepperConfiguration=" + this.stepperConfiguration + ", itemPriceForAccessibility=" + this.itemPriceForAccessibility + ", isComboMeal=" + this.isComboMeal + ")";
    }

    public /* synthetic */ MobileOrderCartItemModel(List list, String str, String str2, String str3, String str4, List list2, List list3, List list4, MobileOrderCartItemSummaryModel mobileOrderCartItemSummaryModel, SwipeToRemoveCopy swipeToRemoveCopy, MobileOrderCartStepperModel mobileOrderCartStepperModel, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : list3, (i & 128) != 0 ? null : list4, mobileOrderCartItemSummaryModel, swipeToRemoveCopy, mobileOrderCartStepperModel, str5, z);
    }
}
