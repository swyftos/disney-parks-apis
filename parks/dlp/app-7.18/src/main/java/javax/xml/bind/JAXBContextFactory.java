package javax.xml.bind;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface JAXBContextFactory {
    JAXBContext createContext(String str, ClassLoader classLoader, Map<String, ?> map) throws JAXBException;

    JAXBContext createContext(Class<?>[] clsArr, Map<String, ?> map) throws JAXBException;
}
