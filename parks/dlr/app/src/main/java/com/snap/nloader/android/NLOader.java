package com.snap.nloader.android;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class NLOader {
    private static final NloaderImpl impl = new NloaderImpl();

    public static synchronized void activateNativeComponentExports(String str) {
        impl.activateNativeComponentExports(str);
    }

    public static synchronized void initializeNativeComponent(String str) {
        impl.initializeNativeComponent(str);
    }

    public static synchronized void setDsoPostLoadInitPropertiesProvider(DsoPostLoadInitPropertiesProvider dsoPostLoadInitPropertiesProvider) {
        impl.setDsoPostLoadInitPropertiesProvider(dsoPostLoadInitPropertiesProvider);
    }

    public static synchronized void setLoadComponentDelegate(LoadComponentDelegate loadComponentDelegate) {
        NloaderImpl nloaderImpl = impl;
        nloaderImpl.setLoadComponentDelegate(loadComponentDelegate);
        nloaderImpl.setNativeComponentBridge(new DefaultNativeComponentBridge(loadComponentDelegate));
    }

    public static synchronized void setNativeComponentsLayout(NativeComponentsLayout nativeComponentsLayout) {
        impl.setNativeComponentsLayout(nativeComponentsLayout);
    }
}
