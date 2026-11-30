package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\t¨\u0006-"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData;", "", "<init>", "()V", "footerBullet1", "", "getFooterBullet1", "()Ljava/lang/String;", "setFooterBullet1", "(Ljava/lang/String;)V", "footerBullet2", "getFooterBullet2", "setFooterBullet2", "footerTitle", "getFooterTitle", "setFooterTitle", "header", "getHeader", "setHeader", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData$ConfirmationIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData$ConfirmationIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData$ConfirmationIcons;)V", "loading", "getLoading", "setLoading", "mainCta", "getMainCta", "setMainCta", "returnTimeAllDay", "getReturnTimeAllDay", "setReturnTimeAllDay", "returnTimeWithinHours", "getReturnTimeWithinHours", "setReturnTimeWithinHours", "returnTimeWithinMinutes", "getReturnTimeWithinMinutes", "setReturnTimeWithinMinutes", "returnTimeWithinNextHour", "getReturnTimeWithinNextHour", "setReturnTimeWithinNextHour", "ConfirmationIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ConfirmationData {

    @NotNull
    public static final String KEY = "confirmation";

    @Nullable
    private String footerBullet1;

    @Nullable
    private String footerBullet2;

    @Nullable
    private String footerTitle;

    @Nullable
    private String header;

    @NotNull
    private ConfirmationIcons icons = new ConfirmationIcons();

    @Nullable
    private String loading;

    @Nullable
    private String mainCta;

    @Nullable
    private String returnTimeAllDay;

    @Nullable
    private String returnTimeWithinHours;

    @Nullable
    private String returnTimeWithinMinutes;

    @Nullable
    private String returnTimeWithinNextHour;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData$ConfirmationIcons;", "", "<init>", "()V", "footerBullet1Icon", "", "getFooterBullet1Icon", "()Ljava/lang/String;", "setFooterBullet1Icon", "(Ljava/lang/String;)V", "footerBullet2Icon", "getFooterBullet2Icon", "setFooterBullet2Icon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class ConfirmationIcons {
        public static final int $stable = 8;

        @Nullable
        private String footerBullet1Icon;

        @Nullable
        private String footerBullet2Icon;

        @Nullable
        public final String getFooterBullet1Icon() {
            return this.footerBullet1Icon;
        }

        @Nullable
        public final String getFooterBullet2Icon() {
            return this.footerBullet2Icon;
        }

        public final void setFooterBullet1Icon(@Nullable String str) {
            this.footerBullet1Icon = str;
        }

        public final void setFooterBullet2Icon(@Nullable String str) {
            this.footerBullet2Icon = str;
        }
    }

    @Nullable
    public final String getFooterBullet1() {
        return this.footerBullet1;
    }

    @Nullable
    public final String getFooterBullet2() {
        return this.footerBullet2;
    }

    @Nullable
    public final String getFooterTitle() {
        return this.footerTitle;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final ConfirmationIcons getIcons() {
        return this.icons;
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
    public final String getReturnTimeAllDay() {
        return this.returnTimeAllDay;
    }

    @Nullable
    public final String getReturnTimeWithinHours() {
        return this.returnTimeWithinHours;
    }

    @Nullable
    public final String getReturnTimeWithinMinutes() {
        return this.returnTimeWithinMinutes;
    }

    @Nullable
    public final String getReturnTimeWithinNextHour() {
        return this.returnTimeWithinNextHour;
    }

    public final void setFooterBullet1(@Nullable String str) {
        this.footerBullet1 = str;
    }

    public final void setFooterBullet2(@Nullable String str) {
        this.footerBullet2 = str;
    }

    public final void setFooterTitle(@Nullable String str) {
        this.footerTitle = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setIcons(@NotNull ConfirmationIcons confirmationIcons) {
        Intrinsics.checkNotNullParameter(confirmationIcons, "<set-?>");
        this.icons = confirmationIcons;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setMainCta(@Nullable String str) {
        this.mainCta = str;
    }

    public final void setReturnTimeAllDay(@Nullable String str) {
        this.returnTimeAllDay = str;
    }

    public final void setReturnTimeWithinHours(@Nullable String str) {
        this.returnTimeWithinHours = str;
    }

    public final void setReturnTimeWithinMinutes(@Nullable String str) {
        this.returnTimeWithinMinutes = str;
    }

    public final void setReturnTimeWithinNextHour(@Nullable String str) {
        this.returnTimeWithinNextHour = str;
    }
}
