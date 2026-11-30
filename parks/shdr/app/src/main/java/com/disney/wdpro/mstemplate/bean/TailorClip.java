package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mstemplate/bean/TailorClip;", "", "", "filePath", "", "limitLength", "trimIn", "trimOut", "<init>", "(Ljava/lang/String;JJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilePath", "setFilePath", "(Ljava/lang/String;)V", "J", "getLimitLength", "()J", "setLimitLength", "(J)V", "getTrimIn", "setTrimIn", "getTrimOut", "setTrimOut", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TailorClip {
    private String filePath;
    private long limitLength;
    private long trimIn;
    private long trimOut;

    public TailorClip(String str, long j, long j2, long j3) {
        this.filePath = str;
        this.limitLength = j;
        this.trimIn = j2;
        this.trimOut = j3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TailorClip)) {
            return false;
        }
        TailorClip tailorClip = (TailorClip) other;
        return Intrinsics.areEqual(this.filePath, tailorClip.filePath) && this.limitLength == tailorClip.limitLength && this.trimIn == tailorClip.trimIn && this.trimOut == tailorClip.trimOut;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getLimitLength() {
        return this.limitLength;
    }

    public final long getTrimIn() {
        return this.trimIn;
    }

    public final long getTrimOut() {
        return this.trimOut;
    }

    public int hashCode() {
        String str = this.filePath;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.limitLength)) * 31) + Long.hashCode(this.trimIn)) * 31) + Long.hashCode(this.trimOut);
    }

    public String toString() {
        return "TailorClip(filePath=" + this.filePath + ", limitLength=" + this.limitLength + ", trimIn=" + this.trimIn + ", trimOut=" + this.trimOut + ")";
    }
}
