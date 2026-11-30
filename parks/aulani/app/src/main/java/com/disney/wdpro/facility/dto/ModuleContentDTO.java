package com.disney.wdpro.facility.dto;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ModuleContentDTO {
    private ContextDTO context;
    private String id;
    private OnBoardingMediaDTO media;
    private String minAppVersion;
    private Map<String, String> serviceResponse;
    private List<OnBoardingStatesDTO> states;

    public String getId() {
        return this.id;
    }

    public ContextDTO getContext() {
        return this.context;
    }

    public OnBoardingMediaDTO getMedia() {
        return this.media;
    }

    public List<OnBoardingStatesDTO> getStates() {
        return this.states;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public Map<String, String> getServiceResponse() {
        return this.serviceResponse;
    }
}
