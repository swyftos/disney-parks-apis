package com.amplitude.android.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.VisibleForTesting;
import com.amplitude.android.internal.ViewHierarchyScanner;
import com.amplitude.android.internal.ViewTarget;
import com.amplitude.android.internal.locators.ViewTargetLocator;
import com.amplitude.android.utilities.DefaultEventUtils;
import com.amplitude.common.Logger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J*\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J*\u0010\u001d\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amplitude/android/internal/gestures/AutocaptureGestureListener;", "Landroid/view/GestureDetector$OnGestureListener;", "activity", "Landroid/app/Activity;", "track", "Lkotlin/Function2;", "", "", "", "", "logger", "Lcom/amplitude/common/Logger;", "viewTargetLocators", "", "Lcom/amplitude/android/internal/locators/ViewTargetLocator;", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;Lcom/amplitude/common/Logger;Ljava/util/List;)V", "activityRef", "Ljava/lang/ref/WeakReference;", "onDown", "", "e", "Landroid/view/MotionEvent;", "onFling", "e1", "e2", "velocityX", "", "velocityY", "onLongPress", "onScroll", "distanceX", "distanceY", "onShowPress", "onSingleTapUp", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@VisibleForTesting(otherwise = 3)
@SourceDebugExtension({"SMAP\nAutocaptureGestureListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutocaptureGestureListener.kt\ncom/amplitude/android/internal/gestures/AutocaptureGestureListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class AutocaptureGestureListener implements GestureDetector.OnGestureListener {
    private final WeakReference activityRef;
    private final Logger logger;
    private final Function2 track;
    private final List viewTargetLocators;

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float velocityX, float velocityY) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float distanceX, float distanceY) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public AutocaptureGestureListener(@NotNull Activity activity, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2, @NotNull Logger logger, @NotNull List<? extends ViewTargetLocator> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function2, "track");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(list, "viewTargetLocators");
        this.track = function2;
        this.logger = logger;
        this.viewTargetLocators = list;
        this.activityRef = new WeakReference(activity);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(@NotNull MotionEvent e) {
        Window window;
        View decorView;
        Intrinsics.checkNotNullParameter(e, "e");
        Activity activity = (Activity) this.activityRef.get();
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            this.logger.error("DecorView is null in onSingleTapUp()");
            Unit unit = Unit.INSTANCE;
            return false;
        }
        ViewTarget viewTargetFindTarget = ViewHierarchyScanner.findTarget(decorView, new Pair(Float.valueOf(e.getX()), Float.valueOf(e.getY())), this.viewTargetLocators, ViewTarget.Type.Clickable, this.logger);
        if (viewTargetFindTarget == null) {
            this.logger.warn("Unable to find click target. No event captured.");
            Unit unit2 = Unit.INSTANCE;
            return false;
        }
        Pair pair = TuplesKt.to(DefaultEventUtils.EventProperties.ACTION, "touch");
        Pair pair2 = TuplesKt.to(DefaultEventUtils.EventProperties.TARGET_CLASS, viewTargetFindTarget.getClassName());
        Pair pair3 = TuplesKt.to(DefaultEventUtils.EventProperties.TARGET_RESOURCE, viewTargetFindTarget.getResourceName());
        Pair pair4 = TuplesKt.to(DefaultEventUtils.EventProperties.TARGET_TAG, viewTargetFindTarget.getTag());
        Pair pair5 = TuplesKt.to(DefaultEventUtils.EventProperties.TARGET_TEXT, viewTargetFindTarget.getText());
        Pair pair6 = TuplesKt.to(DefaultEventUtils.EventProperties.TARGET_SOURCE, CollectionsKt.joinToString$default(StringsKt.split$default(StringsKt.replace$default(viewTargetFindTarget.getSource(), "_", " ", false, 4, (Object) null), new String[]{" "}, false, 0, 6, (Object) null), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.amplitude.android.internal.gestures.AutocaptureGestureListener.onSingleTapUp.1
            public final CharSequence invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                sb.append((Object) upperCase);
                String strSubstring = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                return sb.toString();
            }
        }, 30, (Object) null));
        Pair pair7 = TuplesKt.to(DefaultEventUtils.EventProperties.HIERARCHY, viewTargetFindTarget.getHierarchy());
        String screenName$android_release = null;
        try {
            Activity activity2 = (Activity) this.activityRef.get();
            if (activity2 != null) {
                screenName$android_release = DefaultEventUtils.INSTANCE.getScreenName$android_release(activity2);
            }
        } catch (Exception e2) {
            this.logger.error("Error getting screen name: " + e2);
        }
        this.track.invoke(DefaultEventUtils.EventTypes.ELEMENT_INTERACTED, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(DefaultEventUtils.EventProperties.SCREEN_NAME, screenName$android_release)}));
        return false;
    }
}
