package com.baidu.mapauto.auth.process;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.base.d;
import com.baidu.mapauto.auth.constant.ErrorCode;
import com.baidu.mapauto.auth.util.AESGCMPKCS5PaddingUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.baidu.mshield.x6.EngineImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class a extends BaseLicenseAuthDataStandardProcess<com.baidu.mapauto.auth.proxy.b, com.baidu.mapauto.auth.proxy.a> {
    public final com.baidu.mapauto.auth.data.license.impl.a b;
    public final com.baidu.mapauto.auth.data.license.impl.b c;

    public a(int i, com.baidu.mapauto.auth.data.license.impl.a aVar, com.baidu.mapauto.auth.data.license.impl.b bVar) {
        super(i);
        this.b = aVar;
        this.c = bVar;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final com.baidu.mapauto.auth.base.b a(String str) {
        return new com.baidu.mapauto.auth.proxy.b(str);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final com.baidu.mapauto.auth.net.b c(AuthCore.AuthParam authParam) throws Exception {
        com.baidu.mapauto.auth.data.license.impl.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        String strB = authParam.b();
        String strC = authParam.c();
        String strE = authParam.e();
        Object obj = authParam.get("public_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = authParam.get("function_name");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        String strD = authParam.d();
        Object obj3 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_OS_VERSION);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_MODEL);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_MODE);
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_APP_VERSION);
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        Object obj7 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_CUID);
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = authParam.get("sdk_version_name");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        int iIntValue = authParam.get("need_active") == null ? 1 : ((Integer) authParam.get("need_active")).intValue();
        authParam.get("sdk_version_code");
        com.baidu.mapauto.auth.net.base.a aVar2 = aVar.a;
        if (aVar2 != null) {
            HashMap map = new HashMap(13);
            PublicKey publicKeyFromPemString = RSAUtil.getPublicKeyFromPemString("MIIBCgKCAQEAz4ZBbWFih8n59i6cwKDW9aBQqMstCa0LgmkArRZ2WZgDLXFo9BBZAmcLqdgDUzm8yV7fB8isBDruyC3ADKSvWyJt5xQBGFiMkuEKvvnmbT4WEotwUu9Id3Xt0tPzefSixulhQ4UcaBNzPs2bU+1pphbsr2Rv4PdpMs66jZ8r5UF4H6fwAQwqRmhTKhSvkLvkhQ1nyxel/98nszHZRgKXTLv1EPafr290WJo24G+f6kEvGfK+gN87WCat8ftRZL7zeZSNLMDA5oqfjRKMZYg9eg6k0JWnAqUcY1MsLrQw7tFPkLlEVpd8rigfq0zPNZRrf1xdTCcnofpGD+WAH2nTIwIDAQAB", false);
            if (publicKeyFromPemString != null) {
                map.put("ak", RSAUtil.encryptToHexStringPub(strB, publicKeyFromPemString));
                map.put("channel", strC);
                map.put("service_name", strE);
                map.put("pk", str);
                map.put("device_id", RSAUtil.encryptToHexStringPub(strD, publicKeyFromPemString));
                if (!TextUtils.isEmpty(str2)) {
                    map.put("function_name", str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    map.put("os_version", str3);
                }
                if (!TextUtils.isEmpty(str5)) {
                    map.put("mode", str5);
                }
                if (!TextUtils.isEmpty(str4)) {
                    map.put("model", str4);
                }
                if (!TextUtils.isEmpty(str6)) {
                    map.put("app_version", str6);
                }
                if (!TextUtils.isEmpty(str7)) {
                    map.put(EngineImpl.KEY_CUID, str7);
                }
                if (!TextUtils.isEmpty(str8)) {
                    map.put("sdk_version", str8);
                }
                map.put("need_active", Integer.valueOf(iIntValue));
                return ((com.baidu.mapauto.auth.net.a) aVar2).a("/license/device/file", map);
            }
        }
        return null;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final void a(AuthCore.AuthParam authParam, com.baidu.mapauto.auth.base.b bVar) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        com.baidu.mapauto.auth.proxy.b bVar2 = (com.baidu.mapauto.auth.proxy.b) bVar;
        JSONObject jSONObject = bVar2.b;
        JSONArray jSONArrayOptJSONArray = jSONObject == null ? null : jSONObject.optJSONArray("file");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            JSONObject jSONObject2 = bVar2.b;
            JSONArray jSONArrayOptJSONArray2 = jSONObject2 == null ? null : jSONObject2.optJSONArray("errors");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            int length = jSONArrayOptJSONArray2.length();
            if (length == 1) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0);
                Integer numValueOf = jSONObjectOptJSONObject == null ? null : Integer.valueOf(jSONObjectOptJSONObject.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE));
                if (numValueOf == null || numValueOf.intValue() == 0) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("error_msg") : null;
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "没有权限";
                }
                throw new BaseLicenseAuthDataStandardProcess.ProcessException(numValueOf.intValue(), strOptString);
            }
            if (length > 1) {
                Object obj = authParam.get("function_name");
                if (TextUtils.isEmpty(obj instanceof String ? (String) obj : null)) {
                    HashMap map = new HashMap();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i);
                        map.put(jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("function"), jSONObjectOptJSONObject2 == null ? null : Integer.valueOf(jSONObjectOptJSONObject2.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE)));
                    }
                    BaseLicenseAuthDataStandardProcess.ProcessException processException = new BaseLicenseAuthDataStandardProcess.ProcessException(ErrorCode.CODE_MULTI_FUNC_ERROR, "所申请一个或多个LICENSE授权错误");
                    processException.setErrors(map);
                    throw processException;
                }
            }
        }
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final String b(AuthCore.AuthParam authParam) {
        d dVar;
        com.baidu.mapauto.auth.data.license.impl.b bVar = this.c;
        if (bVar == null) {
            return null;
        }
        String strE = authParam.e();
        if (TextUtils.isEmpty(bVar.b) || (dVar = bVar.a) == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("license_file");
        if (!TextUtils.isEmpty(strE)) {
            sb.append("_");
            sb.append(strE);
        }
        if (!TextUtils.isEmpty(null)) {
            sb.append("_");
            sb.append((String) null);
        }
        String string = sb.toString();
        SharedPreferences sharedPreferences = ((com.baidu.mapauto.auth.store.a) dVar).a;
        return AESGCMPKCS5PaddingUtil.decrypt(sharedPreferences != null ? sharedPreferences.getString(string, "") : "", bVar.b);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final ArrayList a(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.base.b bVar) {
        JSONObject jSONObject = ((com.baidu.mapauto.auth.proxy.b) bVar).b;
        JSONArray jSONArrayOptJSONArray = jSONObject == null ? null : jSONObject.optJSONArray("file");
        if (jSONArrayOptJSONArray == null) {
            return new ArrayList(0);
        }
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList((length * 2) + 1);
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                com.baidu.mapauto.auth.proxy.a aVar = new com.baidu.mapauto.auth.proxy.a(jSONObjectOptJSONObject);
                arrayList.add(new com.baidu.mapauto.auth.verification.a(i, authParam, aVar));
                arrayList.add(new com.baidu.mapauto.auth.verification.b(i, authParam, aVar));
            }
        }
        return arrayList;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final HashMap a(com.baidu.mapauto.auth.base.b bVar) {
        JSONObject jSONObject = ((com.baidu.mapauto.auth.proxy.b) bVar).b;
        JSONArray jSONArrayOptJSONArray = jSONObject == null ? null : jSONObject.optJSONArray("file");
        if (jSONArrayOptJSONArray == null) {
            return new HashMap(0);
        }
        int length = jSONArrayOptJSONArray.length();
        HashMap map = new HashMap(length);
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optString("function");
            Integer numValueOf = jSONObjectOptJSONObject == null ? null : Integer.valueOf(jSONObjectOptJSONObject.optInt("status"));
            if (!TextUtils.isEmpty(strOptString) && numValueOf != null) {
                map.put(strOptString, Integer.valueOf(numValueOf.intValue() == 0 ? 0 : 1));
            }
        }
        return map;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean b(AuthCore.AuthParam authParam, com.baidu.mapauto.auth.proxy.b bVar) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        boolean z;
        JSONObject jSONObject2;
        d dVar;
        com.baidu.mapauto.auth.data.license.impl.b bVar2 = this.c;
        if (bVar2 == null) {
            return false;
        }
        String strE = authParam.e();
        String strDecrypt = "";
        if (!TextUtils.isEmpty(bVar2.b) && (dVar = bVar2.a) != null) {
            StringBuilder sb = new StringBuilder("license_file");
            if (!TextUtils.isEmpty(strE)) {
                sb.append("_");
                sb.append(strE);
            }
            if (!TextUtils.isEmpty(null)) {
                sb.append("_");
                sb.append((String) null);
            }
            String string = sb.toString();
            SharedPreferences sharedPreferences = ((com.baidu.mapauto.auth.store.a) dVar).a;
            strDecrypt = AESGCMPKCS5PaddingUtil.decrypt(sharedPreferences != null ? sharedPreferences.getString(string, "") : "", bVar2.b);
        }
        if (strDecrypt != null) {
            try {
                jSONObject = new JSONObject(strDecrypt);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            JSONObject jSONObject3 = bVar.b;
            if (jSONObject3 != null && jSONObject != null && (jSONArrayOptJSONArray = jSONObject3.optJSONArray("file")) != null && jSONArrayOptJSONArray.length() > 0 && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("file")) != null && jSONArrayOptJSONArray2.length() > 0) {
                try {
                    JSONObject jSONObject4 = bVar.b;
                    try {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                            String strOptString = jSONArrayOptJSONArray2.getJSONObject(i).optString("function");
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    z = false;
                                    jSONObject2 = null;
                                    break;
                                }
                                if (!jSONArrayOptJSONArray.getJSONObject(i2).optString("function").equals(strOptString)) {
                                    jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                                    z = true;
                                    break;
                                }
                                i2++;
                            }
                            if (z && jSONObject2 != null) {
                                jSONArrayOptJSONArray.put(jSONObject2);
                            }
                        }
                    } catch (JSONException unused2) {
                    }
                    jSONObject4.put("file", jSONArrayOptJSONArray);
                    JSONObject jSONObject5 = bVar.b;
                    bVar.a = jSONObject5 == null ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5);
                } catch (JSONException unused3) {
                }
            }
        }
        String strE2 = authParam.e();
        String strEncrypt = bVar.a;
        if (TextUtils.isEmpty(bVar2.b) || bVar2.a == null) {
            return false;
        }
        if (!TextUtils.isEmpty(strEncrypt)) {
            strEncrypt = AESGCMPKCS5PaddingUtil.encrypt(strEncrypt, bVar2.b);
        }
        d dVar2 = bVar2.a;
        StringBuilder sb2 = new StringBuilder("license_file");
        if (!TextUtils.isEmpty(strE2)) {
            sb2.append("_");
            sb2.append(strE2);
        }
        if (!TextUtils.isEmpty(null)) {
            sb2.append("_");
            sb2.append((String) null);
        }
        String string2 = sb2.toString();
        SharedPreferences.Editor editor = ((com.baidu.mapauto.auth.store.a) dVar2).b;
        if (editor == null) {
            return false;
        }
        return editor.putString(string2, strEncrypt).commit();
    }
}
