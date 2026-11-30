package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/model/ReminderState;", "Ljava/io/Serializable;", "reminders", "", "Lcom/disney/wdpro/facilityui/model/ReminderState$ReminderItem;", "<init>", "(Ljava/util/List;)V", "getReminders", "()Ljava/util/List;", "setReminders", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "ReminderItem", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReminderState implements Serializable {
    private List<ReminderItem> reminders;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003JQ\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0001J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001e¨\u0006."}, d2 = {"Lcom/disney/wdpro/facilityui/model/ReminderState$ReminderItem;", "Ljava/io/Serializable;", "facilityId", "", "reminderDate", "Ljava/util/Date;", "facilityName", "isNeedReceiveDsp", "", "showTimes", "", "jPushScheduleIds", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "setFacilityId", "(Ljava/lang/String;)V", "getReminderDate", "()Ljava/util/Date;", "setReminderDate", "(Ljava/util/Date;)V", "getFacilityName", "setFacilityName", "()Z", "setNeedReceiveDsp", "(Z)V", "getShowTimes", "()Ljava/util/List;", "setShowTimes", "(Ljava/util/List;)V", "getJPushScheduleIds", "setJPushScheduleIds", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ReminderItem implements Serializable {
        private String facilityId;
        private String facilityName;
        private boolean isNeedReceiveDsp;
        private List<String> jPushScheduleIds;
        private Date reminderDate;
        private List<String> showTimes;

        public ReminderItem(String facilityId, Date reminderDate, String facilityName, boolean z, List<String> showTimes, List<String> jPushScheduleIds) {
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(reminderDate, "reminderDate");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(showTimes, "showTimes");
            Intrinsics.checkNotNullParameter(jPushScheduleIds, "jPushScheduleIds");
            this.facilityId = facilityId;
            this.reminderDate = reminderDate;
            this.facilityName = facilityName;
            this.isNeedReceiveDsp = z;
            this.showTimes = showTimes;
            this.jPushScheduleIds = jPushScheduleIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReminderItem copy$default(ReminderItem reminderItem, String str, Date date, String str2, boolean z, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reminderItem.facilityId;
            }
            if ((i & 2) != 0) {
                date = reminderItem.reminderDate;
            }
            if ((i & 4) != 0) {
                str2 = reminderItem.facilityName;
            }
            if ((i & 8) != 0) {
                z = reminderItem.isNeedReceiveDsp;
            }
            if ((i & 16) != 0) {
                list = reminderItem.showTimes;
            }
            if ((i & 32) != 0) {
                list2 = reminderItem.jPushScheduleIds;
            }
            List list3 = list;
            List list4 = list2;
            return reminderItem.copy(str, date, str2, z, list3, list4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Date getReminderDate() {
            return this.reminderDate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsNeedReceiveDsp() {
            return this.isNeedReceiveDsp;
        }

        public final List<String> component5() {
            return this.showTimes;
        }

        public final List<String> component6() {
            return this.jPushScheduleIds;
        }

        public final ReminderItem copy(String facilityId, Date reminderDate, String facilityName, boolean isNeedReceiveDsp, List<String> showTimes, List<String> jPushScheduleIds) {
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(reminderDate, "reminderDate");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(showTimes, "showTimes");
            Intrinsics.checkNotNullParameter(jPushScheduleIds, "jPushScheduleIds");
            return new ReminderItem(facilityId, reminderDate, facilityName, isNeedReceiveDsp, showTimes, jPushScheduleIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReminderItem)) {
                return false;
            }
            ReminderItem reminderItem = (ReminderItem) other;
            return Intrinsics.areEqual(this.facilityId, reminderItem.facilityId) && Intrinsics.areEqual(this.reminderDate, reminderItem.reminderDate) && Intrinsics.areEqual(this.facilityName, reminderItem.facilityName) && this.isNeedReceiveDsp == reminderItem.isNeedReceiveDsp && Intrinsics.areEqual(this.showTimes, reminderItem.showTimes) && Intrinsics.areEqual(this.jPushScheduleIds, reminderItem.jPushScheduleIds);
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final String getFacilityName() {
            return this.facilityName;
        }

        public final List<String> getJPushScheduleIds() {
            return this.jPushScheduleIds;
        }

        public final Date getReminderDate() {
            return this.reminderDate;
        }

        public final List<String> getShowTimes() {
            return this.showTimes;
        }

        public int hashCode() {
            return (((((((((this.facilityId.hashCode() * 31) + this.reminderDate.hashCode()) * 31) + this.facilityName.hashCode()) * 31) + Boolean.hashCode(this.isNeedReceiveDsp)) * 31) + this.showTimes.hashCode()) * 31) + this.jPushScheduleIds.hashCode();
        }

        public final boolean isNeedReceiveDsp() {
            return this.isNeedReceiveDsp;
        }

        public final void setFacilityId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.facilityId = str;
        }

        public final void setFacilityName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.facilityName = str;
        }

        public final void setJPushScheduleIds(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.jPushScheduleIds = list;
        }

        public final void setNeedReceiveDsp(boolean z) {
            this.isNeedReceiveDsp = z;
        }

        public final void setReminderDate(Date date) {
            Intrinsics.checkNotNullParameter(date, "<set-?>");
            this.reminderDate = date;
        }

        public final void setShowTimes(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.showTimes = list;
        }

        public String toString() {
            return "ReminderItem(facilityId=" + this.facilityId + ", reminderDate=" + this.reminderDate + ", facilityName=" + this.facilityName + ", isNeedReceiveDsp=" + this.isNeedReceiveDsp + ", showTimes=" + this.showTimes + ", jPushScheduleIds=" + this.jPushScheduleIds + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReminderState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ReminderState(List<ReminderItem> reminders) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        this.reminders = reminders;
    }

    public /* synthetic */ ReminderState(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReminderState copy$default(ReminderState reminderState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = reminderState.reminders;
        }
        return reminderState.copy(list);
    }

    public final List<ReminderItem> component1() {
        return this.reminders;
    }

    public final ReminderState copy(List<ReminderItem> reminders) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        return new ReminderState(reminders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReminderState) && Intrinsics.areEqual(this.reminders, ((ReminderState) other).reminders);
    }

    public final List<ReminderItem> getReminders() {
        return this.reminders;
    }

    public int hashCode() {
        return this.reminders.hashCode();
    }

    public final void setReminders(List<ReminderItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.reminders = list;
    }

    public String toString() {
        return "ReminderState(reminders=" + this.reminders + ")";
    }
}
