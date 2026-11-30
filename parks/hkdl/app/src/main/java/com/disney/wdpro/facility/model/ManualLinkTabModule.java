package com.disney.wdpro.facility.model;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ManualLinkTabModule extends LinkTabModule {
    private List<ManualEntry> manualEntries;

    public static class ErrorStates {
        private String icon;
        private String iconBackground;
        private String iconColor;
        private String text;
        private String textColor;

        public String getIcon() {
            return this.icon;
        }

        public String getIconBackground() {
            return this.iconBackground;
        }

        public String getIconColor() {
            return this.iconColor;
        }

        public String getText() {
            return this.text;
        }

        public String getTextColor() {
            return this.textColor;
        }
    }

    public static class ManualEntry {
        private List<String> clientSpecified;
        private LinkTabModule.LinkCTA cta;
        private ErrorStates errorState;
        private MediaLinkInfo mediaLinkInfo;
        private List<TextEntry> textEntries;

        public List<String> getClientSpecified() {
            return this.clientSpecified;
        }

        public LinkTabModule.LinkCTA getCta() {
            return this.cta;
        }

        public ErrorStates getErrorState() {
            return this.errorState;
        }

        public MediaLinkInfo getMediaLinkInfo() {
            return this.mediaLinkInfo;
        }

        public List<TextEntry> getTextEntries() {
            return this.textEntries;
        }
    }

    public static class TextEntry {
        private String entryHintText;
        private int minRequiredChars;

        public String getEntryHintText() {
            return this.entryHintText;
        }

        public int getMinRequiredChars() {
            return this.minRequiredChars;
        }
    }

    public List<ManualEntry> getManualEntries() {
        return this.manualEntries;
    }
}
