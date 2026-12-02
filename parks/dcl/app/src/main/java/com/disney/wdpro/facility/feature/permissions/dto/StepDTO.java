package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class StepDTO {
    private MediaDTO media;
    private TextModel title;

    public TextModel getTitle() {
        return this.title;
    }

    public MediaDTO getMedia() {
        return this.media;
    }
}
