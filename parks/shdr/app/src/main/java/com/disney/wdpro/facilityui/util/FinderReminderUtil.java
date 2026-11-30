package com.disney.wdpro.facilityui.util;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.fragments.finders.FinderReminderReceiver;
import com.disney.wdpro.facilityui.model.ReminderState;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.support.acp.model.FinderReminderNotification;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016J\u0018\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0007J\u001c\u0010\u001c\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0018\u001a\u00020\u0007J&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J<\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,J<\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,J,\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u00100\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0018\u00101\u001a\u00020\u00052\b\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u00020\u0005J(\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016J\u0018\u00107\u001a\u00020\u001a*\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u00108\u001a\u00020\u0005J\u0018\u00109\u001a\u00020\u001e*\b\u0012\u0004\u0012\u00020\u00050:2\u0006\u00108\u001a\u00020\u0005J\u000e\u0010;\u001a\u00020<2\u0006\u0010\u0010\u001a\u00020\u0005J:\u0010=\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010!\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016H\u0002J\u0018\u0010?\u001a\u00020\u001a2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u0016H\u0002J>\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010C2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u00162\b\u0010E\u001a\u0004\u0018\u00010&H\u0002J&\u0010.\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,2\b\u00100\u001a\u0004\u0018\u00010\u00052\b\u0010F\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010G\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u0010\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0005H\u0002J\u0018\u0010J\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0007H\u0002J\u0010\u0010L\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006M"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderReminderUtil;", "", "<init>", "()V", "DEEPLINK_FINDER_DETAIL_HOST", "", "THEATER_SHOWS_AHEAD_MINUTES", "", "ACP_FACILITY_NAME_KEY", "ACP_SHOW_TIME_KEY", "ACP_MINUTE_KEY", "timeFormatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Ljava/time/format/DateTimeFormatter;", "reminderStateKey", "time", "Lcom/disney/wdpro/commons/Time;", "formatReminderTime", "dateTimeString", "aheadMinutes", "getEffectiveReminderTimes", "", "reminderTimes", "scopeMinutes", "isTimeOut", "", "reminderTimeStr", "checkTimeScope", "clearNotExpiredReminderTime", "", "context", "Landroid/content/Context;", "facilityId", "reminderSpanMinute", "isNotificationEnabled", "navigationToNotificationSettings", "buildCloseStatusFacilityRemindersAndSendReminderBroadcast", "Lcom/disney/wdpro/facilityui/model/ReminderState$ReminderItem;", "schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "reminderStateSP", "Lcom/disney/wdpro/facilityui/model/ReminderState;", "reminderNotification", "Lcom/disney/wdpro/support/acp/model/FinderReminderNotification;", "buildCancelReminderJPushScheduleIdsAndSendReminderBroadcast", "buildReminderNotificationMsg", "isNeedReceiveDsp", "facilityName", "buildFinderReminderDialogHintMsg", "reminderTip", "leadMinute", "findCommonTime", "list1", "list2", "containsAnyTime", "showTimeHmm", "removeTime", "", "parseTime", "Ljava/time/LocalTime;", "sendFinderReminderBroadcast", "cancelReminderTimes", "isCloseFacilityState", "facilitySchedulesList", "Lcom/disney/wdpro/facility/model/Schedule;", "getCancelReminderScheduleMaps", "", "schedulesList", "reminderItem", "cancelReminderTime", "checkReminderStateIsNull", "convertToTimeFormat", "timeString", "subtractMinutesFromTime", "minutes", "isExpiredTime", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderReminderUtil {
    private static final String ACP_FACILITY_NAME_KEY = "&lt;facilityName&gt;";
    private static final String ACP_MINUTE_KEY = "&lt;minute&gt;";
    private static final String ACP_SHOW_TIME_KEY = "&lt;showTime&gt;";
    public static final String DEEPLINK_FINDER_DETAIL_HOST = "wdpr-shdr://finderDetail/";
    public static final long THEATER_SHOWS_AHEAD_MINUTES = 11;
    public static final FinderReminderUtil INSTANCE = new FinderReminderUtil();
    private static final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("H:mm");

    private FinderReminderUtil() {
    }

    private final String buildReminderNotificationMsg(FinderReminderNotification reminderNotification, String facilityName, String cancelReminderTime) {
        if (reminderNotification == null || TextUtils.isEmpty(cancelReminderTime)) {
            return "";
        }
        String reminderCanceled = reminderNotification.getReminderCanceled();
        if (TextUtils.isEmpty(reminderCanceled) || !StringsKt.contains$default((CharSequence) reminderCanceled, (CharSequence) ACP_FACILITY_NAME_KEY, false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) reminderCanceled, (CharSequence) ACP_SHOW_TIME_KEY, false, 2, (Object) null)) {
            return reminderCanceled;
        }
        if (facilityName != null) {
            reminderCanceled = StringsKt.replace$default(reminderCanceled, ACP_FACILITY_NAME_KEY, facilityName, false, 4, (Object) null);
        }
        String str = reminderCanceled;
        return cancelReminderTime != null ? StringsKt.replace$default(str, ACP_SHOW_TIME_KEY, cancelReminderTime, false, 4, (Object) null) : str;
    }

    private final boolean checkReminderStateIsNull(ReminderState reminderStateSP) {
        return reminderStateSP == null || CollectionsUtils.isNullOrEmpty(reminderStateSP.getReminders());
    }

    private final String convertToTimeFormat(String timeString) {
        String str = parseTime(timeString).format(DateTimeFormatter.ofPattern(HarmonyConstantsKt.TIME_BRIEF));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final Map<String, String> getCancelReminderScheduleMaps(Context context, Time time, List<Schedule> schedulesList, ReminderState.ReminderItem reminderItem) {
        if (CollectionsUtils.isNullOrEmpty(schedulesList) || reminderItem == null || CollectionsUtils.isNullOrEmpty(reminderItem.getShowTimes()) || CollectionsUtils.isNullOrEmpty(reminderItem.getJPushScheduleIds()) || reminderItem.getShowTimes().size() != reminderItem.getJPushScheduleIds().size()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Schedule> it = schedulesList.iterator();
        while (it.hasNext()) {
            String date24Hour = DateTimeUtil.formatDate24Hour(context, time, it.next().getStartDate());
            Intrinsics.checkNotNull(date24Hour);
            arrayList.add(date24Hour);
        }
        List<String> showTimes = reminderItem.getShowTimes();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = showTimes.size();
        for (int i = 0; i < size; i++) {
            if (!arrayList.contains(showTimes.get(i))) {
                linkedHashMap.put(reminderItem.getJPushScheduleIds().get(i), showTimes.get(i));
            }
        }
        return linkedHashMap;
    }

    private final boolean isCloseFacilityState(List<Schedule> facilitySchedulesList) {
        if (CollectionsUtils.isNullOrEmpty(facilitySchedulesList)) {
            return false;
        }
        Intrinsics.checkNotNull(facilitySchedulesList);
        Iterator<Schedule> it = facilitySchedulesList.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Schedule next = it.next();
        StatusCopyUtils statusCopyUtils = StatusCopyUtils.INSTANCE;
        Schedule.ScheduleType type = next.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return statusCopyUtils.isScheduleClosed(type);
    }

    private final boolean isExpiredTime(String time) {
        return parseTime(time).isBefore(LocalTime.now());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeTime$lambda$9(LocalTime localTime, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(INSTANCE.parseTime(it), localTime);
    }

    private final void sendFinderReminderBroadcast(Context context, FinderReminderNotification reminderNotification, String facilityId, String facilityName, List<String> cancelReminderTimes) {
        List<String> list = cancelReminderTimes;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<String> it = cancelReminderTimes.iterator();
        while (it.hasNext()) {
            FinderReminderReceiver.INSTANCE.newInstance().sendBroadcast(context, facilityId, reminderNotification != null ? reminderNotification.getReminderCanceledTitle() : null, buildReminderNotificationMsg(reminderNotification, facilityName, it.next()));
        }
    }

    private final String subtractMinutesFromTime(String time, long minutes) {
        String string = parseTime(time).minusMinutes(minutes).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final List<String> buildCancelReminderJPushScheduleIdsAndSendReminderBroadcast(Context context, Time time, SchedulesEvent schedules, ReminderState reminderStateSP, FinderReminderNotification reminderNotification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        if (schedules == null || checkReminderStateIsNull(reminderStateSP)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNull(reminderStateSP);
        for (ReminderState.ReminderItem reminderItem : reminderStateSP.getReminders()) {
            List<Schedule> schedulesForFacility = schedules.getSchedulesForFacility(reminderItem.getFacilityId());
            List<String> mutableList = CollectionsKt.toMutableList((Collection) reminderItem.getShowTimes());
            List<String> mutableList2 = CollectionsKt.toMutableList((Collection) reminderItem.getJPushScheduleIds());
            if (!isCloseFacilityState(schedulesForFacility)) {
                Intrinsics.checkNotNull(schedulesForFacility);
                Map<String, String> cancelReminderScheduleMaps = getCancelReminderScheduleMaps(context, time, schedulesForFacility, reminderItem);
                if (cancelReminderScheduleMaps != null && !cancelReminderScheduleMaps.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry<String, String> entry : cancelReminderScheduleMaps.entrySet()) {
                        String key = entry.getKey();
                        arrayList3.add(entry.getValue());
                        arrayList.add(key);
                    }
                    sendFinderReminderBroadcast(context, reminderNotification, reminderItem.getFacilityId(), reminderItem.getFacilityName(), arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    for (String str : mutableList) {
                        if (cancelReminderScheduleMaps.containsValue(str)) {
                            reminderItem.setShowTimes(arrayList4);
                        } else {
                            arrayList4.add(str);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (String str2 : mutableList2) {
                        if (cancelReminderScheduleMaps.containsKey(str2)) {
                            reminderItem.setJPushScheduleIds(arrayList5);
                        } else {
                            arrayList5.add(str2);
                        }
                    }
                    if (reminderItem.getShowTimes().isEmpty() || reminderItem.getJPushScheduleIds().isEmpty()) {
                        arrayList2.add(reminderItem);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                reminderStateSP.getReminders().removeAll(arrayList2);
            }
            SharedPreferenceUtility.putObject(context, reminderStateKey(time), reminderStateSP, ReminderState.class);
        }
        return arrayList;
    }

    public final List<ReminderState.ReminderItem> buildCloseStatusFacilityRemindersAndSendReminderBroadcast(Context context, Time time, SchedulesEvent schedules, ReminderState reminderStateSP, FinderReminderNotification reminderNotification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        if (schedules == null || checkReminderStateIsNull(reminderStateSP)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(reminderStateSP);
        for (ReminderState.ReminderItem reminderItem : reminderStateSP.getReminders()) {
            if (isCloseFacilityState(schedules.getSchedulesForFacility(reminderItem.getFacilityId()))) {
                arrayList.add(reminderItem);
                sendFinderReminderBroadcast(context, reminderNotification, reminderItem.getFacilityId(), reminderItem.getFacilityName(), reminderItem.getShowTimes());
            }
        }
        if (!arrayList.isEmpty()) {
            reminderStateSP.getReminders().removeAll(arrayList);
            SharedPreferenceUtility.putObject(context, reminderStateKey(time), reminderStateSP, ReminderState.class);
        }
        return arrayList;
    }

    public final String buildFinderReminderDialogHintMsg(String reminderTip, String leadMinute) {
        Intrinsics.checkNotNullParameter(leadMinute, "leadMinute");
        if (TextUtils.isEmpty(reminderTip)) {
            return "";
        }
        Intrinsics.checkNotNull(reminderTip);
        return StringsKt.contains$default((CharSequence) reminderTip, (CharSequence) ACP_MINUTE_KEY, false, 2, (Object) null) ? StringsKt.replace$default(reminderTip, ACP_MINUTE_KEY, leadMinute, false, 4, (Object) null) : reminderTip;
    }

    public final String buildReminderNotificationMsg(boolean isNeedReceiveDsp, FinderReminderNotification reminderNotification, String facilityName, String reminderTimeStr) {
        if (reminderNotification == null) {
            return "";
        }
        String reminderMessageWithDSP = isNeedReceiveDsp ? reminderNotification.getReminderMessageWithDSP() : reminderNotification.getReminderMessageWithoutDSP();
        if (TextUtils.isEmpty(reminderMessageWithDSP) || !StringsKt.contains$default((CharSequence) reminderMessageWithDSP, (CharSequence) ACP_FACILITY_NAME_KEY, false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) reminderMessageWithDSP, (CharSequence) ACP_SHOW_TIME_KEY, false, 2, (Object) null)) {
            return reminderMessageWithDSP;
        }
        if (facilityName != null) {
            reminderMessageWithDSP = StringsKt.replace$default(reminderMessageWithDSP, ACP_FACILITY_NAME_KEY, facilityName, false, 4, (Object) null);
        }
        String str = reminderMessageWithDSP;
        return reminderTimeStr != null ? StringsKt.replace$default(str, ACP_SHOW_TIME_KEY, reminderTimeStr, false, 4, (Object) null) : str;
    }

    public final boolean checkTimeScope(String reminderTimeStr, long scopeMinutes) {
        if (reminderTimeStr != null && reminderTimeStr.length() != 0) {
            try {
                return Duration.between(LocalDateTime.now(), LocalDateTime.of(LocalDate.now(), parseTime(reminderTimeStr))).abs().compareTo(Duration.ofMinutes(scopeMinutes)) < 0;
            } catch (DateTimeParseException e) {
                ExceptionHandler.normal(e).handleException();
            }
        }
        return false;
    }

    public final boolean checkTimeScope(List<String> reminderTimes, long scopeMinutes) {
        Intrinsics.checkNotNullParameter(reminderTimes, "reminderTimes");
        if (reminderTimes.isEmpty()) {
            return false;
        }
        int size = reminderTimes.size();
        for (int i = 0; i < size; i++) {
            if (checkTimeScope(reminderTimes.get(i), scopeMinutes)) {
                return true;
            }
        }
        return false;
    }

    public final void clearNotExpiredReminderTime(Context context, Time time, String facilityId, long reminderSpanMinute) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Object obj = null;
        ReminderState reminderState = (ReminderState) SharedPreferenceUtility.getObject(context, reminderStateKey(time), null, ReminderState.class);
        if (reminderState == null || reminderState.getReminders().isEmpty()) {
            return;
        }
        for (Object obj2 : reminderState.getReminders()) {
            if (Intrinsics.areEqual(((ReminderState.ReminderItem) obj2).getFacilityId(), facilityId)) {
                obj = obj2;
                break;
            }
        }
        ReminderState.ReminderItem reminderItem = (ReminderState.ReminderItem) obj;
        if (reminderItem == null || reminderItem.getShowTimes().size() != reminderItem.getJPushScheduleIds().size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = reminderItem.getShowTimes().size();
        for (int i = 0; i < size; i++) {
            String strConvertToTimeFormat = convertToTimeFormat(reminderItem.getShowTimes().get(i));
            if (!isExpiredTime(subtractMinutesFromTime(strConvertToTimeFormat, reminderSpanMinute))) {
                arrayList.add(strConvertToTimeFormat);
                arrayList2.add(reminderItem.getJPushScheduleIds().get(i));
            }
        }
        reminderItem.setShowTimes(arrayList);
        reminderItem.setJPushScheduleIds(arrayList2);
        SharedPreferenceUtility.putObject(context, reminderStateKey(time), reminderState, ReminderState.class);
    }

    public final boolean containsAnyTime(List<String> list, String showTimeHmm) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(showTimeHmm, "showTimeHmm");
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.parseTime((String) it.next()));
        }
        return CollectionsKt.toSet(arrayList).contains(parseTime(showTimeHmm));
    }

    public final List<String> findCommonTime(List<String> list1, List<String> list2) {
        Intrinsics.checkNotNullParameter(list1, "list1");
        Intrinsics.checkNotNullParameter(list2, "list2");
        List<String> list = list1;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.parseTime((String) it.next()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<String> list3 = list2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(INSTANCE.parseTime((String) it2.next()));
        }
        Set setIntersect = CollectionsKt.intersect(set, CollectionsKt.toSet(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (setIntersect.contains(INSTANCE.parseTime((String) obj))) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    public final String formatReminderTime(String dateTimeString, long aheadMinutes) {
        Intrinsics.checkNotNullParameter(dateTimeString, "dateTimeString");
        try {
            return LocalDateTime.parse(dateTimeString, new DateTimeFormatterBuilder().appendPattern("yyyy-MM-dd ").appendOptional(DateTimeFormatter.ofPattern("H:mm:ss")).appendOptional(DateTimeFormatter.ofPattern("HH:mm:ss")).toFormatter()).minusMinutes(aheadMinutes).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            ExceptionHandler.normal(e).handleException();
            return "";
        }
    }

    public final List<String> getEffectiveReminderTimes(List<String> reminderTimes, long scopeMinutes) {
        List<String> list = reminderTimes;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : reminderTimes) {
            if (!isTimeOut(str) && !checkTimeScope(str, scopeMinutes)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final boolean isNotificationEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return ((NotificationManager) systemService).areNotificationsEnabled();
    }

    public final boolean isTimeOut(String reminderTimeStr) {
        if (reminderTimeStr != null && reminderTimeStr.length() != 0) {
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            try {
                return LocalDateTime.of(localDateTimeNow.toLocalDate(), parseTime(reminderTimeStr)).isBefore(localDateTimeNow);
            } catch (DateTimeParseException e) {
                ExceptionHandler.normal(e).handleException();
            }
        }
        return false;
    }

    public final boolean isTimeOut(List<String> reminderTimes) {
        List<String> list = reminderTimes;
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = reminderTimes.iterator();
            while (it.hasNext()) {
                if (isTimeOut(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void navigationToNotificationSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public final LocalTime parseTime(String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        LocalTime localTime = LocalTime.parse(time, timeFormatter);
        Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
        return localTime;
    }

    public final String reminderStateKey(Time time) {
        Intrinsics.checkNotNullParameter(time, "time");
        String str = time.getServiceDateFormatter().format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void removeTime(List<String> list, String showTimeHmm) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(showTimeHmm, "showTimeHmm");
        final LocalTime time = parseTime(showTimeHmm);
        CollectionsKt.removeAll(list, new Function1() { // from class: com.disney.wdpro.facilityui.util.FinderReminderUtil$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FinderReminderUtil.removeTime$lambda$9(time, (String) obj));
            }
        });
    }
}
