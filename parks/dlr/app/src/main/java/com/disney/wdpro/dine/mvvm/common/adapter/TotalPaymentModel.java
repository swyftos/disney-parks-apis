package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "heading", "description", "contentDescription", "total", "", "showTotalCentsAsSuperScript", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "getDescription", "getContentDescription", "getTotal", "Z", "getShowTotalCentsAsSuperScript", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TotalPaymentModel implements g {

    @NotNull
    private final String contentDescription;

    @NotNull
    private final String description;

    @NotNull
    private final String heading;
    private final boolean showTotalCentsAsSuperScript;

    @NotNull
    private final String total;

    public TotalPaymentModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "heading");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "contentDescription");
        Intrinsics.checkNotNullParameter(str4, "total");
        this.heading = str;
        this.description = str2;
        this.contentDescription = str3;
        this.total = str4;
        this.showTotalCentsAsSuperScript = z;
    }

    public static /* synthetic */ TotalPaymentModel copy$default(TotalPaymentModel totalPaymentModel, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = totalPaymentModel.heading;
        }
        if ((i & 2) != 0) {
            str2 = totalPaymentModel.description;
        }
        if ((i & 4) != 0) {
            str3 = totalPaymentModel.contentDescription;
        }
        if ((i & 8) != 0) {
            str4 = totalPaymentModel.total;
        }
        if ((i & 16) != 0) {
            z = totalPaymentModel.showTotalCentsAsSuperScript;
        }
        boolean z2 = z;
        String str5 = str3;
        return totalPaymentModel.copy(str, str2, str5, str4, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowTotalCentsAsSuperScript() {
        return this.showTotalCentsAsSuperScript;
    }

    @NotNull
    public final TotalPaymentModel copy(@NotNull String heading, @NotNull String description, @NotNull String contentDescription, @NotNull String total, boolean showTotalCentsAsSuperScript) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(total, "total");
        return new TotalPaymentModel(heading, description, contentDescription, total, showTotalCentsAsSuperScript);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalPaymentModel)) {
            return false;
        }
        TotalPaymentModel totalPaymentModel = (TotalPaymentModel) other;
        return Intrinsics.areEqual(this.heading, totalPaymentModel.heading) && Intrinsics.areEqual(this.description, totalPaymentModel.description) && Intrinsics.areEqual(this.contentDescription, totalPaymentModel.contentDescription) && Intrinsics.areEqual(this.total, totalPaymentModel.total) && this.showTotalCentsAsSuperScript == totalPaymentModel.showTotalCentsAsSuperScript;
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public final boolean getShowTotalCentsAsSuperScript() {
        return this.showTotalCentsAsSuperScript;
    }

    @NotNull
    public final String getTotal() {
        return this.total;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 117;
    }

    public int hashCode() {
        return (((((((this.heading.hashCode() * 31) + this.description.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.total.hashCode()) * 31) + Boolean.hashCode(this.showTotalCentsAsSuperScript);
    }

    @NotNull
    public String toString() {
        return "TotalPaymentModel(heading=" + this.heading + ", description=" + this.description + ", contentDescription=" + this.contentDescription + ", total=" + this.total + ", showTotalCentsAsSuperScript=" + this.showTotalCentsAsSuperScript + ")";
    }

    public /* synthetic */ TotalPaymentModel(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? false : z);
    }
}
