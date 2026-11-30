package com.disney.wdpro.support.acp.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004R\"\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/acp/model/AnnualPassProductType;", "Ljava/io/Serializable;", "enableOptInProductTypeList", "", "", "<init>", "([Ljava/lang/String;)V", "getEnableOptInProductTypeList", "()[Ljava/lang/String;", "[Ljava/lang/String;", "isShowFacialPassEntry", "", "productType", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassProductType implements Serializable {

    @SerializedName("enableOptInPT")
    private final String[] enableOptInProductTypeList;

    public AnnualPassProductType(String[] strArr) {
        this.enableOptInProductTypeList = strArr;
    }

    public final String[] getEnableOptInProductTypeList() {
        return this.enableOptInProductTypeList;
    }

    public final boolean isShowFacialPassEntry(String productType) {
        String[] strArr = this.enableOptInProductTypeList;
        if (strArr != null) {
            return ArraysKt.contains(strArr, productType);
        }
        return false;
    }
}
