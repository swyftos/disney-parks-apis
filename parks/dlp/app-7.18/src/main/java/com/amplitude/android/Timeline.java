package com.amplitude.android;

import com.amplitude.core.Storage;
import com.amplitude.core.events.BaseEvent;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001c\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0003H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0019\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u0019\u0010!\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u0019\u0010#\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J\r\u0010$\u001a\u00020\u001bH\u0000¢\u0006\u0002\b%J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0'2\u0006\u0010\u0019\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J!\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010'2\u0006\u0010\u0019\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J\r\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0002\b*R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u001a\u0010\r\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lcom/amplitude/android/Timeline;", "Lcom/amplitude/core/platform/Timeline;", "initialSessionId", "", "(Ljava/lang/Long;)V", "_foreground", "", "_sessionId", "Ljava/util/concurrent/atomic/AtomicLong;", "eventMessageChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/amplitude/android/EventQueueMessage;", "Ljava/lang/Long;", "lastEventId", "getLastEventId$android_release", "()J", "setLastEventId$android_release", "(J)V", "lastEventTime", "getLastEventTime", "setLastEventTime", "sessionId", "getSessionId", "inSession", "isWithinMinTimeBetweenSessions", LiveUpdateRequest.TIMESTAMP, "process", "", "incomingEvent", "Lcom/amplitude/core/events/BaseEvent;", "processEventMessage", "message", "(Lcom/amplitude/android/EventQueueMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshSessionTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSessionId", "start", "start$android_release", "startNewSession", "", "startNewSessionIfNeeded", "stop", "stop$android_release", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timeline.kt\ncom/amplitude/android/Timeline\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1855#2,2:187\n1855#2,2:189\n*S KotlinDebug\n*F\n+ 1 Timeline.kt\ncom/amplitude/android/Timeline\n*L\n92#1:187,2\n114#1:189,2\n*E\n"})
public final class Timeline extends com.amplitude.core.platform.Timeline {
    private boolean _foreground;
    private final AtomicLong _sessionId;
    private final Channel eventMessageChannel;
    private final Long initialSessionId;
    private long lastEventId;
    private long lastEventTime;

    /* JADX INFO: renamed from: com.amplitude.android.Timeline$processEventMessage$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Timeline.this.processEventMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.Timeline$startNewSession$1, reason: invalid class name and case insensitive filesystem */
    static final class C00911 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00911(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Timeline.this.startNewSession(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.Timeline$startNewSessionIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    static final class C00921 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00921(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Timeline.this.startNewSessionIfNeeded(0L, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Timeline() {
        Long l = null;
        this(l, 1, l);
    }

    public /* synthetic */ Timeline(Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l);
    }

    public Timeline(@Nullable Long l) {
        this.initialSessionId = l;
        this.eventMessageChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this._sessionId = new AtomicLong(l != null ? l.longValue() : -1L);
        this.lastEventTime = -1L;
    }

    public final long getSessionId() {
        return this._sessionId.get();
    }

    /* JADX INFO: renamed from: getLastEventId$android_release, reason: from getter */
    public final long getLastEventId() {
        return this.lastEventId;
    }

    public final void setLastEventId$android_release(long j) {
        this.lastEventId = j;
    }

    public final long getLastEventTime() {
        return this.lastEventTime;
    }

    public final void setLastEventTime(long j) {
        this.lastEventTime = j;
    }

    public final void start$android_release() {
        BuildersKt.launch$default(getAmplitude().getAmplitudeScope(), getAmplitude().getStorageIODispatcher(), (CoroutineStart) null, new Timeline$start$1(this, null), 2, (Object) null);
    }

    public final void stop$android_release() {
        ReceiveChannel.DefaultImpls.cancel$default(this.eventMessageChannel, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.amplitude.core.platform.Timeline
    public void process(@NotNull BaseEvent incomingEvent) {
        Intrinsics.checkNotNullParameter(incomingEvent, "incomingEvent");
        if (incomingEvent.getTimestamp() == null) {
            incomingEvent.setTimestamp(Long.valueOf(System.currentTimeMillis()));
        }
        this.eventMessageChannel.trySend-JP2dKIU(new EventQueueMessage(incomingEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0174  */
    /* JADX WARN: Code duplicated, block: B:63:0x018b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0195  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202 A[LOOP:0: B:82:0x01fc->B:84:0x0202, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x020e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x018f A[SYNTHETIC] */
    public final Object processEventMessage(EventQueueMessage eventQueueMessage, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        BaseEvent event;
        long jLongValue;
        Timeline timeline;
        BaseEvent baseEvent;
        long j;
        Storage storage;
        Storage.Constants constants;
        String strValueOf;
        Timeline timeline2;
        BaseEvent baseEvent2;
        int i;
        Iterable iterable;
        Iterator it;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objStartNewSessionIfNeeded = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = 0;
        int i4 = 1;
        Iterable<BaseEvent> iterable2 = null;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                event = eventQueueMessage.getEvent();
                Long timestamp = event.getTimestamp();
                Intrinsics.checkNotNull(timestamp);
                jLongValue = timestamp.longValue();
                Long sessionId = event.getSessionId();
                if (Intrinsics.areEqual(event.getEventType(), Amplitude.START_SESSION_EVENT)) {
                    long jLongValue2 = sessionId != null ? sessionId.longValue() : jLongValue;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.J$0 = jLongValue;
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.label = 1;
                    if (setSessionId(jLongValue2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 2;
                    if (this.refreshSessionTime(jLongValue, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (!Intrinsics.areEqual(event.getEventType(), Amplitude.END_SESSION_EVENT)) {
                        if (Intrinsics.areEqual(event.getEventType(), Amplitude.DUMMY_ENTER_FOREGROUND_EVENT)) {
                            anonymousClass1.L$0 = this;
                            anonymousClass1.L$1 = event;
                            anonymousClass1.I$0 = 1;
                            anonymousClass1.label = 3;
                            objStartNewSessionIfNeeded = startNewSessionIfNeeded(jLongValue, anonymousClass1);
                            if (objStartNewSessionIfNeeded == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = 1;
                            iterable2 = (Iterable) objStartNewSessionIfNeeded;
                            this._foreground = true;
                        } else if (Intrinsics.areEqual(event.getEventType(), Amplitude.DUMMY_EXIT_FOREGROUND_EVENT)) {
                            anonymousClass1.L$0 = this;
                            anonymousClass1.L$1 = event;
                            anonymousClass1.I$0 = 1;
                            anonymousClass1.label = 4;
                            if (refreshSessionTime(jLongValue, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this._foreground = false;
                            i3 = i4;
                        } else {
                            if (!this._foreground) {
                                anonymousClass1.L$0 = this;
                                anonymousClass1.L$1 = event;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 5;
                                objStartNewSessionIfNeeded = startNewSessionIfNeeded(jLongValue, anonymousClass1);
                                if (objStartNewSessionIfNeeded == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                timeline = this;
                                baseEvent = event;
                                iterable2 = (Iterable) objStartNewSessionIfNeeded;
                            } else {
                                anonymousClass1.L$0 = this;
                                anonymousClass1.L$1 = event;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 6;
                                if (refreshSessionTime(jLongValue, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                timeline = this;
                                baseEvent = event;
                            }
                            Timeline timeline3 = timeline;
                            event = baseEvent;
                            this = timeline3;
                        }
                    }
                    if (iterable2 != null) {
                        it = iterable2.iterator();
                        while (it.hasNext()) {
                            super.process((BaseEvent) it.next());
                        }
                    }
                    if (i3 == 0) {
                        super.process(event);
                    }
                    return Unit.INSTANCE;
                }
                if (i3 == 0 && event.getSessionId() == null) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    for (BaseEvent baseEvent3 : iterable2) {
                        if (baseEvent3.getEventId() == null) {
                            long j2 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j2));
                            this.lastEventId = j2;
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0 && event.getEventId() == null) {
                    long j3 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j3));
                    this.lastEventId = j3;
                    Unit unit2 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 1:
                i3 = anonymousClass1.I$0;
                long j4 = anonymousClass1.J$0;
                BaseEvent baseEvent4 = (BaseEvent) anonymousClass1.L$1;
                Timeline timeline4 = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                jLongValue = j4;
                event = baseEvent4;
                this = timeline4;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = event;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 2;
                if (this.refreshSessionTime(jLongValue, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (i3 == 0) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    while (r15.hasNext()) {
                        if (baseEvent3.getEventId() == null) {
                            long j5 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j5));
                            this.lastEventId = j5;
                            Unit unit3 = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0) {
                    long j6 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j6));
                    this.lastEventId = j6;
                    Unit unit4 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 2:
                int i5 = anonymousClass1.I$0;
                event = (BaseEvent) anonymousClass1.L$1;
                Timeline timeline5 = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                i3 = i5;
                this = timeline5;
                if (i3 == 0) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    while (r15.hasNext()) {
                        if (baseEvent3.getEventId() == null) {
                            long j7 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j7));
                            this.lastEventId = j7;
                            Unit unit5 = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0) {
                    long j8 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j8));
                    this.lastEventId = j8;
                    Unit unit6 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 3:
                int i6 = anonymousClass1.I$0;
                event = (BaseEvent) anonymousClass1.L$1;
                Timeline timeline6 = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                i3 = i6;
                this = timeline6;
                iterable2 = (Iterable) objStartNewSessionIfNeeded;
                this._foreground = true;
                if (i3 == 0) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    while (r15.hasNext()) {
                        if (baseEvent3.getEventId() == null) {
                            long j9 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j9));
                            this.lastEventId = j9;
                            Unit unit7 = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0) {
                    long j10 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j10));
                    this.lastEventId = j10;
                    Unit unit8 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 4:
                i4 = anonymousClass1.I$0;
                BaseEvent baseEvent5 = (BaseEvent) anonymousClass1.L$1;
                Timeline timeline7 = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                event = baseEvent5;
                this = timeline7;
                this._foreground = false;
                i3 = i4;
                if (i3 == 0) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    while (r15.hasNext()) {
                        if (baseEvent3.getEventId() == null) {
                            long j11 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j11));
                            this.lastEventId = j11;
                            Unit unit9 = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0) {
                    long j12 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j12));
                    this.lastEventId = j12;
                    Unit unit10 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 5:
                i3 = anonymousClass1.I$0;
                baseEvent = (BaseEvent) anonymousClass1.L$1;
                timeline = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                iterable2 = (Iterable) objStartNewSessionIfNeeded;
                Timeline timeline8 = timeline;
                event = baseEvent;
                this = timeline8;
                if (i3 == 0) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    while (r15.hasNext()) {
                        if (baseEvent3.getEventId() == null) {
                            long j13 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j13));
                            this.lastEventId = j13;
                            Unit unit11 = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0) {
                    long j14 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j14));
                    this.lastEventId = j14;
                    Unit unit12 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 6:
                i3 = anonymousClass1.I$0;
                baseEvent = (BaseEvent) anonymousClass1.L$1;
                timeline = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                Timeline timeline9 = timeline;
                event = baseEvent;
                this = timeline9;
                if (i3 == 0) {
                    event.setSessionId(Boxing.boxLong(this.getSessionId()));
                }
                j = this.lastEventId;
                if (iterable2 != null) {
                    while (r15.hasNext()) {
                        if (baseEvent3.getEventId() == null) {
                            long j15 = this.lastEventId + 1;
                            baseEvent3.setEventId(Boxing.boxLong(j15));
                            this.lastEventId = j15;
                            Unit unit13 = Unit.INSTANCE;
                        }
                    }
                }
                if (i3 == 0) {
                    long j16 = this.lastEventId + 1;
                    event.setEventId(Boxing.boxLong(j16));
                    this.lastEventId = j16;
                    Unit unit14 = Unit.INSTANCE;
                }
                if (this.lastEventId > j) {
                    storage = this.getAmplitude().getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    strValueOf = String.valueOf(this.lastEventId);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = event;
                    anonymousClass1.L$2 = iterable2;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.label = 7;
                    if (storage.write(constants, strValueOf, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeline2 = this;
                    baseEvent2 = event;
                    i = i3;
                    iterable = iterable2;
                    i3 = i;
                    iterable2 = iterable;
                    this = timeline2;
                    event = baseEvent2;
                }
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            case 7:
                i = anonymousClass1.I$0;
                iterable = (Iterable) anonymousClass1.L$2;
                baseEvent2 = (BaseEvent) anonymousClass1.L$1;
                timeline2 = (Timeline) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStartNewSessionIfNeeded);
                i3 = i;
                iterable2 = iterable;
                this = timeline2;
                event = baseEvent2;
                if (iterable2 != null) {
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        super.process((BaseEvent) it.next());
                    }
                }
                if (i3 == 0) {
                    super.process(event);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object startNewSessionIfNeeded(long j, Continuation continuation) {
        C00921 c00921;
        if (continuation instanceof C00921) {
            c00921 = (C00921) continuation;
            int i = c00921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00921.label = i - Integer.MIN_VALUE;
            } else {
                c00921 = new C00921(continuation);
            }
        } else {
            c00921 = new C00921(continuation);
        }
        Object objStartNewSession = c00921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00921.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objStartNewSession);
            if (inSession() && isWithinMinTimeBetweenSessions(j)) {
                c00921.label = 1;
                if (refreshSessionTime(j, c00921) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            c00921.label = 2;
            objStartNewSession = startNewSession(j, c00921);
            if (objStartNewSession == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objStartNewSession);
                return null;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objStartNewSession);
        }
        return objStartNewSession;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setSessionId(long j, Continuation continuation) {
        this._sessionId.set(j);
        Object objWrite = getAmplitude().getStorage().write(Storage.Constants.PREVIOUS_SESSION_ID, String.valueOf(getSessionId()), continuation);
        return objWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWrite : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object startNewSession(long j, Continuation continuation) {
        C00911 c00911;
        List arrayList;
        boolean zContains;
        Timeline timeline;
        List list;
        boolean z;
        if (continuation instanceof C00911) {
            c00911 = (C00911) continuation;
            int i = c00911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00911.label = i - Integer.MIN_VALUE;
            } else {
                c00911 = new C00911(continuation);
            }
        } else {
            c00911 = new C00911(continuation);
        }
        Object obj = c00911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00911.label;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z2 = c00911.Z$0;
                j = c00911.J$0;
                List list2 = (List) c00911.L$1;
                Timeline timeline2 = (Timeline) c00911.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = list2;
                zContains = z2;
                this = timeline2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c00911.Z$0;
                j = c00911.J$0;
                list = (List) c00911.L$1;
                timeline = (Timeline) c00911.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (z) {
                BaseEvent baseEvent = new BaseEvent();
                baseEvent.setEventType(Amplitude.START_SESSION_EVENT);
                baseEvent.setTimestamp(Boxing.boxLong(j));
                baseEvent.setSessionId(Boxing.boxLong(timeline.getSessionId()));
                list.add(baseEvent);
            }
            return list;
        }
        ResultKt.throwOnFailure(obj);
        arrayList = new ArrayList();
        com.amplitude.core.Configuration configuration = getAmplitude().getConfiguration();
        Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        zContains = ((Configuration) configuration).getAutocapture().contains(AutocaptureOption.SESSIONS);
        if (zContains && inSession()) {
            BaseEvent baseEvent2 = new BaseEvent();
            baseEvent2.setEventType(Amplitude.END_SESSION_EVENT);
            long j2 = this.lastEventTime;
            baseEvent2.setTimestamp(j2 > 0 ? Boxing.boxLong(j2) : null);
            baseEvent2.setSessionId(Boxing.boxLong(getSessionId()));
            arrayList.add(baseEvent2);
        }
        c00911.L$0 = this;
        c00911.L$1 = arrayList;
        c00911.J$0 = j;
        c00911.Z$0 = zContains;
        c00911.label = 1;
        if (setSessionId(j, c00911) == coroutine_suspended) {
            return coroutine_suspended;
        }
        c00911.L$0 = this;
        c00911.L$1 = arrayList;
        c00911.J$0 = j;
        c00911.Z$0 = zContains;
        c00911.label = 2;
        if (this.refreshSessionTime(j, c00911) == coroutine_suspended) {
            return coroutine_suspended;
        }
        timeline = this;
        list = arrayList;
        z = zContains;
        if (z) {
            BaseEvent baseEvent3 = new BaseEvent();
            baseEvent3.setEventType(Amplitude.START_SESSION_EVENT);
            baseEvent3.setTimestamp(Boxing.boxLong(j));
            baseEvent3.setSessionId(Boxing.boxLong(timeline.getSessionId()));
            list.add(baseEvent3);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshSessionTime(long j, Continuation continuation) {
        if (!inSession()) {
            return Unit.INSTANCE;
        }
        this.lastEventTime = j;
        Object objWrite = getAmplitude().getStorage().write(Storage.Constants.LAST_EVENT_TIME, String.valueOf(this.lastEventTime), continuation);
        return objWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWrite : Unit.INSTANCE;
    }

    private final boolean isWithinMinTimeBetweenSessions(long timestamp) {
        com.amplitude.core.Configuration configuration = getAmplitude().getConfiguration();
        Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        return timestamp - this.lastEventTime < ((Configuration) configuration).getMinTimeBetweenSessionsMillis();
    }

    private final boolean inSession() {
        return getSessionId() >= 0;
    }
}
