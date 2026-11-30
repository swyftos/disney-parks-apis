package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxInfo;", "", "isBuiltin", "", "fx", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getFx", "()Ljava/lang/String;", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NvVideoClipFxInfo {
    private final String fx;
    private final boolean isBuiltin;

    public NvVideoClipFxInfo(boolean z, String fx) {
        Intrinsics.checkNotNullParameter(fx, "fx");
        this.isBuiltin = z;
        this.fx = fx;
    }

    public static /* synthetic */ NvVideoClipFxInfo copy$default(NvVideoClipFxInfo nvVideoClipFxInfo, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = nvVideoClipFxInfo.isBuiltin;
        }
        if ((i & 2) != 0) {
            str = nvVideoClipFxInfo.fx;
        }
        return nvVideoClipFxInfo.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBuiltin() {
        return this.isBuiltin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFx() {
        return this.fx;
    }

    public final NvVideoClipFxInfo copy(boolean isBuiltin, String fx) {
        Intrinsics.checkNotNullParameter(fx, "fx");
        return new NvVideoClipFxInfo(isBuiltin, fx);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NvVideoClipFxInfo)) {
            return false;
        }
        NvVideoClipFxInfo nvVideoClipFxInfo = (NvVideoClipFxInfo) other;
        return this.isBuiltin == nvVideoClipFxInfo.isBuiltin && Intrinsics.areEqual(this.fx, nvVideoClipFxInfo.fx);
    }

    public final String getFx() {
        return this.fx;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isBuiltin) * 31) + this.fx.hashCode();
    }

    public final boolean isBuiltin() {
        return this.isBuiltin;
    }

    public String toString() {
        return "NvVideoClipFxInfo(isBuiltin=" + this.isBuiltin + ", fx=" + this.fx + ")";
    }
}
