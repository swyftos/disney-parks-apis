package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0011\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0012\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\tR\u0018\u0010\u0005\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0006\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ACPContentSingle;", "T", "Ljava/io/Serializable;", "is_multilingual", "", "en", "zh", "<init>", "(ZLjava/lang/Object;Ljava/lang/Object;)V", "()Z", "getEn", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getZh", "singleEntry", "getSingleEntry", "component1", "component2", "component3", UIProperty.action_type_copy, "(ZLjava/lang/Object;Ljava/lang/Object;)Lcom/disney/wdpro/support/acp/model/ACPContentSingle;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ACPContentSingle<T> implements Serializable {

    @SerializedName("en")
    private final T en;

    @SerializedName("_multilingual")
    private final boolean is_multilingual;

    @SerializedName("zh")
    private final T zh;

    public ACPContentSingle(boolean z, T t, T t2) {
        this.is_multilingual = z;
        this.en = t;
        this.zh = t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ACPContentSingle copy$default(ACPContentSingle aCPContentSingle, boolean z, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            z = aCPContentSingle.is_multilingual;
        }
        if ((i & 2) != 0) {
            obj = aCPContentSingle.en;
        }
        if ((i & 4) != 0) {
            obj2 = aCPContentSingle.zh;
        }
        return aCPContentSingle.copy(z, obj, obj2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIs_multilingual() {
        return this.is_multilingual;
    }

    public final T component2() {
        return this.en;
    }

    public final T component3() {
        return this.zh;
    }

    public final ACPContentSingle<T> copy(boolean is_multilingual, T en, T zh) {
        return new ACPContentSingle<>(is_multilingual, en, zh);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ACPContentSingle)) {
            return false;
        }
        ACPContentSingle aCPContentSingle = (ACPContentSingle) other;
        return this.is_multilingual == aCPContentSingle.is_multilingual && Intrinsics.areEqual(this.en, aCPContentSingle.en) && Intrinsics.areEqual(this.zh, aCPContentSingle.zh);
    }

    public final T getEn() {
        return this.en;
    }

    public final T getSingleEntry() {
        return StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true) ? this.zh : this.en;
    }

    public final T getZh() {
        return this.zh;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.is_multilingual) * 31;
        T t = this.en;
        int iHashCode2 = (iHashCode + (t == null ? 0 : t.hashCode())) * 31;
        T t2 = this.zh;
        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
    }

    public final boolean is_multilingual() {
        return this.is_multilingual;
    }

    public String toString() {
        return "ACPContentSingle(is_multilingual=" + this.is_multilingual + ", en=" + this.en + ", zh=" + this.zh + ")";
    }
}
