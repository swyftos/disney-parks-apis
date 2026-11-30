package com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackContentRaw;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookedExperienceModalScreenContentModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceModalScreenContentModelMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContentModelMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
public final class OrionBookedExperienceModalScreenContentModelMapper implements ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @Inject
    public OrionBookedExperienceModalScreenContentModelMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    /* JADX WARN: Code duplicated, block: B:309:0x0490  */
    /* JADX WARN: Code duplicated, block: B:317:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:328:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:336:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:344:0x0513  */
    /* JADX WARN: Code duplicated, block: B:355:0x053a  */
    /* JADX WARN: Code duplicated, block: B:363:0x055e  */
    /* JADX WARN: Code duplicated, block: B:371:0x0578  */
    /* JADX WARN: Code duplicated, block: B:382:0x059f  */
    /* JADX WARN: Code duplicated, block: B:390:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:398:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:409:0x0608  */
    /* JADX WARN: Code duplicated, block: B:417:0x062c  */
    /* JADX WARN: Code duplicated, block: B:425:0x0646  */
    /* JADX WARN: Code duplicated, block: B:436:0x066d  */
    @NotNull
    public OrionBookedExperienceModalScreenContent map(@NotNull TipBoardContent.TipBoardHalfStackContentRaw input) {
        MAAssetType halfStackDetails;
        MAAssetType halfStackDetails2;
        MAAssetType halfStackDetails3;
        MAAssetType halfStackDetails4;
        MAAssetType halfStackFlexCancel;
        MAAssetType halfStackMyDayTab;
        MAAssetType halfStackMyDayTab2;
        MAAssetType halfStackMyDayTab3;
        MAAssetType halfStackILLPurchaseAnother;
        MAAssetType halfStackILLPurchaseAnother2;
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption;
        MAAssetType halfStackFlexBookAnother;
        TipBoardContent.TipBoardHalfStackProductContentRaw flex;
        String text;
        TipBoardContent.TipBoardHalfStackProductContentRaw flex2;
        String textAccessibility;
        TipBoardContent.TipBoardHalfStackProductContentRaw flex3;
        MAAssetType halfStackFlexBookAnother2;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue;
        String text2;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue2;
        String textAccessibility2;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue3;
        MAAssetType halfStackVQJoin;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue4;
        String text3;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue5;
        String textAccessibility3;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue6;
        MAAssetType halfStackVQJoin2;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue7;
        String text4;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue8;
        String textAccessibility4;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue9;
        MAAssetType halfStackVQBarcode;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue10;
        String text5;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue11;
        String textAccessibility5;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue12;
        MAAssetType halfStackVQJoin3;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw;
        String assetId;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states2;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw2;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states3;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw3;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states4;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw4;
        String assetId2;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states5;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw5;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states6;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw6;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states7;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw7;
        String assetId3;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states8;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw8;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states9;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw9;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states10;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw10;
        String assetId4;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states11;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw11;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states12;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw12;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states13;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw13;
        String assetId5;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states14;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw14;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states15;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw15;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states16;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw16;
        String assetId6;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states17;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw17;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states18;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw18;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states19;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw19;
        String assetId7;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states20;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw20;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states21;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw21;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states22;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw22;
        String assetId8;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states23;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw23;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states24;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw24;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states25;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw25;
        String assetId9;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states26;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw26;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states27;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw27;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states28;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw28;
        String assetId10;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states29;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw29;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states30;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw30;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states31;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw31;
        String assetId11;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states32;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw32;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states33;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw33;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states34;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw34;
        String assetId12;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states35;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw35;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states36;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw36;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states37;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw37;
        String assetId13;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states38;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw38;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states39;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw39;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states40;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw40;
        String assetId14;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states41;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw41;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states42;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw42;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states43;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw43;
        String assetId15;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states44;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw44;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states45;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw45;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states46;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw46;
        String assetId16;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states47;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw47;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states48;
        TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw48;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TipBoardContent.TipBoardHalfStackProductContentRaw individual = input.getIndividual();
        String text6 = (individual == null || (states48 = individual.getStates()) == null || (tipBoardHalfStackProductCTARaw48 = states48.get("DETAILS")) == null) ? null : tipBoardHalfStackProductCTARaw48.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw individual2 = input.getIndividual();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text6, (individual2 == null || (states47 = individual2.getStates()) == null || (tipBoardHalfStackProductCTARaw47 = states47.get("DETAILS")) == null) ? null : tipBoardHalfStackProductCTARaw47.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw individual3 = input.getIndividual();
        if (individual3 == null || (states46 = individual3.getStates()) == null || (tipBoardHalfStackProductCTARaw46 = states46.get("DETAILS")) == null || (assetId16 = tipBoardHalfStackProductCTARaw46.getAssetId()) == null || (halfStackDetails = this.assetCache.get(assetId16)) == null) {
            halfStackDetails = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption2 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText, halfStackDetails);
        TipBoardContent.TipBoardHalfStackProductContentRaw flex4 = input.getFlex();
        String text7 = (flex4 == null || (states45 = flex4.getStates()) == null || (tipBoardHalfStackProductCTARaw45 = states45.get("DETAILS")) == null) ? null : tipBoardHalfStackProductCTARaw45.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw flex5 = input.getFlex();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text7, (flex5 == null || (states44 = flex5.getStates()) == null || (tipBoardHalfStackProductCTARaw44 = states44.get("DETAILS")) == null) ? null : tipBoardHalfStackProductCTARaw44.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw flex6 = input.getFlex();
        if (flex6 == null || (states43 = flex6.getStates()) == null || (tipBoardHalfStackProductCTARaw43 = states43.get("DETAILS")) == null || (assetId15 = tipBoardHalfStackProductCTARaw43.getAssetId()) == null || (halfStackDetails2 = this.assetCache.get(assetId15)) == null) {
            halfStackDetails2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption3 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText2, halfStackDetails2);
        TipBoardContent.TipBoardHalfStackProductContentRaw flex7 = input.getFlex();
        String text8 = (flex7 == null || (states42 = flex7.getStates()) == null || (tipBoardHalfStackProductCTARaw42 = states42.get("MODIFY")) == null) ? null : tipBoardHalfStackProductCTARaw42.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw flex8 = input.getFlex();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text8, (flex8 == null || (states41 = flex8.getStates()) == null || (tipBoardHalfStackProductCTARaw41 = states41.get("MODIFY")) == null) ? null : tipBoardHalfStackProductCTARaw41.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw flex9 = input.getFlex();
        if (flex9 == null || (states40 = flex9.getStates()) == null || (tipBoardHalfStackProductCTARaw40 = states40.get("MODIFY")) == null || (assetId14 = tipBoardHalfStackProductCTARaw40.getAssetId()) == null || (halfStackDetails3 = this.assetCache.get(assetId14)) == null) {
            halfStackDetails3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption4 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText3, halfStackDetails3);
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue13 = input.getVirtualQueue();
        String text9 = (virtualQueue13 == null || (states39 = virtualQueue13.getStates()) == null || (tipBoardHalfStackProductCTARaw39 = states39.get("DETAILS")) == null) ? null : tipBoardHalfStackProductCTARaw39.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue14 = input.getVirtualQueue();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text9, (virtualQueue14 == null || (states38 = virtualQueue14.getStates()) == null || (tipBoardHalfStackProductCTARaw38 = states38.get("DETAILS")) == null) ? null : tipBoardHalfStackProductCTARaw38.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue15 = input.getVirtualQueue();
        if (virtualQueue15 == null || (states37 = virtualQueue15.getStates()) == null || (tipBoardHalfStackProductCTARaw37 = states37.get("DETAILS")) == null || (assetId13 = tipBoardHalfStackProductCTARaw37.getAssetId()) == null || (halfStackDetails4 = this.assetCache.get(assetId13)) == null) {
            halfStackDetails4 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption5 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText4, halfStackDetails4);
        TipBoardContent.TipBoardHalfStackProductContentRaw flex10 = input.getFlex();
        String text10 = (flex10 == null || (states36 = flex10.getStates()) == null || (tipBoardHalfStackProductCTARaw36 = states36.get("CANCEL")) == null) ? null : tipBoardHalfStackProductCTARaw36.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw flex11 = input.getFlex();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text10, (flex11 == null || (states35 = flex11.getStates()) == null || (tipBoardHalfStackProductCTARaw35 = states35.get("CANCEL")) == null) ? null : tipBoardHalfStackProductCTARaw35.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw flex12 = input.getFlex();
        if (flex12 == null || (states34 = flex12.getStates()) == null || (tipBoardHalfStackProductCTARaw34 = states34.get("CANCEL")) == null || (assetId12 = tipBoardHalfStackProductCTARaw34.getAssetId()) == null || (halfStackFlexCancel = this.assetCache.get(assetId12)) == null) {
            halfStackFlexCancel = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexCancel();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption6 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText5, halfStackFlexCancel);
        TipBoardContent.TipBoardHalfStackProductContentRaw flex13 = input.getFlex();
        String text11 = (flex13 == null || (states33 = flex13.getStates()) == null || (tipBoardHalfStackProductCTARaw33 = states33.get("VIEW_MY_DAY")) == null) ? null : tipBoardHalfStackProductCTARaw33.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw flex14 = input.getFlex();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text11, (flex14 == null || (states32 = flex14.getStates()) == null || (tipBoardHalfStackProductCTARaw32 = states32.get("VIEW_MY_DAY")) == null) ? null : tipBoardHalfStackProductCTARaw32.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw flex15 = input.getFlex();
        if (flex15 == null || (states31 = flex15.getStates()) == null || (tipBoardHalfStackProductCTARaw31 = states31.get("VIEW_MY_DAY")) == null || (assetId11 = tipBoardHalfStackProductCTARaw31.getAssetId()) == null || (halfStackMyDayTab = this.assetCache.get(assetId11)) == null) {
            halfStackMyDayTab = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackMyDayTab();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption7 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText6, halfStackMyDayTab);
        TipBoardContent.TipBoardHalfStackProductContentRaw individual4 = input.getIndividual();
        String text12 = (individual4 == null || (states30 = individual4.getStates()) == null || (tipBoardHalfStackProductCTARaw30 = states30.get("VIEW_MY_DAY")) == null) ? null : tipBoardHalfStackProductCTARaw30.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw individual5 = input.getIndividual();
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(text12, (individual5 == null || (states29 = individual5.getStates()) == null || (tipBoardHalfStackProductCTARaw29 = states29.get("VIEW_MY_DAY")) == null) ? null : tipBoardHalfStackProductCTARaw29.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw individual6 = input.getIndividual();
        if (individual6 == null || (states28 = individual6.getStates()) == null || (tipBoardHalfStackProductCTARaw28 = states28.get("VIEW_MY_DAY")) == null || (assetId10 = tipBoardHalfStackProductCTARaw28.getAssetId()) == null || (halfStackMyDayTab2 = this.assetCache.get(assetId10)) == null) {
            halfStackMyDayTab2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackMyDayTab();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption8 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText7, halfStackMyDayTab2);
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue16 = input.getVirtualQueue();
        String text13 = (virtualQueue16 == null || (states27 = virtualQueue16.getStates()) == null || (tipBoardHalfStackProductCTARaw27 = states27.get("VIEW_MY_DAY")) == null) ? null : tipBoardHalfStackProductCTARaw27.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue17 = input.getVirtualQueue();
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(text13, (virtualQueue17 == null || (states26 = virtualQueue17.getStates()) == null || (tipBoardHalfStackProductCTARaw26 = states26.get("VIEW_MY_DAY")) == null) ? null : tipBoardHalfStackProductCTARaw26.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue18 = input.getVirtualQueue();
        if (virtualQueue18 == null || (states25 = virtualQueue18.getStates()) == null || (tipBoardHalfStackProductCTARaw25 = states25.get("VIEW_MY_DAY")) == null || (assetId9 = tipBoardHalfStackProductCTARaw25.getAssetId()) == null || (halfStackMyDayTab3 = this.assetCache.get(assetId9)) == null) {
            halfStackMyDayTab3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackMyDayTab();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption9 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText8, halfStackMyDayTab3);
        TipBoardContent.TipBoardHalfStackProductContentRaw individual7 = input.getIndividual();
        String text14 = (individual7 == null || (states24 = individual7.getStates()) == null || (tipBoardHalfStackProductCTARaw24 = states24.get("BOOK_ANOTHER_AVAILABLE")) == null) ? null : tipBoardHalfStackProductCTARaw24.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw individual8 = input.getIndividual();
        TextWithAccessibility accessibilityText9 = companion.toAccessibilityText(text14, (individual8 == null || (states23 = individual8.getStates()) == null || (tipBoardHalfStackProductCTARaw23 = states23.get("BOOK_ANOTHER_AVAILABLE")) == null) ? null : tipBoardHalfStackProductCTARaw23.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw individual9 = input.getIndividual();
        if (individual9 == null || (states22 = individual9.getStates()) == null || (tipBoardHalfStackProductCTARaw22 = states22.get("BOOK_ANOTHER_AVAILABLE")) == null || (assetId8 = tipBoardHalfStackProductCTARaw22.getAssetId()) == null || (halfStackILLPurchaseAnother = this.assetCache.get(assetId8)) == null) {
            halfStackILLPurchaseAnother = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackILLPurchaseAnother();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption10 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText9, halfStackILLPurchaseAnother);
        TipBoardContent.TipBoardHalfStackProductContentRaw individual10 = input.getIndividual();
        String text15 = (individual10 == null || (states21 = individual10.getStates()) == null || (tipBoardHalfStackProductCTARaw21 = states21.get("BOOK_ANOTHER_UNAVAILABLE")) == null) ? null : tipBoardHalfStackProductCTARaw21.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw individual11 = input.getIndividual();
        TextWithAccessibility accessibilityText10 = companion.toAccessibilityText(text15, (individual11 == null || (states20 = individual11.getStates()) == null || (tipBoardHalfStackProductCTARaw20 = states20.get("BOOK_ANOTHER_UNAVAILABLE")) == null) ? null : tipBoardHalfStackProductCTARaw20.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw individual12 = input.getIndividual();
        if (individual12 == null || (states19 = individual12.getStates()) == null || (tipBoardHalfStackProductCTARaw19 = states19.get("BOOK_ANOTHER_UNAVAILABLE")) == null || (assetId7 = tipBoardHalfStackProductCTARaw19.getAssetId()) == null || (halfStackILLPurchaseAnother2 = this.assetCache.get(assetId7)) == null) {
            halfStackILLPurchaseAnother2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackILLPurchaseAnother();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption11 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText10, halfStackILLPurchaseAnother2);
        TipBoardContent.TipBoardHalfStackProductContentRaw flex16 = input.getFlex();
        String text16 = (flex16 == null || (states18 = flex16.getStates()) == null || (tipBoardHalfStackProductCTARaw18 = states18.get("BOOK_ANOTHER_AVAILABLE")) == null) ? null : tipBoardHalfStackProductCTARaw18.getText();
        TipBoardContent.TipBoardHalfStackProductContentRaw flex17 = input.getFlex();
        TextWithAccessibility accessibilityText11 = companion.toAccessibilityText(text16, (flex17 == null || (states17 = flex17.getStates()) == null || (tipBoardHalfStackProductCTARaw17 = states17.get("BOOK_ANOTHER_AVAILABLE")) == null) ? null : tipBoardHalfStackProductCTARaw17.getTextAccessibility());
        TipBoardContent.TipBoardHalfStackProductContentRaw flex18 = input.getFlex();
        if (flex18 != null && (states16 = flex18.getStates()) != null && (tipBoardHalfStackProductCTARaw16 = states16.get("BOOK_ANOTHER_AVAILABLE")) != null && (assetId6 = tipBoardHalfStackProductCTARaw16.getAssetId()) != null) {
            orionBookedExperienceOption = orionBookedExperienceOption11;
            halfStackFlexBookAnother = this.assetCache.get(assetId6);
            if (halfStackFlexBookAnother == null) {
            }
            OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption12 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText11, halfStackFlexBookAnother);
            flex = input.getFlex();
            if (flex != null || (states15 = flex.getStates()) == null || (tipBoardHalfStackProductCTARaw15 = states15.get("BOOK_ANOTHER_UNAVAILABLE")) == null) {
                text = null;
            } else {
                text = tipBoardHalfStackProductCTARaw15.getText();
            }
            flex2 = input.getFlex();
            if (flex2 != null || (states14 = flex2.getStates()) == null || (tipBoardHalfStackProductCTARaw14 = states14.get("BOOK_ANOTHER_UNAVAILABLE")) == null) {
                textAccessibility = null;
            } else {
                textAccessibility = tipBoardHalfStackProductCTARaw14.getTextAccessibility();
            }
            TextWithAccessibility accessibilityText12 = companion.toAccessibilityText(text, textAccessibility);
            flex3 = input.getFlex();
            if (flex3 != null || (states13 = flex3.getStates()) == null || (tipBoardHalfStackProductCTARaw13 = states13.get("BOOK_ANOTHER_UNAVAILABLE")) == null || (assetId5 = tipBoardHalfStackProductCTARaw13.getAssetId()) == null || (halfStackFlexBookAnother2 = this.assetCache.get(assetId5)) == null) {
                halfStackFlexBookAnother2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexBookAnother();
            }
            OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption13 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText12, halfStackFlexBookAnother2);
            virtualQueue = input.getVirtualQueue();
            if (virtualQueue != null || (states12 = virtualQueue.getStates()) == null || (tipBoardHalfStackProductCTARaw12 = states12.get("LEAVE_QUEUE")) == null) {
                text2 = null;
            } else {
                text2 = tipBoardHalfStackProductCTARaw12.getText();
            }
            virtualQueue2 = input.getVirtualQueue();
            if (virtualQueue2 != null || (states11 = virtualQueue2.getStates()) == null || (tipBoardHalfStackProductCTARaw11 = states11.get("LEAVE_QUEUE")) == null) {
                textAccessibility2 = null;
            } else {
                textAccessibility2 = tipBoardHalfStackProductCTARaw11.getTextAccessibility();
            }
            TextWithAccessibility accessibilityText13 = companion.toAccessibilityText(text2, textAccessibility2);
            virtualQueue3 = input.getVirtualQueue();
            if (virtualQueue3 != null || (states10 = virtualQueue3.getStates()) == null || (tipBoardHalfStackProductCTARaw10 = states10.get("LEAVE_QUEUE")) == null || (assetId4 = tipBoardHalfStackProductCTARaw10.getAssetId()) == null || (halfStackVQJoin = this.assetCache.get(assetId4)) == null) {
                halfStackVQJoin = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
            }
            OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption14 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText13, halfStackVQJoin);
            virtualQueue4 = input.getVirtualQueue();
            if (virtualQueue4 != null || (states9 = virtualQueue4.getStates()) == null || (tipBoardHalfStackProductCTARaw9 = states9.get("BOOK_ANOTHER_AVAILABLE")) == null) {
                text3 = null;
            } else {
                text3 = tipBoardHalfStackProductCTARaw9.getText();
            }
            virtualQueue5 = input.getVirtualQueue();
            if (virtualQueue5 != null || (states8 = virtualQueue5.getStates()) == null || (tipBoardHalfStackProductCTARaw8 = states8.get("BOOK_ANOTHER_AVAILABLE")) == null) {
                textAccessibility3 = null;
            } else {
                textAccessibility3 = tipBoardHalfStackProductCTARaw8.getTextAccessibility();
            }
            TextWithAccessibility accessibilityText14 = companion.toAccessibilityText(text3, textAccessibility3);
            virtualQueue6 = input.getVirtualQueue();
            if (virtualQueue6 != null || (states7 = virtualQueue6.getStates()) == null || (tipBoardHalfStackProductCTARaw7 = states7.get("BOOK_ANOTHER_AVAILABLE")) == null || (assetId3 = tipBoardHalfStackProductCTARaw7.getAssetId()) == null || (halfStackVQJoin2 = this.assetCache.get(assetId3)) == null) {
                halfStackVQJoin2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
            }
            OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption15 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText14, halfStackVQJoin2);
            virtualQueue7 = input.getVirtualQueue();
            if (virtualQueue7 != null || (states6 = virtualQueue7.getStates()) == null || (tipBoardHalfStackProductCTARaw6 = states6.get("REDEEM")) == null) {
                text4 = null;
            } else {
                text4 = tipBoardHalfStackProductCTARaw6.getText();
            }
            virtualQueue8 = input.getVirtualQueue();
            if (virtualQueue8 != null || (states5 = virtualQueue8.getStates()) == null || (tipBoardHalfStackProductCTARaw5 = states5.get("REDEEM")) == null) {
                textAccessibility4 = null;
            } else {
                textAccessibility4 = tipBoardHalfStackProductCTARaw5.getTextAccessibility();
            }
            TextWithAccessibility accessibilityText15 = companion.toAccessibilityText(text4, textAccessibility4);
            virtualQueue9 = input.getVirtualQueue();
            if (virtualQueue9 != null || (states4 = virtualQueue9.getStates()) == null || (tipBoardHalfStackProductCTARaw4 = states4.get("REDEEM")) == null || (assetId2 = tipBoardHalfStackProductCTARaw4.getAssetId()) == null || (halfStackVQBarcode = this.assetCache.get(assetId2)) == null) {
                halfStackVQBarcode = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQBarcode();
            }
            OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption16 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText15, halfStackVQBarcode);
            virtualQueue10 = input.getVirtualQueue();
            if (virtualQueue10 != null || (states3 = virtualQueue10.getStates()) == null || (tipBoardHalfStackProductCTARaw3 = states3.get("BOOK_ANOTHER_UNAVAILABLE")) == null) {
                text5 = null;
            } else {
                text5 = tipBoardHalfStackProductCTARaw3.getText();
            }
            virtualQueue11 = input.getVirtualQueue();
            if (virtualQueue11 != null || (states2 = virtualQueue11.getStates()) == null || (tipBoardHalfStackProductCTARaw2 = states2.get("BOOK_ANOTHER_UNAVAILABLE")) == null) {
                textAccessibility5 = null;
            } else {
                textAccessibility5 = tipBoardHalfStackProductCTARaw2.getTextAccessibility();
            }
            TextWithAccessibility accessibilityText16 = companion.toAccessibilityText(text5, textAccessibility5);
            virtualQueue12 = input.getVirtualQueue();
            if (virtualQueue12 != null || (states = virtualQueue12.getStates()) == null || (tipBoardHalfStackProductCTARaw = states.get("BOOK_ANOTHER_UNAVAILABLE")) == null || (assetId = tipBoardHalfStackProductCTARaw.getAssetId()) == null || (halfStackVQJoin3 = this.assetCache.get(assetId)) == null) {
                halfStackVQJoin3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
            }
            return new OrionBookedExperienceModalScreenContent(null, orionBookedExperienceOption2, orionBookedExperienceOption3, orionBookedExperienceOption4, orionBookedExperienceOption5, orionBookedExperienceOption6, orionBookedExperienceOption12, orionBookedExperienceOption8, orionBookedExperienceOption7, orionBookedExperienceOption9, orionBookedExperienceOption10, orionBookedExperienceOption14, orionBookedExperienceOption15, orionBookedExperienceOption13, orionBookedExperienceOption, new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText16, halfStackVQJoin3), orionBookedExperienceOption16, 1, null);
        }
        orionBookedExperienceOption = orionBookedExperienceOption11;
        halfStackFlexBookAnother = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexBookAnother();
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption17 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText11, halfStackFlexBookAnother);
        flex = input.getFlex();
        if (flex != null) {
            text = null;
        } else {
            text = null;
        }
        flex2 = input.getFlex();
        if (flex2 != null) {
            textAccessibility = null;
        } else {
            textAccessibility = null;
        }
        TextWithAccessibility accessibilityText17 = companion.toAccessibilityText(text, textAccessibility);
        flex3 = input.getFlex();
        if (flex3 != null) {
            halfStackFlexBookAnother2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexBookAnother();
        } else {
            halfStackFlexBookAnother2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackFlexBookAnother();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption18 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText17, halfStackFlexBookAnother2);
        virtualQueue = input.getVirtualQueue();
        if (virtualQueue != null) {
            text2 = null;
        } else {
            text2 = null;
        }
        virtualQueue2 = input.getVirtualQueue();
        if (virtualQueue2 != null) {
            textAccessibility2 = null;
        } else {
            textAccessibility2 = null;
        }
        TextWithAccessibility accessibilityText18 = companion.toAccessibilityText(text2, textAccessibility2);
        virtualQueue3 = input.getVirtualQueue();
        if (virtualQueue3 != null) {
            halfStackVQJoin = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        } else {
            halfStackVQJoin = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption19 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText18, halfStackVQJoin);
        virtualQueue4 = input.getVirtualQueue();
        if (virtualQueue4 != null) {
            text3 = null;
        } else {
            text3 = null;
        }
        virtualQueue5 = input.getVirtualQueue();
        if (virtualQueue5 != null) {
            textAccessibility3 = null;
        } else {
            textAccessibility3 = null;
        }
        TextWithAccessibility accessibilityText19 = companion.toAccessibilityText(text3, textAccessibility3);
        virtualQueue6 = input.getVirtualQueue();
        if (virtualQueue6 != null) {
            halfStackVQJoin2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        } else {
            halfStackVQJoin2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption110 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText19, halfStackVQJoin2);
        virtualQueue7 = input.getVirtualQueue();
        if (virtualQueue7 != null) {
            text4 = null;
        } else {
            text4 = null;
        }
        virtualQueue8 = input.getVirtualQueue();
        if (virtualQueue8 != null) {
            textAccessibility4 = null;
        } else {
            textAccessibility4 = null;
        }
        TextWithAccessibility accessibilityText110 = companion.toAccessibilityText(text4, textAccessibility4);
        virtualQueue9 = input.getVirtualQueue();
        if (virtualQueue9 != null) {
            halfStackVQBarcode = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQBarcode();
        } else {
            halfStackVQBarcode = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQBarcode();
        }
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption orionBookedExperienceOption111 = new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText110, halfStackVQBarcode);
        virtualQueue10 = input.getVirtualQueue();
        if (virtualQueue10 != null) {
            text5 = null;
        } else {
            text5 = null;
        }
        virtualQueue11 = input.getVirtualQueue();
        if (virtualQueue11 != null) {
            textAccessibility5 = null;
        } else {
            textAccessibility5 = null;
        }
        TextWithAccessibility accessibilityText111 = companion.toAccessibilityText(text5, textAccessibility5);
        virtualQueue12 = input.getVirtualQueue();
        if (virtualQueue12 != null) {
            halfStackVQJoin3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        } else {
            halfStackVQJoin3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackVQJoin();
        }
        return new OrionBookedExperienceModalScreenContent(null, orionBookedExperienceOption2, orionBookedExperienceOption3, orionBookedExperienceOption4, orionBookedExperienceOption5, orionBookedExperienceOption6, orionBookedExperienceOption17, orionBookedExperienceOption8, orionBookedExperienceOption7, orionBookedExperienceOption9, orionBookedExperienceOption10, orionBookedExperienceOption19, orionBookedExperienceOption110, orionBookedExperienceOption18, orionBookedExperienceOption, new OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption(accessibilityText111, halfStackVQJoin3), orionBookedExperienceOption111, 1, null);
    }
}
