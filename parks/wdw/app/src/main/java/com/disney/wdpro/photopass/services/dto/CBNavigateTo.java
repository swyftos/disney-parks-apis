package com.disney.wdpro.photopass.services.dto;

import com.disney.wdpro.dine.util.DineCrashHelper;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;", "Ljava/io/Serializable;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", DineCrashHelper.DINE_ERROR_LINK, "", DineCrashHelper.DINE_RESERVATION_TYPE, "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;Ljava/lang/String;)V", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getLink", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CBNavigateTo implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final String link;

    @Nullable
    private final String type;

    @JsonCreator
    public CBNavigateTo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBNavigateTo copy$default(CBNavigateTo cBNavigateTo, CBAnalytics cBAnalytics, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAnalytics = cBNavigateTo.analytics;
        }
        if ((i & 2) != 0) {
            str = cBNavigateTo.link;
        }
        if ((i & 4) != 0) {
            str2 = cBNavigateTo.type;
        }
        return cBNavigateTo.copy(cBAnalytics, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final CBNavigateTo copy(@JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty(DineCrashHelper.DINE_ERROR_LINK) @Nullable String link, @JsonProperty(DineCrashHelper.DINE_RESERVATION_TYPE) @Nullable String type) {
        return new CBNavigateTo(analytics, link, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBNavigateTo)) {
            return false;
        }
        CBNavigateTo cBNavigateTo = (CBNavigateTo) other;
        return Intrinsics.areEqual(this.analytics, cBNavigateTo.analytics) && Intrinsics.areEqual(this.link, cBNavigateTo.link) && Intrinsics.areEqual(this.type, cBNavigateTo.type);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode = (cBAnalytics == null ? 0 : cBAnalytics.hashCode()) * 31;
        String str = this.link;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBNavigateTo(analytics=" + this.analytics + ", link=" + this.link + ", type=" + this.type + ")";
    }

    @JsonCreator
    public CBNavigateTo(@JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty(DineCrashHelper.DINE_ERROR_LINK) @Nullable String str, @JsonProperty(DineCrashHelper.DINE_RESERVATION_TYPE) @Nullable String str2) {
        this.analytics = cBAnalytics;
        this.link = str;
        this.type = str2;
    }

    public /* synthetic */ CBNavigateTo(CBAnalytics cBAnalytics, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAnalytics, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }
}
