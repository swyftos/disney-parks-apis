package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceDescriptor;", MAAnalyticsSList.EMPTY, "label", MAAnalyticsSList.EMPTY, "value", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "getAccessibility", "component1", "component2", "component3", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PriceDescriptor {

    @NotNull
    private final String accessibility;

    @NotNull
    private final String label;

    @NotNull
    private final String value;

    public PriceDescriptor(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(str2, "value");
        Intrinsics.checkNotNullParameter(str3, "accessibility");
        this.label = str;
        this.value = str2;
        this.accessibility = str3;
    }

    public static /* synthetic */ PriceDescriptor copy$default(PriceDescriptor priceDescriptor, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = priceDescriptor.label;
        }
        if ((i & 2) != 0) {
            str2 = priceDescriptor.value;
        }
        if ((i & 4) != 0) {
            str3 = priceDescriptor.accessibility;
        }
        return priceDescriptor.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final PriceDescriptor copy(@NotNull String label, @NotNull String value, @NotNull String accessibility) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        return new PriceDescriptor(label, value, accessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDescriptor)) {
            return false;
        }
        PriceDescriptor priceDescriptor = (PriceDescriptor) other;
        return Intrinsics.areEqual(this.label, priceDescriptor.label) && Intrinsics.areEqual(this.value, priceDescriptor.value) && Intrinsics.areEqual(this.accessibility, priceDescriptor.accessibility);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.value.hashCode()) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDescriptor(label=" + this.label + ", value=" + this.value + ", accessibility=" + this.accessibility + ")";
    }
}
