package org.jivesoftware.smack.initializer;

import java.io.InputStream;
import java.net.URI;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jivesoftware.smack.SmackInitialization;
import org.jivesoftware.smack.provider.ProviderFileLoader;
import org.jivesoftware.smack.provider.ProviderManager;
import org.jivesoftware.smack.util.CloseableUtil;
import org.jivesoftware.smack.util.FileUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class UrlInitializer implements SmackInitializer {
    private static final Logger LOGGER = Logger.getLogger(UrlInitializer.class.getName());

    protected String getConfigUri() {
        return null;
    }

    protected String getProvidersUri() {
        return null;
    }

    @Override // org.jivesoftware.smack.initializer.SmackInitializer
    public List<Exception> initialize() {
        ClassLoader classLoader = getClass().getClassLoader();
        LinkedList linkedList = new LinkedList();
        String providersUri = getProvidersUri();
        InputStream streamForUri = null;
        if (providersUri != null) {
            try {
                try {
                    URI uriCreate = URI.create(providersUri);
                    streamForUri = FileUtils.getStreamForUri(uriCreate, classLoader);
                    LOGGER.log(Level.FINE, "Loading providers for providerUri [" + uriCreate + "]");
                    ProviderFileLoader providerFileLoader = new ProviderFileLoader(streamForUri, classLoader);
                    ProviderManager.addLoader(providerFileLoader);
                    linkedList.addAll(providerFileLoader.getLoadingExceptions());
                } catch (Exception e) {
                    LOGGER.log(Level.SEVERE, "Error trying to load provider file " + providersUri, (Throwable) e);
                    linkedList.add(e);
                }
                maybeClose(streamForUri);
            } catch (Throwable th) {
                maybeClose(streamForUri);
                throw th;
            }
        }
        String configUri = getConfigUri();
        try {
            if (configUri != null) {
                try {
                    streamForUri = FileUtils.getStreamForUri(URI.create(configUri), classLoader);
                    SmackInitialization.processConfigFile(streamForUri, linkedList, classLoader);
                } catch (Exception e2) {
                    linkedList.add(e2);
                }
            }
            return linkedList;
        } finally {
            maybeClose(streamForUri);
        }
    }

    private static void maybeClose(InputStream inputStream) {
        CloseableUtil.maybeClose(inputStream, LOGGER);
    }
}
