package com.coroutines;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rrdmyaixwdidvtq.πζπζππζ;
import rrdmyaixwdidvtq.ρρρτρρρ;
import rrdmyaixwdidvtq.ρρτρρρρ;
import rrdmyaixwdidvtq.ρτρρρρρ;
import rrdmyaixwdidvtq.ρττρρρρ;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ)\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0013\"\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0007¨\u0006\u001b"}, d2 = {"Lcom/inmobile/MMEUtilities;", "", "()V", "getEpochFromDateTime", "", "dateTime", "", "getEpochFromDateTime$sse_stNormalRelease", "getFormattedDateTime", "timeInMillis", "getFormattedDateTime$sse_stNormalRelease", "isGPSEnabled", "", "appContext", "Landroid/content/Context;", "isGPSEnabled$sse_stNormalRelease", "isPermissionEnabled", "application", "permissions", "", "(Landroid/content/Context;[Ljava/lang/String;)Z", "isWifiEnabled", "isWifiEnabled$sse_stNormalRelease", "readServerKeysMessage", "", "Landroid/app/Application;", "serverKeysMessageFileName", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MMEUtilities {

    @NotNull
    public static final MMEUtilities INSTANCE;

    /* JADX INFO: renamed from: Н041D041DН041D041D041D, reason: contains not printable characters */
    public static int f265041D041D041D041D041D = 2;

    /* JADX INFO: renamed from: Н041DНН041D041D041D, reason: contains not printable characters */
    public static int f266041D041D041D041D = 0;

    /* JADX INFO: renamed from: НН041DН041D041D041D, reason: contains not printable characters */
    public static int f267041D041D041D041D = 1;

    /* JADX INFO: renamed from: НННН041D041D041D, reason: contains not printable characters */
    public static int f268041D041D041D = 57;

    static {
        MMEUtilities mMEUtilities = new MMEUtilities();
        int i = f268041D041D041D;
        if (((f267041D041D041D041D + i) * i) % m677041D041D041D041D041D() != f266041D041D041D041D) {
            f268041D041D041D = 77;
            f266041D041D041D041D = m678041D041D041D041D();
        }
        INSTANCE = mMEUtilities;
        int i2 = f268041D041D041D;
        if (((f267041D041D041D041D + i2) * i2) % f265041D041D041D041D041D != f266041D041D041D041D) {
            f268041D041D041D = 22;
            f266041D041D041D041D = 18;
        }
    }

    private MMEUtilities() {
    }

    @JvmStatic
    public static final boolean isPermissionEnabled(@NotNull Context application, @NotNull String... permissions) throws Throwable {
        int i = f268041D041D041D;
        if ((i * (f267041D041D041D041D + i)) % f265041D041D041D041D041D != 0) {
            f268041D041D041D = m678041D041D041D041D();
            f266041D041D041D041D = m678041D041D041D041D();
        }
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        int length = permissions.length;
        int i2 = 0;
        while (i2 < length) {
            try {
                if (((PackageManager) Class.forName(πζπζππζ.ѲѲѲ0472047204720472("\u0011I+enTzPq*5'CXJ0Qi\u0014\u0006\u0003B*", (char) (ρττρρρρ.Е0415Е04150415Е0415() ^ 326586980), (char) (ρτρρρρρ.ЕЕЕ0415ЕЕ0415() ^ (-125442595)), (char) (ρρτρρρρ.ЕЕ04150415ЕЕ0415() ^ 1675860052))).getMethod(πζπζππζ.Ѳ04720472Ѳ047204720472("9d\u0018\u0015X\u0010me\u000fJ*f#\u001a.S\u0016", (char) (ρρρτρρρ.ЕЕ0415Е0415Е0415() ^ (-1960808906)), (char) (ρτρρρρρ.ЕЕЕ0415ЕЕ0415() ^ (-125442646))), null).invoke(application, null)).checkPermission(permissions[i2], application.getPackageName()) != 0) {
                    return false;
                }
                i2++;
                int i3 = f268041D041D041D;
                if ((i3 * (m676041D041D041D041D041D() + i3)) % m677041D041D041D041D041D() != 0) {
                    f268041D041D041D = m678041D041D041D041D();
                    f266041D041D041D041D = m678041D041D041D041D();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return true;
    }

    @JvmStatic
    @NotNull
    public static final byte[] readServerKeysMessage(@NotNull Application application, @NotNull String serverKeysMessageFileName) throws Throwable {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(serverKeysMessageFileName, "serverKeysMessageFileName");
        InputStream inputStream = null;
        byte[] bArr2 = null;
        InputStream inputStream2 = null;
        try {
            InputStream inputStreamOpen = application.getAssets().open(serverKeysMessageFileName);
            try {
                bArr2 = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr2);
                try {
                    inputStreamOpen.close();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                byte[] bArr3 = bArr2;
                inputStream2 = inputStreamOpen;
                bArr = bArr3;
                if (inputStream2 != null) {
                    int i = f268041D041D041D;
                    if (((f267041D041D041D041D + i) * i) % f265041D041D041D041D041D != f266041D041D041D041D) {
                        f268041D041D041D = 24;
                        f266041D041D041D041D = 98;
                    }
                    try {
                        inputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                bArr2 = bArr;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bArr = null;
        } catch (Throwable th2) {
            th = th2;
        }
        return bArr2 == null ? new byte[0] : bArr2;
    }

    /* JADX INFO: renamed from: Н041DН041D041D041D041D, reason: contains not printable characters */
    public static int m676041D041D041D041D041D() {
        return 1;
    }

    /* JADX INFO: renamed from: НН041D041D041D041D041D, reason: contains not printable characters */
    public static int m677041D041D041D041D041D() {
        return 2;
    }

    /* JADX INFO: renamed from: ННН041D041D041D041D, reason: contains not printable characters */
    public static int m678041D041D041D041D() {
        return 6;
    }

    public final long getEpochFromDateTime$sse_stNormalRelease(@NotNull String dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return ZonedDateTime.parse(dateTime).toInstant().toEpochMilli();
    }

    @NotNull
    public final String getFormattedDateTime$sse_stNormalRelease(long timeInMillis) {
        String str = ZonedDateTime.ofInstant(Instant.ofEpochMilli(timeInMillis), ZoneOffset.UTC).truncatedTo(ChronoUnit.SECONDS).format(DateTimeFormatter.ISO_INSTANT);
        Intrinsics.checkNotNullExpressionValue(str, "{\n            ZonedDateT…er.ISO_INSTANT)\n        }");
        return str;
    }

    public final boolean isGPSEnabled$sse_stNormalRelease(@NotNull Context appContext) {
        LocationManager locationManager;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (isPermissionEnabled(appContext, "android.permission.ACCESS_FINE_LOCATION")) {
            int iM678041D041D041D041D = m678041D041D041D041D();
            if ((iM678041D041D041D041D * (f267041D041D041D041D + iM678041D041D041D041D)) % m677041D041D041D041D041D() != 0) {
                f268041D041D041D = m678041D041D041D041D();
                f266041D041D041D041D = m678041D041D041D041D();
            }
            Object systemService = appContext.getSystemService("location");
            if (systemService instanceof LocationManager) {
                locationManager = (LocationManager) systemService;
                int i = f268041D041D041D;
                if (((f267041D041D041D041D + i) * i) % f265041D041D041D041D041D != f266041D041D041D041D) {
                    f268041D041D041D = m678041D041D041D041D();
                    f266041D041D041D041D = 89;
                }
            } else {
                locationManager = null;
            }
            if (locationManager != null && locationManager.isProviderEnabled("gps")) {
                return true;
            }
        }
        return false;
    }

    public final boolean isWifiEnabled$sse_stNormalRelease(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Object systemService = appContext.getApplicationContext().getSystemService("wifi");
        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
        if (!isPermissionEnabled(appContext, "android.permission.ACCESS_WIFI_STATE") || wifiManager == null || 3 != wifiManager.getWifiState()) {
            return false;
        }
        int i = f268041D041D041D;
        if (((f267041D041D041D041D + i) * i) % f265041D041D041D041D041D != f266041D041D041D041D) {
            f268041D041D041D = m678041D041D041D041D();
            f266041D041D041D041D = m678041D041D041D041D();
        }
        int i2 = f268041D041D041D;
        if ((i2 * (m676041D041D041D041D041D() + i2)) % f265041D041D041D041D041D != 0) {
            f268041D041D041D = m678041D041D041D041D();
            f266041D041D041D041D = 38;
        }
        return true;
    }
}
