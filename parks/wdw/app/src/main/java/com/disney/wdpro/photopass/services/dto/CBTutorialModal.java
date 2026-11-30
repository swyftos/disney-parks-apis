package com.disney.wdpro.photopass.services.dto;

import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010)\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\nHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00060"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBTutorialModal;", "", "alignment", "", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "body", "Lcom/disney/wdpro/photopass/services/dto/CBText;", DineConstants.DEEP_LINK_PARAMETER_ID, "order", "", "timing", "Lcom/disney/wdpro/photopass/services/dto/CBTiming;", "topIcon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", DineCrashHelper.DINE_RESERVATION_TYPE, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/photopass/services/dto/CBTiming;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;)V", "getAlignment", "()Ljava/lang/String;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getBody", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getId", "getOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTiming", "()Lcom/disney/wdpro/photopass/services/dto/CBTiming;", "getTopIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/photopass/services/dto/CBTiming;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;)Lcom/disney/wdpro/photopass/services/dto/CBTutorialModal;", "equals", "", "other", "hashCode", "toString", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CBTutorialModal {

    @Nullable
    private final String alignment;

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBText body;

    @Nullable
    private final String id;

    @Nullable
    private final Integer order;

    @Nullable
    private final CBTiming timing;

    @Nullable
    private final CBMedia topIcon;

    @Nullable
    private final String type;

    @JsonCreator
    public CBTutorialModal() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CBTutorialModal copy$default(CBTutorialModal cBTutorialModal, String str, CBAnalytics cBAnalytics, CBText cBText, String str2, Integer num, CBTiming cBTiming, CBMedia cBMedia, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBTutorialModal.alignment;
        }
        if ((i & 2) != 0) {
            cBAnalytics = cBTutorialModal.analytics;
        }
        if ((i & 4) != 0) {
            cBText = cBTutorialModal.body;
        }
        if ((i & 8) != 0) {
            str2 = cBTutorialModal.id;
        }
        if ((i & 16) != 0) {
            num = cBTutorialModal.order;
        }
        if ((i & 32) != 0) {
            cBTiming = cBTutorialModal.timing;
        }
        if ((i & 64) != 0) {
            cBMedia = cBTutorialModal.topIcon;
        }
        if ((i & 128) != 0) {
            str3 = cBTutorialModal.type;
        }
        CBMedia cBMedia2 = cBMedia;
        String str4 = str3;
        Integer num2 = num;
        CBTiming cBTiming2 = cBTiming;
        return cBTutorialModal.copy(str, cBAnalytics, cBText, str2, num2, cBTiming2, cBMedia2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlignment() {
        return this.alignment;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBTiming getTiming() {
        return this.timing;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBMedia getTopIcon() {
        return this.topIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final CBTutorialModal copy(@JsonProperty("alignment") @Nullable String alignment, @JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("body") @Nullable CBText body, @JsonProperty(DineConstants.DEEP_LINK_PARAMETER_ID) @Nullable String id, @JsonProperty("order") @Nullable Integer order, @JsonProperty("timing") @Nullable CBTiming timing, @JsonProperty("topIcon") @Nullable CBMedia topIcon, @JsonProperty(DineCrashHelper.DINE_RESERVATION_TYPE) @Nullable String type) {
        return new CBTutorialModal(alignment, analytics, body, id, order, timing, topIcon, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBTutorialModal)) {
            return false;
        }
        CBTutorialModal cBTutorialModal = (CBTutorialModal) other;
        return Intrinsics.areEqual(this.alignment, cBTutorialModal.alignment) && Intrinsics.areEqual(this.analytics, cBTutorialModal.analytics) && Intrinsics.areEqual(this.body, cBTutorialModal.body) && Intrinsics.areEqual(this.id, cBTutorialModal.id) && Intrinsics.areEqual(this.order, cBTutorialModal.order) && Intrinsics.areEqual(this.timing, cBTutorialModal.timing) && Intrinsics.areEqual(this.topIcon, cBTutorialModal.topIcon) && Intrinsics.areEqual(this.type, cBTutorialModal.type);
    }

    @Nullable
    public final String getAlignment() {
        return this.alignment;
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
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Integer getOrder() {
        return this.order;
    }

    @Nullable
    public final CBTiming getTiming() {
        return this.timing;
    }

    @Nullable
    public final CBMedia getTopIcon() {
        return this.topIcon;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.alignment;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText = this.body;
        int iHashCode3 = (iHashCode2 + (cBText == null ? 0 : cBText.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.order;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        CBTiming cBTiming = this.timing;
        int iHashCode6 = (iHashCode5 + (cBTiming == null ? 0 : cBTiming.hashCode())) * 31;
        CBMedia cBMedia = this.topIcon;
        int iHashCode7 = (iHashCode6 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        String str3 = this.type;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBTutorialModal(alignment=" + this.alignment + ", analytics=" + this.analytics + ", body=" + this.body + ", id=" + this.id + ", order=" + this.order + ", timing=" + this.timing + ", topIcon=" + this.topIcon + ", type=" + this.type + ")";
    }

    @JsonCreator
    public CBTutorialModal(@JsonProperty("alignment") @Nullable String str, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("body") @Nullable CBText cBText, @JsonProperty(DineConstants.DEEP_LINK_PARAMETER_ID) @Nullable String str2, @JsonProperty("order") @Nullable Integer num, @JsonProperty("timing") @Nullable CBTiming cBTiming, @JsonProperty("topIcon") @Nullable CBMedia cBMedia, @JsonProperty(DineCrashHelper.DINE_RESERVATION_TYPE) @Nullable String str3) {
        this.alignment = str;
        this.analytics = cBAnalytics;
        this.body = cBText;
        this.id = str2;
        this.order = num;
        this.timing = cBTiming;
        this.topIcon = cBMedia;
        this.type = str3;
    }

    public /* synthetic */ CBTutorialModal(String str, CBAnalytics cBAnalytics, CBText cBText, String str2, Integer num, CBTiming cBTiming, CBMedia cBMedia, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cBAnalytics, (i & 4) != 0 ? null : cBText, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : cBTiming, (i & 64) != 0 ? null : cBMedia, (i & 128) != 0 ? null : str3);
    }
}
