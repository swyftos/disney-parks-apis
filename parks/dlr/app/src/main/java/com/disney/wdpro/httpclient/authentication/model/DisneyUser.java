package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.dash.dao.f0;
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

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\r\u0018\u0000 +2\u00020\u0001:\u0004\b$,\u001aB\u0015\b\u0002\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00060 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R(\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010#\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010*\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$a;", "builder", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$a;)V", "", f0.NAME_PROPERTY, "c", "(Ljava/lang/String;)Ljava/lang/String;", "value", "", "f", "(Ljava/lang/String;Ljava/lang/String;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "swid", "Ljava/lang/String;", "getSwid", "()Ljava/lang/String;", "email", "b", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "userData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", DisneyUser.VERSION, "I", "", "jwts", "Ljava/util/Map;", DisneyUser.USER_DATA, "a", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "d", "()Z", "isCurrentVersion", "Companion", "DisneyUserDataDeserializer", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    private c userData;
    private final int version;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$DisneyUserDataDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "context", "a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DisneyUserDataDeserializer implements JsonDeserializer<c> {
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c deserialize(@NotNull JsonElement json, @Nullable Type typeOfT, @NotNull JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                JsonObject asJsonObject = json.getAsJsonObject();
                if (asJsonObject == null || !asJsonObject.has(DisneyUser.USER_DATA_CLASS) || !asJsonObject.has(DisneyUser.USER_DATA) || !asJsonObject.has(DisneyUser.VERSION)) {
                    return null;
                }
                String asString = asJsonObject.get(DisneyUser.USER_DATA_CLASS).getAsString();
                return new c(context.deserialize(asJsonObject.get(DisneyUser.USER_DATA), Class.forName(asString)), asString, asJsonObject.get(DisneyUser.VERSION).getAsInt());
            } catch (ClassNotFoundException e) {
                throw new JsonParseException(e);
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$a;", "T", "", "<init>", "()V", "", "swid", "g", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$a;", "email", "c", DisneyUser.USER_DATA, "b", "(Ljava/lang/Object;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$a;", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "a", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setSwid$oauth_http_client_release", "(Ljava/lang/String;)V", "d", "setEmail$oauth_http_client_release", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "userData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "f", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "setUserData$oauth_http_client_release", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;)V", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDisneyUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUser.kt\ncom/disney/wdpro/httpclient/authentication/model/DisneyUser$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
    public static final class a<T> {

        @Nullable
        private String email;

        @Nullable
        private String swid;

        @Nullable
        private c userData;

        @NotNull
        public final DisneyUser a() {
            return new DisneyUser(this, null);
        }

        @NotNull
        public final a<T> b(@Nullable T data) {
            c cVar;
            if (data != null) {
                cVar = new c(data, data.getClass().getName(), 0, 4, null);
            } else {
                cVar = null;
            }
            this.userData = cVar;
            return this;
        }

        @NotNull
        public final a<T> c(@Nullable String email) {
            this.email = email;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final c getUserData() {
            return this.userData;
        }

        @NotNull
        public final a<T> g(@Nullable String swid) {
            this.swid = swid;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.httpclient.authentication.model.DisneyUser$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$b;", "", "<init>", "()V", "", "json", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "", "MODEL_VERSION", "I", "USER_DATA", "Ljava/lang/String;", "USER_DATA_CLASS", "VERSION", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final DisneyUser a(@Nullable String json) {
            if (json == null) {
                return null;
            }
            Gson gsonCreate = new GsonBuilder().registerTypeAdapter(c.class, new DisneyUserDataDeserializer()).create();
            return (DisneyUser) (gsonCreate == null ? gsonCreate.fromJson(json, DisneyUser.class) : GsonInstrumentation.fromJson(gsonCreate, json, DisneyUser.class));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0010B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0011\u0010\u0019\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser$c;", "", DisneyUser.USER_DATA, "", DisneyUser.USER_DATA_CLASS, "", DisneyUser.VERSION, "<init>", "(Ljava/lang/Object;Ljava/lang/String;I)V", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Ljava/lang/String;", "getDataClassName", "()Ljava/lang/String;", "I", "getVersion", "b", "()Z", "isCurrentVersion", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {
        private static final int MODEL_VERSION = 1;

        @Nullable
        private final Object data;

        @Nullable
        private final String dataClassName;
        private final int version;

        public c(@Nullable Object obj, @Nullable String str, int i) {
            this.data = obj;
            this.dataClassName = str;
            this.version = i;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getData() {
            return this.data;
        }

        public final boolean b() {
            return this.version == 1;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return this.version == cVar.version && Intrinsics.areEqual(this.data, cVar.data) && Intrinsics.areEqual(this.dataClassName, cVar.dataClassName);
        }

        public int hashCode() {
            return o.b(new Object[]{this.data, this.dataClassName, Integer.valueOf(this.version)});
        }

        public /* synthetic */ c(Object obj, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, str, (i2 & 4) != 0 ? 1 : i);
        }
    }

    public /* synthetic */ DisneyUser(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Nullable
    public final Object a() {
        c cVar = this.userData;
        if (cVar != null) {
            return cVar.getData();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        return this.jwts.get(name);
    }

    public final boolean d() {
        c cVar;
        return 1 == this.version && (cVar = this.userData) != null && cVar.b();
    }

    public final void e(@Nullable Object obj) {
        c cVar;
        if (obj != null) {
            cVar = new c(obj, obj.getClass().getName(), 0, 4, null);
        } else {
            cVar = null;
        }
        this.userData = cVar;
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

    public final void f(@Nullable String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.jwts.put(name, value);
    }

    public int hashCode() {
        return o.b(new Object[]{this.swid, this.email, this.jwts, this.userData, Integer.valueOf(this.version)});
    }

    private DisneyUser(a<?> aVar) {
        this.jwts = new LinkedHashMap();
        this.swid = aVar.getSwid();
        this.email = aVar.getEmail();
        this.userData = aVar.getUserData();
        this.version = 1;
    }
}
