package com.disney.wdpro.analytics;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestFacingErrorLogging.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0002#$B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eJ\u0006\u0010\u001f\u001a\u00020\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/analytics/GuestFacingErrorEvent;", "", "errorDescription", "", GuestFacingErrorEvent.ATTRIBUTE_SCREEN_NAME_KEY, GuestFacingErrorEvent.ATTRIBUTE_DISPLAY_TYPE_KEY, "Lcom/disney/wdpro/analytics/GuestFacingErrorEvent$DisplayType;", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, GuestFacingErrorEvent.ATTRIBUTE_ERROR_INFO, "conversationID", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/GuestFacingErrorEvent$DisplayType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConversationID", "()Ljava/lang/String;", "getDisplayType", "()Lcom/disney/wdpro/analytics/GuestFacingErrorEvent$DisplayType;", "getErrorCategory", "getErrorDescription", "getErrorInfo", "getScreenName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "getEventAttributes", "", "getEventType", "hashCode", "", "toString", "Companion", "DisplayType", "analytics_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class GuestFacingErrorEvent {
    public static final String ATTRIBUTE_CONVERSATION_ID = "conversationID";
    public static final String ATTRIBUTE_DISPLAY_TYPE_KEY = "displayType";
    public static final String ATTRIBUTE_ERROR_CATEGORY_KEY = "errorCategory";
    public static final String ATTRIBUTE_ERROR_DESCRIPTION_KEY = "errorDescription";
    public static final String ATTRIBUTE_ERROR_INFO = "errorInfo";
    public static final String ATTRIBUTE_SCREEN_NAME_KEY = "screenName";
    private static final String EVENT_TYPE = "Guest_Facing_Error";
    private static final String MODULE_EVENT_BANNER_NAME = "BannerError";
    private static final String MODULE_EVENT_SCREEN_NAME = "ScreenError";
    private final String conversationID;
    private final DisplayType displayType;
    private final String errorCategory;
    private final String errorDescription;
    private final String errorInfo;
    private final String screenName;

    public static /* synthetic */ GuestFacingErrorEvent copy$default(GuestFacingErrorEvent guestFacingErrorEvent, String str, String str2, DisplayType displayType, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestFacingErrorEvent.errorDescription;
        }
        if ((i & 2) != 0) {
            str2 = guestFacingErrorEvent.screenName;
        }
        if ((i & 4) != 0) {
            displayType = guestFacingErrorEvent.displayType;
        }
        if ((i & 8) != 0) {
            str3 = guestFacingErrorEvent.errorCategory;
        }
        if ((i & 16) != 0) {
            str4 = guestFacingErrorEvent.errorInfo;
        }
        if ((i & 32) != 0) {
            str5 = guestFacingErrorEvent.conversationID;
        }
        String str6 = str4;
        String str7 = str5;
        return guestFacingErrorEvent.copy(str, str2, displayType, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorInfo() {
        return this.errorInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConversationID() {
        return this.conversationID;
    }

    public final GuestFacingErrorEvent copy(String errorDescription, String screenName, DisplayType displayType, String errorCategory, String errorInfo, String conversationID) {
        Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
        Intrinsics.checkNotNullParameter(screenName, ATTRIBUTE_SCREEN_NAME_KEY);
        Intrinsics.checkNotNullParameter(displayType, ATTRIBUTE_DISPLAY_TYPE_KEY);
        Intrinsics.checkNotNullParameter(errorCategory, ATTRIBUTE_ERROR_CATEGORY_KEY);
        return new GuestFacingErrorEvent(errorDescription, screenName, displayType, errorCategory, errorInfo, conversationID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestFacingErrorEvent)) {
            return false;
        }
        GuestFacingErrorEvent guestFacingErrorEvent = (GuestFacingErrorEvent) other;
        return Intrinsics.areEqual(this.errorDescription, guestFacingErrorEvent.errorDescription) && Intrinsics.areEqual(this.screenName, guestFacingErrorEvent.screenName) && this.displayType == guestFacingErrorEvent.displayType && Intrinsics.areEqual(this.errorCategory, guestFacingErrorEvent.errorCategory) && Intrinsics.areEqual(this.errorInfo, guestFacingErrorEvent.errorInfo) && Intrinsics.areEqual(this.conversationID, guestFacingErrorEvent.conversationID);
    }

    public int hashCode() {
        int iHashCode = ((((((this.errorDescription.hashCode() * 31) + this.screenName.hashCode()) * 31) + this.displayType.hashCode()) * 31) + this.errorCategory.hashCode()) * 31;
        String str = this.errorInfo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.conversationID;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GuestFacingErrorEvent(errorDescription=" + this.errorDescription + ", screenName=" + this.screenName + ", displayType=" + this.displayType + ", errorCategory=" + this.errorCategory + ", errorInfo=" + this.errorInfo + ", conversationID=" + this.conversationID + ')';
    }

    public GuestFacingErrorEvent(String str, String str2, DisplayType displayType, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "errorDescription");
        Intrinsics.checkNotNullParameter(str2, ATTRIBUTE_SCREEN_NAME_KEY);
        Intrinsics.checkNotNullParameter(displayType, ATTRIBUTE_DISPLAY_TYPE_KEY);
        Intrinsics.checkNotNullParameter(str3, ATTRIBUTE_ERROR_CATEGORY_KEY);
        this.errorDescription = str;
        this.screenName = str2;
        this.displayType = displayType;
        this.errorCategory = str3;
        this.errorInfo = str4;
        this.conversationID = str5;
    }

    public /* synthetic */ GuestFacingErrorEvent(String str, String str2, DisplayType displayType, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, displayType, str3, str4, (i & 32) != 0 ? null : str5);
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    public final String getErrorCategory() {
        return this.errorCategory;
    }

    public final String getErrorInfo() {
        return this.errorInfo;
    }

    public final String getConversationID() {
        return this.conversationID;
    }

    /* JADX INFO: compiled from: GuestFacingErrorLogging.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/analytics/GuestFacingErrorEvent$DisplayType;", "", "name", "", "(Ljava/lang/String;ILjava/lang/String;)V", "SCREEN", "BANNER", "analytics_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum DisplayType {
        SCREEN(GuestFacingErrorEvent.MODULE_EVENT_SCREEN_NAME),
        BANNER(GuestFacingErrorEvent.MODULE_EVENT_BANNER_NAME);

        DisplayType(String str) {
        }
    }

    public final Map<String, String> getEventAttributes() {
        HashMap map = new HashMap();
        map.put("errorDescription", this.errorDescription);
        map.put(ATTRIBUTE_SCREEN_NAME_KEY, this.screenName);
        map.put(ATTRIBUTE_DISPLAY_TYPE_KEY, this.displayType.name());
        map.put(ATTRIBUTE_ERROR_CATEGORY_KEY, this.errorCategory);
        String str = this.errorInfo;
        if (str != null && str.length() != 0) {
            map.put(ATTRIBUTE_ERROR_INFO, this.errorInfo);
        }
        String str2 = this.conversationID;
        if (str2 != null && str2.length() != 0) {
            map.put("conversationID", this.conversationID);
        }
        return map;
    }

    public final String getEventType() {
        return EVENT_TYPE;
    }
}
