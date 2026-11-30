package com.disney.wdpro.focus;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopupConfig {
    private Set<? extends Class<?>> ignoreClasses;
    private boolean isDebug;
    private String serverUrl;

    public static final class Builder {
        private Set<? extends Class<?>> ignoreClasses;
        private boolean isDebug;
        private String serverUrl;

        public final PopupConfig build() {
            PopupConfig popupConfig = new PopupConfig(null);
            popupConfig.setServerUrl(this.serverUrl);
            popupConfig.setIgnoreClasses(this.ignoreClasses);
            popupConfig.setDebug(this.isDebug);
            return popupConfig;
        }

        public final Builder setIgnoreClasses(Set set) {
            this.ignoreClasses = set;
            return this;
        }

        public final Builder setIsDebug(boolean z) {
            this.isDebug = z;
            return this;
        }

        public final Builder setServerUrl(String str) {
            this.serverUrl = str;
            return this;
        }
    }

    private PopupConfig() {
    }

    public /* synthetic */ PopupConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Set getIgnoreClasses() {
        return this.ignoreClasses;
    }

    public final String getServerUrl() {
        return this.serverUrl;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public final void setDebug(boolean z) {
        this.isDebug = z;
    }

    public final void setIgnoreClasses(Set set) {
        this.ignoreClasses = set;
    }

    public final void setServerUrl(String str) {
        this.serverUrl = str;
    }
}
