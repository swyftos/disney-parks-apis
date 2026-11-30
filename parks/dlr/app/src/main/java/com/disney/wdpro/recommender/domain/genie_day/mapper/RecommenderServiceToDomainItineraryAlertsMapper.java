package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.services.model.ItineraryAlertIndicator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainItineraryAlertsMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryAlertIndicator;", "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderItineraryAlertIndicator;", "<init>", "()V", "map", "input", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainItineraryAlertsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainItineraryAlertsMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainItineraryAlertsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1617#2,9:20\n1869#2:29\n1870#2:32\n1626#2:33\n1#3:30\n1#3:31\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainItineraryAlertsMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainItineraryAlertsMapper\n*L\n13#1:20,9\n13#1:29\n13#1:32\n13#1:33\n13#1:31\n*E\n"})
public final class RecommenderServiceToDomainItineraryAlertsMapper implements ModelMapper<List<? extends ItineraryAlertIndicator>, List<? extends RecommenderItineraryAlertIndicator>> {
    public static final int $stable = 0;

    @Inject
    public RecommenderServiceToDomainItineraryAlertsMapper() {
    }

    @Nullable
    public List<RecommenderItineraryAlertIndicator> map(@Nullable List<ItineraryAlertIndicator> input) {
        ArrayList arrayList;
        if (input != null) {
            arrayList = new ArrayList();
            Iterator<T> it = input.iterator();
            while (it.hasNext()) {
                String type = ((ItineraryAlertIndicator) it.next()).getType();
                RecommenderItineraryAlertIndicator recommenderItineraryAlertIndicator = type != null ? new RecommenderItineraryAlertIndicator(type) : null;
                if (recommenderItineraryAlertIndicator != null) {
                    arrayList.add(recommenderItineraryAlertIndicator);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
