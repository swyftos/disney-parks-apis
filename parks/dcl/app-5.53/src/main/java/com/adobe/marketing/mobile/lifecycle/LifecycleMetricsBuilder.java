package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.StringUtils;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class LifecycleMetricsBuilder {
    private static final String SELF_LOG_TAG = "LifecycleMetricsBuilder";
    private final DeviceInforming deviceInfoService;
    private final NamedCollection lifecycleDataStore;
    private final long timestampInSeconds;
    private final DateFormat sdfDate = new SimpleDateFormat("M/d/yyyy", Locale.US);
    private final Map<String, String> lifecycleData = new HashMap();

    LifecycleMetricsBuilder(DeviceInforming deviceInforming, NamedCollection namedCollection, long j) {
        this.deviceInfoService = deviceInforming;
        this.lifecycleDataStore = namedCollection;
        this.timestampInSeconds = j;
        if (namedCollection == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s (Data Store), while creating LifecycleExtension Metrics Builder.", Log.UNEXPECTED_NULL_VALUE);
        }
        if (deviceInforming == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s (Device Info Services), while creating LifecycleExtension Metrics Builder", Log.UNEXPECTED_NULL_VALUE);
        }
    }

    Map<String, String> build() {
        return this.lifecycleData;
    }

    LifecycleMetricsBuilder addInstallData() {
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Adding install data to lifecycle data map", new Object[0]);
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAILY_ENGAGED_EVENT, "DailyEngUserEvent");
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.MONTHLY_ENGAGED_EVENT, "MonthlyEngUserEvent");
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.INSTALL_EVENT, "InstallEvent");
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.INSTALL_DATE, stringFromTimestamp(this.timestampInSeconds));
        return this;
    }

    LifecycleMetricsBuilder addLaunchData() {
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Adding launch data to the lifecycle data map", new Object[0]);
        NamedCollection namedCollection = this.lifecycleDataStore;
        if (namedCollection != null) {
            long j = namedCollection.getLong(MigrationConstants.V5.Lifecycle.LAST_USED_DATE, 0L);
            long j2 = this.lifecycleDataStore.getLong(MigrationConstants.V5.Lifecycle.INSTALL_DATE, 0L);
            Calendar calendarCalendarFromTimestampInSeconds = calendarFromTimestampInSeconds(this.timestampInSeconds);
            Calendar calendarCalendarFromTimestampInSeconds2 = calendarFromTimestampInSeconds(j);
            int iCalculateDaysBetween = calculateDaysBetween(j, this.timestampInSeconds);
            int iCalculateDaysBetween2 = calculateDaysBetween(j2, this.timestampInSeconds);
            if (calendarCalendarFromTimestampInSeconds.get(2) != calendarCalendarFromTimestampInSeconds2.get(2) || calendarCalendarFromTimestampInSeconds.get(1) != calendarCalendarFromTimestampInSeconds2.get(1)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAILY_ENGAGED_EVENT, "DailyEngUserEvent");
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.MONTHLY_ENGAGED_EVENT, "MonthlyEngUserEvent");
            } else if (calendarCalendarFromTimestampInSeconds.get(5) != calendarCalendarFromTimestampInSeconds2.get(5)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAILY_ENGAGED_EVENT, "DailyEngUserEvent");
            }
            if (iCalculateDaysBetween >= 0) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAYS_SINCE_LAST_LAUNCH, Integer.toString(iCalculateDaysBetween));
            }
            if (iCalculateDaysBetween2 >= 0) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAYS_SINCE_FIRST_LAUNCH, Integer.toString(iCalculateDaysBetween2));
            }
        }
        return this;
    }

    LifecycleMetricsBuilder addGenericData() {
        int i;
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Adding generic data to the lifecycle data map", new Object[0]);
        NamedCollection namedCollection = this.lifecycleDataStore;
        if (namedCollection != null && (i = namedCollection.getInt(MigrationConstants.V5.Lifecycle.LAUNCHES, -1)) != -1) {
            this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCHES, Integer.toString(i));
        }
        Calendar calendarCalendarFromTimestampInSeconds = calendarFromTimestampInSeconds(this.timestampInSeconds);
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAY_OF_WEEK, Integer.toString(calendarCalendarFromTimestampInSeconds.get(7)));
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.HOUR_OF_DAY, Integer.toString(calendarCalendarFromTimestampInSeconds.get(11)));
        this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCH_EVENT, "LaunchEvent");
        return this;
    }

    LifecycleMetricsBuilder addUpgradeData(boolean z) {
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Adding upgrade data to lifecycle data map", new Object[0]);
        if (z) {
            this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.UPGRADE_EVENT, "UpgradeEvent");
        }
        NamedCollection namedCollection = this.lifecycleDataStore;
        if (namedCollection != null) {
            long j = namedCollection.getLong(MigrationConstants.V5.Lifecycle.UPGRADE_DATE, 0L);
            if (z) {
                this.lifecycleDataStore.setLong(MigrationConstants.V5.Lifecycle.UPGRADE_DATE, this.timestampInSeconds);
                this.lifecycleDataStore.setInt(MigrationConstants.V5.Lifecycle.LAUNCHES_AFTER_UPGRADE, 0);
                return this;
            }
            if (j > 0) {
                int iCalculateDaysBetween = calculateDaysBetween(j, this.timestampInSeconds);
                int i = this.lifecycleDataStore.getInt(MigrationConstants.V5.Lifecycle.LAUNCHES_AFTER_UPGRADE, 0) + 1;
                this.lifecycleDataStore.setInt(MigrationConstants.V5.Lifecycle.LAUNCHES_AFTER_UPGRADE, i);
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCHES_SINCE_UPGRADE, Integer.toString(i));
                if (iCalculateDaysBetween >= 0) {
                    this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DAYS_SINCE_LAST_UPGRADE, Integer.toString(iCalculateDaysBetween));
                }
            }
        }
        return this;
    }

    LifecycleMetricsBuilder addCrashData(boolean z) {
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Adding crash data to lifecycle data map", new Object[0]);
        if (z) {
            this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.CRASH_EVENT, AnalyticsConstants.ContextDataValues.CRASH_EVENT);
        }
        return this;
    }

    LifecycleMetricsBuilder addCoreData() {
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Adding core data to lifecycle data map", new Object[0]);
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming != null) {
            String deviceName = deviceInforming.getDeviceName();
            if (!StringUtils.isNullOrEmpty(deviceName)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_NAME, deviceName);
            }
            String mobileCarrierName = this.deviceInfoService.getMobileCarrierName();
            if (!StringUtils.isNullOrEmpty(mobileCarrierName)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.CARRIER_NAME, mobileCarrierName);
            }
            String applicationIdentifier = getApplicationIdentifier();
            if (!StringUtils.isNullOrEmpty(applicationIdentifier)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID, applicationIdentifier);
            }
            String str = this.deviceInfoService.getOperatingSystemName() + " " + this.deviceInfoService.getOperatingSystemVersion();
            if (!StringUtils.isNullOrEmpty(str)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.OPERATING_SYSTEM, str);
            }
            String resolution = getResolution();
            if (!StringUtils.isNullOrEmpty(resolution)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION, resolution);
            }
            String locale = LifecycleUtil.formatLocale(this.deviceInfoService.getActiveLocale());
            if (!StringUtils.isNullOrEmpty(locale)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE, locale);
            }
            String locale2 = LifecycleUtil.formatLocale(this.deviceInfoService.getSystemLocale());
            if (!StringUtils.isNullOrEmpty(locale2)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.SYSTEM_LOCALE, locale2);
            }
            String runMode = this.deviceInfoService.getRunMode();
            if (!StringUtils.isNullOrEmpty(runMode)) {
                this.lifecycleData.put(AnalyticsConstants.EventDataKeys.Lifecycle.RUN_MODE, runMode);
            }
        }
        return this;
    }

    private int calculateDaysBetween(long j, long j2) {
        long j3 = LifecycleConstants.WRONG_EPOCH_MAX_LENGTH_SECONDS;
        if (j < j3 || j2 < j3) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Invalid timestamp - startTimestampInSeconds (%d), endTimestampInSeconds (%d)", Long.valueOf(j), Long.valueOf(j2));
            return -1;
        }
        Calendar calendarCalendarFromTimestampInSeconds = calendarFromTimestampInSeconds(j);
        Calendar calendarCalendarFromTimestampInSeconds2 = calendarFromTimestampInSeconds(j2);
        int i = calendarCalendarFromTimestampInSeconds2.get(1) - calendarCalendarFromTimestampInSeconds.get(1);
        int i2 = calendarCalendarFromTimestampInSeconds2.get(6) - calendarCalendarFromTimestampInSeconds.get(6);
        int i3 = calendarCalendarFromTimestampInSeconds2.get(1);
        if (i == 0) {
            return i2;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        int i4 = 0;
        for (int i5 = calendarCalendarFromTimestampInSeconds.get(1); i5 < i3; i5++) {
            i4 = gregorianCalendar.isLeapYear(i5) ? i4 + 366 : i4 + 365;
        }
        return i2 + i4;
    }

    private Calendar calendarFromTimestampInSeconds(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(j));
        return calendar;
    }

    private String stringFromTimestamp(long j) {
        String str;
        synchronized (this.sdfDate) {
            str = this.sdfDate.format(Long.valueOf(TimeUnit.SECONDS.toMillis(j)));
        }
        return str;
    }

    private String getApplicationIdentifier() {
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming == null) {
            return null;
        }
        String applicationName = deviceInforming.getApplicationName();
        String applicationVersion = this.deviceInfoService.getApplicationVersion();
        String applicationVersionCode = this.deviceInfoService.getApplicationVersionCode();
        return String.format("%s%s%s", applicationName, !StringUtils.isNullOrEmpty(applicationVersion) ? String.format(" %s", applicationVersion) : "", StringUtils.isNullOrEmpty(applicationVersionCode) ? "" : String.format(" (%s)", applicationVersionCode));
    }

    private String getResolution() {
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming == null) {
            return null;
        }
        DeviceInforming.DisplayInformation displayInformation = deviceInforming.getDisplayInformation();
        if (displayInformation == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Failed to get resolution %s for DisplayInformation", Log.UNEXPECTED_NULL_VALUE);
            return null;
        }
        return String.format(Locale.US, "%dx%d", Integer.valueOf(displayInformation.getWidthPixels()), Integer.valueOf(displayInformation.getHeightPixels()));
    }
}
