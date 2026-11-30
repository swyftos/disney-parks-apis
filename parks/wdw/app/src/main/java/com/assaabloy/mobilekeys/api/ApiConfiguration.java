package com.assaabloy.mobilekeys.api;

import com.assaabloy.mobilekeys.api.analytics.AnalyticsConfiguration;
import com.assaabloy.mobilekeys.api.hce.NfcConfiguration;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.mobilekeys.api.network.NetworkConfiguration;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.common.annotation.Experimental;
import com.assaabloy.mobilekeys.common.c.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;

/* JADX INFO: loaded from: classes13.dex */
public class ApiConfiguration {
    private final AnalyticsConfiguration analyticsConfiguration;
    private final String appIdForNotification;
    private final String applicationDescription;
    private final String applicationId;
    private final byte[] csrAttributes;
    private final Environment environment;
    private final EventParameters eventParameters;
    private final NetworkParameters networkParameters;
    private final NfcParameters nfcParameters;
    private final boolean useKeyStore;

    public static class Builder {
        private String applicationDescription;
        private String applicationId;
        private Environment environment;
        private String appIdForNotification = ResidentOffersDataFactory.EMPTY_STRING;
        private NfcParameters nfcParameters = new NfcConfiguration.Builder().build();
        private NetworkParameters networkParameters = new NetworkConfiguration.Builder().build();
        private EventParameters eventParameters = new EventConfiguration.Builder().build();
        private boolean useKeyStore = false;
        private byte[] csrAttributes = new byte[0];
        private AnalyticsConfiguration analyticsConfiguration = new AnalyticsConfiguration.Builder().build();

        public ApiConfiguration build() {
            if (h.e((CharSequence) this.applicationId)) {
                throw new IllegalArgumentException("Application id must be specified");
            }
            if (h.e((CharSequence) this.applicationDescription)) {
                throw new IllegalArgumentException("Application description must be specified");
            }
            return new ApiConfiguration(this.applicationId, this.applicationDescription, this.environment, this.nfcParameters, this.networkParameters, this.eventParameters, this.appIdForNotification, this.analyticsConfiguration, this.useKeyStore, this.csrAttributes);
        }

        public Builder setAnalyticsConfiguration(AnalyticsConfiguration analyticsConfiguration) {
            this.analyticsConfiguration = analyticsConfiguration;
            return this;
        }

        public Builder setAppIdForNotification(String str) {
            this.appIdForNotification = str;
            return this;
        }

        public Builder setApplicationDescription(String str) {
            this.applicationDescription = str;
            return this;
        }

        public Builder setApplicationId(String str) {
            this.applicationId = str;
            return this;
        }

        @Experimental
        public Builder setCsrAttributes(byte[] bArr) {
            this.csrAttributes = bArr;
            return this;
        }

        public Builder setEnvironment(Environment environment) {
            this.environment = environment;
            return this;
        }

        public Builder setEventParameters(EventParameters eventParameters) {
            this.eventParameters = eventParameters;
            return this;
        }

        public Builder setNetworkParameters(NetworkParameters networkParameters) {
            this.networkParameters = networkParameters;
            return this;
        }

        public Builder setNfcParameters(NfcParameters nfcParameters) {
            this.nfcParameters = nfcParameters;
            return this;
        }

        public Builder useKeyStore(boolean z) {
            this.useKeyStore = z;
            return this;
        }
    }

    ApiConfiguration(String str, String str2, Environment environment, NfcParameters nfcParameters, NetworkParameters networkParameters, EventParameters eventParameters, String str3, AnalyticsConfiguration analyticsConfiguration, boolean z, byte[] bArr) {
        this.applicationId = str;
        this.applicationDescription = str2;
        this.environment = environment;
        this.nfcParameters = nfcParameters;
        this.networkParameters = networkParameters;
        this.eventParameters = eventParameters;
        this.appIdForNotification = str3;
        this.analyticsConfiguration = analyticsConfiguration;
        this.useKeyStore = z;
        this.csrAttributes = bArr;
    }

    public AnalyticsConfiguration analyticsConfiguration() {
        return this.analyticsConfiguration;
    }

    public String appIdForNotification() {
        return this.appIdForNotification;
    }

    public String applicationDescription() {
        return this.applicationDescription;
    }

    public String applicationId() {
        return this.applicationId;
    }

    public Environment environment() {
        return this.environment;
    }

    public EventParameters eventParameters() {
        return this.eventParameters;
    }

    public byte[] getCsrAttributes() {
        return this.csrAttributes;
    }

    public boolean isUseKeyStore() {
        return this.useKeyStore;
    }

    public NetworkParameters networkParameters() {
        return this.networkParameters;
    }

    public NfcParameters nfcParameters() {
        return this.nfcParameters;
    }
}
