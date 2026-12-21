package com.amplitude.android.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.Window;
import com.amplitude.android.internal.locators.ViewTargetLocator;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.common.Logger;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001cBq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/amplitude/android/internal/gestures/AutocaptureWindowCallback;", "Lcom/amplitude/android/internal/gestures/WindowCallbackAdapter;", "delegate", "Landroid/view/Window$Callback;", "activity", "Landroid/app/Activity;", "track", "Lkotlin/Function2;", "", "", "", "", "viewTargetLocators", "", "Lcom/amplitude/android/internal/locators/ViewTargetLocator;", "logger", "Lcom/amplitude/common/Logger;", "motionEventObtainer", "Lcom/amplitude/android/internal/gestures/AutocaptureWindowCallback$MotionEventObtainer;", "gestureListener", "Lcom/amplitude/android/internal/gestures/AutocaptureGestureListener;", "gestureDetector", "Landroid/view/GestureDetector;", "(Landroid/view/Window$Callback;Landroid/app/Activity;Lkotlin/jvm/functions/Function2;Ljava/util/List;Lcom/amplitude/common/Logger;Lcom/amplitude/android/internal/gestures/AutocaptureWindowCallback$MotionEventObtainer;Lcom/amplitude/android/internal/gestures/AutocaptureGestureListener;Landroid/view/GestureDetector;)V", "dispatchTouchEvent", "", DatabaseConstants.EVENT_FIELD, "Landroid/view/MotionEvent;", "MotionEventObtainer", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutocaptureWindowCallback extends WindowCallbackAdapter {
    private final GestureDetector gestureDetector;
    private final AutocaptureGestureListener gestureListener;
    private final Logger logger;
    private final MotionEventObtainer motionEventObtainer;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AutocaptureWindowCallback(Window.Callback callback, Activity activity, Function2 function2, List list, Logger logger, MotionEventObtainer motionEventObtainer, AutocaptureGestureListener autocaptureGestureListener, GestureDetector gestureDetector, int i, DefaultConstructorMarker defaultConstructorMarker) {
        MotionEventObtainer motionEventObtainer2 = (i & 32) != 0 ? new MotionEventObtainer() { // from class: com.amplitude.android.internal.gestures.AutocaptureWindowCallback.1
        } : motionEventObtainer;
        AutocaptureGestureListener autocaptureGestureListener2 = (i & 64) != 0 ? new AutocaptureGestureListener(activity, function2, logger, list) : autocaptureGestureListener;
        this(callback, activity, function2, list, logger, motionEventObtainer2, autocaptureGestureListener2, (i & 128) != 0 ? new GestureDetector(activity, autocaptureGestureListener2) : gestureDetector);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutocaptureWindowCallback(@NotNull Window.Callback callback, @NotNull Activity activity, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2, @NotNull List<? extends ViewTargetLocator> list, @NotNull Logger logger, @NotNull MotionEventObtainer motionEventObtainer, @NotNull AutocaptureGestureListener autocaptureGestureListener, @NotNull GestureDetector gestureDetector) {
        super(callback);
        Intrinsics.checkNotNullParameter(callback, "delegate");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function2, "track");
        Intrinsics.checkNotNullParameter(list, "viewTargetLocators");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(motionEventObtainer, "motionEventObtainer");
        Intrinsics.checkNotNullParameter(autocaptureGestureListener, "gestureListener");
        Intrinsics.checkNotNullParameter(gestureDetector, "gestureDetector");
        this.logger = logger;
        this.motionEventObtainer = motionEventObtainer;
        this.gestureListener = autocaptureGestureListener;
        this.gestureDetector = gestureDetector;
    }

    @Override // com.amplitude.android.internal.gestures.WindowCallbackAdapter, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent event) {
        if (event != null) {
            MotionEvent motionEventObtain = this.motionEventObtainer.obtain(event);
            try {
                try {
                    this.gestureDetector.onTouchEvent(motionEventObtain);
                } catch (Exception e) {
                    this.logger.error("Error handling touch event: " + e);
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                motionEventObtain.recycle();
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/amplitude/android/internal/gestures/AutocaptureWindowCallback$MotionEventObtainer;", "", "obtain", "Landroid/view/MotionEvent;", "origin", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface MotionEventObtainer {
        @NotNull
        default MotionEvent obtain(@NotNull MotionEvent origin) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            MotionEvent motionEventObtain = MotionEvent.obtain(origin);
            Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(origin)");
            return motionEventObtain;
        }
    }
}
