package com.google.crypto.tink.internal;

import com.google.crypto.tink.Configuration;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public abstract class InternalConfiguration extends Configuration {
    public abstract <P> P wrap(KeysetHandleInterface keysetHandle, MonitoringAnnotations annotations, Class<P> clazz) throws GeneralSecurityException;

    public static InternalConfiguration createFromPrimitiveRegistry(PrimitiveRegistry registry) {
        return new InternalConfigurationImpl(registry);
    }

    private static class InternalConfigurationImpl extends InternalConfiguration {
        private final PrimitiveRegistry registry;

        private InternalConfigurationImpl(PrimitiveRegistry registry) {
            this.registry = registry;
        }

        @Override // com.google.crypto.tink.internal.InternalConfiguration
        public <P> P wrap(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class<P> cls) throws GeneralSecurityException {
            return (P) this.registry.wrap(keysetHandleInterface, monitoringAnnotations, cls);
        }
    }
}
