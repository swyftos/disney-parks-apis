package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.cms.database.dto.model.ExperienceCategoryData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\b\u0010\u0016R\u001b\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;", "", "categoryName", "", "optionId", "displayName", "selected", "", "isAvailable", ExperienceCategoryData.KEY, "", "facetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;[Ljava/lang/String;Ljava/lang/String;)V", "getCategoryName", "()Ljava/lang/String;", "getOptionId", "getDisplayName", "getSelected", "()Z", "setSelected", "(Z)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCategories", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFacetId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreferenceInterest {
    public static final int $stable = 8;

    @Nullable
    private final String[] categories;

    @NotNull
    private final String categoryName;

    @NotNull
    private final String displayName;

    @Nullable
    private final String facetId;

    @Nullable
    private final Boolean isAvailable;

    @NotNull
    private final String optionId;
    private boolean selected;

    public PreferenceInterest(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @Nullable Boolean bool, @Nullable String[] strArr, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "categoryName");
        Intrinsics.checkNotNullParameter(str2, "optionId");
        Intrinsics.checkNotNullParameter(str3, "displayName");
        this.categoryName = str;
        this.optionId = str2;
        this.displayName = str3;
        this.selected = z;
        this.isAvailable = bool;
        this.categories = strArr;
        this.facetId = str4;
    }

    @Nullable
    public final String[] getCategories() {
        return this.categories;
    }

    @NotNull
    public final String getCategoryName() {
        return this.categoryName;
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

    @Nullable
    /* JADX INFO: renamed from: isAvailable, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public /* synthetic */ PreferenceInterest(String str, String str2, String str3, boolean z, Boolean bool, String[] strArr, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, bool, strArr, (i & 64) != 0 ? null : str4);
    }
}
