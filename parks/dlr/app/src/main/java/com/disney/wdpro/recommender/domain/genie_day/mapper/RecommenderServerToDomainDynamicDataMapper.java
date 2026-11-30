package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderDynamicDataKey;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayDynamicDataValue;
import com.disney.wdpro.recommender.services.model.dynamic_data.RecommenderDynamicDataValue;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00020\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServerToDomainDynamicDataMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "", "Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderDynamicDataKey;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderServerToDomainDynamicDataMapper extends ModelMapper<Map<String, ? extends RecommenderDynamicDataValue>, Map<RecommenderDynamicDataKey, ? extends RecommenderGenieDayDynamicDataValue>> {
}
