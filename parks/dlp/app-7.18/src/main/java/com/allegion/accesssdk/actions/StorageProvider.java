package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.IStorageProvidable;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.alsecurity.AlSecureStorage;
import com.allegion.altranslation.AlJsonUtility;
import com.allegion.logging.AlLog;
import com.amplitude.android.migration.DatabaseConstants;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J-\u0010\u0015\u001a\u0002H\u0016\"\b\b\u0000\u0010\u0016*\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0019H\u0016¢\u0006\u0002\u0010\u001aJ'\u0010\u001b\u001a\u00020\u0014\"\b\b\u0000\u0010\u0016*\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u0002H\u0016H\u0016¢\u0006\u0002\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/allegion/accesssdk/actions/StorageProvider;", "Lcom/allegion/accesssdk/interfaces/IStorageProvidable;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "secureStorage", "Lcom/allegion/alsecurity/AlSecureStorage;", "jsonUtility", "Lcom/allegion/altranslation/AlJsonUtility;", "(Lcom/allegion/accesssdk/configuration/SDKConfiguration;Lcom/allegion/alsecurity/AlSecureStorage;Lcom/allegion/altranslation/AlJsonUtility;)V", "getJsonUtility", "()Lcom/allegion/altranslation/AlJsonUtility;", "getSdkConfiguration", "()Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "getSecureStorage", "()Lcom/allegion/alsecurity/AlSecureStorage;", "contains", "", "key", "", "remove", "", "retrieve", "T", "Ljava/io/Serializable;", LiveUpdateRequest.TYPE, "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;", DatabaseConstants.STORE_TABLE_NAME, "data", "(Ljava/lang/String;Ljava/io/Serializable;)V", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StorageProvider implements IStorageProvidable {

    @Nullable
    private final AlJsonUtility jsonUtility;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    @Nullable
    private final AlSecureStorage secureStorage;

    public StorageProvider(@NotNull SDKConfiguration sDKConfiguration, @Nullable AlSecureStorage alSecureStorage, @Nullable AlJsonUtility alJsonUtility) {
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.sdkConfiguration = sDKConfiguration;
        this.secureStorage = alSecureStorage;
        this.jsonUtility = alJsonUtility;
    }

    public /* synthetic */ StorageProvider(SDKConfiguration sDKConfiguration, AlSecureStorage alSecureStorage, AlJsonUtility alJsonUtility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDKConfiguration, (i & 2) != 0 ? null : alSecureStorage, (i & 4) != 0 ? null : alJsonUtility);
    }

    @NotNull
    public final SDKConfiguration getSdkConfiguration() {
        return this.sdkConfiguration;
    }

    @Nullable
    public final AlSecureStorage getSecureStorage() {
        return this.secureStorage;
    }

    @Nullable
    public final AlJsonUtility getJsonUtility() {
        return this.jsonUtility;
    }

    @Override // com.allegion.accesssdk.interfaces.IStorageProvidable
    public <T extends Serializable> void store(@NotNull String key, @NotNull T data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, DatabaseConstants.STORE_TABLE_NAME, null, 2, null);
        try {
            AlJsonUtility alJsonUtility = this.jsonUtility;
            if (alJsonUtility == null) {
                alJsonUtility = new AlJsonUtility();
            }
            AlSecureStorage alSecureStorage = this.secureStorage;
            if (alSecureStorage == null) {
                alSecureStorage = new AlSecureStorage(this.sdkConfiguration.getApplication(), this.sdkConfiguration.getKeyManagement());
            }
            alSecureStorage.store(key, alJsonUtility.toJson(data));
            LoggingUtility.Companion.logMethodExit$default(companion, DatabaseConstants.STORE_TABLE_NAME, null, null, 6, null);
        } catch (Exception e) {
            AlLog.d("An exception was encountered while attempting to store an object in StorageProvidable Exception: [" + e + "]", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_failed_error_description), companion2.getString(R.string.store_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.IStorageProvidable
    @NotNull
    public <T extends Serializable> T retrieve(@NotNull String key, @NotNull Class<T> type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieve", null, 2, null);
        try {
            AlJsonUtility alJsonUtility = this.jsonUtility;
            if (alJsonUtility == null) {
                alJsonUtility = new AlJsonUtility();
            }
            AlSecureStorage alSecureStorage = this.secureStorage;
            if (alSecureStorage == null) {
                alSecureStorage = new AlSecureStorage(this.sdkConfiguration.getApplication(), this.sdkConfiguration.getKeyManagement());
            }
            T t = (T) alJsonUtility.fromJson(alSecureStorage.retrieve(key), type);
            LoggingUtility.Companion.logMethodExit$default(companion, "retrieve", null, null, 6, null);
            Intrinsics.checkNotNull(t);
            return t;
        } catch (Exception e) {
            AlLog.d("An exception was encountered while attempting to retrieve an object in StorageProvidable Exception: [" + e + "]", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.retrieve_failed_error_description), companion2.getString(R.string.retrieve_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.IStorageProvidable
    public boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "contains", null, 2, null);
        AlSecureStorage alSecureStorage = this.secureStorage;
        if (alSecureStorage == null) {
            alSecureStorage = new AlSecureStorage(this.sdkConfiguration.getApplication(), this.sdkConfiguration.getKeyManagement());
        }
        boolean zContains = alSecureStorage.contains(key);
        LoggingUtility.Companion.logMethodExit$default(companion, "contains", null, null, 6, null);
        return zContains;
    }

    @Override // com.allegion.accesssdk.interfaces.IStorageProvidable
    public void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "remove", null, 2, null);
        AlSecureStorage alSecureStorage = this.secureStorage;
        if (alSecureStorage == null) {
            alSecureStorage = new AlSecureStorage(this.sdkConfiguration.getApplication(), this.sdkConfiguration.getKeyManagement());
        }
        alSecureStorage.remove(key);
        LoggingUtility.Companion.logMethodExit$default(companion, "remove", null, null, 6, null);
    }
}
