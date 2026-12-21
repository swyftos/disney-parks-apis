package com.amplitude.android.internal.fragments;

import android.app.Activity;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.amplitude.android.utilities.DefaultEventUtils;
import com.amplitude.common.Logger;
import com.bumptech.glide.integration.webp.WebpHeaderParser;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@RequiresApi(WebpHeaderParser.MAX_WEBP_HEADER_SIZE)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B9\u0012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0003j\u0002`\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0003j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amplitude/android/internal/fragments/AutocaptureFragmentLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "track", "Lkotlin/Function2;", "", "", "", "", "Lcom/amplitude/android/internal/fragments/TrackEventCallback;", "logger", "Lcom/amplitude/common/Logger;", "(Lkotlin/jvm/functions/Function2;Lcom/amplitude/common/Logger;)V", "onFragmentResumed", "fm", "Landroidx/fragment/app/FragmentManager;", "f", "Landroidx/fragment/app/Fragment;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutocaptureFragmentLifecycleCallbacks extends FragmentManager.FragmentLifecycleCallbacks {
    private final Logger logger;
    private final Function2 track;

    public AutocaptureFragmentLifecycleCallbacks(@NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(function2, "track");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.track = function2;
        this.logger = logger;
    }

    public void onFragmentResumed(@NotNull FragmentManager fm, @NotNull Fragment f) {
        Object obj;
        Object obj2;
        String screenName$android_release;
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(f, "f");
        super.onFragmentResumed(fm, f);
        String canonicalName = f.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = f.getClass().getSimpleName();
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(f.getResources().getResourceEntryName(f.getId()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.logger.error("Failed to get resource entry name: " + th2);
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        try {
            Activity activity = f.getActivity();
            if (activity != null) {
                DefaultEventUtils.Companion companion3 = DefaultEventUtils.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                screenName$android_release = companion3.getScreenName$android_release(activity);
            } else {
                screenName$android_release = null;
            }
            obj2 = Result.constructor-impl(screenName$android_release);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            this.logger.error("Failed to get screen name: " + th4);
        }
        this.track.invoke(DefaultEventUtils.EventTypes.FRAGMENT_VIEWED, MapsKt.mapOf(new Pair[]{TuplesKt.to(DefaultEventUtils.EventProperties.FRAGMENT_CLASS, canonicalName), TuplesKt.to(DefaultEventUtils.EventProperties.FRAGMENT_IDENTIFIER, str), TuplesKt.to(DefaultEventUtils.EventProperties.SCREEN_NAME, (String) (Result.isFailure-impl(obj2) ? null : obj2)), TuplesKt.to(DefaultEventUtils.EventProperties.FRAGMENT_TAG, f.getTag())}));
    }
}
