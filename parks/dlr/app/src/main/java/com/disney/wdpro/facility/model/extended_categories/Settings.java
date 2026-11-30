package com.disney.wdpro.facility.model.extended_categories;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facility/model/extended_categories/Settings;", "", "fitPins", "", "listToggle", "<init>", "(ZZ)V", "getFitPins", "()Z", "getListToggle", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Settings {
    private final boolean fitPins;
    private final boolean listToggle;

    public Settings(@JsonProperty("fitPins") boolean z, @JsonProperty("listToggle") boolean z2) {
        this.fitPins = z;
        this.listToggle = z2;
    }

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

    @NotNull
    public final Settings copy(@JsonProperty("fitPins") boolean fitPins, @JsonProperty("listToggle") boolean listToggle) {
        return new Settings(fitPins, listToggle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Settings)) {
            return false;
        }
        Settings settings = (Settings) other;
        return this.fitPins == settings.fitPins && this.listToggle == settings.listToggle;
    }

    public final boolean getFitPins() {
        return this.fitPins;
    }

    public final boolean getListToggle() {
        return this.listToggle;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.fitPins) * 31) + Boolean.hashCode(this.listToggle);
    }

    @NotNull
    public String toString() {
        return "Settings(fitPins=" + this.fitPins + ", listToggle=" + this.listToggle + ")";
    }
}
