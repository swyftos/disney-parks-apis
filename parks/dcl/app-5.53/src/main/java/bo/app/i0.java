package bo.app;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.models.IPutIntoJson;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class i0 implements IPutIntoJson, h2 {
    public static final b o = new b(null);
    private final BrazeConfigurationProvider b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final Boolean j;
    private final Boolean k;
    private final String l;
    private final Boolean m;
    private boolean n;

    public static final class a {
        private final BrazeConfigurationProvider a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private Boolean i;
        private Boolean j;
        private String k;
        private Boolean l;

        public a(BrazeConfigurationProvider brazeConfigurationProvider) {
            Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
            this.a = brazeConfigurationProvider;
        }

        public final a a(String str) {
            this.b = str;
            return this;
        }

        public final a b(String str) {
            if (str != null && !StringsKt.isBlank(str)) {
                this.d = str;
            }
            return this;
        }

        public final a c(String str) {
            this.c = str;
            return this;
        }

        public final a d(String str) {
            this.k = str;
            return this;
        }

        public final a e(String str) {
            this.f = str;
            return this;
        }

        public final a f(String str) {
            this.e = str;
            return this;
        }

        public final a g(String str) {
            this.h = str;
            return this;
        }

        public final a h(String str) {
            this.g = str;
            return this;
        }

        public final a a(Boolean bool) {
            this.l = bool;
            return this;
        }

        public final a b(Boolean bool) {
            this.j = bool;
            return this;
        }

        public final a c(Boolean bool) {
            this.i = bool;
            return this;
        }

        public final i0 a() {
            return new i0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }
    }

    public static final class b {

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[DeviceKey.values().length];
                try {
                    iArr[DeviceKey.TIMEZONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DeviceKey.CARRIER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DeviceKey.ANDROID_VERSION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DeviceKey.RESOLUTION.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DeviceKey.LOCALE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DeviceKey.BRAND.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DeviceKey.MODEL.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[DeviceKey.NOTIFICATIONS_ENABLED.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[DeviceKey.IS_BACKGROUND_RESTRICTED.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[DeviceKey.GOOGLE_ADVERTISING_ID.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[DeviceKey.AD_TRACKING_ENABLED.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                a = iArr;
            }
        }

        /* JADX INFO: renamed from: bo.app.i0$b$b, reason: collision with other inner class name */
        static final class C0019b extends Lambda implements Function0 {
            final /* synthetic */ DeviceKey b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0019b(DeviceKey deviceKey) {
                super(0);
                this.b = deviceKey;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Not adding device key <" + this.b + "> to export due to allowlist restrictions.";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i0 a(BrazeConfigurationProvider brazeConfigurationProvider, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
            a aVar = new a(brazeConfigurationProvider);
            for (DeviceKey deviceKey : DeviceKey.values()) {
                String key = deviceKey.getKey();
                switch (a.a[deviceKey.ordinal()]) {
                    case 1:
                        aVar.h(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 2:
                        aVar.c(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 3:
                        aVar.a(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                        aVar.g(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 5:
                        aVar.e(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 6:
                        aVar.b(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 7:
                        aVar.f(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 8:
                        if (jSONObject.has(key)) {
                            aVar.c(Boolean.valueOf(jSONObject.optBoolean(key, true)));
                        }
                        break;
                    case 9:
                        if (jSONObject.has(key)) {
                            aVar.b(Boolean.valueOf(jSONObject.optBoolean(key, false)));
                        }
                        break;
                    case 10:
                        aVar.d(JsonUtils.getOptionalString(jSONObject, key));
                        break;
                    case 11:
                        if (jSONObject.has(key)) {
                            aVar.a(Boolean.valueOf(jSONObject.optBoolean(key)));
                        }
                        break;
                }
            }
            return aVar.a();
        }

        private b() {
        }

        public final void a(BrazeConfigurationProvider brazeConfigurationProvider, JSONObject jSONObject, DeviceKey deviceKey, Object obj) throws JSONException {
            Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter(jSONObject, "deviceExport");
            Intrinsics.checkNotNullParameter(deviceKey, "exportKey");
            if (brazeConfigurationProvider.isDeviceObjectAllowlistEnabled() && !brazeConfigurationProvider.getDeviceObjectAllowlist().contains(deviceKey)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new C0019b(deviceKey), 2, (Object) null);
            } else {
                jSONObject.putOpt(deviceKey.getKey(), obj);
            }
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Caught exception creating device Json.";
        }
    }

    public i0(BrazeConfigurationProvider brazeConfigurationProvider, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, String str8, Boolean bool3) {
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        this.b = brazeConfigurationProvider;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = bool;
        this.k = bool2;
        this.l = str8;
        this.m = bool3;
    }

    public final void a(boolean z) {
        this.n = z;
    }

    @Override // bo.app.h2
    public boolean isEmpty() {
        return forJsonPut().length() == 0;
    }

    public final boolean u() {
        return forJsonPut().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey());
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        try {
            b bVar = o;
            bVar.a(this.b, jSONObject, DeviceKey.ANDROID_VERSION, this.c);
            bVar.a(this.b, jSONObject, DeviceKey.CARRIER, this.d);
            bVar.a(this.b, jSONObject, DeviceKey.BRAND, this.e);
            bVar.a(this.b, jSONObject, DeviceKey.MODEL, this.f);
            bVar.a(this.b, jSONObject, DeviceKey.RESOLUTION, this.i);
            bVar.a(this.b, jSONObject, DeviceKey.LOCALE, this.g);
            bVar.a(this.b, jSONObject, DeviceKey.NOTIFICATIONS_ENABLED, this.j);
            bVar.a(this.b, jSONObject, DeviceKey.IS_BACKGROUND_RESTRICTED, this.k);
            String str = this.l;
            if (str != null && !StringsKt.isBlank(str)) {
                bVar.a(this.b, jSONObject, DeviceKey.GOOGLE_ADVERTISING_ID, this.l);
            }
            Boolean bool = this.m;
            if (bool != null) {
                bVar.a(this.b, jSONObject, DeviceKey.AD_TRACKING_ENABLED, bool);
            }
            String str2 = this.h;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                bVar.a(this.b, jSONObject, DeviceKey.TIMEZONE, this.h);
            }
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, c.b);
            return jSONObject;
        }
    }

    public final boolean w() {
        return this.n;
    }
}
