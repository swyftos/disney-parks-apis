package com.disney.wdpro.facility.model;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MediaLinkInfo {
    private String icon;
    private List<MediaLinkItem> items;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public List<MediaLinkItem> getItems() {
        return this.items;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public static class MediaLinkItem {
        private String icon;
        private String text;

        public String getIcon() {
            return this.icon;
        }

        public String getText() {
            return this.text;
        }
    }
}
