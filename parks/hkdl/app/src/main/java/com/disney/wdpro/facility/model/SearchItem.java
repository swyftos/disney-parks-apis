package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SearchItem implements Serializable {
    private static final long serialVersionUID = -8034930290515668629L;
    private com.google.common.base.m<String> id = com.google.common.base.m.a();
    private com.google.common.base.m<String> type = com.google.common.base.m.a();
    private com.google.common.base.m<String> entityType = com.google.common.base.m.a();
    private com.google.common.base.m<String> listImageUrl = com.google.common.base.m.a();
    private com.google.common.base.m<String> iconId = com.google.common.base.m.a();
    private com.google.common.base.m<String> title = com.google.common.base.m.a();
    private com.google.common.base.m<SearchLink> deepLink = com.google.common.base.m.a();
    private com.google.common.base.m<String> subtitle = com.google.common.base.m.a();
    private com.google.common.base.m<String> subcopy = com.google.common.base.m.a();
    private com.google.common.base.m<String> description = com.google.common.base.m.a();
    private com.google.common.base.m<String> detailImageUrl = com.google.common.base.m.a();
    private com.google.common.base.m<CardCTA> primaryCta = com.google.common.base.m.a();
    private com.google.common.base.m<CardCTA> secondaryCta = com.google.common.base.m.a();
    private com.google.common.base.m<CardCTA> moduleCta = com.google.common.base.m.a();
    private com.google.common.base.m<List<String>> badgeLabel = com.google.common.base.m.a();
    private com.google.common.base.m<Icon> icon = com.google.common.base.m.a();

    public List<String> getBadgeLabel() {
        return (List) this.badgeLabel.g();
    }

    public String getDeepLinkUrl() {
        if (this.deepLink.d()) {
            return ((SearchLink) this.deepLink.c()).getUrl();
        }
        return null;
    }

    public String getDescription() {
        return (String) this.description.g();
    }

    public String getDetailImageUrl() {
        return (String) this.detailImageUrl.g();
    }

    public SearchItemType getEntityType() {
        return SearchItemType.findByType((String) this.entityType.g());
    }

    public Icon getIcon() {
        return (Icon) this.icon.g();
    }

    public String getIconId() {
        return (String) this.iconId.g();
    }

    public String getId() {
        return (String) this.id.g();
    }

    public String getListImageUrl() {
        return (String) this.listImageUrl.g();
    }

    public CardCTA getModuleCta() {
        return (CardCTA) this.moduleCta.g();
    }

    public CardCTA getPrimaryCta() {
        return (CardCTA) this.primaryCta.g();
    }

    public CardCTA getSecondaryCta() {
        return (CardCTA) this.secondaryCta.g();
    }

    public String getSubcopy() {
        return (String) this.subcopy.g();
    }

    public String getSubtitle() {
        return (String) this.subtitle.g();
    }

    public String getTitle() {
        return (String) this.title.g();
    }

    public SearchItemType getType() {
        if (this.entityType.d()) {
            return SearchItemType.findByType((String) this.entityType.c());
        }
        if (this.type.d()) {
            return SearchItemType.findByType((String) this.type.c());
        }
        return null;
    }
}
