package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
