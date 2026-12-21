package com.disney.wdpro.httpclient.authentication.model;

import com.google.common.base.Optional;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class DisneyApplications {
    private static final int MODEL_VERSION = 1;
    private Map<String, DisneyApplication> applications = Maps.newHashMap();
    private final int version = 1;

    public Collection<DisneyApplication> getApplications() {
        return this.applications.values();
    }

    public int size() {
        return this.applications.size();
    }

    public boolean isCurrentVersion() {
        return 1 == this.version;
    }

    public void updateApplication(DisneyApplication disneyApplication) {
        String id = disneyApplication.getId();
        removeApplication(id);
        this.applications.put(id, disneyApplication);
    }

    public boolean containsApplication(String str) {
        return this.applications.containsKey(str);
    }

    public void removeApplication(String str) {
        this.applications.remove(str);
    }

    public Optional<DisneyApplication> getApplication(String str) {
        return Optional.fromNullable(this.applications.get(str));
    }
}
