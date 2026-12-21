package com.disney.wdpro.httpclient.authentication.model;

import android.text.TextUtils;
import com.google.common.base.Objects;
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
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Instrumented
public class DisneyUser {
    private static final int MODEL_VERSION = 1;
    private static final String USER_DATA = "data";
    private static final String USER_DATA_CLASS = "dataClassName";
    private static final String VERSION = "version";
    private final String email;
    private HashMap<String, String> jwt;
    private final String swid;
    private DisneyUserData userData;
    private final int version;

    private DisneyUser(Builder builder) {
        this.swid = builder.swid;
        this.email = builder.email;
        this.userData = builder.userData;
        this.version = 1;
        this.jwt = new HashMap<>();
    }

    public String getSwid() {
        return this.swid;
    }

    public String getEmail() {
        return this.email;
    }

    public HashMap<String, String> getJwt() {
        return this.jwt;
    }

    public String getJwt(String str) {
        HashMap<String, String> map = this.jwt;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void setJwt(String str, String str2) {
        if (this.jwt == null) {
            this.jwt = new HashMap<>();
        }
        this.jwt.put(str, str2);
    }

    public void clearJwt(String str) {
        HashMap<String, String> map = this.jwt;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.jwt.remove(str);
    }

    public void clearAllJwt() {
        HashMap<String, String> map = this.jwt;
        if (map == null) {
            this.jwt = new HashMap<>();
        } else {
            map.clear();
        }
    }

    public Object getData() {
        DisneyUserData disneyUserData = this.userData;
        if (disneyUserData != null) {
            return disneyUserData.data;
        }
        return null;
    }

    public void setData(Object obj) {
        if (obj != null) {
            this.userData = new DisneyUserData(obj, obj.getClass().getName());
        } else {
            this.userData = null;
        }
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.swid, this.email, this.jwt, this.userData, Integer.valueOf(this.version)});
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DisneyUser disneyUser = (DisneyUser) obj;
            if (this.version == disneyUser.version && java.util.Objects.equals(this.swid, disneyUser.swid) && java.util.Objects.equals(this.email, disneyUser.email) && java.util.Objects.equals(this.jwt, disneyUser.getJwt()) && java.util.Objects.equals(this.userData, disneyUser.userData)) {
                return true;
            }
        }
        return false;
    }

    public boolean isCurrentVersion() {
        DisneyUserData disneyUserData = this.userData;
        return 1 == this.version && (disneyUserData == null || disneyUserData.isCurrentVersion());
    }

    public static DisneyUser fromJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(DisneyUserData.class, new DisneyUserDataDeserializer());
        Gson gsonCreate = gsonBuilder.create();
        return (DisneyUser) (gsonCreate == null ? gsonCreate.fromJson(str, DisneyUser.class) : GsonInstrumentation.fromJson(gsonCreate, str, DisneyUser.class));
    }

    private static class DisneyUserData {
        private static final int MODEL_VERSION = 1;
        private final Object data;
        private final String dataClassName;
        private final int version;

        private DisneyUserData(Object obj, String str) {
            this.data = obj;
            this.dataClassName = str;
            this.version = 1;
        }

        private DisneyUserData(Object obj, String str, int i) {
            this.data = obj;
            this.dataClassName = str;
            this.version = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isCurrentVersion() {
            return 1 == this.version;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{this.data, this.dataClassName, Integer.valueOf(this.version)});
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                DisneyUserData disneyUserData = (DisneyUserData) obj;
                if (this.version == disneyUserData.version && java.util.Objects.equals(this.data, disneyUserData.data) && java.util.Objects.equals(this.dataClassName, disneyUserData.dataClassName)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class Builder<T> {
        private String email;
        private String swid;
        private DisneyUserData userData;

        public Builder<T> swid(String str) {
            this.swid = str;
            return this;
        }

        public Builder<T> email(String str) {
            this.email = str;
            return this;
        }

        public Builder<T> data(T t) {
            if (t != null) {
                this.userData = new DisneyUserData(t, t.getClass().getName());
            }
            return this;
        }

        public DisneyUser build() {
            return new DisneyUser(this);
        }
    }

    private static class DisneyUserDataDeserializer implements JsonDeserializer<DisneyUserData> {
        private DisneyUserDataDeserializer() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public DisneyUserData m9755deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            try {
                if (!asJsonObject.has(DisneyUser.USER_DATA_CLASS) || !asJsonObject.has(DisneyUser.USER_DATA)) {
                    return null;
                }
                String asString = asJsonObject.get(DisneyUser.USER_DATA_CLASS).getAsString();
                return new DisneyUserData(jsonDeserializationContext.deserialize(asJsonObject.get(DisneyUser.USER_DATA), Class.forName(asString)), asString, asJsonObject.get(DisneyUser.VERSION).getAsInt());
            } catch (ClassNotFoundException e) {
                throw new JsonParseException(e);
            }
        }
    }
}
