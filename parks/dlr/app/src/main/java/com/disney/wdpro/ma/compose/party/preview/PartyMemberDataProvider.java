package com.disney.wdpro.ma.compose.party.preview;

import com.disney.wdpro.ma.compose.party.MAPartyMemberData;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.ui.R;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import w3.a;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/compose/party/MAPartyMemberData;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "MAPartyMemberContainer", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyMemberDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyMemberDataProvider.kt\ncom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,82:1\n113#2:83\n113#2:84\n113#2:85\n113#2:86\n113#2:87\n113#2:88\n113#2:89\n113#2:90\n113#2:91\n*S KotlinDebug\n*F\n+ 1 PartyMemberDataProvider.kt\ncom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider\n*L\n41#1:83\n42#1:84\n57#1:85\n58#1:86\n64#1:87\n65#1:88\n66#1:89\n74#1:90\n76#1:91\n*E\n"})
public final class PartyMemberDataProvider implements a<MAPartyMemberData> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<MAPartyMemberData> values;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider$MAPartyMemberContainer;", "", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "contentDescription", "", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;Ljava/lang/String;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "getContentDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class MAPartyMemberContainer {
        public static final int $stable = MAPadding.$stable;

        @Nullable
        private final String contentDescription;

        @Nullable
        private final MAPadding padding;

        /* JADX WARN: Illegal instructions before constructor call */
        public MAPartyMemberContainer() {
            MAPadding mAPadding = null;
            this(mAPadding, mAPadding, 3, mAPadding);
        }

        public static /* synthetic */ MAPartyMemberContainer copy$default(MAPartyMemberContainer mAPartyMemberContainer, MAPadding mAPadding, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPadding = mAPartyMemberContainer.padding;
            }
            if ((i & 2) != 0) {
                str = mAPartyMemberContainer.contentDescription;
            }
            return mAPartyMemberContainer.copy(mAPadding, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPadding getPadding() {
            return this.padding;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final MAPartyMemberContainer copy(@Nullable MAPadding padding, @Nullable String contentDescription) {
            return new MAPartyMemberContainer(padding, contentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPartyMemberContainer)) {
                return false;
            }
            MAPartyMemberContainer mAPartyMemberContainer = (MAPartyMemberContainer) other;
            return Intrinsics.areEqual(this.padding, mAPartyMemberContainer.padding) && Intrinsics.areEqual(this.contentDescription, mAPartyMemberContainer.contentDescription);
        }

        @Nullable
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        public final MAPadding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            MAPadding mAPadding = this.padding;
            int iHashCode = (mAPadding == null ? 0 : mAPadding.hashCode()) * 31;
            String str = this.contentDescription;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MAPartyMemberContainer(padding=" + this.padding + ", contentDescription=" + this.contentDescription + ")";
        }

        public MAPartyMemberContainer(@Nullable MAPadding mAPadding, @Nullable String str) {
            this.padding = mAPadding;
            this.contentDescription = str;
        }

        public /* synthetic */ MAPartyMemberContainer(MAPadding mAPadding, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null) : mAPadding, (i & 2) != 0 ? null : str);
        }
    }

    public PartyMemberDataProvider() {
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Spectacular Cause", (String) null, 2, (DefaultConstructorMarker) null);
        j.a aVar = j.b;
        int iF = aVar.f();
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        float f = 24;
        float f2 = 16;
        this.values = SequencesKt.sequenceOf(new MAPartyMemberData(new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(h.h(f), 0.0f, h.h(f2), 0.0f, 10, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility("This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 21, 8, (Object) null), new MAPadding(h.h(4), 0.0f, h.h(f2), 0.0f, 10, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new MAPartyMemberContainer(new MAPadding(0.0f, h.h(f2), h.h(f2), h.h(f2), 1, (DefaultConstructorMarker) null), "Spectacular Cause This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service."), new MAImageConfig(new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR), h.h(54), false, new MAPadding(h.h(f), 0.0f, 0.0f, 0.0f, 14, (DefaultConstructorMarker) null), 4, (DefaultConstructorMarker) null)));
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAPartyMemberData> getValues() {
        return this.values;
    }
}
