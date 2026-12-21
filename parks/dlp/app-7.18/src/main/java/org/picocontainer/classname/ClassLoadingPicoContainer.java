package org.picocontainer.classname;

import java.net.URL;
import org.picocontainer.MutablePicoContainer;
import org.picocontainer.PicoContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface ClassLoadingPicoContainer extends MutablePicoContainer {
    ClassLoadingPicoContainer addChildContainer(String str, PicoContainer picoContainer);

    ClassPathElement addClassLoaderURL(URL url);

    ClassLoader getComponentClassLoader();

    ClassLoadingPicoContainer makeChildContainer(String str);
}
