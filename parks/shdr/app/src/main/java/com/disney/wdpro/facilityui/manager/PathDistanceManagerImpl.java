package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.business.PathDistanceApiClientImpl;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PathDistanceManagerImpl implements PathDistanceManager {
    private static final int BATCH_COUNT = 50;
    private final FacilityDAO facilityDAO;
    private final PathDistanceApiClientImpl pathDistanceApiClient;

    public static /* synthetic */ void $r8$lambda$_E6LqooY7r65oUkSWfXY5nSgHbQ(PathDistanceManagerImpl pathDistanceManagerImpl, List list) {
        pathDistanceManagerImpl.getClass();
        try {
            PathDistanceApiClientImpl pathDistanceApiClientImpl = pathDistanceManagerImpl.pathDistanceApiClient;
            DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
            pathDistanceApiClientImpl.getFacilitiesDistance(Double.valueOf(distancesUtils.getUSER_LAT()), Double.valueOf(distancesUtils.getUSER_LNG()), list);
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    @Inject
    PathDistanceManagerImpl(FacilityDAO facilityDAO, PathDistanceApiClientImpl pathDistanceApiClientImpl) {
        this.facilityDAO = facilityDAO;
        this.pathDistanceApiClient = pathDistanceApiClientImpl;
    }

    @Override // com.disney.wdpro.facilityui.manager.PathDistanceManager
    public void callAllFacilitiesDistance() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        ArrayList arrayList = new ArrayList();
        List<FacilityCategoryDTO> listFindAllFacilityCategories = this.facilityDAO.findAllFacilityCategories();
        for (int i = 0; i < listFindAllFacilityCategories.size(); i++) {
            List<String> listFindAllFacilityIdsByKey = this.facilityDAO.findAllFacilityIdsByKey(listFindAllFacilityCategories.get(i).getKey());
            for (int i2 = 0; i2 < listFindAllFacilityIdsByKey.size(); i2++) {
                Facility facilityFindWithId = this.facilityDAO.findWithId(listFindAllFacilityIdsByKey.get(i2));
                if (facilityFindWithId != null && !arrayList.contains(facilityFindWithId) && facilityFindWithId.getLatitude() != TangramUtils.DEFAULT_ZERO_MARGIN && facilityFindWithId.getLongitude() != TangramUtils.DEFAULT_ZERO_MARGIN) {
                    arrayList.add(facilityFindWithId);
                }
            }
        }
        List listPartition = Lists.partition(arrayList, 50);
        for (int i3 = 0; i3 < listPartition.size(); i3++) {
            final List list = (List) listPartition.get(i3);
            executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.disney.wdpro.facilityui.manager.PathDistanceManagerImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PathDistanceManagerImpl.$r8$lambda$_E6LqooY7r65oUkSWfXY5nSgHbQ(this.f$0, list);
                }
            });
        }
        executorServiceNewSingleThreadExecutor.shutdown();
    }
}
