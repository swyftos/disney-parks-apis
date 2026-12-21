package com.adobe.marketing.mobile.messaging;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
