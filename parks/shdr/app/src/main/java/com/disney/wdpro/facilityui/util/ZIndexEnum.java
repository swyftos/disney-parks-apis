package com.disney.wdpro.facilityui.util;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/util/ZIndexEnum;", "Ljava/io/Serializable;", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "Z_POSITIVE_30", "Z_POSITIVE_20", "Z_POSITIVE_10", "Z_ZERO", "Z_NEGATIVE_10", "Z_NEGATIVE_20", "Z_NEGATIVE_30", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ZIndexEnum implements Serializable {
    Z_POSITIVE_30(30),
    Z_POSITIVE_20(20),
    Z_POSITIVE_10(10),
    Z_ZERO(0),
    Z_NEGATIVE_10(-10),
    Z_NEGATIVE_20(-20),
    Z_NEGATIVE_30(-30);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int index;

    ZIndexEnum(int i) {
        this.index = i;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }
}
