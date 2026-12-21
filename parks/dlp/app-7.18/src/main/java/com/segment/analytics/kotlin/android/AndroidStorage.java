package com.segment.analytics.kotlin.android;

import android.content.Context;
import android.content.SharedPreferences;
import com.segment.analytics.kotlin.android.utilities.AndroidKVS;
import com.segment.analytics.kotlin.core.Storage;
import com.segment.analytics.kotlin.core.System;
import com.segment.analytics.kotlin.core.UserInfo;
import com.segment.analytics.kotlin.core.utilities.EventsFileManager;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.io.File;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\rJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\bH\u0016J\u0011\u0010\u001f\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J\u0011\u0010\"\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J!\u0010#\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/segment/analytics/kotlin/android/AndroidStorage;", "Lsovran/kotlin/Subscriber;", "Lcom/segment/analytics/kotlin/core/Storage;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "store", "Lsovran/kotlin/Store;", "writeKey", "", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "directory", "subject", "(Landroid/content/Context;Lsovran/kotlin/Store;Ljava/lang/String;Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/String;Ljava/lang/String;)V", "eventsFile", "Lcom/segment/analytics/kotlin/core/utilities/EventsFileManager;", "getEventsFile$android_release", "()Lcom/segment/analytics/kotlin/core/utilities/EventsFileManager;", "sharedPreferences", "Landroid/content/SharedPreferences;", "storageDirectory", "Ljava/io/File;", "getStorageDirectory", "()Ljava/io/File;", "read", "key", "Lcom/segment/analytics/kotlin/core/Storage$Constants;", "remove", "", "removeFile", "filePath", "rollover", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeToStore", "write", "value", "(Lcom/segment/analytics/kotlin/core/Storage$Constants;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidStorage implements Subscriber, Storage {
    private final EventsFileManager eventsFile;
    private final CoroutineDispatcher ioDispatcher;
    private final SharedPreferences sharedPreferences;
    private final File storageDirectory;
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
            try {
                iArr[Storage.Constants.LegacyAppBuild.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.android.AndroidStorage$subscribeToStore$1, reason: invalid class name */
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
            return AndroidStorage.this.subscribeToStore(this);
        }
    }

    public AndroidStorage(@NotNull Context context, @NotNull Store store, @NotNull String str, @NotNull CoroutineDispatcher coroutineDispatcher, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "ioDispatcher");
        this.store = store;
        this.ioDispatcher = coroutineDispatcher;
        SharedPreferences sharedPreferences = context.getSharedPreferences("analytics-android-" + str, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…y\", Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences;
        File dir = context.getDir(str2 == null ? "segment-disk-queue" : str2, 0);
        Intrinsics.checkNotNullExpressionValue(dir, "context.getDir(directory…e\", Context.MODE_PRIVATE)");
        this.storageDirectory = dir;
        this.eventsFile = new EventsFileManager(getStorageDirectory(), str, new AndroidKVS(sharedPreferences), str3);
    }

    public /* synthetic */ AndroidStorage(Context context, Store store, String str, CoroutineDispatcher coroutineDispatcher, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, store, str, coroutineDispatcher, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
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
    /* JADX INFO: renamed from: getEventsFile$android_release, reason: from getter */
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
                this = (AndroidStorage) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        AndroidStorage androidStorage = this;
        Store store2 = androidStorage.store;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(androidStorage);
        CoroutineDispatcher coroutineDispatcher2 = androidStorage.ioDispatcher;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(System.class);
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (store2.subscribe(androidStorage, orCreateKotlinClass2, true, coroutineDispatcher2, anonymousClass3, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.android.AndroidStorage$subscribeToStore$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, AndroidStorage.class, "userInfoUpdate", "userInfoUpdate(Lcom/segment/analytics/kotlin/core/UserInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(UserInfo userInfo, Continuation continuation) {
            return ((AndroidStorage) ((CallableReference) this).receiver).userInfoUpdate(userInfo, continuation);
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.android.AndroidStorage$subscribeToStore$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, AndroidStorage.class, "systemUpdate", "systemUpdate(Lcom/segment/analytics/kotlin/core/System;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(System system, Continuation continuation) {
            return ((AndroidStorage) ((CallableReference) this).receiver).systemUpdate(system, continuation);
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
        this.sharedPreferences.edit().putString(constants.getRawVal(), str).apply();
        return Unit.INSTANCE;
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    @Nullable
    public String read(@NotNull Storage.Constants key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = WhenMappings.$EnumSwitchMapping$0[key.ordinal()];
        if (i == 1) {
            return CollectionsKt.joinToString$default(this.eventsFile.read(), null, null, null, 0, null, null, 63, null);
        }
        if (i == 2) {
            int i2 = this.sharedPreferences.getInt(key.getRawVal(), -1);
            if (i2 != -1) {
                return String.valueOf(i2);
            }
            return null;
        }
        return this.sharedPreferences.getString(key.getRawVal(), null);
    }

    @Override // com.segment.analytics.kotlin.core.Storage
    public boolean remove(@NotNull Storage.Constants key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (WhenMappings.$EnumSwitchMapping$0[key.ordinal()] != 1) {
            this.sharedPreferences.edit().putString(key.getRawVal(), null).apply();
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
