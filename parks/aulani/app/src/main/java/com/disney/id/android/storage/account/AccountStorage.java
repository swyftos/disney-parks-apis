package com.disney.id.android.storage.account;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.storage.SharedStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountStorage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u001c\u001a\u00020\u001d\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u0002H\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001e0#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0002\u0010&J5\u0010'\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001e0#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0002\u0010(J \u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096@¢\u0006\u0002\u0010+R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/disney/id/android/storage/account/AccountStorage;", "Lcom/disney/id/android/storage/SharedStorage;", "<init>", "()V", "accountAccess", "Lcom/disney/id/android/storage/account/AccountAccess;", "getAccountAccess", "()Lcom/disney/id/android/storage/account/AccountAccess;", "setAccountAccess", "(Lcom/disney/id/android/storage/account/AccountAccess;)V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper", "(Lcom/disney/id/android/core/logging/Stumper;)V", "put", "", "T", "key", "", "value", "type", "Ljava/lang/Class;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "get", "(Ljava/lang/String;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "remove", "", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AccountStorage implements SharedStorage {
    private static final String TAG = "AccountStorage";

    @Inject
    public AccountAccess accountAccess;

    @Inject
    public Gson gson;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;
    public static final int $stable = 8;

    public AccountStorage() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        try {
            getAccountAccess().addAccountListener(new AccountListener());
            Stumper.w$default(getStumper(), TAG, "account listener added", LogCategory.UNSECURE, null, 8, null);
        } catch (IllegalStateException e) {
            Stumper.e$default(getStumper(), TAG, "unable to add new account listener " + e.getMessage(), LogCategory.UNSECURE, null, 8, null);
        }
    }

    public final AccountAccess getAccountAccess() {
        AccountAccess accountAccess = this.accountAccess;
        if (accountAccess != null) {
            return accountAccess;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountAccess");
        return null;
    }

    public final void setAccountAccess(AccountAccess accountAccess) {
        Intrinsics.checkNotNullParameter(accountAccess, "<set-?>");
        this.accountAccess = accountAccess;
    }

    public final Gson getGson() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public final void setGson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final Telemetry getTelemetry() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    public final void setTelemetry(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final Stumper getStumper() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.storage.SharedStorage
    public <T> boolean put(String key, T value, Class<T> type, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Stumper.i$default(getStumper(), TAG, "Shared put key: " + key + " value: " + value, LogCategory.SHARED, null, 8, null);
            if (!Intrinsics.areEqual(type, String.class)) {
                return getAccountAccess().setUserData(key, getGson().getAdapter(type).toJson(value));
            }
            AccountAccess accountAccess = getAccountAccess();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            return accountAccess.setUserData(key, (String) value);
        } catch (Exception e) {
            Stumper.e$default(getStumper(), TAG, "Exception  " + e.getMessage(), null, null, 12, null);
            if (telemetryEventKey == null) {
                return false;
            }
            getTelemetry().appendCodes(telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")");
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    @Override // com.disney.id.android.storage.SharedStorage
    public <T> T get(String key, Class<T> type, TelemetryEventKey telemetryEventKey) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Object objFromJson = null;
        try {
            Stumper.i$default(getStumper(), TAG, "get key: " + key, LogCategory.UNSECURE, null, 8, null);
            String userData = getAccountAccess().getUserData(key);
            this = this;
            if (Intrinsics.areEqual(type, String.class)) {
                z = userData instanceof Object;
                if (z) {
                    this = z;
                    objFromJson = (T) userData;
                    this = z;
                }
            } else if (userData != null) {
                try {
                    objFromJson = getGson().getAdapter(type).fromJson(userData);
                    this = this;
                } catch (JsonSyntaxException e) {
                    Stumper.e$default(getStumper(), TAG, "JsonSyntaxException " + e.getMessage(), null, null, 12, null);
                    this = this;
                    if (telemetryEventKey != null) {
                        getTelemetry().appendCodes(telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")");
                        this = this;
                    }
                }
            }
            this = z;
        } catch (Exception e2) {
            Stumper.e$default(this.getStumper(), TAG, "Exception " + e2.getMessage(), null, null, 12, null);
            if (telemetryEventKey != null) {
                this.getTelemetry().appendCodes(telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e2.getMessage() + ")");
            }
        }
        return (T) objFromJson;
    }

    @Override // com.disney.id.android.storage.SharedStorage
    public Object remove(String str, TelemetryEventKey telemetryEventKey, Continuation<? super Unit> continuation) {
        try {
            Stumper.i$default(getStumper(), TAG, "removing key: " + str, LogCategory.UNSECURE, null, 8, null);
            getAccountAccess().setUserData(str, null);
        } catch (Exception e) {
            if (telemetryEventKey != null) {
                getTelemetry().appendCodes(telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")");
            }
            Stumper.e$default(getStumper(), TAG, "Exception  " + e.getMessage(), null, null, 12, null);
        }
        return Unit.INSTANCE;
    }
}
