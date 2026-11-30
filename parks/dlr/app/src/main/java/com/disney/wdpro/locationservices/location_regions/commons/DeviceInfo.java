package com.disney.wdpro.locationservices.location_regions.commons;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.models.common.Platform;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u0011X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "manufacturer", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "kotlin.jvm.PlatformType", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "platform", "getPlatform", "versionCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getVersionCode", "()I", "version", "getVersion", "getOS", "getDeviceId", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfo.kt\ncom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,61:1\n1400#2,2:62\n*S KotlinDebug\n*F\n+ 1 DeviceInfo.kt\ncom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo\n*L\n24#1:62,2\n*E\n"})
public final class DeviceInfo {

    @NotNull
    private static final String DEVICE_ID_ERROR = "DEVICE_ID_ERROR";

    @NotNull
    private static final String DEVICE_ID_KEY = "UUID_KEY";

    @NotNull
    private static final String PREFS_FILENAME = "DEVICE_INFO_PREFS";

    @NotNull
    private final WeakReference<Context> appContext;
    private final int versionCode;

    @Inject
    public DeviceInfo(@NotNull WeakReference<Context> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        this.appContext = weakReference;
        this.versionCode = Build.VERSION.SDK_INT;
    }

    @NotNull
    public final synchronized String getDeviceId() {
        String string;
        try {
            try {
                Context context = this.appContext.get();
                if (context != null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_FILENAME, 0);
                    string = sharedPreferences.getString(DEVICE_ID_KEY, null);
                    if (string == null || string.length() == 0) {
                        string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        sharedPreferences.edit().putString(DEVICE_ID_KEY, string).apply();
                    }
                } else {
                    string = "DEVICE_ID_ERROR Context is null!";
                }
            } catch (Exception e) {
                e.printStackTrace();
                string = DEVICE_ID_ERROR;
            }
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    public final String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public final String getModel() {
        return Build.MODEL;
    }

    @NotNull
    public final String getOS() {
        Field field;
        String name;
        try {
            Field[] fields = Build.VERSION_CODES.class.getFields();
            Intrinsics.checkNotNull(fields);
            int length = fields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = fields[i];
                if (field.getInt(Reflection.getOrCreateKotlinClass(Build.VERSION_CODES.class)) == Build.VERSION.SDK_INT) {
                    break;
                }
                i++;
            }
            if (field != null && (name = field.getName()) != null) {
                return name;
            }
            return String.valueOf(Build.VERSION.SDK_INT);
        } catch (Exception e) {
            e.printStackTrace();
            return String.valueOf(Build.VERSION.SDK_INT);
        }
    }

    @NotNull
    public final String getPlatform() {
        return Platform.ANDROID.getLabel();
    }

    @NotNull
    public final String getVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public final int getVersionCode() {
        return this.versionCode;
    }
}
