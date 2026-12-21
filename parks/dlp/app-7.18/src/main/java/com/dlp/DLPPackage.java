package com.dlp;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class DLPPackage implements ReactPackage {
    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HeadingManager(reactApplicationContext));
        arrayList.add(new Version(reactApplicationContext));
        arrayList.add(new TCWrapper(reactApplicationContext));
        arrayList.add(new FlagSecure(reactApplicationContext));
        arrayList.add(new BluetoothManager(reactApplicationContext));
        arrayList.add(new DLPModule(reactApplicationContext));
        arrayList.add(new OpenSettings(reactApplicationContext));
        return arrayList;
    }
}
