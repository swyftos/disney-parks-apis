package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SearchItem implements Serializable {
    private static final long serialVersionUID = -8034930290515668629L;
    private String id;
    private Optional<String> type = Optional.absent();
    private Optional<String> listImageUrl = Optional.absent();
    private Optional<String> iconId = Optional.absent();
    private Optional<String> title = Optional.absent();
    private Optional<SearchLink> deepLink = Optional.absent();

    public String getId() {
        return this.id;
    }

    public SearchItemType getType() {
        return SearchItemType.findByType((String) this.type.orNull());
    }

    public String getListImageUrl() {
        return (String) this.listImageUrl.orNull();
    }

    public String getIconId() {
        return (String) this.iconId.orNull();
    }

    public String getTitle() {
        return (String) this.title.orNull();
    }

    public String getDeepLinkUrl() {
        if (this.deepLink.isPresent()) {
            return ((SearchLink) this.deepLink.get()).getUrl();
        }
        return null;
    }
}
