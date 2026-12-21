package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.localdata.LocalStorage;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: compiled from: RecoveryContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/OneIDRecoveryContext;", "Lcom/disney/id/android/RecoveryContext;", "<init>", "()V", "Ljava/util/Date;", "createdAt", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "recoveryContext", "(Ljava/util/Date;)Lorg/json/JSONObject;", "Lcom/disney/id/android/localdata/LocalStorage;", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "", "getAccessToken", "()Ljava/lang/String;", "accessToken", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(level = DeprecationLevel.WARNING, message = "No longer supported as of 4.10")
@Instrumented
@SourceDebugExtension({"SMAP\nRecoveryContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryContext.kt\ncom/disney/id/android/OneIDRecoveryContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
public final class OneIDRecoveryContext implements RecoveryContext {
    private static final Object lock = new Object();

    @Inject
    public LocalStorage storage;

    public OneIDRecoveryContext() {
        OneIDDagger.getComponent().inject(this);
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    private final JSONObject recoveryContext(Date createdAt) {
        String str = getStorage$OneID_release().get("recoveryContext");
        if (str != null) {
            return new JSONObject(str);
        }
        return new JSONObject().put("createdAt", createdAt != null ? DateISO8601Kt.toISO8601(createdAt) : null);
    }

    static /* synthetic */ JSONObject recoveryContext$default(OneIDRecoveryContext oneIDRecoveryContext, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return oneIDRecoveryContext.recoveryContext(date);
    }

    @Override // com.disney.id.android.RecoveryContext
    public String getAccessToken() {
        JSONObject jSONObjectRecoveryContext$default = recoveryContext$default(this, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectRecoveryContext$default, "recoveryContext$default(...)");
        return JSONExtensionsKt.getStringSafely(jSONObjectRecoveryContext$default, "accessToken");
    }
}
