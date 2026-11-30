package com.disney.wdpro.support.views;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.disney.wdpro.support.views.d0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/views/d0;", "", "", "default", "active", "disabled", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "a", "c", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HyperionColor {
    private final int active;
    private final int default;
    private final int disabled;

    public HyperionColor(int i, int i2, int i3) {
        this.default = i;
        this.active = i2;
        this.disabled = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDisabled() {
        return this.disabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HyperionColor)) {
            return false;
        }
        HyperionColor hyperionColor = (HyperionColor) other;
        return this.default == hyperionColor.default && this.active == hyperionColor.active && this.disabled == hyperionColor.disabled;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.default) * 31) + Integer.hashCode(this.active)) * 31) + Integer.hashCode(this.disabled);
    }

    public String toString() {
        return "HyperionColor(default=" + this.default + ", active=" + this.active + ", disabled=" + this.disabled + ")";
    }

    public /* synthetic */ HyperionColor(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
