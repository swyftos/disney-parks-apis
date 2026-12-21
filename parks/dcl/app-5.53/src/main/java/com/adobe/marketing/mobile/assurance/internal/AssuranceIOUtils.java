package com.adobe.marketing.mobile.assurance.internal;

import android.content.Context;
import android.content.res.XmlResourceParser;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.IOException;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class AssuranceIOUtils {
    private static final String LOG_TAG = "AssuranceIOUtils";

    private AssuranceIOUtils() {
    }

    static JSONObject parseXMLResourceFileToJson(String str) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
                if (applicationContext == null) {
                    return new JSONObject();
                }
                XmlResourceParser xmlResourceParserOpenXmlResourceParser = applicationContext.createPackageContext(applicationContext.getPackageName(), 0).getAssets().openXmlResourceParser(str);
                xmlResourceParserOpenXmlResourceParser.next();
                JSONObject jSONObjectConvertXMLToJSON = convertXMLToJSON(xmlResourceParserOpenXmlResourceParser);
                xmlResourceParserOpenXmlResourceParser.close();
                return jSONObjectConvertXMLToJSON;
            } catch (Exception e) {
                Log.debug("Assurance", "Failed to create parse %s file. Error: %s", str, e.getMessage());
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

    static JSONObject convertXMLToJSON(XmlPullParser xmlPullParser) throws XmlPullParserException, JSONException, IOException {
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
                if (jSONObject3.has(xmlPullParser.getName())) {
                    if (jSONObject3.get(xmlPullParser.getName()) instanceof JSONArray) {
                        ((JSONArray) jSONObject3.get(xmlPullParser.getName())).put(jSONObject2);
                    } else {
                        JSONObject jSONObject4 = (JSONObject) jSONObject3.get(xmlPullParser.getName());
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject4).put(jSONObject2);
                        jSONObject3.put(xmlPullParser.getName(), jSONArray);
                    }
                } else {
                    jSONObject3.put(xmlPullParser.getName(), jSONObject2);
                }
                xmlPullParser.next();
            } else if (eventType == 4) {
                JSONObject jSONObject5 = (JSONObject) stack.peek();
                String strTrim = xmlPullParser.getText().trim();
                if (!StringUtils.isNullOrEmpty(strTrim)) {
                    jSONObject5.put(MessagingConstants.ContentCard.UIKeys.CONTENT, strTrim);
                }
                xmlPullParser.next();
            }
        }
        return (JSONObject) stack.pop();
    }
}
