package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pager;

import androidx.viewpager2.widget.ViewPager2;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyePageTransformerConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pager/HawkeyePageTransformerConfiguration;", "", "", "itemMargin", "", "secondaryItemScale", "", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "additionalTransformers", "<init>", "(IFLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getItemMargin", "F", "getSecondaryItemScale", "()F", "Ljava/util/List;", "getAdditionalTransformers", "()Ljava/util/List;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyePageTransformerConfiguration {
    private final List<ViewPager2.PageTransformer> additionalTransformers;
    private final int itemMargin;
    private final float secondaryItemScale;

    public HawkeyePageTransformerConfiguration() {
        this(0, 0.0f, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePageTransformerConfiguration)) {
            return false;
        }
        HawkeyePageTransformerConfiguration hawkeyePageTransformerConfiguration = (HawkeyePageTransformerConfiguration) other;
        return this.itemMargin == hawkeyePageTransformerConfiguration.itemMargin && Float.compare(this.secondaryItemScale, hawkeyePageTransformerConfiguration.secondaryItemScale) == 0 && Intrinsics.areEqual(this.additionalTransformers, hawkeyePageTransformerConfiguration.additionalTransformers);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.itemMargin) * 31) + Float.hashCode(this.secondaryItemScale)) * 31) + this.additionalTransformers.hashCode();
    }

    public String toString() {
        return "HawkeyePageTransformerConfiguration(itemMargin=" + this.itemMargin + ", secondaryItemScale=" + this.secondaryItemScale + ", additionalTransformers=" + this.additionalTransformers + ")";
    }

    public HawkeyePageTransformerConfiguration(int i, float f, List<? extends ViewPager2.PageTransformer> list) {
        Intrinsics.checkNotNullParameter(list, "additionalTransformers");
        this.itemMargin = i;
        this.secondaryItemScale = f;
        this.additionalTransformers = list;
    }

    public final int getItemMargin() {
        return this.itemMargin;
    }

    public final float getSecondaryItemScale() {
        return this.secondaryItemScale;
    }

    public /* synthetic */ HawkeyePageTransformerConfiguration(int i, float f, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 60 : i, (i2 & 2) != 0 ? 0.7f : f, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<ViewPager2.PageTransformer> getAdditionalTransformers() {
        return this.additionalTransformers;
    }
}
