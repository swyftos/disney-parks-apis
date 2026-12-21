package com.wdpr.ee.ra.rahybrid.pluginStore;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.RAPluginFactory;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PluginStoreFactory {
    public static final String TAG = "PluginStoreFactory";
    private static PluginStore pluginStore;

    public static PluginStore makePluginStore(List<PluginConfig> list, List<Class<? extends Plugin>> list2) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        if (list2 == null) {
            list2 = Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(RAPluginFactory.makePlugins(list));
        for (PluginConfig pluginConfig : list) {
            Iterator<Class<? extends Plugin>> it = list2.iterator();
            while (it.hasNext()) {
                Plugin pluginInstance = getPluginInstance(it.next(), pluginConfig);
                if (pluginInstance != null && pluginInstance.getId().equals(pluginConfig.getId())) {
                    arrayList.add(pluginInstance);
                    break;
                }
            }
        }
        InMemoryPluginStore inMemoryPluginStore = new InMemoryPluginStore(arrayList);
        pluginStore = inMemoryPluginStore;
        return inMemoryPluginStore;
    }

    public static PluginStore getPluginStore() {
        return pluginStore;
    }

    private static Plugin getPluginInstance(Class<? extends Plugin> cls, PluginConfig pluginConfig) {
        try {
            return cls.getConstructor(PluginConfig.class).newInstance(pluginConfig);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            RAHybridLog.e(TAG, e.getMessage(), e);
            return null;
        }
    }
}
