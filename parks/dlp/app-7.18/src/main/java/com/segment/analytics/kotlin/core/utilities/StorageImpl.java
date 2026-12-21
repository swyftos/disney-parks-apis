package com.segment.analytics.kotlin.core.utilities;

import com.segment.analytics.kotlin.core.Storage;
import com.segment.analytics.kotlin.core.System;
import com.segment.analytics.kotlin.core.UserInfo;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sovran.kotlin.Store;
import sovran.kotlin.Subscriber;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016J\u0011\u0010 \u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u0011\u0010#\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"J!\u0010$\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010&R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/segment/analytics/kotlin/core/utilities/StorageImpl;", "Lsovran/kotlin/Subscriber;", "Lcom/segment/analytics/kotlin/core/Storage;", "store", "Lsovran/kotlin/Store;", "writeKey", "", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "directory", "subject", "(Lsovran/kotlin/Store;Ljava/lang/String;Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/String;Ljava/lang/String;)V", "eventsFile", "Lcom/segment/analytics/kotlin/core/utilities/EventsFileManager;", "getEventsFile$core", "()Lcom/segment/analytics/kotlin/core/utilities/EventsFileManager;", "propertiesFile", "Lcom/segment/analytics/kotlin/core/utilities/PropertiesFile;", "getPropertiesFile$core", "()Lcom/segment/analytics/kotlin/core/utilities/PropertiesFile;", "storageDirectory", "Ljava/io/File;", "getStorageDirectory", "()Ljava/io/File;", "storageDirectoryEvents", "read", "key", "Lcom/segment/analytics/kotlin/core/Storage$Constants;", "remove", "", "removeFile", "filePath", "rollover", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeToStore", "write", "value", "(Lcom/segment/analytics/kotlin/core/Storage$Constants;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StorageImpl implements Subscriber, Storage {
    private final EventsFileManager eventsFile;
    private final CoroutineDispatcher ioDispatcher;
    private final PropertiesFile propertiesFile;
    private final File storageDirectory;
    private final File storageDirectoryEvents;
    private final Store store;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Storage.Constants.values().length];
            try {
                iArr[Storage.Constants.Events.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.utilities.StorageImpl$subscribeToStore$1, reason: invalid class name */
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
            return StorageImpl.this.subscribeToStore(this);
        }
    }

    public StorageImpl(@NotNull Store store, @NotNull String str, @NotNull CoroutineDispatcher coroutineDispatcher, @Nullable String str2, @Nullable String str3) throws IOException {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "ioDispatcher");
        this.store = store;
        this.ioDispatcher = coroutineDispatcher;
        if (str2 == null) {
            str2 = "/tmp/analytics-kotlin/" + str;
        }
        this.storageDirectory = new File(str2);
        File file = new File(getStorageDirectory(), "events");
        this.storageDirectoryEvents = file;
        PropertiesFile propertiesFile = new PropertiesFile(getStorageDirectory(), str);
        this.propertiesFile = propertiesFile;
        this.eventsFile = new EventsFileManager(file, str, propertiesFile, str3);
        propertiesFile.load();
    }

    public /* synthetic */ StorageImpl(Store store, String str, CoroutineDispatcher coroutineDispatcher, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(store, str, coroutineDispatcher, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public Object systemUpdate(@NotNull System system, @NotNull Continuation<? super Unit> continuation) {
        return Storage.DefaultImpls.systemUpdate(this, system, continuation);
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public Object userInfoUpdate(@NotNull UserInfo userInfo, @NotNull Continuation<? super Unit> continuation) {
        return Storage.DefaultImpls.userInfoUpdate(this, userInfo, continuation);
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @NotNull
    public File getStorageDirectory() {
        return this.storageDirectory;
    }

    @NotNull
    /* JADX INFO: renamed from: getPropertiesFile$core, reason: from getter */
    public final PropertiesFile getPropertiesFile() {
        return this.propertiesFile;
    }

    @NotNull
    /* JADX INFO: renamed from: getEventsFile$core, reason: from getter */
    public final EventsFileManager getEventsFile() {
        return this.eventsFile;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public Object subscribeToStore(@NotNull Continuation<? super Unit> continuation) {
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
            Store store = this.store;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
            CoroutineDispatcher coroutineDispatcher = this.ioDispatcher;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            if (store.subscribe(this, orCreateKotlinClass, true, coroutineDispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                this = (StorageImpl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        StorageImpl storageImpl = this;
        Store store2 = storageImpl.store;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(storageImpl);
        CoroutineDispatcher coroutineDispatcher2 = storageImpl.ioDispatcher;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(System.class);
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (store2.subscribe(storageImpl, orCreateKotlinClass2, true, coroutineDispatcher2, anonymousClass3, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.utilities.StorageImpl$subscribeToStore$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, StorageImpl.class, "userInfoUpdate", "userInfoUpdate(Lcom/segment/analytics/kotlin/core/UserInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(UserInfo userInfo, Continuation continuation) {
            return ((StorageImpl) ((CallableReference) this).receiver).userInfoUpdate(userInfo, continuation);
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.utilities.StorageImpl$subscribeToStore$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, StorageImpl.class, "systemUpdate", "systemUpdate(Lcom/segment/analytics/kotlin/core/System;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(System system, Continuation continuation) {
            return ((StorageImpl) ((CallableReference) this).receiver).systemUpdate(system, continuation);
        }
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public Object write(@NotNull Storage.Constants constants, @NotNull String str, @NotNull Continuation<? super Unit> continuation) throws Exception {
        if (WhenMappings.$EnumSwitchMapping$0[constants.ordinal()] == 1) {
            if (str.length() < 32000) {
                Object objStoreEvent = this.eventsFile.storeEvent(str, continuation);
                return objStoreEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStoreEvent : Unit.INSTANCE;
            }
            throw new Exception("enqueued payload is too large");
        }
        this.propertiesFile.putString(constants.getRawVal(), str);
        return Unit.INSTANCE;
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public String read(@NotNull Storage.Constants key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (WhenMappings.$EnumSwitchMapping$0[key.ordinal()] == 1) {
            return CollectionsKt.joinToString$default(this.eventsFile.read(), null, null, null, 0, null, null, 63, null);
        }
        return this.propertiesFile.getString(key.getRawVal(), null);
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    public boolean remove(@NotNull Storage.Constants key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (WhenMappings.$EnumSwitchMapping$0[key.ordinal()] != 1) {
            this.propertiesFile.remove(key.getRawVal());
        }
        return true;
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    public boolean removeFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.eventsFile.remove(filePath);
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public Object rollover(@NotNull Continuation<? super Unit> continuation) {
        Object objRollover = this.eventsFile.rollover(continuation);
        return objRollover == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRollover : Unit.INSTANCE;
    }
}
