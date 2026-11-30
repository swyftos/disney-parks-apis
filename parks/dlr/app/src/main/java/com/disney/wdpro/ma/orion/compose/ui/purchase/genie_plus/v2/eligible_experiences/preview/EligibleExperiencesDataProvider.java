package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.preview;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionCtaWithListener;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesScreenState;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.UnableToDisplayModelConfig;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.model.EligibleExperienceItem;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/preview/EligibleExperiencesDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEligibleExperiencesDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EligibleExperiencesDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/preview/EligibleExperiencesDataProvider\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,97:1\n113#2:98\n113#2:99\n113#2:100\n113#2:101\n*S KotlinDebug\n*F\n+ 1 EligibleExperiencesDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/preview/EligibleExperiencesDataProvider\n*L\n36#1:98\n46#1:99\n56#1:100\n66#1:101\n*E\n"})
public final class EligibleExperiencesDataProvider implements a<OrionEligibleExperiencesScreenState> {
    public static final int $stable = 0;

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionEligibleExperiencesScreenState> getValues() {
        EligibleExperienceItem.TitleHeader titleHeader = new EligibleExperienceItem.TitleHeader(new TextWithAccessibility("Eligible Experiences", (String) null, 2, (DefaultConstructorMarker) null));
        EligibleExperienceItem.Divider divider = new EligibleExperienceItem.Divider(null, 1, null);
        EligibleExperienceItem.Description description = new EligibleExperienceItem.Description(new TextWithAccessibility("Lightning Lane entry can be redeemed with Disney Genie+ service for the following experiences. Entry is subject to availability and not guaranteed.", (String) null, 2, (DefaultConstructorMarker) null));
        float f = 16;
        EligibleExperienceItem.Divider divider2 = new EligibleExperienceItem.Divider(MAPadding.copy-a9UjIt4$default(new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null), 0.0f, 0.0f, h.h(f), h.h(f), 3, (Object) null));
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Buzz Lightyear’s Space Ranger Spin", (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Magic Kingdom", (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility("Any Height", (String) null, 2, (DefaultConstructorMarker) null);
        MAImageAssetType.MAResourceImage mAResourceImage = new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null);
        MAImageCropStrategy mAImageCropStrategy = MAImageCropStrategy.CIRCULAR;
        return SequencesKt.sequenceOf(new OrionEligibleExperiencesScreenState[]{new OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved(CollectionsKt.listOf(new EligibleExperienceItem[]{titleHeader, divider, description, divider2, new EligibleExperienceItem.EligibleExperience(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, new MAAssetType.MAImageAsset(mAResourceImage, mAImageCropStrategy)), new EligibleExperienceItem.Divider(MAPadding.copy-a9UjIt4$default(new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null), 0.0f, 0.0f, h.h(f), h.h(f), 3, (Object) null)), new EligibleExperienceItem.EligibleExperience(new TextWithAccessibility("Dumbo the Flying Elephant", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Magic Kingdom", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Any Height", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), mAImageCropStrategy)), new EligibleExperienceItem.Divider(MAPadding.copy-a9UjIt4$default(new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null), 0.0f, 0.0f, h.h(f), h.h(f), 3, (Object) null)), new EligibleExperienceItem.EligibleExperience(new TextWithAccessibility("Haunted Mansion", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Magic Kingdom", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Any Height", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), mAImageCropStrategy)), new EligibleExperienceItem.Divider(MAPadding.copy-a9UjIt4$default(new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null), 0.0f, 0.0f, h.h(f), h.h(f), 3, (Object) null)), new EligibleExperienceItem.EligibleExperience(new TextWithAccessibility("“it’s a small world”", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Magic Kingdom", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Any Height", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), mAImageCropStrategy))})), new OrionEligibleExperiencesScreenState.Loading(new TextWithAccessibility("Loading...", (String) null, 2, (DefaultConstructorMarker) null)), new OrionEligibleExperiencesScreenState.UnableToDisplayExperiences(new UnableToDisplayModelConfig(new TextWithAccessibility("Unable to Display Experiences", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("We're sorry we are unable to find eligible experiences right now.", (String) null, 2, (DefaultConstructorMarker) null), new OrionCtaWithListener(new TextWithAccessibility("Try Again", (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: g00.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }), new OrionCtaWithListener(new TextWithAccessibility("Close", (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: g00.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        })))});
    }
}
