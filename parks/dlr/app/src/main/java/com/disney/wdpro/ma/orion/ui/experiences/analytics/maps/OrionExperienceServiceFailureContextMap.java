package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceServiceFailureContextMap;", "", "pageVariant", "", "alertMessage", "alertTitle", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageVariant", "()Ljava/lang/String;", "getAlertMessage", "getAlertTitle", "getLocation", "build", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceServiceFailureContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @Nullable
    private final String location;

    @NotNull
    private final String pageVariant;

    public OrionExperienceServiceFailureContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "pageVariant");
        Intrinsics.checkNotNullParameter(str2, "alertMessage");
        Intrinsics.checkNotNullParameter(str3, "alertTitle");
        this.pageVariant = str;
        this.alertMessage = str2;
        this.alertTitle = str3;
        this.location = str4;
    }

    public static /* synthetic */ OrionExperienceServiceFailureContextMap copy$default(OrionExperienceServiceFailureContextMap orionExperienceServiceFailureContextMap, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionExperienceServiceFailureContextMap.pageVariant;
        }
        if ((i & 2) != 0) {
            str2 = orionExperienceServiceFailureContextMap.alertMessage;
        }
        if ((i & 4) != 0) {
            str3 = orionExperienceServiceFailureContextMap.alertTitle;
        }
        if ((i & 8) != 0) {
            str4 = orionExperienceServiceFailureContextMap.location;
        }
        return orionExperienceServiceFailureContextMap.copy(str, str2, str3, str4);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("page.variant", this.pageVariant), TuplesKt.to("user.alert", OrionExperienceAnalyticsConstants.VALUE_AVAILABILITY_ERROR_USER_ALERT), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("alert.title", this.alertTitle), TuplesKt.to("flow.name", "Genie_TipBoard")});
        String str = this.location;
        if (str != null) {
            mapMutableMapOf.put("location", str);
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageVariant() {
        return this.pageVariant;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final OrionExperienceServiceFailureContextMap copy(@NotNull String pageVariant, @NotNull String alertMessage, @NotNull String alertTitle, @Nullable String location) {
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        return new OrionExperienceServiceFailureContextMap(pageVariant, alertMessage, alertTitle, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceServiceFailureContextMap)) {
            return false;
        }
        OrionExperienceServiceFailureContextMap orionExperienceServiceFailureContextMap = (OrionExperienceServiceFailureContextMap) other;
        return Intrinsics.areEqual(this.pageVariant, orionExperienceServiceFailureContextMap.pageVariant) && Intrinsics.areEqual(this.alertMessage, orionExperienceServiceFailureContextMap.alertMessage) && Intrinsics.areEqual(this.alertTitle, orionExperienceServiceFailureContextMap.alertTitle) && Intrinsics.areEqual(this.location, orionExperienceServiceFailureContextMap.location);
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getPageVariant() {
        return this.pageVariant;
    }

    public int hashCode() {
        int iHashCode = ((((this.pageVariant.hashCode() * 31) + this.alertMessage.hashCode()) * 31) + this.alertTitle.hashCode()) * 31;
        String str = this.location;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionExperienceServiceFailureContextMap(pageVariant=" + this.pageVariant + ", alertMessage=" + this.alertMessage + ", alertTitle=" + this.alertTitle + ", location=" + this.location + ")";
    }
}
