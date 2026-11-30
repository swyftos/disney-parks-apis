package com.disney.id.android.bridge;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/bridge/BridgeMessage;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "callback", C4Constants.LogDomain.DEFAULT, "getCallback$IdentitySDK_release", "()Ljava/lang/String;", "setCallback$IdentitySDK_release", "(Ljava/lang/String;)V", "data", "Lcom/google/gson/JsonObject;", "getData$IdentitySDK_release", "()Lcom/google/gson/JsonObject;", "setData$IdentitySDK_release", "(Lcom/google/gson/JsonObject;)V", "keys", C4Constants.LogDomain.DEFAULT, "getKeys$IdentitySDK_release", "()Ljava/util/List;", "setKeys$IdentitySDK_release", "(Ljava/util/List;)V", "executeCallback", C4Constants.LogDomain.DEFAULT, "jsExecutor", "Lcom/disney/id/android/bridge/JavascriptExecutor;", "parameter", "error", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BridgeMessage {
    public static final int $stable = 8;

    @SerializedName("callback")
    @Expose
    @Nullable
    private String callback;

    @SerializedName("data")
    @Expose
    @Nullable
    private JsonObject data;

    @SerializedName("keys")
    @Expose
    @Nullable
    private List<String> keys;

    public static /* synthetic */ void executeCallback$default(BridgeMessage bridgeMessage, JavascriptExecutor javascriptExecutor, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        bridgeMessage.executeCallback(javascriptExecutor, str, str2);
    }

    public final void executeCallback(@NotNull JavascriptExecutor jsExecutor, @Nullable String parameter, @Nullable String error) {
        Intrinsics.checkNotNullParameter(jsExecutor, "jsExecutor");
        String str = this.callback;
        if (str != null) {
            if (parameter == null) {
                parameter = "{}";
            }
            if (error == null) {
                error = C4Constants.LogDomain.DEFAULT;
            }
            jsExecutor.executeJavascript("identitySDKToUI[\"" + str + "\"](" + parameter + ", {\"error\":\"" + error + "\"})");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getCallback$IdentitySDK_release, reason: from getter */
    public final String getCallback() {
        return this.callback;
    }

    @Nullable
    /* JADX INFO: renamed from: getData$IdentitySDK_release, reason: from getter */
    public final JsonObject getData() {
        return this.data;
    }

    @Nullable
    public final List<String> getKeys$IdentitySDK_release() {
        return this.keys;
    }

    public final void setCallback$IdentitySDK_release(@Nullable String str) {
        this.callback = str;
    }

    public final void setData$IdentitySDK_release(@Nullable JsonObject jsonObject) {
        this.data = jsonObject;
    }

    public final void setKeys$IdentitySDK_release(@Nullable List<String> list) {
        this.keys = list;
    }
}
