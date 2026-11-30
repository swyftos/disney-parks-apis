package com.disney.wdpro.mmdp.data.repositories.content.learnmore;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentLearnMoreScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentListItem;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentVideoOrLottieModel;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationModelsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepositoryImpl;", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepository;", "dynamicData", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreScreenContent;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLearnMoreContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLearnMoreContentRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1563#2:93\n1634#2,3:94\n1563#2:97\n1634#2,3:98\n*S KotlinDebug\n*F\n+ 1 MmdpLearnMoreContentRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepositoryImpl\n*L\n52#1:93\n52#1:94,3\n62#1:97\n62#1:98,3\n*E\n"})
public final class MmdpLearnMoreContentRepositoryImpl implements MmdpLearnMoreContentRepository {

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> dynamicData;

    @Inject
    public MmdpLearnMoreContentRepositoryImpl(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicData");
        this.dynamicData = mmdpDynamicData;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepository
    @NotNull
    public Result<MmdpLearnMoreScreenContent> getScreenContent() throws NoWhenBranchMatchedException {
        MmdpDocumentLearnMoreScreen learnMore;
        List listEmptyList;
        List listEmptyList2;
        MmdpDocumentVideoOrLottieModel topContent;
        List<MmdpDocumentListItem> tipsListItems;
        List<MmdpDocumentListItem> listItems;
        MmdpCMSDocument document = this.dynamicData.getDocument();
        if (document == null || (learnMore = document.getLearnMore()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "learnMore", null, 4, null));
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = learnMore.isValid();
        if (!Intrinsics.areEqual(validationResultIsValid, MmdpDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
                return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null));
            }
            throw new NoWhenBranchMatchedException();
        }
        MmdpAccessibilityText.Companion companion = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy = learnMore.getMmdpCopy();
        MmdpAnimationContent animationContent$default = null;
        String title = mmdpCopy != null ? mmdpCopy.getTitle() : null;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy2 = learnMore.getMmdpCopy();
        MmdpAccessibilityText accessibilityText = companion.toAccessibilityText(title, mmdpCopy2 != null ? mmdpCopy2.getTitleAccessibility() : null);
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy3 = learnMore.getMmdpCopy();
        String subtitle = mmdpCopy3 != null ? mmdpCopy3.getSubtitle() : null;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy4 = learnMore.getMmdpCopy();
        MmdpAccessibilityText accessibilityText2 = companion.toAccessibilityText(subtitle, mmdpCopy4 != null ? mmdpCopy4.getSubtitleAccessibility() : null);
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy5 = learnMore.getMmdpCopy();
        if (mmdpCopy5 == null || (listItems = mmdpCopy5.getListItems()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<MmdpDocumentListItem> list = listItems;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MmdpDocumentListItem mmdpDocumentListItem : list) {
                listEmptyList.add(MmdpAccessibilityText.INSTANCE.toAccessibilityText(mmdpDocumentListItem.getText(), mmdpDocumentListItem.getTextAccessibility()));
            }
        }
        List list2 = listEmptyList;
        MmdpAccessibilityText.Companion companion2 = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy6 = learnMore.getMmdpCopy();
        String tipsTitle = mmdpCopy6 != null ? mmdpCopy6.getTipsTitle() : null;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy7 = learnMore.getMmdpCopy();
        MmdpAccessibilityText accessibilityText3 = companion2.toAccessibilityText(tipsTitle, mmdpCopy7 != null ? mmdpCopy7.getTipsTitleAccessibility() : null);
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy8 = learnMore.getMmdpCopy();
        if (mmdpCopy8 == null || (tipsListItems = mmdpCopy8.getTipsListItems()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            List<MmdpDocumentListItem> list3 = tipsListItems;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (MmdpDocumentListItem mmdpDocumentListItem2 : list3) {
                listEmptyList2.add(MmdpAccessibilityText.INSTANCE.toAccessibilityText(mmdpDocumentListItem2.getText(), mmdpDocumentListItem2.getTextAccessibility()));
            }
        }
        List list4 = listEmptyList2;
        MmdpAccessibilityText.Companion companion3 = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy9 = learnMore.getMmdpCopy();
        String disclaimer = mmdpCopy9 != null ? mmdpCopy9.getDisclaimer() : null;
        MmdpDocumentLearnMoreScreen.MmdpCopy mmdpCopy10 = learnMore.getMmdpCopy();
        MmdpAccessibilityText accessibilityText4 = companion3.toAccessibilityText(disclaimer, mmdpCopy10 != null ? mmdpCopy10.getDisclaimerAccessibility() : null);
        MmdpDocumentLearnMoreScreen.Assets assets = learnMore.getAssets();
        if (assets != null && (topContent = assets.getTopContent()) != null) {
            animationContent$default = MmdpAnimationModelsKt.toAnimationContent$default(topContent, null, 1, null);
        }
        return new Result.Success(new MmdpLearnMoreScreenContent(accessibilityText, animationContent$default, accessibilityText2, list2, accessibilityText3, list4, accessibilityText4));
    }
}
