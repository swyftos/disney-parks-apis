package com.contentsquare.android.sdk;

import com.amazonaws.services.s3.internal.Constants;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class E2 {

    @NotNull
    public static final Logger a = new Logger("JsonProxyUtils");

    @Nullable
    public static final HeapInterface b = (HeapInterface) C0118c3.d.getValue();

    public static void a(AbstractC0134e abstractC0134e) {
        if (abstractC0134e.c.length() == 0) {
            a.i("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
        }
    }

    @JvmStatic
    @Nullable
    public static final JSONObject b(@NotNull AbstractC0134e abstractC0134e) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(abstractC0134e, "event");
        if (abstractC0134e instanceof C0120c5) {
            C0120c5 c0120c5 = (C0120c5) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0120c5, "event");
            JSONObject jSONObjectC = c(c0120c5);
            try {
                jSONObjectC.put("sl", c0120c5.m);
                CustomVar[] customVarArr = c0120c5.o;
                if (customVarArr == null) {
                    return jSONObjectC;
                }
                if (!(!(customVarArr.length == 0))) {
                    return jSONObjectC;
                }
                jSONObjectC.put("cv", CustomVar.INSTANCE.serializeCustomVarsToJson(customVarArr));
                return jSONObjectC;
            } catch (JSONException e) {
                C0185j0.a(e, new StringBuilder("[ScreenViewEvent] Error in json proxy : "), a, e);
                return jSONObjectC;
            }
        }
        if (abstractC0134e instanceof H4) {
            H4 h4 = (H4) abstractC0134e;
            Intrinsics.checkNotNullParameter(h4, "event");
            JSONObject jSONObjectC2 = c(h4);
            try {
                jSONObjectC2.put("dx", h4.m);
                jSONObjectC2.put("dy", h4.n);
                jSONObjectC2.put("du", h4.o);
                a(h4);
                return jSONObjectC2;
            } catch (JSONException e2) {
                C0185j0.a(e2, new StringBuilder("[ResizeEvent] Error in json proxy : "), a, e2);
                return jSONObjectC2;
            }
        }
        JSONObject jSONObject = null;
        if (abstractC0134e instanceof X6) {
            X6 x6 = (X6) abstractC0134e;
            Intrinsics.checkNotNullParameter(x6, "event");
            JSONObject jSONObjectC3 = c(x6);
            try {
                jSONObjectC3.put("tvp", x6.m);
                jSONObjectC3.put("tvt", (Object) null);
                jSONObjectC3.put("tvac", (Object) null);
                jSONObjectC3.put("ur", x6.n);
                a(x6);
                return jSONObjectC3;
            } catch (JSONException e3) {
                C0185j0.a(e3, new StringBuilder("[TapEvent] Error in json proxy : "), a, e3);
                return jSONObjectC3;
            }
        }
        if (abstractC0134e instanceof S2) {
            S2 s2 = (S2) abstractC0134e;
            Intrinsics.checkNotNullParameter(s2, "event");
            JSONObject jSONObjectC4 = c(s2);
            try {
                jSONObjectC4.put("tvp", s2.m);
                jSONObjectC4.put("tvt", (Object) null);
                jSONObjectC4.put("tvac", (Object) null);
                a(s2);
                return jSONObjectC4;
            } catch (JSONException e4) {
                C0185j0.a(e4, new StringBuilder("[LongPressEvent] Error in json proxy : "), a, e4);
                return jSONObjectC4;
            }
        }
        if (abstractC0134e instanceof C0146f1) {
            C0146f1 c0146f1 = (C0146f1) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0146f1, "event");
            JSONObject jSONObjectC5 = c(c0146f1);
            try {
                jSONObjectC5.put("tvp", c0146f1.m);
                jSONObjectC5.put("tvt", (Object) null);
                jSONObjectC5.put("tvac", (Object) null);
                jSONObjectC5.put("fd", c0146f1.n);
                jSONObjectC5.put("tvd", c0146f1.o);
                jSONObjectC5.put("tvv", c0146f1.p);
                a(c0146f1);
                return jSONObjectC5;
            } catch (JSONException e5) {
                C0185j0.a(e5, new StringBuilder("[DragEvent] Error in json proxy : "), a, e5);
                return jSONObjectC5;
            }
        }
        if (abstractC0134e instanceof R1) {
            R1 r1 = (R1) abstractC0134e;
            Intrinsics.checkNotNullParameter(r1, "event");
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
                C0185j0.a(e6, new StringBuilder("[FlickEvent] Error in json proxy : "), a, e6);
                return jSONObjectC6;
            }
        }
        if (abstractC0134e instanceof H) {
            H h = (H) abstractC0134e;
            Intrinsics.checkNotNullParameter(h, "event");
            return c(h);
        }
        if (abstractC0134e instanceof G) {
            G g = (G) abstractC0134e;
            Intrinsics.checkNotNullParameter(g, "event");
            return c(g);
        }
        if (abstractC0134e instanceof C) {
            C c = (C) abstractC0134e;
            Intrinsics.checkNotNullParameter(c, "event");
            return c(c);
        }
        if (abstractC0134e instanceof G7) {
            G7 g7 = (G7) abstractC0134e;
            Intrinsics.checkNotNullParameter(g7, "event");
            JSONObject jSONObjectC7 = c(g7);
            try {
                jSONObjectC7.put("tr", g7.m);
                return jSONObjectC7;
            } catch (JSONException e7) {
                C0185j0.a(e7, new StringBuilder("[DragEvent] Error in json proxy : "), a, e7);
                return jSONObjectC7;
            }
        }
        if (abstractC0134e instanceof C0267r3) {
            C0267r3 c0267r3 = (C0267r3) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0267r3, "event");
            JSONObject jSONObjectC8 = c(c0267r3);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("hm", c0267r3.n);
                jSONObject2.put("u", c0267r3.m);
                jSONObject2.put("sc", c0267r3.q);
                jSONObject2.put("rst", c0267r3.o);
                jSONObject2.put("rpt", c0267r3.p);
                jSONObject2.put("src", c0267r3.r);
                if (c0267r3.s != null) {
                    jSONArray = new JSONArray();
                    Iterator<T> it = c0267r3.s.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                } else {
                    jSONArray = null;
                }
                jSONObject2.putOpt("mbc", jSONArray);
                if (c0267r3.t != null) {
                    jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : c0267r3.t.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject2.putOpt("prba", jSONObject);
                jSONObjectC8.putOpt("nrm", jSONObject2);
                return jSONObjectC8;
            } catch (JSONException e8) {
                C0185j0.a(e8, new StringBuilder("[NetworkRequestMetricEvent] Error in json proxy : "), a, e8);
                return jSONObjectC8;
            }
        }
        if (abstractC0134e instanceof N7) {
            N7 n7 = (N7) abstractC0134e;
            Intrinsics.checkNotNullParameter(n7, "event");
            JSONObject jSONObjectC9 = c(n7);
            try {
                jSONObjectC9.putOpt("chi", n7.m);
                return jSONObjectC9;
            } catch (JSONException e9) {
                C0185j0.a(e9, new StringBuilder("[UserIdentifierEvent] Error in json proxy : "), a, e9);
                return jSONObjectC9;
            }
        }
        if (abstractC0134e instanceof C0176i1) {
            C0176i1 c0176i1 = (C0176i1) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0176i1, "event");
            JSONObject jSONObjectC10 = c(c0176i1);
            try {
                jSONObjectC10.put("k", c0176i1.n);
                jSONObjectC10.put("v", c0176i1.m);
                return jSONObjectC10;
            } catch (JSONException e10) {
                C0185j0.a(e10, new StringBuilder("[DynamicStringVarEvent] Error in json proxy : "), a, e10);
                return jSONObjectC10;
            }
        }
        if (abstractC0134e instanceof C0166h1) {
            C0166h1 c0166h1 = (C0166h1) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0166h1, "event");
            JSONObject jSONObjectC11 = c(c0166h1);
            try {
                jSONObjectC11.put("k", c0166h1.n);
                jSONObjectC11.put("v", c0166h1.m);
                return jSONObjectC11;
            } catch (JSONException e11) {
                C0185j0.a(e11, new StringBuilder("[DynamicStringVarEvent] Error in json proxy : "), a, e11);
                return jSONObjectC11;
            }
        }
        if (abstractC0134e instanceof C0196k1) {
            C0196k1 c0196k1 = (C0196k1) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0196k1, "event");
            return c(c0196k1);
        }
        if (abstractC0134e instanceof T0) {
            T0 t0 = (T0) abstractC0134e;
            Intrinsics.checkNotNullParameter(t0, "event");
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
                C0185j0.a(e12, new StringBuilder("[Custom Error] Error in json proxy : "), a, e12);
                return jSONObjectC12;
            }
        }
        if (abstractC0134e instanceof A2) {
            A2 a2 = (A2) abstractC0134e;
            Intrinsics.checkNotNullParameter(a2, "event");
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
                C0185j0.a(e13, new StringBuilder("[Javascript Error] Error in json proxy : "), a, e13);
                return jSONObjectC13;
            }
        }
        if (abstractC0134e instanceof C0210l5) {
            C0210l5 c0210l5 = (C0210l5) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0210l5, "event");
            JSONObject jSONObjectC14 = c(c0210l5);
            try {
                jSONObjectC14.put("dx", c0210l5.m);
                jSONObjectC14.put("dy", c0210l5.n);
                jSONObjectC14.put("du", c0210l5.o);
                a(c0210l5);
                return jSONObjectC14;
            } catch (JSONException e14) {
                C0185j0.a(e14, new StringBuilder("[ScrollEvent] Error in json proxy : "), a, e14);
                return jSONObjectC14;
            }
        }
        if (abstractC0134e instanceof C0275s1) {
            C0275s1 c0275s1 = (C0275s1) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0275s1, "event");
            JSONObject jSONObjectC15 = c(c0275s1);
            try {
                jSONObjectC15.put("n", c0275s1.m);
                return jSONObjectC15;
            } catch (JSONException e15) {
                C0185j0.a(e15, new StringBuilder("[EtrSessionEvent] Error in json proxy : "), a, e15);
                return jSONObjectC15;
            }
        }
        if (abstractC0134e instanceof C0226n1) {
            C0226n1 c0226n1 = (C0226n1) abstractC0134e;
            Intrinsics.checkNotNullParameter(c0226n1, "event");
            JSONObject jSONObjectC16 = c(c0226n1);
            try {
                jSONObjectC16.put("n", c0226n1.m);
                return jSONObjectC16;
            } catch (JSONException e16) {
                C0185j0.a(e16, new StringBuilder("[EtrScreenEvent] Error in json proxy : "), a, e16);
                return jSONObjectC16;
            }
        }
        if (!(abstractC0134e instanceof C0154g)) {
            if (!(abstractC0134e instanceof C0287t3)) {
                a.e("!!Wrong event type sent! returning null.");
            }
            return null;
        }
        C0154g c0154g = (C0154g) abstractC0134e;
        Intrinsics.checkNotNullParameter(c0154g, "event");
        JSONObject jSONObjectC17 = c(c0154g);
        try {
            jSONObjectC17.put(DeviceInfo.BATCH_APP_NAME, c0154g.m);
            return jSONObjectC17;
        } catch (JSONException e17) {
            C0185j0.a(e17, new StringBuilder("[ActivityEvent] Error in json proxy : "), a, e17);
            return jSONObjectC17;
        }
    }

    public static JSONObject c(AbstractC0134e abstractC0134e) {
        HeapInterface.HeapMetadata heapMetadata;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("euid", abstractC0134e.a);
            jSONObject.put("ea", abstractC0134e.b);
            jSONObject.put(Constants.URL_ENCODING, abstractC0134e.c);
            jSONObject.put("scn", abstractC0134e.d);
            jSONObject.put("c", abstractC0134e.e.getValue());
            jSONObject.put("ci", abstractC0134e.f);
            jSONObject.put("o", abstractC0134e.g.getValue());
            jSONObject.put("vo", abstractC0134e.h);
            jSONObject.put("sn", abstractC0134e.i);
            jSONObject.put("t", abstractC0134e.j);
            jSONObject.put("upt", abstractC0134e.k);
            HeapInterface heapInterface = b;
            if (heapInterface != null && (heapMetadata = heapInterface.getHeapMetadata()) != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(HeapInterface.HEAP_APP_ID, heapMetadata.getAppId());
                jSONObject2.put(HeapInterface.HEAP_SESSION_ID, heapMetadata.getSessionId());
                jSONObject2.put(HeapInterface.HEAP_USER_ID, heapMetadata.getUserId());
                jSONObject.put("ht", jSONObject2);
            }
        } catch (JSONException e) {
            C0185j0.a(e, new StringBuilder("[EventsBundle] Error in json proxy : "), a, e);
        }
        return jSONObject;
    }
}
