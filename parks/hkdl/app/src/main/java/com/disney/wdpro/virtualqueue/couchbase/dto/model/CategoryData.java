package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CategoryData;", "", "<init>", "()V", "categoryContentId", "", "getCategoryContentId", "()Ljava/lang/String;", "setCategoryContentId", "(Ljava/lang/String;)V", DetailData.KEY, "getDetail", "setDetail", "title", "getTitle", "setTitle", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CategoryData {
    public static final String HUB_CATEGORY_KEY = "hubCategory";
    public static final String KEY = "queueCategory";
    private String categoryContentId;
    private String detail;
    private String title;
    public static final int $stable = 8;

    public final String getCategoryContentId() {
        return this.categoryContentId;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCategoryContentId(String str) {
        this.categoryContentId = str;
    }

    public final void setDetail(String str) {
        this.detail = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
