package org.picocontainer.containers;

import org.picocontainer.PicoContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class SystemPropertiesPicoContainer extends PropertiesPicoContainer {
    public SystemPropertiesPicoContainer() {
        this(null);
    }

    public SystemPropertiesPicoContainer(PicoContainer picoContainer) {
        super(System.getProperties(), picoContainer);
    }

    @Override // org.picocontainer.containers.PropertiesPicoContainer, org.picocontainer.containers.AbstractDelegatingPicoContainer
    public String toString() {
        return "[SysProps]:" + super.getDelegate().toString();
    }
}
