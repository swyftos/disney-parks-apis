package com.allegion.logging;

import android.annotation.SuppressLint;
import android.util.Log;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.allegion.logging.entry.AlExceptionEntry;
import com.allegion.logging.entry.AlExceptionLogEntry;
import com.allegion.logging.entry.AlLogEntry;
import com.allegion.logging.entry.AlLoggingLevel;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.event.AlActionEvent;
import com.allegion.logging.event.AlActionType;
import com.allegion.logging.event.AlCustomEvent;
import com.allegion.logging.event.AlEventType;
import com.allegion.logging.logger.AlDebugEntryLogger;
import com.allegion.logging.logger.AlDebugEventLogger;
import com.allegion.logging.logger.AlTimberEntryLogger;
import com.allegion.logging.logger.AlTimberEventLogger;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.contentsquare.android.core.system.DeviceInfo;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J7\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\bH\u0007J\b\u0010\u0011\u001a\u00020\bH\u0007J5\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0016J\u001a\u0010\u0012\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J?\u0010\u0012\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0019J-\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J7\u0010\u001a\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fJ/\u0010\u001b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J9\u0010\u001b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001dH\u0002J-\u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010\u001e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J7\u0010\u001e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u001f\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0003J=\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010%JU\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042.\u0010\n\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010'0\u000b\"\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010'H\u0007¢\u0006\u0002\u0010(J6\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010)H\u0007J-\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ-\u0010,\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010,\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J7\u0010,\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fJ-\u0010-\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010-\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J7\u0010-\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fJ-\u0010.\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\fJ\u0012\u0010.\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J7\u0010.\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/allegion/logging/AlLog;", "", "()V", "EVENT_CATEGORY_SCREEN", "", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "a", "", "message", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "exception", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "addDebugLoggers", "clearDebugLoggers", "createLogEntry", "Lcom/allegion/logging/entry/AlLogEntry;", "level", "Lcom/allegion/logging/entry/AlLoggingLevel;", "(Lcom/allegion/logging/entry/AlLoggingLevel;Ljava/lang/String;[Ljava/lang/Object;)Lcom/allegion/logging/entry/AlLogEntry;", "Lcom/allegion/logging/entry/AlExceptionEntry;", "Lcom/allegion/logging/entry/AlExceptionLogEntry;", "(Lcom/allegion/logging/entry/AlLoggingLevel;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Lcom/allegion/logging/entry/AlExceptionLogEntry;", "d", "e", "getCategoryAndAction", "Lkotlin/Pair;", IntegerTokenConverter.CONVERTER_KEY, "onUnexpectedError", "trackEvent", LiveUpdateRequest.TYPE, "Lcom/allegion/logging/event/AlActionType;", "category", "action", "(Lcom/allegion/logging/event/AlActionType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "Lcom/allegion/logging/event/AlEventType;", "Landroidx/core/util/Pair;", "(Lcom/allegion/logging/event/AlEventType;Ljava/lang/String;Ljava/lang/String;[Landroidx/core/util/Pair;)V", "", "trackScreen", "screenName", "v", DeviceInfo.WIDTH, "wtf", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlLog.kt\ncom/allegion/logging/AlLog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,431:1\n1549#2:432\n1620#2,3:433\n37#3,2:436\n*S KotlinDebug\n*F\n+ 1 AlLog.kt\ncom/allegion/logging/AlLog\n*L\n415#1:432\n415#1:433,3\n415#1:436,2\n*E\n"})
public final class AlLog {

    @NotNull
    private static final String EVENT_CATEGORY_SCREEN = "Screen";

    @NotNull
    public static final AlLog INSTANCE = new AlLog();

    @NotNull
    private static final CompositeDisposable subscriptions = new CompositeDisposable();

    private AlLog() {
    }

    static {
        addDebugLoggers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"LogNotTimber"})
    public final void onUnexpectedError(Throwable e) {
        Log.e("AlLog", "Unexpected Error", e);
    }

    @JvmStatic
    public static final void addDebugLoggers() {
        clearDebugLoggers();
        if (Timber.forest().isEmpty()) {
            CompositeDisposable compositeDisposable = subscriptions;
            Observable<IAlEntry> entries = AlLogging.getEntries();
            final AnonymousClass1 anonymousClass1 = new AnonymousClass1(AlDebugEntryLogger.INSTANCE);
            Consumer consumer = new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda0
                public final void accept(Object obj) {
                    AlLog.addDebugLoggers$lambda$0(anonymousClass1, obj);
                }
            };
            AlLog alLog = INSTANCE;
            final AnonymousClass2 anonymousClass2 = new AnonymousClass2(alLog);
            compositeDisposable.add(entries.subscribe(consumer, new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda1
                public final void accept(Object obj) {
                    AlLog.addDebugLoggers$lambda$1(anonymousClass2, obj);
                }
            }));
            Observable<IAlEntry> entries2 = AlLogging.getEntries();
            final AnonymousClass3 anonymousClass3 = new AnonymousClass3(AlDebugEventLogger.INSTANCE);
            Consumer consumer2 = new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda2
                public final void accept(Object obj) {
                    AlLog.addDebugLoggers$lambda$2(anonymousClass3, obj);
                }
            };
            final AnonymousClass4 anonymousClass4 = new AnonymousClass4(alLog);
            compositeDisposable.add(entries2.subscribe(consumer2, new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda3
                public final void accept(Object obj) {
                    AlLog.addDebugLoggers$lambda$3(anonymousClass4, obj);
                }
            }));
            return;
        }
        CompositeDisposable compositeDisposable2 = subscriptions;
        Observable<IAlEntry> entries3 = AlLogging.getEntries();
        final AnonymousClass5 anonymousClass5 = new AnonymousClass5(AlTimberEntryLogger.INSTANCE);
        Consumer consumer3 = new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda4
            public final void accept(Object obj) {
                AlLog.addDebugLoggers$lambda$4(anonymousClass5, obj);
            }
        };
        AlLog alLog2 = INSTANCE;
        final AnonymousClass6 anonymousClass6 = new AnonymousClass6(alLog2);
        compositeDisposable2.add(entries3.subscribe(consumer3, new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda5
            public final void accept(Object obj) {
                AlLog.addDebugLoggers$lambda$5(anonymousClass6, obj);
            }
        }));
        Observable<IAlEntry> entries4 = AlLogging.getEntries();
        final AnonymousClass7 anonymousClass7 = new AnonymousClass7(AlTimberEventLogger.INSTANCE);
        Consumer consumer4 = new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda6
            public final void accept(Object obj) {
                AlLog.addDebugLoggers$lambda$6(anonymousClass7, obj);
            }
        };
        final AnonymousClass8 anonymousClass8 = new AnonymousClass8(alLog2);
        compositeDisposable2.add(entries4.subscribe(consumer4, new Consumer() { // from class: com.allegion.logging.AlLog$$ExternalSyntheticLambda7
            public final void accept(Object obj) {
                AlLog.addDebugLoggers$lambda$7(anonymousClass8, obj);
            }
        }));
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IAlEntry, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, AlDebugEntryLogger.class, "writeEntry", "writeEntry(Lcom/allegion/logging/entry/IAlEntry;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAlEntry) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull IAlEntry iAlEntry) {
            Intrinsics.checkNotNullParameter(iAlEntry, "p0");
            AlDebugEntryLogger.writeEntry(iAlEntry);
        }
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, AlLog.class, "onUnexpectedError", "onUnexpectedError(Ljava/lang/Throwable;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th) {
            ((AlLog) ((CallableReference) this).receiver).onUnexpectedError(th);
        }
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<IAlEntry, Unit> {
        AnonymousClass3(Object obj) {
            super(1, obj, AlDebugEventLogger.class, "writeEntry", "writeEntry$AlLogging_release(Lcom/allegion/logging/entry/IAlEntry;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAlEntry) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull IAlEntry iAlEntry) {
            Intrinsics.checkNotNullParameter(iAlEntry, "p0");
            AlDebugEventLogger.writeEntry$AlLogging_release(iAlEntry);
        }
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$4, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        AnonymousClass4(Object obj) {
            super(1, obj, AlLog.class, "onUnexpectedError", "onUnexpectedError(Ljava/lang/Throwable;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th) {
            ((AlLog) ((CallableReference) this).receiver).onUnexpectedError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$5, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<IAlEntry, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, AlTimberEntryLogger.class, "writeEntry", "writeEntry(Lcom/allegion/logging/entry/IAlEntry;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAlEntry) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull IAlEntry iAlEntry) {
            Intrinsics.checkNotNullParameter(iAlEntry, "p0");
            AlTimberEntryLogger.writeEntry(iAlEntry);
        }
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$6, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        AnonymousClass6(Object obj) {
            super(1, obj, AlLog.class, "onUnexpectedError", "onUnexpectedError(Ljava/lang/Throwable;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th) {
            ((AlLog) ((CallableReference) this).receiver).onUnexpectedError(th);
        }
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$7, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1<IAlEntry, Unit> {
        AnonymousClass7(Object obj) {
            super(1, obj, AlTimberEventLogger.class, "writeEntry", "writeEntry$AlLogging_release(Lcom/allegion/logging/entry/IAlEntry;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAlEntry) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull IAlEntry iAlEntry) {
            Intrinsics.checkNotNullParameter(iAlEntry, "p0");
            AlTimberEventLogger.writeEntry$AlLogging_release(iAlEntry);
        }
    }

    /* JADX INFO: renamed from: com.allegion.logging.AlLog$addDebugLoggers$8, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        AnonymousClass8(Object obj) {
            super(1, obj, AlLog.class, "onUnexpectedError", "onUnexpectedError(Ljava/lang/Throwable;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th) {
            ((AlLog) ((CallableReference) this).receiver).onUnexpectedError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$5(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDebugLoggers$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    @JvmStatic
    public static final void clearDebugLoggers() {
        subscriptions.clear();
    }

    private final Pair<String, String> getCategoryAndAction() {
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        String className = stackTrace[3].getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        String className2 = stackTrace[3].getClassName();
        Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
        String strSubstring = className.substring(StringsKt.lastIndexOf$default(className2, InstructionFileId.DOT, 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new Pair<>("[" + strSubstring + "@" + stackTrace[3].getLineNumber() + "]", stackTrace[3].getMethodName());
    }

    private final AlLogEntry createLogEntry(AlLoggingLevel level, String message, Object... args) {
        Pair<String, String> categoryAndAction = getCategoryAndAction();
        return new AlLogEntry(level, (String) categoryAndAction.component1(), (String) categoryAndAction.component2(), message, Arrays.copyOf(args, args.length));
    }

    private final AlExceptionLogEntry createLogEntry(AlLoggingLevel level, Throwable exception, String message, Object... args) {
        Pair<String, String> categoryAndAction = getCategoryAndAction();
        return new AlExceptionLogEntry(level, (String) categoryAndAction.component1(), (String) categoryAndAction.component2(), exception, message, Arrays.copyOf(args, args.length));
    }

    private final AlExceptionEntry createLogEntry(AlLoggingLevel level, Throwable exception) {
        Pair<String, String> categoryAndAction = getCategoryAndAction();
        return new AlExceptionEntry(level, (String) categoryAndAction.component1(), (String) categoryAndAction.component2(), exception);
    }

    @JvmStatic
    public static final void d(@NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.DEBUG, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void d(@Nullable Throwable exception, @NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.DEBUG, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void d(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.DEBUG, exception));
    }

    @JvmStatic
    public static final void i(@NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.INFO, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void i(@Nullable Throwable exception, @NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.INFO, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void i(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.INFO, exception));
    }

    @JvmStatic
    public static final void v(@NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.VERBOSE, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void v(@Nullable Throwable exception, @NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.VERBOSE, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void v(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.VERBOSE, exception));
    }

    @JvmStatic
    public static final void w(@NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.WARNING, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void w(@Nullable Throwable exception, @NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.WARNING, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void w(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.WARNING, exception));
    }

    @JvmStatic
    public static final void e(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        AlLog alLog = INSTANCE;
        AlLoggingLevel alLoggingLevel = AlLoggingLevel.ERROR;
        if (message == null) {
            message = "";
        }
        AlLogging.publish(alLog.createLogEntry(alLoggingLevel, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void e(@Nullable Throwable exception, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        AlLog alLog = INSTANCE;
        AlLoggingLevel alLoggingLevel = AlLoggingLevel.ERROR;
        if (message == null) {
            message = "";
        }
        AlLogging.publish(alLog.createLogEntry(alLoggingLevel, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void e(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ERROR, exception));
    }

    @JvmStatic
    public static final void a(@NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ASSERT, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void a(@Nullable Throwable exception, @NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ASSERT, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void a(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ASSERT, exception));
    }

    @JvmStatic
    public static final void wtf(@NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ASSERT, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void wtf(@Nullable Throwable exception, @NotNull String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ASSERT, exception, message, Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void wtf(@Nullable Throwable exception) {
        AlLogging.publish(INSTANCE.createLogEntry(AlLoggingLevel.ASSERT, exception));
    }

    @SafeVarargs
    @JvmStatic
    public static final void trackEvent(@NotNull AlActionType type, @NotNull String category, @NotNull String action, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(new AlActionEvent(type, category, action, Arrays.copyOf(args, args.length)));
    }

    @SafeVarargs
    @JvmStatic
    public static final void trackEvent(@NotNull AlEventType type, @NotNull String category, @NotNull String action, @NotNull androidx.core.util.Pair<String, Object>... args) {
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(args, "args");
        AlLogging.publish(new AlCustomEvent(type, category, action, (androidx.core.util.Pair[]) Arrays.copyOf(args, args.length)));
    }

    @JvmStatic
    public static final void trackEvent(@NotNull AlEventType type, @NotNull String category, @NotNull String action, @NotNull Map<String, ? extends Object> args) {
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(args, "args");
        List<Pair> list = MapsKt.toList(args);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Pair pair : list) {
            arrayList.add(androidx.core.util.Pair.create(pair.getFirst(), pair.getSecond()));
        }
        androidx.core.util.Pair[] pairArr = (androidx.core.util.Pair[]) arrayList.toArray(new androidx.core.util.Pair[0]);
        AlLogging.publish(new AlCustomEvent(type, category, action, (androidx.core.util.Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }

    @SafeVarargs
    @JvmStatic
    public static final void trackScreen(@NotNull String screenName, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(args, "args");
        trackEvent(AlActionType.SCREEN, "Screen", screenName, Arrays.copyOf(args, args.length));
    }
}
