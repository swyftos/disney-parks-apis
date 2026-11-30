package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/i;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bandName", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMBPDescriptionModel {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility bandName;

    public HawkeyeMBPDescriptionModel(@NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "bandName");
        this.bandName = textWithAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getBandName() {
        return this.bandName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HawkeyeMBPDescriptionModel) && Intrinsics.areEqual(this.bandName, ((HawkeyeMBPDescriptionModel) other).bandName);
    }

    public int hashCode() {
        return this.bandName.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMBPDescriptionModel(bandName=" + this.bandName + ")";
    }
}
