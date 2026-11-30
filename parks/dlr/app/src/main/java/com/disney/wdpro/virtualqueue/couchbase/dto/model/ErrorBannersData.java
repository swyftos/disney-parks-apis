package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\t¨\u0006&"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ErrorBannersData;", "", "<init>", "()V", "genericErrorMessage", "", "getGenericErrorMessage", "()Ljava/lang/String;", "setGenericErrorMessage", "(Ljava/lang/String;)V", "genericErrorTitle", "getGenericErrorTitle", "setGenericErrorTitle", "joinErrorMessage", "getJoinErrorMessage", "setJoinErrorMessage", "joinErrorTitle", "getJoinErrorTitle", "setJoinErrorTitle", "landClosedMessage", "getLandClosedMessage", "setLandClosedMessage", "landClosedTitle", "getLandClosedTitle", "setLandClosedTitle", "retryErrorMessage", "getRetryErrorMessage", "setRetryErrorMessage", "maxPartySizeExceededMessage", "getMaxPartySizeExceededMessage", "setMaxPartySizeExceededMessage", "maxPartySizeExceededTitle", "getMaxPartySizeExceededTitle", "setMaxPartySizeExceededTitle", "offline", "getOffline", "setOffline", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ErrorBannersData {

    @NotNull
    public static final String KEY = "errorBanners";

    @Nullable
    private String genericErrorMessage;

    @Nullable
    private String genericErrorTitle;

    @Nullable
    private String joinErrorMessage;

    @Nullable
    private String joinErrorTitle;

    @Nullable
    private String landClosedMessage;

    @Nullable
    private String landClosedTitle;

    @Nullable
    private String maxPartySizeExceededMessage;

    @Nullable
    private String maxPartySizeExceededTitle;

    @NotNull
    private String offline = "";

    @Nullable
    private String retryErrorMessage;
    public static final int $stable = 8;

    @Nullable
    public final String getGenericErrorMessage() {
        return this.genericErrorMessage;
    }

    @Nullable
    public final String getGenericErrorTitle() {
        return this.genericErrorTitle;
    }

    @Nullable
    public final String getJoinErrorMessage() {
        return this.joinErrorMessage;
    }

    @Nullable
    public final String getJoinErrorTitle() {
        return this.joinErrorTitle;
    }

    @Nullable
    public final String getLandClosedMessage() {
        return this.landClosedMessage;
    }

    @Nullable
    public final String getLandClosedTitle() {
        return this.landClosedTitle;
    }

    @Nullable
    public final String getMaxPartySizeExceededMessage() {
        return this.maxPartySizeExceededMessage;
    }

    @Nullable
    public final String getMaxPartySizeExceededTitle() {
        return this.maxPartySizeExceededTitle;
    }

    @NotNull
    public final String getOffline() {
        return this.offline;
    }

    @Nullable
    public final String getRetryErrorMessage() {
        return this.retryErrorMessage;
    }

    public final void setGenericErrorMessage(@Nullable String str) {
        this.genericErrorMessage = str;
    }

    public final void setGenericErrorTitle(@Nullable String str) {
        this.genericErrorTitle = str;
    }

    public final void setJoinErrorMessage(@Nullable String str) {
        this.joinErrorMessage = str;
    }

    public final void setJoinErrorTitle(@Nullable String str) {
        this.joinErrorTitle = str;
    }

    public final void setLandClosedMessage(@Nullable String str) {
        this.landClosedMessage = str;
    }

    public final void setLandClosedTitle(@Nullable String str) {
        this.landClosedTitle = str;
    }

    public final void setMaxPartySizeExceededMessage(@Nullable String str) {
        this.maxPartySizeExceededMessage = str;
    }

    public final void setMaxPartySizeExceededTitle(@Nullable String str) {
        this.maxPartySizeExceededTitle = str;
    }

    public final void setOffline(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offline = str;
    }

    public final void setRetryErrorMessage(@Nullable String str) {
        this.retryErrorMessage = str;
    }
}
