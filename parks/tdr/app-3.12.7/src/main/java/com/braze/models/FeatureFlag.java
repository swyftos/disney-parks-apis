package com.braze.models;

import Ua.s;
import com.braze.models.FeatureFlag;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C0;
import p157lb.R0;
import p157lb.W0;
import p337za.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p104hb.i
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u0000 62\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u000278B-\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bB-\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\rBA\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\n\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\"R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010,\u0012\u0004\b/\u0010+\u001a\u0004\b-\u0010.R\u001a\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010(\u0012\u0004\b0\u0010+R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\t\u0010(\u0012\u0004\b2\u0010+\u001a\u0004\b1\u0010\"R\u001b\u0010\f\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001d¨\u00069"}, d2 = {"Lcom/braze/models/FeatureFlag;", "Lcom/braze/models/IPutIntoJson;", "Lorg/json/JSONObject;", "", "", "id", "", "enabled", "propertiesJson", "trackingString", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "properties", "(Ljava/lang/String;ZLorg/json/JSONObject;Ljava/lang/String;)V", "", "seen0", "Llb/R0;", "serializationConstructorMarker", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Llb/R0;)V", "self", "Lkb/d;", "output", "Ljb/f;", "serialDesc", "Lza/G;", "write$Self$android_sdk_base_release", "(Lcom/braze/models/FeatureFlag;Lkb/d;Ljb/f;)V", "write$Self", "forJsonPut", "()Lorg/json/JSONObject;", "deepcopy$android_sdk_base_release", "()Lcom/braze/models/FeatureFlag;", "deepcopy", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "Z", "getEnabled", "()Z", "getEnabled$annotations", "getPropertiesJson$annotations", "getTrackingString$android_sdk_base_release", "getTrackingString$android_sdk_base_release$annotations", "properties$delegate", "Lza/k;", "getProperties", "Companion", "com/braze/models/j", "com/braze/models/i", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeatureFlag implements IPutIntoJson<JSONObject> {
    public static final j Companion = new j();
    private final boolean enabled;
    private final String id;

    /* JADX INFO: renamed from: properties$delegate, reason: from kotlin metadata */
    private final p337za.k properties;
    private final String propertiesJson;
    private final String trackingString;

    public /* synthetic */ FeatureFlag(int i10, String str, boolean z10, String str2, String str3, R0 r10) {
        if (7 != (i10 & 7)) {
            C0.a(i10, 7, i.f24262a.getDescriptor());
        }
        this.id = str;
        this.enabled = z10;
        this.propertiesJson = str2;
        if ((i10 & 8) == 0) {
            this.trackingString = null;
        } else {
            this.trackingString = str3;
        }
        this.properties = l.a(new Ka.a() { // from class: M2.d
            @Override // Ka.a
            public final Object invoke() {
                return FeatureFlag._init_$lambda$4(this.f7503a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject _init_$lambda$4(final FeatureFlag featureFlag) {
        try {
            return s.i0(featureFlag.propertiesJson) ? new JSONObject() : new JSONObject(featureFlag.propertiesJson);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) featureFlag, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: M2.f
                @Override // Ka.a
                public final Object invoke() {
                    return FeatureFlag._init_$lambda$4$lambda$3(this.f7505a);
                }
            }, 4, (Object) null);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$4$lambda$3(FeatureFlag featureFlag) {
        return "Failed to parse properties JSON: " + featureFlag.propertiesJson;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forJsonPut$lambda$2() {
        return "Caught exception creating FeatureFlag Json.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject properties_delegate$lambda$1(final FeatureFlag featureFlag) {
        try {
            return s.i0(featureFlag.propertiesJson) ? new JSONObject() : new JSONObject(featureFlag.propertiesJson);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) featureFlag, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: M2.e
                @Override // Ka.a
                public final Object invoke() {
                    return FeatureFlag.properties_delegate$lambda$1$lambda$0(this.f7504a);
                }
            }, 4, (Object) null);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String properties_delegate$lambda$1$lambda$0(FeatureFlag featureFlag) {
        return "Failed to parse properties JSON: " + featureFlag.propertiesJson;
    }

    public static final /* synthetic */ void write$Self$android_sdk_base_release(FeatureFlag self, p143kb.d output, p130jb.f serialDesc) {
        output.k(serialDesc, 0, self.id);
        output.l(serialDesc, 1, self.enabled);
        output.k(serialDesc, 2, self.propertiesJson);
        if (!output.m(serialDesc, 3) && self.trackingString == null) {
            return;
        }
        output.u(serialDesc, 3, W0.f47548a, self.trackingString);
    }

    public final FeatureFlag deepcopy$android_sdk_base_release() {
        return new FeatureFlag(this.id, this.enabled, JsonUtils.deepcopy(getProperties()), this.trackingString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlag)) {
            return false;
        }
        FeatureFlag featureFlag = (FeatureFlag) other;
        return C4448t.a(this.id, featureFlag.id) && this.enabled == featureFlag.enabled && C4448t.a(this.propertiesJson, featureFlag.propertiesJson) && C4448t.a(this.trackingString, featureFlag.trackingString);
    }

    public final String getId() {
        return this.id;
    }

    public JSONObject getProperties() {
        return (JSONObject) this.properties.getValue();
    }

    public int hashCode() {
        int iHashCode = (this.propertiesJson.hashCode() + ((Boolean.hashCode(this.enabled) + (this.id.hashCode() * 31)) * 31)) * 31;
        String str = this.trackingString;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FeatureFlag(id=" + this.id + ", enabled=" + this.enabled + ", propertiesJson=" + this.propertiesJson + ", trackingString=" + this.trackingString + ")";
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut, reason: avoid collision after fix types in other method */
    public JSONObject getPropertiesJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.id);
            jSONObject.put("enabled", this.enabled);
            jSONObject.put("properties", getProperties());
            jSONObject.put("fts", this.trackingString);
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: M2.b
                @Override // Ka.a
                public final Object invoke() {
                    return FeatureFlag.forJsonPut$lambda$2();
                }
            }, 4, (Object) null);
            return jSONObject;
        }
    }

    public FeatureFlag(String id, boolean z10, String propertiesJson, String str) {
        C4448t.f(id, "id");
        C4448t.f(propertiesJson, "propertiesJson");
        this.id = id;
        this.enabled = z10;
        this.propertiesJson = propertiesJson;
        this.trackingString = str;
        this.properties = l.a(new Ka.a() { // from class: M2.c
            @Override // Ka.a
            public final Object invoke() {
                return FeatureFlag.properties_delegate$lambda$1(this.f7502a);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeatureFlag(String id, boolean z10, JSONObject properties, String str) {
        C4448t.f(id, "id");
        C4448t.f(properties, "properties");
        String string = properties.toString();
        C4448t.e(string, "toString(...)");
        this(id, z10, string, str);
    }
}
