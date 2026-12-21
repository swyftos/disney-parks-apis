package co.ujet.android.commons.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExternalDeflectionLinkSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lco/ujet/android/commons/domain/ExternalDeflectionLinkSettings;", "", "enabled", "", "deflectionLinkRendered", "", "Lco/ujet/android/commons/domain/ExternalDeflectionLink;", "(Ljava/lang/Boolean;Ljava/util/List;)V", "getDeflectionLinkRendered", "()Ljava/util/List;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lco/ujet/android/commons/domain/ExternalDeflectionLinkSettings;", "equals", "other", "hashCode", "", "toString", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ExternalDeflectionLinkSettings {

    @SerializedName("external_deflection_links")
    private final List<ExternalDeflectionLink> deflectionLinkRendered;

    @SerializedName("enabled")
    private final Boolean enabled;

    /* JADX WARN: Multi-variable type inference failed */
    public ExternalDeflectionLinkSettings() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExternalDeflectionLinkSettings copy$default(ExternalDeflectionLinkSettings externalDeflectionLinkSettings, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = externalDeflectionLinkSettings.enabled;
        }
        if ((i & 2) != 0) {
            list = externalDeflectionLinkSettings.deflectionLinkRendered;
        }
        return externalDeflectionLinkSettings.copy(bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final List<ExternalDeflectionLink> component2() {
        return this.deflectionLinkRendered;
    }

    public final ExternalDeflectionLinkSettings copy(Boolean enabled, List<ExternalDeflectionLink> deflectionLinkRendered) {
        return new ExternalDeflectionLinkSettings(enabled, deflectionLinkRendered);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalDeflectionLinkSettings)) {
            return false;
        }
        ExternalDeflectionLinkSettings externalDeflectionLinkSettings = (ExternalDeflectionLinkSettings) other;
        return Intrinsics.areEqual(this.enabled, externalDeflectionLinkSettings.enabled) && Intrinsics.areEqual(this.deflectionLinkRendered, externalDeflectionLinkSettings.deflectionLinkRendered);
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<ExternalDeflectionLink> list = this.deflectionLinkRendered;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ExternalDeflectionLinkSettings(enabled=" + this.enabled + ", deflectionLinkRendered=" + this.deflectionLinkRendered + ")";
    }

    public ExternalDeflectionLinkSettings(Boolean bool, List<ExternalDeflectionLink> list) {
        this.enabled = bool;
        this.deflectionLinkRendered = list;
    }

    public /* synthetic */ ExternalDeflectionLinkSettings(Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : list);
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final List<ExternalDeflectionLink> getDeflectionLinkRendered() {
        return this.deflectionLinkRendered;
    }
}
