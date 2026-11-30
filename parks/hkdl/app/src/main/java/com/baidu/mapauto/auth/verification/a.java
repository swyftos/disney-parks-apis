package com.baidu.mapauto.auth.verification;

import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import java.security.PrivateKey;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends com.baidu.mapauto.auth.base.a<com.baidu.mapauto.auth.proxy.a> {
    public a(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.proxy.a aVar) {
        super(i, authParam, aVar);
    }

    @Override // com.baidu.mapauto.auth.base.c
    public final boolean a(int i, AuthCore.AuthParam authParam, Object obj) {
        com.baidu.mapauto.auth.proxy.a aVar = (com.baidu.mapauto.auth.proxy.a) obj;
        LogUtil.getInstance().i("a", "开始检验设备");
        String strE = authParam.e();
        JSONObject jSONObject = aVar.a;
        if (!TextUtils.equals(strE, jSONObject == null ? null : jSONObject.optString("service"))) {
            LogUtil.getInstance().e("a", "校验签名失败: 服务名不一致");
            return false;
        }
        String strC = authParam.c();
        JSONObject jSONObject2 = aVar.a;
        if (!TextUtils.equals(strC, jSONObject2 == null ? null : jSONObject2.optString("channel"))) {
            LogUtil.getInstance().e("a", "校验签名失败: 渠道不一致");
            return false;
        }
        if (i == 0) {
            Object obj2 = authParam.get("private_key");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (TextUtils.isEmpty(str)) {
                LogUtil.getInstance().e("a", "校验签名失败: 本地私钥为空");
                return false;
            }
            PrivateKey privateKeyFrom16 = RSAUtil.getPrivateKeyFrom16(str);
            JSONObject jSONObject3 = aVar.a;
            byte[] bArrDecryptHexStringBySec = RSAUtil.decryptHexStringBySec(jSONObject3 == null ? null : jSONObject3.optString("ak"), privateKeyFrom16);
            JSONObject jSONObject4 = aVar.a;
            byte[] bArrDecryptHexStringBySec2 = RSAUtil.decryptHexStringBySec(jSONObject4 != null ? jSONObject4.optString("device_id") : null, privateKeyFrom16);
            if (bArrDecryptHexStringBySec == null) {
                LogUtil.getInstance().e("a", "校验签名失败: 解析 ak 失败");
                return false;
            }
            if (bArrDecryptHexStringBySec2 == null) {
                LogUtil.getInstance().e("a", "校验签名失败: 解析 deviceId 失败");
                return false;
            }
            if (!new String(bArrDecryptHexStringBySec).equals(authParam.b())) {
                LogUtil.getInstance().e("a", "校验签名失败: ak 不一致");
                return false;
            }
            if (!new String(bArrDecryptHexStringBySec2).equals(authParam.d())) {
                LogUtil.getInstance().e("a", "校验签名失败: deviceId 不一致");
                return false;
            }
        }
        LogUtil.getInstance().i("a", "设备校验通过");
        return true;
    }
}
