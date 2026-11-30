package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ2\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;", "", "preferenceId", "", "displayName", "preferences", "", "Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;)V", "getPreferenceId", "()Ljava/lang/String;", "getDisplayName", "getPreferences", "()[Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/V3InterestPreferenceOption;)Lcom/disney/wdpro/recommender/services/model/V3InterestPreference;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3InterestPreference {

    @NotNull
    private final String displayName;

    @NotNull
    private final String preferenceId;

    @NotNull
    private final V3InterestPreferenceOption[] preferences;

    public V3InterestPreference(@NotNull String str, @NotNull String str2, @NotNull V3InterestPreferenceOption[] v3InterestPreferenceOptionArr) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        Intrinsics.checkNotNullParameter(v3InterestPreferenceOptionArr, "preferences");
        this.preferenceId = str;
        this.displayName = str2;
        this.preferences = v3InterestPreferenceOptionArr;
    }

    public static /* synthetic */ V3InterestPreference copy$default(V3InterestPreference v3InterestPreference, String str, String str2, V3InterestPreferenceOption[] v3InterestPreferenceOptionArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3InterestPreference.preferenceId;
        }
        if ((i & 2) != 0) {
            str2 = v3InterestPreference.displayName;
        }
        if ((i & 4) != 0) {
            v3InterestPreferenceOptionArr = v3InterestPreference.preferences;
        }
        return v3InterestPreference.copy(str, str2, v3InterestPreferenceOptionArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final V3InterestPreferenceOption[] getPreferences() {
        return this.preferences;
    }

    @NotNull
    public final V3InterestPreference copy(@NotNull String preferenceId, @NotNull String displayName, @NotNull V3InterestPreferenceOption[] preferences) {
        Intrinsics.checkNotNullParameter(preferenceId, "preferenceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new V3InterestPreference(preferenceId, displayName, preferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3InterestPreference)) {
            return false;
        }
        V3InterestPreference v3InterestPreference = (V3InterestPreference) other;
        return Intrinsics.areEqual(this.preferenceId, v3InterestPreference.preferenceId) && Intrinsics.areEqual(this.displayName, v3InterestPreference.displayName) && Intrinsics.areEqual(this.preferences, v3InterestPreference.preferences);
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @NotNull
    public final V3InterestPreferenceOption[] getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return (((this.preferenceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + Arrays.hashCode(this.preferences);
    }

    @NotNull
    public String toString() {
        return "V3InterestPreference(preferenceId=" + this.preferenceId + ", displayName=" + this.displayName + ", preferences=" + Arrays.toString(this.preferences) + ")";
    }
}
