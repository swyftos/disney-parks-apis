package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.t;
import com.disney.wdpro.park.model.LegalEntry;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum AboutLegalEntries implements LegalEntry {
    FREQUENTLY_ASKED_QUESTIONS(t.frequently_asked_questions, t.frequently_asked_questions_url),
    CALL_DLR_RESORT(t.call_disneyland_resort, t.call_disneyland_resort_url);

    private int titleResourceId;
    private int urlResourceId;

    AboutLegalEntries(int i, int i2) {
        this.titleResourceId = i;
        this.urlResourceId = i2;
    }

    public int getTitleResourceId() {
        return this.titleResourceId;
    }

    public int getUrlResourceId() {
        return this.urlResourceId;
    }
}
