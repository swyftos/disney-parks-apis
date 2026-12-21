package com.braze.models.outgoing;

import Ka.a;
import Ua.s;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import com.braze.support.BrazeLogger;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements IPutIntoJson, m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f24288n = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BrazeConfigurationProvider f24289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f24296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f24297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f24298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f24299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f24300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f24301m;

    public h(BrazeConfigurationProvider configurationProvider, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Boolean bool3) {
        C4448t.f(configurationProvider, "configurationProvider");
        this.f24289a = configurationProvider;
        this.f24290b = str;
        this.f24291c = str2;
        this.f24292d = str3;
        this.f24293e = str4;
        this.f24294f = str5;
        this.f24295g = str6;
        this.f24296h = bool;
        this.f24297i = bool2;
        this.f24298j = str7;
        this.f24299k = bool3;
        this.f24301m = true;
    }

    public static final String c() {
        return "Caught exception creating device Json.";
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return getKey().length() == 0;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getKey() {
        JSONObject jSONObject = new JSONObject();
        try {
            g gVar = f24288n;
            gVar.a(this.f24289a, jSONObject, DeviceKey.ANDROID_VERSION, this.f24290b);
            gVar.a(this.f24289a, jSONObject, DeviceKey.CARRIER, this.f24291c);
            gVar.a(this.f24289a, jSONObject, DeviceKey.BRAND, this.f24292d);
            gVar.a(this.f24289a, jSONObject, DeviceKey.MODEL, this.f24293e);
            gVar.a(this.f24289a, jSONObject, DeviceKey.LOCALE, this.f24294f);
            if (this.f24301m) {
                gVar.a(this.f24289a, jSONObject, DeviceKey.NOTIFICATIONS_ENABLED, this.f24296h);
            }
            gVar.a(this.f24289a, jSONObject, DeviceKey.IS_BACKGROUND_RESTRICTED, this.f24297i);
            gVar.a(this.f24289a, jSONObject, DeviceKey.GOOGLE_ADVERTISING_ID, this.f24298j);
            Boolean bool = this.f24299k;
            if (bool != null) {
                gVar.a(this.f24289a, jSONObject, DeviceKey.AD_TRACKING_ENABLED, bool);
            }
            String str = this.f24295g;
            if (str != null && !s.i0(str)) {
                gVar.a(this.f24289a, jSONObject, DeviceKey.TIMEZONE, this.f24295g);
                return jSONObject;
            }
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new a() { // from class: Q2.i
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.outgoing.h.c();
                }
            }, 4, (Object) null);
        }
        return jSONObject;
    }
}
