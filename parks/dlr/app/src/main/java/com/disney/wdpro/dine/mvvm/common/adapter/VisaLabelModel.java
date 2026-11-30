package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ&\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "label", "visaLogoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "getVisaLogoUrl", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VisaLabelModel implements g {

    @NotNull
    private final String label;

    @Nullable
    private final String visaLogoUrl;

    public VisaLabelModel(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "label");
        this.label = str;
        this.visaLogoUrl = str2;
    }

    public static /* synthetic */ VisaLabelModel copy$default(VisaLabelModel visaLabelModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = visaLabelModel.label;
        }
        if ((i & 2) != 0) {
            str2 = visaLabelModel.visaLogoUrl;
        }
        return visaLabelModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVisaLogoUrl() {
        return this.visaLogoUrl;
    }

    @NotNull
    public final VisaLabelModel copy(@NotNull String label, @Nullable String visaLogoUrl) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new VisaLabelModel(label, visaLogoUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisaLabelModel)) {
            return false;
        }
        VisaLabelModel visaLabelModel = (VisaLabelModel) other;
        return Intrinsics.areEqual(this.label, visaLabelModel.label) && Intrinsics.areEqual(this.visaLogoUrl, visaLabelModel.visaLogoUrl);
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 118;
    }

    @Nullable
    public final String getVisaLogoUrl() {
        return this.visaLogoUrl;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.visaLogoUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "VisaLabelModel(label=" + this.label + ", visaLogoUrl=" + this.visaLogoUrl + ")";
    }

    public /* synthetic */ VisaLabelModel(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
