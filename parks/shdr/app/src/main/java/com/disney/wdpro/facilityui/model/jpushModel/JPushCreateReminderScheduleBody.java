package com.disney.wdpro.facilityui.model.jpushModel;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody;", "", "registration_id", "", "deeplink", "push_list", "", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody$NotificationPushItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getRegistration_id", "()Ljava/lang/String;", "getDeeplink", "getPush_list", "()Ljava/util/List;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "NotificationPushItem", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class JPushCreateReminderScheduleBody {
    private final String deeplink;
    private final List<NotificationPushItem> push_list;
    private final String registration_id;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody$NotificationPushItem;", "", "title", "", "message", "reminderTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getReminderTime", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NotificationPushItem {
        private final String message;
        private final String reminderTime;
        private final String title;

        public NotificationPushItem(String title, String message, String reminderTime) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(reminderTime, "reminderTime");
            this.title = title;
            this.message = message;
            this.reminderTime = reminderTime;
        }

        public static /* synthetic */ NotificationPushItem copy$default(NotificationPushItem notificationPushItem, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notificationPushItem.title;
            }
            if ((i & 2) != 0) {
                str2 = notificationPushItem.message;
            }
            if ((i & 4) != 0) {
                str3 = notificationPushItem.reminderTime;
            }
            return notificationPushItem.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReminderTime() {
            return this.reminderTime;
        }

        public final NotificationPushItem copy(String title, String message, String reminderTime) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(reminderTime, "reminderTime");
            return new NotificationPushItem(title, message, reminderTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationPushItem)) {
                return false;
            }
            NotificationPushItem notificationPushItem = (NotificationPushItem) other;
            return Intrinsics.areEqual(this.title, notificationPushItem.title) && Intrinsics.areEqual(this.message, notificationPushItem.message) && Intrinsics.areEqual(this.reminderTime, notificationPushItem.reminderTime);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReminderTime() {
            return this.reminderTime;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.reminderTime.hashCode();
        }

        public String toString() {
            return "NotificationPushItem(title=" + this.title + ", message=" + this.message + ", reminderTime=" + this.reminderTime + ")";
        }
    }

    public JPushCreateReminderScheduleBody(String registration_id, String deeplink, List<NotificationPushItem> push_list) {
        Intrinsics.checkNotNullParameter(registration_id, "registration_id");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(push_list, "push_list");
        this.registration_id = registration_id;
        this.deeplink = deeplink;
        this.push_list = push_list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JPushCreateReminderScheduleBody copy$default(JPushCreateReminderScheduleBody jPushCreateReminderScheduleBody, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jPushCreateReminderScheduleBody.registration_id;
        }
        if ((i & 2) != 0) {
            str2 = jPushCreateReminderScheduleBody.deeplink;
        }
        if ((i & 4) != 0) {
            list = jPushCreateReminderScheduleBody.push_list;
        }
        return jPushCreateReminderScheduleBody.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegistration_id() {
        return this.registration_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final List<NotificationPushItem> component3() {
        return this.push_list;
    }

    public final JPushCreateReminderScheduleBody copy(String registration_id, String deeplink, List<NotificationPushItem> push_list) {
        Intrinsics.checkNotNullParameter(registration_id, "registration_id");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(push_list, "push_list");
        return new JPushCreateReminderScheduleBody(registration_id, deeplink, push_list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JPushCreateReminderScheduleBody)) {
            return false;
        }
        JPushCreateReminderScheduleBody jPushCreateReminderScheduleBody = (JPushCreateReminderScheduleBody) other;
        return Intrinsics.areEqual(this.registration_id, jPushCreateReminderScheduleBody.registration_id) && Intrinsics.areEqual(this.deeplink, jPushCreateReminderScheduleBody.deeplink) && Intrinsics.areEqual(this.push_list, jPushCreateReminderScheduleBody.push_list);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final List<NotificationPushItem> getPush_list() {
        return this.push_list;
    }

    public final String getRegistration_id() {
        return this.registration_id;
    }

    public int hashCode() {
        return (((this.registration_id.hashCode() * 31) + this.deeplink.hashCode()) * 31) + this.push_list.hashCode();
    }

    public String toString() {
        return "JPushCreateReminderScheduleBody(registration_id=" + this.registration_id + ", deeplink=" + this.deeplink + ", push_list=" + this.push_list + ")";
    }
}
