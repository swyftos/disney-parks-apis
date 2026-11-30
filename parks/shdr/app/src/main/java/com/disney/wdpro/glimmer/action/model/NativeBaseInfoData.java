package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/NativeBaseInfoData;", "", "env", "", "swid", "envUrls", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnv", "()Ljava/lang/String;", "setEnv", "(Ljava/lang/String;)V", "getSwid", "getEnvUrls", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NativeBaseInfoData {
    private String env;
    private final String envUrls;
    private final String swid;

    public NativeBaseInfoData(String env, String str, String str2) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.env = env;
        this.swid = str;
        this.envUrls = str2;
    }

    public static /* synthetic */ NativeBaseInfoData copy$default(NativeBaseInfoData nativeBaseInfoData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nativeBaseInfoData.env;
        }
        if ((i & 2) != 0) {
            str2 = nativeBaseInfoData.swid;
        }
        if ((i & 4) != 0) {
            str3 = nativeBaseInfoData.envUrls;
        }
        return nativeBaseInfoData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnv() {
        return this.env;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEnvUrls() {
        return this.envUrls;
    }

    public final NativeBaseInfoData copy(String env, String swid, String envUrls) {
        Intrinsics.checkNotNullParameter(env, "env");
        return new NativeBaseInfoData(env, swid, envUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeBaseInfoData)) {
            return false;
        }
        NativeBaseInfoData nativeBaseInfoData = (NativeBaseInfoData) other;
        return Intrinsics.areEqual(this.env, nativeBaseInfoData.env) && Intrinsics.areEqual(this.swid, nativeBaseInfoData.swid) && Intrinsics.areEqual(this.envUrls, nativeBaseInfoData.envUrls);
    }

    public final String getEnv() {
        return this.env;
    }

    public final String getEnvUrls() {
        return this.envUrls;
    }

    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        int iHashCode = this.env.hashCode() * 31;
        String str = this.swid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.envUrls;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setEnv(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.env = str;
    }

    public String toString() {
        return "NativeBaseInfoData(env=" + this.env + ", swid=" + this.swid + ", envUrls=" + this.envUrls + ")";
    }
}
