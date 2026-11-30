package com.snap.nloader.android;

import com.snap.camerakit.internal.t74;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class NloaderImpl {
    private boolean bridgeLibraryIsLoaded;
    private boolean configIsFrozen;
    private DsoPostLoadInitPropertiesProvider dsoPostLoadInitPropertiesProvider;
    private NativeComponentsLayout layout;
    private LoadComponentDelegate loadComponentDelegate;
    private NativeComponentBridge nativeBridge;
    private final Set<String> initializedComponents = new HashSet();
    private final Set<String> componentsWithActiveExports = new HashSet();
    private final Set<String> loadedLibraries = new HashSet();

    private void ensureNativeBridgeIsReady() {
        if (this.bridgeLibraryIsLoaded) {
            return;
        }
        this.loadComponentDelegate.loadLibrary(this.nativeBridge.nativeLibraryName());
        this.bridgeLibraryIsLoaded = true;
    }

    private void failIfConfigIsFrozen() {
        if (this.configIsFrozen) {
            throw new IllegalStateException("Activation API was used already, too late to reconfigure");
        }
    }

    private void freezeConfig() {
        if (this.configIsFrozen) {
            return;
        }
        if (this.layout == null) {
            throw new IllegalStateException("components layout is missing");
        }
        if (this.loadComponentDelegate == null) {
            throw new IllegalStateException("load delegate is missing");
        }
        if (this.nativeBridge == null) {
            throw new IllegalStateException("native bridge is missing");
        }
        this.configIsFrozen = true;
    }

    private NativeComponentsLayout.ComponentHostInfo getHostInfo(String str) {
        NativeComponentsLayout.ComponentHostInfo componentHostInfo = this.layout.getComponentHostInfo(str);
        if (componentHostInfo != null) {
            return componentHostInfo;
        }
        throw new IllegalArgumentException("unknown component: " + str);
    }

    private void loadLibraryCached(String str) {
        if (this.loadedLibraries.contains(str)) {
            return;
        }
        this.loadComponentDelegate.loadLibrary(str);
        this.loadedLibraries.add(str);
        this.nativeBridge.invokeDsoPostLoadInitializer(str, this.dsoPostLoadInitPropertiesProvider);
    }

    public void activateNativeComponentExports(String str) {
        freezeConfig();
        if (this.componentsWithActiveExports.contains(str)) {
            return;
        }
        NativeComponentsLayout.ComponentHostInfo hostInfo = getHostInfo(str);
        if (!this.initializedComponents.contains(str)) {
            throw new IllegalStateException(t74.a("Component ", str, " must be explicitly initialized before activating its exports"));
        }
        ensureNativeBridgeIsReady();
        this.nativeBridge.registerComponentExports(str, hostInfo.hostLibraryName, hostInfo.nativeEntrySymbol, hostInfo.nativeEntryKind);
        this.componentsWithActiveExports.add(str);
    }

    public void initializeNativeComponent(String str) {
        freezeConfig();
        if (this.initializedComponents.contains(str)) {
            return;
        }
        ensureNativeBridgeIsReady();
        NativeComponentsLayout.ComponentHostInfo hostInfo = getHostInfo(str);
        String str2 = hostInfo.hostLibraryName;
        Iterator<String> it = this.layout.getRuntimeDependenciesOrdered(str2).iterator();
        while (it.hasNext()) {
            loadLibraryCached(it.next());
        }
        loadLibraryCached(str2);
        this.nativeBridge.invokeJniInitializer(hostInfo.hostLibraryName, hostInfo.nativeEntrySymbol, hostInfo.nativeEntryKind);
        this.nativeBridge.registerComponentImports(str, hostInfo.hostLibraryName, hostInfo.nativeEntrySymbol, hostInfo.nativeEntryKind);
        this.initializedComponents.add(str);
    }

    public void setDsoPostLoadInitPropertiesProvider(DsoPostLoadInitPropertiesProvider dsoPostLoadInitPropertiesProvider) {
        failIfConfigIsFrozen();
        this.dsoPostLoadInitPropertiesProvider = dsoPostLoadInitPropertiesProvider;
    }

    public void setLoadComponentDelegate(LoadComponentDelegate loadComponentDelegate) {
        failIfConfigIsFrozen();
        if (loadComponentDelegate == null) {
            throw new IllegalArgumentException("Delegate can not be null");
        }
        this.loadComponentDelegate = loadComponentDelegate;
    }

    public void setNativeComponentBridge(NativeComponentBridge nativeComponentBridge) {
        failIfConfigIsFrozen();
        if (nativeComponentBridge == null) {
            throw new IllegalArgumentException("Native bridge can not be null");
        }
        this.nativeBridge = nativeComponentBridge;
    }

    public void setNativeComponentsLayout(NativeComponentsLayout nativeComponentsLayout) {
        failIfConfigIsFrozen();
        if (nativeComponentsLayout == null) {
            throw new IllegalArgumentException("Layout can not be null");
        }
        this.layout = nativeComponentsLayout;
    }
}
