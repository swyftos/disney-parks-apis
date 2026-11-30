package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.RelatedMediasDisPlay;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RelatedMediasDTO {
    private RelatedMediasDisPlay display;
    private List<String> sources;
    private RelatedMediasDisPlay thumbnail;
    private String type;

    public RelatedMediasDisPlay getDisplay() {
        return this.display;
    }

    public List<String> getSources() {
        return this.sources;
    }

    public RelatedMediasDisPlay getThumbnail() {
        return this.thumbnail;
    }

    public String getType() {
        return this.type;
    }

    public void setDisplay(RelatedMediasDisPlay relatedMediasDisPlay) {
        this.display = relatedMediasDisPlay;
    }

    public void setSources(List<String> list) {
        this.sources = list;
    }

    public void setThumbnail(RelatedMediasDisPlay relatedMediasDisPlay) {
        this.thumbnail = relatedMediasDisPlay;
    }

    public void setType(String str) {
        this.type = str;
    }
}
