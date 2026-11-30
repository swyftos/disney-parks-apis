package org.chromium.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import internal.org.jni_zero.CalledByNative;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ApplicationStatus {
    private static final Map<Activity, Object> a = Collections.synchronizedMap(new HashMap());
    public static final Map<Activity, Integer> b = Collections.synchronizedMap(new HashMap());

    @SuppressLint({"SupportAnnotationUsage"})
    private static int c = 0;

    @SuppressLint({"StaticFieldLeak"})
    private static Activity d;
    private static b e;
    private static p<b> f;

    class a implements Runnable {

        /* JADX INFO: renamed from: org.chromium.base.ApplicationStatus$a$a, reason: collision with other inner class name */
        class C0082a implements b {
            C0082a() {
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApplicationStatus.e != null) {
                return;
            }
            ApplicationStatus.e = new C0082a();
            ApplicationStatus.f(ApplicationStatus.e);
        }
    }

    public interface b {
    }

    private ApplicationStatus() {
    }

    public static Activity c() {
        return d;
    }

    public static List<Activity> d() {
        ArrayList arrayList;
        Map<Activity, Object> map = a;
        synchronized (map) {
            arrayList = new ArrayList(map.keySet());
        }
        return arrayList;
    }

    public static boolean e() {
        boolean z;
        synchronized (a) {
            z = c != 0;
        }
        return z;
    }

    public static void f(b bVar) {
        if (f == null) {
            f = new p<>();
        }
        f.g(bVar);
    }

    public static void g(b bVar) {
        p<b> pVar = f;
        if (pVar == null) {
            return;
        }
        pVar.q(bVar);
    }

    @CalledByNative
    public static int getStateForApplication() {
        int i;
        synchronized (a) {
            i = c;
        }
        return i;
    }

    @CalledByNative
    public static boolean hasVisibleActivities() {
        int stateForApplication = getStateForApplication();
        return stateForApplication == 1 || stateForApplication == 2;
    }

    @CalledByNative
    private static void registerThreadSafeNativeApplicationStateListener() {
        ThreadUtils.g(new a());
    }
}
