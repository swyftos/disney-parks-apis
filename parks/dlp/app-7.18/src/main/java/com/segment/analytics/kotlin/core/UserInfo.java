package com.segment.analytics.kotlin.core;

import com.tagcommander.lib.p000serverside.ETCPaymentMethod;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sovran.kotlin.Action;
import sovran.kotlin.State;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0006\u001d\u001e\u001f !\"B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006#"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo;", "Lsovran/kotlin/State;", "anonymousId", "", "userId", "traits", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getAnonymousId", "()Ljava/lang/String;", "setAnonymousId", "(Ljava/lang/String;)V", "getTraits", "()Lkotlinx/serialization/json/JsonObject;", "setTraits", "(Lkotlinx/serialization/json/JsonObject;)V", "getUserId", "setUserId", "component1", "component2", "component3", "copy", "equals", "", ETCPaymentMethod.OTHER, "", "hashCode", "", "toString", "Companion", "ResetAction", "SetAnonymousIdAction", "SetTraitsAction", "SetUserIdAction", "SetUserIdAndTraitsAction", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UserInfo implements State {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private String anonymousId;
    private JsonObject traits;
    private String userId;

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userInfo.anonymousId;
        }
        if ((i & 2) != 0) {
            str2 = userInfo.userId;
        }
        if ((i & 4) != 0) {
            jsonObject = userInfo.traits;
        }
        return userInfo.copy(str, str2, jsonObject);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getTraits() {
        return this.traits;
    }

    @NotNull
    public final UserInfo copy(@NotNull String anonymousId, @Nullable String userId, @Nullable JsonObject traits) {
        Intrinsics.checkNotNullParameter(anonymousId, "anonymousId");
        return new UserInfo(anonymousId, userId, traits);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.areEqual(this.anonymousId, userInfo.anonymousId) && Intrinsics.areEqual(this.userId, userInfo.userId) && Intrinsics.areEqual(this.traits, userInfo.traits);
    }

    public int hashCode() {
        int iHashCode = this.anonymousId.hashCode() * 31;
        String str = this.userId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonObject jsonObject = this.traits;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInfo(anonymousId=" + this.anonymousId + ", userId=" + this.userId + ", traits=" + this.traits + ')';
    }

    public UserInfo(@NotNull String str, @Nullable String str2, @Nullable JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "anonymousId");
        this.anonymousId = str;
        this.userId = str2;
        this.traits = jsonObject;
    }

    @NotNull
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final void setAnonymousId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anonymousId = str;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(@Nullable String str) {
        this.userId = str;
    }

    @Nullable
    public final JsonObject getTraits() {
        return this.traits;
    }

    public final void setTraits(@Nullable JsonObject jsonObject) {
        this.traits = jsonObject;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo$Companion;", "", "()V", "defaultState", "Lcom/segment/analytics/kotlin/core/UserInfo;", "storage", "Lcom/segment/analytics/kotlin/core/Storage;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 State.kt\ncom/segment/analytics/kotlin/core/UserInfo$Companion\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,173:1\n96#2:174\n*S KotlinDebug\n*F\n+ 1 State.kt\ncom/segment/analytics/kotlin/core/UserInfo$Companion\n*L\n133#1:174\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final UserInfo defaultState(@NotNull Storage storage) {
            Intrinsics.checkNotNullParameter(storage, "storage");
            String str = storage.read(Storage.Constants.UserId);
            Json.Default r0 = Json.Default;
            String str2 = storage.read(Storage.Constants.Traits);
            if (str2 == null) {
                str2 = "{}";
            }
            r0.getSerializersModule();
            JsonObject jsonObject = (JsonObject) r0.decodeFromString(BuiltinSerializersKt.getNullable(JsonObject.Companion.serializer()), str2);
            String string = storage.read(Storage.Constants.AnonymousId);
            if (string == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            }
            return new UserInfo(string, str, jsonObject);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo$ResetAction;", "Lsovran/kotlin/Action;", "Lcom/segment/analytics/kotlin/core/UserInfo;", "anonymousId", "", "(Ljava/lang/String;)V", "getAnonymousId", "()Ljava/lang/String;", "setAnonymousId", "reduce", "state", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ResetAction implements Action<UserInfo> {
        private String anonymousId;

        /* JADX WARN: Illegal instructions before constructor call */
        public ResetAction() {
            String str = null;
            this(str, 1, str);
        }

        public ResetAction(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "anonymousId");
            this.anonymousId = str;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ResetAction(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            this(str);
        }

        @NotNull
        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public final void setAnonymousId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.anonymousId = str;
        }

        @NotNull
        public UserInfo reduce(@NotNull UserInfo state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new UserInfo(this.anonymousId, null, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo$SetUserIdAction;", "Lsovran/kotlin/Action;", "Lcom/segment/analytics/kotlin/core/UserInfo;", "userId", "", "(Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "setUserId", "reduce", "state", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SetUserIdAction implements Action<UserInfo> {
        private String userId;

        public SetUserIdAction(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "userId");
            this.userId = str;
        }

        @NotNull
        public final String getUserId() {
            return this.userId;
        }

        public final void setUserId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.userId = str;
        }

        @NotNull
        public UserInfo reduce(@NotNull UserInfo state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new UserInfo(state.getAnonymousId(), this.userId, state.getTraits());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo$SetAnonymousIdAction;", "Lsovran/kotlin/Action;", "Lcom/segment/analytics/kotlin/core/UserInfo;", "anonymousId", "", "(Ljava/lang/String;)V", "getAnonymousId", "()Ljava/lang/String;", "setAnonymousId", "reduce", "state", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SetAnonymousIdAction implements Action<UserInfo> {
        private String anonymousId;

        public SetAnonymousIdAction(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "anonymousId");
            this.anonymousId = str;
        }

        @NotNull
        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public final void setAnonymousId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.anonymousId = str;
        }

        @NotNull
        public UserInfo reduce(@NotNull UserInfo state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new UserInfo(this.anonymousId, state.getUserId(), state.getTraits());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo$SetTraitsAction;", "Lsovran/kotlin/Action;", "Lcom/segment/analytics/kotlin/core/UserInfo;", "traits", "Lkotlinx/serialization/json/JsonObject;", "(Lkotlinx/serialization/json/JsonObject;)V", "getTraits", "()Lkotlinx/serialization/json/JsonObject;", "setTraits", "reduce", "state", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SetTraitsAction implements Action<UserInfo> {
        private JsonObject traits;

        public SetTraitsAction(@NotNull JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "traits");
            this.traits = jsonObject;
        }

        @NotNull
        public final JsonObject getTraits() {
            return this.traits;
        }

        public final void setTraits(@NotNull JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
            this.traits = jsonObject;
        }

        @NotNull
        public UserInfo reduce(@NotNull UserInfo state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new UserInfo(state.getAnonymousId(), state.getUserId(), this.traits);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/segment/analytics/kotlin/core/UserInfo$SetUserIdAndTraitsAction;", "Lsovran/kotlin/Action;", "Lcom/segment/analytics/kotlin/core/UserInfo;", "userId", "", "traits", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getTraits", "()Lkotlinx/serialization/json/JsonObject;", "setTraits", "(Lkotlinx/serialization/json/JsonObject;)V", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "reduce", "state", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SetUserIdAndTraitsAction implements Action<UserInfo> {
        private JsonObject traits;
        private String userId;

        public SetUserIdAndTraitsAction(@NotNull String str, @NotNull JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(str, "userId");
            Intrinsics.checkNotNullParameter(jsonObject, "traits");
            this.userId = str;
            this.traits = jsonObject;
        }

        @NotNull
        public final JsonObject getTraits() {
            return this.traits;
        }

        @NotNull
        public final String getUserId() {
            return this.userId;
        }

        public final void setTraits(@NotNull JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
            this.traits = jsonObject;
        }

        public final void setUserId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.userId = str;
        }

        @NotNull
        public UserInfo reduce(@NotNull UserInfo state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new UserInfo(state.getAnonymousId(), this.userId, this.traits);
        }
    }
}
