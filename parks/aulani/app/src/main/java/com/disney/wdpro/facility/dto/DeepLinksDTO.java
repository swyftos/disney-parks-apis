package com.disney.wdpro.facility.dto;

import com.google.common.base.Strings;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class DeepLinksDTO {
    private LinkDTO playAppDetail;

    public String getPlayAppDeepLinkUrl() {
        LinkDTO linkDTO = this.playAppDetail;
        if (linkDTO != null) {
            return linkDTO.getUrl();
        }
        return null;
    }

    private class LinkDTO {
        private String href;

        private LinkDTO() {
        }

        public String getUrl() {
            if (Strings.isNullOrEmpty(this.href)) {
                return null;
            }
            return this.href;
        }
    }
}
