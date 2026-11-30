package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.localdata.LocalStorage;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u001c\u0010 \u001a\n !*\u0004\u0018\u00010\f0\f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\fH\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR(\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\n¨\u0006&"}, d2 = {"Lcom/disney/id/android/OneIDRecoveryContext;", "Lcom/disney/id/android/RecoveryContext;", "()V", "accessToken", C4Constants.LogDomain.DEFAULT, "getAccessToken", "()Ljava/lang/String;", OneIDRecoveryContext.CREATED_AT, "Ljava/util/Date;", "getCreatedAt", "()Ljava/util/Date;", "recoveryContextUpdated", "Lorg/json/JSONObject;", "getRecoveryContextUpdated", "()Lorg/json/JSONObject;", "value", OneIDRecoveryContext.SESSION_ID, "getSessionId", "setSessionId", "(Ljava/lang/String;)V", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "swid", "getSwid", OneIDRecoveryContext.UPDATED_AT, "getUpdatedAt", "clear", C4Constants.LogDomain.DEFAULT, OneIDRecoveryContext.RECOVERY_CONTEXT, "kotlin.jvm.PlatformType", "save", "saveRecoveryContext", "jsonObject", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(level = DeprecationLevel.WARNING, message = "No longer supported as of 4.10")
@Instrumented
@SourceDebugExtension({"SMAP\nRecoveryContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryContext.kt\ncom/disney/id/android/OneIDRecoveryContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
public final class OneIDRecoveryContext implements RecoveryContext {

    @NotNull
    public static final String ACCESS_TOKEN = "accessToken";

    @NotNull
    public static final String CREATED_AT = "createdAt";

    @NotNull
    public static final String RECOVERY_CONTEXT = "recoveryContext";

    @NotNull
    public static final String SESSION_ID = "sessionId";

    @NotNull
    public static final String SWID = "swid";

    @NotNull
    public static final String UPDATED_AT = "updatedAt";

    @Inject
    public LocalStorage storage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Object lock = new Object();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/id/android/OneIDRecoveryContext$Companion;", C4Constants.LogDomain.DEFAULT, "()V", "ACCESS_TOKEN", C4Constants.LogDomain.DEFAULT, "CREATED_AT", "RECOVERY_CONTEXT", "SESSION_ID", "SWID", "UPDATED_AT", "lock", "getLock", "()Ljava/lang/Object;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Object getLock() {
            return OneIDRecoveryContext.lock;
        }

        private Companion() {
        }
    }

    public OneIDRecoveryContext() {
        OneIDDagger.getComponent().inject(this);
    }

    private final Date getCreatedAt() {
        JSONObject jSONObjectRecoveryContext = recoveryContext(null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectRecoveryContext, "recoveryContext(...)");
        String stringSafely = JSONExtensionsKt.getStringSafely(jSONObjectRecoveryContext, CREATED_AT);
        if (stringSafely != null) {
            return DateISO8601Kt.toISO8601(stringSafely);
        }
        return null;
    }

    private final JSONObject getRecoveryContextUpdated() throws JSONException {
        JSONObject jSONObjectPut = recoveryContext$default(this, null, 1, null).put(UPDATED_AT, DateISO8601Kt.toISO8601(new Date()));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final Date getUpdatedAt() {
        JSONObject jSONObjectRecoveryContext$default = recoveryContext$default(this, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectRecoveryContext$default, "recoveryContext$default(...)");
        String stringSafely = JSONExtensionsKt.getStringSafely(jSONObjectRecoveryContext$default, UPDATED_AT);
        if (stringSafely != null) {
            return DateISO8601Kt.toISO8601(stringSafely);
        }
        return null;
    }

    private final JSONObject recoveryContext(Date createdAt) {
        String str = getStorage$OneID_release().get(RECOVERY_CONTEXT);
        if (str != null) {
            return new JSONObject(str);
        }
        return new JSONObject().put(CREATED_AT, createdAt != null ? DateISO8601Kt.toISO8601(createdAt) : null);
    }

    static /* synthetic */ JSONObject recoveryContext$default(OneIDRecoveryContext oneIDRecoveryContext, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return oneIDRecoveryContext.recoveryContext(date);
    }

    private final void saveRecoveryContext(JSONObject jsonObject) {
        getStorage$OneID_release().put(RECOVERY_CONTEXT, jsonObject == null ? jsonObject.toString() : JSONObjectInstrumentation.toString(jsonObject));
    }

    @Override // com.disney.id.android.RecoveryContext
    public void clear() {
        synchronized (lock) {
            getStorage$OneID_release().remove(RECOVERY_CONTEXT);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.id.android.RecoveryContext
    @Nullable
    public String getAccessToken() {
        JSONObject jSONObjectRecoveryContext$default = recoveryContext$default(this, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectRecoveryContext$default, "recoveryContext$default(...)");
        return JSONExtensionsKt.getStringSafely(jSONObjectRecoveryContext$default, "accessToken");
    }

    @Override // com.disney.id.android.RecoveryContext
    @Nullable
    public String getSessionId() {
        JSONObject jSONObjectRecoveryContext$default = recoveryContext$default(this, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectRecoveryContext$default, "recoveryContext$default(...)");
        return JSONExtensionsKt.getStringSafely(jSONObjectRecoveryContext$default, SESSION_ID);
    }

    @NotNull
    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    @Override // com.disney.id.android.RecoveryContext
    @Nullable
    public String getSwid() {
        JSONObject jSONObjectRecoveryContext$default = recoveryContext$default(this, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectRecoveryContext$default, "recoveryContext$default(...)");
        return JSONExtensionsKt.getStringSafely(jSONObjectRecoveryContext$default, "swid");
    }

    @Override // com.disney.id.android.RecoveryContext
    public void save(@NotNull String accessToken, @NotNull String swid) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(swid, "swid");
        synchronized (lock) {
            JSONObject jSONObjectPut = getRecoveryContextUpdated().put("accessToken", accessToken).put("swid", swid);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            saveRecoveryContext(jSONObjectPut);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.id.android.RecoveryContext
    public void setSessionId(@Nullable String str) {
        synchronized (lock) {
            JSONObject jSONObjectPut = getRecoveryContextUpdated().put(SESSION_ID, str);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            saveRecoveryContext(jSONObjectPut);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setStorage$OneID_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.storage = localStorage;
    }
}
