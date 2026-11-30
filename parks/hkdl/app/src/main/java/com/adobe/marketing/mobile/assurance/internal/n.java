package com.adobe.marketing.mobile.assurance.internal;

import android.content.Context;
import android.content.res.XmlResourceParser;
import java.io.IOException;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class n {
    static JSONObject a(XmlPullParser xmlPullParser) throws XmlPullParserException, JSONException, IOException {
        Stack stack = new Stack();
        while (xmlPullParser.getEventType() != 1) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 0) {
                stack.add(new JSONObject());
                xmlPullParser.next();
            } else if (eventType == 2) {
                JSONObject jSONObject = new JSONObject();
                int attributeCount = xmlPullParser.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    jSONObject.put(xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                }
                stack.push(jSONObject);
                xmlPullParser.next();
            } else if (eventType == 3) {
                JSONObject jSONObject2 = (JSONObject) stack.pop();
                JSONObject jSONObject3 = (JSONObject) stack.peek();
                if (!jSONObject3.has(xmlPullParser.getName())) {
                    jSONObject3.put(xmlPullParser.getName(), jSONObject2);
                } else if (jSONObject3.get(xmlPullParser.getName()) instanceof JSONArray) {
                    ((JSONArray) jSONObject3.get(xmlPullParser.getName())).put(jSONObject2);
                } else {
                    JSONObject jSONObject4 = (JSONObject) jSONObject3.get(xmlPullParser.getName());
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject4).put(jSONObject2);
                    jSONObject3.put(xmlPullParser.getName(), jSONArray);
                }
                xmlPullParser.next();
            } else if (eventType == 4) {
                JSONObject jSONObject5 = (JSONObject) stack.peek();
                String strTrim = xmlPullParser.getText().trim();
                if (!td.m.a(strTrim)) {
                    jSONObject5.put("content", strTrim);
                }
                xmlPullParser.next();
            }
        }
        return (JSONObject) stack.pop();
    }

    static JSONObject b(String str) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                Context applicationContext = ed.k0.f().a().getApplicationContext();
                if (applicationContext == null) {
                    return new JSONObject();
                }
                XmlResourceParser xmlResourceParserOpenXmlResourceParser = applicationContext.createPackageContext(applicationContext.getPackageName(), 0).getAssets().openXmlResourceParser(str);
                xmlResourceParserOpenXmlResourceParser.next();
                JSONObject jSONObjectA = a(xmlResourceParserOpenXmlResourceParser);
                xmlResourceParserOpenXmlResourceParser.close();
                return jSONObjectA;
            } catch (Exception e) {
                ed.t.a("Assurance", "Failed to create parse %s file. Error: %s", str, e.getMessage());
                if (0 != 0) {
                    xmlResourceParser.close();
                }
                return new JSONObject();
            }
        } catch (Throwable th) {
            if (0 != 0) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
