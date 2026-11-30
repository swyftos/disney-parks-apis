package com.disney.id.android.core.user;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.user.User;
import com.disney.id.android.model.MobilePhoneNumber;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0000J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/disney/id/android/core/user/User;", C4Constants.LogDomain.DEFAULT, "root", "Lcom/google/gson/JsonObject;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/google/gson/JsonObject;Lcom/google/gson/Gson;)V", "oneIDGuest", "Lcom/disney/id/android/core/guest/Guest;", "getOneIDGuest", "()Lcom/disney/id/android/core/guest/Guest;", "oneIDGuest$delegate", "Lkotlin/Lazy;", User.MOBILE_PHONE_NUMBER_KEY, "Lcom/disney/id/android/model/MobilePhoneNumber;", "getMobilePhoneNumber", "()Lcom/disney/id/android/model/MobilePhoneNumber;", "mobilePhoneNumber$delegate", "hasIdentityNode", C4Constants.LogDomain.DEFAULT, "getHasIdentityNode", "()Z", "toJsonString", C4Constants.LogDomain.DEFAULT, "tokenlessCopy", "splicingToken", "token", "Lcom/disney/id/android/core/token/Token;", "settingGuest", IdentityBridge.GUEST, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 User.kt\ncom/disney/id/android/core/user/User\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class User {

    @NotNull
    private static final String IDENTITY_KEY = "identity";

    @NotNull
    private static final String MOBILE_PHONE_NUMBER_KEY = "mobilePhoneNumber";

    @NotNull
    public static final String ONE_ID_GUEST_KEY = "oneIDGuest";

    @NotNull
    private static final String TOKEN_KEY = "token";

    @NotNull
    private final Gson gson;

    /* JADX INFO: renamed from: mobilePhoneNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mobilePhoneNumber;

    /* JADX INFO: renamed from: oneIDGuest$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneIDGuest;

    @NotNull
    private final JsonObject root;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/user/User$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ONE_ID_GUEST_KEY", C4Constants.LogDomain.DEFAULT, "IDENTITY_KEY", "MOBILE_PHONE_NUMBER_KEY", "TOKEN_KEY", "fromJsonString", "Lcom/disney/id/android/core/user/User;", "json", "gson", "Lcom/google/gson/Gson;", "fromJsonObject", "root", "Lcom/google/gson/JsonObject;", "fromGuest", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    @SourceDebugExtension({"SMAP\nUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 User.kt\ncom/disney/id/android/core/user/User$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final User fromGuest(@Nullable Guest guest, @NotNull Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            JsonObject jsonObject = new JsonObject();
            if (guest != null) {
                jsonObject.add("oneIDGuest", gson.toJsonTree(guest));
            }
            return new User(jsonObject, gson, null);
        }

        @NotNull
        public final User fromJsonObject(@NotNull JsonObject root, @NotNull Gson gson) {
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(gson, "gson");
            return new User(root, gson, null);
        }

        @Nullable
        public final User fromJsonString(@Nullable String json, @NotNull Gson gson) {
            JsonObject jsonObject;
            Object obj;
            Intrinsics.checkNotNullParameter(gson, "gson");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (json != null) {
                Companion companion = User.INSTANCE;
                try {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl((JsonObject) (gson == null ? gson.fromJson(json, JsonObject.class) : GsonInstrumentation.fromJson(gson, json, JsonObject.class)));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                jsonObject = (JsonObject) obj;
            } else {
                jsonObject = null;
            }
            if (jsonObject != null) {
                return new User(jsonObject, gson, defaultConstructorMarker);
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ User(JsonObject jsonObject, Gson gson, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonObject, gson);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobilePhoneNumber mobilePhoneNumber_delegate$lambda$3(User user) {
        JsonObject asJsonObjectOrNull;
        JsonObject asJsonObjectOrNull2 = UserKt.getAsJsonObjectOrNull(user.root, "identity");
        if (asJsonObjectOrNull2 == null || (asJsonObjectOrNull = UserKt.getAsJsonObjectOrNull(asJsonObjectOrNull2, MOBILE_PHONE_NUMBER_KEY)) == null) {
            return null;
        }
        Gson gson = user.gson;
        return (MobilePhoneNumber) (gson == null ? gson.fromJson(asJsonObjectOrNull, MobilePhoneNumber.class) : GsonInstrumentation.fromJson(gson, asJsonObjectOrNull, MobilePhoneNumber.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Guest oneIDGuest_delegate$lambda$1(User user) {
        JsonObject asJsonObjectOrNull = UserKt.getAsJsonObjectOrNull(user.root, "oneIDGuest");
        if (asJsonObjectOrNull == null) {
            return null;
        }
        Gson gson = user.gson;
        return (Guest) (gson == null ? gson.fromJson(asJsonObjectOrNull, Guest.class) : GsonInstrumentation.fromJson(gson, asJsonObjectOrNull, Guest.class));
    }

    public final boolean getHasIdentityNode() {
        return UserKt.getAsJsonObjectOrNull(this.root, "identity") != null;
    }

    @Nullable
    public final MobilePhoneNumber getMobilePhoneNumber() {
        return (MobilePhoneNumber) this.mobilePhoneNumber.getValue();
    }

    @Nullable
    public final Guest getOneIDGuest() {
        return (Guest) this.oneIDGuest.getValue();
    }

    @NotNull
    public final User settingGuest(@Nullable Guest guest) {
        JsonObject jsonObjectDeepCopy = this.root.deepCopy();
        if (guest != null) {
            jsonObjectDeepCopy.add("oneIDGuest", this.gson.toJsonTree(guest));
        } else {
            jsonObjectDeepCopy.remove("oneIDGuest");
        }
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        return new User(jsonObjectDeepCopy, this.gson);
    }

    @NotNull
    public final User splicingToken(@Nullable Token token) {
        JsonObject jsonObjectDeepCopy = this.root.deepCopy();
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        JsonObject asJsonObjectOrNull = UserKt.getAsJsonObjectOrNull(jsonObjectDeepCopy, "oneIDGuest");
        if (asJsonObjectOrNull == null) {
            asJsonObjectOrNull = new JsonObject();
            jsonObjectDeepCopy.add("oneIDGuest", asJsonObjectOrNull);
        }
        if (token != null) {
            asJsonObjectOrNull.add("token", this.gson.toJsonTree(token));
        } else {
            asJsonObjectOrNull.remove("token");
        }
        return new User(jsonObjectDeepCopy, this.gson);
    }

    @NotNull
    public final String toJsonString() {
        Gson gson = this.gson;
        JsonObject jsonObject = this.root;
        String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final User tokenlessCopy() {
        JsonObject jsonObjectDeepCopy = this.root.deepCopy();
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        JsonObject asJsonObjectOrNull = UserKt.getAsJsonObjectOrNull(jsonObjectDeepCopy, "oneIDGuest");
        if (asJsonObjectOrNull != null) {
            asJsonObjectOrNull.remove("token");
        }
        return new User(jsonObjectDeepCopy, this.gson);
    }

    private User(JsonObject jsonObject, Gson gson) {
        this.root = jsonObject;
        this.gson = gson;
        this.oneIDGuest = LazyKt.lazy(new Function0() { // from class: sk.a
            public final Object invoke() {
                return User.oneIDGuest_delegate$lambda$1(this.a);
            }
        });
        this.mobilePhoneNumber = LazyKt.lazy(new Function0() { // from class: sk.b
            public final Object invoke() {
                return User.mobilePhoneNumber_delegate$lambda$3(this.a);
            }
        });
    }
}
