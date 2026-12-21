package com.amplitude.android.internal.fragments;

import android.app.Activity;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import com.amplitude.common.Logger;
import com.bumptech.glide.integration.webp.WebpHeaderParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@RequiresApi(WebpHeaderParser.MAX_WEBP_HEADER_SIZE)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\b\u001a\u00020\t*\u00020\n2*\u0010\u000b\u001a&\u0012\u0004\u0012\u00020\r\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e\u0012\u0004\u0012\u00020\t0\fj\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u0012\u001a\u00020\t*\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amplitude/android/internal/fragments/FragmentActivityHandler;", "", "()V", "callbacksMap", "Ljava/util/WeakHashMap;", "Landroidx/fragment/app/FragmentActivity;", "", "Lcom/amplitude/android/internal/fragments/AutocaptureFragmentLifecycleCallbacks;", "registerFragmentLifecycleCallbacks", "", "Landroid/app/Activity;", "track", "Lkotlin/Function2;", "", "", "Lcom/amplitude/android/internal/fragments/TrackEventCallback;", "logger", "Lcom/amplitude/common/Logger;", "unregisterFragmentLifecycleCallbacks", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFragmentActivityHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentActivityHandler.kt\ncom/amplitude/android/internal/fragments/FragmentActivityHandler\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,35:1\n361#2,7:36\n*S KotlinDebug\n*F\n+ 1 FragmentActivityHandler.kt\ncom/amplitude/android/internal/fragments/FragmentActivityHandler\n*L\n21#1:36,7\n*E\n"})
public final class FragmentActivityHandler {

    @NotNull
    public static final FragmentActivityHandler INSTANCE = new FragmentActivityHandler();
    private static final WeakHashMap callbacksMap = new WeakHashMap();

    private FragmentActivityHandler() {
    }

    public final void registerFragmentLifecycleCallbacks(@NotNull Activity activity, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(function2, "track");
        Intrinsics.checkNotNullParameter(logger, "logger");
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null) {
            AutocaptureFragmentLifecycleCallbacks autocaptureFragmentLifecycleCallbacks = new AutocaptureFragmentLifecycleCallbacks(function2, logger);
            fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(autocaptureFragmentLifecycleCallbacks, false);
            WeakHashMap weakHashMap = callbacksMap;
            Object arrayList = weakHashMap.get(fragmentActivity);
            if (arrayList == null) {
                arrayList = new ArrayList();
                weakHashMap.put(fragmentActivity, arrayList);
            }
            ((List) arrayList).add(autocaptureFragmentLifecycleCallbacks);
            return;
        }
        logger.debug("Activity is not a FragmentActivity");
    }

    public final void unregisterFragmentLifecycleCallbacks(@NotNull Activity activity, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null) {
            List list = (List) callbacksMap.remove(fragmentActivity);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fragmentActivity.getSupportFragmentManager().unregisterFragmentLifecycleCallbacks((AutocaptureFragmentLifecycleCallbacks) it.next());
                }
                return;
            }
            return;
        }
        logger.debug("Activity is not a FragmentActivity");
    }
}
