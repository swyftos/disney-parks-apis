package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00060"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/AliAuthInfoModel;", "", "apiname", "", "app_name", "auth_type", "biz_type", "method", "product_id", "scope", "sign_type", "pid", ZootopiaConstants.KEY_ZOOTOPIA_APP_ID, "target_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiname", "()Ljava/lang/String;", "getApp_name", "getAuth_type", "getBiz_type", "getMethod", "getProduct_id", "getScope", "getSign_type", "getPid", "getApp_id", "getTarget_id", "toQueryString", "sign", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AliAuthInfoModel {
    private final String apiname;
    private final String app_id;
    private final String app_name;
    private final String auth_type;
    private final String biz_type;
    private final String method;
    private final String pid;
    private final String product_id;
    private final String scope;
    private final String sign_type;
    private final String target_id;

    public AliAuthInfoModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.apiname = str;
        this.app_name = str2;
        this.auth_type = str3;
        this.biz_type = str4;
        this.method = str5;
        this.product_id = str6;
        this.scope = str7;
        this.sign_type = str8;
        this.pid = str9;
        this.app_id = str10;
        this.target_id = str11;
    }

    public /* synthetic */ AliAuthInfoModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "com.alipay.account.auth" : str, (i & 2) != 0 ? "mc" : str2, (i & 4) != 0 ? "AUTHACCOUNT" : str3, (i & 8) != 0 ? "openservice" : str4, (i & 16) != 0 ? "alipay.open.auth.sdk.code.get" : str5, (i & 32) != 0 ? "APP_FAST_LOGIN" : str6, (i & 64) != 0 ? "kuaijie" : str7, (i & 128) != 0 ? "RSA2" : str8, str9, str10, str11);
    }

    public static /* synthetic */ AliAuthInfoModel copy$default(AliAuthInfoModel aliAuthInfoModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aliAuthInfoModel.apiname;
        }
        if ((i & 2) != 0) {
            str2 = aliAuthInfoModel.app_name;
        }
        if ((i & 4) != 0) {
            str3 = aliAuthInfoModel.auth_type;
        }
        if ((i & 8) != 0) {
            str4 = aliAuthInfoModel.biz_type;
        }
        if ((i & 16) != 0) {
            str5 = aliAuthInfoModel.method;
        }
        if ((i & 32) != 0) {
            str6 = aliAuthInfoModel.product_id;
        }
        if ((i & 64) != 0) {
            str7 = aliAuthInfoModel.scope;
        }
        if ((i & 128) != 0) {
            str8 = aliAuthInfoModel.sign_type;
        }
        if ((i & 256) != 0) {
            str9 = aliAuthInfoModel.pid;
        }
        if ((i & 512) != 0) {
            str10 = aliAuthInfoModel.app_id;
        }
        if ((i & 1024) != 0) {
            str11 = aliAuthInfoModel.target_id;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return aliAuthInfoModel.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiname() {
        return this.apiname;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getApp_id() {
        return this.app_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTarget_id() {
        return this.target_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApp_name() {
        return this.app_name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuth_type() {
        return this.auth_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBiz_type() {
        return this.biz_type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProduct_id() {
        return this.product_id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSign_type() {
        return this.sign_type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPid() {
        return this.pid;
    }

    public final AliAuthInfoModel copy(String apiname, String app_name, String auth_type, String biz_type, String method, String product_id, String scope, String sign_type, String pid, String app_id, String target_id) {
        return new AliAuthInfoModel(apiname, app_name, auth_type, biz_type, method, product_id, scope, sign_type, pid, app_id, target_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AliAuthInfoModel)) {
            return false;
        }
        AliAuthInfoModel aliAuthInfoModel = (AliAuthInfoModel) other;
        return Intrinsics.areEqual(this.apiname, aliAuthInfoModel.apiname) && Intrinsics.areEqual(this.app_name, aliAuthInfoModel.app_name) && Intrinsics.areEqual(this.auth_type, aliAuthInfoModel.auth_type) && Intrinsics.areEqual(this.biz_type, aliAuthInfoModel.biz_type) && Intrinsics.areEqual(this.method, aliAuthInfoModel.method) && Intrinsics.areEqual(this.product_id, aliAuthInfoModel.product_id) && Intrinsics.areEqual(this.scope, aliAuthInfoModel.scope) && Intrinsics.areEqual(this.sign_type, aliAuthInfoModel.sign_type) && Intrinsics.areEqual(this.pid, aliAuthInfoModel.pid) && Intrinsics.areEqual(this.app_id, aliAuthInfoModel.app_id) && Intrinsics.areEqual(this.target_id, aliAuthInfoModel.target_id);
    }

    public final String getApiname() {
        return this.apiname;
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final String getApp_name() {
        return this.app_name;
    }

    public final String getAuth_type() {
        return this.auth_type;
    }

    public final String getBiz_type() {
        return this.biz_type;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPid() {
        return this.pid;
    }

    public final String getProduct_id() {
        return this.product_id;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getSign_type() {
        return this.sign_type;
    }

    public final String getTarget_id() {
        return this.target_id;
    }

    public int hashCode() {
        String str = this.apiname;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.app_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.auth_type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.biz_type;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.method;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.product_id;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.scope;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sign_type;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pid;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.app_id;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.target_id;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toQueryString(String sign) {
        Intrinsics.checkNotNullParameter(sign, "sign");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("apiname", this.apiname);
        linkedHashMap.put("app_name", this.app_name);
        linkedHashMap.put("auth_type", this.auth_type);
        linkedHashMap.put("biz_type", this.biz_type);
        linkedHashMap.put("method", this.method);
        linkedHashMap.put("product_id", this.product_id);
        linkedHashMap.put("scope", this.scope);
        linkedHashMap.put("sign_type", this.sign_type);
        linkedHashMap.put("pid", this.pid);
        linkedHashMap.put(ZootopiaConstants.KEY_ZOOTOPIA_APP_ID, this.app_id);
        linkedHashMap.put("target_id", this.target_id);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            arrayList.add(entry2.getKey() + "=" + entry2.getValue());
        }
        return CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null) + "&sign=" + sign;
    }

    public String toString() {
        return "AliAuthInfoModel(apiname=" + this.apiname + ", app_name=" + this.app_name + ", auth_type=" + this.auth_type + ", biz_type=" + this.biz_type + ", method=" + this.method + ", product_id=" + this.product_id + ", scope=" + this.scope + ", sign_type=" + this.sign_type + ", pid=" + this.pid + ", app_id=" + this.app_id + ", target_id=" + this.target_id + ")";
    }
}
