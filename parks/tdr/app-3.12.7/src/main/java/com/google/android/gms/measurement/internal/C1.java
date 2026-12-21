package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f29521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f29522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ G1 f29523d;

    public C1(G1 g10, String str, Bundle bundle) {
        this.f29523d = g10;
        C2608m.f("default_event_parameters");
        this.f29520a = "default_event_parameters";
        this.f29521b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    public final Bundle a() {
        byte b10;
        if (this.f29522c == null) {
            String string = this.f29523d.o().getString(this.f29520a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode == 115 && string3.equals("s")) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b10 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b10 != 2) {
                                this.f29523d.f30193a.b().r().b("Unrecognized persisted bundle type. Type", string3);
                            } else {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.f29523d.f30193a.b().r().a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f29522c = bundle;
                } catch (JSONException unused2) {
                    this.f29523d.f30193a.b().r().a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f29522c == null) {
                this.f29522c = this.f29521b;
            }
        }
        return this.f29522c;
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = this.f29523d.o().edit();
        if (bundle.size() == 0) {
            editorEdit.remove(this.f29520a);
        } else {
            String str = this.f29520a;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            this.f29523d.f30193a.b().r().b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e10) {
                        this.f29523d.f30193a.b().r().b("Cannot serialize bundle value to SharedPreferences", e10);
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f29522c = bundle;
    }
}
