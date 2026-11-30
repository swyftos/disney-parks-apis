package com.disney.wdpro.mmdp.data.repositories.content.allset;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentAllSetScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentListItem;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentVideoOrLottieModel;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationModelsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpAllSetScreenContent;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentCachedRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentRepository;", "dynamicData", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;)V", "getAllSetScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAllSetScreenContent;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpAllSetContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpAllSetContentRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentCachedRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1563#2:80\n1634#2,3:81\n*S KotlinDebug\n*F\n+ 1 MmdpAllSetContentRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentCachedRepository\n*L\n45#1:80\n45#1:81,3\n*E\n"})
public final class MmdpAllSetContentCachedRepository implements MmdpAllSetContentRepository {

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> dynamicData;

    @Inject
    public MmdpAllSetContentCachedRepository(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicData");
        this.dynamicData = mmdpDynamicData;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentRepository
    @NotNull
    public Result<MmdpAllSetScreenContent> getAllSetScreenContent() throws NoWhenBranchMatchedException {
        MmdpDocumentAllSetScreen allSet;
        List listEmptyList;
        List<MmdpDocumentListItem> listItems;
        MmdpDocumentVideoOrLottieModel topContent;
        MmdpCMSDocument document = this.dynamicData.getDocument();
        if (document == null || (allSet = document.getAllSet()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "allSet", null, 4, null));
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = allSet.isValid();
        if (!Intrinsics.areEqual(validationResultIsValid, MmdpDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
                return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null));
            }
            throw new NoWhenBranchMatchedException();
        }
        MmdpAccessibilityText.Companion companion = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy = allSet.getMmdpCopy();
        String title = mmdpCopy != null ? mmdpCopy.getTitle() : null;
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy2 = allSet.getMmdpCopy();
        MmdpAccessibilityText accessibilityText = companion.toAccessibilityText(title, mmdpCopy2 != null ? mmdpCopy2.getTitleAccessibility() : null);
        MmdpDocumentAllSetScreen.Assets assets = allSet.getAssets();
        MmdpAnimationContent animationContent$default = (assets == null || (topContent = assets.getTopContent()) == null) ? null : MmdpAnimationModelsKt.toAnimationContent$default(topContent, null, 1, null);
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy3 = allSet.getMmdpCopy();
        String subtitle = mmdpCopy3 != null ? mmdpCopy3.getSubtitle() : null;
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy4 = allSet.getMmdpCopy();
        MmdpAccessibilityText accessibilityText2 = companion.toAccessibilityText(subtitle, mmdpCopy4 != null ? mmdpCopy4.getSubtitleAccessibility() : null);
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy5 = allSet.getMmdpCopy();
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
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy6 = allSet.getMmdpCopy();
        String addPassesButtonTitle = mmdpCopy6 != null ? mmdpCopy6.getAddPassesButtonTitle() : null;
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy7 = allSet.getMmdpCopy();
        MmdpAccessibilityText accessibilityText3 = companion2.toAccessibilityText(addPassesButtonTitle, mmdpCopy7 != null ? mmdpCopy7.getAddPassesButtonTitleAccessibility() : null);
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy8 = allSet.getMmdpCopy();
        String doneButtonTitle = mmdpCopy8 != null ? mmdpCopy8.getDoneButtonTitle() : null;
        MmdpDocumentAllSetScreen.MmdpCopy mmdpCopy9 = allSet.getMmdpCopy();
        return new Result.Success(new MmdpAllSetScreenContent(accessibilityText, animationContent$default, accessibilityText2, list2, accessibilityText3, companion2.toAccessibilityText(doneButtonTitle, mmdpCopy9 != null ? mmdpCopy9.getDoneButtonTitleAccessibility() : null)));
    }
}
