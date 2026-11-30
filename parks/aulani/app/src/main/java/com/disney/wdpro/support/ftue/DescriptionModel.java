package com.disney.wdpro.support.ftue;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DescriptionModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/ftue/DescriptionModel;", "", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "icon", "", ImagesContract.URL, "analytics", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "(Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;)V", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DescriptionModel {
    private final CTA cta;

    public DescriptionModel(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.cta = cta;
    }

    public final CTA getCta() {
        return this.cta;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DescriptionModel(Text text, String str, String str2, DynamicAnalytics dynamicAnalytics) {
        this(new CTA(text, new Action.DeepLink(str2 == null ? "" : str2, null, null, 6, null), null, null, str, false, null, null, null, null, null, null, null, null, null, dynamicAnalytics, null, 98284, null));
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(str, "icon");
    }
}
