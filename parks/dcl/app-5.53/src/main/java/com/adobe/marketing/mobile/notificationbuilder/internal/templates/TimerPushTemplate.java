package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.adobe.marketing.mobile.util.TimeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TimerPushTemplate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "data", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "alternateBody", "", "getAlternateBody$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "alternateExpandedBody", "getAlternateExpandedBody$notificationbuilder_phoneRelease", "alternateImage", "getAlternateImage$notificationbuilder_phoneRelease", "alternateTitle", "getAlternateTitle$notificationbuilder_phoneRelease", "expiryTime", "", "getExpiryTime$notificationbuilder_phoneRelease", "()J", "timerColor", "getTimerColor$notificationbuilder_phoneRelease", "timerContent", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate$TimerContent;", "getTimerContent$notificationbuilder_phoneRelease", "()Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate$TimerContent;", "extractExpiryTime", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)Ljava/lang/Long;", "isExpired", "", "isExpired$notificationbuilder_phoneRelease", "TimerContent", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nTimerPushTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class TimerPushTemplate extends AEPPushTemplate {
    private final String alternateBody;
    private final String alternateExpandedBody;
    private final String alternateImage;
    private final String alternateTitle;
    private final long expiryTime;
    private final String timerColor;
    private final TimerContent timerContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerPushTemplate(NotificationData notificationData) {
        TimerContent timerContent;
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, "data");
        String requiredString = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.TimerKeys.ALTERNATE_TITLE);
        this.alternateTitle = requiredString;
        Long lExtractExpiryTime = extractExpiryTime(notificationData);
        this.expiryTime = lExtractExpiryTime != null ? lExtractExpiryTime.longValue() : 0L;
        String string = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TimerKeys.ALTERNATE_BODY);
        this.alternateBody = string;
        String string2 = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TimerKeys.ALTERNATE_EXPANDED_BODY);
        this.alternateExpandedBody = string2;
        String string3 = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TimerKeys.ALTERNATE_IMAGE);
        this.alternateImage = string3;
        this.timerColor = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TimerKeys.TIMER_COLOR);
        if (isExpired$notificationbuilder_phoneRelease()) {
            timerContent = new TimerContent(requiredString, string, string2, string3);
        } else {
            timerContent = new TimerContent(getTitle$notificationbuilder_phoneRelease(), getBody$notificationbuilder_phoneRelease(), getExpandedBodyText(), getImageUrl());
        }
        this.timerContent = timerContent;
    }

    /* JADX INFO: compiled from: TimerPushTemplate.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate$TimerContent;", "", "title", "", "body", "expandedBody", "imageUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getExpandedBody", "getImageUrl", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class TimerContent {
        private final String body;
        private final String expandedBody;
        private final String imageUrl;
        private final String title;

        public static /* synthetic */ TimerContent copy$default(TimerContent timerContent, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerContent.title;
            }
            if ((i & 2) != 0) {
                str2 = timerContent.body;
            }
            if ((i & 4) != 0) {
                str3 = timerContent.expandedBody;
            }
            if ((i & 8) != 0) {
                str4 = timerContent.imageUrl;
            }
            return timerContent.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExpandedBody() {
            return this.expandedBody;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final TimerContent copy(String title, String body, String expandedBody, String imageUrl) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new TimerContent(title, body, expandedBody, imageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerContent)) {
                return false;
            }
            TimerContent timerContent = (TimerContent) other;
            return Intrinsics.areEqual(this.title, timerContent.title) && Intrinsics.areEqual(this.body, timerContent.body) && Intrinsics.areEqual(this.expandedBody, timerContent.expandedBody) && Intrinsics.areEqual(this.imageUrl, timerContent.imageUrl);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.body;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.expandedBody;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.imageUrl;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "TimerContent(title=" + this.title + ", body=" + this.body + ", expandedBody=" + this.expandedBody + ", imageUrl=" + this.imageUrl + ')';
        }

        public TimerContent(String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, "title");
            this.title = str;
            this.body = str2;
            this.expandedBody = str3;
            this.imageUrl = str4;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getExpandedBody() {
            return this.expandedBody;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }
    }

    /* JADX INFO: renamed from: getAlternateTitle$notificationbuilder_phoneRelease, reason: from getter */
    public final String getAlternateTitle() {
        return this.alternateTitle;
    }

    /* JADX INFO: renamed from: getAlternateBody$notificationbuilder_phoneRelease, reason: from getter */
    public final String getAlternateBody() {
        return this.alternateBody;
    }

    /* JADX INFO: renamed from: getAlternateExpandedBody$notificationbuilder_phoneRelease, reason: from getter */
    public final String getAlternateExpandedBody() {
        return this.alternateExpandedBody;
    }

    /* JADX INFO: renamed from: getAlternateImage$notificationbuilder_phoneRelease, reason: from getter */
    public final String getAlternateImage() {
        return this.alternateImage;
    }

    /* JADX INFO: renamed from: getTimerColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getTimerColor() {
        return this.timerColor;
    }

    /* JADX INFO: renamed from: getExpiryTime$notificationbuilder_phoneRelease, reason: from getter */
    public final long getExpiryTime() {
        return this.expiryTime;
    }

    /* JADX INFO: renamed from: getTimerContent$notificationbuilder_phoneRelease, reason: from getter */
    public final TimerContent getTimerContent() {
        return this.timerContent;
    }

    public final boolean isExpired$notificationbuilder_phoneRelease() {
        return TimeUtils.getUnixTimeInSeconds() > this.expiryTime;
    }

    private final Long extractExpiryTime(NotificationData data) {
        String string = data.getString(PushTemplateConstants.PushPayloadKeys.TimerKeys.TIMER_DURATION);
        Long longOrNull = string != null ? StringsKt.toLongOrNull(string) : null;
        String string2 = data.getString(PushTemplateConstants.PushPayloadKeys.TimerKeys.TIMER_END_TIME);
        Long longOrNull2 = string2 != null ? StringsKt.toLongOrNull(string2) : null;
        if (longOrNull != null) {
            return Long.valueOf(TimeUtils.getUnixTimeInSeconds() + longOrNull.longValue());
        }
        if (longOrNull2 == null) {
            return null;
        }
        return longOrNull2;
    }
}
