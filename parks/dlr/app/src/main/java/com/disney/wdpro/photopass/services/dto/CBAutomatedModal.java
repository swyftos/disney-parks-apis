package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "", "type", "", "body", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getType", "()Ljava/lang/String;", "getBody", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBAutomatedModal {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBText body;

    @Nullable
    private final String type;

    @JsonCreator
    public CBAutomatedModal() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBAutomatedModal copy$default(CBAutomatedModal cBAutomatedModal, String str, CBText cBText, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBAutomatedModal.type;
        }
        if ((i & 2) != 0) {
            cBText = cBAutomatedModal.body;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBAutomatedModal.analytics;
        }
        return cBAutomatedModal.copy(str, cBText, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBAutomatedModal copy(@JsonProperty("type") @Nullable String type, @JsonProperty("body") @Nullable CBText body, @JsonProperty("analytics") @Nullable CBAnalytics analytics) {
        return new CBAutomatedModal(type, body, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBAutomatedModal)) {
            return false;
        }
        CBAutomatedModal cBAutomatedModal = (CBAutomatedModal) other;
        return Intrinsics.areEqual(this.type, cBAutomatedModal.type) && Intrinsics.areEqual(this.body, cBAutomatedModal.body) && Intrinsics.areEqual(this.analytics, cBAutomatedModal.analytics);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CBText cBText = this.body;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode2 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBAutomatedModal(type=" + this.type + ", body=" + this.body + ", analytics=" + this.analytics + ")";
    }

    @JsonCreator
    public CBAutomatedModal(@JsonProperty("type") @Nullable String str, @JsonProperty("body") @Nullable CBText cBText, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics) {
        this.type = str;
        this.body = cBText;
        this.analytics = cBAnalytics;
    }

    public /* synthetic */ CBAutomatedModal(String str, CBText cBText, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBAnalytics);
    }
}
