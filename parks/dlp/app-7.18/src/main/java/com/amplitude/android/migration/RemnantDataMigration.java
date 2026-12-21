package com.amplitude.android.migration;

import com.amplitude.android.TrackingOptions;
import com.amplitude.common.android.LogcatLogger;
import com.amplitude.core.Amplitude;
import com.amplitude.core.Storage;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.events.Plan;
import com.amplitude.core.events.Revenue;
import com.amplitude.core.utilities.JSONUtilKt;
import com.amplitude.id.Identity;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0011\u0010\r\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u000eH\u0002JD\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000e0\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u001b\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u001c\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u001d\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/amplitude/android/migration/RemnantDataMigration;", "", "amplitude", "Lcom/amplitude/core/Amplitude;", "databaseStorage", "Lcom/amplitude/android/migration/DatabaseStorage;", "(Lcom/amplitude/core/Amplitude;Lcom/amplitude/android/migration/DatabaseStorage;)V", "getAmplitude", "()Lcom/amplitude/core/Amplitude;", "convertLegacyEvent", "", DatabaseConstants.EVENT_FIELD, "Lorg/json/JSONObject;", "execute", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveDeviceAndUserId", "moveEvent", "destinationStorage", "Lcom/amplitude/core/Storage;", "removeFromSource", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "rowId", "(Lorg/json/JSONObject;Lcom/amplitude/core/Storage;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveEvents", "moveIdentifies", "moveInterceptedIdentifies", "moveSessionData", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemnantDataMigration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemnantDataMigration.kt\ncom/amplitude/android/migration/RemnantDataMigration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"})
public final class RemnantDataMigration {

    @NotNull
    public static final String DEVICE_ID_KEY = "device_id";

    @NotNull
    public static final String LAST_EVENT_ID_KEY = "last_event_id";

    @NotNull
    public static final String LAST_EVENT_TIME_KEY = "last_event_time";

    @NotNull
    public static final String PREVIOUS_SESSION_ID_KEY = "previous_session_id";

    @NotNull
    public static final String USER_ID_KEY = "user_id";
    private final Amplitude amplitude;
    private final DatabaseStorage databaseStorage;

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$execute$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemnantDataMigration.this.execute(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C00961 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00961(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemnantDataMigration.this.moveEvent(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveEvents$1, reason: invalid class name and case insensitive filesystem */
    static final class C00971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00971(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemnantDataMigration.this.moveEvents(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveIdentifies$1, reason: invalid class name and case insensitive filesystem */
    static final class C00981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00981(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemnantDataMigration.this.moveIdentifies(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveInterceptedIdentifies$1, reason: invalid class name and case insensitive filesystem */
    static final class C01001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01001(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemnantDataMigration.this.moveInterceptedIdentifies(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveSessionData$1, reason: invalid class name and case insensitive filesystem */
    static final class C01021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01021(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemnantDataMigration.this.moveSessionData(this);
        }
    }

    public RemnantDataMigration(@NotNull Amplitude amplitude, @NotNull DatabaseStorage databaseStorage) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        Intrinsics.checkNotNullParameter(databaseStorage, "databaseStorage");
        this.amplitude = amplitude;
        this.databaseStorage = databaseStorage;
    }

    @NotNull
    public final Amplitude getAmplitude() {
        return this.amplitude;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object execute(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        RemnantDataMigration remnantDataMigration;
        int i;
        RemnantDataMigration remnantDataMigration2;
        RemnantDataMigration remnantDataMigration3;
        Storage storage;
        Storage identifyInterceptStorage;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String str = this.amplitude.getStorage().read(Storage.Constants.LAST_EVENT_TIME);
                int i3 = (str != null ? StringsKt.toLongOrNull(str) : null) == null ? 1 : 0;
                moveDeviceAndUserId();
                anonymousClass1.L$0 = this;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 1;
                if (moveSessionData(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration = this;
                i = i3;
                if (i != 0) {
                    anonymousClass1.L$0 = remnantDataMigration;
                    anonymousClass1.label = 2;
                    if (remnantDataMigration.moveInterceptedIdentifies(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remnantDataMigration2 = remnantDataMigration;
                    anonymousClass1.L$0 = remnantDataMigration2;
                    anonymousClass1.label = 3;
                    if (remnantDataMigration2.moveIdentifies(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remnantDataMigration = remnantDataMigration2;
                }
                anonymousClass1.L$0 = remnantDataMigration;
                anonymousClass1.label = 4;
                if (remnantDataMigration.moveEvents(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration3 = remnantDataMigration;
                storage = remnantDataMigration3.amplitude.getStorage();
                anonymousClass1.L$0 = remnantDataMigration3;
                anonymousClass1.label = 5;
                if (storage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                identifyInterceptStorage = remnantDataMigration3.amplitude.getIdentifyInterceptStorage();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (identifyInterceptStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                i = anonymousClass1.I$0;
                remnantDataMigration = (RemnantDataMigration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                if (i != 0) {
                    anonymousClass1.L$0 = remnantDataMigration;
                    anonymousClass1.label = 2;
                    if (remnantDataMigration.moveInterceptedIdentifies(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remnantDataMigration2 = remnantDataMigration;
                    anonymousClass1.L$0 = remnantDataMigration2;
                    anonymousClass1.label = 3;
                    if (remnantDataMigration2.moveIdentifies(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remnantDataMigration = remnantDataMigration2;
                }
                anonymousClass1.L$0 = remnantDataMigration;
                anonymousClass1.label = 4;
                if (remnantDataMigration.moveEvents(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration3 = remnantDataMigration;
                storage = remnantDataMigration3.amplitude.getStorage();
                anonymousClass1.L$0 = remnantDataMigration3;
                anonymousClass1.label = 5;
                if (storage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                identifyInterceptStorage = remnantDataMigration3.amplitude.getIdentifyInterceptStorage();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (identifyInterceptStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                remnantDataMigration2 = (RemnantDataMigration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass1.L$0 = remnantDataMigration2;
                anonymousClass1.label = 3;
                if (remnantDataMigration2.moveIdentifies(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration = remnantDataMigration2;
                anonymousClass1.L$0 = remnantDataMigration;
                anonymousClass1.label = 4;
                if (remnantDataMigration.moveEvents(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration3 = remnantDataMigration;
                storage = remnantDataMigration3.amplitude.getStorage();
                anonymousClass1.L$0 = remnantDataMigration3;
                anonymousClass1.label = 5;
                if (storage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                identifyInterceptStorage = remnantDataMigration3.amplitude.getIdentifyInterceptStorage();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (identifyInterceptStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                remnantDataMigration2 = (RemnantDataMigration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = remnantDataMigration2;
                anonymousClass1.L$0 = remnantDataMigration;
                anonymousClass1.label = 4;
                if (remnantDataMigration.moveEvents(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration3 = remnantDataMigration;
                storage = remnantDataMigration3.amplitude.getStorage();
                anonymousClass1.L$0 = remnantDataMigration3;
                anonymousClass1.label = 5;
                if (storage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                identifyInterceptStorage = remnantDataMigration3.amplitude.getIdentifyInterceptStorage();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (identifyInterceptStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                remnantDataMigration3 = (RemnantDataMigration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                storage = remnantDataMigration3.amplitude.getStorage();
                anonymousClass1.L$0 = remnantDataMigration3;
                anonymousClass1.label = 5;
                if (storage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                identifyInterceptStorage = remnantDataMigration3.amplitude.getIdentifyInterceptStorage();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (identifyInterceptStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 5:
                remnantDataMigration3 = (RemnantDataMigration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                identifyInterceptStorage = remnantDataMigration3.amplitude.getIdentifyInterceptStorage();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (identifyInterceptStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void moveDeviceAndUserId() {
        try {
            String value = this.databaseStorage.getValue("device_id");
            String value2 = this.databaseStorage.getValue("user_id");
            if (value == null && value2 == null) {
                return;
            }
            Identity identityLoad = this.amplitude.getIdentityStorage().load();
            if (identityLoad.getDeviceId() == null && value != null) {
                this.amplitude.getIdentityStorage().saveDeviceId(value);
            }
            if (identityLoad.getUserId() != null || value2 == null) {
                return;
            }
            this.amplitude.getIdentityStorage().saveUserId(value2);
        } catch (Exception e) {
            LogcatLogger.INSTANCE.getLogger().error("device/user id migration failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object moveSessionData(Continuation continuation) {
        C01021 c01021;
        Long longOrNull;
        Long longValue;
        Long longValue2;
        Long l;
        Long l2;
        Long l3;
        RemnantDataMigration remnantDataMigration;
        Long l4;
        Storage storage;
        Storage.Constants constants;
        String string;
        RemnantDataMigration remnantDataMigration2 = this;
        if (continuation instanceof C01021) {
            c01021 = (C01021) continuation;
            int i = c01021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01021.label = i - Integer.MIN_VALUE;
            } else {
                c01021 = remnantDataMigration2.new C01021(continuation);
            }
        } else {
            c01021 = remnantDataMigration2.new C01021(continuation);
        }
        Object obj = c01021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01021.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Storage storage2 = remnantDataMigration2.amplitude.getStorage();
                Storage.Constants constants2 = Storage.Constants.PREVIOUS_SESSION_ID;
                String str = storage2.read(constants2);
                Long longOrNull2 = str != null ? StringsKt.toLongOrNull(str) : null;
                String str2 = remnantDataMigration2.amplitude.getStorage().read(Storage.Constants.LAST_EVENT_TIME);
                longOrNull = str2 != null ? StringsKt.toLongOrNull(str2) : null;
                String str3 = remnantDataMigration2.amplitude.getStorage().read(Storage.Constants.LAST_EVENT_ID);
                Long longOrNull3 = str3 != null ? StringsKt.toLongOrNull(str3) : null;
                Long longValue3 = remnantDataMigration2.databaseStorage.getLongValue(PREVIOUS_SESSION_ID_KEY);
                longValue = remnantDataMigration2.databaseStorage.getLongValue(LAST_EVENT_TIME_KEY);
                longValue2 = remnantDataMigration2.databaseStorage.getLongValue(LAST_EVENT_ID_KEY);
                if (longOrNull2 != null || longValue3 == null) {
                    l = longOrNull3;
                } else {
                    Storage storage3 = remnantDataMigration2.amplitude.getStorage();
                    String string2 = longValue3.toString();
                    c01021.L$0 = remnantDataMigration2;
                    c01021.L$1 = longOrNull;
                    c01021.L$2 = longOrNull3;
                    c01021.L$3 = longValue;
                    c01021.L$4 = longValue2;
                    c01021.label = 1;
                    if (storage3.write(constants2, string2, c01021) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    l2 = longOrNull3;
                    l3 = longValue;
                }
                if (longOrNull != null && longValue != null) {
                    Storage storage4 = remnantDataMigration2.amplitude.getStorage();
                    Storage.Constants constants3 = Storage.Constants.LAST_EVENT_TIME;
                    String string3 = longValue.toString();
                    c01021.L$0 = remnantDataMigration2;
                    c01021.L$1 = l;
                    c01021.L$2 = longValue2;
                    c01021.L$3 = null;
                    c01021.L$4 = null;
                    c01021.label = 2;
                    if (storage4.write(constants3, string3, c01021) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remnantDataMigration = remnantDataMigration2;
                    l4 = longValue2;
                    remnantDataMigration.databaseStorage.removeLongValue(LAST_EVENT_TIME_KEY);
                    longValue2 = l4;
                    remnantDataMigration2 = remnantDataMigration;
                    if (l == null) {
                        storage = remnantDataMigration2.amplitude.getStorage();
                        constants = Storage.Constants.LAST_EVENT_ID;
                        string = longValue2.toString();
                        c01021.L$0 = remnantDataMigration2;
                        c01021.L$1 = null;
                        c01021.L$2 = null;
                        c01021.L$3 = null;
                        c01021.L$4 = null;
                        c01021.label = 3;
                        if (storage.write(constants, string, c01021) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        remnantDataMigration2.databaseStorage.removeLongValue(LAST_EVENT_ID_KEY);
                    }
                } else if (l == null) {
                    storage = remnantDataMigration2.amplitude.getStorage();
                    constants = Storage.Constants.LAST_EVENT_ID;
                    string = longValue2.toString();
                    c01021.L$0 = remnantDataMigration2;
                    c01021.L$1 = null;
                    c01021.L$2 = null;
                    c01021.L$3 = null;
                    c01021.L$4 = null;
                    c01021.label = 3;
                    if (storage.write(constants, string, c01021) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remnantDataMigration2.databaseStorage.removeLongValue(LAST_EVENT_ID_KEY);
                }
                return Unit.INSTANCE;
            }
            if (i2 == 1) {
                Long l5 = (Long) c01021.L$4;
                l3 = (Long) c01021.L$3;
                l2 = (Long) c01021.L$2;
                longOrNull = (Long) c01021.L$1;
                RemnantDataMigration remnantDataMigration3 = (RemnantDataMigration) c01021.L$0;
                ResultKt.throwOnFailure(obj);
                longValue2 = l5;
                remnantDataMigration2 = remnantDataMigration3;
            } else {
                if (i2 == 2) {
                    l4 = (Long) c01021.L$2;
                    l = (Long) c01021.L$1;
                    remnantDataMigration = (RemnantDataMigration) c01021.L$0;
                    ResultKt.throwOnFailure(obj);
                    remnantDataMigration.databaseStorage.removeLongValue(LAST_EVENT_TIME_KEY);
                    longValue2 = l4;
                    remnantDataMigration2 = remnantDataMigration;
                    if (l == null && longValue2 != null) {
                        storage = remnantDataMigration2.amplitude.getStorage();
                        constants = Storage.Constants.LAST_EVENT_ID;
                        string = longValue2.toString();
                        c01021.L$0 = remnantDataMigration2;
                        c01021.L$1 = null;
                        c01021.L$2 = null;
                        c01021.L$3 = null;
                        c01021.L$4 = null;
                        c01021.label = 3;
                        if (storage.write(constants, string, c01021) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                remnantDataMigration2 = (RemnantDataMigration) c01021.L$0;
                ResultKt.throwOnFailure(obj);
            }
            remnantDataMigration2.databaseStorage.removeLongValue(LAST_EVENT_ID_KEY);
            return Unit.INSTANCE;
            remnantDataMigration2.databaseStorage.removeLongValue(PREVIOUS_SESSION_ID_KEY);
            longValue = l3;
            l = l2;
            if (longOrNull != null) {
            }
            if (l == null) {
                storage = remnantDataMigration2.amplitude.getStorage();
                constants = Storage.Constants.LAST_EVENT_ID;
                string = longValue2.toString();
                c01021.L$0 = remnantDataMigration2;
                c01021.L$1 = null;
                c01021.L$2 = null;
                c01021.L$3 = null;
                c01021.L$4 = null;
                c01021.label = 3;
                if (storage.write(constants, string, c01021) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                remnantDataMigration2.databaseStorage.removeLongValue(LAST_EVENT_ID_KEY);
            }
        } catch (Exception e) {
            LogcatLogger.INSTANCE.getLogger().error("session data migration failed: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object moveEvents(Continuation continuation) {
        C00971 c00971;
        RemnantDataMigration remnantDataMigration;
        Iterator<JSONObject> it;
        if (continuation instanceof C00971) {
            c00971 = (C00971) continuation;
            int i = c00971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00971.label = i - Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(continuation);
            }
        } else {
            c00971 = new C00971(continuation);
        }
        Object obj = c00971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00971.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = this;
                it = this.databaseStorage.readEventsContent().iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c00971.L$1;
                RemnantDataMigration remnantDataMigration2 = (RemnantDataMigration) c00971.L$0;
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = remnantDataMigration2;
            }
            while (it.hasNext()) {
                JSONObject next = it.next();
                Storage storage = remnantDataMigration.amplitude.getStorage();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(remnantDataMigration.databaseStorage);
                c00971.L$0 = remnantDataMigration;
                c00971.L$1 = it;
                c00971.label = 1;
                if (remnantDataMigration.moveEvent(next, storage, anonymousClass2, c00971) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            LogcatLogger.INSTANCE.getLogger().error("events migration failed: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveEvents$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        AnonymousClass2(Object obj) {
            super(1, obj, DatabaseStorage.class, "removeEvent", "removeEvent(J)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            ((DatabaseStorage) ((CallableReference) this).receiver).removeEvent(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object moveIdentifies(Continuation continuation) {
        C00981 c00981;
        RemnantDataMigration remnantDataMigration;
        Iterator<JSONObject> it;
        if (continuation instanceof C00981) {
            c00981 = (C00981) continuation;
            int i = c00981.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00981.label = i - Integer.MIN_VALUE;
            } else {
                c00981 = new C00981(continuation);
            }
        } else {
            c00981 = new C00981(continuation);
        }
        Object obj = c00981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00981.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = this;
                it = this.databaseStorage.readIdentifiesContent().iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c00981.L$1;
                RemnantDataMigration remnantDataMigration2 = (RemnantDataMigration) c00981.L$0;
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = remnantDataMigration2;
            }
            while (it.hasNext()) {
                JSONObject next = it.next();
                Storage storage = remnantDataMigration.amplitude.getStorage();
                C00992 c00992 = new C00992(remnantDataMigration.databaseStorage);
                c00981.L$0 = remnantDataMigration;
                c00981.L$1 = it;
                c00981.label = 1;
                if (remnantDataMigration.moveEvent(next, storage, c00992, c00981) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            LogcatLogger.INSTANCE.getLogger().error("identifies migration failed: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveIdentifies$2, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C00992 extends FunctionReferenceImpl implements Function1 {
        C00992(Object obj) {
            super(1, obj, DatabaseStorage.class, "removeIdentify", "removeIdentify(J)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            ((DatabaseStorage) ((CallableReference) this).receiver).removeIdentify(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object moveInterceptedIdentifies(Continuation continuation) {
        C01001 c01001;
        RemnantDataMigration remnantDataMigration;
        Iterator<JSONObject> it;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            int i = c01001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01001.label = i - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        Object obj = c01001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01001.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = this;
                it = this.databaseStorage.readInterceptedIdentifiesContent().iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c01001.L$1;
                RemnantDataMigration remnantDataMigration2 = (RemnantDataMigration) c01001.L$0;
                ResultKt.throwOnFailure(obj);
                remnantDataMigration = remnantDataMigration2;
            }
            while (it.hasNext()) {
                JSONObject next = it.next();
                Storage identifyInterceptStorage = remnantDataMigration.amplitude.getIdentifyInterceptStorage();
                C01012 c01012 = new C01012(remnantDataMigration.databaseStorage);
                c01001.L$0 = remnantDataMigration;
                c01001.L$1 = it;
                c01001.label = 1;
                if (remnantDataMigration.moveEvent(next, identifyInterceptStorage, c01012, c01001) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            LogcatLogger.INSTANCE.getLogger().error("intercepted identifies migration failed: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.RemnantDataMigration$moveInterceptedIdentifies$2, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C01012 extends FunctionReferenceImpl implements Function1 {
        C01012(Object obj) {
            super(1, obj, DatabaseStorage.class, "removeInterceptedIdentify", "removeInterceptedIdentify(J)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            ((DatabaseStorage) ((CallableReference) this).receiver).removeInterceptedIdentify(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object moveEvent(JSONObject jSONObject, Storage storage, Function1 function1, Continuation continuation) {
        C00961 c00961;
        long j;
        if (continuation instanceof C00961) {
            c00961 = (C00961) continuation;
            int i = c00961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00961.label = i - Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuation);
            }
        } else {
            c00961 = new C00961(continuation);
        }
        Object obj = c00961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00961.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                long jConvertLegacyEvent = convertLegacyEvent(jSONObject);
                BaseEvent baseEvent = JSONUtilKt.toBaseEvent(jSONObject);
                c00961.L$0 = function1;
                c00961.J$0 = jConvertLegacyEvent;
                c00961.label = 1;
                if (storage.writeEvent(baseEvent, c00961) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jConvertLegacyEvent;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = c00961.J$0;
                function1 = (Function1) c00961.L$0;
                ResultKt.throwOnFailure(obj);
            }
            function1.invoke(Boxing.boxLong(j));
        } catch (Exception e) {
            LogcatLogger.INSTANCE.getLogger().error("event migration failed: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    private final long convertLegacyEvent(JSONObject event) throws JSONException {
        long j = event.getLong(DatabaseConstants.ROW_ID_FIELD);
        event.put("event_id", j);
        JSONObject jSONObjectOptJSONObject = event.optJSONObject("library");
        if (jSONObjectOptJSONObject != null) {
            event.put("library", jSONObjectOptJSONObject.getString("name") + '/' + jSONObjectOptJSONObject.getString(Plan.AMP_PLAN_VERSION));
        }
        Object objOpt = event.opt(LiveUpdateRequest.TIMESTAMP);
        if (objOpt != null) {
            event.put("time", objOpt);
        }
        Object objOpt2 = event.opt("uuid");
        if (objOpt2 != null) {
            event.put("insert_id", objOpt2);
        }
        JSONObject jSONObjectOptJSONObject2 = event.optJSONObject("api_properties");
        if (jSONObjectOptJSONObject2 != null) {
            Object objOpt3 = jSONObjectOptJSONObject2.opt("androidADID");
            if (objOpt3 != null) {
                Intrinsics.checkNotNullExpressionValue(objOpt3, "opt(\"androidADID\")");
                event.put(TrackingOptions.AMP_TRACKING_OPTION_ADID, objOpt3);
            }
            Object objOpt4 = jSONObjectOptJSONObject2.opt("android_app_set_id");
            if (objOpt4 != null) {
                Intrinsics.checkNotNullExpressionValue(objOpt4, "opt(\"android_app_set_id\")");
                event.put("android_app_set_id", objOpt4);
            }
            Object objOpt5 = jSONObjectOptJSONObject2.opt("productId");
            if (objOpt5 != null) {
                Intrinsics.checkNotNullExpressionValue(objOpt5, "opt(\"productId\")");
                event.put("productId", objOpt5);
            }
            Object objOpt6 = jSONObjectOptJSONObject2.opt("quantity");
            if (objOpt6 != null) {
                Intrinsics.checkNotNullExpressionValue(objOpt6, "opt(\"quantity\")");
                event.put("quantity", objOpt6);
            }
            Object objOpt7 = jSONObjectOptJSONObject2.opt("price");
            if (objOpt7 != null) {
                Intrinsics.checkNotNullExpressionValue(objOpt7, "opt(\"price\")");
                event.put("price", objOpt7);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("location");
            if (jSONObjectOptJSONObject3 != null) {
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject3, "optJSONObject(\"location\")");
                Object objOpt8 = jSONObjectOptJSONObject3.opt("lat");
                if (objOpt8 != null) {
                    Intrinsics.checkNotNullExpressionValue(objOpt8, "opt(\"lat\")");
                    event.put("location_lat", objOpt8);
                }
                Object objOpt9 = jSONObjectOptJSONObject3.opt("lng");
                if (objOpt9 != null) {
                    Intrinsics.checkNotNullExpressionValue(objOpt9, "opt(\"lng\")");
                    event.put("location_lng", objOpt9);
                }
            }
        }
        Object objOpt10 = event.opt(Revenue.REVENUE_PRODUCT_ID);
        if (objOpt10 != null) {
            event.put("productId", objOpt10);
        }
        Object objOpt11 = event.opt(Revenue.REVENUE_QUANTITY);
        if (objOpt11 != null) {
            event.put("quantity", objOpt11);
        }
        Object objOpt12 = event.opt(Revenue.REVENUE_PRICE);
        if (objOpt12 != null) {
            event.put("price", objOpt12);
        }
        Object objOpt13 = event.opt(Revenue.REVENUE_TYPE);
        if (objOpt13 != null) {
            event.put("revenueType", objOpt13);
        }
        return j;
    }
}
