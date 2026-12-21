package com.segment.analytics.kotlin.core;

import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eJ\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H&J\u0011\u0010\u000e\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0011\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J!\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001cR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/segment/analytics/kotlin/core/Storage;", "", "storageDirectory", "Ljava/io/File;", "getStorageDirectory", "()Ljava/io/File;", "read", "", "key", "Lcom/segment/analytics/kotlin/core/Storage$Constants;", "remove", "", "removeFile", "filePath", "rollover", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeToStore", "systemUpdate", "system", "Lcom/segment/analytics/kotlin/core/System;", "(Lcom/segment/analytics/kotlin/core/System;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfoUpdate", "userInfo", "Lcom/segment/analytics/kotlin/core/UserInfo;", "(Lcom/segment/analytics/kotlin/core/UserInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "write", "value", "(Lcom/segment/analytics/kotlin/core/Storage$Constants;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Constants", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Storage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_BATCH_SIZE = 475000;
    public static final int MAX_PAYLOAD_SIZE = 32000;

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Storage$systemUpdate$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.systemUpdate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Storage$userInfoUpdate$1, reason: invalid class name and case insensitive filesystem */
    static final class C00641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00641(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.userInfoUpdate(null, null, this);
        }
    }

    @NotNull
    File getStorageDirectory();

    @Nullable
    String read(@NotNull Constants key);

    boolean remove(@NotNull Constants key);

    boolean removeFile(@NotNull String filePath);

    @Nullable
    Object rollover(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object subscribeToStore(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object systemUpdate(@NotNull System system, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object userInfoUpdate(@NotNull UserInfo userInfo, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object write(@NotNull Constants constants, @NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/segment/analytics/kotlin/core/Storage$Companion;", "", "()V", "MAX_BATCH_SIZE", "", "MAX_PAYLOAD_SIZE", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MAX_BATCH_SIZE = 475000;
        public static final int MAX_PAYLOAD_SIZE = 32000;

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/segment/analytics/kotlin/core/Storage$Constants;", "", "rawVal", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawVal", "()Ljava/lang/String;", "UserId", "Traits", "AnonymousId", "Settings", "Events", "AppVersion", "AppBuild", "LegacyAppBuild", "DeviceId", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Constants {
        UserId("segment.userId"),
        Traits("segment.traits"),
        AnonymousId("segment.anonymousId"),
        Settings("segment.settings"),
        Events("segment.events"),
        AppVersion("segment.app.version"),
        AppBuild("segment.app.build"),
        LegacyAppBuild("build"),
        DeviceId("segment.device.id");

        private final String rawVal;

        Constants(String str) {
            this.rawVal = str;
        }

        @NotNull
        public final String getRawVal() {
            return this.rawVal;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:31:0x0096  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public static Object userInfoUpdate(@NotNull Storage storage, @NotNull UserInfo userInfo, @NotNull Continuation<? super Unit> continuation) {
            C00641 c00641;
            Storage storage2;
            UserInfo userInfo2;
            JsonObject traits;
            Constants constants;
            String strEncodeToString;
            if (continuation instanceof C00641) {
                c00641 = (C00641) continuation;
                int i = c00641.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c00641.label = i - Integer.MIN_VALUE;
                } else {
                    c00641 = new C00641(continuation);
                }
            } else {
                c00641 = new C00641(continuation);
            }
            Object obj = c00641.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c00641.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Constants constants2 = Constants.AnonymousId;
                String anonymousId = userInfo.getAnonymousId();
                c00641.L$0 = storage;
                c00641.L$1 = userInfo;
                c00641.label = 1;
                if (storage.write(constants2, anonymousId, c00641) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 == 1) {
                    userInfo = (UserInfo) c00641.L$1;
                    storage = (Storage) c00641.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i2 == 2) {
                    userInfo2 = (UserInfo) c00641.L$1;
                    storage2 = (Storage) c00641.L$0;
                    ResultKt.throwOnFailure(obj);
                    Storage storage3 = storage2;
                    userInfo = userInfo2;
                    storage = storage3;
                    traits = userInfo.getTraits();
                    if (traits != null) {
                        constants = Constants.Traits;
                        strEncodeToString = Json.Default.encodeToString(JsonObject.Companion.serializer(), traits);
                        c00641.L$0 = storage;
                        c00641.L$1 = null;
                        c00641.label = 3;
                        if (storage.write(constants, strEncodeToString, c00641) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        Boxing.boxBoolean(storage.remove(Constants.Traits));
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            String userId = userInfo.getUserId();
            if (userId != null) {
                Constants constants3 = Constants.UserId;
                c00641.L$0 = storage;
                c00641.L$1 = userInfo;
                c00641.label = 2;
                if (storage.write(constants3, userId, c00641) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                UserInfo userInfo3 = userInfo;
                storage2 = storage;
                userInfo2 = userInfo3;
                Storage storage4 = storage2;
                userInfo = userInfo2;
                storage = storage4;
            } else {
                Boxing.boxBoolean(storage.remove(Constants.UserId));
            }
            traits = userInfo.getTraits();
            if (traits != null) {
                constants = Constants.Traits;
                strEncodeToString = Json.Default.encodeToString(JsonObject.Companion.serializer(), traits);
                c00641.L$0 = storage;
                c00641.L$1 = null;
                c00641.label = 3;
                if (storage.write(constants, strEncodeToString, c00641) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Boxing.boxBoolean(storage.remove(Constants.Traits));
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public static Object systemUpdate(@NotNull Storage storage, @NotNull System system, @NotNull Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i = anonymousClass1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = anonymousClass1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Settings settings = system.getSettings();
                if (settings != null) {
                    Constants constants = Constants.Settings;
                    String strEncodeToString = Json.Default.encodeToString(Settings.INSTANCE.serializer(), settings);
                    anonymousClass1.L$0 = storage;
                    anonymousClass1.label = 1;
                    if (storage.write(constants, strEncodeToString, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Boxing.boxBoolean(storage.remove(Constants.Settings));
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
