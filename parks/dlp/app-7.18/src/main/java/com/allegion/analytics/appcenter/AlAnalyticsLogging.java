package com.allegion.analytics.appcenter;

import android.annotation.SuppressLint;
import android.app.Application;
import android.util.Log;
import com.allegion.logging.AlLog;
import com.allegion.logging.AlLogging;
import com.allegion.logging.entry.IAlEntry;
import com.microsoft.appcenter.AppCenter;
import com.microsoft.appcenter.analytics.Analytics;
import com.microsoft.appcenter.crashes.Crashes;
import com.microsoft.appcenter.distribute.Distribute;
import com.microsoft.appcenter.utils.async.AppCenterConsumer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\b\u0010\b\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/allegion/analytics/appcenter/AlAnalyticsLogging;", "", "()V", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "addAppCenterAnalyticsLogger", "", "addAppCenterExceptionLogger", "clearLoggers", "initialize", "config", "Lcom/allegion/analytics/appcenter/AlAnalyticsConfig;", "onUnexpectedError", "e", "", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlAnalyticsLogging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlAnalyticsLogging.kt\ncom/allegion/analytics/appcenter/AlAnalyticsLogging\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,129:1\n37#2,2:130\n*S KotlinDebug\n*F\n+ 1 AlAnalyticsLogging.kt\ncom/allegion/analytics/appcenter/AlAnalyticsLogging\n*L\n51#1:130,2\n*E\n"})
public final class AlAnalyticsLogging {

    @NotNull
    public static final AlAnalyticsLogging INSTANCE = new AlAnalyticsLogging();

    @NotNull
    private static final CompositeDisposable subscriptions = new CompositeDisposable();

    private AlAnalyticsLogging() {
    }

    @JvmStatic
    public static final void initialize(@NotNull AlAnalyticsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        List listMutableListOf = CollectionsKt.mutableListOf(new Class[]{Analytics.class});
        if (config.getTrackCrashes()) {
            listMutableListOf.add(Crashes.class);
        }
        if (config.getEnableDistribute()) {
            listMutableListOf.add(Distribute.class);
        }
        Distribute.setUpdateTrack(2);
        Application application = config.getApplication();
        String appSecretKey = config.getAppSecretKey();
        Class[] clsArr = (Class[]) listMutableListOf.toArray(new Class[0]);
        AppCenter.start(application, appSecretKey, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        Analytics.setEnabled(true);
        if (config.getTrackCrashes()) {
            Crashes.setEnabled(true);
        }
        if (config.getEnableDistribute()) {
            Distribute.setEnabled(true);
            Distribute.setEnabledForDebuggableBuild(true);
        }
        Analytics.isEnabled().thenAccept(new AppCenterConsumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda1
            public final void accept(Object obj) {
                AlAnalyticsLogging.initialize$lambda$2((Boolean) obj);
            }
        });
        Crashes.isEnabled().thenAccept(new AppCenterConsumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda2
            public final void accept(Object obj) {
                AlAnalyticsLogging.initialize$lambda$5((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$2(Boolean bool) {
        AlLog.d("AppCenter.Analytics isEnabled: %s", bool);
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            CompositeDisposable compositeDisposable = subscriptions;
            Observable<IAlEntry> entries = AlLogging.getEntries();
            final AlAnalyticsLogging$initialize$1$1 alAnalyticsLogging$initialize$1$1 = new AlAnalyticsLogging$initialize$1$1(AlAppCenterAnalyticsLogger.INSTANCE);
            Consumer consumer = new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda10
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$2$lambda$0(alAnalyticsLogging$initialize$1$1, obj);
                }
            };
            final AlAnalyticsLogging$initialize$1$2 alAnalyticsLogging$initialize$1$2 = new AlAnalyticsLogging$initialize$1$2(INSTANCE);
            compositeDisposable.add(entries.subscribe(consumer, new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda11
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$2$lambda$1(alAnalyticsLogging$initialize$1$2, obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$2$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$2$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$5(Boolean bool) {
        AlLog.d("AppCenter.Crashes isEnabled: %s", bool);
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            CompositeDisposable compositeDisposable = subscriptions;
            Observable<IAlEntry> entries = AlLogging.getEntries();
            final AlAnalyticsLogging$initialize$2$1 alAnalyticsLogging$initialize$2$1 = new AlAnalyticsLogging$initialize$2$1(AlAppCenterExceptionLogger.INSTANCE);
            Consumer consumer = new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda3
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$5$lambda$3(alAnalyticsLogging$initialize$2$1, obj);
                }
            };
            final AlAnalyticsLogging$initialize$2$2 alAnalyticsLogging$initialize$2$2 = new AlAnalyticsLogging$initialize$2$2(INSTANCE);
            compositeDisposable.add(entries.subscribe(consumer, new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda4
                public final void accept(Object obj) {
                    AlAnalyticsLogging.initialize$lambda$5$lambda$4(alAnalyticsLogging$initialize$2$2, obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$5$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$5$lambda$4(Function1 function1, Object obj) {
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

    @JvmStatic
    public static final void addAppCenterAnalyticsLogger() {
        Analytics.isEnabled().thenAccept(new AppCenterConsumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda9
            public final void accept(Object obj) {
                AlAnalyticsLogging.addAppCenterAnalyticsLogger$lambda$8((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAppCenterAnalyticsLogger$lambda$8(Boolean bool) {
        AlLog.d("AppCenter.Analytics isEnabled: %s", bool);
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            CompositeDisposable compositeDisposable = subscriptions;
            Observable<IAlEntry> entries = AlLogging.getEntries();
            final AlAnalyticsLogging$addAppCenterAnalyticsLogger$1$1 alAnalyticsLogging$addAppCenterAnalyticsLogger$1$1 = new AlAnalyticsLogging$addAppCenterAnalyticsLogger$1$1(AlAppCenterAnalyticsLogger.INSTANCE);
            Consumer consumer = new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda7
                public final void accept(Object obj) {
                    AlAnalyticsLogging.addAppCenterAnalyticsLogger$lambda$8$lambda$6(alAnalyticsLogging$addAppCenterAnalyticsLogger$1$1, obj);
                }
            };
            final AlAnalyticsLogging$addAppCenterAnalyticsLogger$1$2 alAnalyticsLogging$addAppCenterAnalyticsLogger$1$2 = new AlAnalyticsLogging$addAppCenterAnalyticsLogger$1$2(INSTANCE);
            compositeDisposable.add(entries.subscribe(consumer, new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda8
                public final void accept(Object obj) {
                    AlAnalyticsLogging.addAppCenterAnalyticsLogger$lambda$8$lambda$7(alAnalyticsLogging$addAppCenterAnalyticsLogger$1$2, obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAppCenterAnalyticsLogger$lambda$8$lambda$6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAppCenterAnalyticsLogger$lambda$8$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    @JvmStatic
    public static final void addAppCenterExceptionLogger() {
        Crashes.isEnabled().thenAccept(new AppCenterConsumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda0
            public final void accept(Object obj) {
                AlAnalyticsLogging.addAppCenterExceptionLogger$lambda$11((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAppCenterExceptionLogger$lambda$11(Boolean bool) {
        AlLog.d("AppCenter.Crashes isEnabled: %s", bool);
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            CompositeDisposable compositeDisposable = subscriptions;
            Observable<IAlEntry> entries = AlLogging.getEntries();
            final AlAnalyticsLogging$addAppCenterExceptionLogger$1$1 alAnalyticsLogging$addAppCenterExceptionLogger$1$1 = new AlAnalyticsLogging$addAppCenterExceptionLogger$1$1(AlAppCenterExceptionLogger.INSTANCE);
            Consumer consumer = new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda5
                public final void accept(Object obj) {
                    AlAnalyticsLogging.addAppCenterExceptionLogger$lambda$11$lambda$9(alAnalyticsLogging$addAppCenterExceptionLogger$1$1, obj);
                }
            };
            final AlAnalyticsLogging$addAppCenterExceptionLogger$1$2 alAnalyticsLogging$addAppCenterExceptionLogger$1$2 = new AlAnalyticsLogging$addAppCenterExceptionLogger$1$2(INSTANCE);
            compositeDisposable.add(entries.subscribe(consumer, new Consumer() { // from class: com.allegion.analytics.appcenter.AlAnalyticsLogging$$ExternalSyntheticLambda6
                public final void accept(Object obj) {
                    AlAnalyticsLogging.addAppCenterExceptionLogger$lambda$11$lambda$10(alAnalyticsLogging$addAppCenterExceptionLogger$1$2, obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAppCenterExceptionLogger$lambda$11$lambda$10(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAppCenterExceptionLogger$lambda$11$lambda$9(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }
}
