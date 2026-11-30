package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics;

import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\t\nB\u0017\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsPurchaseGroup;", "", "segments", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "<init>", "(Ljava/util/List;)V", "toString", "", "Builder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPricingSegmentsAnalyticsPurchaseGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPricingSegmentsAnalyticsPurchaseGroup.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsPurchaseGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1573#2:29\n1604#2,4:30\n*S KotlinDebug\n*F\n+ 1 OrionPricingSegmentsAnalyticsPurchaseGroup.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsPurchaseGroup\n*L\n20#1:29\n20#1:30,4\n*E\n"})
public final class OrionPricingSegmentsAnalyticsPurchaseGroup {

    @NotNull
    public static final String PIPE = "|";

    @NotNull
    private final List<MAPricingSegmentsSectionData> segments;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0002\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsPurchaseGroup$Builder;", "", "segments", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "<init>", "(Ljava/util/List;)V", "getSegments", "()Ljava/util/List;", "setSegments", "build", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsPurchaseGroup;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionPricingSegmentsAnalyticsPurchaseGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPricingSegmentsAnalyticsPurchaseGroup.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsPurchaseGroup$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
    public static final /* data */ class Builder {
        public static final int $stable = 8;

        @NotNull
        private List<MAPricingSegmentsSectionData> segments;

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder() {
            List list = null;
            this(list, 1, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder copy$default(Builder builder, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = builder.segments;
            }
            return builder.copy(list);
        }

        @NotNull
        public final OrionPricingSegmentsAnalyticsPurchaseGroup build() {
            return new OrionPricingSegmentsAnalyticsPurchaseGroup(this.segments, null);
        }

        @NotNull
        public final List<MAPricingSegmentsSectionData> component1() {
            return this.segments;
        }

        @NotNull
        public final Builder copy(@NotNull List<MAPricingSegmentsSectionData> segments) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            return new Builder(segments);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Builder) && Intrinsics.areEqual(this.segments, ((Builder) other).segments);
        }

        @NotNull
        public final List<MAPricingSegmentsSectionData> getSegments() {
            return this.segments;
        }

        public int hashCode() {
            return this.segments.hashCode();
        }

        @NotNull
        public final Builder segments(@NotNull List<MAPricingSegmentsSectionData> segments) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            this.segments = segments;
            return this;
        }

        public final void setSegments(@NotNull List<MAPricingSegmentsSectionData> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.segments = list;
        }

        @NotNull
        public String toString() {
            return "Builder(segments=" + this.segments + ")";
        }

        public Builder(@NotNull List<MAPricingSegmentsSectionData> list) {
            Intrinsics.checkNotNullParameter(list, "segments");
            this.segments = list;
        }

        public /* synthetic */ Builder(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    public /* synthetic */ OrionPricingSegmentsAnalyticsPurchaseGroup(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @NotNull
    public String toString() {
        int size = this.segments.size();
        List<MAPricingSegmentsSectionData> list = this.segments;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add("Group" + i2 + ":" + ((MAPricingSegmentsSectionData) obj).getGuests().size());
            i = i2;
        }
        return size + "|" + ListExtensionsKt.joinWithCommas(arrayList);
    }

    private OrionPricingSegmentsAnalyticsPurchaseGroup(List<MAPricingSegmentsSectionData> list) {
        this.segments = list;
    }
}
