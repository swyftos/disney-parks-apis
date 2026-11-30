package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.managers.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketsandpasses.service.api.tms.EntitlementRequestData;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface FetchDataAccessor {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class FetchConfig {
        private static final /* synthetic */ FetchConfig[] $VALUES = $values();
        public static final FetchConfig INCLUDE_RENEWAL_INFO;
        public static final FetchConfig INCLUDE_UPGRADE_INFO;

        /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor$FetchConfig$1, reason: invalid class name */
        final enum AnonymousClass1 extends FetchConfig {
            @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor.FetchConfig
            public void configure(EntitlementRequestData.Builder builder) {
                builder.includeRenewalInformation(true);
            }

            @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor.FetchConfig
            public boolean shouldUseCacheData() {
                return true;
            }

            private AnonymousClass1(String str, int i) {
                super(str, i);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor$FetchConfig$2, reason: invalid class name */
        final enum AnonymousClass2 extends FetchConfig {
            @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor.FetchConfig
            public void configure(EntitlementRequestData.Builder builder) {
                builder.includeUpgradeInformation(true);
            }

            @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor.FetchConfig
            public boolean shouldUseCacheData() {
                return false;
            }

            private AnonymousClass2(String str, int i) {
                super(str, i);
            }
        }

        private static /* synthetic */ FetchConfig[] $values() {
            return new FetchConfig[]{INCLUDE_RENEWAL_INFO, INCLUDE_UPGRADE_INFO};
        }

        static {
            INCLUDE_RENEWAL_INFO = new AnonymousClass1("INCLUDE_RENEWAL_INFO", 0);
            INCLUDE_UPGRADE_INFO = new AnonymousClass2("INCLUDE_UPGRADE_INFO", 1);
        }

        public static FetchConfig valueOf(String str) {
            return (FetchConfig) Enum.valueOf(FetchConfig.class, str);
        }

        public static FetchConfig[] values() {
            return (FetchConfig[]) $VALUES.clone();
        }

        public abstract void configure(EntitlementRequestData.Builder builder);

        public abstract boolean shouldUseCacheData();

        private FetchConfig(String str, int i) {
            super(str, i);
        }
    }

    @UIEvent
    ResponseEvent fetchData(FetchConfig fetchConfig);
}
