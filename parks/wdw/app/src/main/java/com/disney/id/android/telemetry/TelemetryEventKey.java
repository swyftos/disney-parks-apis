package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.lightbox.LightboxActivity;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/telemetry/TelemetryEventKey;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, IdentityBridge.CONVERSATION_ID, "transactionId", LightboxActivity.ACTION_NAME_EXTRA, "Lcom/disney/id/android/telemetry/EventAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/EventAction;)V", "getId", "()Ljava/lang/String;", "getConversationId", "getTransactionId", "getActionName", "()Lcom/disney/id/android/telemetry/EventAction;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TelemetryEventKey {
    public static final int $stable = 0;

    @SerializedName(LightboxActivity.ACTION_NAME_EXTRA)
    @NotNull
    private final EventAction actionName;

    @SerializedName(IdentityBridge.CONVERSATION_ID)
    @Nullable
    private final String conversationId;

    @SerializedName(MethodChannelParams.ID)
    @NotNull
    private final String id;

    @SerializedName("transactionId")
    @Nullable
    private final String transactionId;

    public TelemetryEventKey(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull EventAction eventAction) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(eventAction, LightboxActivity.ACTION_NAME_EXTRA);
        this.id = str;
        this.conversationId = str2;
        this.transactionId = str3;
        this.actionName = eventAction;
    }

    public static /* synthetic */ TelemetryEventKey copy$default(TelemetryEventKey telemetryEventKey, String str, String str2, String str3, EventAction eventAction, int i, Object obj) {
        if ((i & 1) != 0) {
            str = telemetryEventKey.id;
        }
        if ((i & 2) != 0) {
            str2 = telemetryEventKey.conversationId;
        }
        if ((i & 4) != 0) {
            str3 = telemetryEventKey.transactionId;
        }
        if ((i & 8) != 0) {
            eventAction = telemetryEventKey.actionName;
        }
        return telemetryEventKey.copy(str, str2, str3, eventAction);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EventAction getActionName() {
        return this.actionName;
    }

    @NotNull
    public final TelemetryEventKey copy(@NotNull String id, @Nullable String conversationId, @Nullable String transactionId, @NotNull EventAction actionName) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(actionName, LightboxActivity.ACTION_NAME_EXTRA);
        return new TelemetryEventKey(id, conversationId, transactionId, actionName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEventKey)) {
            return false;
        }
        TelemetryEventKey telemetryEventKey = (TelemetryEventKey) other;
        return Intrinsics.areEqual(this.id, telemetryEventKey.id) && Intrinsics.areEqual(this.conversationId, telemetryEventKey.conversationId) && Intrinsics.areEqual(this.transactionId, telemetryEventKey.transactionId) && this.actionName == telemetryEventKey.actionName;
    }

    @NotNull
    public final EventAction getActionName() {
        return this.actionName;
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.conversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transactionId;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.actionName.hashCode();
    }

    @NotNull
    public String toString() {
        return "TelemetryEventKey(id=" + this.id + ", conversationId=" + this.conversationId + ", transactionId=" + this.transactionId + ", actionName=" + this.actionName + ")";
    }
}
