package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConflictData;", "", "<init>", "()V", DetailData.KEY, "", "getDetail", "()Ljava/lang/String;", "setDetail", "(Ljava/lang/String;)V", "detailInline", "getDetailInline", "setDetailInline", "detailWithTokens", "getDetailWithTokens", "setDetailWithTokens", "detailWithTokensInline", "getDetailWithTokensInline", "setDetailWithTokensInline", "title", "getTitle", "setTitle", "type", "getType", "setType", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ConflictData {

    @NotNull
    public static final String KEY = "conflicts";

    @Nullable
    private String detail;

    @Nullable
    private String detailInline;

    @Nullable
    private String detailWithTokens;

    @Nullable
    private String detailWithTokensInline;

    @Nullable
    private String title;

    @Nullable
    private String type;
    public static final int $stable = 8;

    @Nullable
    public final String getDetail() {
        return this.detail;
    }

    @Nullable
    public final String getDetailInline() {
        return this.detailInline;
    }

    @Nullable
    public final String getDetailWithTokens() {
        return this.detailWithTokens;
    }

    @Nullable
    public final String getDetailWithTokensInline() {
        return this.detailWithTokensInline;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final void setDetail(@Nullable String str) {
        this.detail = str;
    }

    public final void setDetailInline(@Nullable String str) {
        this.detailInline = str;
    }

    public final void setDetailWithTokens(@Nullable String str) {
        this.detailWithTokens = str;
    }

    public final void setDetailWithTokensInline(@Nullable String str) {
        this.detailWithTokensInline = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }
}
