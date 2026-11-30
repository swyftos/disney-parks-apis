package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.c0;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPUIDataParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUIDataParser.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUIDataParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1042:1\n1#2:1043\n*E\n"})
public final class e {
    public final Context a;
    public final int b;

    public e(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }

    public static c0 c(Context context) {
        JSONArray jSONArray;
        int i;
        String str;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        c0 c0Var = new c0();
        SharedPreferences sharedPreferencesB = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER").b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        String string = sharedPreferencesB.getString("OT_CMP_UCP_DATA", "");
        if (string != null && string.length() != 0) {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("ucPurposesData")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("ucPurposesData");
                c0Var.f();
                if (jSONObject2.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(OTVendorListMode.GENERAL);
                    c0Var.e(jSONObject3.optString("pageHeader"));
                    c0Var.b(jSONObject3.optString("cpOptionsTitle"));
                }
                String str2 = "description";
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("description");
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                        c0Var.d().b("false");
                    } else {
                        c0Var.d().d(jSONObjectOptJSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                        c0Var.d().b("true");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                        c0Var.a().b("false");
                    } else {
                        c0Var.a().d(jSONObjectOptJSONObject2.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                        c0Var.a().b("true");
                    }
                }
                if (jSONObject2.has("purposes")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("purposes");
                    ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList = new ArrayList<>();
                    int length = jSONArray2.length();
                    int i3 = 0;
                    while (i3 < length) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
                        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> arrayList2 = new ArrayList<>();
                        com.onetrust.otpublishers.headless.UI.DataModels.c cVar = new com.onetrust.otpublishers.headless.UI.DataModels.c();
                        cVar.e(jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                        cVar.g(jSONObject5.optString("label"));
                        cVar.b(jSONObject5.optString(str2));
                        cVar.l(String.valueOf(jSONObject5.optInt("consentStatus")));
                        cVar.m(String.valueOf(jSONObject5.optInt("consentStatus")));
                        cVar.k(String.valueOf(jSONObject5.optInt("version")));
                        cVar.i(String.valueOf(jSONObject5.optLong("consentLifeSpan")));
                        if (jSONObject5.has("customPreferences")) {
                            JSONArray jSONArray3 = jSONObject5.getJSONArray("customPreferences");
                            int length2 = jSONArray3.length();
                            int i4 = 0;
                            while (i4 < length2) {
                                JSONObject jSONObject6 = jSONArray3.getJSONObject(i4);
                                JSONArray jSONArray4 = jSONArray2;
                                com.onetrust.otpublishers.headless.UI.DataModels.b bVar = new com.onetrust.otpublishers.headless.UI.DataModels.b();
                                int i5 = length;
                                bVar.c(jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                bVar.d(jSONObject6.optString("name"));
                                bVar.a(jSONObject6.optString(str2));
                                bVar.e(jSONObject6.optString("displayAs"));
                                cVar.m("OPT_IN");
                                jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                                if (jSONObject6.has("options")) {
                                    JSONArray jSONArray5 = jSONObject6.getJSONArray("options");
                                    ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList3 = new ArrayList<>();
                                    int length3 = jSONArray5.length();
                                    int i6 = 0;
                                    while (i6 < length3) {
                                        int i7 = length3;
                                        JSONObject jSONObject7 = jSONArray5.getJSONObject(i6);
                                        JSONArray jSONArray6 = jSONArray5;
                                        com.onetrust.otpublishers.headless.UI.DataModels.d dVar = new com.onetrust.otpublishers.headless.UI.DataModels.d();
                                        dVar.b(jSONObject7.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                        cVar.l(String.valueOf(jSONObject7.optInt("consentStatus")));
                                        dVar.g(String.valueOf(jSONObject7.optInt("consentStatus")));
                                        dVar.d(jSONObject7.optString("label"));
                                        dVar.e(String.valueOf(jSONObject7.optInt("order")));
                                        dVar.c(String.valueOf(jSONObject7.optBoolean("isDefault")));
                                        dVar.f(jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                        dVar.a(jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE));
                                        arrayList3.add(dVar);
                                        i6++;
                                        length3 = i7;
                                        jSONArray5 = jSONArray6;
                                    }
                                    bVar.b(arrayList3);
                                }
                                arrayList2.add(bVar);
                                i4++;
                                jSONArray2 = jSONArray4;
                                length = i5;
                                str2 = str2;
                                i3 = i3;
                                jSONArray3 = jSONArray3;
                            }
                            jSONArray = jSONArray2;
                            i = length;
                            str = str2;
                            i2 = i3;
                            cVar.c(arrayList2);
                        } else {
                            jSONArray = jSONArray2;
                            i = length;
                            str = str2;
                            i2 = i3;
                        }
                        arrayList.add(cVar);
                        c0Var.c(arrayList);
                        i3 = i2 + 1;
                        jSONArray2 = jSONArray;
                        length = i;
                        str2 = str;
                    }
                }
                OTLogger.c("OTCMP", "UCP Data : " + c0Var);
            }
        }
        return c0Var;
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.c a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("alwaysActiveLabel")) {
            return new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("alwaysActiveLabel");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        cVar.d = "true";
        cVar.e = jSONObject2.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        cVar.c = l.a(jSONObject2.getString("color"), this.b, jSONObject2.getString("colorDark"));
        cVar.a.b = jSONObject2.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        return cVar;
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.h b(String str, JSONObject jSONObject) throws JSONException {
        int i;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = new com.onetrust.otpublishers.headless.UI.UIProperty.h();
        boolean zHas = jSONObject.has(str);
        hVar.l = 8;
        if (zHas) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            hVar.l = 0;
            hVar.h = "true";
            if (jSONObject2.has("positionBeforePurpose")) {
                hVar.n = jSONObject2.getInt("positionBeforePurpose");
            }
            if (jSONObject2.has("positionAfterPurpose") && (i = jSONObject2.getInt("positionAfterPurpose")) != 0) {
                hVar.n = i + 10;
            }
            hVar.g = jSONObject2.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            String strA = l.a(jSONObject2.getString("color"), this.b, jSONObject2.getString("colorDark"));
            Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
            hVar.b = strA;
            String strA2 = l.a(jSONObject2.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.getString("textColorDark"));
            Intrinsics.checkNotNullExpressionValue(strA2, "getColorForMode(...)");
            hVar.c = strA2;
            hVar.f = jSONObject2.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            hVar.a.b = jSONObject2.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return hVar;
    }

    public final e0 d(JSONObject jSONObject, boolean z, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        String str;
        e0 e0Var = new e0();
        if (jSONObject.has("vendorListUIData") && (jSONObjectOptJSONObject = (jSONObject2 = jSONObject.getJSONObject("vendorListUIData")).optJSONObject("vendorDetailsUIData")) != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarK = k(OTUXParamsKeys.OT_UX_TITLE, jSONObjectOptJSONObject);
            if (z && aVar != null && (str = aVar.e) != null) {
                cVarK.e = str;
            }
            e0Var.e = cVarK;
            e0Var.f = k("description", jSONObjectOptJSONObject);
            e0Var.g = k("description", jSONObjectOptJSONObject);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarK2 = k("description", jSONObjectOptJSONObject);
            cVarK2.e = jSONObjectOptJSONObject.optString("consentToggleText");
            e0Var.h = cVarK2;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarK3 = k("description", jSONObjectOptJSONObject);
            cVarK3.e = jSONObjectOptJSONObject.optString("legitInterestToggleText");
            e0Var.i = cVarK3;
            e0Var.j = j("link", jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(OTVendorListMode.GENERAL);
            if (jSONObjectOptJSONObject2 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                e0Var.a = l.a(jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObjectOptJSONObject2.optString("backgroundColorDark"));
                e0Var.b = l.a(jSONObjectOptJSONObject2.optString("toggleActiveColor"), this.b, jSONObjectOptJSONObject2.optString("toggleActiveColorDark"));
                e0Var.c = l.a(jSONObjectOptJSONObject2.optString("toggleInactiveColor"), this.b, jSONObjectOptJSONObject2.optString("toggleInactiveColorDark"));
                String strOptString = jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
                if (strOptString != null && strOptString.length() != 0) {
                    l.a(jSONObjectOptJSONObject2.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObjectOptJSONObject2.optString("lineBreakColorDark"));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObjectOptJSONObject3 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject3);
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("backButton");
                    if (jSONObjectOptJSONObject4 != null) {
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject4);
                        e0Var.l = l(jSONObjectOptJSONObject4);
                    }
                }
            }
        }
        return e0Var;
    }

    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a e(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "pcResponseData");
        Intrinsics.checkNotNullParameter(jSONObject2, "categoryData");
        Intrinsics.checkNotNullParameter(aVar, "pcData");
        y yVar = new y();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pcUIData");
        if (jSONObjectOptJSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject3.has("backButton")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("backButton");
                Intrinsics.checkNotNull(jSONObject4);
                yVar.t = l(jSONObject4);
            }
            yVar.a = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
            yVar.c = l.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
            yVar.d = l.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
        }
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        if (jSONObjectOptJSONObject.has("purposeTree")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.getJSONObject("purposeTree").optJSONObject("styling");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("itemTitle");
                if (jSONObjectOptJSONObject3 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject3);
                    jSONObject6 = jSONObjectOptJSONObject3;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("itemDetailsLinks");
                if (jSONObjectOptJSONObject4 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject4);
                    jSONObject5 = jSONObjectOptJSONObject4;
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("itemDescription");
                if (jSONObjectOptJSONObject5 != null) {
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject5);
                    jSONObject7 = jSONObjectOptJSONObject5;
                }
                jSONObject8 = jSONObjectOptJSONObject2.optJSONObject("itemDetailsConsentCheckboxInfo");
                if (jSONObject8 == null) {
                    jSONObject8 = new JSONObject();
                } else {
                    Intrinsics.checkNotNull(jSONObject8);
                }
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM = m(jSONObject6);
            String strOptString = jSONObject2.optString("groupName");
            cVarM.e = strOptString;
            cVarM.a = aVar.k.z.a;
            yVar.k = cVarM;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM2 = m(jSONObject6);
            cVarM2.e = strOptString;
            yVar.l = cVarM2;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM3 = m(jSONObject7);
            String strOptString2 = jSONObject2.optString("groupDescription");
            String strOptString3 = jSONObject2.optString("descriptionLegal");
            if (strOptString3 != null && strOptString3.length() != 0) {
                strOptString2 = strOptString3;
            }
            cVarM3.e = strOptString2;
            yVar.m = cVarM3;
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObjectOptJSONObject6 != null && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject6.optJSONObject("backButton"))) {
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("backButton");
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject7, "optJSONObject(...)");
                yVar.t = l(jSONObjectOptJSONObject7);
            }
            Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
            yVar.p = a(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM4 = m(jSONObject7);
            if (jSONObjectOptJSONObject8 != null) {
                cVarM4.e = jSONObjectOptJSONObject8.optString("consentText");
            }
            yVar.n = cVarM4;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM5 = m(jSONObject7);
            if (jSONObjectOptJSONObject8 != null) {
                cVarM5.e = jSONObjectOptJSONObject8.optString("legitInterestText");
            }
            yVar.o = cVarM5;
        }
        if (jSONObjectOptJSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
            JSONObject jSONObject9 = jSONObjectOptJSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
            Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
            q qVarJ = j(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            q qVarJ2 = j(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            q qVarJ3 = j(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject9);
            String strOptString4 = jSONObject5.optString("sdkListText");
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = qVarJ.a;
            Intrinsics.checkNotNullExpressionValue(cVar, "getLinkTextProperty(...)");
            if (strOptString4 == null || strOptString4.length() == 0) {
                cVar.f = 8;
            } else {
                cVar.f = 0;
            }
            qVarJ.a.e = strOptString4;
            String strOptString5 = jSONObject5.optString("vendorListText");
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = qVarJ2.a;
            cVar2.e = strOptString5;
            Intrinsics.checkNotNullExpressionValue(cVar2, "getLinkTextProperty(...)");
            if (strOptString5 == null || strOptString5.length() == 0) {
                cVar2.f = 8;
            } else {
                cVar2.f = 0;
            }
            String strOptString6 = jSONObject5.optString(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = qVarJ3.a;
            cVar3.e = strOptString6;
            Intrinsics.checkNotNullExpressionValue(cVar3, "getLinkTextProperty(...)");
            if (strOptString6 == null || strOptString6.length() == 0) {
                cVar3.f = 8;
            } else {
                cVar3.f = 0;
            }
            yVar.q = qVarJ;
            yVar.r = qVarJ2;
            yVar.s = qVarJ3;
        }
        if (!z) {
            yVar.j = jSONObject8.optString("activeText");
            yVar.i = jSONObject8.optString("inActiveText");
            yVar.h = jSONObject8.optString("interactionChoiceText");
            yVar.g = jSONObject8.optString("subCategoryHeaderText");
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVarA = f.a(jSONObject2);
        String strOptString7 = jSONObject5.optString("position");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        Intrinsics.checkNotNullParameter(strOptString7, "<set-?>");
        bVarA.g = strOptString7;
        String strOptString8 = jSONObject5.optString("descriptionDetails");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        Intrinsics.checkNotNullParameter(strOptString8, "<set-?>");
        bVarA.b = strOptString8;
        String strOptString9 = jSONObject5.optString("generalVendorListText", "");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        Intrinsics.checkNotNullParameter(strOptString9, "<set-?>");
        bVarA.n = strOptString9;
        aVar.l = yVar;
        aVar.n = bVarA;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0382  */
    /* JADX WARN: Code duplicated, block: B:103:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:108:0x03db  */
    /* JADX WARN: Code duplicated, block: B:110:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0409  */
    /* JADX WARN: Code duplicated, block: B:115:0x0423  */
    /* JADX WARN: Code duplicated, block: B:117:0x0431  */
    /* JADX WARN: Code duplicated, block: B:120:0x043d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0449  */
    /* JADX WARN: Code duplicated, block: B:126:0x0457  */
    /* JADX WARN: Code duplicated, block: B:129:0x045e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0461  */
    /* JADX WARN: Code duplicated, block: B:134:0x0473 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0475  */
    /* JADX WARN: Code duplicated, block: B:136:0x047c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0487  */
    /* JADX WARN: Code duplicated, block: B:143:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:146:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0359  */
    /* JADX WARN: Code duplicated, block: B:98:0x0373  */
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a f(JSONObject jSONObject, boolean z) {
        String str;
        String str2;
        boolean z2;
        String strOptString;
        r rVar;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        String strOptString3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4;
        String strF;
        String strF2;
        String strF3;
        String strF4;
        JSONObject jSONObject2;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        Intrinsics.checkNotNullParameter(jSONObject, "pcResponseData");
        z zVar = new z();
        JSONObject jSONObject3 = new JSONObject();
        String str3 = "showOTLogo";
        String str4 = "consentText";
        String str5 = "";
        if (jSONObject.length() > 0) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("pcUIData");
            if (jSONObject4.has(OTVendorListMode.GENERAL)) {
                jSONObject3 = jSONObject4.getJSONObject(OTVendorListMode.GENERAL);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                zVar.a = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), this.b, jSONObject3.optString("backgroundColorDark"));
                zVar.c = l.a(jSONObject3.optString("toggleActiveColor"), this.b, jSONObject3.optString("toggleActiveColorDark"));
                zVar.d = l.a(jSONObject3.optString("toggleInactiveColor"), this.b, jSONObject3.optString("toggleInactiveColorDark"));
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR) && (strOptString7 = jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) != null && strOptString7.length() != 0) {
                    zVar.g = "true";
                    zVar.b = l.a(jSONObject3.optString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR), this.b, jSONObject3.optString("lineBreakColorDark"));
                }
                zVar.n = jSONObject3.optString("consentText");
                zVar.i = String.valueOf(jSONObject3.optBoolean("sdkLevelOptOutShow"));
                zVar.m = jSONObject3.optBoolean("useRTL");
                zVar.l = jSONObject3.optString("regionAriaLabel");
                JSONObject jSONObject5 = jSONObject4.getJSONObject("purposeTree").getJSONObject("styling");
                JSONObject jSONObject6 = jSONObject5.getJSONObject("headerTitle");
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                Intrinsics.checkNotNull(jSONObject6);
                h(jSONObject6, cVar);
                str2 = "sdkLevelOptOutShow";
                cVar.e = jSONObject6.getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                zVar.H = cVar;
                zVar.B = m(jSONObject6);
                zVar.D = m(jSONObject6);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                if (!jSONObject3.has("vendorsListLabel") || (strOptString6 = jSONObject3.optString("vendorsListLabel")) == null || strOptString6.length() == 0) {
                    cVar2.f = 8;
                } else {
                    h(jSONObject6, cVar2);
                    cVar2.e = jSONObject3.optString("vendorsListLabel");
                }
                zVar.T.a = cVar2;
                if (!jSONObject3.has("sdkListManageServicesLabel") || (strOptString5 = jSONObject3.optString("sdkListManageServicesLabel")) == null || strOptString5.length() == 0) {
                    str = "useRTL";
                } else {
                    if (jSONObject3.getBoolean("sdkListShow")) {
                        str = "useRTL";
                    } else {
                        str = "useRTL";
                        if (zVar.T.a.f == 0) {
                        }
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                    cVar3.e = jSONObject3.optString("sdkListManageServicesLabel");
                    h(jSONObject6, cVar3);
                    cVar3.d = "true";
                    zVar.K = cVar3;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                cVar4.e = jSONObject3.optString("sdkListLabel");
                if (jSONObject3.has("sdkListShow") && jSONObject3.optBoolean("sdkListShow")) {
                    h(jSONObject6, cVar4);
                } else {
                    cVar4.f = 8;
                }
                zVar.U.a = cVar4;
                zVar.j = jSONObject3.optBoolean(str3);
                zVar.r = jSONObject3.optString("clearButtonAnnouncement", "Filters cleared, no items selected");
                zVar.q = jSONObject3.optString("alphabeticFilterAriaLabel", "Filter <X> through <Y>");
                zVar.s = jSONObject3.optString("copyConfirmationAriaLabel", "Data copied to clipboard");
                zVar.y = jSONObject3.optString("openNewViewAriaLabel", "");
                zVar.c0 = jSONObject3.optString("pcLinkScreenReaderAriaLabel", "");
                zVar.d0 = jSONObject3.optString("linkRoleLabel", "");
                if (jSONObject5.has("alwaysActiveLabel")) {
                    Intrinsics.checkNotNull(jSONObject5);
                    zVar.J = a(jSONObject5);
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                    JSONObject jSONObject7 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                    Intrinsics.checkNotNull(jSONObject7);
                    zVar.z = k(OTUXParamsKeys.OT_UX_TITLE, jSONObject7);
                    zVar.A = k("description", jSONObject7);
                    zVar.G = k("description", jSONObject7);
                }
                if (jSONObject5.has("itemTitle")) {
                    JSONObject jSONObject8 = jSONObject5.getJSONObject("itemTitle");
                    Intrinsics.checkNotNull(jSONObject8);
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM = m(jSONObject8);
                    zVar.I = cVarM;
                    String str6 = cVarM.c;
                    if (str6 != null) {
                        zVar.h = str6;
                    }
                    if (jSONObject4.has("dsIdDetails")) {
                        zVar.X = "true";
                        JSONObject jSONObject9 = jSONObject4.getJSONObject("dsIdDetails");
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM2 = m(jSONObject8);
                        zVar.C = cVarM2;
                        cVarM2.e = jSONObject9.optString("dsidText");
                        zVar.E = m(jSONObject8);
                        zVar.F = m(jSONObject8);
                        zVar.B.e = jSONObject9.optString("titleText");
                        String strOptString8 = jSONObject9.optString("timestampTitleText");
                        if (strOptString8 == null || strOptString8.length() == 0) {
                            zVar.D.f = 8;
                            zVar.E.f = 8;
                        } else {
                            zVar.D.e = strOptString8;
                        }
                        zVar.a0 = jSONObject9.optBoolean("showDividerBar");
                        zVar.F.e = jSONObject9.optString("notYetConsentedText");
                        String strOptString9 = jSONObject9.optString("descriptionText");
                        if (strOptString9 == null || strOptString9.length() == 0) {
                            zVar.G.f = 8;
                        } else {
                            zVar.G.e = strOptString9;
                        }
                        zVar.V.b = jSONObject9.optString("copyButtonVoiceOverLabel");
                        Context context = this.a;
                        Intrinsics.checkNotNullParameter(context, "context");
                        long jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0005a.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER"));
                        zVar.E.e = jA != 0 ? com.onetrust.otpublishers.headless.Internal.d.c(jA, true, TimeZone.getDefault()) : jSONObject9.optString("notYetConsentedText");
                    } else {
                        zVar.C.f = 8;
                        zVar.E.f = 8;
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = zVar.F;
                        cVar5.f = 8;
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar6 = zVar.B;
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar7 = zVar.D;
                        cVar6.f = 8;
                        cVar7.f = 8;
                        cVar5.f = 8;
                        zVar.G.f = 8;
                        zVar.V.c = 8;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar8 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                    if (!jSONObject3.has("vendorsListLabel") || (strOptString4 = jSONObject3.optString("vendorsListLabel")) == null || strOptString4.length() == 0) {
                        cVar8.f = 8;
                    } else {
                        h(jSONObject8, cVar8);
                        cVar8.e = jSONObject3.optString("vendorsListLabel");
                    }
                    zVar.T.a = cVar8;
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar9 = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
                    cVar9.e = jSONObject3.optString("sdkListLabel");
                    if (jSONObject3.has("sdkListShow") && jSONObject3.optBoolean("sdkListShow")) {
                        h(jSONObject8, cVar9);
                    } else {
                        cVar9.f = 8;
                    }
                    zVar.U.a = cVar9;
                }
                Intrinsics.checkNotNull(jSONObject4);
                rVar = new r();
                if (jSONObject4.has("logo")) {
                    rVar.a = "true";
                    z2 = false;
                    rVar.d = 0;
                    JSONObject jSONObject10 = jSONObject4.getJSONObject("logo");
                    rVar.b = jSONObject10.optString("url", str5);
                    rVar.c = jSONObject10.optString("logoVoiceOverText", str5);
                } else {
                    z2 = false;
                    rVar.d = 8;
                }
                zVar.P = rVar;
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                    jSONObject2 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                    Intrinsics.checkNotNull(jSONObject2);
                    zVar.L = b(OTUXParamsKeys.OT_UX_ACCEPT_ALL, jSONObject2);
                    zVar.M = b(OTUXParamsKeys.OT_UX_REJECT_ALL, jSONObject2);
                    zVar.N = b("savePreferencesButton", jSONObject2);
                    zVar.O = i(jSONObject2);
                    if (jSONObject2.has("backButton")) {
                        JSONObject jSONObject11 = jSONObject2.getJSONObject("backButton");
                        Intrinsics.checkNotNull(jSONObject11);
                        zVar.b0 = l(jSONObject11);
                    }
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_LINKS)) {
                    JSONObject jSONObject12 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                    Intrinsics.checkNotNull(jSONObject12);
                    zVar.S = j(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject12);
                }
                if (!z) {
                    zOptBoolean = jSONObject3.optBoolean("buttonBorderShow");
                    if (jSONObject3.has("buttonFocusColor")) {
                        String strOptString10 = jSONObject3.optString("buttonFocusColor");
                        zVar.N.i = strOptString10;
                        zVar.L.i = strOptString10;
                        zVar.M.i = strOptString10;
                        zVar.O.i.i = strOptString10;
                    }
                    if (jSONObject3.has("buttonFocusTextColor")) {
                        strOptString3 = jSONObject3.optString("buttonFocusTextColor");
                        hVar = zVar.N;
                        hVar.j = strOptString3;
                        hVar2 = zVar.L;
                        hVar2.j = strOptString3;
                        hVar3 = zVar.M;
                        hVar3.j = strOptString3;
                        hVar4 = zVar.O.i;
                        hVar4.j = strOptString3;
                        if (zOptBoolean) {
                            hVar.k = strOptString3;
                            hVar2.k = strOptString3;
                            hVar3.k = strOptString3;
                            hVar4.k = strOptString3;
                            strF = hVar.f();
                            if (strF != null) {
                                zVar.N.d = strF;
                            }
                            strF2 = zVar.L.f();
                            if (strF2 != null) {
                                zVar.L.d = strF2;
                            }
                            strF3 = zVar.M.f();
                            if (strF3 != null) {
                                zVar.M.d = strF3;
                            }
                            strF4 = zVar.O.i.f();
                            if (strF4 != null) {
                                if (strF4.length() <= 0) {
                                    strF4 = null;
                                }
                                if (strF4 != null) {
                                    zVar.O.i.d = strF4;
                                }
                            }
                        }
                    }
                    jSONObjectOptJSONObject = jSONObject4.optJSONObject("filter");
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                        if (jSONObjectOptJSONObject != null) {
                            strOptString2 = jSONObjectOptJSONObject.optString("filterClearText");
                        } else {
                            strOptString2 = null;
                        }
                        zVar.w = strOptString2;
                    }
                    if (jSONObject4.has("menu")) {
                        JSONObject jSONObject13 = jSONObject4.getJSONObject("menu");
                        Intrinsics.checkNotNullExpressionValue(jSONObject13, "getJSONObject(...)");
                        s sVar = new s();
                        zVar.Q = sVar;
                        sVar.a = jSONObject13.optString("color");
                        zVar.Q.b = jSONObject13.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                        zVar.Q.c = jSONObject13.optString("focusColor");
                        zVar.Q.d = jSONObject13.optString("focusTextColor");
                        zVar.Q.e = jSONObject13.optString("activeColor");
                        zVar.Q.f = jSONObject13.optString("activeTextColor");
                    }
                    if (jSONObject3.has("iabVendorsLabel")) {
                        zVar.p = jSONObject3.optString("iabVendorsLabel");
                    }
                    if (jSONObject3.has("googleVendorsLabel")) {
                        zVar.o = jSONObject3.optString("googleVendorsLabel");
                    }
                    zVar.v = jSONObject3.optString("qrCodeAriaLabel", "QR Code Image");
                    zVar.u = jSONObject3.optString("headingAriaLabel", str5);
                    zVar.t = jSONObject3.optString("filterAriaLabel", "Filter");
                    zVar.x = jSONObject3.optString("selectedAriaLabel", "Selected");
                }
            } else {
                str = "useRTL";
                str2 = "sdkLevelOptOutShow";
                str4 = "consentText";
            }
            str5 = "";
            Intrinsics.checkNotNull(jSONObject4);
            rVar = new r();
            if (jSONObject4.has("logo")) {
                rVar.a = "true";
                z2 = false;
                rVar.d = 0;
                JSONObject jSONObject14 = jSONObject4.getJSONObject("logo");
                rVar.b = jSONObject14.optString("url", str5);
                rVar.c = jSONObject14.optString("logoVoiceOverText", str5);
            } else {
                z2 = false;
                rVar.d = 8;
            }
            zVar.P = rVar;
            if (jSONObject4.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                jSONObject2 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                Intrinsics.checkNotNull(jSONObject2);
                zVar.L = b(OTUXParamsKeys.OT_UX_ACCEPT_ALL, jSONObject2);
                zVar.M = b(OTUXParamsKeys.OT_UX_REJECT_ALL, jSONObject2);
                zVar.N = b("savePreferencesButton", jSONObject2);
                zVar.O = i(jSONObject2);
                if (jSONObject2.has("backButton")) {
                    JSONObject jSONObject15 = jSONObject2.getJSONObject("backButton");
                    Intrinsics.checkNotNull(jSONObject15);
                    zVar.b0 = l(jSONObject15);
                }
            }
            if (jSONObject4.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject16 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                Intrinsics.checkNotNull(jSONObject16);
                zVar.S = j(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK, jSONObject16);
            }
            if (!z) {
                zOptBoolean = jSONObject3.optBoolean("buttonBorderShow");
                if (jSONObject3.has("buttonFocusColor")) {
                    String strOptString11 = jSONObject3.optString("buttonFocusColor");
                    zVar.N.i = strOptString11;
                    zVar.L.i = strOptString11;
                    zVar.M.i = strOptString11;
                    zVar.O.i.i = strOptString11;
                }
                if (jSONObject3.has("buttonFocusTextColor")) {
                    strOptString3 = jSONObject3.optString("buttonFocusTextColor");
                    hVar = zVar.N;
                    hVar.j = strOptString3;
                    hVar2 = zVar.L;
                    hVar2.j = strOptString3;
                    hVar3 = zVar.M;
                    hVar3.j = strOptString3;
                    hVar4 = zVar.O.i;
                    hVar4.j = strOptString3;
                    if (zOptBoolean) {
                        hVar.k = strOptString3;
                        hVar2.k = strOptString3;
                        hVar3.k = strOptString3;
                        hVar4.k = strOptString3;
                        strF = hVar.f();
                        if (strF != null) {
                            zVar.N.d = strF;
                        }
                        strF2 = zVar.L.f();
                        if (strF2 != null) {
                            zVar.L.d = strF2;
                        }
                        strF3 = zVar.M.f();
                        if (strF3 != null) {
                            zVar.M.d = strF3;
                        }
                        strF4 = zVar.O.i.f();
                        if (strF4 != null) {
                            if (strF4.length() <= 0) {
                                strF4 = null;
                            }
                            if (strF4 != null) {
                                zVar.O.i.d = strF4;
                            }
                        }
                    }
                }
                jSONObjectOptJSONObject = jSONObject4.optJSONObject("filter");
                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                    if (jSONObjectOptJSONObject != null) {
                        strOptString2 = jSONObjectOptJSONObject.optString("filterClearText");
                    } else {
                        strOptString2 = null;
                    }
                    zVar.w = strOptString2;
                }
                if (jSONObject4.has("menu")) {
                    JSONObject jSONObject17 = jSONObject4.getJSONObject("menu");
                    Intrinsics.checkNotNullExpressionValue(jSONObject17, "getJSONObject(...)");
                    s sVar2 = new s();
                    zVar.Q = sVar2;
                    sVar2.a = jSONObject17.optString("color");
                    zVar.Q.b = jSONObject17.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    zVar.Q.c = jSONObject17.optString("focusColor");
                    zVar.Q.d = jSONObject17.optString("focusTextColor");
                    zVar.Q.e = jSONObject17.optString("activeColor");
                    zVar.Q.f = jSONObject17.optString("activeTextColor");
                }
                if (jSONObject3.has("iabVendorsLabel")) {
                    zVar.p = jSONObject3.optString("iabVendorsLabel");
                }
                if (jSONObject3.has("googleVendorsLabel")) {
                    zVar.o = jSONObject3.optString("googleVendorsLabel");
                }
                zVar.v = jSONObject3.optString("qrCodeAriaLabel", "QR Code Image");
                zVar.u = jSONObject3.optString("headingAriaLabel", str5);
                zVar.t = jSONObject3.optString("filterAriaLabel", "Filter");
                zVar.x = jSONObject3.optString("selectedAriaLabel", "Selected");
            }
        } else {
            str3 = str3;
            str = "useRTL";
            str2 = "sdkLevelOptOutShow";
            str4 = "consentText";
            str5 = "";
            z2 = false;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("appConfig");
        boolean zOptBoolean2 = jSONObject3.optBoolean(str);
        String strOptString12 = jSONObject3.optString(str4);
        String strOptString13 = jSONObject3.optString("legitInterestText");
        String strOptString14 = jSONObject3.optString("illustrationsTitleText");
        String strOptString15 = jSONObject3.optString("allowAllConsentText");
        boolean zOptBoolean3 = jSONObject3.optBoolean(str3);
        String strOptString16 = jSONObject3.optString("sdkListLabel");
        boolean zOptBoolean4 = jSONObject3.optBoolean(str2);
        boolean zOptBoolean5 = jSONObject3.optBoolean("buttonBorderShow");
        if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("templateType", str5)) != null && StringsKt.equals(strOptString, "IAB2V2", true)) {
            z2 = true;
        }
        return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.a(zOptBoolean2, z2, strOptString12, strOptString13, strOptString14, strOptString15, zOptBoolean4, strOptString16, zOptBoolean5, zOptBoolean3, zVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c g() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
        if (string2 != null && string2.length() != 0) {
            JSONObject jSONObject = new JSONObject(string2);
            e0 e0VarD = d(jSONObject, false, null);
            if (jSONObject.has("vendorListUIData")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("vendorListUIData");
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("vendorDetailsUIData");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("appConfig");
                JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject, "<this>");
                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject3, "generalData");
                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject2, "appConfigData");
                    Intrinsics.checkNotNullParameter(e0VarD, "vendorDetailsUIProperty");
                    boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("useRTL");
                    String strOptString = jSONObjectOptJSONObject.optString("consentPurposes");
                    String strOptString2 = jSONObjectOptJSONObject.optString("legitimateInterestPurposesText");
                    String strOptString3 = jSONObjectOptJSONObject.optString("features");
                    String strOptString4 = jSONObjectOptJSONObject.optString("specialFeatures");
                    String strOptString5 = jSONObjectOptJSONObject.optString("specialPurposes");
                    String strOptString6 = jSONObjectOptJSONObject.optString("lifespan");
                    String strOptString7 = jSONObjectOptJSONObject.optString("lifespanDay");
                    String strOptString8 = jSONObjectOptJSONObject.optString("lifespanDays");
                    String strOptString9 = jSONObjectOptJSONObject.optString("lifespanMonth");
                    String strOptString10 = jSONObjectOptJSONObject.optString("lifespanMonths");
                    return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.c(zOptBoolean, StringsKt.equals(jSONObjectOptJSONObject2.optString("templateType", ""), "IAB2V2", true), jSONObjectOptJSONObject.optString("vendorsPolicyText"), jSONObjectOptJSONObject.optString("legIntClaimPolicyText"), strOptString, strOptString2, strOptString5, strOptString4, strOptString3, strOptString6, strOptString7, strOptString8, strOptString9, strOptString10, jSONObjectOptJSONObject.optString("disclosureTitle"), jSONObjectOptJSONObject.optString("nonCookieUsageText"), jSONObjectOptJSONObject.optString("storagePurposes"), jSONObjectOptJSONObject.optString("storageDomain"), jSONObjectOptJSONObject.optString("storageIdentifierText"), jSONObjectOptJSONObject.optString("storageIdentifierType"), jSONObjectOptJSONObject.optString("dataRetentionText"), jSONObjectOptJSONObject.optString("dataDeclarationText"), jSONObjectOptJSONObject.optString("dataStdRetentionText"), jSONObjectOptJSONObject.optString("domainsUsed"), jSONObjectOptJSONObject.optString("domainUse"), jSONObjectOptJSONObject.optString("sdkListText"), jSONObjectOptJSONObject3.optString("generalVendorsPolicyText"), jSONObjectOptJSONObject3.optBoolean("showTogglesForGeneralVendors", false), e0VarD);
                }
            }
        }
        return null;
    }

    public final void h(JSONObject jSONObject, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "headerTitleData");
        Intrinsics.checkNotNullParameter(cVar, "labelProperty");
        String strA = l.a(jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject.getString("textColorDark"));
        Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
        cVar.c = strA;
        cVar.d = String.valueOf(jSONObject.optBoolean("show"));
        cVar.b = m.g(jSONObject.getString("textAlign"));
        cVar.a.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.i i(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "buttonData");
        Intrinsics.checkNotNullParameter(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "keyName");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = new com.onetrust.otpublishers.headless.UI.UIProperty.i();
        iVar.d = "true";
        if (!jSONObject.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
            iVar.f = 8;
            iVar.i.b(8);
            iVar.h.c = 8;
            return iVar;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        boolean zOptBoolean = jSONObject2.optBoolean("showText");
        boolean zOptBoolean2 = jSONObject2.optBoolean("showAsLink");
        if (!zOptBoolean) {
            o oVar = new o();
            oVar.c = 0;
            iVar.i.b(8);
            oVar.a = l.a(jSONObject2.optString("imgcolor"), this.b, jSONObject2.optString("imgcolorDark"));
            oVar.b = jSONObject2.optString("closeBtnVoiceOverText");
            iVar.h = oVar;
            return iVar;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = new com.onetrust.otpublishers.headless.UI.UIProperty.h();
        hVar.g = jSONObject2.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        hVar.c = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
        hVar.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        if (zOptBoolean2) {
            iVar.g = true;
            hVar.l = 8;
            iVar.d = "false";
        } else {
            hVar.b = l.a(jSONObject2.optString("color"), this.b, jSONObject2.optString("colorDark"));
            hVar.f = jSONObject2.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        iVar.i = hVar;
        iVar.h.c = 8;
        return iVar;
    }

    public final q j(String str, JSONObject jSONObject) {
        q qVar = new q();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
            qVar.c = 8;
            qVar.a.f = 8;
            return qVar;
        }
        qVar.d = "true";
        qVar.c = 0;
        qVar.b = jSONObjectOptJSONObject.optString("url");
        qVar.e = jSONObjectOptJSONObject.optString("linkVoiceOverText");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        cVar.e = jSONObjectOptJSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        cVar.c = l.a(jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObjectOptJSONObject.optString("textColorDark"));
        cVar.b = m.g(jSONObjectOptJSONObject.optString("textAlign"));
        cVar.a.b = jSONObjectOptJSONObject.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        qVar.a = cVar;
        return qVar;
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.c k(String str, JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        boolean zHas = jSONObject.has(str);
        cVar.d = String.valueOf(zHas);
        if (zHas) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            cVar.f = 0;
            cVar.e = jSONObject2.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            cVar.a.b = jSONObject2.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            String strA = l.a(jSONObject2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject2.optString("textColorDark"));
            Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
            cVar.c = strA;
            cVar.b = m.g(jSONObject2.optString("textAlign"));
        }
        return cVar;
    }

    public final o l(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "backBtnData");
        o oVar = new o();
        oVar.a = l.a(jSONObject.optString("color"), this.b, jSONObject.optString("colorDark"));
        oVar.b = jSONObject.optString("backBtnVoiceOverText");
        return oVar;
    }

    public final com.onetrust.otpublishers.headless.UI.UIProperty.c m(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "itemTitleData");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        String strA = l.a(jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR), this.b, jSONObject.getString("textColorDark"));
        Intrinsics.checkNotNullExpressionValue(strA, "getColorForMode(...)");
        cVar.c = strA;
        cVar.b = m.g(jSONObject.getString("textAlign"));
        cVar.a.b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        return cVar;
    }
}
