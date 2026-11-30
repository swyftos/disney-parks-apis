package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class SearchItem implements Serializable {
    private static final long serialVersionUID = -8034930290515668629L;
    private com.google.common.base.p<String> id = com.google.common.base.p.a();
    private com.google.common.base.p<String> type = com.google.common.base.p.a();
    private com.google.common.base.p<String> entityType = com.google.common.base.p.a();
    private com.google.common.base.p<String> listImageUrl = com.google.common.base.p.a();
    private com.google.common.base.p<String> iconId = com.google.common.base.p.a();
    private com.google.common.base.p<String> title = com.google.common.base.p.a();
    private com.google.common.base.p<SearchLink> deepLink = com.google.common.base.p.a();
    private com.google.common.base.p<String> subtitle = com.google.common.base.p.a();
    private com.google.common.base.p<String> subcopy = com.google.common.base.p.a();
    private com.google.common.base.p<String> description = com.google.common.base.p.a();
    private com.google.common.base.p<String> detailImageUrl = com.google.common.base.p.a();
    private com.google.common.base.p<CardCTA> primaryCta = com.google.common.base.p.a();
    private com.google.common.base.p<CardCTA> secondaryCta = com.google.common.base.p.a();
    private com.google.common.base.p<CardCTA> moduleCta = com.google.common.base.p.a();
    private com.google.common.base.p<List<String>> badgeLabel = com.google.common.base.p.a();
    private com.google.common.base.p<Icon> icon = com.google.common.base.p.a();

    public List<String> getBadgeLabel() {
        return (List) this.badgeLabel.h();
    }

    public String getDeepLinkUrl() {
        if (this.deepLink.d()) {
            return ((SearchLink) this.deepLink.c()).getUrl();
        }
        return null;
    }

    public String getDescription() {
        return (String) this.description.h();
    }

    public String getDetailImageUrl() {
        return (String) this.detailImageUrl.h();
    }

    public SearchItemType getEntityType() {
        return SearchItemType.findByType((String) this.entityType.h());
    }

    public Icon getIcon() {
        return (Icon) this.icon.h();
    }

    public String getIconId() {
        return (String) this.iconId.h();
    }

    public String getId() {
        return (String) this.id.h();
    }

    public String getListImageUrl() {
        return (String) this.listImageUrl.h();
    }

    public CardCTA getModuleCta() {
        return (CardCTA) this.moduleCta.h();
    }

    public CardCTA getPrimaryCta() {
        return (CardCTA) this.primaryCta.h();
    }

    public CardCTA getSecondaryCta() {
        return (CardCTA) this.secondaryCta.h();
    }

    public String getSubcopy() {
        return (String) this.subcopy.h();
    }

    public String getSubtitle() {
        return (String) this.subtitle.h();
    }

    public String getTitle() {
        return (String) this.title.h();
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
