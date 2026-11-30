package com.disney.wdpro.ma.orion.compose.ui.legal_policy;

import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "", "screenTitle", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "copy", "", "Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalItemUiModel;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getCopy", "()Ljava/util/List;", "component1", "component2", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLegalPolicyUiModel {
    public static final int $stable = 8;

    @NotNull
    private final List<OrionLegalItemUiModel> copy;

    @NotNull
    private final MATextStyleConfig screenTitle;

    public OrionLegalPolicyUiModel(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull List<OrionLegalItemUiModel> list) {
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "screenTitle");
        Intrinsics.checkNotNullParameter(list, "copy");
        this.screenTitle = mATextStyleConfig;
        this.copy = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionLegalPolicyUiModel copy$default(OrionLegalPolicyUiModel orionLegalPolicyUiModel, MATextStyleConfig mATextStyleConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            mATextStyleConfig = orionLegalPolicyUiModel.screenTitle;
        }
        if ((i & 2) != 0) {
            list = orionLegalPolicyUiModel.copy;
        }
        return orionLegalPolicyUiModel.copy(mATextStyleConfig, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MATextStyleConfig getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final List<OrionLegalItemUiModel> component2() {
        return this.copy;
    }

    @NotNull
    public final OrionLegalPolicyUiModel copy(@NotNull MATextStyleConfig screenTitle, @NotNull List<OrionLegalItemUiModel> copy) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(copy, "copy");
        return new OrionLegalPolicyUiModel(screenTitle, copy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLegalPolicyUiModel)) {
            return false;
        }
        OrionLegalPolicyUiModel orionLegalPolicyUiModel = (OrionLegalPolicyUiModel) other;
        return Intrinsics.areEqual(this.screenTitle, orionLegalPolicyUiModel.screenTitle) && Intrinsics.areEqual(this.copy, orionLegalPolicyUiModel.copy);
    }

    @NotNull
    public final List<OrionLegalItemUiModel> getCopy() {
        return this.copy;
    }

    @NotNull
    public final MATextStyleConfig getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (this.screenTitle.hashCode() * 31) + this.copy.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionLegalPolicyUiModel(screenTitle=" + this.screenTitle + ", copy=" + this.copy + ")";
    }
}
