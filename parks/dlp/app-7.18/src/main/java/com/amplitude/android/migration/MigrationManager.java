package com.amplitude.android.migration;

import android.content.SharedPreferences;
import com.amplitude.android.Amplitude;
import com.amplitude.android.Configuration;
import com.amplitude.android.storage.AndroidStorageContextV1;
import com.amplitude.android.storage.AndroidStorageContextV2;
import com.amplitude.android.storage.LegacySdkStorageContext;
import com.amplitude.android.storage.StorageVersion;
import com.amplitude.common.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\r\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u000eH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/amplitude/android/migration/MigrationManager;", "", "amplitude", "Lcom/amplitude/android/Amplitude;", "(Lcom/amplitude/android/Amplitude;)V", "config", "Lcom/amplitude/android/Configuration;", "currentStorageVersion", "", "logger", "Lcom/amplitude/common/Logger;", "sharedPreferences", "Landroid/content/SharedPreferences;", "migrateOldStorage", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "safePerformMigration", "safePerformMigration$android_release", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MigrationManager {
    private final Amplitude amplitude;
    private final Configuration config;
    private final int currentStorageVersion;
    private final Logger logger;
    private final SharedPreferences sharedPreferences;

    public MigrationManager(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        this.amplitude = amplitude;
        com.amplitude.core.Configuration configuration = amplitude.getConfiguration();
        Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        Configuration configuration2 = (Configuration) configuration;
        this.config = configuration2;
        this.logger = amplitude.getLogger();
        SharedPreferences sharedPreferences = configuration2.getContext().getSharedPreferences("amplitude-android-" + configuration2.getInstanceName(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "config.context.getShared…xt.MODE_PRIVATE\n        )");
        this.sharedPreferences = sharedPreferences;
        this.currentStorageVersion = sharedPreferences.getInt("storage_version", 0);
    }

    @Nullable
    public final Object migrateOldStorage(@NotNull Continuation<? super Unit> continuation) {
        int i = this.currentStorageVersion;
        StorageVersion storageVersion = StorageVersion.V3;
        if (i < storageVersion.getRawValue()) {
            this.logger.debug("Migrating storage to version " + storageVersion.getRawValue());
            Object objSafePerformMigration$android_release = safePerformMigration$android_release(continuation);
            return objSafePerformMigration$android_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSafePerformMigration$android_release : Unit.INSTANCE;
        }
        this.amplitude.getLogger().debug("Storage already at version " + storageVersion.getRawValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    @Nullable
    public final Object safePerformMigration$android_release(@NotNull Continuation<? super Unit> continuation) {
        MigrationManager$safePerformMigration$1 migrationManager$safePerformMigration$1;
        Configuration configuration;
        ?? r7;
        MigrationManager migrationManager;
        AndroidStorageContextV2 androidStorageContextV2;
        if (continuation instanceof MigrationManager$safePerformMigration$1) {
            migrationManager$safePerformMigration$1 = (MigrationManager$safePerformMigration$1) continuation;
            int i = migrationManager$safePerformMigration$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                migrationManager$safePerformMigration$1.label = i - Integer.MIN_VALUE;
            } else {
                migrationManager$safePerformMigration$1 = new MigrationManager$safePerformMigration$1(this, continuation);
            }
        } else {
            migrationManager$safePerformMigration$1 = new MigrationManager$safePerformMigration$1(this, continuation);
        }
        Object obj = migrationManager$safePerformMigration$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = migrationManager$safePerformMigration$1.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                com.amplitude.core.Configuration configuration2 = this.amplitude.getConfiguration();
                Intrinsics.checkNotNull(configuration2, "null cannot be cast to non-null type com.amplitude.android.Configuration");
                configuration = (Configuration) configuration2;
                this = this;
                if (configuration.getMigrateLegacyData()) {
                    LegacySdkStorageContext legacySdkStorageContext = new LegacySdkStorageContext(this.amplitude);
                    migrationManager$safePerformMigration$1.L$0 = this;
                    migrationManager$safePerformMigration$1.L$1 = configuration;
                    migrationManager$safePerformMigration$1.label = 1;
                    if (legacySdkStorageContext.migrateToLatestVersion(migrationManager$safePerformMigration$1) == coroutine_suspended) {
                        this = this;
                        return coroutine_suspended;
                    }
                }
            } else {
                try {
                    if (r2 == 1) {
                        Configuration configuration3 = (Configuration) migrationManager$safePerformMigration$1.L$1;
                        MigrationManager migrationManager2 = (MigrationManager) migrationManager$safePerformMigration$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        configuration = configuration3;
                        r7 = migrationManager2;
                    } else if (r2 == 2) {
                        Configuration configuration4 = (Configuration) migrationManager$safePerformMigration$1.L$1;
                        MigrationManager migrationManager3 = (MigrationManager) migrationManager$safePerformMigration$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        configuration = configuration4;
                        migrationManager = migrationManager3;
                        androidStorageContextV2 = new AndroidStorageContextV2(migrationManager.amplitude, configuration);
                        migrationManager$safePerformMigration$1.L$0 = migrationManager;
                        migrationManager$safePerformMigration$1.L$1 = null;
                        migrationManager$safePerformMigration$1.label = 3;
                        this = migrationManager;
                        if (androidStorageContextV2.migrateToLatestVersion(migrationManager$safePerformMigration$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (r2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        MigrationManager migrationManager4 = (MigrationManager) migrationManager$safePerformMigration$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        this = migrationManager4;
                    }
                    this.sharedPreferences.edit().putInt("storage_version", StorageVersion.V3.getRawValue()).apply();
                } catch (Throwable th) {
                    th = th;
                    this = r2;
                    this.logger.error("Failed to migrate storage: " + th.getMessage());
                }
                return Unit.INSTANCE;
            }
            this = this;
            AndroidStorageContextV1 androidStorageContextV1 = new AndroidStorageContextV1(r7.amplitude, configuration);
            migrationManager$safePerformMigration$1.L$0 = r7;
            migrationManager$safePerformMigration$1.L$1 = configuration;
            migrationManager$safePerformMigration$1.label = 2;
            migrationManager = r7;
            if (androidStorageContextV1.migrateToLatestVersion(migrationManager$safePerformMigration$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            androidStorageContextV2 = new AndroidStorageContextV2(migrationManager.amplitude, configuration);
            migrationManager$safePerformMigration$1.L$0 = migrationManager;
            migrationManager$safePerformMigration$1.L$1 = null;
            migrationManager$safePerformMigration$1.label = 3;
            this = migrationManager;
            if (androidStorageContextV2.migrateToLatestVersion(migrationManager$safePerformMigration$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.sharedPreferences.edit().putInt("storage_version", StorageVersion.V3.getRawValue()).apply();
        } catch (Throwable th2) {
            th = th2;
        }
        return Unit.INSTANCE;
    }
}
