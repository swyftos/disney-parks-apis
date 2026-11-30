package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/AccessTokenCallbackData;", "", "accesstoken", "", "<init>", "(Ljava/lang/String;)V", "getAccesstoken", "()Ljava/lang/String;", "setAccesstoken", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccessTokenCallbackData {
    private String accesstoken;

    public AccessTokenCallbackData(String str) {
        this.accesstoken = str;
    }

    public static /* synthetic */ AccessTokenCallbackData copy$default(AccessTokenCallbackData accessTokenCallbackData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accessTokenCallbackData.accesstoken;
        }
        return accessTokenCallbackData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccesstoken() {
        return this.accesstoken;
    }

    public final AccessTokenCallbackData copy(String accesstoken) {
        return new AccessTokenCallbackData(accesstoken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessTokenCallbackData) && Intrinsics.areEqual(this.accesstoken, ((AccessTokenCallbackData) other).accesstoken);
    }

    public final String getAccesstoken() {
        return this.accesstoken;
    }

    public int hashCode() {
        String str = this.accesstoken;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setAccesstoken(String str) {
        this.accesstoken = str;
    }

    public String toString() {
        return "AccessTokenCallbackData(accesstoken=" + this.accesstoken + ")";
    }
}
