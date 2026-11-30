package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.google.common.base.o;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 )2\u00020\u0001:\u0004&'()B\u0015\b\u0002\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0012\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0017J\b\u0010 \u001a\u00020\u000fH\u0016J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00070\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010$\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "", "builder", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$Builder;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$Builder;)V", "swid", "", "getSwid", "()Ljava/lang/String;", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "getEmail", "userData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserData;", DisneyUser.VERSION, "", "jwts", "", "getJwts", "", "getJwt", "name", "setJwt", "", "value", "clearJwt", "clearAllJwt", DisneyUser.USER_DATA, "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "hashCode", "equals", "", "other", "isCurrentVersion", "()Z", "DisneyUserData", "Builder", "DisneyUserDataDeserializer", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUser.kt\ncom/disney/wdpro/httpclient/authentication/model/DisneyUser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class DisneyUser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int MODEL_VERSION = 1;

    @NotNull
    private static final String USER_DATA = "data";

    @NotNull
    private static final String USER_DATA_CLASS = "dataClassName";

    @NotNull
    private static final String VERSION = "version";

    @Nullable
    private final String email;

    @NotNull
    private Map<String, String> jwts;

    @Nullable
    private final String swid;

    @Nullable
    private DisneyUserData userData;
    private final int version;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$Builder;", "T", "", "<init>", "()V", "swid", "", "getSwid$oauth_http_client_release", "()Ljava/lang/String;", "setSwid$oauth_http_client_release", "(Ljava/lang/String;)V", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "getEmail$oauth_http_client_release", "setEmail$oauth_http_client_release", "userData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserData;", "getUserData$oauth_http_client_release", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserData;", "setUserData$oauth_http_client_release", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserData;)V", DisneyUser.USER_DATA, "(Ljava/lang/Object;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$Builder;", "build", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDisneyUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUser.kt\ncom/disney/wdpro/httpclient/authentication/model/DisneyUser$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
    public static final class Builder<T> {

        @Nullable
        private String email;

        @Nullable
        private String swid;

        @Nullable
        private DisneyUserData userData;

        @NotNull
        public final DisneyUser build() {
            return new DisneyUser(this, null);
        }

        @NotNull
        public final Builder<T> data(@Nullable T data) {
            DisneyUserData disneyUserData;
            if (data != null) {
                disneyUserData = new DisneyUserData(data, data.getClass().getName(), 0, 4, null);
            } else {
                disneyUserData = null;
            }
            this.userData = disneyUserData;
            return this;
        }

        @NotNull
        public final Builder<T> email(@Nullable String email) {
            this.email = email;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: getEmail$oauth_http_client_release, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        /* JADX INFO: renamed from: getSwid$oauth_http_client_release, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        /* JADX INFO: renamed from: getUserData$oauth_http_client_release, reason: from getter */
        public final DisneyUserData getUserData() {
            return this.userData;
        }

        public final void setEmail$oauth_http_client_release(@Nullable String str) {
            this.email = str;
        }

        public final void setSwid$oauth_http_client_release(@Nullable String str) {
            this.swid = str;
        }

        public final void setUserData$oauth_http_client_release(@Nullable DisneyUserData disneyUserData) {
            this.userData = disneyUserData;
        }

        @NotNull
        public final Builder<T> swid(@Nullable String swid) {
            this.swid = swid;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$Companion;", "", "<init>", "()V", "MODEL_VERSION", "", "USER_DATA", "", "USER_DATA_CLASS", "VERSION", "fromJson", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "json", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final DisneyUser fromJson(@Nullable String json) {
            if (json == null) {
                return null;
            }
            Gson gsonCreate = new GsonBuilder().registerTypeAdapter(DisneyUserData.class, new DisneyUserDataDeserializer()).create();
            return (DisneyUser) (gsonCreate == null ? gsonCreate.fromJson(json, DisneyUser.class) : GsonInstrumentation.fromJson(gsonCreate, json, DisneyUser.class));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0013\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserData;", "", DisneyUser.USER_DATA, DisneyUser.USER_DATA_CLASS, "", DisneyUser.VERSION, "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;I)V", "getData", "()Ljava/lang/Object;", "getDataClassName", "()Ljava/lang/String;", "getVersion", "()I", "isCurrentVersion", "", "()Z", "hashCode", "equals", "other", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisneyUserData {
        private static final int MODEL_VERSION = 1;

        @Nullable
        private final Object data;

        @Nullable
        private final String dataClassName;
        private final int version;

        public DisneyUserData(@Nullable Object obj, @Nullable String str, int i) {
            this.data = obj;
            this.dataClassName = str;
            this.version = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisneyUserData)) {
                return false;
            }
            DisneyUserData disneyUserData = (DisneyUserData) other;
            return this.version == disneyUserData.version && Intrinsics.areEqual(this.data, disneyUserData.data) && Intrinsics.areEqual(this.dataClassName, disneyUserData.dataClassName);
        }

        @Nullable
        public final Object getData() {
            return this.data;
        }

        @Nullable
        public final String getDataClassName() {
            return this.dataClassName;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            return o.b(new Object[]{this.data, this.dataClassName, Integer.valueOf(this.version)});
        }

        public final boolean isCurrentVersion() {
            return this.version == 1;
        }

        public /* synthetic */ DisneyUserData(Object obj, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, str, (i2 & 4) != 0 ? 1 : i);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserDataDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserData;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DisneyUserDataDeserializer implements JsonDeserializer<DisneyUserData> {
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        @Nullable
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public DisneyUserData m461deserialize(@NotNull JsonElement json, @Nullable Type typeOfT, @NotNull JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                JsonObject asJsonObject = json.getAsJsonObject();
                if (asJsonObject == null || !asJsonObject.has(DisneyUser.USER_DATA_CLASS) || !asJsonObject.has(DisneyUser.USER_DATA) || !asJsonObject.has(DisneyUser.VERSION)) {
                    return null;
                }
                String asString = asJsonObject.get(DisneyUser.USER_DATA_CLASS).getAsString();
                return new DisneyUserData(context.deserialize(asJsonObject.get(DisneyUser.USER_DATA), Class.forName(asString)), asString, asJsonObject.get(DisneyUser.VERSION).getAsInt());
            } catch (ClassNotFoundException e) {
                throw new JsonParseException(e);
            }
        }
    }

    public /* synthetic */ DisneyUser(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final void clearAllJwt() {
        this.jwts.clear();
    }

    public final void clearJwt(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.jwts.containsKey(name)) {
            this.jwts.remove(name);
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyUser)) {
            return false;
        }
        DisneyUser disneyUser = (DisneyUser) other;
        return this.version == disneyUser.version && Intrinsics.areEqual(this.swid, disneyUser.swid) && Intrinsics.areEqual(this.email, disneyUser.email) && Intrinsics.areEqual(this.jwts, disneyUser.jwts) && Intrinsics.areEqual(this.userData, disneyUser.userData);
    }

    @Nullable
    public final Object getData() {
        DisneyUserData disneyUserData = this.userData;
        if (disneyUserData != null) {
            return disneyUserData.getData();
        }
        return null;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getJwt(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.jwts.get(name);
    }

    @Nullable
    public final Map<String, String> getJwts() {
        return this.jwts;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return o.b(new Object[]{this.swid, this.email, this.jwts, this.userData, Integer.valueOf(this.version)});
    }

    public final boolean isCurrentVersion() {
        DisneyUserData disneyUserData;
        return 1 == this.version && (disneyUserData = this.userData) != null && disneyUserData.isCurrentVersion();
    }

    public final void setData(@Nullable Object obj) {
        DisneyUserData disneyUserData;
        if (obj != null) {
            disneyUserData = new DisneyUserData(obj, obj.getClass().getName(), 0, 4, null);
        } else {
            disneyUserData = null;
        }
        this.userData = disneyUserData;
    }

    public final void setJwt(@Nullable String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.jwts.put(name, value);
    }

    private DisneyUser(Builder<?> builder) {
        this.jwts = new LinkedHashMap();
        this.swid = builder.getSwid();
        this.email = builder.getEmail();
        this.userData = builder.getUserData();
        this.version = 1;
    }
}
