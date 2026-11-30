package com.disney.wdpro.ma.orion.domain.repositories.recommender;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapHeader;", "", ItineraryHybridActivity.TITlE_PARAM, "Lcom/disney/wdpro/support/dashboard/Text;", "subtitle", "headerImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getSubtitle", "getHeaderImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionMapHeader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final ImageDefinition headerImage;

    @Nullable
    private final Text subtitle;

    @Nullable
    private final Text title;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapHeader$Companion;", "", "<init>", "()V", "fromMap", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapHeader;", "map", "", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionMapHeader fromMap(@NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Object obj = map.get(ItineraryHybridActivity.TITlE_PARAM);
            Text text = obj instanceof Text ? (Text) obj : null;
            Object obj2 = map.get("subtitle");
            Text text2 = obj2 instanceof Text ? (Text) obj2 : null;
            Object obj3 = map.get("headerImage");
            return new OrionMapHeader(text, text2, obj3 instanceof ImageDefinition ? (ImageDefinition) obj3 : null);
        }

        private Companion() {
        }
    }

    public OrionMapHeader() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ OrionMapHeader copy$default(OrionMapHeader orionMapHeader, Text text, Text text2, ImageDefinition imageDefinition, int i, Object obj) {
        if ((i & 1) != 0) {
            text = orionMapHeader.title;
        }
        if ((i & 2) != 0) {
            text2 = orionMapHeader.subtitle;
        }
        if ((i & 4) != 0) {
            imageDefinition = orionMapHeader.headerImage;
        }
        return orionMapHeader.copy(text, text2, imageDefinition);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageDefinition getHeaderImage() {
        return this.headerImage;
    }

    @NotNull
    public final OrionMapHeader copy(@Nullable Text title, @Nullable Text subtitle, @Nullable ImageDefinition headerImage) {
        return new OrionMapHeader(title, subtitle, headerImage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionMapHeader)) {
            return false;
        }
        OrionMapHeader orionMapHeader = (OrionMapHeader) other;
        return Intrinsics.areEqual(this.title, orionMapHeader.title) && Intrinsics.areEqual(this.subtitle, orionMapHeader.subtitle) && Intrinsics.areEqual(this.headerImage, orionMapHeader.headerImage);
    }

    @Nullable
    public final ImageDefinition getHeaderImage() {
        return this.headerImage;
    }

    @Nullable
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        Text text = this.title;
        int iHashCode = (text == null ? 0 : text.hashCode()) * 31;
        Text text2 = this.subtitle;
        int iHashCode2 = (iHashCode + (text2 == null ? 0 : text2.hashCode())) * 31;
        ImageDefinition imageDefinition = this.headerImage;
        return iHashCode2 + (imageDefinition != null ? imageDefinition.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionMapHeader(title=" + this.title + ", subtitle=" + this.subtitle + ", headerImage=" + this.headerImage + ")";
    }

    public OrionMapHeader(@Nullable Text text, @Nullable Text text2, @Nullable ImageDefinition imageDefinition) {
        this.title = text;
        this.subtitle = text2;
        this.headerImage = imageDefinition;
    }

    public /* synthetic */ OrionMapHeader(Text text, Text text2, ImageDefinition imageDefinition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : text, (i & 2) != 0 ? null : text2, (i & 4) != 0 ? null : imageDefinition);
    }
}
