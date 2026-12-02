package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.model.ExperienceInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface ExperienceRepository {
    default ExperienceInfo.Config getConfiguration() {
        return null;
    }

    Result<ExperienceInfo> getExperienceInfo();
}
