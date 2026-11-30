package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\tR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001c\u0010&\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR\u001c\u0010)\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\t¨\u0006-"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NsfData;", "", "<init>", "()V", "allSetTitle", "", "getAllSetTitle", "()Ljava/lang/String;", "setAllSetTitle", "(Ljava/lang/String;)V", "allSetTitleAccessibility", "getAllSetTitleAccessibility", "setAllSetTitleAccessibility", "conflicts", "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConflictData;", "getConflicts", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "fullName", "getFullName", "setFullName", "header", "getHeader", "setHeader", "loading", "getLoading", "setLoading", "mainCta", "getMainCta", "setMainCta", "readyDescription", "getReadyDescription", "setReadyDescription", "readyHeader", "getReadyHeader", "setReadyHeader", "removeCta", "getRemoveCta", "setRemoveCta", "removeCtaAccessibility", "getRemoveCtaAccessibility", "setRemoveCtaAccessibility", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class NsfData {

    @NotNull
    public static final String KEY = "nsf";

    @Nullable
    private String allSetTitle;

    @Nullable
    private String allSetTitleAccessibility;

    @Nullable
    private List<ConflictData> conflicts;

    @Nullable
    private String fullName;

    @Nullable
    private String header;

    @Nullable
    private String loading;

    @Nullable
    private String mainCta;

    @Nullable
    private String readyDescription;

    @Nullable
    private String readyHeader;

    @Nullable
    private String removeCta;

    @Nullable
    private String removeCtaAccessibility;
    public static final int $stable = 8;

    @Nullable
    public final String getAllSetTitle() {
        return this.allSetTitle;
    }

    @Nullable
    public final String getAllSetTitleAccessibility() {
        return this.allSetTitleAccessibility;
    }

    @Nullable
    public final List<ConflictData> getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final String getFullName() {
        return this.fullName;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getMainCta() {
        return this.mainCta;
    }

    @Nullable
    public final String getReadyDescription() {
        return this.readyDescription;
    }

    @Nullable
    public final String getReadyHeader() {
        return this.readyHeader;
    }

    @Nullable
    public final String getRemoveCta() {
        return this.removeCta;
    }

    @Nullable
    public final String getRemoveCtaAccessibility() {
        return this.removeCtaAccessibility;
    }

    public final void setAllSetTitle(@Nullable String str) {
        this.allSetTitle = str;
    }

    public final void setAllSetTitleAccessibility(@Nullable String str) {
        this.allSetTitleAccessibility = str;
    }

    public final void setConflicts(@Nullable List<ConflictData> list) {
        this.conflicts = list;
    }

    public final void setFullName(@Nullable String str) {
        this.fullName = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setMainCta(@Nullable String str) {
        this.mainCta = str;
    }

    public final void setReadyDescription(@Nullable String str) {
        this.readyDescription = str;
    }

    public final void setReadyHeader(@Nullable String str) {
        this.readyHeader = str;
    }

    public final void setRemoveCta(@Nullable String str) {
        this.removeCta = str;
    }

    public final void setRemoveCtaAccessibility(@Nullable String str) {
        this.removeCtaAccessibility = str;
    }
}
