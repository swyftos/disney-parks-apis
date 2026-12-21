package co.ujet.android.commons.domain;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExternalDeflectionLink.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lco/ujet/android/commons/domain/ExternalDeflectionLink;", "Ljava/io/Serializable;", "name", "", "enabled", "", "deflectionType", "displayName", "url", "callToAction", "mobileIconId", "webIcon", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallToAction", "()Ljava/lang/String;", "getDeflectionType", "getDisplayName", "getEnabled", "()Z", "getMobileIconId", "getName", "getUrl", "getWebIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ExternalDeflectionLink implements Serializable {

    @SerializedName("call_to_action")
    private final String callToAction;

    @SerializedName("deflection_type")
    private final String deflectionType;

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("mobile_icon_id")
    private final String mobileIconId;

    @SerializedName("name")
    private final String name;

    @SerializedName("url")
    private final String url;

    @SerializedName("web_icon")
    private final String webIcon;

    @Keep
    public ExternalDeflectionLink() {
        this(null, false, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ ExternalDeflectionLink copy$default(ExternalDeflectionLink externalDeflectionLink, String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = externalDeflectionLink.name;
        }
        if ((i & 2) != 0) {
            z = externalDeflectionLink.enabled;
        }
        if ((i & 4) != 0) {
            str2 = externalDeflectionLink.deflectionType;
        }
        if ((i & 8) != 0) {
            str3 = externalDeflectionLink.displayName;
        }
        if ((i & 16) != 0) {
            str4 = externalDeflectionLink.url;
        }
        if ((i & 32) != 0) {
            str5 = externalDeflectionLink.callToAction;
        }
        if ((i & 64) != 0) {
            str6 = externalDeflectionLink.mobileIconId;
        }
        if ((i & 128) != 0) {
            str7 = externalDeflectionLink.webIcon;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return externalDeflectionLink.copy(str, z, str2, str3, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeflectionType() {
        return this.deflectionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCallToAction() {
        return this.callToAction;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMobileIconId() {
        return this.mobileIconId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWebIcon() {
        return this.webIcon;
    }

    public final ExternalDeflectionLink copy(String name, boolean enabled, String deflectionType, String displayName, String url, String callToAction, String mobileIconId, String webIcon) {
        return new ExternalDeflectionLink(name, enabled, deflectionType, displayName, url, callToAction, mobileIconId, webIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalDeflectionLink)) {
            return false;
        }
        ExternalDeflectionLink externalDeflectionLink = (ExternalDeflectionLink) other;
        return Intrinsics.areEqual(this.name, externalDeflectionLink.name) && this.enabled == externalDeflectionLink.enabled && Intrinsics.areEqual(this.deflectionType, externalDeflectionLink.deflectionType) && Intrinsics.areEqual(this.displayName, externalDeflectionLink.displayName) && Intrinsics.areEqual(this.url, externalDeflectionLink.url) && Intrinsics.areEqual(this.callToAction, externalDeflectionLink.callToAction) && Intrinsics.areEqual(this.mobileIconId, externalDeflectionLink.mobileIconId) && Intrinsics.areEqual(this.webIcon, externalDeflectionLink.webIcon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.enabled;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        String str2 = this.deflectionType;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.callToAction;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mobileIconId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.webIcon;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "ExternalDeflectionLink(name=" + this.name + ", enabled=" + this.enabled + ", deflectionType=" + this.deflectionType + ", displayName=" + this.displayName + ", url=" + this.url + ", callToAction=" + this.callToAction + ", mobileIconId=" + this.mobileIconId + ", webIcon=" + this.webIcon + ")";
    }

    @Keep
    public ExternalDeflectionLink(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.name = str;
        this.enabled = z;
        this.deflectionType = str2;
        this.displayName = str3;
        this.url = str4;
        this.callToAction = str5;
        this.mobileIconId = str6;
        this.webIcon = str7;
    }

    public /* synthetic */ ExternalDeflectionLink(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getDeflectionType() {
        return this.deflectionType;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getCallToAction() {
        return this.callToAction;
    }

    public final String getMobileIconId() {
        return this.mobileIconId;
    }

    public final String getWebIcon() {
        return this.webIcon;
    }
}
