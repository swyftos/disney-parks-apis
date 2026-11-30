package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.model.FacilityDetailScreenConfigsWrapper;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class DefaultFinderDetailConfiguration implements FinderDetailConfiguration {
    private FacilityDetailScreenConfigsWrapper facilityDetailScreenConfigsWrapper;

    @Inject
    public DefaultFinderDetailConfiguration(FacilityDetailScreenConfigsWrapper facilityDetailScreenConfigsWrapper) {
        this.facilityDetailScreenConfigsWrapper = facilityDetailScreenConfigsWrapper;
    }

    private DetailScreenConfig getConfig(FinderDetailViewModel finderDetailViewModel) {
        return this.facilityDetailScreenConfigsWrapper.getDetailScreenConfig(finderDetailViewModel.getFinderItem().getFacilityType().getType());
    }

    private DetailScreenConfig getConfig(FinderDetailViewModel finderDetailViewModel, FacilityDisplayInType facilityDisplayInType) {
        return this.facilityDetailScreenConfigsWrapper.getDetailScreenConfig(finderDetailViewModel.getFinderItem().getFacilityType().getType(), facilityDisplayInType);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.FinderDetailConfiguration
    public LinkedHashMap<FacilitySection, DelegateAdapter> sectionsAdapterForFinderItem(FinderDetailViewModel finderDetailViewModel) {
        LinkedHashMap<FacilitySection, DelegateAdapter> linkedHashMap = new LinkedHashMap<>();
        for (String str : getConfig(finderDetailViewModel, finderDetailViewModel.getFacilityDisplayInType()).getSections(finderDetailViewModel)) {
            linkedHashMap.put(new FacilitySection(str), this.facilityDetailScreenConfigsWrapper.getSectionsValue(str));
        }
        return linkedHashMap;
    }
}
