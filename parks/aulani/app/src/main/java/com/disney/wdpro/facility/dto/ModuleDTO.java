package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.dto.ModuleDTO.Configuration;
import com.disney.wdpro.facility.dto.ModuleDTO.Sections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    @Nullable
    public S getSections() {
        return this.sections;
    }

    @Nullable
    public C getConfigurations() {
        return this.configurations;
    }

    @Nullable
    public List<DscribeDeeplinkDTO> getDeepLinks() {
        return this.deepLinks;
    }

    @Nullable
    public List<DscribeMediaDTO> getMedia() {
        return this.media;
    }

    @Nullable
    public String getId() {
        return this.id;
    }
}
