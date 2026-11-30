package com.disney.wdpro.facility.dto;

import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class DeepLinksDTO {
    private LinkDTO playAppDetail;

    private class LinkDTO {
        private String href;

        private LinkDTO() {
        }

        public String getUrl() {
            if (y.b(this.href)) {
                return null;
            }
            return this.href;
        }
    }

    public String getPlayAppDeepLinkUrl() {
        LinkDTO linkDTO = this.playAppDetail;
        if (linkDTO != null) {
            return linkDTO.getUrl();
        }
        return null;
    }
}
