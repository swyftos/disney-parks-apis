package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class SAYTItem implements Serializable {
    private static final long serialVersionUID = -4475228558515491593L;
    private com.google.common.base.p<SearchLink> deepLink;
    private String emphasizedTitle;
    private com.google.common.base.p<String> iconId;
    private String id;
    private com.google.common.base.p<String> type;

    public SAYTItem() {
        this.type = com.google.common.base.p.a();
        this.iconId = com.google.common.base.p.a();
        this.deepLink = com.google.common.base.p.a();
    }

    public String getDeepLinkUrl() {
        if (this.deepLink.d()) {
            return ((SearchLink) this.deepLink.c()).getUrl();
        }
        return null;
    }

    public String getEmphasizedTitle() {
        return this.emphasizedTitle;
    }

    public String getIconId() {
        return (String) this.iconId.h();
    }

    public String getId() {
        return this.id;
    }

    public SearchItemType getType() {
        return SearchItemType.findByType((String) this.type.h());
    }

    public SAYTItem(String str, String str2, String str3) {
        this.type = com.google.common.base.p.a();
        this.iconId = com.google.common.base.p.a();
        this.deepLink = com.google.common.base.p.a();
        this.id = str;
        this.iconId = com.google.common.base.p.e(str2);
        this.emphasizedTitle = str3;
    }
}
