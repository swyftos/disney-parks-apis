package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class y {
    public final D a;
    public final f b;
    public final C0148a c;
    public final C0149b d;
    public final Context e;

    public y(Context context) {
        this.e = context;
        this.a = new D(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new f();
        this.c = new C0148a(context);
        this.d = new C0149b(context);
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.f a(int i, Context context, JSONObject jSONObject) {
        u uVar;
        JSONObject jSONObjectA = this.a.a();
        u uVar2 = null;
        JSONObject jSONObject2 = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME);
        if (jSONObject2 != null) {
            uVar = new u();
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                uVar.a = jSONObject2.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                uVar.b = jSONObject2.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                uVar.c = jSONObject2.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                uVar.d = jSONObject2.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                uVar.e = jSONObject2.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                uVar.g = jSONObject2.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                m mVar = new m();
                mVar.a = String.valueOf(jSONObject2.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC));
                uVar.N = mVar;
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    uVar.x = D.e(jSONObject4);
                    uVar.F = D.e(jSONObject4);
                    uVar.I = D.e(jSONObject4);
                    uVar.z = D.e(jSONObject4);
                }
                if (jSONObject3.has("description")) {
                    JSONObject jSONObject5 = jSONObject3.getJSONObject("description");
                    uVar.y = D.e(jSONObject5);
                    uVar.E = D.e(jSONObject5);
                }
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_PURPOSE_TITLE)) {
                JSONObject jSONObject6 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_PURPOSE_TITLE);
                uVar.G = D.e(jSONObject6);
                uVar.A = D.e(jSONObject6);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                uVar.H = D.e(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject7 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                    String string = jSONObject7.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                    C0151d c0151d = new C0151d();
                    c0151d.e = string;
                    uVar.M = c0151d;
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    C0151d c0151d2 = uVar.M;
                    C0150c c0150cA = D.a(jSONObject8);
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150cA.b)) {
                        c0150cA.h = "true";
                        c0151d2.i = c0150cA;
                        uVar.M = c0151d2;
                    }
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    uVar.P = jSONObject7.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    uVar.J = D.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    uVar.K = D.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE)) {
                    uVar.L = D.a(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE));
                }
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject9 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject9.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    uVar.Q = D.c(jSONObject9.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                }
                if (jSONObject9.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    JSONObject jSONObject10 = jSONObject9.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    uVar.R = D.c(jSONObject10);
                    uVar.S = D.c(jSONObject10);
                }
            }
        } else {
            uVar = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = new com.onetrust.otpublishers.headless.cmp.f(i, context).a(jSONObject, true);
        u uVar3 = fVarA.k;
        f fVar = this.b;
        s sVarB = this.a.b();
        fVar.getClass();
        if (uVar != null) {
            if (uVar3 != null) {
                String str = uVar.a;
                String str2 = uVar3.a;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                    str = str2;
                }
                if (str != null && !com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                    uVar.a = str;
                }
                String str3 = uVar.h;
                String str4 = uVar3.h;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                    str3 = str4;
                }
                if (str3 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                    uVar.h = str3;
                }
                String str5 = uVar.g;
                String str6 = uVar3.g;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str5)) {
                    str5 = str6;
                }
                if (str5 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str5)) {
                    uVar.g = str5;
                }
                uVar.i = uVar3.i;
                uVar.q = uVar3.q;
                uVar.x = f.c(uVar.x, uVar3.x);
                uVar.z = f.c(uVar.z, uVar3.z);
                uVar.D = f.c(uVar.D, uVar3.D);
                uVar.B = f.c(uVar.B, uVar3.B);
                uVar.C = f.c(uVar.C, uVar3.C);
                String str7 = uVar.X;
                String str8 = uVar3.X;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str7)) {
                    str7 = str8;
                }
                uVar.X = str7;
                uVar.y = f.c(uVar.y, uVar3.y);
                uVar.E = f.c(uVar.E, uVar3.E);
                uVar.F = f.c(uVar.F, uVar3.F);
                uVar.I = f.c(uVar.I, uVar3.I);
                uVar.A = f.c(uVar.A, uVar3.A);
                String str9 = uVar.V;
                String str10 = uVar3.V;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
                    str9 = str10;
                }
                uVar.V = str9;
                String str11 = uVar.W;
                String str12 = uVar3.W;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str11)) {
                    str11 = str12;
                }
                uVar.W = str11;
                l lVarA = f.a(uVar.Q, uVar3.Q, sVarB);
                l lVar = uVar3.Q;
                lVarA.c = lVar.c;
                lVarA.d = lVar.a();
                uVar.Q = lVarA;
                uVar.R = f.a(uVar.R, uVar3.R);
                l lVarA2 = f.a(uVar.S, uVar3.S);
                C c = uVar3.S.a;
                String str13 = c.e;
                if (str13 != null) {
                    lVarA2.a.e = str13;
                }
                lVarA2.a.f = c.f;
                uVar.S = lVarA2;
                uVar.J = f.b(uVar.J, uVar3.J);
                uVar.K = f.b(uVar.K, uVar3.K);
                uVar.L = f.b(uVar.L, uVar3.L);
                C0151d c0151dA = f.a(uVar.M, uVar3.M);
                uVar.M = c0151dA;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    c0151dA.h.c = uVar3.M.h.c;
                }
                C cB = f.b(uVar.H, uVar3.H);
                if (!com.onetrust.otpublishers.headless.Internal.d.a(uVar3.H.e)) {
                    cB.e = uVar3.H.e;
                }
                uVar.j = uVar3.j;
                uVar.H = cB;
                uVar.G = f.b(uVar.G, uVar3.G);
                m mVarA = f.a(uVar.N, uVar3.N);
                uVar.N = mVarA;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    uVar.N.d = mVarA.d() ? 0 : 8;
                }
                String str14 = uVar.c;
                String str15 = uVar3.c;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str14)) {
                    str14 = str15;
                }
                if (str14 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str14)) {
                    uVar.c = str14;
                }
                String str16 = uVar.d;
                String str17 = uVar3.d;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str16)) {
                    str16 = str17;
                }
                if (str16 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str16)) {
                    uVar.d = str16;
                }
                String str18 = uVar.b;
                String str19 = uVar3.b;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str18)) {
                    str18 = str19;
                }
                if (str18 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str18)) {
                    uVar.b = str18;
                }
                uVar.w = uVar3.w;
                uVar.a0 = uVar3.a0;
                uVar.b0 = uVar3.b0;
            }
            uVar2 = uVar;
        } else if (sVarB == null || com.onetrust.otpublishers.headless.Internal.d.a(sVarB.b)) {
            uVar2 = uVar3;
        } else {
            String str20 = sVarB.b;
            if (uVar3 != null) {
                l lVar2 = uVar3.Q;
                C c2 = lVar2.a;
                c2.c = str20;
                lVar2.a = c2;
                uVar3.Q = lVar2;
                uVar2 = uVar3;
            }
        }
        Intrinsics.checkNotNullParameter(uVar2, "<set-?>");
        fVarA.k = uVar2;
        return fVarA;
    }

    public final s b() {
        return this.a.b();
    }

    public y(int i, Context context) {
        this.a = new D(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new f();
    }

    public final A a(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        A a;
        D d = this.a;
        JSONObject jSONObjectA = d.a();
        v vVar = null;
        JSONObject jSONObject3 = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        if (jSONObject3 != null) {
            a = new A();
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                a.a = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                a.b = jSONObject3.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                a.f = jSONObject3.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                a.g = jSONObject3.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR)) {
                a.h = jSONObject3.getString(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                a.c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                a.d = jSONObject3.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                a.e = jSONObject3.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                a.m = jSONObject3.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                a.v = D.d(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT)) {
                a.r = D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TITLE)) {
                a.s = D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                a.t = D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT)) {
                a.u = D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    a.y = jSONObject4.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE)) {
                    a.w = D.a(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE));
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                    a.x = D.a(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                }
            }
        } else {
            a = null;
        }
        JSONObject jSONObjectA2 = d.a();
        JSONObject jSONObject5 = (jSONObjectA2 == null || !jSONObjectA2.has("pageHeader")) ? null : jSONObjectA2.getJSONObject("pageHeader");
        if (jSONObject5 != null) {
            vVar = new v();
            C c = new C();
            c.a = D.b(jSONObject5);
            if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                c.c = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            }
            vVar.a = c;
        }
        if (vVar != null) {
            (a == null ? new A() : a).z = vVar;
        }
        A a2 = new com.onetrust.otpublishers.headless.cmp.d(i, this.e).a(jSONObject, jSONObject2, true);
        this.b.getClass();
        return f.a(a, a2);
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.k a(int i, Context context) {
        z zVarC = this.a.c();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVarA = new com.onetrust.otpublishers.headless.cmp.f(i, context).a();
        if (kVarA != null) {
            z zVar = kVarA.C;
            f fVar = this.b;
            s sVarB = this.a.b();
            fVar.getClass();
            kVarA.C = f.a(zVarC, zVar, sVarB);
        }
        return kVarA;
    }

    public final w a(int i, JSONObject jSONObject) {
        D d = this.a;
        JSONObject jSONObjectA = d.a();
        w wVar = null;
        JSONObject jSONObject2 = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_SDK_LIST_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_SDK_LIST_THEME);
        JSONObject jSONObjectA2 = d.a();
        JSONObject jSONObject3 = (jSONObjectA2 == null || !jSONObjectA2.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) ? null : jSONObjectA2.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        if (jSONObject2 != null) {
            wVar = new w();
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                wVar.a = jSONObject2.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                wVar.b = jSONObject2.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                wVar.c = jSONObject2.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                wVar.d = jSONObject2.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                wVar.n = D.d(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    wVar.k = D.e(jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
                }
                if (jSONObject4.has("description")) {
                    wVar.l = D.e(jSONObject4.getJSONObject("description"));
                }
            }
            if (jSONObject3 != null && jSONObject3.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                wVar.m = D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_FILTER_LIST)) {
                JSONObject jSONObject5 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_LIST);
                if (jSONObject5.has(OTUXParamsKeys.OT_UX_SELECTION_COLOR)) {
                    wVar.o = jSONObject5.getString(OTUXParamsKeys.OT_UX_SELECTION_COLOR);
                }
                if (jSONObject5.has(OTUXParamsKeys.OT_UX_NAV_ITEM)) {
                    wVar.p = D.e(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_NAV_ITEM));
                }
                if (jSONObject5.has(OTUXParamsKeys.OT_UX_SDK_ITEM)) {
                    wVar.q = D.e(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_SDK_ITEM));
                }
                if (jSONObject5.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                    JSONObject jSONObject6 = jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                        wVar.e = jSONObject6.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                    }
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                        wVar.r = D.a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                    }
                }
            }
        }
        w wVarA = new com.onetrust.otpublishers.headless.cmp.d(i, this.e).a(jSONObject);
        this.b.getClass();
        return f.a(wVar, wVarA);
    }

    public final p a() {
        p pVar;
        JSONObject jSONObjectOptJSONObject;
        C0149b c0149b = this.d;
        Context context = c0149b.a;
        JSONObject jSONObject = new JSONObject();
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            jSONObject = new JSONObject(string);
        }
        JSONObject jSONObjectOptJSONObject2 = null;
        JSONObject jSONObject2 = jSONObject.has(OTUXParamsKeys.OT_UI_CONFIG) ? jSONObject.getJSONObject(OTUXParamsKeys.OT_UI_CONFIG) : null;
        JSONObject jSONObject3 = (jSONObject2 == null || !jSONObject2.has(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME)) ? null : jSONObject2.getJSONObject(OTUXParamsKeys.OT_PERMISSION_CONSENT_THEME);
        if (jSONObject3 != null) {
            pVar = new p();
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                pVar.d = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_SUMMARY_THEME);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    Context context2 = c0149b.a;
                    new JSONObject();
                    String string2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                        new JSONObject(string2);
                    }
                    C c = new C();
                    c.a = D.b(jSONObject5);
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        c.b = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject5.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        c.c = jSONObject5.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    pVar.e = c;
                }
                if (jSONObject4.has("description")) {
                    JSONObject jSONObject6 = jSONObject4.getJSONObject("description");
                    Context context3 = c0149b.a;
                    new JSONObject();
                    String string3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string3)) {
                        new JSONObject(string3);
                    }
                    C c2 = new C();
                    c2.a = D.b(jSONObject6);
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
                        c2.b = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
                    }
                    if (jSONObject6.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                        c2.c = jSONObject6.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    }
                    pVar.f = c2;
                }
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject7 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_GIVE_CONSENT_BUTTON);
                    Context context4 = c0149b.a;
                    new JSONObject();
                    String string4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string4)) {
                        new JSONObject(string4);
                    }
                    pVar.g = D.a(jSONObject8);
                }
                if (jSONObject7.has(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON)) {
                    JSONObject jSONObject9 = jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_CANCEL_CONSENT_BUTTON);
                    Context context5 = c0149b.a;
                    new JSONObject();
                    String string5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string5)) {
                        new JSONObject(string5);
                    }
                    pVar.h = D.a(jSONObject9);
                }
            }
        } else {
            pVar = null;
        }
        Context context6 = this.c.a;
        o oVar = new o(context6);
        JSONObject jSONObjectH = new com.onetrust.otpublishers.headless.cmp.b(context6).h();
        if (jSONObjectH != null && jSONObjectH.has("ageGate")) {
            JSONObject jSONObject10 = jSONObjectH.getJSONObject("ageGate");
            jSONObject10.put("show", true);
            jSONObjectOptJSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.a(jSONObject10.optString(OTUXParamsKeys.OT_UX_LOGO_URL))) {
                jSONObject10.put("showLogo", true);
            }
            jSONObjectOptJSONObject2.put("prePrompt", jSONObject10);
        } else if (oVar.a.has("prompts")) {
            JSONObject jSONObject11 = oVar.a.getJSONObject("prompts");
            if (jSONObject11.has("ageGate")) {
                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("ageGate");
            }
        }
        p pVar2 = new p();
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("prePrompt") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("prePrompt")) != null) {
            if (jSONObjectOptJSONObject.has("show")) {
                pVar2.a = jSONObjectOptJSONObject.optString("show");
            }
            if (jSONObjectOptJSONObject.has("showLogo")) {
                pVar2.b = jSONObjectOptJSONObject.optBoolean("showLogo");
            }
            if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LOGO_URL)) {
                pVar2.c = jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_LOGO_URL);
            }
            if (jSONObjectOptJSONObject.has("titleText")) {
                C c3 = new C();
                if (jSONObjectOptJSONObject.has("titleText")) {
                    c3.e = jSONObjectOptJSONObject.getString("titleText");
                }
                pVar2.e = c3;
            }
            if (jSONObjectOptJSONObject.has("descriptionText")) {
                C c4 = new C();
                if (jSONObjectOptJSONObject.has("descriptionText")) {
                    c4.e = jSONObjectOptJSONObject.getString("descriptionText");
                }
                pVar2.f = c4;
            }
            if (jSONObjectOptJSONObject.has("primaryButtonText")) {
                pVar2.g = C0148a.a("primaryButtonText", jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject.has("secondaryButtonText")) {
                pVar2.h = C0148a.a("secondaryButtonText", jSONObjectOptJSONObject);
            }
        }
        this.b.getClass();
        if (pVar == null) {
            return pVar2;
        }
        pVar.c = pVar2.c;
        pVar.b = pVar2.b;
        String str = pVar.d;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            pVar.d = str;
        }
        pVar.e = f.a(pVar.e, pVar2.e);
        pVar.f = f.a(pVar.f, pVar2.f);
        pVar.g = f.a(pVar.g, pVar2.g);
        pVar.h = f.a(pVar.h, pVar2.h);
        return pVar;
    }
}
