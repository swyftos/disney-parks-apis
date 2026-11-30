package com.disney.wdpro.facility.model;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ExperienceCTAsModel {
    private List<String> channels;
    private Map<String, CTASection> ctas;
    private String id;
    private String lastUpdate;
    private String maxAppVersion;
    private String minAppVersion;
    private String name;
    private String version;

    public static class Analytics {
        private String action;
        private Map<String, String> data;

        public String getAction() {
            return this.action;
        }

        public Map<String, String> getData() {
            return this.data;
        }

        public void setAction(String str) {
            this.action = str;
        }

        public void setData(Map<String, String> map) {
            this.data = map;
        }
    }

    public static class CTASection {
        private Analytics analytics;
        private String componentName;
        private String contentType;
        private DeeplinkCta deeplinkCta;
        private Icon icon;
        private Title title;
        private Tooltip tooltip;

        public Analytics getAnalytics() {
            return this.analytics;
        }

        public String getComponentName() {
            return this.componentName;
        }

        public String getContentType() {
            return this.contentType;
        }

        public DeeplinkCta getDeeplinkCta() {
            return this.deeplinkCta;
        }

        public Icon getIcon() {
            return this.icon;
        }

        public Title getTitle() {
            return this.title;
        }

        public Tooltip getTooltip() {
            return this.tooltip;
        }

        public void setAnalytics(Analytics analytics) {
            this.analytics = analytics;
        }

        public void setComponentName(String str) {
            this.componentName = str;
        }

        public void setContentType(String str) {
            this.contentType = str;
        }

        public void setDeeplinkCta(DeeplinkCta deeplinkCta) {
            this.deeplinkCta = deeplinkCta;
        }

        public void setIcon(Icon icon) {
            this.icon = icon;
        }

        public void setTitle(Title title) {
            this.title = title;
        }

        public void setTooltip(Tooltip tooltip) {
            this.tooltip = tooltip;
        }
    }

    public static class DeeplinkCta {
        private String componentName;
        private String contentType;
        private String deepLink;

        public String getComponentName() {
            return this.componentName;
        }

        public String getContentType() {
            return this.contentType;
        }

        public String getDeepLink() {
            return this.deepLink;
        }

        public void setComponentName(String str) {
            this.componentName = str;
        }

        public void setContentType(String str) {
            this.contentType = str;
        }

        public void setDeepLink(String str) {
            this.deepLink = str;
        }
    }

    public static class Icon {
        private String hexCharacter;

        public String getHexCharacter() {
            return this.hexCharacter;
        }

        public void setHexCharacter(String str) {
            this.hexCharacter = str;
        }
    }

    public static class Title {
        private String accessibility;
        private String text;

        public String getAccessibility() {
            return this.accessibility;
        }

        public String getText() {
            return this.text;
        }

        public void setAccessibility(String str) {
            this.accessibility = str;
        }

        public void setText(String str) {
            this.text = str;
        }
    }

    public static class Tooltip {
        private Title text;
        private Title title;

        public Title getText() {
            return this.text;
        }

        public Title getTitle() {
            return this.title;
        }

        public void setText(Title title) {
            this.text = title;
        }

        public void setTitle(Title title) {
            this.title = title;
        }
    }

    public List<String> getChannels() {
        return this.channels;
    }

    public Map<String, CTASection> getCtas() {
        return this.ctas;
    }

    public String getId() {
        return this.id;
    }

    public String getLastUpdate() {
        return this.lastUpdate;
    }

    public String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }

    public void setChannels(List<String> list) {
        this.channels = list;
    }

    public void setCtas(Map<String, CTASection> map) {
        this.ctas = map;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setLastUpdate(String str) {
        this.lastUpdate = str;
    }

    public void setMaxAppVersion(String str) {
        this.maxAppVersion = str;
    }

    public void setMinAppVersion(String str) {
        this.minAppVersion = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
