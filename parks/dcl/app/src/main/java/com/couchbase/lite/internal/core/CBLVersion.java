package com.couchbase.lite.internal.core;

import android.os.Build;
import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.couchbase.lite.BuildConfig;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class CBLVersion {
    private static final String LIB_INFO_TMPLT = "%s/%s, Commit/%s Core/%s";
    private static final String SYS_INFO_TMPLT = "Java; Android %s; %s";
    private static final String USER_AGENT_TMPLT = "CouchbaseLite/%s (%s) %s";
    private static final String VERSION_INFO_TMPLT = "CouchbaseLite Android v%s@%s (%s at %s) on %s";
    private static final AtomicReference<String> USER_AGENT = new AtomicReference<>();
    private static final AtomicReference<String> VERSION_INFO = new AtomicReference<>();
    private static final AtomicReference<String> LIB_INFO = new AtomicReference<>();
    private static final AtomicReference<String> SYS_INFO = new AtomicReference<>();

    private CBLVersion() {
    }

    public static String getUserAgent() {
        AtomicReference<String> atomicReference = USER_AGENT;
        String str = atomicReference.get();
        if (str != null) {
            return str;
        }
        String str2 = String.format(Locale.ENGLISH, USER_AGENT_TMPLT, "3.2.4-2", getSysInfo(), getLibInfo());
        MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, str2);
        return str2;
    }

    public static String getVersionInfo() {
        AtomicReference<String> atomicReference = VERSION_INFO;
        String str = atomicReference.get();
        if (str != null) {
            return str;
        }
        String str2 = String.format(Locale.ENGLISH, VERSION_INFO_TMPLT, "3.2.4-2", Integer.valueOf(CouchbaseLiteInternal.getContext().getApplicationInfo().targetSdkVersion), getLibInfo(), BuildConfig.BUILD_TIME, getSysInfo());
        MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, str2);
        return str2;
    }

    public static String getLibInfo() {
        AtomicReference<String> atomicReference = LIB_INFO;
        String str = atomicReference.get();
        if (str != null) {
            return str;
        }
        String str2 = String.format(Locale.ENGLISH, LIB_INFO_TMPLT, "EE", "release", "05573305a5@aab1eef12853", C4.getVersion());
        MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, str2);
        return str2;
    }

    public static String getSysInfo() {
        AtomicReference<String> atomicReference = SYS_INFO;
        String str = atomicReference.get();
        if (str != null) {
            return str;
        }
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.MODEL;
        Locale locale = Locale.ENGLISH;
        if (str2.length() <= 0) {
            str2 = "unknown";
        }
        if (str3.length() <= 0) {
            str3 = "unknown";
        }
        String str4 = String.format(locale, SYS_INFO_TMPLT, str2, str3);
        MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, str4);
        return str4;
    }
}
