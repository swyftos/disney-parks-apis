package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.cms.database.dto.model.ExperienceCategoryData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\b\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\t\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u001b\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\r\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/PreferenceExperience;", "", "optionId", "", "displayName", "selected", "", "facilityId", "isAvailable", "isVQCapable", "underRefurbishment", ExperienceCategoryData.KEY, "", "isEAFlexCapable", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Boolean;)V", "getOptionId", "()Ljava/lang/String;", "getDisplayName", "getSelected", "()Z", "getFacilityId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnderRefurbishment", "getCategories", "()[Ljava/lang/String;", "[Ljava/lang/String;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreferenceExperience {
    public static final int $stable = 8;

    @Nullable
    private final String[] categories;

    @NotNull
    private final String displayName;

    @Nullable
    private final String facilityId;

    @Nullable
    private final Boolean isAvailable;

    @Nullable
    private final Boolean isEAFlexCapable;

    @Nullable
    private final Boolean isVQCapable;

    @NotNull
    private final String optionId;
    private final boolean selected;

    @Nullable
    private final Boolean underRefurbishment;

    public PreferenceExperience(@NotNull String str, @NotNull String str2, boolean z, @Nullable String str3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String[] strArr, @Nullable Boolean bool4) {
        Intrinsics.checkNotNullParameter(str, "optionId");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.optionId = str;
        this.displayName = str2;
        this.selected = z;
        this.facilityId = str3;
        this.isAvailable = bool;
        this.isVQCapable = bool2;
        this.underRefurbishment = bool3;
        this.categories = strArr;
        this.isEAFlexCapable = bool4;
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

    @Nullable
    /* JADX INFO: renamed from: isAvailable, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: isEAFlexCapable, reason: from getter */
    public final Boolean getIsEAFlexCapable() {
        return this.isEAFlexCapable;
    }

    @Nullable
    /* JADX INFO: renamed from: isVQCapable, reason: from getter */
    public final Boolean getIsVQCapable() {
        return this.isVQCapable;
    }

    public /* synthetic */ PreferenceExperience(String str, String str2, boolean z, String str3, Boolean bool, Boolean bool2, Boolean bool3, String[] strArr, Boolean bool4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, str3, bool, bool2, bool3, strArr, (i & 256) != 0 ? null : bool4);
    }
}
