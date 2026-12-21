package org.jivesoftware.smackx.xdata.provider;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class FormFieldChildElementProviderManager {
    private static final Map<QName, FormFieldChildElementProvider<?>> providers = new ConcurrentHashMap();

    public static void addFormFieldChildElementProvider(FormFieldChildElementProvider<?>... formFieldChildElementProviderArr) {
        for (FormFieldChildElementProvider<?> formFieldChildElementProvider : formFieldChildElementProviderArr) {
            providers.put(formFieldChildElementProvider.getQName(), formFieldChildElementProvider);
        }
    }

    public static FormFieldChildElementProvider<?> addFormFieldChildElementProvider(QName qName, FormFieldChildElementProvider<?> formFieldChildElementProvider) {
        return providers.put(qName, formFieldChildElementProvider);
    }

    public static FormFieldChildElementProvider<?> getFormFieldChildElementProvider(QName qName) {
        return providers.get(qName);
    }
}
