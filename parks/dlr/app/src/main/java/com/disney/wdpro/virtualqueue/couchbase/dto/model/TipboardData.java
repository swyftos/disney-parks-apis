package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/TipboardData;", "", "<init>", "()V", "groupDisplay", "", "getGroupDisplay", "()Ljava/lang/String;", "setGroupDisplay", "(Ljava/lang/String;)V", "groupingLinkHub", "getGroupingLinkHub", "setGroupingLinkHub", "groupingLinkSingle", "getGroupingLinkSingle", "setGroupingLinkSingle", "groupingLinkMultiple", "getGroupingLinkMultiple", "setGroupingLinkMultiple", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class TipboardData {

    @NotNull
    public static final String KEY = "tipboard";

    @Nullable
    private String groupDisplay;

    @JsonProperty("vqGroupingLink_HUB")
    @Nullable
    private String groupingLinkHub;

    @JsonProperty("vqGroupingLink_MULTIPLE")
    @Nullable
    private String groupingLinkMultiple;

    @JsonProperty("vqGroupingLink_SINGLE")
    @Nullable
    private String groupingLinkSingle;
    public static final int $stable = 8;

    @Nullable
    public final String getGroupDisplay() {
        return this.groupDisplay;
    }

    @Nullable
    public final String getGroupingLinkHub() {
        return this.groupingLinkHub;
    }

    @Nullable
    public final String getGroupingLinkMultiple() {
        return this.groupingLinkMultiple;
    }

    @Nullable
    public final String getGroupingLinkSingle() {
        return this.groupingLinkSingle;
    }

    public final void setGroupDisplay(@Nullable String str) {
        this.groupDisplay = str;
    }

    public final void setGroupingLinkHub(@Nullable String str) {
        this.groupingLinkHub = str;
    }

    public final void setGroupingLinkMultiple(@Nullable String str) {
        this.groupingLinkMultiple = str;
    }

    public final void setGroupingLinkSingle(@Nullable String str) {
        this.groupingLinkSingle = str;
    }
}
