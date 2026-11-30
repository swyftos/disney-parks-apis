package com.disney.wdpro.recommender.domain.usecases;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.recommender.cms.virtual_queue_content.RecommenderVirtualQueueContentRepository;
import com.disney.wdpro.recommender.cms.virtual_queue_content.RecommenderVirtualQueueStatusContent;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.Queue;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCaseImpl;", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "vqContentRepository", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepository;", "<init>", "(Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "itineraryItem", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "invoke-IoAF18A", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderVQStatusUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderVQStatusUseCase.kt\ncom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCaseImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class RecommenderVQStatusUseCaseImpl implements RecommenderVQStatusUseCase {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderVirtualQueueContentRepository vqContentRepository;

    @Inject
    public RecommenderVQStatusUseCaseImpl(@NotNull RecommenderVirtualQueueContentRepository recommenderVirtualQueueContentRepository) {
        Intrinsics.checkNotNullParameter(recommenderVirtualQueueContentRepository, "vqContentRepository");
        this.vqContentRepository = recommenderVirtualQueueContentRepository;
    }

    @Override // com.disney.wdpro.recommender.domain.usecases.RecommenderVQStatusUseCase
    @NotNull
    /* JADX INFO: renamed from: invoke-IoAF18A */
    public Object mo315invokeIoAF18A(@NotNull ItineraryItem itineraryItem) {
        SpannableString spannableString;
        String deeplink;
        Queue queue;
        Boolean boolIsSummoned;
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        ItineraryQueuePosition vqPosition = itineraryItem.getVqPosition();
        DeepLinkNavigationEntry deepLinkNavigationEntryK = null;
        ItineraryQueuePosition.VQPositionDisplayFields vqPositionDisplayFields = vqPosition != null ? vqPosition.getVqPositionDisplayFields() : null;
        ItineraryQueuePosition vqPosition2 = itineraryItem.getVqPosition();
        boolean zBooleanValue = (vqPosition2 == null || (boolIsSummoned = vqPosition2.isSummoned()) == null) ? false : boolIsSummoned.booleanValue();
        ItineraryQueuePosition vqPosition3 = itineraryItem.getVqPosition();
        String contentId = (vqPosition3 == null || (queue = vqPosition3.getQueue()) == null) ? null : queue.getContentId();
        if (vqPositionDisplayFields != null) {
            UIRecommenderItem.StatusInfo statusInfo = new UIRecommenderItem.StatusInfo();
            RecommenderVirtualQueueContentRepository recommenderVirtualQueueContentRepository = this.vqContentRepository;
            Boolean showDowntimeAlert = vqPositionDisplayFields.getShowDowntimeAlert();
            boolean zBooleanValue2 = showDowntimeAlert != null ? showDowntimeAlert.booleanValue() : false;
            Boolean boolIsImpactedByPno = vqPositionDisplayFields.isImpactedByPno();
            RecommenderVirtualQueueStatusContent vQStatusMessage = recommenderVirtualQueueContentRepository.getVQStatusMessage(zBooleanValue2, contentId, zBooleanValue, boolIsImpactedByPno != null ? boolIsImpactedByPno.booleanValue() : false);
            if (vQStatusMessage != null) {
                RecommenderVirtualQueueStatusContent.RecommenderPlaceholder placeholder = vQStatusMessage.getPlaceholder();
                if (placeholder != null) {
                    String message = vQStatusMessage.getMessage();
                    String strReplace$default = message != null ? StringsKt.replace$default(message, "{placeholder}", placeholder.getText(), false, 4, (Object) null) : null;
                    int iIndexOf$default = strReplace$default != null ? StringsKt.indexOf$default(strReplace$default, placeholder.getText(), 0, false, 6, (Object) null) : 0;
                    int length = placeholder.getText().length() + iIndexOf$default;
                    spannableString = new SpannableString(strReplace$default);
                    spannableString.setSpan(new UnderlineSpan(), iIndexOf$default, length, 18);
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(RecommenderConstants.GENERIC_CTA_TEXT_COLOR)), iIndexOf$default, length, 18);
                } else {
                    spannableString = new SpannableString(vQStatusMessage.getMessage());
                }
                String icon = vQStatusMessage.getIcon();
                String strValueOf = String.valueOf(icon != null ? StringExtensionsKt.fromHtml(icon) : null);
                RecommenderVirtualQueueStatusContent.RecommenderPlaceholder placeholder2 = vQStatusMessage.getPlaceholder();
                if (placeholder2 != null && (deeplink = placeholder2.getDeeplink()) != null) {
                    deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(deeplink).k();
                }
                statusInfo.setVqStatusUi(new UIRecommenderItem.StatusInfo.VQStatusUi(strValueOf, spannableString, deepLinkNavigationEntryK));
                return Result.constructor-impl(statusInfo);
            }
        }
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(RecommenderVQStatusException.INSTANCE));
    }
}
