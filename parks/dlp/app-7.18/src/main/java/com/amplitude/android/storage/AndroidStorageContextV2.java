package com.amplitude.android.storage;

import android.content.SharedPreferences;
import com.amplitude.android.Amplitude;
import com.amplitude.android.Configuration;
import com.amplitude.android.migration.AndroidStorageMigration;
import com.amplitude.android.migration.IdentityStorageMigration;
import com.amplitude.common.Logger;
import com.amplitude.core.Storage;
import com.amplitude.id.FileIdentityStorage;
import com.amplitude.id.IdentityConfiguration;
import com.amplitude.id.IdentityStorageProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0011\u0010\u001a\u001a\u00020\u001bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/amplitude/android/storage/AndroidStorageContextV2;", "", "amplitude", "Lcom/amplitude/android/Amplitude;", "configuration", "Lcom/amplitude/android/Configuration;", "(Lcom/amplitude/android/Amplitude;Lcom/amplitude/android/Configuration;)V", "eventsStorage", "Lcom/amplitude/android/storage/AndroidStorageV2;", "getEventsStorage", "()Lcom/amplitude/android/storage/AndroidStorageV2;", "identifyInterceptStorage", "getIdentifyInterceptStorage", "identityStorage", "Lcom/amplitude/id/FileIdentityStorage;", "getIdentityStorage", "()Lcom/amplitude/id/FileIdentityStorage;", "storageDirectories", "", "Ljava/io/File;", "createAndroidStorage", "storageDirName", "", "sharedPreferencesName", "generateIdentityConfiguration", "Lcom/amplitude/id/IdentityConfiguration;", "migrateToLatestVersion", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidStorageContextV2 {
    private final Amplitude amplitude;
    private final AndroidStorageV2 eventsStorage;
    private final AndroidStorageV2 identifyInterceptStorage;
    private final FileIdentityStorage identityStorage;
    private final List storageDirectories;

    /* JADX INFO: renamed from: com.amplitude.android.storage.AndroidStorageContextV2$migrateToLatestVersion$1, reason: invalid class name */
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
            return AndroidStorageContextV2.this.migrateToLatestVersion(this);
        }
    }

    public AndroidStorageContextV2(@NotNull Amplitude amplitude, @NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.amplitude = amplitude;
        ArrayList arrayList = new ArrayList();
        this.storageDirectories = arrayList;
        this.eventsStorage = createAndroidStorage(configuration, "amplitude-disk-queue", "amplitude-android-" + configuration.getInstanceName());
        this.identifyInterceptStorage = createAndroidStorage(configuration, "amplitude-identify-intercept-disk-queue", "amplitude-identify-intercept-" + configuration.getInstanceName());
        IdentityConfiguration identityConfigurationGenerateIdentityConfiguration = generateIdentityConfiguration(amplitude, configuration);
        arrayList.add(identityConfigurationGenerateIdentityConfiguration.getStorageDirectory());
        this.identityStorage = new FileIdentityStorage(identityConfigurationGenerateIdentityConfiguration);
    }

    @NotNull
    public final AndroidStorageV2 getEventsStorage() {
        return this.eventsStorage;
    }

    @NotNull
    public final FileIdentityStorage getIdentityStorage() {
        return this.identityStorage;
    }

    @NotNull
    public final AndroidStorageV2 getIdentifyInterceptStorage() {
        return this.identifyInterceptStorage;
    }

    private final IdentityConfiguration generateIdentityConfiguration(Amplitude amplitude, Configuration configuration) {
        File dir = configuration.getContext().getDir("amplitude-kotlin-" + configuration.getInstanceName(), 0);
        String instanceName = configuration.getInstanceName();
        String apiKey = configuration.getApiKey();
        IdentityStorageProvider identityStorageProvider = configuration.getIdentityStorageProvider();
        Logger logger = configuration.getLoggerProvider().getLogger(amplitude);
        String str = "amplitude-identity-" + configuration.getInstanceName();
        Intrinsics.checkNotNullExpressionValue(dir, "storageDirectory");
        return new IdentityConfiguration(instanceName, apiKey, null, identityStorageProvider, dir, str, logger, 4, null);
    }

    private final AndroidStorageV2 createAndroidStorage(Configuration configuration, String storageDirName, String sharedPreferencesName) {
        File dir = configuration.getContext().getDir(storageDirName, 0);
        List list = this.storageDirectories;
        Intrinsics.checkNotNullExpressionValue(dir, "storageDirectory");
        list.add(dir);
        SharedPreferences sharedPreferences = configuration.getContext().getSharedPreferences(sharedPreferencesName, 0);
        String instanceName = configuration.getInstanceName();
        Logger logger = configuration.getLoggerProvider().getLogger(this.amplitude);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        return new AndroidStorageV2(instanceName, logger, sharedPreferences, dir, this.amplitude.getDiagnostics());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object migrateToLatestVersion(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        AndroidStorageV2 androidStorageV2;
        AndroidStorageMigration androidStorageMigration;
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
            new IdentityStorageMigration(this.identityStorage, this.amplitude.getIdentityStorage(), this.amplitude.getLogger()).execute();
            if (Intrinsics.areEqual(this.amplitude.getConfiguration().getInstanceName(), com.amplitude.core.Configuration.DEFAULT_INSTANCE)) {
                Storage storage = this.amplitude.getStorage();
                AndroidStorageV2 androidStorageV3 = storage instanceof AndroidStorageV2 ? (AndroidStorageV2) storage : null;
                if (androidStorageV3 != null) {
                    AndroidStorageMigration androidStorageMigration2 = new AndroidStorageMigration(this.eventsStorage, androidStorageV3, this.amplitude.getLogger());
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 1;
                    if (androidStorageMigration2.execute(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Storage identifyInterceptStorage = this.amplitude.getIdentifyInterceptStorage();
                if (identifyInterceptStorage instanceof AndroidStorageV2) {
                }
                if (androidStorageV2 != null) {
                    androidStorageMigration = new AndroidStorageMigration(this.identifyInterceptStorage, androidStorageV2, this.amplitude.getLogger());
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 2;
                    if (androidStorageMigration.execute(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else if (i2 == 1) {
            this = (AndroidStorageContextV2) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            Storage identifyInterceptStorage2 = this.amplitude.getIdentifyInterceptStorage();
            androidStorageV2 = identifyInterceptStorage2 instanceof AndroidStorageV2 ? (AndroidStorageV2) identifyInterceptStorage2 : null;
            if (androidStorageV2 != null) {
                androidStorageMigration = new AndroidStorageMigration(this.identifyInterceptStorage, androidStorageV2, this.amplitude.getLogger());
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 2;
                if (androidStorageMigration.execute(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AndroidStorageContextV2) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        for (File file : this.storageDirectories) {
            String[] list = file.list();
            if (list != null && list.length == 0) {
                file.delete();
            }
        }
        return Unit.INSTANCE;
    }
}
