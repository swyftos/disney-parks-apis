package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCloseCta;", "Ljava/io/Serializable;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBMedia;)V", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBCloseCta implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBMedia icon;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBCloseCta() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBCloseCta copy$default(CBCloseCta cBCloseCta, CBAnalytics cBAnalytics, CBMedia cBMedia, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAnalytics = cBCloseCta.analytics;
        }
        if ((i & 2) != 0) {
            cBMedia = cBCloseCta.icon;
        }
        return cBCloseCta.copy(cBAnalytics, cBMedia);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @NotNull
    public final CBCloseCta copy(@JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("icon") @Nullable CBMedia icon) {
        return new CBCloseCta(analytics, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBCloseCta)) {
            return false;
        }
        CBCloseCta cBCloseCta = (CBCloseCta) other;
        return Intrinsics.areEqual(this.analytics, cBCloseCta.analytics) && Intrinsics.areEqual(this.icon, cBCloseCta.icon);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    public int hashCode() {
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode = (cBAnalytics == null ? 0 : cBAnalytics.hashCode()) * 31;
        CBMedia cBMedia = this.icon;
        return iHashCode + (cBMedia != null ? cBMedia.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBCloseCta(analytics=" + this.analytics + ", icon=" + this.icon + ")";
    }

    @JsonCreator
    public CBCloseCta(@JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("icon") @Nullable CBMedia cBMedia) {
        this.analytics = cBAnalytics;
        this.icon = cBMedia;
    }

    public /* synthetic */ CBCloseCta(CBAnalytics cBAnalytics, CBMedia cBMedia, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAnalytics, (i & 2) != 0 ? null : cBMedia);
    }
}
