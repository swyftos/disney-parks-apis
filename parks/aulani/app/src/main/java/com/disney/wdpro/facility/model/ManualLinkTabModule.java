package com.disney.wdpro.facility.model;

import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ManualLinkTabModule extends LinkTabModule {
    private List<ManualEntry> manualEntries;

    public List<ManualEntry> getManualEntries() {
        return this.manualEntries;
    }

    public static class ManualEntry {
        private List<String> clientSpecified;
        private LinkTabModule.LinkCTA cta;
        private ErrorStates errorState;
        private MediaLinkInfo mediaLinkInfo;
        private List<TextEntry> textEntries;

        public MediaLinkInfo getMediaLinkInfo() {
            return this.mediaLinkInfo;
        }

        public LinkTabModule.LinkCTA getCta() {
            return this.cta;
        }

        public List<TextEntry> getTextEntries() {
            return this.textEntries;
        }

        public List<String> getClientSpecified() {
            return this.clientSpecified;
        }

        @Nullable
        public ErrorStates getErrorState() {
            return this.errorState;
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

    public static class ErrorStates {
        private String icon;
        private String iconBackground;
        private String iconColor;
        private String text;
        private String textColor;

        @Nullable
        public String getIcon() {
            return this.icon;
        }

        @Nullable
        public String getIconColor() {
            return this.iconColor;
        }

        @Nullable
        public String getText() {
            return this.text;
        }

        @Nullable
        public String getTextColor() {
            return this.textColor;
        }

        @Nullable
        public String getIconBackground() {
            return this.iconBackground;
        }
    }
}
