package com.disney.wdpro.profile_ui.model.adapter_items;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AffiliationItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "affiliationType", "title", "description", "subDescription", "", "resourceIconId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAffiliationType", "setAffiliationType", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getSubDescription", "setSubDescription", "I", "getResourceIconId", "setResourceIconId", "(I)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AffiliationItem implements RecyclerViewType {
    private String affiliationType;
    private String description;
    private int resourceIconId;
    private String subDescription;
    private String title;

    public AffiliationItem() {
        this(null, null, null, null, 0, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliationItem)) {
            return false;
        }
        AffiliationItem affiliationItem = (AffiliationItem) other;
        return Intrinsics.areEqual(this.affiliationType, affiliationItem.affiliationType) && Intrinsics.areEqual(this.title, affiliationItem.title) && Intrinsics.areEqual(this.description, affiliationItem.description) && Intrinsics.areEqual(this.subDescription, affiliationItem.subDescription) && this.resourceIconId == affiliationItem.resourceIconId;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 4;
    }

    public int hashCode() {
        String str = this.affiliationType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subDescription;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.resourceIconId);
    }

    public String toString() {
        return "AffiliationItem(affiliationType=" + this.affiliationType + ", title=" + this.title + ", description=" + this.description + ", subDescription=" + this.subDescription + ", resourceIconId=" + this.resourceIconId + ")";
    }

    public AffiliationItem(String str, String str2, String str3, String str4, int i) {
        this.affiliationType = str;
        this.title = str2;
        this.description = str3;
        this.subDescription = str4;
        this.resourceIconId = i;
    }

    public /* synthetic */ AffiliationItem(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getSubDescription() {
        return this.subDescription;
    }

    public final int getResourceIconId() {
        return this.resourceIconId;
    }
}
