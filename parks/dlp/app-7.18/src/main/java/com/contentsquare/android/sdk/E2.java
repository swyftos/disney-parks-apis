package com.contentsquare.android.sdk;

import com.amazonaws.services.s3.internal.Constants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.communication.HeapInterface;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.DeviceInfo;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class E2 {

    @NotNull
    public static final Logger a = new Logger("JsonProxyUtils");

    @Nullable
    public static final HeapInterface b = (HeapInterface) C0148c3.d.getValue();

    public static void a(AbstractC0164e abstractC0164e) {
        if (abstractC0164e.c.length() == 0) {
            a.i("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
        }
    }

    @JvmStatic
    @Nullable
    public static final JSONObject b(@NotNull AbstractC0164e abstractC0164e) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(abstractC0164e, DatabaseConstants.EVENT_FIELD);
        if (abstractC0164e instanceof C0150c5) {
            C0150c5 c0150c5 = (C0150c5) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0150c5, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC = c(c0150c5);
            try {
                jSONObjectC.put("sl", c0150c5.m);
                CustomVar[] customVarArr = c0150c5.o;
                if (customVarArr == null) {
                    return jSONObjectC;
                }
                if (!(!(customVarArr.length == 0))) {
                    return jSONObjectC;
                }
                jSONObjectC.put("cv", CustomVar.INSTANCE.serializeCustomVarsToJson(customVarArr));
                return jSONObjectC;
            } catch (JSONException e) {
                C0215j0.a(e, new StringBuilder("[ScreenViewEvent] Error in json proxy : "), a, e);
                return jSONObjectC;
            }
        }
        if (abstractC0164e instanceof H4) {
            H4 h4 = (H4) abstractC0164e;
            Intrinsics.checkNotNullParameter(h4, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC2 = c(h4);
            try {
                jSONObjectC2.put("dx", h4.m);
                jSONObjectC2.put("dy", h4.n);
                jSONObjectC2.put("du", h4.o);
                a(h4);
                return jSONObjectC2;
            } catch (JSONException e2) {
                C0215j0.a(e2, new StringBuilder("[ResizeEvent] Error in json proxy : "), a, e2);
                return jSONObjectC2;
            }
        }
        JSONObject jSONObject = null;
        if (abstractC0164e instanceof X6) {
            X6 x6 = (X6) abstractC0164e;
            Intrinsics.checkNotNullParameter(x6, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC3 = c(x6);
            try {
                jSONObjectC3.put("tvp", x6.m);
                jSONObjectC3.put("tvt", (Object) null);
                jSONObjectC3.put("tvac", (Object) null);
                jSONObjectC3.put("ur", x6.n);
                a(x6);
                return jSONObjectC3;
            } catch (JSONException e3) {
                C0215j0.a(e3, new StringBuilder("[TapEvent] Error in json proxy : "), a, e3);
                return jSONObjectC3;
            }
        }
        if (abstractC0164e instanceof S2) {
            S2 s2 = (S2) abstractC0164e;
            Intrinsics.checkNotNullParameter(s2, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC4 = c(s2);
            try {
                jSONObjectC4.put("tvp", s2.m);
                jSONObjectC4.put("tvt", (Object) null);
                jSONObjectC4.put("tvac", (Object) null);
                a(s2);
                return jSONObjectC4;
            } catch (JSONException e4) {
                C0215j0.a(e4, new StringBuilder("[LongPressEvent] Error in json proxy : "), a, e4);
                return jSONObjectC4;
            }
        }
        if (abstractC0164e instanceof C0176f1) {
            C0176f1 c0176f1 = (C0176f1) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0176f1, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC5 = c(c0176f1);
            try {
                jSONObjectC5.put("tvp", c0176f1.m);
                jSONObjectC5.put("tvt", (Object) null);
                jSONObjectC5.put("tvac", (Object) null);
                jSONObjectC5.put("fd", c0176f1.n);
                jSONObjectC5.put("tvd", c0176f1.o);
                jSONObjectC5.put("tvv", c0176f1.p);
                a(c0176f1);
                return jSONObjectC5;
            } catch (JSONException e5) {
                C0215j0.a(e5, new StringBuilder("[DragEvent] Error in json proxy : "), a, e5);
                return jSONObjectC5;
            }
        }
        if (abstractC0164e instanceof R1) {
            R1 r1 = (R1) abstractC0164e;
            Intrinsics.checkNotNullParameter(r1, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC6 = c(r1);
            try {
                jSONObjectC6.put("tvp", r1.m);
                jSONObjectC6.put("tvt", (Object) null);
                jSONObjectC6.put("tvac", (Object) null);
                jSONObjectC6.put("fd", r1.n);
                jSONObjectC6.put("tvd", r1.o);
                jSONObjectC6.put("tvv", r1.p);
                a(r1);
                return jSONObjectC6;
            } catch (JSONException e6) {
                C0215j0.a(e6, new StringBuilder("[FlickEvent] Error in json proxy : "), a, e6);
                return jSONObjectC6;
            }
        }
        if (abstractC0164e instanceof H) {
            H h = (H) abstractC0164e;
            Intrinsics.checkNotNullParameter(h, DatabaseConstants.EVENT_FIELD);
            return c(h);
        }
        if (abstractC0164e instanceof G) {
            G g = (G) abstractC0164e;
            Intrinsics.checkNotNullParameter(g, DatabaseConstants.EVENT_FIELD);
            return c(g);
        }
        if (abstractC0164e instanceof C) {
            C c = (C) abstractC0164e;
            Intrinsics.checkNotNullParameter(c, DatabaseConstants.EVENT_FIELD);
            return c(c);
        }
        if (abstractC0164e instanceof G7) {
            G7 g7 = (G7) abstractC0164e;
            Intrinsics.checkNotNullParameter(g7, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC7 = c(g7);
            try {
                jSONObjectC7.put("tr", g7.m);
                return jSONObjectC7;
            } catch (JSONException e7) {
                C0215j0.a(e7, new StringBuilder("[DragEvent] Error in json proxy : "), a, e7);
                return jSONObjectC7;
            }
        }
        if (abstractC0164e instanceof C0297r3) {
            C0297r3 c0297r3 = (C0297r3) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0297r3, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC8 = c(c0297r3);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("hm", c0297r3.n);
                jSONObject2.put("u", c0297r3.m);
                jSONObject2.put("sc", c0297r3.q);
                jSONObject2.put("rst", c0297r3.o);
                jSONObject2.put("rpt", c0297r3.p);
                jSONObject2.put("src", c0297r3.r);
                if (c0297r3.s != null) {
                    jSONArray = new JSONArray();
                    Iterator<T> it = c0297r3.s.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                } else {
                    jSONArray = null;
                }
                jSONObject2.putOpt("mbc", jSONArray);
                if (c0297r3.t != null) {
                    jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : c0297r3.t.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject2.putOpt("prba", jSONObject);
                jSONObjectC8.putOpt("nrm", jSONObject2);
                return jSONObjectC8;
            } catch (JSONException e8) {
                C0215j0.a(e8, new StringBuilder("[NetworkRequestMetricEvent] Error in json proxy : "), a, e8);
                return jSONObjectC8;
            }
        }
        if (abstractC0164e instanceof N7) {
            N7 n7 = (N7) abstractC0164e;
            Intrinsics.checkNotNullParameter(n7, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC9 = c(n7);
            try {
                jSONObjectC9.putOpt("chi", n7.m);
                return jSONObjectC9;
            } catch (JSONException e9) {
                C0215j0.a(e9, new StringBuilder("[UserIdentifierEvent] Error in json proxy : "), a, e9);
                return jSONObjectC9;
            }
        }
        if (abstractC0164e instanceof C0206i1) {
            C0206i1 c0206i1 = (C0206i1) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0206i1, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC10 = c(c0206i1);
            try {
                jSONObjectC10.put("k", c0206i1.n);
                jSONObjectC10.put("v", c0206i1.m);
                return jSONObjectC10;
            } catch (JSONException e10) {
                C0215j0.a(e10, new StringBuilder("[DynamicStringVarEvent] Error in json proxy : "), a, e10);
                return jSONObjectC10;
            }
        }
        if (abstractC0164e instanceof C0196h1) {
            C0196h1 c0196h1 = (C0196h1) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0196h1, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC11 = c(c0196h1);
            try {
                jSONObjectC11.put("k", c0196h1.n);
                jSONObjectC11.put("v", c0196h1.m);
                return jSONObjectC11;
            } catch (JSONException e11) {
                C0215j0.a(e11, new StringBuilder("[DynamicStringVarEvent] Error in json proxy : "), a, e11);
                return jSONObjectC11;
            }
        }
        if (abstractC0164e instanceof C0226k1) {
            C0226k1 c0226k1 = (C0226k1) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0226k1, DatabaseConstants.EVENT_FIELD);
            return c(c0226k1);
        }
        if (abstractC0164e instanceof T0) {
            T0 t0 = (T0) abstractC0164e;
            Intrinsics.checkNotNullParameter(t0, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC12 = c(t0);
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("rt", t0.o);
                jSONObject3.put("message", t0.m);
                jSONObject3.put("src", t0.n);
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, String> entry2 : t0.p.entrySet()) {
                    jSONObject4.put(entry2.getKey(), entry2.getValue());
                }
                jSONObject3.putOpt("attributes", jSONObject4);
                jSONObjectC12.putOpt("cur", jSONObject3);
                return jSONObjectC12;
            } catch (JSONException e12) {
                C0215j0.a(e12, new StringBuilder("[Custom Error] Error in json proxy : "), a, e12);
                return jSONObjectC12;
            }
        }
        if (abstractC0164e instanceof A2) {
            A2 a2 = (A2) abstractC0164e;
            Intrinsics.checkNotNullParameter(a2, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC13 = c(a2);
            try {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("filename", a2.n);
                jSONObject5.put("pageurl", a2.o);
                jSONObject5.put("lineno", a2.q);
                jSONObject5.put("colno", a2.p);
                jSONObject5.put("src", a2.r);
                jSONObject5.put("rt", a2.s);
                jSONObject5.put("m", a2.m);
                jSONObjectC13.putOpt("jsr", jSONObject5);
                return jSONObjectC13;
            } catch (JSONException e13) {
                C0215j0.a(e13, new StringBuilder("[Javascript Error] Error in json proxy : "), a, e13);
                return jSONObjectC13;
            }
        }
        if (abstractC0164e instanceof C0240l5) {
            C0240l5 c0240l5 = (C0240l5) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0240l5, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC14 = c(c0240l5);
            try {
                jSONObjectC14.put("dx", c0240l5.m);
                jSONObjectC14.put("dy", c0240l5.n);
                jSONObjectC14.put("du", c0240l5.o);
                a(c0240l5);
                return jSONObjectC14;
            } catch (JSONException e14) {
                C0215j0.a(e14, new StringBuilder("[ScrollEvent] Error in json proxy : "), a, e14);
                return jSONObjectC14;
            }
        }
        if (abstractC0164e instanceof C0305s1) {
            C0305s1 c0305s1 = (C0305s1) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0305s1, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC15 = c(c0305s1);
            try {
                jSONObjectC15.put("n", c0305s1.m);
                return jSONObjectC15;
            } catch (JSONException e15) {
                C0215j0.a(e15, new StringBuilder("[EtrSessionEvent] Error in json proxy : "), a, e15);
                return jSONObjectC15;
            }
        }
        if (abstractC0164e instanceof C0256n1) {
            C0256n1 c0256n1 = (C0256n1) abstractC0164e;
            Intrinsics.checkNotNullParameter(c0256n1, DatabaseConstants.EVENT_FIELD);
            JSONObject jSONObjectC16 = c(c0256n1);
            try {
                jSONObjectC16.put("n", c0256n1.m);
                return jSONObjectC16;
            } catch (JSONException e16) {
                C0215j0.a(e16, new StringBuilder("[EtrScreenEvent] Error in json proxy : "), a, e16);
                return jSONObjectC16;
            }
        }
        if (!(abstractC0164e instanceof C0184g)) {
            if (!(abstractC0164e instanceof C0317t3)) {
                a.e("!!Wrong event type sent! returning null.");
            }
            return null;
        }
        C0184g c0184g = (C0184g) abstractC0164e;
        Intrinsics.checkNotNullParameter(c0184g, DatabaseConstants.EVENT_FIELD);
        JSONObject jSONObjectC17 = c(c0184g);
        try {
            jSONObjectC17.put(DeviceInfo.BATCH_APP_NAME, c0184g.m);
            return jSONObjectC17;
        } catch (JSONException e17) {
            C0215j0.a(e17, new StringBuilder("[ActivityEvent] Error in json proxy : "), a, e17);
            return jSONObjectC17;
        }
    }

    public static JSONObject c(AbstractC0164e abstractC0164e) {
        HeapInterface.HeapMetadata heapMetadata;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("euid", abstractC0164e.a);
            jSONObject.put("ea", abstractC0164e.b);
            jSONObject.put(Constants.URL_ENCODING, abstractC0164e.c);
            jSONObject.put("scn", abstractC0164e.d);
            jSONObject.put("c", abstractC0164e.e.getValue());
            jSONObject.put("ci", abstractC0164e.f);
            jSONObject.put("o", abstractC0164e.g.getValue());
            jSONObject.put("vo", abstractC0164e.h);
            jSONObject.put("sn", abstractC0164e.i);
            jSONObject.put("t", abstractC0164e.j);
            jSONObject.put("upt", abstractC0164e.k);
            HeapInterface heapInterface = b;
            if (heapInterface != null && (heapMetadata = heapInterface.getHeapMetadata()) != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(HeapInterface.HEAP_APP_ID, heapMetadata.getAppId());
                jSONObject2.put(HeapInterface.HEAP_SESSION_ID, heapMetadata.getSessionId());
                jSONObject2.put(HeapInterface.HEAP_USER_ID, heapMetadata.getUserId());
                jSONObject.put("ht", jSONObject2);
            }
        } catch (JSONException e) {
            C0215j0.a(e, new StringBuilder("[EventsBundle] Error in json proxy : "), a, e);
        }
        return jSONObject;
    }
}
