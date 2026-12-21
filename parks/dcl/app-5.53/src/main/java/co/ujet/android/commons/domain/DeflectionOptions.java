package co.ujet.android.commons.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeflectionOptions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lco/ujet/android/commons/domain/DeflectionOptions;", "", "email", "", "externalDeflectionLink", "Lco/ujet/android/commons/domain/ExternalDeflectionLinkSettings;", "(Ljava/lang/Boolean;Lco/ujet/android/commons/domain/ExternalDeflectionLinkSettings;)V", "getEmail", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExternalDeflectionLink", "()Lco/ujet/android/commons/domain/ExternalDeflectionLinkSettings;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lco/ujet/android/commons/domain/ExternalDeflectionLinkSettings;)Lco/ujet/android/commons/domain/DeflectionOptions;", "equals", "other", "hashCode", "", "toString", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DeflectionOptions {

    @SerializedName("email")
    private final Boolean email;

    @SerializedName("external_deflection_link_settings")
    private final ExternalDeflectionLinkSettings externalDeflectionLink;

    /* JADX WARN: Multi-variable type inference failed */
    public DeflectionOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DeflectionOptions copy$default(DeflectionOptions deflectionOptions, Boolean bool, ExternalDeflectionLinkSettings externalDeflectionLinkSettings, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = deflectionOptions.email;
        }
        if ((i & 2) != 0) {
            externalDeflectionLinkSettings = deflectionOptions.externalDeflectionLink;
        }
        return deflectionOptions.copy(bool, externalDeflectionLinkSettings);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExternalDeflectionLinkSettings getExternalDeflectionLink() {
        return this.externalDeflectionLink;
    }

    public final DeflectionOptions copy(Boolean email, ExternalDeflectionLinkSettings externalDeflectionLink) {
        return new DeflectionOptions(email, externalDeflectionLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeflectionOptions)) {
            return false;
        }
        DeflectionOptions deflectionOptions = (DeflectionOptions) other;
        return Intrinsics.areEqual(this.email, deflectionOptions.email) && Intrinsics.areEqual(this.externalDeflectionLink, deflectionOptions.externalDeflectionLink);
    }

    public int hashCode() {
        Boolean bool = this.email;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ExternalDeflectionLinkSettings externalDeflectionLinkSettings = this.externalDeflectionLink;
        return iHashCode + (externalDeflectionLinkSettings != null ? externalDeflectionLinkSettings.hashCode() : 0);
    }

    public String toString() {
        return "DeflectionOptions(email=" + this.email + ", externalDeflectionLink=" + this.externalDeflectionLink + ")";
    }

    public DeflectionOptions(Boolean bool, ExternalDeflectionLinkSettings externalDeflectionLinkSettings) {
        this.email = bool;
        this.externalDeflectionLink = externalDeflectionLinkSettings;
    }

    public /* synthetic */ DeflectionOptions(Boolean bool, ExternalDeflectionLinkSettings externalDeflectionLinkSettings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : externalDeflectionLinkSettings);
    }

    public final Boolean getEmail() {
        return this.email;
    }

    public final ExternalDeflectionLinkSettings getExternalDeflectionLink() {
        return this.externalDeflectionLink;
    }
}
