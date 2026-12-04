package com.allegion.analytics;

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
import io.reactivex.disposables.CompositeDisposable;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\b\u0010\b\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/allegion/analytics/AlAnalyticsLogging;", "", "()V", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "addAppCenterAnalyticsLogger", "", "addAppCenterExceptionLogger", "clearLoggers", "initialize", "config", "Lcom/allegion/analytics/AlAnalyticsConfig;", "onUnexpectedError", "e", "", "Analytics_release"}, k = 1, mv = {1, 1, 15})
public final class AlAnalyticsLogging {
    public static final AlAnalyticsLogging INSTANCE = new AlAnalyticsLogging();
    private static final CompositeDisposable subscriptions = new CompositeDisposable();

    private AlAnalyticsLogging() {
    }

    public static final /* synthetic */ CompositeDisposable access$getSubscriptions$p(AlAnalyticsLogging alAnalyticsLogging) {
        return subscriptions;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @JvmStatic
    public static final void initialize(@NotNull AlAnalyticsConfig config) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(config, "config");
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
        Object[] array = listMutableListOf.toArray(new Class[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Class[] clsArr = (Class[]) array;
        AppCenter.start(application, appSecretKey, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        Analytics.setEnabled(true);
        if (config.getTrackCrashes()) {
            Crashes.setEnabled(true);
        }
        if (config.getEnableDistribute()) {
            Distribute.setEnabled(true);
            Distribute.setEnabledForDebuggableBuild(true);
        }
        Analytics.isEnabled().thenAccept(new AppCenterConsumer<Boolean>() { // from class: com.allegion.analytics.AlAnalyticsLogging.initialize.1

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$initialize$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/allegion/logging/entry/IAlEntry;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class C00111 extends FunctionReference implements Function1<IAlEntry, Unit> {
                C00111(AlAppCenterAnalyticsLogger alAppCenterAnalyticsLogger) {
                    super(1, alAppCenterAnalyticsLogger);
                }

                public final String getName() {
                    return "writeEntry";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAppCenterAnalyticsLogger.class);
                }

                public final String getSignature() {
                    return "writeEntry$Analytics_release(Lcom/allegion/logging/entry/IAlEntry;)V";
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                    invoke((IAlEntry) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                public final void invoke(@NotNull IAlEntry iAlEntry) throws TypeCastException {
                    Intrinsics.checkParameterIsNotNull(iAlEntry, "p1");
                    AlAppCenterAnalyticsLogger.writeEntry$Analytics_release(iAlEntry);
                }
            }

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$initialize$1$2, reason: invalid class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", "e", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class AnonymousClass2 extends FunctionReference implements Function1<Throwable, Unit> {
                AnonymousClass2(AlAnalyticsLogging alAnalyticsLogging) {
                    super(1, alAnalyticsLogging);
                }

                public final String getName() {
                    return "onUnexpectedError";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAnalyticsLogging.class);
                }

                public final String getSignature() {
                    return "onUnexpectedError(Ljava/lang/Throwable;)V";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Throwable th) {
                    ((AlAnalyticsLogging) ((CallableReference) this).receiver).onUnexpectedError(th);
                }
            }

            public final void accept(Boolean bool) {
                AlLog.d("AppCenter.Analytics isEnabled: %s", bool);
                Intrinsics.checkExpressionValueIsNotNull(bool, "isEnabled");
                if (bool.booleanValue()) {
                    AlAnalyticsLogging alAnalyticsLogging = AlAnalyticsLogging.INSTANCE;
                    AlAnalyticsLogging.access$getSubscriptions$p(alAnalyticsLogging).add(AlLogging.getEntries().subscribe(new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new C00111(AlAppCenterAnalyticsLogger.INSTANCE)), new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new AnonymousClass2(alAnalyticsLogging))));
                }
            }
        });
        Crashes.isEnabled().thenAccept(new AppCenterConsumer<Boolean>() { // from class: com.allegion.analytics.AlAnalyticsLogging.initialize.2

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$initialize$2$1, reason: invalid class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/allegion/logging/entry/IAlEntry;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function1<IAlEntry, Unit> {
                AnonymousClass1(AlAppCenterExceptionLogger alAppCenterExceptionLogger) {
                    super(1, alAppCenterExceptionLogger);
                }

                public final String getName() {
                    return "writeEntry";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAppCenterExceptionLogger.class);
                }

                public final String getSignature() {
                    return "writeEntry$Analytics_release(Lcom/allegion/logging/entry/IAlEntry;)V";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((IAlEntry) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull IAlEntry iAlEntry) {
                    Intrinsics.checkParameterIsNotNull(iAlEntry, "p1");
                    AlAppCenterExceptionLogger.writeEntry$Analytics_release(iAlEntry);
                }
            }

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$initialize$2$2, reason: invalid class name and collision with other inner class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", "e", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class C00122 extends FunctionReference implements Function1<Throwable, Unit> {
                C00122(AlAnalyticsLogging alAnalyticsLogging) {
                    super(1, alAnalyticsLogging);
                }

                public final String getName() {
                    return "onUnexpectedError";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAnalyticsLogging.class);
                }

                public final String getSignature() {
                    return "onUnexpectedError(Ljava/lang/Throwable;)V";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Throwable th) {
                    ((AlAnalyticsLogging) ((CallableReference) this).receiver).onUnexpectedError(th);
                }
            }

            public final void accept(Boolean bool) {
                AlLog.d("AppCenter.Crashes isEnabled: %s", bool);
                Intrinsics.checkExpressionValueIsNotNull(bool, "isEnabled");
                if (bool.booleanValue()) {
                    AlAnalyticsLogging alAnalyticsLogging = AlAnalyticsLogging.INSTANCE;
                    AlAnalyticsLogging.access$getSubscriptions$p(alAnalyticsLogging).add(AlLogging.getEntries().subscribe(new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new AnonymousClass1(AlAppCenterExceptionLogger.INSTANCE)), new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new C00122(alAnalyticsLogging))));
                }
            }
        });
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
        Analytics.isEnabled().thenAccept(new AppCenterConsumer<Boolean>() { // from class: com.allegion.analytics.AlAnalyticsLogging.addAppCenterAnalyticsLogger.1

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$addAppCenterAnalyticsLogger$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/allegion/logging/entry/IAlEntry;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class C00091 extends FunctionReference implements Function1<IAlEntry, Unit> {
                C00091(AlAppCenterAnalyticsLogger alAppCenterAnalyticsLogger) {
                    super(1, alAppCenterAnalyticsLogger);
                }

                public final String getName() {
                    return "writeEntry";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAppCenterAnalyticsLogger.class);
                }

                public final String getSignature() {
                    return "writeEntry$Analytics_release(Lcom/allegion/logging/entry/IAlEntry;)V";
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                    invoke((IAlEntry) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                public final void invoke(@NotNull IAlEntry iAlEntry) throws TypeCastException {
                    Intrinsics.checkParameterIsNotNull(iAlEntry, "p1");
                    AlAppCenterAnalyticsLogger.writeEntry$Analytics_release(iAlEntry);
                }
            }

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$addAppCenterAnalyticsLogger$1$2, reason: invalid class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", "e", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class AnonymousClass2 extends FunctionReference implements Function1<Throwable, Unit> {
                AnonymousClass2(AlAnalyticsLogging alAnalyticsLogging) {
                    super(1, alAnalyticsLogging);
                }

                public final String getName() {
                    return "onUnexpectedError";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAnalyticsLogging.class);
                }

                public final String getSignature() {
                    return "onUnexpectedError(Ljava/lang/Throwable;)V";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Throwable th) {
                    ((AlAnalyticsLogging) ((CallableReference) this).receiver).onUnexpectedError(th);
                }
            }

            public final void accept(Boolean bool) {
                AlLog.d("AppCenter.Analytics isEnabled: %s", bool);
                Intrinsics.checkExpressionValueIsNotNull(bool, "isEnabled");
                if (bool.booleanValue()) {
                    AlAnalyticsLogging alAnalyticsLogging = AlAnalyticsLogging.INSTANCE;
                    AlAnalyticsLogging.access$getSubscriptions$p(alAnalyticsLogging).add(AlLogging.getEntries().subscribe(new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new C00091(AlAppCenterAnalyticsLogger.INSTANCE)), new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new AnonymousClass2(alAnalyticsLogging))));
                }
            }
        });
    }

    @JvmStatic
    public static final void addAppCenterExceptionLogger() {
        Crashes.isEnabled().thenAccept(new AppCenterConsumer<Boolean>() { // from class: com.allegion.analytics.AlAnalyticsLogging.addAppCenterExceptionLogger.1

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$addAppCenterExceptionLogger$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/allegion/logging/entry/IAlEntry;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class C00101 extends FunctionReference implements Function1<IAlEntry, Unit> {
                C00101(AlAppCenterExceptionLogger alAppCenterExceptionLogger) {
                    super(1, alAppCenterExceptionLogger);
                }

                public final String getName() {
                    return "writeEntry";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAppCenterExceptionLogger.class);
                }

                public final String getSignature() {
                    return "writeEntry$Analytics_release(Lcom/allegion/logging/entry/IAlEntry;)V";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((IAlEntry) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull IAlEntry iAlEntry) {
                    Intrinsics.checkParameterIsNotNull(iAlEntry, "p1");
                    AlAppCenterExceptionLogger.writeEntry$Analytics_release(iAlEntry);
                }
            }

            /* JADX INFO: renamed from: com.allegion.analytics.AlAnalyticsLogging$addAppCenterExceptionLogger$1$2, reason: invalid class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", "e", "invoke"}, k = 3, mv = {1, 1, 15})
            static final /* synthetic */ class AnonymousClass2 extends FunctionReference implements Function1<Throwable, Unit> {
                AnonymousClass2(AlAnalyticsLogging alAnalyticsLogging) {
                    super(1, alAnalyticsLogging);
                }

                public final String getName() {
                    return "onUnexpectedError";
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(AlAnalyticsLogging.class);
                }

                public final String getSignature() {
                    return "onUnexpectedError(Ljava/lang/Throwable;)V";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Throwable th) {
                    ((AlAnalyticsLogging) ((CallableReference) this).receiver).onUnexpectedError(th);
                }
            }

            public final void accept(Boolean bool) {
                AlLog.d("AppCenter.Crashes isEnabled: %s", bool);
                Intrinsics.checkExpressionValueIsNotNull(bool, "isEnabled");
                if (bool.booleanValue()) {
                    AlAnalyticsLogging alAnalyticsLogging = AlAnalyticsLogging.INSTANCE;
                    AlAnalyticsLogging.access$getSubscriptions$p(alAnalyticsLogging).add(AlLogging.getEntries().subscribe(new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new C00101(AlAppCenterExceptionLogger.INSTANCE)), new AlAnalyticsLogging$sam$io_reactivex_functions_Consumer$0(new AnonymousClass2(alAnalyticsLogging))));
                }
            }
        });
    }
}
