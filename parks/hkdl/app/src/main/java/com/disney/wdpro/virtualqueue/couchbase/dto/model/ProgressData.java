package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.disney.wdpro.service.business.APIConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ProgressData;", "", "<init>", "()V", ProgressData.ANIM_URL_KEY, "", "getAnimUrl", "()Ljava/lang/String;", "setAnimUrl", "(Ljava/lang/String;)V", "barAccessibility", "getBarAccessibility", "setBarAccessibility", ProgressData.BAR_ANIM_URL_KEY, "getBarAnimUrl", "setBarAnimUrl", ProgressData.LOOP_ANIM_URL_KEY, "getLoopAnimUrl", "setLoopAnimUrl", APIConstants.JsonKeys.DESCRIPTION, "getDescription", "setDescription", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ProgressData {
    public static final String ANIM_URL_KEY = "animUrl";
    public static final String BAR_ANIM_URL_KEY = "barAnimUrl";
    public static final String KEY = "progress";
    public static final String LOOP_ANIM_URL_KEY = "loopAnimUrl";
    private String animUrl;
    private String barAccessibility;
    private String barAnimUrl;
    private String description;
    private String loopAnimUrl;
    public static final int $stable = 8;

    public final String getAnimUrl() {
        return this.animUrl;
    }

    public final String getBarAccessibility() {
        return this.barAccessibility;
    }

    public final String getBarAnimUrl() {
        return this.barAnimUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLoopAnimUrl() {
        return this.loopAnimUrl;
    }

    public final void setAnimUrl(String str) {
        this.animUrl = str;
    }

    public final void setBarAccessibility(String str) {
        this.barAccessibility = str;
    }

    public final void setBarAnimUrl(String str) {
        this.barAnimUrl = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setLoopAnimUrl(String str) {
        this.loopAnimUrl = str;
    }
}
