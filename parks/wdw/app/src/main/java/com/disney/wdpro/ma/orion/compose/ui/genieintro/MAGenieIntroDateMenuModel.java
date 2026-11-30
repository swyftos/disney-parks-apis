package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateMenuModel;", "", "dateMenuItems", "", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;", AnnotatedPrivateKey.LABEL, "", "trailingIconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "itemToSelect", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;)V", "getDateMenuItems", "()Ljava/util/List;", "getLabel", "()Ljava/lang/String;", "getTrailingIconAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getItemToSelect", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroDateMenuModel {
    public static final int $stable = 8;

    @NotNull
    private final List<MAGenieIntroMenuItemInfoModel> dateMenuItems;

    @Nullable
    private final MAGenieIntroMenuItemInfoModel itemToSelect;

    @NotNull
    private final String label;

    @NotNull
    private final MAAssetType trailingIconAsset;

    public MAGenieIntroDateMenuModel(@NotNull List<MAGenieIntroMenuItemInfoModel> list, @NotNull String str, @NotNull MAAssetType mAAssetType, @Nullable MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel) {
        Intrinsics.checkNotNullParameter(list, "dateMenuItems");
        Intrinsics.checkNotNullParameter(str, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(mAAssetType, "trailingIconAsset");
        this.dateMenuItems = list;
        this.label = str;
        this.trailingIconAsset = mAAssetType;
        this.itemToSelect = mAGenieIntroMenuItemInfoModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAGenieIntroDateMenuModel copy$default(MAGenieIntroDateMenuModel mAGenieIntroDateMenuModel, List list, String str, MAAssetType mAAssetType, MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mAGenieIntroDateMenuModel.dateMenuItems;
        }
        if ((i & 2) != 0) {
            str = mAGenieIntroDateMenuModel.label;
        }
        if ((i & 4) != 0) {
            mAAssetType = mAGenieIntroDateMenuModel.trailingIconAsset;
        }
        if ((i & 8) != 0) {
            mAGenieIntroMenuItemInfoModel = mAGenieIntroDateMenuModel.itemToSelect;
        }
        return mAGenieIntroDateMenuModel.copy(list, str, mAAssetType, mAGenieIntroMenuItemInfoModel);
    }

    @NotNull
    public final List<MAGenieIntroMenuItemInfoModel> component1() {
        return this.dateMenuItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getTrailingIconAsset() {
        return this.trailingIconAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAGenieIntroMenuItemInfoModel getItemToSelect() {
        return this.itemToSelect;
    }

    @NotNull
    public final MAGenieIntroDateMenuModel copy(@NotNull List<MAGenieIntroMenuItemInfoModel> dateMenuItems, @NotNull String label, @NotNull MAAssetType trailingIconAsset, @Nullable MAGenieIntroMenuItemInfoModel itemToSelect) {
        Intrinsics.checkNotNullParameter(dateMenuItems, "dateMenuItems");
        Intrinsics.checkNotNullParameter(label, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(trailingIconAsset, "trailingIconAsset");
        return new MAGenieIntroDateMenuModel(dateMenuItems, label, trailingIconAsset, itemToSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroDateMenuModel)) {
            return false;
        }
        MAGenieIntroDateMenuModel mAGenieIntroDateMenuModel = (MAGenieIntroDateMenuModel) other;
        return Intrinsics.areEqual(this.dateMenuItems, mAGenieIntroDateMenuModel.dateMenuItems) && Intrinsics.areEqual(this.label, mAGenieIntroDateMenuModel.label) && Intrinsics.areEqual(this.trailingIconAsset, mAGenieIntroDateMenuModel.trailingIconAsset) && Intrinsics.areEqual(this.itemToSelect, mAGenieIntroDateMenuModel.itemToSelect);
    }

    @NotNull
    public final List<MAGenieIntroMenuItemInfoModel> getDateMenuItems() {
        return this.dateMenuItems;
    }

    @Nullable
    public final MAGenieIntroMenuItemInfoModel getItemToSelect() {
        return this.itemToSelect;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final MAAssetType getTrailingIconAsset() {
        return this.trailingIconAsset;
    }

    public int hashCode() {
        int iHashCode = ((((this.dateMenuItems.hashCode() * 31) + this.label.hashCode()) * 31) + this.trailingIconAsset.hashCode()) * 31;
        MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel = this.itemToSelect;
        return iHashCode + (mAGenieIntroMenuItemInfoModel == null ? 0 : mAGenieIntroMenuItemInfoModel.hashCode());
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroDateMenuModel(dateMenuItems=" + this.dateMenuItems + ", label=" + this.label + ", trailingIconAsset=" + this.trailingIconAsset + ", itemToSelect=" + this.itemToSelect + ")";
    }

    public /* synthetic */ MAGenieIntroDateMenuModel(List list, String str, MAAssetType mAAssetType, MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, mAAssetType, (i & 8) != 0 ? null : mAGenieIntroMenuItemInfoModel);
    }
}
