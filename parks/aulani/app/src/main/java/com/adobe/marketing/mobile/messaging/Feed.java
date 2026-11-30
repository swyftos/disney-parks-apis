package com.adobe.marketing.mobile.messaging;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Deprecated
public class Feed {
    private final List<FeedItem> items;
    private final String name;
    private final Surface surface;

    public Feed(String str, Surface surface, List<FeedItem> list) {
        this.name = str;
        this.surface = surface;
        this.items = list;
    }

    public String getName() {
        return this.name;
    }

    public String getSurfaceUri() {
        Surface surface = this.surface;
        if (surface == null) {
            return null;
        }
        return surface.getUri();
    }

    public List<FeedItem> getItems() {
        return this.items;
    }
}
