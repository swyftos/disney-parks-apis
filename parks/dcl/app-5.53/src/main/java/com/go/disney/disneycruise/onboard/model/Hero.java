package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Hero.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/Hero;", "Ljava/io/Serializable;", OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, "", OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "accessibilityDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMediaType", "()Ljava/lang/String;", "setMediaType", "(Ljava/lang/String;)V", "getMediaPath", "setMediaPath", "getAccessibilityDescription", "setAccessibilityDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Hero implements Serializable {

    @SerializedName("accessibilityDescription")
    private String accessibilityDescription;
    private String mediaPath;
    private String mediaType;

    public Hero() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Hero copy$default(Hero hero, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hero.mediaType;
        }
        if ((i & 2) != 0) {
            str2 = hero.mediaPath;
        }
        if ((i & 4) != 0) {
            str3 = hero.accessibilityDescription;
        }
        return hero.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMediaPath() {
        return this.mediaPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    public final Hero copy(String mediaType, String mediaPath, String accessibilityDescription) {
        return new Hero(mediaType, mediaPath, accessibilityDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Hero)) {
            return false;
        }
        Hero hero = (Hero) other;
        return Intrinsics.areEqual(this.mediaType, hero.mediaType) && Intrinsics.areEqual(this.mediaPath, hero.mediaPath) && Intrinsics.areEqual(this.accessibilityDescription, hero.accessibilityDescription);
    }

    public int hashCode() {
        String str = this.mediaType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mediaPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityDescription;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Hero(mediaType=" + this.mediaType + ", mediaPath=" + this.mediaPath + ", accessibilityDescription=" + this.accessibilityDescription + ")";
    }

    public Hero(String str, String str2, String str3) {
        this.mediaType = str;
        this.mediaPath = str2;
        this.accessibilityDescription = str3;
    }

    public /* synthetic */ Hero(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final String getMediaPath() {
        return this.mediaPath;
    }

    public final void setMediaPath(String str) {
        this.mediaPath = str;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    public final void setAccessibilityDescription(String str) {
        this.accessibilityDescription = str;
    }
}
