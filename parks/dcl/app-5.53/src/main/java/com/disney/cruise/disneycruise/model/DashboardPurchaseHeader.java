package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DashboardPurchaseHeader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/cruise/disneycruise/model/DashboardPurchaseHeader;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "text", "subtitle", "descriptionText", "textAccessibility", "subTitleAccessibility", "descriptionTextAccessibility", "ctaLabelAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSubtitle", "getDescriptionText", "getTextAccessibility", "getSubTitleAccessibility", "getDescriptionTextAccessibility", "getCtaLabelAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DashboardPurchaseHeader implements RecyclerViewType {
    private final String ctaLabelAction;
    private final String descriptionText;
    private final String descriptionTextAccessibility;
    private final String subTitleAccessibility;
    private final String subtitle;
    private final String text;
    private final String textAccessibility;

    public DashboardPurchaseHeader(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.text = str;
        this.subtitle = str2;
        this.descriptionText = str3;
        this.textAccessibility = str4;
        this.subTitleAccessibility = str5;
        this.descriptionTextAccessibility = str6;
        this.ctaLabelAction = str7;
    }

    public final String getText() {
        return this.text;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    public final String getSubTitleAccessibility() {
        return this.subTitleAccessibility;
    }

    public final String getDescriptionTextAccessibility() {
        return this.descriptionTextAccessibility;
    }

    public final String getCtaLabelAction() {
        return this.ctaLabelAction;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.DASHBOARD_PURCHASE_HEADER.ordinal();
    }
}
