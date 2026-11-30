package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanQRCodeTip;", "Ljava/io/Serializable;", "magicPass", "", "<init>", "(Ljava/lang/String;)V", "getMagicPass", "()Ljava/lang/String;", "setMagicPass", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanQRCodeTip implements Serializable {
    private String magicPass;

    public MyPlanQRCodeTip(String magicPass) {
        Intrinsics.checkNotNullParameter(magicPass, "magicPass");
        this.magicPass = magicPass;
    }

    public static /* synthetic */ MyPlanQRCodeTip copy$default(MyPlanQRCodeTip myPlanQRCodeTip, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanQRCodeTip.magicPass;
        }
        return myPlanQRCodeTip.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMagicPass() {
        return this.magicPass;
    }

    public final MyPlanQRCodeTip copy(String magicPass) {
        Intrinsics.checkNotNullParameter(magicPass, "magicPass");
        return new MyPlanQRCodeTip(magicPass);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MyPlanQRCodeTip) && Intrinsics.areEqual(this.magicPass, ((MyPlanQRCodeTip) other).magicPass);
    }

    public final String getMagicPass() {
        return this.magicPass;
    }

    public int hashCode() {
        return this.magicPass.hashCode();
    }

    public final void setMagicPass(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.magicPass = str;
    }

    public String toString() {
        return "MyPlanQRCodeTip(magicPass=" + this.magicPass + ")";
    }
}
