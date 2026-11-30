package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r7 {
    public static final aj.c a = new aj.c("JsonProxyUtils");
    public static final vi.b b = (vi.b) vj.d.getValue();

    @JvmStatic
    public static final JSONObject a(ri.a aVar) {
        JSONObject jSONObjectC;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar instanceof b3) {
            b3 b3Var = (b3) aVar;
            Intrinsics.checkNotNullParameter(b3Var, "event");
            jSONObjectC = c(b3Var);
            try {
                jSONObjectC.put("sl", b3Var.n);
                ci.a[] aVarArr = b3Var.p;
                if (aVarArr != null) {
                    if (!(aVarArr.length == 0)) {
                        jSONObjectC.put("cv", ci.a.INSTANCE.a(aVarArr));
                        return jSONObjectC;
                    }
                }
            } catch (JSONException e) {
                wd.a(a, "[ScreenViewEvent] Error in json proxy", e);
            }
        } else if (aVar instanceof ji) {
            ji jiVar = (ji) aVar;
            Intrinsics.checkNotNullParameter(jiVar, "event");
            jSONObjectC = c(jiVar);
            try {
                jSONObjectC.put("dx", jiVar.n);
                jSONObjectC.put("dy", jiVar.o);
                jSONObjectC.put("du", jiVar.p);
                if (jiVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String().length() == 0) {
                    a.j("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
                    return jSONObjectC;
                }
            } catch (JSONException e2) {
                wd.a(a, "[ResizeEvent] Error in json proxy", e2);
            }
        } else {
            JSONObject jSONObject = null;
            if (aVar instanceof b6) {
                b6 b6Var = (b6) aVar;
                Intrinsics.checkNotNullParameter(b6Var, "event");
                jSONObjectC = c(b6Var);
                try {
                    jSONObjectC.put("tvp", b6Var.n);
                    jSONObjectC.put("tvt", (Object) null);
                    jSONObjectC.put("tvac", (Object) null);
                    jSONObjectC.put("ur", b6Var.o);
                    j0 j0Var = b6Var.p;
                    if (j0Var != null) {
                        jSONObjectC.put("pos", b(j0Var));
                    }
                    if (b6Var.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String().length() == 0) {
                        a.j("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
                        return jSONObjectC;
                    }
                } catch (JSONException e3) {
                    wd.a(a, "[TapEvent] Error in json proxy", e3);
                }
            } else if (aVar instanceof ke) {
                ke keVar = (ke) aVar;
                Intrinsics.checkNotNullParameter(keVar, "event");
                jSONObjectC = c(keVar);
                try {
                    jSONObjectC.put("tvp", keVar.n);
                    jSONObjectC.put("tvt", (Object) null);
                    jSONObjectC.put("tvac", (Object) null);
                    if (keVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String().length() == 0) {
                        a.j("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
                        return jSONObjectC;
                    }
                } catch (JSONException e4) {
                    wd.a(a, "[LongPressEvent] Error in json proxy : " + e4.getMessage(), e4);
                }
            } else if (aVar instanceof pk) {
                pk pkVar = (pk) aVar;
                Intrinsics.checkNotNullParameter(pkVar, "event");
                jSONObjectC = c(pkVar);
                try {
                    jSONObjectC.put("tvp", pkVar.n);
                    jSONObjectC.put("tvt", (Object) null);
                    jSONObjectC.put("tvac", (Object) null);
                    jSONObjectC.put("fd", pkVar.o);
                    jSONObjectC.put("tvd", pkVar.p);
                    jSONObjectC.put("tvv", pkVar.q);
                    if (pkVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String().length() == 0) {
                        a.j("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
                        return jSONObjectC;
                    }
                } catch (JSONException e5) {
                    wd.a(a, "[DragEvent] Error in json proxy", e5);
                }
            } else if (aVar instanceof jd) {
                jd jdVar = (jd) aVar;
                Intrinsics.checkNotNullParameter(jdVar, "event");
                jSONObjectC = c(jdVar);
                try {
                    jSONObjectC.put("tvp", jdVar.n);
                    jSONObjectC.put("tvt", (Object) null);
                    jSONObjectC.put("tvac", (Object) null);
                    jSONObjectC.put("fd", jdVar.o);
                    jSONObjectC.put("tvd", jdVar.p);
                    jSONObjectC.put("tvv", jdVar.q);
                    if (jdVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String().length() == 0) {
                        a.j("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
                        return jSONObjectC;
                    }
                } catch (JSONException e6) {
                    wd.a(a, "[FlickEvent] Error in json proxy ", e6);
                }
            } else {
                if (aVar instanceof b1) {
                    b1 b1Var = (b1) aVar;
                    Intrinsics.checkNotNullParameter(b1Var, "event");
                    return c(b1Var);
                }
                if (aVar instanceof q0) {
                    q0 q0Var = (q0) aVar;
                    Intrinsics.checkNotNullParameter(q0Var, "event");
                    return c(q0Var);
                }
                if (aVar instanceof an) {
                    an anVar = (an) aVar;
                    Intrinsics.checkNotNullParameter(anVar, "event");
                    return c(anVar);
                }
                if (aVar instanceof w1) {
                    w1 w1Var = (w1) aVar;
                    Intrinsics.checkNotNullParameter(w1Var, "event");
                    jSONObjectC = c(w1Var);
                    try {
                        jSONObjectC.put("tr", w1Var.n);
                        return jSONObjectC;
                    } catch (JSONException e10) {
                        wd.a(a, "[DragEvent] Error in json proxy", e10);
                    }
                } else if (aVar instanceof a4) {
                    a4 a4Var = (a4) aVar;
                    Intrinsics.checkNotNullParameter(a4Var, "event");
                    jSONObjectC = c(a4Var);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("hm", a4Var.o);
                        jSONObject2.put("u", a4Var.n);
                        jSONObject2.put("sc", a4Var.r);
                        jSONObject2.put("rst", a4Var.p);
                        jSONObject2.put("rpt", a4Var.q);
                        jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SRC, a4Var.s);
                        List<String> list = a4Var.t;
                        if (list != null) {
                            jSONArray = new JSONArray();
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                        } else {
                            jSONArray = null;
                        }
                        jSONObject2.putOpt("mbc", jSONArray);
                        Map<String, String> map = a4Var.u;
                        if (map != null) {
                            jSONObject = new JSONObject();
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                        }
                        jSONObject2.putOpt("prba", jSONObject);
                        jSONObjectC.putOpt("nrm", jSONObject2);
                        return jSONObjectC;
                    } catch (JSONException e11) {
                        wd.a(a, "[NetworkRequestMetricEvent] Error in json proxy", e11);
                    }
                } else if (aVar instanceof f4) {
                    f4 f4Var = (f4) aVar;
                    Intrinsics.checkNotNullParameter(f4Var, "event");
                    jSONObjectC = c(f4Var);
                    try {
                        jSONObjectC.putOpt("chi", f4Var.n);
                        return jSONObjectC;
                    } catch (JSONException e12) {
                        wd.a(a, "[UserIdentifierEvent] Error in json proxy", e12);
                    }
                } else if (aVar instanceof fm) {
                    fm fmVar = (fm) aVar;
                    Intrinsics.checkNotNullParameter(fmVar, "event");
                    jSONObjectC = c(fmVar);
                    try {
                        jSONObjectC.put("k", fmVar.o);
                        jSONObjectC.put("v", fmVar.n);
                        return jSONObjectC;
                    } catch (JSONException e13) {
                        wd.a(a, "[DynamicStringVarEvent] Error in json proxy", e13);
                    }
                } else if (aVar instanceof ul) {
                    ul ulVar = (ul) aVar;
                    Intrinsics.checkNotNullParameter(ulVar, "event");
                    jSONObjectC = c(ulVar);
                    try {
                        jSONObjectC.put("k", ulVar.o);
                        jSONObjectC.put("v", ulVar.n);
                        return jSONObjectC;
                    } catch (JSONException e14) {
                        wd.a(a, "[DynamicStringVarEvent] Error in json proxy", e14);
                    }
                } else {
                    if (aVar instanceof cn) {
                        cn cnVar = (cn) aVar;
                        Intrinsics.checkNotNullParameter(cnVar, "event");
                        return c(cnVar);
                    }
                    if (aVar instanceof hb) {
                        hb hbVar = (hb) aVar;
                        Intrinsics.checkNotNullParameter(hbVar, "event");
                        jSONObjectC = c(hbVar);
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rt", hbVar.p);
                            jSONObject3.put("message", hbVar.n);
                            jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SRC, hbVar.o);
                            JSONObject jSONObject4 = new JSONObject();
                            for (Map.Entry<String, String> entry2 : hbVar.q.entrySet()) {
                                jSONObject4.put(entry2.getKey(), entry2.getValue());
                            }
                            jSONObject3.putOpt("attributes", jSONObject4);
                            jSONObjectC.putOpt("cur", jSONObject3);
                            return jSONObjectC;
                        } catch (JSONException e15) {
                            wd.a(a, "[Custom Error] Error in json proxy", e15);
                        }
                    } else if (aVar instanceof h6) {
                        h6 h6Var = (h6) aVar;
                        Intrinsics.checkNotNullParameter(h6Var, "event");
                        jSONObjectC = c(h6Var);
                        try {
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("filename", h6Var.o);
                            jSONObject5.put("pageurl", h6Var.p);
                            jSONObject5.put("lineno", h6Var.r);
                            jSONObject5.put("colno", h6Var.q);
                            jSONObject5.put(MapBundleKey.MapObjKey.OBJ_SRC, h6Var.s);
                            jSONObject5.put("rt", h6Var.t);
                            jSONObject5.put("m", h6Var.n);
                            jSONObjectC.putOpt("jsr", jSONObject5);
                            return jSONObjectC;
                        } catch (JSONException e16) {
                            wd.a(a, "[Javascript Error] Error in json proxy", e16);
                        }
                    } else if (aVar instanceof v7) {
                        v7 v7Var = (v7) aVar;
                        Intrinsics.checkNotNullParameter(v7Var, "event");
                        jSONObjectC = c(v7Var);
                        try {
                            jSONObjectC.put("dx", v7Var.n);
                            jSONObjectC.put("dy", v7Var.o);
                            jSONObjectC.put("du", v7Var.p);
                            if (v7Var.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String().length() == 0) {
                                a.j("No screenview detected. Gestures are linked to screenviews. Please implement screenview tracking to enable gestures tracking.");
                                return jSONObjectC;
                            }
                        } catch (JSONException e17) {
                            wd.a(a, "[ScrollEvent] Error in json proxy", e17);
                        }
                    } else if (aVar instanceof c2) {
                        c2 c2Var = (c2) aVar;
                        Intrinsics.checkNotNullParameter(c2Var, "event");
                        jSONObjectC = c(c2Var);
                        try {
                            jSONObjectC.put("n", c2Var.n);
                            return jSONObjectC;
                        } catch (JSONException e18) {
                            wd.a(a, "[EtrSessionEvent] Error in json proxy : " + e18.getMessage(), e18);
                        }
                    } else if (aVar instanceof w) {
                        w wVar = (w) aVar;
                        Intrinsics.checkNotNullParameter(wVar, "event");
                        jSONObjectC = c(wVar);
                        try {
                            jSONObjectC.put("n", wVar.n);
                            return jSONObjectC;
                        } catch (JSONException e19) {
                            wd.a(a, "[EtrScreenEvent] Error in json proxy : " + e19.getMessage(), e19);
                        }
                    } else {
                        if (!(aVar instanceof fb)) {
                            if (aVar instanceof v4) {
                                return null;
                            }
                            a.h("!!Wrong event type sent! returning null.");
                            return null;
                        }
                        fb fbVar = (fb) aVar;
                        Intrinsics.checkNotNullParameter(fbVar, "event");
                        jSONObjectC = c(fbVar);
                        try {
                            jSONObjectC.put("an", fbVar.n);
                            return jSONObjectC;
                        } catch (JSONException e20) {
                            wd.a(a, "[ActivityEvent] Error in json proxy : " + e20.getMessage(), e20);
                        }
                    }
                }
            }
        }
        return jSONObjectC;
    }

    public static JSONObject b(j0 j0Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        j0.b bVar = j0Var.a;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ref", bVar.a);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("x", bVar.b.a);
        jSONObject3.put("y", bVar.b.b);
        Unit unit = Unit.INSTANCE;
        jSONObject2.put(com.baidu.mapsdkplatform.comapi.d.a, jSONObject3);
        jSONObject.put("id", jSONObject2);
        return jSONObject;
    }

    public static JSONObject c(ri.a aVar) {
        vi.b.C0257b c0257bB;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("euid", aVar.getUuid());
            jSONObject.put("ea", aVar.getEventAction());
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_URL, aVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_URL java.lang.String());
            jSONObject.put("scn", aVar.getScreenCount());
            jSONObject.put("c", aVar.getConnectionType().getValue());
            jSONObject.put("ci", aVar.getCarrierId());
            jSONObject.put("o", aVar.getOrientation().getValue());
            jSONObject.put("vo", aVar.getOriginVersion());
            jSONObject.put("sn", aVar.getSessionNumber());
            jSONObject.put("t", aVar.getTimestamp());
            jSONObject.put("upt", aVar.getUptime());
            vi.b bVar = b;
            if (bVar == null || (c0257bB = bVar.b()) == null) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("happid", c0257bB.getAppId());
            jSONObject2.put("hsid", c0257bB.getSessionId());
            jSONObject2.put("huu", c0257bB.getUserId());
            jSONObject.put("ht", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            wd.a(a, "[EventsBundle] Error in json proxy : " + e.getMessage(), e);
            return jSONObject;
        }
    }
}
