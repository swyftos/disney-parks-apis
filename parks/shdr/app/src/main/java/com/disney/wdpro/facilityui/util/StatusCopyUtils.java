package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.acp.ACPUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/util/StatusCopyUtils;", "", "<init>", "()V", "getNoticeCopy", "", "defaultCopy", "statusType", "Lcom/disney/wdpro/facilityui/util/StatusType;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "isScheduleClosed", "", "type", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "isScheduleOpen", "getCloseCopy", "context", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StatusCopyUtils {
    public static final StatusCopyUtils INSTANCE = new StatusCopyUtils();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StatusType.values().length];
            try {
                iArr[StatusType.PRIVATE_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StatusType.WEATHER_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StatusType.REFURBISHMENT_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StatusType.CAST_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StatusType.EVENT_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StatusType.OTHER_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StatusType.SCHEDULE_EVENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StatusType.SEASON_EVENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StatusType.DOWN_EVENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StatusType.RENEW_EVENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StatusType.COMING_SOON_EVENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StatusType.TEMP_QUEUE_STOP_EVENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StatusType.NO_MORE_QUEUE_FOR_TODAY_EVENT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[StatusType.EXIT_ONLY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Schedule.ScheduleType.values().length];
            try {
                iArr2[Schedule.ScheduleType.REFURBISHMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[Schedule.ScheduleType.NON_EVENT_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_TEMPORARILY_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_CAST.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_SCHEDULE.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_SEASON.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[Schedule.ScheduleType.OPERATING.ordinal()] = 12;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[Schedule.ScheduleType.EXTRA_MAGIC_HOURS.ordinal()] = 13;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING.ordinal()] = 14;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[Schedule.ScheduleType.SPECIAL_TICKETING_EVENT.ordinal()] = 15;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private StatusCopyUtils() {
    }

    public final String getCloseCopy(Context context, Schedule.ScheduleType type, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        String string = context.getString(R.string.schedule_unavailable);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (acpUtils.getFacilityCloseNotice() == null) {
            return string;
        }
        if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getDefaultCloseReason())) {
            string = acpUtils.getFacilityCloseNotice().getDefaultCloseReason();
        }
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            String refurbishmentClose = acpUtils.getFacilityCloseNotice().getRefurbishmentClose();
            if (!StringsKt.isBlank(refurbishmentClose)) {
                return refurbishmentClose;
            }
            String string2 = context.getString(R.string.closed_for_refurbishment);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i == 11) {
            String privateEvent = acpUtils.getFacilityCloseNotice().getPrivateEvent();
            if (!StringsKt.isBlank(privateEvent)) {
                return privateEvent;
            }
            String string3 = context.getString(R.string.closed_for_private_event);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        switch (i) {
            case 4:
                String castClose = acpUtils.getFacilityCloseNotice().getCastClose();
                if (!StringsKt.isBlank(castClose)) {
                    return castClose;
                }
                String string4 = context.getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String eventClose = acpUtils.getFacilityCloseNotice().getEventClose();
                if (!StringsKt.isBlank(eventClose)) {
                    return eventClose;
                }
                String string5 = context.getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 6:
                String otherCloseReason = acpUtils.getFacilityCloseNotice().getOtherCloseReason();
                if (!StringsKt.isBlank(otherCloseReason)) {
                    return otherCloseReason;
                }
                String string6 = context.getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                String scheduledClosedDay = acpUtils.getFacilityCloseNotice().getScheduledClosedDay();
                if (!StringsKt.isBlank(scheduledClosedDay)) {
                    return scheduledClosedDay;
                }
                String string7 = context.getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case 8:
                String seasonalClose = acpUtils.getFacilityCloseNotice().getSeasonalClose();
                if (!StringsKt.isBlank(seasonalClose)) {
                    return seasonalClose;
                }
                String string8 = context.getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            case 9:
                String weatherClose = acpUtils.getFacilityCloseNotice().getWeatherClose();
                if (!StringsKt.isBlank(weatherClose)) {
                    return weatherClose;
                }
                String string9 = context.getString(R.string.closed_for_inclement_weather);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return string9;
            default:
                return string;
        }
    }

    public final String getNoticeCopy(String defaultCopy, StatusType statusType, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(defaultCopy, "defaultCopy");
        Intrinsics.checkNotNullParameter(statusType, "statusType");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        if (acpUtils.getFacilityCloseNotice() == null) {
            return defaultCopy;
        }
        if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getDefaultCloseReason())) {
            defaultCopy = acpUtils.getFacilityCloseNotice().getDefaultCloseReason();
        }
        switch (WhenMappings.$EnumSwitchMapping$0[statusType.ordinal()]) {
            case 1:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getPrivateEvent())) {
                    return acpUtils.getFacilityCloseNotice().getPrivateEvent();
                }
                return defaultCopy;
            case 2:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getWeatherClose())) {
                    return acpUtils.getFacilityCloseNotice().getWeatherClose();
                }
                return defaultCopy;
            case 3:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getRefurbishmentClose())) {
                    return acpUtils.getFacilityCloseNotice().getRefurbishmentClose();
                }
                return defaultCopy;
            case 4:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getCastClose())) {
                    return acpUtils.getFacilityCloseNotice().getCastClose();
                }
                return defaultCopy;
            case 5:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getEventClose())) {
                    return acpUtils.getFacilityCloseNotice().getEventClose();
                }
                return defaultCopy;
            case 6:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getOtherCloseReason())) {
                    return acpUtils.getFacilityCloseNotice().getOtherCloseReason();
                }
                return defaultCopy;
            case 7:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getScheduledClosedDay())) {
                    return acpUtils.getFacilityCloseNotice().getScheduledClosedDay();
                }
                return defaultCopy;
            case 8:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getSeasonalClose())) {
                    return acpUtils.getFacilityCloseNotice().getSeasonalClose();
                }
                return defaultCopy;
            case 9:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getWaitTimeDown())) {
                    return acpUtils.getFacilityCloseNotice().getWaitTimeDown();
                }
                return defaultCopy;
            case 10:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getWaitTimeRenewal())) {
                    return acpUtils.getFacilityCloseNotice().getWaitTimeRenewal();
                }
                return defaultCopy;
            case 11:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getWaitTimeComingSoon())) {
                    return acpUtils.getFacilityCloseNotice().getWaitTimeComingSoon();
                }
                return defaultCopy;
            case 12:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getTempQueueStop())) {
                    return acpUtils.getFacilityCloseNotice().getTempQueueStop();
                }
                return defaultCopy;
            case 13:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getNoMoreQueueForToday())) {
                    return acpUtils.getFacilityCloseNotice().getNoMoreQueueForToday();
                }
                return defaultCopy;
            case 14:
                if (!TextUtils.isEmpty(acpUtils.getFacilityCloseNotice().getNoMoreQueueForToday())) {
                    return acpUtils.getFacilityCloseNotice().getOnlyForExit();
                }
                return defaultCopy;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isScheduleClosed(Schedule.ScheduleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return true;
            default:
                return false;
        }
    }

    public final boolean isScheduleOpen(Schedule.ScheduleType type) {
        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            default:
                return false;
        }
    }
}
