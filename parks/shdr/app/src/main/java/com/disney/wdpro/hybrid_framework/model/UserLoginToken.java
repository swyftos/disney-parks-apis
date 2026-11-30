package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;", "", "refreshTtl", "", HybridWebViewActivity.SP_TTL, "accessToken", "", HybridActionConstants.ACTION_REFRESH_TOKEN, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getRefreshTtl", "()Ljava/lang/Integer;", "setRefreshTtl", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTtl", "setTtl", HybridActionConstants.ACTION_GET_ACCESS_TOKEN, "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "getRefreshToken", "setRefreshToken", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserLoginToken {
    private String accessToken;
    private String refreshToken;
    private Integer refreshTtl;
    private Integer ttl;

    public UserLoginToken() {
        this(null, null, null, null, 15, null);
    }

    public UserLoginToken(Integer num, Integer num2, String str, String str2) {
        this.refreshTtl = num;
        this.ttl = num2;
        this.accessToken = str;
        this.refreshToken = str2;
    }

    public /* synthetic */ UserLoginToken(Integer num, Integer num2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ UserLoginToken copy$default(UserLoginToken userLoginToken, Integer num, Integer num2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = userLoginToken.refreshTtl;
        }
        if ((i & 2) != 0) {
            num2 = userLoginToken.ttl;
        }
        if ((i & 4) != 0) {
            str = userLoginToken.accessToken;
        }
        if ((i & 8) != 0) {
            str2 = userLoginToken.refreshToken;
        }
        return userLoginToken.copy(num, num2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRefreshTtl() {
        return this.refreshTtl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTtl() {
        return this.ttl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final UserLoginToken copy(Integer refreshTtl, Integer ttl, String accessToken, String refreshToken) {
        return new UserLoginToken(refreshTtl, ttl, accessToken, refreshToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserLoginToken)) {
            return false;
        }
        UserLoginToken userLoginToken = (UserLoginToken) other;
        return Intrinsics.areEqual(this.refreshTtl, userLoginToken.refreshTtl) && Intrinsics.areEqual(this.ttl, userLoginToken.ttl) && Intrinsics.areEqual(this.accessToken, userLoginToken.accessToken) && Intrinsics.areEqual(this.refreshToken, userLoginToken.refreshToken);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Integer getRefreshTtl() {
        return this.refreshTtl;
    }

    public final Integer getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        Integer num = this.refreshTtl;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.ttl;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.accessToken;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refreshToken;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAccessToken(String str) {
        this.accessToken = str;
    }

    public final void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public final void setRefreshTtl(Integer num) {
        this.refreshTtl = num;
    }

    public final void setTtl(Integer num) {
        this.ttl = num;
    }

    public String toString() {
        return "UserLoginToken(refreshTtl=" + this.refreshTtl + ", ttl=" + this.ttl + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ")";
    }
}
