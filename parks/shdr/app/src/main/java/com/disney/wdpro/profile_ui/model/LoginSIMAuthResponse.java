package com.disney.wdpro.profile_ui.model;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse;", "Ljava/io/Serializable;", "code", "", "msg", "traceId", "data", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getMsg", "setMsg", "getTraceId", "setTraceId", "getData", "()Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;", "setData", "(Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "LoginSIMAuth", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoginSIMAuthResponse implements Serializable {
    private String code;
    private LoginSIMAuth data;
    private String msg;
    private String traceId;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005PQRSTB\u009f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\nHÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\t\u0010C\u001a\u00020\nHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0014HÆ\u0003J¡\u0001\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0013\u0010J\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010LHÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010$\"\u0004\b'\u0010&R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001a\u0010\r\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010$\"\u0004\b+\u0010&R\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010$\"\u0004\b-\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006U"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;", "Ljava/io/Serializable;", JThirdPlatFormInterface.KEY_TOKEN, "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$TokenInfo;", "accountCheckError", "", "", "couponData", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;", "registerDuringLogin", "", "isMember", "dateOfBirthSet", "countrySet", "becameMember", "swid", "nonSilentAuthed", "visitorFlag", "visitorFlagExpireTime", "sdkCookieName", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$SDKCookieName;", "<init>", "(Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$TokenInfo;Ljava/util/List;Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;ZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$SDKCookieName;)V", "getToken", "()Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$TokenInfo;", HybridActionConstants.ACTION_SET_TOKEN, "(Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$TokenInfo;)V", "getAccountCheckError", "()Ljava/util/List;", "setAccountCheckError", "(Ljava/util/List;)V", "getCouponData", "()Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;", "setCouponData", "(Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;)V", "getRegisterDuringLogin", "()Z", "setRegisterDuringLogin", "(Z)V", "setMember", "getDateOfBirthSet", "setDateOfBirthSet", "getCountrySet", "setCountrySet", "getBecameMember", "setBecameMember", "getSwid", "()Ljava/lang/String;", HybridActionConstants.ACTION_SAVE_SWID, "(Ljava/lang/String;)V", "getNonSilentAuthed", "setNonSilentAuthed", "getVisitorFlag", "setVisitorFlag", "getVisitorFlagExpireTime", "setVisitorFlagExpireTime", "getSdkCookieName", "()Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$SDKCookieName;", "setSdkCookieName", "(Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$SDKCookieName;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "TokenInfo", "CouponData", "Coupons", "PopupContent", "SDKCookieName", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LoginSIMAuth implements Serializable {
        private List<String> accountCheckError;
        private boolean becameMember;
        private boolean countrySet;
        private CouponData couponData;
        private boolean dateOfBirthSet;
        private boolean isMember;
        private String nonSilentAuthed;
        private boolean registerDuringLogin;
        private SDKCookieName sdkCookieName;
        private String swid;
        private TokenInfo token;
        private String visitorFlag;
        private String visitorFlagExpireTime;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;", "Ljava/io/Serializable;", "coupons", "", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$Coupons;", "popupContent", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$PopupContent;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$PopupContent;)V", "getCoupons", "()Ljava/util/List;", "setCoupons", "(Ljava/util/List;)V", "getPopupContent", "()Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$PopupContent;", "setPopupContent", "(Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$PopupContent;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CouponData implements Serializable {
            private List<Coupons> coupons;
            private PopupContent popupContent;

            /* JADX WARN: Multi-variable type inference failed */
            public CouponData() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public CouponData(List<Coupons> list, PopupContent popupContent) {
                this.coupons = list;
                this.popupContent = popupContent;
            }

            public /* synthetic */ CouponData(List list, PopupContent popupContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : popupContent);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CouponData copy$default(CouponData couponData, List list, PopupContent popupContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = couponData.coupons;
                }
                if ((i & 2) != 0) {
                    popupContent = couponData.popupContent;
                }
                return couponData.copy(list, popupContent);
            }

            public final List<Coupons> component1() {
                return this.coupons;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final PopupContent getPopupContent() {
                return this.popupContent;
            }

            public final CouponData copy(List<Coupons> coupons, PopupContent popupContent) {
                return new CouponData(coupons, popupContent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CouponData)) {
                    return false;
                }
                CouponData couponData = (CouponData) other;
                return Intrinsics.areEqual(this.coupons, couponData.coupons) && Intrinsics.areEqual(this.popupContent, couponData.popupContent);
            }

            public final List<Coupons> getCoupons() {
                return this.coupons;
            }

            public final PopupContent getPopupContent() {
                return this.popupContent;
            }

            public int hashCode() {
                List<Coupons> list = this.coupons;
                int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                PopupContent popupContent = this.popupContent;
                return iHashCode + (popupContent != null ? popupContent.hashCode() : 0);
            }

            public final void setCoupons(List<Coupons> list) {
                this.coupons = list;
            }

            public final void setPopupContent(PopupContent popupContent) {
                this.popupContent = popupContent;
            }

            public String toString() {
                return "CouponData(coupons=" + this.coupons + ", popupContent=" + this.popupContent + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$Coupons;", "Ljava/io/Serializable;", "name", "", "benefitDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getBenefitDescription", "setBenefitDescription", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Coupons implements Serializable {
            private String benefitDescription;
            private String name;

            /* JADX WARN: Multi-variable type inference failed */
            public Coupons() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public Coupons(String str, String str2) {
                this.name = str;
                this.benefitDescription = str2;
            }

            public /* synthetic */ Coupons(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
            }

            public static /* synthetic */ Coupons copy$default(Coupons coupons, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = coupons.name;
                }
                if ((i & 2) != 0) {
                    str2 = coupons.benefitDescription;
                }
                return coupons.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBenefitDescription() {
                return this.benefitDescription;
            }

            public final Coupons copy(String name, String benefitDescription) {
                return new Coupons(name, benefitDescription);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Coupons)) {
                    return false;
                }
                Coupons coupons = (Coupons) other;
                return Intrinsics.areEqual(this.name, coupons.name) && Intrinsics.areEqual(this.benefitDescription, coupons.benefitDescription);
            }

            public final String getBenefitDescription() {
                return this.benefitDescription;
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                String str = this.name;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.benefitDescription;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public final void setBenefitDescription(String str) {
                this.benefitDescription = str;
            }

            public final void setName(String str) {
                this.name = str;
            }

            public String toString() {
                return "Coupons(name=" + this.name + ", benefitDescription=" + this.benefitDescription + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$PopupContent;", "Ljava/io/Serializable;", "confirmButton", "", "redirectDesc", "jumpUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmButton", "()Ljava/lang/String;", "setConfirmButton", "(Ljava/lang/String;)V", "getRedirectDesc", "setRedirectDesc", "getJumpUrl", "setJumpUrl", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class PopupContent implements Serializable {
            private String confirmButton;
            private String jumpUrl;
            private String redirectDesc;

            public PopupContent() {
                this(null, null, null, 7, null);
            }

            public PopupContent(String str, String str2, String str3) {
                this.confirmButton = str;
                this.redirectDesc = str2;
                this.jumpUrl = str3;
            }

            public /* synthetic */ PopupContent(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
            }

            public static /* synthetic */ PopupContent copy$default(PopupContent popupContent, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = popupContent.confirmButton;
                }
                if ((i & 2) != 0) {
                    str2 = popupContent.redirectDesc;
                }
                if ((i & 4) != 0) {
                    str3 = popupContent.jumpUrl;
                }
                return popupContent.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getConfirmButton() {
                return this.confirmButton;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getRedirectDesc() {
                return this.redirectDesc;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getJumpUrl() {
                return this.jumpUrl;
            }

            public final PopupContent copy(String confirmButton, String redirectDesc, String jumpUrl) {
                return new PopupContent(confirmButton, redirectDesc, jumpUrl);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PopupContent)) {
                    return false;
                }
                PopupContent popupContent = (PopupContent) other;
                return Intrinsics.areEqual(this.confirmButton, popupContent.confirmButton) && Intrinsics.areEqual(this.redirectDesc, popupContent.redirectDesc) && Intrinsics.areEqual(this.jumpUrl, popupContent.jumpUrl);
            }

            public final String getConfirmButton() {
                return this.confirmButton;
            }

            public final String getJumpUrl() {
                return this.jumpUrl;
            }

            public final String getRedirectDesc() {
                return this.redirectDesc;
            }

            public int hashCode() {
                String str = this.confirmButton;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.redirectDesc;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.jumpUrl;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public final void setConfirmButton(String str) {
                this.confirmButton = str;
            }

            public final void setJumpUrl(String str) {
                this.jumpUrl = str;
            }

            public final void setRedirectDesc(String str) {
                this.redirectDesc = str;
            }

            public String toString() {
                return "PopupContent(confirmButton=" + this.confirmButton + ", redirectDesc=" + this.redirectDesc + ", jumpUrl=" + this.jumpUrl + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$SDKCookieName;", "Ljava/io/Serializable;", "additionalProp1", "", "additionalProp2", "additionalProp3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdditionalProp1", "()Ljava/lang/String;", "setAdditionalProp1", "(Ljava/lang/String;)V", "getAdditionalProp2", "setAdditionalProp2", "getAdditionalProp3", "setAdditionalProp3", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class SDKCookieName implements Serializable {
            private String additionalProp1;
            private String additionalProp2;
            private String additionalProp3;

            public SDKCookieName() {
                this(null, null, null, 7, null);
            }

            public SDKCookieName(String str, String str2, String str3) {
                this.additionalProp1 = str;
                this.additionalProp2 = str2;
                this.additionalProp3 = str3;
            }

            public /* synthetic */ SDKCookieName(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
            }

            public static /* synthetic */ SDKCookieName copy$default(SDKCookieName sDKCookieName, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sDKCookieName.additionalProp1;
                }
                if ((i & 2) != 0) {
                    str2 = sDKCookieName.additionalProp2;
                }
                if ((i & 4) != 0) {
                    str3 = sDKCookieName.additionalProp3;
                }
                return sDKCookieName.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAdditionalProp1() {
                return this.additionalProp1;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAdditionalProp2() {
                return this.additionalProp2;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAdditionalProp3() {
                return this.additionalProp3;
            }

            public final SDKCookieName copy(String additionalProp1, String additionalProp2, String additionalProp3) {
                return new SDKCookieName(additionalProp1, additionalProp2, additionalProp3);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SDKCookieName)) {
                    return false;
                }
                SDKCookieName sDKCookieName = (SDKCookieName) other;
                return Intrinsics.areEqual(this.additionalProp1, sDKCookieName.additionalProp1) && Intrinsics.areEqual(this.additionalProp2, sDKCookieName.additionalProp2) && Intrinsics.areEqual(this.additionalProp3, sDKCookieName.additionalProp3);
            }

            public final String getAdditionalProp1() {
                return this.additionalProp1;
            }

            public final String getAdditionalProp2() {
                return this.additionalProp2;
            }

            public final String getAdditionalProp3() {
                return this.additionalProp3;
            }

            public int hashCode() {
                String str = this.additionalProp1;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.additionalProp2;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.additionalProp3;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public final void setAdditionalProp1(String str) {
                this.additionalProp1 = str;
            }

            public final void setAdditionalProp2(String str) {
                this.additionalProp2 = str;
            }

            public final void setAdditionalProp3(String str) {
                this.additionalProp3 = str;
            }

            public String toString() {
                return "SDKCookieName(additionalProp1=" + this.additionalProp1 + ", additionalProp2=" + this.additionalProp2 + ", additionalProp3=" + this.additionalProp3 + ")";
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$TokenInfo;", "Ljava/io/Serializable;", "accessToken", "", HybridActionConstants.ACTION_REFRESH_TOKEN, "refreshTtl", "", HybridWebViewActivity.SP_TTL, "accessTokenExpiration", "refreshTokenExpiration", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", HybridActionConstants.ACTION_GET_ACCESS_TOKEN, "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "getRefreshToken", "setRefreshToken", "getRefreshTtl", "()I", "setRefreshTtl", "(I)V", "getTtl", "setTtl", "getAccessTokenExpiration", "setAccessTokenExpiration", "getRefreshTokenExpiration", "setRefreshTokenExpiration", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class TokenInfo implements Serializable {
            private String accessToken;
            private String accessTokenExpiration;
            private String refreshToken;
            private String refreshTokenExpiration;
            private int refreshTtl;
            private int ttl;

            public TokenInfo() {
                this(null, null, 0, 0, null, null, 63, null);
            }

            public TokenInfo(String str, String str2, int i, int i2, String str3, String str4) {
                this.accessToken = str;
                this.refreshToken = str2;
                this.refreshTtl = i;
                this.ttl = i2;
                this.accessTokenExpiration = str3;
                this.refreshTokenExpiration = str4;
            }

            public /* synthetic */ TokenInfo(String str, String str2, int i, int i2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4);
            }

            public static /* synthetic */ TokenInfo copy$default(TokenInfo tokenInfo, String str, String str2, int i, int i2, String str3, String str4, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = tokenInfo.accessToken;
                }
                if ((i3 & 2) != 0) {
                    str2 = tokenInfo.refreshToken;
                }
                if ((i3 & 4) != 0) {
                    i = tokenInfo.refreshTtl;
                }
                if ((i3 & 8) != 0) {
                    i2 = tokenInfo.ttl;
                }
                if ((i3 & 16) != 0) {
                    str3 = tokenInfo.accessTokenExpiration;
                }
                if ((i3 & 32) != 0) {
                    str4 = tokenInfo.refreshTokenExpiration;
                }
                String str5 = str3;
                String str6 = str4;
                return tokenInfo.copy(str, str2, i, i2, str5, str6);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getRefreshToken() {
                return this.refreshToken;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getRefreshTtl() {
                return this.refreshTtl;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getTtl() {
                return this.ttl;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getAccessTokenExpiration() {
                return this.accessTokenExpiration;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getRefreshTokenExpiration() {
                return this.refreshTokenExpiration;
            }

            public final TokenInfo copy(String accessToken, String refreshToken, int refreshTtl, int ttl, String accessTokenExpiration, String refreshTokenExpiration) {
                return new TokenInfo(accessToken, refreshToken, refreshTtl, ttl, accessTokenExpiration, refreshTokenExpiration);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TokenInfo)) {
                    return false;
                }
                TokenInfo tokenInfo = (TokenInfo) other;
                return Intrinsics.areEqual(this.accessToken, tokenInfo.accessToken) && Intrinsics.areEqual(this.refreshToken, tokenInfo.refreshToken) && this.refreshTtl == tokenInfo.refreshTtl && this.ttl == tokenInfo.ttl && Intrinsics.areEqual(this.accessTokenExpiration, tokenInfo.accessTokenExpiration) && Intrinsics.areEqual(this.refreshTokenExpiration, tokenInfo.refreshTokenExpiration);
            }

            public final String getAccessToken() {
                return this.accessToken;
            }

            public final String getAccessTokenExpiration() {
                return this.accessTokenExpiration;
            }

            public final String getRefreshToken() {
                return this.refreshToken;
            }

            public final String getRefreshTokenExpiration() {
                return this.refreshTokenExpiration;
            }

            public final int getRefreshTtl() {
                return this.refreshTtl;
            }

            public final int getTtl() {
                return this.ttl;
            }

            public int hashCode() {
                String str = this.accessToken;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.refreshToken;
                int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.refreshTtl)) * 31) + Integer.hashCode(this.ttl)) * 31;
                String str3 = this.accessTokenExpiration;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.refreshTokenExpiration;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public final void setAccessToken(String str) {
                this.accessToken = str;
            }

            public final void setAccessTokenExpiration(String str) {
                this.accessTokenExpiration = str;
            }

            public final void setRefreshToken(String str) {
                this.refreshToken = str;
            }

            public final void setRefreshTokenExpiration(String str) {
                this.refreshTokenExpiration = str;
            }

            public final void setRefreshTtl(int i) {
                this.refreshTtl = i;
            }

            public final void setTtl(int i) {
                this.ttl = i;
            }

            public String toString() {
                return "TokenInfo(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", refreshTtl=" + this.refreshTtl + ", ttl=" + this.ttl + ", accessTokenExpiration=" + this.accessTokenExpiration + ", refreshTokenExpiration=" + this.refreshTokenExpiration + ")";
            }
        }

        public LoginSIMAuth() {
            this(null, null, null, false, false, false, false, false, null, null, null, null, null, 8191, null);
        }

        public LoginSIMAuth(TokenInfo tokenInfo, List<String> list, CouponData couponData, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, String str4, SDKCookieName sDKCookieName) {
            this.token = tokenInfo;
            this.accountCheckError = list;
            this.couponData = couponData;
            this.registerDuringLogin = z;
            this.isMember = z2;
            this.dateOfBirthSet = z3;
            this.countrySet = z4;
            this.becameMember = z5;
            this.swid = str;
            this.nonSilentAuthed = str2;
            this.visitorFlag = str3;
            this.visitorFlagExpireTime = str4;
            this.sdkCookieName = sDKCookieName;
        }

        public /* synthetic */ LoginSIMAuth(TokenInfo tokenInfo, List list, CouponData couponData, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, String str4, SDKCookieName sDKCookieName, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : tokenInfo, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : couponData, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) == 0 ? z5 : false, (i & 256) != 0 ? null : str, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : sDKCookieName);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoginSIMAuth copy$default(LoginSIMAuth loginSIMAuth, TokenInfo tokenInfo, List list, CouponData couponData, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, String str4, SDKCookieName sDKCookieName, int i, Object obj) {
            if ((i & 1) != 0) {
                tokenInfo = loginSIMAuth.token;
            }
            return loginSIMAuth.copy(tokenInfo, (i & 2) != 0 ? loginSIMAuth.accountCheckError : list, (i & 4) != 0 ? loginSIMAuth.couponData : couponData, (i & 8) != 0 ? loginSIMAuth.registerDuringLogin : z, (i & 16) != 0 ? loginSIMAuth.isMember : z2, (i & 32) != 0 ? loginSIMAuth.dateOfBirthSet : z3, (i & 64) != 0 ? loginSIMAuth.countrySet : z4, (i & 128) != 0 ? loginSIMAuth.becameMember : z5, (i & 256) != 0 ? loginSIMAuth.swid : str, (i & 512) != 0 ? loginSIMAuth.nonSilentAuthed : str2, (i & 1024) != 0 ? loginSIMAuth.visitorFlag : str3, (i & 2048) != 0 ? loginSIMAuth.visitorFlagExpireTime : str4, (i & 4096) != 0 ? loginSIMAuth.sdkCookieName : sDKCookieName);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TokenInfo getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getNonSilentAuthed() {
            return this.nonSilentAuthed;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getVisitorFlag() {
            return this.visitorFlag;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getVisitorFlagExpireTime() {
            return this.visitorFlagExpireTime;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final SDKCookieName getSdkCookieName() {
            return this.sdkCookieName;
        }

        public final List<String> component2() {
            return this.accountCheckError;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CouponData getCouponData() {
            return this.couponData;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getRegisterDuringLogin() {
            return this.registerDuringLogin;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsMember() {
            return this.isMember;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getDateOfBirthSet() {
            return this.dateOfBirthSet;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getCountrySet() {
            return this.countrySet;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getBecameMember() {
            return this.becameMember;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        public final LoginSIMAuth copy(TokenInfo token, List<String> accountCheckError, CouponData couponData, boolean registerDuringLogin, boolean isMember, boolean dateOfBirthSet, boolean countrySet, boolean becameMember, String swid, String nonSilentAuthed, String visitorFlag, String visitorFlagExpireTime, SDKCookieName sdkCookieName) {
            return new LoginSIMAuth(token, accountCheckError, couponData, registerDuringLogin, isMember, dateOfBirthSet, countrySet, becameMember, swid, nonSilentAuthed, visitorFlag, visitorFlagExpireTime, sdkCookieName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginSIMAuth)) {
                return false;
            }
            LoginSIMAuth loginSIMAuth = (LoginSIMAuth) other;
            return Intrinsics.areEqual(this.token, loginSIMAuth.token) && Intrinsics.areEqual(this.accountCheckError, loginSIMAuth.accountCheckError) && Intrinsics.areEqual(this.couponData, loginSIMAuth.couponData) && this.registerDuringLogin == loginSIMAuth.registerDuringLogin && this.isMember == loginSIMAuth.isMember && this.dateOfBirthSet == loginSIMAuth.dateOfBirthSet && this.countrySet == loginSIMAuth.countrySet && this.becameMember == loginSIMAuth.becameMember && Intrinsics.areEqual(this.swid, loginSIMAuth.swid) && Intrinsics.areEqual(this.nonSilentAuthed, loginSIMAuth.nonSilentAuthed) && Intrinsics.areEqual(this.visitorFlag, loginSIMAuth.visitorFlag) && Intrinsics.areEqual(this.visitorFlagExpireTime, loginSIMAuth.visitorFlagExpireTime) && Intrinsics.areEqual(this.sdkCookieName, loginSIMAuth.sdkCookieName);
        }

        public final List<String> getAccountCheckError() {
            return this.accountCheckError;
        }

        public final boolean getBecameMember() {
            return this.becameMember;
        }

        public final boolean getCountrySet() {
            return this.countrySet;
        }

        public final CouponData getCouponData() {
            return this.couponData;
        }

        public final boolean getDateOfBirthSet() {
            return this.dateOfBirthSet;
        }

        public final String getNonSilentAuthed() {
            return this.nonSilentAuthed;
        }

        public final boolean getRegisterDuringLogin() {
            return this.registerDuringLogin;
        }

        public final SDKCookieName getSdkCookieName() {
            return this.sdkCookieName;
        }

        public final String getSwid() {
            return this.swid;
        }

        public final TokenInfo getToken() {
            return this.token;
        }

        public final String getVisitorFlag() {
            return this.visitorFlag;
        }

        public final String getVisitorFlagExpireTime() {
            return this.visitorFlagExpireTime;
        }

        public int hashCode() {
            TokenInfo tokenInfo = this.token;
            int iHashCode = (tokenInfo == null ? 0 : tokenInfo.hashCode()) * 31;
            List<String> list = this.accountCheckError;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            CouponData couponData = this.couponData;
            int iHashCode3 = (((((((((((iHashCode2 + (couponData == null ? 0 : couponData.hashCode())) * 31) + Boolean.hashCode(this.registerDuringLogin)) * 31) + Boolean.hashCode(this.isMember)) * 31) + Boolean.hashCode(this.dateOfBirthSet)) * 31) + Boolean.hashCode(this.countrySet)) * 31) + Boolean.hashCode(this.becameMember)) * 31;
            String str = this.swid;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.nonSilentAuthed;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.visitorFlag;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.visitorFlagExpireTime;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            SDKCookieName sDKCookieName = this.sdkCookieName;
            return iHashCode7 + (sDKCookieName != null ? sDKCookieName.hashCode() : 0);
        }

        public final boolean isMember() {
            return this.isMember;
        }

        public final void setAccountCheckError(List<String> list) {
            this.accountCheckError = list;
        }

        public final void setBecameMember(boolean z) {
            this.becameMember = z;
        }

        public final void setCountrySet(boolean z) {
            this.countrySet = z;
        }

        public final void setCouponData(CouponData couponData) {
            this.couponData = couponData;
        }

        public final void setDateOfBirthSet(boolean z) {
            this.dateOfBirthSet = z;
        }

        public final void setMember(boolean z) {
            this.isMember = z;
        }

        public final void setNonSilentAuthed(String str) {
            this.nonSilentAuthed = str;
        }

        public final void setRegisterDuringLogin(boolean z) {
            this.registerDuringLogin = z;
        }

        public final void setSdkCookieName(SDKCookieName sDKCookieName) {
            this.sdkCookieName = sDKCookieName;
        }

        public final void setSwid(String str) {
            this.swid = str;
        }

        public final void setToken(TokenInfo tokenInfo) {
            this.token = tokenInfo;
        }

        public final void setVisitorFlag(String str) {
            this.visitorFlag = str;
        }

        public final void setVisitorFlagExpireTime(String str) {
            this.visitorFlagExpireTime = str;
        }

        public String toString() {
            return "LoginSIMAuth(token=" + this.token + ", accountCheckError=" + this.accountCheckError + ", couponData=" + this.couponData + ", registerDuringLogin=" + this.registerDuringLogin + ", isMember=" + this.isMember + ", dateOfBirthSet=" + this.dateOfBirthSet + ", countrySet=" + this.countrySet + ", becameMember=" + this.becameMember + ", swid=" + this.swid + ", nonSilentAuthed=" + this.nonSilentAuthed + ", visitorFlag=" + this.visitorFlag + ", visitorFlagExpireTime=" + this.visitorFlagExpireTime + ", sdkCookieName=" + this.sdkCookieName + ")";
        }
    }

    public LoginSIMAuthResponse() {
        this(null, null, null, null, 15, null);
    }

    public LoginSIMAuthResponse(String str, String str2, String str3, LoginSIMAuth loginSIMAuth) {
        this.code = str;
        this.msg = str2;
        this.traceId = str3;
        this.data = loginSIMAuth;
    }

    public /* synthetic */ LoginSIMAuthResponse(String str, String str2, String str3, LoginSIMAuth loginSIMAuth, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : loginSIMAuth);
    }

    public static /* synthetic */ LoginSIMAuthResponse copy$default(LoginSIMAuthResponse loginSIMAuthResponse, String str, String str2, String str3, LoginSIMAuth loginSIMAuth, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loginSIMAuthResponse.code;
        }
        if ((i & 2) != 0) {
            str2 = loginSIMAuthResponse.msg;
        }
        if ((i & 4) != 0) {
            str3 = loginSIMAuthResponse.traceId;
        }
        if ((i & 8) != 0) {
            loginSIMAuth = loginSIMAuthResponse.data;
        }
        return loginSIMAuthResponse.copy(str, str2, str3, loginSIMAuth);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LoginSIMAuth getData() {
        return this.data;
    }

    public final LoginSIMAuthResponse copy(String code, String msg, String traceId, LoginSIMAuth data) {
        return new LoginSIMAuthResponse(code, msg, traceId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginSIMAuthResponse)) {
            return false;
        }
        LoginSIMAuthResponse loginSIMAuthResponse = (LoginSIMAuthResponse) other;
        return Intrinsics.areEqual(this.code, loginSIMAuthResponse.code) && Intrinsics.areEqual(this.msg, loginSIMAuthResponse.msg) && Intrinsics.areEqual(this.traceId, loginSIMAuthResponse.traceId) && Intrinsics.areEqual(this.data, loginSIMAuthResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final LoginSIMAuth getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.traceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LoginSIMAuth loginSIMAuth = this.data;
        return iHashCode3 + (loginSIMAuth != null ? loginSIMAuth.hashCode() : 0);
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setData(LoginSIMAuth loginSIMAuth) {
        this.data = loginSIMAuth;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setTraceId(String str) {
        this.traceId = str;
    }

    public String toString() {
        return "LoginSIMAuthResponse(code=" + this.code + ", msg=" + this.msg + ", traceId=" + this.traceId + ", data=" + this.data + ")";
    }
}
