package com.segment.analytics.kotlin.android.plugins;

import android.app.Activity;
import android.os.Bundle;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000f"}, d2 = {"Lcom/segment/analytics/kotlin/android/plugins/AndroidLifecycle;", "", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface AndroidLifecycle {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onActivityCreated(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity, @Nullable Bundle bundle) {
        }

        public static void onActivityDestroyed(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity) {
        }

        public static void onActivityPaused(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity) {
        }

        public static void onActivityResumed(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity) {
        }

        public static void onActivitySaveInstanceState(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity, @Nullable Bundle bundle) {
        }

        public static void onActivityStarted(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity) {
        }

        public static void onActivityStopped(@NotNull AndroidLifecycle androidLifecycle, @Nullable Activity activity) {
        }
    }

    void onActivityCreated(@Nullable Activity activity, @Nullable Bundle savedInstanceState);

    void onActivityDestroyed(@Nullable Activity activity);

    void onActivityPaused(@Nullable Activity activity);

    void onActivityResumed(@Nullable Activity activity);

    void onActivitySaveInstanceState(@Nullable Activity activity, @Nullable Bundle outState);

    void onActivityStarted(@Nullable Activity activity);

    void onActivityStopped(@Nullable Activity activity);
}
