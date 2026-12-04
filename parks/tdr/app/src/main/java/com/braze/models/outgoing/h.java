package com.braze.models.outgoing;

import Ka.a;
import Ua.s;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements IPutIntoJson, m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f14810n = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BrazeConfigurationProvider f14811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f14817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f14818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f14819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f14820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f14821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14823m;

    public h(BrazeConfigurationProvider brazeConfigurationProvider, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Boolean bool3) {
        t.f(brazeConfigurationProvider, "configurationProvider");
        this.f14811a = brazeConfigurationProvider;
        this.f14812b = str;
        this.f14813c = str2;
        this.f14814d = str3;
        this.f14815e = str4;
        this.f14816f = str5;
        this.f14817g = str6;
        this.f14818h = bool;
        this.f14819i = bool2;
        this.f14820j = str7;
        this.f14821k = bool3;
        this.f14823m = true;
    }

    public static final String c() {
        return "Caught exception creating device Json.";
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return getKey().length() == 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getKey() throws NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        try {
            g gVar = f14810n;
            gVar.a(this.f14811a, jSONObject, DeviceKey.ANDROID_VERSION, this.f14812b);
            gVar.a(this.f14811a, jSONObject, DeviceKey.CARRIER, this.f14813c);
            gVar.a(this.f14811a, jSONObject, DeviceKey.BRAND, this.f14814d);
            gVar.a(this.f14811a, jSONObject, DeviceKey.MODEL, this.f14815e);
            gVar.a(this.f14811a, jSONObject, DeviceKey.LOCALE, this.f14816f);
            if (this.f14823m) {
                gVar.a(this.f14811a, jSONObject, DeviceKey.NOTIFICATIONS_ENABLED, this.f14818h);
            }
            gVar.a(this.f14811a, jSONObject, DeviceKey.IS_BACKGROUND_RESTRICTED, this.f14819i);
            gVar.a(this.f14811a, jSONObject, DeviceKey.GOOGLE_ADVERTISING_ID, this.f14820j);
            Boolean bool = this.f14821k;
            if (bool != null) {
                gVar.a(this.f14811a, jSONObject, DeviceKey.AD_TRACKING_ENABLED, bool);
            }
            String str = this.f14817g;
            if (str != null && !s.i0(str)) {
                gVar.a(this.f14811a, jSONObject, DeviceKey.TIMEZONE, this.f14817g);
                return jSONObject;
            }
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new a() { // from class: R2.i
                public final Object invoke() {
                    return com.braze.models.outgoing.h.c();
                }
            }, 4, (Object) null);
        }
        return jSONObject;
    }
}
