package com.launchdarkly.sdk;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@JsonAdapter(UserAttributeTypeAdapter.class)
@Deprecated
public final class UserAttribute implements com.launchdarkly.sdk.json.c {
    public static final UserAttribute c;
    public static final UserAttribute d;
    public static final UserAttribute e;
    public static final UserAttribute f;
    public static final UserAttribute g;
    public static final UserAttribute h;
    public static final UserAttribute i;
    public static final UserAttribute j;
    public static final UserAttribute k;
    static final Map<String, UserAttribute> l;
    static final UserAttribute[] m;
    private final String a;
    final com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> b;

    @Deprecated
    static final class UserAttributeTypeAdapter extends TypeAdapter<UserAttribute> {
        UserAttributeTypeAdapter() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserAttribute read(JsonReader jsonReader) throws IOException {
            if (a.a[jsonReader.peek().ordinal()] == 1) {
                return UserAttribute.a(jsonReader.nextString());
            }
            throw new IllegalStateException("expected string for UserAttribute");
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, UserAttribute userAttribute) throws IOException {
            jsonWriter.value(userAttribute.b());
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    static class b implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        b() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.a;
        }
    }

    static class c implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        c() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.b;
        }
    }

    static class d implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        d() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.c;
        }
    }

    static class e implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        e() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.d;
        }
    }

    static class f implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        f() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.e;
        }
    }

    static class g implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        g() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.f;
        }
    }

    static class h implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        h() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.g;
        }
    }

    static class i implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        i() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return hVar.i;
        }
    }

    static class j implements com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> {
        j() {
        }

        @Override // com.launchdarkly.sdk.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LDValue apply(com.launchdarkly.sdk.h hVar) {
            return LDValue.u(hVar.h);
        }
    }

    static {
        UserAttribute userAttribute = new UserAttribute("key", new b());
        c = userAttribute;
        UserAttribute userAttribute2 = new UserAttribute("ip", new c());
        d = userAttribute2;
        UserAttribute userAttribute3 = new UserAttribute(OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, new d());
        e = userAttribute3;
        UserAttribute userAttribute4 = new UserAttribute("name", new e());
        f = userAttribute4;
        UserAttribute userAttribute5 = new UserAttribute("avatar", new f());
        g = userAttribute5;
        UserAttribute userAttribute6 = new UserAttribute("firstName", new g());
        h = userAttribute6;
        UserAttribute userAttribute7 = new UserAttribute("lastName", new h());
        i = userAttribute7;
        UserAttribute userAttribute8 = new UserAttribute("country", new i());
        j = userAttribute8;
        UserAttribute userAttribute9 = new UserAttribute("anonymous", new j());
        k = userAttribute9;
        l = new HashMap();
        UserAttribute[] userAttributeArr = {userAttribute, userAttribute2, userAttribute3, userAttribute4, userAttribute5, userAttribute6, userAttribute7, userAttribute8, userAttribute9};
        for (int i2 = 0; i2 < 9; i2++) {
            UserAttribute userAttribute10 = userAttributeArr[i2];
            l.put(userAttribute10.b(), userAttribute10);
        }
        m = new UserAttribute[]{d, e, f, g, h, i, j};
    }

    private UserAttribute(String str, com.launchdarkly.sdk.f<com.launchdarkly.sdk.h, LDValue> fVar) {
        this.a = str;
        this.b = fVar;
    }

    public static UserAttribute a(String str) {
        UserAttribute userAttribute = l.get(str);
        return userAttribute != null ? userAttribute : new UserAttribute(str, null);
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.b != null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof UserAttribute) {
            UserAttribute userAttribute = (UserAttribute) obj;
            if (!c() && !userAttribute.c()) {
                return this.a.equals(userAttribute.a);
            }
            if (this == userAttribute) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return c() ? super.hashCode() : this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
