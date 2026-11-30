package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002CDB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\t¨\u0006E"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData;", "", "<init>", "()V", "bluetoothCta", "", "getBluetoothCta", "()Ljava/lang/String;", "setBluetoothCta", "(Ljava/lang/String;)V", "bluetoothDetail", "getBluetoothDetail", "setBluetoothDetail", "emptyCta", "getEmptyCta", "setEmptyCta", "emptyDetail", "getEmptyDetail", "setEmptyDetail", "errorGeneralDetail", "getErrorGeneralDetail", "setErrorGeneralDetail", "errorGeneralTitle", "getErrorGeneralTitle", "setErrorGeneralTitle", "errorQueueClosed", "getErrorQueueClosed", "setErrorQueueClosed", "errorQueuePaused", "getErrorQueuePaused", "setErrorQueuePaused", "header", "getHeader", "setHeader", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData$MyLinesIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData$MyLinesIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData$MyLinesIcons;)V", "joinAccessibility", "getJoinAccessibility", "setJoinAccessibility", "lastUpdatedDateFormat", "getLastUpdatedDateFormat", "setLastUpdatedDateFormat", "loading", "getLoading", "setLoading", "loadingAccessibility", "getLoadingAccessibility", "setLoadingAccessibility", "loadingLastUpdated", "getLoadingLastUpdated", "setLoadingLastUpdated", "locationCta", "getLocationCta", "setLocationCta", "locationDetail", "getLocationDetail", "setLocationDetail", "notificationCta", "getNotificationCta", "setNotificationCta", "notificationDetail", "getNotificationDetail", "setNotificationDetail", "MyLinesIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class MyLinesData {

    @NotNull
    public static final String KEY = "myLines";

    @Nullable
    private String bluetoothCta;

    @Nullable
    private String bluetoothDetail;

    @Nullable
    private String emptyCta;

    @Nullable
    private String emptyDetail;

    @Nullable
    private String errorGeneralDetail;

    @Nullable
    private String errorGeneralTitle;

    @Nullable
    private String errorQueueClosed;

    @Nullable
    private String errorQueuePaused;

    @Nullable
    private String header;

    @NotNull
    private MyLinesIcons icons = new MyLinesIcons();

    @Nullable
    private String joinAccessibility;

    @Nullable
    private String lastUpdatedDateFormat;

    @Nullable
    private String loading;

    @Nullable
    private String loadingAccessibility;

    @Nullable
    private String loadingLastUpdated;

    @Nullable
    private String locationCta;

    @Nullable
    private String locationDetail;

    @Nullable
    private String notificationCta;

    @Nullable
    private String notificationDetail;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData$MyLinesIcons;", "", "<init>", "()V", "bluetoothIcon", "", "getBluetoothIcon", "()Ljava/lang/String;", "setBluetoothIcon", "(Ljava/lang/String;)V", "headerAddIcon", "getHeaderAddIcon", "setHeaderAddIcon", "locationIcon", "getLocationIcon", "setLocationIcon", "notificationIcon", "getNotificationIcon", "setNotificationIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class MyLinesIcons {
        public static final int $stable = 8;

        @Nullable
        private String bluetoothIcon;

        @Nullable
        private String headerAddIcon;

        @Nullable
        private String locationIcon;

        @Nullable
        private String notificationIcon;

        @Nullable
        public final String getBluetoothIcon() {
            return this.bluetoothIcon;
        }

        @Nullable
        public final String getHeaderAddIcon() {
            return this.headerAddIcon;
        }

        @Nullable
        public final String getLocationIcon() {
            return this.locationIcon;
        }

        @Nullable
        public final String getNotificationIcon() {
            return this.notificationIcon;
        }

        public final void setBluetoothIcon(@Nullable String str) {
            this.bluetoothIcon = str;
        }

        public final void setHeaderAddIcon(@Nullable String str) {
            this.headerAddIcon = str;
        }

        public final void setLocationIcon(@Nullable String str) {
            this.locationIcon = str;
        }

        public final void setNotificationIcon(@Nullable String str) {
            this.notificationIcon = str;
        }
    }

    @Nullable
    public final String getBluetoothCta() {
        return this.bluetoothCta;
    }

    @Nullable
    public final String getBluetoothDetail() {
        return this.bluetoothDetail;
    }

    @Nullable
    public final String getEmptyCta() {
        return this.emptyCta;
    }

    @Nullable
    public final String getEmptyDetail() {
        return this.emptyDetail;
    }

    @Nullable
    public final String getErrorGeneralDetail() {
        return this.errorGeneralDetail;
    }

    @Nullable
    public final String getErrorGeneralTitle() {
        return this.errorGeneralTitle;
    }

    @Nullable
    public final String getErrorQueueClosed() {
        return this.errorQueueClosed;
    }

    @Nullable
    public final String getErrorQueuePaused() {
        return this.errorQueuePaused;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final MyLinesIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final String getJoinAccessibility() {
        return this.joinAccessibility;
    }

    @Nullable
    public final String getLastUpdatedDateFormat() {
        return this.lastUpdatedDateFormat;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getLoadingAccessibility() {
        return this.loadingAccessibility;
    }

    @Nullable
    public final String getLoadingLastUpdated() {
        return this.loadingLastUpdated;
    }

    @Nullable
    public final String getLocationCta() {
        return this.locationCta;
    }

    @Nullable
    public final String getLocationDetail() {
        return this.locationDetail;
    }

    @Nullable
    public final String getNotificationCta() {
        return this.notificationCta;
    }

    @Nullable
    public final String getNotificationDetail() {
        return this.notificationDetail;
    }

    public final void setBluetoothCta(@Nullable String str) {
        this.bluetoothCta = str;
    }

    public final void setBluetoothDetail(@Nullable String str) {
        this.bluetoothDetail = str;
    }

    public final void setEmptyCta(@Nullable String str) {
        this.emptyCta = str;
    }

    public final void setEmptyDetail(@Nullable String str) {
        this.emptyDetail = str;
    }

    public final void setErrorGeneralDetail(@Nullable String str) {
        this.errorGeneralDetail = str;
    }

    public final void setErrorGeneralTitle(@Nullable String str) {
        this.errorGeneralTitle = str;
    }

    public final void setErrorQueueClosed(@Nullable String str) {
        this.errorQueueClosed = str;
    }

    public final void setErrorQueuePaused(@Nullable String str) {
        this.errorQueuePaused = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setIcons(@NotNull MyLinesIcons myLinesIcons) {
        Intrinsics.checkNotNullParameter(myLinesIcons, "<set-?>");
        this.icons = myLinesIcons;
    }

    public final void setJoinAccessibility(@Nullable String str) {
        this.joinAccessibility = str;
    }

    public final void setLastUpdatedDateFormat(@Nullable String str) {
        this.lastUpdatedDateFormat = str;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setLoadingAccessibility(@Nullable String str) {
        this.loadingAccessibility = str;
    }

    public final void setLoadingLastUpdated(@Nullable String str) {
        this.loadingLastUpdated = str;
    }

    public final void setLocationCta(@Nullable String str) {
        this.locationCta = str;
    }

    public final void setLocationDetail(@Nullable String str) {
        this.locationDetail = str;
    }

    public final void setNotificationCta(@Nullable String str) {
        this.notificationCta = str;
    }

    public final void setNotificationDetail(@Nullable String str) {
        this.notificationDetail = str;
    }
}
