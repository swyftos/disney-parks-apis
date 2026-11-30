package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpItemModel;", "", "label", "", "icon", "", "action", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpAction;", "deeplink", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpAction;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()I", "getAction", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpAction;", "getDeeplink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class NeedHelpItemModel {
    public static final int $stable = 0;

    @NotNull
    private final NeedHelpAction action;

    @Nullable
    private final String deeplink;
    private final int icon;

    @NotNull
    private final String label;

    public NeedHelpItemModel(@NotNull String str, int i, @NotNull NeedHelpAction needHelpAction, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(needHelpAction, "action");
        this.label = str;
        this.icon = i;
        this.action = needHelpAction;
        this.deeplink = str2;
    }

    public static /* synthetic */ NeedHelpItemModel copy$default(NeedHelpItemModel needHelpItemModel, String str, int i, NeedHelpAction needHelpAction, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = needHelpItemModel.label;
        }
        if ((i2 & 2) != 0) {
            i = needHelpItemModel.icon;
        }
        if ((i2 & 4) != 0) {
            needHelpAction = needHelpItemModel.action;
        }
        if ((i2 & 8) != 0) {
            str2 = needHelpItemModel.deeplink;
        }
        return needHelpItemModel.copy(str, i, needHelpAction, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NeedHelpAction getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final NeedHelpItemModel copy(@NotNull String label, int icon, @NotNull NeedHelpAction action, @Nullable String deeplink) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        return new NeedHelpItemModel(label, icon, action, deeplink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NeedHelpItemModel)) {
            return false;
        }
        NeedHelpItemModel needHelpItemModel = (NeedHelpItemModel) other;
        return Intrinsics.areEqual(this.label, needHelpItemModel.label) && this.icon == needHelpItemModel.icon && this.action == needHelpItemModel.action && Intrinsics.areEqual(this.deeplink, needHelpItemModel.deeplink);
    }

    @NotNull
    public final NeedHelpAction getAction() {
        return this.action;
    }

    @Nullable
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        int iHashCode = ((((this.label.hashCode() * 31) + Integer.hashCode(this.icon)) * 31) + this.action.hashCode()) * 31;
        String str = this.deeplink;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "NeedHelpItemModel(label=" + this.label + ", icon=" + this.icon + ", action=" + this.action + ", deeplink=" + this.deeplink + ")";
    }

    public /* synthetic */ NeedHelpItemModel(String str, int i, NeedHelpAction needHelpAction, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, needHelpAction, (i2 & 8) != 0 ? null : str2);
    }
}
