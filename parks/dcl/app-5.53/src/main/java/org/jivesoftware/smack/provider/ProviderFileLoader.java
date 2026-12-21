package org.jivesoftware.smack.provider;

import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jivesoftware.smack.util.PacketParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ProviderFileLoader implements ProviderLoader {
    private static final Logger LOGGER = Logger.getLogger(ProviderFileLoader.class.getName());
    private List<Exception> exceptions;
    private final Collection<ExtensionProviderInfo> extProviders;
    private final Collection<IQProviderInfo> iqProviders;
    private final Collection<StreamFeatureProviderInfo> sfProviders;

    public ProviderFileLoader(InputStream inputStream) {
        this(inputStream, ProviderFileLoader.class.getClassLoader());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    public ProviderFileLoader(InputStream inputStream, ClassLoader classLoader) {
        byte b;
        this.iqProviders = new LinkedList();
        this.extProviders = new LinkedList();
        this.sfProviders = new LinkedList();
        this.exceptions = new LinkedList();
        try {
            try {
                XmlPullParser parserFor = PacketParserUtils.getParserFor(inputStream);
                XmlPullParser.Event eventType = parserFor.getEventType();
                do {
                    if (eventType == XmlPullParser.Event.START_ELEMENT) {
                        String name = parserFor.getName();
                        try {
                            if (!"smackProviders".equals(name)) {
                                parserFor.next();
                                parserFor.next();
                                String strNextText = parserFor.nextText();
                                parserFor.next();
                                parserFor.next();
                                String strNextText2 = parserFor.nextText();
                                parserFor.next();
                                parserFor.next();
                                String strNextText3 = parserFor.nextText();
                                try {
                                    Class<?> clsLoadClass = classLoader.loadClass(strNextText3);
                                    int iHashCode = name.hashCode();
                                    if (iHashCode != -797518000) {
                                        if (iHashCode != 80611175) {
                                            if (iHashCode == 1834143545 && name.equals("iqProvider")) {
                                                b = 0;
                                            } else {
                                                b = -1;
                                            }
                                        } else if (name.equals("streamFeatureProvider")) {
                                            b = 2;
                                        } else {
                                            b = -1;
                                        }
                                    } else if (name.equals("extensionProvider")) {
                                        b = 1;
                                    } else {
                                        b = -1;
                                    }
                                    if (b != 0) {
                                        if (b != 1) {
                                            if (b == 2) {
                                                this.sfProviders.add(new StreamFeatureProviderInfo(strNextText, strNextText2, (ExtensionElementProvider) clsLoadClass.getConstructor(null).newInstance(null)));
                                            } else {
                                                LOGGER.warning("Unknown provider type: " + name);
                                            }
                                        } else if (ExtensionElementProvider.class.isAssignableFrom(clsLoadClass)) {
                                            this.extProviders.add(new ExtensionProviderInfo(strNextText, strNextText2, (ExtensionElementProvider) clsLoadClass.getConstructor(null).newInstance(null)));
                                        } else {
                                            this.exceptions.add(new IllegalArgumentException(strNextText3 + " is not a PacketExtensionProvider"));
                                        }
                                    } else if (AbstractC0065IqProvider.class.isAssignableFrom(clsLoadClass)) {
                                        this.iqProviders.add(new IQProviderInfo(strNextText, strNextText2, (AbstractC0065IqProvider) clsLoadClass.getConstructor(null).newInstance(null)));
                                    } else {
                                        this.exceptions.add(new IllegalArgumentException(strNextText3 + " is not a IQProvider"));
                                    }
                                } catch (ClassNotFoundException e) {
                                    LOGGER.log(Level.SEVERE, "Could not find provider class", (Throwable) e);
                                    this.exceptions.add(e);
                                } catch (InstantiationException e2) {
                                    LOGGER.log(Level.SEVERE, "Could not instanciate " + strNextText3, (Throwable) e2);
                                    this.exceptions.add(e2);
                                }
                            }
                        } catch (IllegalArgumentException e3) {
                            LOGGER.log(Level.SEVERE, "Invalid provider type found [" + name + "] when expecting iqProvider or extensionProvider", (Throwable) e3);
                            this.exceptions.add(e3);
                        }
                    }
                    eventType = parserFor.next();
                } while (eventType != XmlPullParser.Event.END_DOCUMENT);
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            LOGGER.log(Level.SEVERE, "Unknown error occurred while parsing provider file", (Throwable) e4);
            this.exceptions.add(e4);
        }
    }

    @Override // org.jivesoftware.smack.provider.ProviderLoader
    public Collection<IQProviderInfo> getIQProviderInfo() {
        return this.iqProviders;
    }

    @Override // org.jivesoftware.smack.provider.ProviderLoader
    public Collection<ExtensionProviderInfo> getExtensionProviderInfo() {
        return this.extProviders;
    }

    @Override // org.jivesoftware.smack.provider.ProviderLoader
    public Collection<StreamFeatureProviderInfo> getStreamFeatureProviderInfo() {
        return this.sfProviders;
    }

    public List<Exception> getLoadingExceptions() {
        return Collections.unmodifiableList(this.exceptions);
    }
}
