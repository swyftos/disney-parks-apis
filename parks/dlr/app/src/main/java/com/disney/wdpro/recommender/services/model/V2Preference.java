package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V2Preference;", "", "preferenceId", "", "displayName", "preferences", "", "Lcom/disney/wdpro/recommender/services/model/V2PreferenceOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPreferenceId", "()Ljava/lang/String;", "getDisplayName", "getPreferences", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V2Preference {

    @NotNull
    private final String displayName;

    @NotNull
    private final String preferenceId;

    @NotNull
    private final List<V2PreferenceOption> preferences;

    public V2Preference() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V2Preference copy$default(V2Preference v2Preference, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v2Preference.preferenceId;
        }
        if ((i & 2) != 0) {
            str2 = v2Preference.displayName;
        }
        if ((i & 4) != 0) {
            list = v2Preference.preferences;
        }
        return v2Preference.copy(str, str2, list);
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
    public final List<V2PreferenceOption> component3() {
        return this.preferences;
    }

    @NotNull
    public final V2Preference copy(@NotNull String preferenceId, @NotNull String displayName, @NotNull List<V2PreferenceOption> preferences) {
        Intrinsics.checkNotNullParameter(preferenceId, "preferenceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new V2Preference(preferenceId, displayName, preferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V2Preference)) {
            return false;
        }
        V2Preference v2Preference = (V2Preference) other;
        return Intrinsics.areEqual(this.preferenceId, v2Preference.preferenceId) && Intrinsics.areEqual(this.displayName, v2Preference.displayName) && Intrinsics.areEqual(this.preferences, v2Preference.preferences);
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
    public final List<V2PreferenceOption> getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return (((this.preferenceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.preferences.hashCode();
    }

    @NotNull
    public String toString() {
        return "V2Preference(preferenceId=" + this.preferenceId + ", displayName=" + this.displayName + ", preferences=" + this.preferences + ")";
    }

    public V2Preference(@NotNull String str, @NotNull String str2, @NotNull List<V2PreferenceOption> list) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        Intrinsics.checkNotNullParameter(list, "preferences");
        this.preferenceId = str;
        this.displayName = str2;
        this.preferences = list;
    }

    public /* synthetic */ V2Preference(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
