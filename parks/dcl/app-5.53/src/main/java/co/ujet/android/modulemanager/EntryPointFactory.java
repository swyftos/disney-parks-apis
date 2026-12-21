package co.ujet.android.modulemanager;

import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntryPointFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0014\u0010\u000b\u001a\u00020\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002J#\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0005¢\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0007\"\b\b\u0000\u0010\u000e*\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0005J!\u0010\u0011\u001a\u00020\u00122\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0002\b\u0014J+\u0010\u0015\u001a\u00020\u0012\"\b\b\u0000\u0010\u000e*\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00052\u0006\u0010\u0013\u001a\u0002H\u000e¢\u0006\u0002\u0010\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lco/ujet/android/modulemanager/EntryPointFactory;", "", "()V", "defaultEntryPoints", "", "Ljava/lang/Class;", "registeredEntryPoints", "", "hasCallEntryPoint", "", "hasChatEntryPoint", "hasEntryPointForType", "clazz", "provideEntryPoint", "T", "(Ljava/lang/Class;)Ljava/lang/Object;", "provideEntryPoints", "registerDefaultPoint", "", "entryPoint", "registerDefaultPoint$module_manager_release", "registerEntryPoint", "(Ljava/lang/Class;Ljava/lang/Object;)V", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EntryPointFactory {
    public static final EntryPointFactory INSTANCE = new EntryPointFactory();
    private static final Map<Class<?>, List<Object>> registeredEntryPoints = new LinkedHashMap();
    private static final Map<Class<?>, Object> defaultEntryPoints = new LinkedHashMap();

    private EntryPointFactory() {
    }

    static {
        ModuleManager moduleManager = ModuleManager.INSTANCE;
        if (moduleManager.getInitialized()) {
            return;
        }
        moduleManager.configure(new HashMap());
    }

    public final void registerDefaultPoint$module_manager_release(Class<?> clazz, Object entryPoint) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        defaultEntryPoints.put(clazz, entryPoint);
    }

    public final <T> void registerEntryPoint(Class<T> clazz, T entryPoint) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Map<Class<?>, List<Object>> map = registeredEntryPoints;
        List<Object> arrayList = map.get(clazz);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        map.put(clazz, CollectionsKt.plus(arrayList, entryPoint));
    }

    public final <T> T provideEntryPoint(Class<T> clazz) {
        T t;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<Object> list = registeredEntryPoints.get(clazz);
        List<Object> list2 = list instanceof List ? list : null;
        if (list2 != null && (t = (T) CollectionsKt.firstOrNull(list2)) != null) {
            return t;
        }
        T t2 = (T) defaultEntryPoints.get(clazz);
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of co.ujet.android.modulemanager.EntryPointFactory.provideEntryPoint");
        return t2;
    }

    public final <T> List<T> provideEntryPoints(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Collection collection = registeredEntryPoints.get(clazz);
        List<T> list = collection instanceof List ? (List) collection : null;
        List<T> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            return list;
        }
        Object obj = defaultEntryPoints.get(clazz);
        return CollectionsKt.listOfNotNull(obj != null ? obj : null);
    }

    private final boolean hasEntryPointForType(Class<?> clazz) {
        return !Intrinsics.areEqual(CollectionsKt.firstOrNull(provideEntryPoints(clazz)), defaultEntryPoints.get(clazz));
    }

    public final boolean hasChatEntryPoint() {
        return hasEntryPointForType(ChatTransportFactory.class);
    }

    public final boolean hasCallEntryPoint() {
        return hasEntryPointForType(CallTransportFactory.class);
    }
}
