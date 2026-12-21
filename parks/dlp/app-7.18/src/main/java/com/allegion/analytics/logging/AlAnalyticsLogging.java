package com.allegion.analytics.logging;

import android.annotation.SuppressLint;
import android.util.Log;
import com.allegion.analytics.config.AlAmplitudeAnalyticsConfig;
import com.allegion.analytics.config.AlAnalyticsInstanceProvider;
import com.allegion.analytics.config.AlSegmentAnalyticsConfig;
import com.allegion.analytics.config.IAlAmplitudeAnalyticsConfig;
import com.allegion.analytics.config.IAlSegmentAnalyticsConfig;
import com.allegion.logging.AlLogging;
import com.allegion.logging.entry.IAlEntry;
import com.amplitude.android.Amplitude;
import com.segment.analytics.kotlin.core.Analytics;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.TestOnly;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\r\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\bJ\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0001H\u0007J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0003J\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/allegion/analytics/logging/AlAnalyticsLogging;", "", "()V", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "clearLoggers", "", "getSubscription", "getSubscription$Analytics_release", "initialize", "config", "onUnexpectedError", "e", "", "setMockedSubscription", "mockedSubscription", "setMockedSubscription$Analytics_release", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlAnalyticsLogging {

    @NotNull
    public static final AlAnalyticsLogging INSTANCE = new AlAnalyticsLogging();

    @NotNull
    private static CompositeDisposable subscriptions = new CompositeDisposable();

    private AlAnalyticsLogging() {
    }

    @JvmStatic
    public static final void initialize(@NotNull Object config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof AlAmplitudeAnalyticsConfig) {
            AlAnalyticsInstanceProvider alAnalyticsInstanceProvider = AlAnalyticsInstanceProvider.INSTANCE;
            if (alAnalyticsInstanceProvider.checkForSampleRate(((AlAmplitudeAnalyticsConfig) config).getSampleRate())) {
                Log.d("Amplitude initialize: ", "sample rate exceeded!");
                return;
            }
            final Amplitude amplitudeInitializeAmplitudeAnalytics = alAnalyticsInstanceProvider.initializeAmplitudeAnalytics((IAlAmplitudeAnalyticsConfig) config);
            CompositeDisposable compositeDisposable = subscriptions;
            Observable<IAlEntry> entries = AlLogging.getEntries();
            final Function1<IAlEntry, Unit> function1 = new Function1<IAlEntry, Unit>() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging.initialize.1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((IAlEntry) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(IAlEntry iAlEntry) {
                    Amplitude amplitude = amplitudeInitializeAmplitudeAnalytics;
                    Intrinsics.checkNotNull(iAlEntry);
                    AlAmplitudeAnalyticsLogger.writeEntry$Analytics_release(amplitude, iAlEntry);
                }
            };
            Consumer consumer = new Consumer() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging$$ExternalSyntheticLambda0
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$0(function1, obj);
                }
            };
            final AnonymousClass2 anonymousClass2 = new Function1<Throwable, Unit>() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging.initialize.2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable th) {
                    AlAnalyticsLogging.INSTANCE.onUnexpectedError(th);
                }
            };
            compositeDisposable.add(entries.subscribe(consumer, new Consumer() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging$$ExternalSyntheticLambda1
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$1(anonymousClass2, obj);
                }
            }));
            return;
        }
        if (config instanceof AlSegmentAnalyticsConfig) {
            final Analytics analyticsInitializeSegmentAnalytics = AlAnalyticsInstanceProvider.INSTANCE.initializeSegmentAnalytics((IAlSegmentAnalyticsConfig) config);
            CompositeDisposable compositeDisposable2 = subscriptions;
            Observable<IAlEntry> entries2 = AlLogging.getEntries();
            final Function1<IAlEntry, Unit> function2 = new Function1<IAlEntry, Unit>() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging.initialize.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((IAlEntry) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(IAlEntry iAlEntry) {
                    Analytics analytics = analyticsInitializeSegmentAnalytics;
                    Intrinsics.checkNotNull(iAlEntry);
                    AlSegmentAnalyticsLogger.writeEntry$Analytics_release(analytics, iAlEntry);
                }
            };
            Consumer consumer2 = new Consumer() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging$$ExternalSyntheticLambda2
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$2(function2, obj);
                }
            };
            final AnonymousClass4 anonymousClass4 = new Function1<Throwable, Unit>() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging.initialize.4
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable th) {
                    AlAnalyticsLogging.INSTANCE.onUnexpectedError(th);
                }
            };
            compositeDisposable2.add(entries2.subscribe(consumer2, new Consumer() { // from class: com.allegion.analytics.logging.AlAnalyticsLogging$$ExternalSyntheticLambda3
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$3(anonymousClass4, obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"LogNotTimber"})
    public final void onUnexpectedError(Throwable e) {
        Log.e("AlLog", "Unexpected Error", e);
    }

    @JvmStatic
    public static final void clearLoggers() {
        subscriptions.clear();
    }

    @TestOnly
    public final void setMockedSubscription$Analytics_release(@NotNull CompositeDisposable mockedSubscription) {
        Intrinsics.checkNotNullParameter(mockedSubscription, "mockedSubscription");
        subscriptions = mockedSubscription;
    }

    @TestOnly
    @NotNull
    public final CompositeDisposable getSubscription$Analytics_release() {
        return subscriptions;
    }
}
