package com.disney.wdpro.facility.model.extended_categories;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: Settings.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facility/model/extended_categories/Settings;", "", "fitPins", "", "listToggle", "(ZZ)V", "getFitPins", "()Z", "getListToggle", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Settings {
    private final boolean fitPins;
    private final boolean listToggle;

    public static /* synthetic */ Settings copy$default(Settings settings, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = settings.fitPins;
        }
        if ((i & 2) != 0) {
            z2 = settings.listToggle;
        }
        return settings.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFitPins() {
        return this.fitPins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getListToggle() {
        return this.listToggle;
    }

    public final Settings copy(@JsonProperty("fitPins") boolean fitPins, @JsonProperty("listToggle") boolean listToggle) {
        return new Settings(fitPins, listToggle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Settings)) {
            return false;
        }
        Settings settings = (Settings) other;
        return this.fitPins == settings.fitPins && this.listToggle == settings.listToggle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z = this.fitPins;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.listToggle;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "Settings(fitPins=" + this.fitPins + ", listToggle=" + this.listToggle + ')';
    }

    public Settings(@JsonProperty("fitPins") boolean z, @JsonProperty("listToggle") boolean z2) {
        this.fitPins = z;
        this.listToggle = z2;
    }

    public final boolean getFitPins() {
        return this.fitPins;
    }

    public final boolean getListToggle() {
        return this.listToggle;
    }
}
