package com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications;

import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AddOn {
    private String description;
    private String id;
    private String name;
    private p<String> disclaimer = p.a();
    private p<String> trackName = p.a();

    public String getDescription() {
        return this.description;
    }

    public String getDisclaimer() {
        p<String> pVar = this.disclaimer;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getTrackName() {
        p<String> pVar = this.trackName;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDisclaimer(String str) {
        this.disclaimer = p.e(str);
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTrackName(String str) {
        this.trackName = p.e(str);
    }
}
