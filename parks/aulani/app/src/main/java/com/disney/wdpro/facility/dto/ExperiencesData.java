package com.disney.wdpro.facility.dto;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ExperiencesData {
    private ExperiencesModule linkedCard;
    private String minAppVersion;
    private ExperiencesModule unlinkedCard;

    @Nullable
    public ExperiencesModule getUnlinkedCard() {
        return this.unlinkedCard;
    }

    @Nullable
    public ExperiencesModule getLinkedCard() {
        return this.linkedCard;
    }

    @Nullable
    public String getMinAppVersion() {
        return this.minAppVersion;
    }
}
