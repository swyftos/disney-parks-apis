package com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0016J \u0010\u001c\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003JA\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u001bHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "key", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaCopy", "ctaStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;)V", "getKey", "()Ljava/lang/String;", "getGuests", "()Ljava/util/List;", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaCopy", "getCtaStyle", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "otherList", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPricingSegmentsSectionViewType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPricingSegmentsSectionViewType.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionViewType\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1878#2,3:44\n*S KotlinDebug\n*F\n+ 1 MAPricingSegmentsSectionViewType.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionViewType\n*L\n35#1:44,3\n*E\n"})
public final /* data */ class MAPricingSegmentsSectionViewType implements MADiffUtilAdapterItem {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility ctaCopy;

    @NotNull
    private final MAHyperionButton.Style ctaStyle;

    @NotNull
    private final List<OrionGuestModel> guests;

    @NotNull
    private final TextWithAccessibility header;

    @NotNull
    private final String key;

    public MAPricingSegmentsSectionViewType(@NotNull String str, @NotNull List<OrionGuestModel> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAHyperionButton.Style style) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "ctaCopy");
        Intrinsics.checkNotNullParameter(style, "ctaStyle");
        this.key = str;
        this.guests = list;
        this.header = textWithAccessibility;
        this.ctaCopy = textWithAccessibility2;
        this.ctaStyle = style;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPricingSegmentsSectionViewType copy$default(MAPricingSegmentsSectionViewType mAPricingSegmentsSectionViewType, String str, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAHyperionButton.Style style, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAPricingSegmentsSectionViewType.key;
        }
        if ((i & 2) != 0) {
            list = mAPricingSegmentsSectionViewType.guests;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = mAPricingSegmentsSectionViewType.header;
        }
        if ((i & 8) != 0) {
            textWithAccessibility2 = mAPricingSegmentsSectionViewType.ctaCopy;
        }
        if ((i & 16) != 0) {
            style = mAPricingSegmentsSectionViewType.ctaStyle;
        }
        MAHyperionButton.Style style2 = style;
        TextWithAccessibility textWithAccessibility3 = textWithAccessibility;
        return mAPricingSegmentsSectionViewType.copy(str, list, textWithAccessibility3, textWithAccessibility2, style2);
    }

    public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof MAPricingSegmentsSectionViewType)) {
            return false;
        }
        MAPricingSegmentsSectionViewType mAPricingSegmentsSectionViewType = (MAPricingSegmentsSectionViewType) other;
        return this.guests.size() == mAPricingSegmentsSectionViewType.guests.size() && isTheSameAs(this.guests, mAPricingSegmentsSectionViewType.guests) && Intrinsics.areEqual(this.header.getText(), mAPricingSegmentsSectionViewType.header.getText()) && Intrinsics.areEqual(this.ctaCopy.getText(), mAPricingSegmentsSectionViewType.ctaCopy.getText()) && this.ctaStyle == mAPricingSegmentsSectionViewType.ctaStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final List<OrionGuestModel> component2() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getCtaCopy() {
        return this.ctaCopy;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAHyperionButton.Style getCtaStyle() {
        return this.ctaStyle;
    }

    @NotNull
    public final MAPricingSegmentsSectionViewType copy(@NotNull String key, @NotNull List<OrionGuestModel> guests, @NotNull TextWithAccessibility header, @NotNull TextWithAccessibility ctaCopy, @NotNull MAHyperionButton.Style ctaStyle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(ctaCopy, "ctaCopy");
        Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
        return new MAPricingSegmentsSectionViewType(key, guests, header, ctaCopy, ctaStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPricingSegmentsSectionViewType)) {
            return false;
        }
        MAPricingSegmentsSectionViewType mAPricingSegmentsSectionViewType = (MAPricingSegmentsSectionViewType) other;
        return Intrinsics.areEqual(this.key, mAPricingSegmentsSectionViewType.key) && Intrinsics.areEqual(this.guests, mAPricingSegmentsSectionViewType.guests) && Intrinsics.areEqual(this.header, mAPricingSegmentsSectionViewType.header) && Intrinsics.areEqual(this.ctaCopy, mAPricingSegmentsSectionViewType.ctaCopy) && this.ctaStyle == mAPricingSegmentsSectionViewType.ctaStyle;
    }

    @NotNull
    public final TextWithAccessibility getCtaCopy() {
        return this.ctaCopy;
    }

    @NotNull
    public final MAHyperionButton.Style getCtaStyle() {
        return this.ctaStyle;
    }

    @NotNull
    public final List<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public int getViewType() {
        return 1001;
    }

    public int hashCode() {
        return (((((((this.key.hashCode() * 31) + this.guests.hashCode()) * 31) + this.header.hashCode()) * 31) + this.ctaCopy.hashCode()) * 31) + this.ctaStyle.hashCode();
    }

    public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof MAPricingSegmentsSectionViewType) && Intrinsics.areEqual(this.key, ((MAPricingSegmentsSectionViewType) other).key);
    }

    @NotNull
    public String toString() {
        return "MAPricingSegmentsSectionViewType(key=" + this.key + ", guests=" + this.guests + ", header=" + this.header + ", ctaCopy=" + this.ctaCopy + ", ctaStyle=" + this.ctaStyle + ")";
    }

    private final boolean isTheSameAs(List<OrionGuestModel> list, List<OrionGuestModel> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(((OrionGuestModel) obj).getGuestId(), list2.get(i).getGuestId())) {
                return false;
            }
            i = i2;
        }
        return true;
    }
}
