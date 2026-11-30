package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemComboModifierModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "comboModifierTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "comboModifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModifierModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getComboModifierTitle", "()Ljava/lang/String;", "getComboModifiers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartItemComboModifierModel {
    public static final int $stable = 8;

    @NotNull
    private final String comboModifierTitle;

    @NotNull
    private final List<MobileOrderCartItemModifierModel> comboModifiers;

    public MobileOrderCartItemComboModifierModel(@NotNull String str, @NotNull List<MobileOrderCartItemModifierModel> list) {
        Intrinsics.checkNotNullParameter(str, "comboModifierTitle");
        Intrinsics.checkNotNullParameter(list, "comboModifiers");
        this.comboModifierTitle = str;
        this.comboModifiers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderCartItemComboModifierModel copy$default(MobileOrderCartItemComboModifierModel mobileOrderCartItemComboModifierModel, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderCartItemComboModifierModel.comboModifierTitle;
        }
        if ((i & 2) != 0) {
            list = mobileOrderCartItemComboModifierModel.comboModifiers;
        }
        return mobileOrderCartItemComboModifierModel.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComboModifierTitle() {
        return this.comboModifierTitle;
    }

    @NotNull
    public final List<MobileOrderCartItemModifierModel> component2() {
        return this.comboModifiers;
    }

    @NotNull
    public final MobileOrderCartItemComboModifierModel copy(@NotNull String comboModifierTitle, @NotNull List<MobileOrderCartItemModifierModel> comboModifiers) {
        Intrinsics.checkNotNullParameter(comboModifierTitle, "comboModifierTitle");
        Intrinsics.checkNotNullParameter(comboModifiers, "comboModifiers");
        return new MobileOrderCartItemComboModifierModel(comboModifierTitle, comboModifiers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartItemComboModifierModel)) {
            return false;
        }
        MobileOrderCartItemComboModifierModel mobileOrderCartItemComboModifierModel = (MobileOrderCartItemComboModifierModel) other;
        return Intrinsics.areEqual(this.comboModifierTitle, mobileOrderCartItemComboModifierModel.comboModifierTitle) && Intrinsics.areEqual(this.comboModifiers, mobileOrderCartItemComboModifierModel.comboModifiers);
    }

    @NotNull
    public final String getComboModifierTitle() {
        return this.comboModifierTitle;
    }

    @NotNull
    public final List<MobileOrderCartItemModifierModel> getComboModifiers() {
        return this.comboModifiers;
    }

    public int hashCode() {
        return (this.comboModifierTitle.hashCode() * 31) + this.comboModifiers.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartItemComboModifierModel(comboModifierTitle=" + this.comboModifierTitle + ", comboModifiers=" + this.comboModifiers + ")";
    }
}
