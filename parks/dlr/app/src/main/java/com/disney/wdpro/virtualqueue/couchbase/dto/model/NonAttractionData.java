package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NonAttractionData;", "", "<init>", "()V", "heightRestrictions", "", "getHeightRestrictions", "()Ljava/lang/String;", "setHeightRestrictions", "(Ljava/lang/String;)V", "infoLinkText", "getInfoLinkText", "setInfoLinkText", "infoLinkUrl", "getInfoLinkUrl", "setInfoLinkUrl", "locatedAt", "getLocatedAt", "setLocatedAt", "park", "getPark", "setPark", "subpark", "getSubpark", "setSubpark", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class NonAttractionData {

    @NotNull
    public static final String KEY = "nonAttractionEvent";

    @Nullable
    private String heightRestrictions;

    @Nullable
    private String infoLinkText;

    @Nullable
    private String infoLinkUrl;

    @Nullable
    private String locatedAt;

    @Nullable
    private String park;

    @Nullable
    private String subpark;
    public static final int $stable = 8;

    @Nullable
    public final String getHeightRestrictions() {
        return this.heightRestrictions;
    }

    @Nullable
    public final String getInfoLinkText() {
        return this.infoLinkText;
    }

    @Nullable
    public final String getInfoLinkUrl() {
        return this.infoLinkUrl;
    }

    @Nullable
    public final String getLocatedAt() {
        return this.locatedAt;
    }

    @Nullable
    public final String getPark() {
        return this.park;
    }

    @Nullable
    public final String getSubpark() {
        return this.subpark;
    }

    public final void setHeightRestrictions(@Nullable String str) {
        this.heightRestrictions = str;
    }

    public final void setInfoLinkText(@Nullable String str) {
        this.infoLinkText = str;
    }

    public final void setInfoLinkUrl(@Nullable String str) {
        this.infoLinkUrl = str;
    }

    public final void setLocatedAt(@Nullable String str) {
        this.locatedAt = str;
    }

    public final void setPark(@Nullable String str) {
        this.park = str;
    }

    public final void setSubpark(@Nullable String str) {
        this.subpark = str;
    }
}
