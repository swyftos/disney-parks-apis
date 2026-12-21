package com.disney.wdpro.support.ftue;

import com.braze.Constants;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DescriptionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B9\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nB\u0019\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/ftue/DescriptionModel;", "", "text", "Lcom/disney/wdpro/support/dashboard/Text;", InAppMessageBase.ICON, "", Constants.BRAZE_WEBVIEW_URL_EXTRA, "analytics", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "descriptionRichText", "(Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;Ljava/lang/String;)V", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "(Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;)V", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getDescriptionRichText", "()Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DescriptionModel {
    private final CTA cta;
    private final String descriptionRichText;

    public DescriptionModel(CTA cta, String str) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.cta = cta;
        this.descriptionRichText = str;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getDescriptionRichText() {
        return this.descriptionRichText;
    }

    public /* synthetic */ DescriptionModel(Text text, String str, String str2, DynamicAnalytics dynamicAnalytics, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(text, str, str2, dynamicAnalytics, (i & 16) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DescriptionModel(Text text, String str, String str2, DynamicAnalytics dynamicAnalytics, String str3) {
        this(new CTA(text, new Action.DeepLink(str2 == null ? "" : str2, null, null, 6, null), null, null, str, false, null, null, null, null, null, null, null, null, null, dynamicAnalytics, null, 98284, null), str3);
        Intrinsics.checkNotNullParameter(text, "text");
    }
}
