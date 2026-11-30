package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J<\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;", "", "id", "", "displayName", "imageUrl", "options", "", "Lcom/disney/wdpro/recommender/services/model/PreferenceOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/PreferenceOption;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getImageUrl", "getOptions", "()[Lcom/disney/wdpro/recommender/services/model/PreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/PreferenceOption;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/PreferenceOption;)Lcom/disney/wdpro/recommender/services/model/PreferenceCategory;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PreferenceCategory {

    @NotNull
    private final String displayName;

    @NotNull
    private final String id;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final PreferenceOption[] options;

    public PreferenceCategory(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull PreferenceOption[] preferenceOptionArr) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        Intrinsics.checkNotNullParameter(str3, "imageUrl");
        Intrinsics.checkNotNullParameter(preferenceOptionArr, "options");
        this.id = str;
        this.displayName = str2;
        this.imageUrl = str3;
        this.options = preferenceOptionArr;
    }

    public static /* synthetic */ PreferenceCategory copy$default(PreferenceCategory preferenceCategory, String str, String str2, String str3, PreferenceOption[] preferenceOptionArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preferenceCategory.id;
        }
        if ((i & 2) != 0) {
            str2 = preferenceCategory.displayName;
        }
        if ((i & 4) != 0) {
            str3 = preferenceCategory.imageUrl;
        }
        if ((i & 8) != 0) {
            preferenceOptionArr = preferenceCategory.options;
        }
        return preferenceCategory.copy(str, str2, str3, preferenceOptionArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PreferenceOption[] getOptions() {
        return this.options;
    }

    @NotNull
    public final PreferenceCategory copy(@NotNull String id, @NotNull String displayName, @NotNull String imageUrl, @NotNull PreferenceOption[] options) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(options, "options");
        return new PreferenceCategory(id, displayName, imageUrl, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCategory)) {
            return false;
        }
        PreferenceCategory preferenceCategory = (PreferenceCategory) other;
        return Intrinsics.areEqual(this.id, preferenceCategory.id) && Intrinsics.areEqual(this.displayName, preferenceCategory.displayName) && Intrinsics.areEqual(this.imageUrl, preferenceCategory.imageUrl) && Intrinsics.areEqual(this.options, preferenceCategory.options);
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final PreferenceOption[] getOptions() {
        return this.options;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + Arrays.hashCode(this.options);
    }

    @NotNull
    public String toString() {
        return "PreferenceCategory(id=" + this.id + ", displayName=" + this.displayName + ", imageUrl=" + this.imageUrl + ", options=" + Arrays.toString(this.options) + ")";
    }
}
