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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018Jb\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\b\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u001b\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V2PreferenceOption;", "", "optionId", "", "displayName", "selected", "", "facilityId", "isAvailable", "underRefurbishment", "categories", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;)V", "getOptionId", "()Ljava/lang/String;", "getDisplayName", "getSelected", "()Z", "getFacilityId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnderRefurbishment", "getCategories", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/V2PreferenceOption;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V2PreferenceOption {

    @Nullable
    private final String[] categories;

    @NotNull
    private final String displayName;

    @Nullable
    private final String facilityId;

    @Nullable
    private final Boolean isAvailable;

    @NotNull
    private final String optionId;
    private final boolean selected;

    @Nullable
    private final Boolean underRefurbishment;

    public V2PreferenceOption(@NotNull String str, @NotNull String str2, boolean z, @Nullable String str3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "optionId");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.optionId = str;
        this.displayName = str2;
        this.selected = z;
        this.facilityId = str3;
        this.isAvailable = bool;
        this.underRefurbishment = bool2;
        this.categories = strArr;
    }

    public static /* synthetic */ V2PreferenceOption copy$default(V2PreferenceOption v2PreferenceOption, String str, String str2, boolean z, String str3, Boolean bool, Boolean bool2, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v2PreferenceOption.optionId;
        }
        if ((i & 2) != 0) {
            str2 = v2PreferenceOption.displayName;
        }
        if ((i & 4) != 0) {
            z = v2PreferenceOption.selected;
        }
        if ((i & 8) != 0) {
            str3 = v2PreferenceOption.facilityId;
        }
        if ((i & 16) != 0) {
            bool = v2PreferenceOption.isAvailable;
        }
        if ((i & 32) != 0) {
            bool2 = v2PreferenceOption.underRefurbishment;
        }
        if ((i & 64) != 0) {
            strArr = v2PreferenceOption.categories;
        }
        Boolean bool3 = bool2;
        String[] strArr2 = strArr;
        Boolean bool4 = bool;
        boolean z2 = z;
        return v2PreferenceOption.copy(str, str2, z2, str3, bool4, bool3, strArr2);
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
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getUnderRefurbishment() {
        return this.underRefurbishment;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String[] getCategories() {
        return this.categories;
    }

    @NotNull
    public final V2PreferenceOption copy(@NotNull String optionId, @NotNull String displayName, boolean selected, @Nullable String facilityId, @Nullable Boolean isAvailable, @Nullable Boolean underRefurbishment, @Nullable String[] categories) {
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new V2PreferenceOption(optionId, displayName, selected, facilityId, isAvailable, underRefurbishment, categories);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V2PreferenceOption)) {
            return false;
        }
        V2PreferenceOption v2PreferenceOption = (V2PreferenceOption) other;
        return Intrinsics.areEqual(this.optionId, v2PreferenceOption.optionId) && Intrinsics.areEqual(this.displayName, v2PreferenceOption.displayName) && this.selected == v2PreferenceOption.selected && Intrinsics.areEqual(this.facilityId, v2PreferenceOption.facilityId) && Intrinsics.areEqual(this.isAvailable, v2PreferenceOption.isAvailable) && Intrinsics.areEqual(this.underRefurbishment, v2PreferenceOption.underRefurbishment) && Intrinsics.areEqual(this.categories, v2PreferenceOption.categories);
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
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getOptionId() {
        return this.optionId;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    public final Boolean getUnderRefurbishment() {
        return this.underRefurbishment;
    }

    public int hashCode() {
        int iHashCode = ((((this.optionId.hashCode() * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31;
        String str = this.facilityId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isAvailable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.underRefurbishment;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String[] strArr = this.categories;
        return iHashCode4 + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    @Nullable
    public final Boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "V2PreferenceOption(optionId=" + this.optionId + ", displayName=" + this.displayName + ", selected=" + this.selected + ", facilityId=" + this.facilityId + ", isAvailable=" + this.isAvailable + ", underRefurbishment=" + this.underRefurbishment + ", categories=" + Arrays.toString(this.categories) + ")";
    }

    public /* synthetic */ V2PreferenceOption(String str, String str2, boolean z, String str3, Boolean bool, Boolean bool2, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : strArr);
    }
}
