package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.dto.ModuleDTO.Configuration;
import com.disney.wdpro.facility.dto.ModuleDTO.Sections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ModuleDTO<S extends Sections, C extends Configuration> {
    private C configurations;
    private List<DscribeDeeplinkDTO> deepLinks;
    private String id;
    private List<DscribeMediaDTO> media;
    private S sections;

    public static class Configuration {
    }

    public static class Sections {
    }

    public C getConfigurations() {
        return this.configurations;
    }

    public List<DscribeDeeplinkDTO> getDeepLinks() {
        return this.deepLinks;
    }

    public String getId() {
        return this.id;
    }

    public List<DscribeMediaDTO> getMedia() {
        return this.media;
    }

    public S getSections() {
        return this.sections;
    }
}
