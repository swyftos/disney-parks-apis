package com.disney.wdpro.recommender.cms.reminder_cards;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J7\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "", "getReminderCardData", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "timeType", "", "headerStatus", "cardStatusList", "", "getReminderCardData-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "getReminderCardMenuContent", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$PeekMenuContent;", "getReminderCardMenuContent-d1pmJ48", "()Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderReminderCardContentRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: getReminderCardData-0E7RQCE$default, reason: not valid java name */
    static /* synthetic */ Object m38getReminderCardData0E7RQCE$default(RecommenderReminderCardContentRepository recommenderReminderCardContentRepository, String str, String str2, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getReminderCardData-0E7RQCE");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return recommenderReminderCardContentRepository.mo34getReminderCardData0E7RQCE(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: getReminderCardData-0E7RQCE */
    Object mo34getReminderCardData0E7RQCE(@NotNull String timeType, @Nullable String headerStatus, @NotNull List<String> cardStatusList);

    @NotNull
    /* JADX INFO: renamed from: getReminderCardMenuContent-d1pmJ48 */
    Object mo35getReminderCardMenuContentd1pmJ48();
}
