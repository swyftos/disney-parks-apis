package com.amplitude.android.utilities;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.Window;
import com.amplitude.android.Amplitude;
import com.amplitude.android.internal.fragments.FragmentActivityHandler;
import com.amplitude.android.internal.gestures.AutocaptureWindowCallback;
import com.amplitude.android.internal.gestures.NoCaptureWindowCallback;
import com.amplitude.android.internal.locators.ViewTargetLocators;
import com.amplitude.core.Storage;
import com.amplitude.core.events.EventOptions;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001b\u001c\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\u000fJ\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0005\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/amplitude/android/utilities/DefaultEventUtils;", "", "amplitude", "Lcom/amplitude/android/Amplitude;", "(Lcom/amplitude/android/Amplitude;)V", "isFragmentActivityAvailable", "", "()Z", "isFragmentActivityAvailable$delegate", "Lkotlin/Lazy;", "getReferrer", "Landroid/net/Uri;", "activity", "Landroid/app/Activity;", "startFragmentViewedEventTracking", "", "startUserInteractionEventTracking", "stopFragmentViewedEventTracking", "stopUserInteractionEventTracking", "trackAppBackgroundedEvent", "trackAppOpenedEvent", "packageInfo", "Landroid/content/pm/PackageInfo;", "isFromBackground", "trackAppUpdatedInstalledEvent", "trackDeepLinkOpenedEvent", "trackScreenViewedEvent", "Companion", "EventProperties", "EventTypes", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultEventUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultEventUtils.kt\ncom/amplitude/android/utilities/DefaultEventUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
public final class DefaultEventUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Amplitude amplitude;

    /* JADX INFO: renamed from: isFragmentActivityAvailable$delegate, reason: from kotlin metadata */
    private final Lazy isFragmentActivityAvailable;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amplitude/android/utilities/DefaultEventUtils$EventTypes;", "", "()V", "APPLICATION_BACKGROUNDED", "", "APPLICATION_INSTALLED", "APPLICATION_OPENED", "APPLICATION_UPDATED", "DEEP_LINK_OPENED", "ELEMENT_INTERACTED", "FRAGMENT_VIEWED", "SCREEN_VIEWED", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EventTypes {

        @NotNull
        public static final String APPLICATION_BACKGROUNDED = "[Amplitude] Application Backgrounded";

        @NotNull
        public static final String APPLICATION_INSTALLED = "[Amplitude] Application Installed";

        @NotNull
        public static final String APPLICATION_OPENED = "[Amplitude] Application Opened";

        @NotNull
        public static final String APPLICATION_UPDATED = "[Amplitude] Application Updated";

        @NotNull
        public static final String DEEP_LINK_OPENED = "[Amplitude] Deep Link Opened";

        @NotNull
        public static final String ELEMENT_INTERACTED = "[Amplitude] Element Interacted";

        @NotNull
        public static final String FRAGMENT_VIEWED = "[Amplitude] Fragment Viewed";

        @NotNull
        public static final EventTypes INSTANCE = new EventTypes();

        @NotNull
        public static final String SCREEN_VIEWED = "[Amplitude] Screen Viewed";

        private EventTypes() {
        }
    }

    public DefaultEventUtils(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        this.amplitude = amplitude;
        this.isFragmentActivityAvailable = LazyKt.lazy(new Function0() { // from class: com.amplitude.android.utilities.DefaultEventUtils.isFragmentActivityAvailable.2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m220invoke() {
                return Boolean.valueOf(LoadClass.INSTANCE.isClassAvailable("androidx.fragment.app.FragmentActivity", DefaultEventUtils.this.amplitude.getLogger()));
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amplitude/android/utilities/DefaultEventUtils$EventProperties;", "", "()V", "ACTION", "", "BUILD", "FRAGMENT_CLASS", "FRAGMENT_IDENTIFIER", "FRAGMENT_TAG", "FROM_BACKGROUND", "HIERARCHY", "LINK_REFERRER", "LINK_URL", "PREVIOUS_BUILD", "PREVIOUS_VERSION", "SCREEN_NAME", "TARGET_CLASS", "TARGET_RESOURCE", "TARGET_SOURCE", "TARGET_TAG", "TARGET_TEXT", "VERSION", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EventProperties {

        @NotNull
        public static final String ACTION = "[Amplitude] Action";

        @NotNull
        public static final String BUILD = "[Amplitude] Build";

        @NotNull
        public static final String FRAGMENT_CLASS = "[Amplitude] Fragment Class";

        @NotNull
        public static final String FRAGMENT_IDENTIFIER = "[Amplitude] Fragment Identifier";

        @NotNull
        public static final String FRAGMENT_TAG = "[Amplitude] Fragment Tag";

        @NotNull
        public static final String FROM_BACKGROUND = "[Amplitude] From Background";

        @NotNull
        public static final String HIERARCHY = "[Amplitude] Hierarchy";

        @NotNull
        public static final EventProperties INSTANCE = new EventProperties();

        @NotNull
        public static final String LINK_REFERRER = "[Amplitude] Link Referrer";

        @NotNull
        public static final String LINK_URL = "[Amplitude] Link URL";

        @NotNull
        public static final String PREVIOUS_BUILD = "[Amplitude] Previous Build";

        @NotNull
        public static final String PREVIOUS_VERSION = "[Amplitude] Previous Version";

        @NotNull
        public static final String SCREEN_NAME = "[Amplitude] Screen Name";

        @NotNull
        public static final String TARGET_CLASS = "[Amplitude] Target Class";

        @NotNull
        public static final String TARGET_RESOURCE = "[Amplitude] Target Resource";

        @NotNull
        public static final String TARGET_SOURCE = "[Amplitude] Target Source";

        @NotNull
        public static final String TARGET_TAG = "[Amplitude] Target Tag";

        @NotNull
        public static final String TARGET_TEXT = "[Amplitude] Target Text";

        @NotNull
        public static final String VERSION = "[Amplitude] Version";

        private EventProperties() {
        }
    }

    public final void trackAppUpdatedInstalledEvent(@NotNull PackageInfo packageInfo) {
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        String str = packageInfo.versionName;
        String string = DefaultEventUtilsKt.getVersionCode(packageInfo).toString();
        Storage storage = this.amplitude.getStorage();
        String str2 = storage.read(Storage.Constants.APP_VERSION);
        String str3 = storage.read(Storage.Constants.APP_BUILD);
        if (str3 == null) {
            com.amplitude.core.Amplitude.track$default(this.amplitude, EventTypes.APPLICATION_INSTALLED, MapsKt.mapOf(new Pair[]{TuplesKt.to(EventProperties.VERSION, str), TuplesKt.to(EventProperties.BUILD, string)}), (EventOptions) null, 4, (Object) null);
        } else if (!Intrinsics.areEqual(string, str3)) {
            com.amplitude.core.Amplitude.track$default(this.amplitude, EventTypes.APPLICATION_UPDATED, MapsKt.mapOf(new Pair[]{TuplesKt.to(EventProperties.PREVIOUS_VERSION, str2), TuplesKt.to(EventProperties.PREVIOUS_BUILD, str3), TuplesKt.to(EventProperties.VERSION, str), TuplesKt.to(EventProperties.BUILD, string)}), (EventOptions) null, 4, (Object) null);
        }
        BuildersKt.launch$default(this.amplitude.getAmplitudeScope(), this.amplitude.getStorageIODispatcher(), (CoroutineStart) null, new C01031(storage, str, string, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.amplitude.android.utilities.DefaultEventUtils$trackAppUpdatedInstalledEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C01031 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $currentBuild;
        final /* synthetic */ String $currentVersion;
        final /* synthetic */ Storage $storage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01031(Storage storage, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$storage = storage;
            this.$currentVersion = str;
            this.$currentBuild = str2;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new C01031(this.$storage, this.$currentVersion, this.$currentBuild, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Storage storage = this.$storage;
                Storage.Constants constants = Storage.Constants.APP_VERSION;
                String str = this.$currentVersion;
                Intrinsics.checkNotNullExpressionValue(str, "currentVersion");
                this.label = 1;
                if (storage.write(constants, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            Storage storage2 = this.$storage;
            Storage.Constants constants2 = Storage.Constants.APP_BUILD;
            String str2 = this.$currentBuild;
            this.label = 2;
            if (storage2.write(constants2, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final void trackAppOpenedEvent(@NotNull PackageInfo packageInfo, boolean isFromBackground) {
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        com.amplitude.core.Amplitude.track$default(this.amplitude, EventTypes.APPLICATION_OPENED, MapsKt.mapOf(new Pair[]{TuplesKt.to(EventProperties.FROM_BACKGROUND, Boolean.valueOf(isFromBackground)), TuplesKt.to(EventProperties.VERSION, packageInfo.versionName), TuplesKt.to(EventProperties.BUILD, DefaultEventUtilsKt.getVersionCode(packageInfo).toString())}), (EventOptions) null, 4, (Object) null);
    }

    public final void trackAppBackgroundedEvent() {
        com.amplitude.core.Amplitude.track$default(this.amplitude, EventTypes.APPLICATION_BACKGROUNDED, (Map) null, (EventOptions) null, 6, (Object) null);
    }

    public final void trackDeepLinkOpenedEvent(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = activity.getIntent();
        if (intent != null) {
            Uri referrer = getReferrer(activity);
            String string = referrer != null ? referrer.toString() : null;
            Uri data = intent.getData();
            if (data != null) {
                String string2 = data.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
                com.amplitude.core.Amplitude.track$default(this.amplitude, EventTypes.DEEP_LINK_OPENED, MapsKt.mapOf(new Pair[]{TuplesKt.to(EventProperties.LINK_URL, string2), TuplesKt.to(EventProperties.LINK_REFERRER, string)}), (EventOptions) null, 4, (Object) null);
            }
        }
    }

    public final void trackScreenViewedEvent(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            com.amplitude.core.Amplitude.track$default(this.amplitude, EventTypes.SCREEN_VIEWED, MapsKt.mapOf(TuplesKt.to(EventProperties.SCREEN_NAME, INSTANCE.getScreenName$android_release(activity))), (EventOptions) null, 4, (Object) null);
        } catch (PackageManager.NameNotFoundException e) {
            this.amplitude.getLogger().error("Failed to get activity info: " + e);
        } catch (Exception e2) {
            this.amplitude.getLogger().error("Failed to track screen viewed event: " + e2);
        }
    }

    public final void startUserInteractionEventTracking(@NotNull Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            Window.Callback callback = window.getCallback();
            if (callback == null) {
                callback = new NoCaptureWindowCallback();
            } else {
                Intrinsics.checkNotNullExpressionValue(callback, "window.callback ?: NoCaptureWindowCallback()");
            }
            window.setCallback(new AutocaptureWindowCallback(callback, activity, new DefaultEventUtils$startUserInteractionEventTracking$1$1(this.amplitude), (List) ViewTargetLocators.INSTANCE.getALL().invoke(this.amplitude.getLogger()), this.amplitude.getLogger(), null, null, null, 224, null));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.amplitude.getLogger().error("Failed to track user interaction event: Activity window is null");
        }
    }

    public final void stopUserInteractionEventTracking(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            Window.Callback callback = window.getCallback();
            AutocaptureWindowCallback autocaptureWindowCallback = callback instanceof AutocaptureWindowCallback ? (AutocaptureWindowCallback) callback : null;
            if (autocaptureWindowCallback != null) {
                Window.Callback delegate = autocaptureWindowCallback.getDelegate();
                window.setCallback(delegate instanceof NoCaptureWindowCallback ? null : delegate);
                return;
            }
            return;
        }
        this.amplitude.getLogger().error("Failed to stop user interaction event tracking: Activity window is null");
    }

    private final boolean isFragmentActivityAvailable() {
        return ((Boolean) this.isFragmentActivityAvailable.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: com.amplitude.android.utilities.DefaultEventUtils$startFragmentViewedEventTracking$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2 {
        AnonymousClass1(Object obj) {
            super(2, obj, Amplitude.class, "track", "track(Ljava/lang/String;Ljava/util/Map;Lcom/amplitude/core/events/EventOptions;)Lcom/amplitude/core/Amplitude;", 8);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (Map) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map map) {
            Intrinsics.checkNotNullParameter(str, "p0");
            com.amplitude.core.Amplitude.track$default((Amplitude) ((AdaptedFunctionReference) this).receiver, str, map, (EventOptions) null, 4, (Object) null);
        }
    }

    public final void startFragmentViewedEventTracking(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (isFragmentActivityAvailable()) {
            FragmentActivityHandler.INSTANCE.registerFragmentLifecycleCallbacks(activity, new AnonymousClass1(this.amplitude), this.amplitude.getLogger());
        }
    }

    public final void stopFragmentViewedEventTracking(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (isFragmentActivityAvailable()) {
            FragmentActivityHandler.INSTANCE.unregisterFragmentLifecycleCallbacks(activity, this.amplitude.getLogger());
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplitude/android/utilities/DefaultEventUtils$Companion;", "", "()V", "FRAGMENT_ACTIVITY_CLASS_NAME", "", "screenName", "Landroid/app/Activity;", "getScreenName$android_release", "(Landroid/app/Activity;)Ljava/lang/String;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final String getScreenName$android_release(@NotNull Activity activity) {
            CharSequence charSequenceLoadLabel;
            String string;
            Intrinsics.checkNotNullParameter(activity, "<this>");
            PackageManager packageManager = activity.getPackageManager();
            ActivityInfo activityInfo = packageManager != null ? packageManager.getActivityInfo(activity.getComponentName(), 128) : null;
            if (activityInfo != null && (charSequenceLoadLabel = activityInfo.loadLabel(packageManager)) != null && (string = charSequenceLoadLabel.toString()) != null) {
                return string;
            }
            if (activityInfo != null) {
                return activityInfo.name;
            }
            return null;
        }
    }

    private final Uri getReferrer(Activity activity) {
        return activity.getReferrer();
    }
}
