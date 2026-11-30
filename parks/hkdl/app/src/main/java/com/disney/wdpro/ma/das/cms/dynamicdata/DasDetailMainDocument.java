package com.disney.wdpro.ma.das.cms.dynamicdata;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDocument;", "", "version", "", "name", "common", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainCommon;", "details", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDetails;", "experienceTypes", "", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainExperienceType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainCommon;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDetails;Ljava/util/Map;)V", "getVersion", "()Ljava/lang/String;", "getName", "getCommon", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainCommon;", "getDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDetails;", "getExperienceTypes", "()Ljava/util/Map;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDetailMainDocument {
    private final DasDetailMainCommon common;
    private final DasDetailMainDetails details;
    private final Map<String, DasDetailMainExperienceType> experienceTypes;
    private final String name;
    private final String version;

    public DasDetailMainDocument(String str, String str2, DasDetailMainCommon dasDetailMainCommon, DasDetailMainDetails dasDetailMainDetails, Map<String, DasDetailMainExperienceType> map) {
        this.version = str;
        this.name = str2;
        this.common = dasDetailMainCommon;
        this.details = dasDetailMainDetails;
        this.experienceTypes = map;
    }

    public final DasDetailMainCommon getCommon() {
        return this.common;
    }

    public final DasDetailMainDetails getDetails() {
        return this.details;
    }

    public final Map<String, DasDetailMainExperienceType> getExperienceTypes() {
        return this.experienceTypes;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVersion() {
        return this.version;
    }
}
