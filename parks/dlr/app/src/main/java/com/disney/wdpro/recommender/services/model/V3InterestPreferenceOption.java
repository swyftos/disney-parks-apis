package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0007\u0010\u0012R\u001b\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;", "", "optionId", "", "displayName", "selected", "", "isAvailable", "categories", "", "facetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;[Ljava/lang/String;Ljava/lang/String;)V", "getOptionId", "()Ljava/lang/String;", "getDisplayName", "getSelected", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCategories", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFacetId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;[Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3InterestPreferenceOption {

    @Nullable
    private final String[] categories;

    @NotNull
    private final String displayName;

    @Nullable
    private final String facetId;

    @Nullable
    private final Boolean isAvailable;

    @NotNull
    private final String optionId;
    private final boolean selected;

    public V3InterestPreferenceOption(@NotNull String str, @NotNull String str2, boolean z, @Nullable Boolean bool, @Nullable String[] strArr, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "optionId");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.optionId = str;
        this.displayName = str2;
        this.selected = z;
        this.isAvailable = bool;
        this.categories = strArr;
        this.facetId = str3;
    }

    public static /* synthetic */ V3InterestPreferenceOption copy$default(V3InterestPreferenceOption v3InterestPreferenceOption, String str, String str2, boolean z, Boolean bool, String[] strArr, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3InterestPreferenceOption.optionId;
        }
        if ((i & 2) != 0) {
            str2 = v3InterestPreferenceOption.displayName;
        }
        if ((i & 4) != 0) {
            z = v3InterestPreferenceOption.selected;
        }
        if ((i & 8) != 0) {
            bool = v3InterestPreferenceOption.isAvailable;
        }
        if ((i & 16) != 0) {
            strArr = v3InterestPreferenceOption.categories;
        }
        if ((i & 32) != 0) {
            str3 = v3InterestPreferenceOption.facetId;
        }
        String[] strArr2 = strArr;
        String str4 = str3;
        return v3InterestPreferenceOption.copy(str, str2, z, bool, strArr2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOptionId() {
        return this.optionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String[] getCategories() {
        return this.categories;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFacetId() {
        return this.facetId;
    }

    @NotNull
    public final V3InterestPreferenceOption copy(@NotNull String optionId, @NotNull String displayName, boolean selected, @Nullable Boolean isAvailable, @Nullable String[] categories, @Nullable String facetId) {
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new V3InterestPreferenceOption(optionId, displayName, selected, isAvailable, categories, facetId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3InterestPreferenceOption)) {
            return false;
        }
        V3InterestPreferenceOption v3InterestPreferenceOption = (V3InterestPreferenceOption) other;
        return Intrinsics.areEqual(this.optionId, v3InterestPreferenceOption.optionId) && Intrinsics.areEqual(this.displayName, v3InterestPreferenceOption.displayName) && this.selected == v3InterestPreferenceOption.selected && Intrinsics.areEqual(this.isAvailable, v3InterestPreferenceOption.isAvailable) && Intrinsics.areEqual(this.categories, v3InterestPreferenceOption.categories) && Intrinsics.areEqual(this.facetId, v3InterestPreferenceOption.facetId);
    }

    @Nullable
    public final String[] getCategories() {
        return this.categories;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getFacetId() {
        return this.facetId;
    }

    @NotNull
    public final String getOptionId() {
        return this.optionId;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = ((((this.optionId.hashCode() * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31;
        Boolean bool = this.isAvailable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String[] strArr = this.categories;
        int iHashCode3 = (iHashCode2 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String str = this.facetId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "V3InterestPreferenceOption(optionId=" + this.optionId + ", displayName=" + this.displayName + ", selected=" + this.selected + ", isAvailable=" + this.isAvailable + ", categories=" + Arrays.toString(this.categories) + ", facetId=" + this.facetId + ")";
    }

    public /* synthetic */ V3InterestPreferenceOption(String str, String str2, boolean z, Boolean bool, String[] strArr, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : strArr, (i & 32) != 0 ? null : str3);
    }
}
