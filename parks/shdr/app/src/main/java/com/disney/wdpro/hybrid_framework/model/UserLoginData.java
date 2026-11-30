package com.disney.wdpro.hybrid_framework.model;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0006\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/UserLoginData;", "", JThirdPlatFormInterface.KEY_TOKEN, "Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;", "keepLoginPage", "", "isMember", "swid", "", "<init>", "(Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getToken", "()Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;", HybridActionConstants.ACTION_SET_TOKEN, "(Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;)V", "getKeepLoginPage", "()Ljava/lang/Boolean;", "setKeepLoginPage", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSwid", "()Ljava/lang/String;", HybridActionConstants.ACTION_SAVE_SWID, "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "(Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/hybrid_framework/model/UserLoginData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserLoginData {
    private final Boolean isMember;
    private Boolean keepLoginPage;
    private String swid;
    private UserLoginToken token;

    public UserLoginData() {
        this(null, null, null, null, 15, null);
    }

    public UserLoginData(UserLoginToken userLoginToken, Boolean bool, Boolean bool2, String str) {
        this.token = userLoginToken;
        this.keepLoginPage = bool;
        this.isMember = bool2;
        this.swid = str;
    }

    public /* synthetic */ UserLoginData(UserLoginToken userLoginToken, Boolean bool, Boolean bool2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : userLoginToken, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : str);
    }

    public static /* synthetic */ UserLoginData copy$default(UserLoginData userLoginData, UserLoginToken userLoginToken, Boolean bool, Boolean bool2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            userLoginToken = userLoginData.token;
        }
        if ((i & 2) != 0) {
            bool = userLoginData.keepLoginPage;
        }
        if ((i & 4) != 0) {
            bool2 = userLoginData.isMember;
        }
        if ((i & 8) != 0) {
            str = userLoginData.swid;
        }
        return userLoginData.copy(userLoginToken, bool, bool2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserLoginToken getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getKeepLoginPage() {
        return this.keepLoginPage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsMember() {
        return this.isMember;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    public final UserLoginData copy(UserLoginToken token, Boolean keepLoginPage, Boolean isMember, String swid) {
        return new UserLoginData(token, keepLoginPage, isMember, swid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserLoginData)) {
            return false;
        }
        UserLoginData userLoginData = (UserLoginData) other;
        return Intrinsics.areEqual(this.token, userLoginData.token) && Intrinsics.areEqual(this.keepLoginPage, userLoginData.keepLoginPage) && Intrinsics.areEqual(this.isMember, userLoginData.isMember) && Intrinsics.areEqual(this.swid, userLoginData.swid);
    }

    public final Boolean getKeepLoginPage() {
        return this.keepLoginPage;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final UserLoginToken getToken() {
        return this.token;
    }

    public int hashCode() {
        UserLoginToken userLoginToken = this.token;
        int iHashCode = (userLoginToken == null ? 0 : userLoginToken.hashCode()) * 31;
        Boolean bool = this.keepLoginPage;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isMember;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.swid;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isMember() {
        return this.isMember;
    }

    public final void setKeepLoginPage(Boolean bool) {
        this.keepLoginPage = bool;
    }

    public final void setSwid(String str) {
        this.swid = str;
    }

    public final void setToken(UserLoginToken userLoginToken) {
        this.token = userLoginToken;
    }

    public String toString() {
        return "UserLoginData(token=" + this.token + ", keepLoginPage=" + this.keepLoginPage + ", isMember=" + this.isMember + ", swid=" + this.swid + ")";
    }
}
