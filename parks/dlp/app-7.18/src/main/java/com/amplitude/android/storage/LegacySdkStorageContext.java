package com.amplitude.android.storage;

import com.amplitude.android.Amplitude;
import com.amplitude.android.migration.DatabaseStorage;
import com.amplitude.android.migration.DatabaseStorageProvider;
import com.amplitude.android.migration.RemnantDataMigration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/amplitude/android/storage/LegacySdkStorageContext;", "", "amplitude", "Lcom/amplitude/android/Amplitude;", "(Lcom/amplitude/android/Amplitude;)V", "getAmplitude", "()Lcom/amplitude/android/Amplitude;", "databaseStorage", "Lcom/amplitude/android/migration/DatabaseStorage;", "migrateToLatestVersion", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LegacySdkStorageContext {
    private final Amplitude amplitude;
    private final DatabaseStorage databaseStorage;

    public LegacySdkStorageContext(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        this.amplitude = amplitude;
        this.databaseStorage = DatabaseStorageProvider.INSTANCE.getStorage(amplitude);
    }

    @NotNull
    public final Amplitude getAmplitude() {
        return this.amplitude;
    }

    @Nullable
    public final Object migrateToLatestVersion(@NotNull Continuation<? super Unit> continuation) {
        Object objExecute = new RemnantDataMigration(this.amplitude, this.databaseStorage).execute(continuation);
        return objExecute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecute : Unit.INSTANCE;
    }
}
