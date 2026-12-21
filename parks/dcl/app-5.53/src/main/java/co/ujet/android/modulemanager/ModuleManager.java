package co.ujet.android.modulemanager;

import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.call.DefaultCallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory;
import co.ujet.android.modulemanager.entrypoints.chat.DefaultChatTransportFactory;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import co.ujet.android.modulemanager.entrypoints.ui.UjetUI;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModuleManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lco/ujet/android/modulemanager/ModuleManager;", "", "()V", "initialized", "", "getInitialized", "()Z", "setInitialized", "(Z)V", "configure", "", "configurationsMap", "", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModuleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleManager.kt\nco/ujet/android/modulemanager/ModuleManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1855#2,2:38\n*S KotlinDebug\n*F\n+ 1 ModuleManager.kt\nco/ujet/android/modulemanager/ModuleManager\n*L\n31#1:38,2\n*E\n"})
public final class ModuleManager {
    public static final ModuleManager INSTANCE = new ModuleManager();
    private static boolean initialized;

    private ModuleManager() {
    }

    public final boolean getInitialized() {
        return initialized;
    }

    public final void setInitialized(boolean z) {
        initialized = z;
    }

    static {
        EntryPointFactory entryPointFactory = EntryPointFactory.INSTANCE;
        entryPointFactory.registerDefaultPoint$module_manager_release(Cobrowse.class, Cobrowse.INSTANCE.getDefaultImplementation$module_manager_release());
        entryPointFactory.registerDefaultPoint$module_manager_release(ChatTransportFactory.class, DefaultChatTransportFactory.INSTANCE);
        entryPointFactory.registerDefaultPoint$module_manager_release(CallTransportFactory.class, DefaultCallTransportFactory.INSTANCE);
        entryPointFactory.registerDefaultPoint$module_manager_release(Logger.class, Logger.INSTANCE);
        entryPointFactory.registerDefaultPoint$module_manager_release(UjetUI.class, UjetUI.INSTANCE.getDefaultImplementation());
        entryPointFactory.registerDefaultPoint$module_manager_release(Configuration.class, Configuration.INSTANCE.getDefaultImplementation$module_manager_release());
    }

    public final void configure(Map<String, ? extends Object> configurationsMap) {
        Intrinsics.checkNotNullParameter(configurationsMap, "configurationsMap");
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(Configurable.class);
        Intrinsics.checkNotNullExpressionValue(serviceLoaderLoad, "load(Configurable::class.java)");
        Iterator it = serviceLoaderLoad.iterator();
        while (it.hasNext()) {
            ((Configurable) it.next()).configure(configurationsMap);
        }
        initialized = true;
    }
}
