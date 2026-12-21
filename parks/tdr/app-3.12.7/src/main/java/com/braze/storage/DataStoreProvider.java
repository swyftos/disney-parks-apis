package com.braze.storage;

import Xa.C2053i;
import Xa.C2057k;
import Xa.L;
import Xa.M;
import Xa.S0;
import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.storage.DataStoreProvider;
import com.braze.support.BrazeLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5346f;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 T2\u00020\u0001:\u0001TB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030!\u0012\u0004\u0012\u00020\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J1\u0010+\u001a\u00020\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010 2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0016¢\u0006\u0004\b+\u0010,J+\u00100\u001a\u00020\n\"\u0004\b\u0000\u0010-2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u000f\u001a\u00028\u0000H\u0001¢\u0006\u0004\b.\u0010/J3\u00104\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010-*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b2\u00103J'\u00107\u001a\u00020\u0015\"\b\b\u0000\u0010-*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0001¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030!\u0012\u0004\u0012\u00020\u00010 H\u0001¢\u0006\u0004\b9\u0010#J#\u0010=\u001a\u00020\n\"\u0004\b\u0000\u0010-2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0001¢\u0006\u0004\b;\u0010<J\u000f\u0010?\u001a\u00020\nH\u0001¢\u0006\u0004\b>\u0010'J1\u0010A\u001a\u00020\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010 2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)H\u0001¢\u0006\u0004\b@\u0010,J+\u0010G\u001a\b\u0012\u0004\u0012\u00020D0F2\u0014\b\u0002\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0BH\u0004¢\u0006\u0004\bG\u0010HR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010KR&\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0F0L8$X¤\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lcom/braze/storage/DataStoreProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "message", "", "throwable", "Lza/G;", "publishException", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/braze/enums/DataStoreKey;", "key", "value", "writeData", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Object;)V", "default", "readData", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Object;)Ljava/lang/Object;", "", "readBoolean", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "readString", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/String;)Ljava/lang/String;", "", "readInt", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "readLong", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Long;)Ljava/lang/Long;", "", "Lz0/f$a;", "readAllData", "()Ljava/util/Map;", "clearData", "(Lcom/braze/enums/DataStoreKey;)V", "clearAllData", "()V", "updates", "", "removals", "batchUpdate", "(Ljava/util/Map;Ljava/util/Set;)V", "T", "write$android_sdk_base_release", "(Lz0/f$a;Ljava/lang/Object;)V", "write", "defaultValue", "read$android_sdk_base_release", "(Lz0/f$a;Ljava/lang/Object;)Ljava/lang/Object;", "read", "contains$android_sdk_base_release", "(Lz0/f$a;)Z", "contains", "(Lcom/braze/enums/DataStoreKey;)Z", "readAll$android_sdk_base_release", "readAll", "clear$android_sdk_base_release", "(Lz0/f$a;)V", "clear", "clearAll$android_sdk_base_release", "clearAll", "batchUpdates$android_sdk_base_release", "batchUpdates", "", "Lv0/f;", "Lz0/f;", "migrations", "Lv0/h;", "createOrGetDataStore", "(Ljava/util/List;)Lv0/h;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "LXa/L;", "getDataStoreScope$android_sdk_base_release", "()LXa/L;", "dataStoreScope", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DataStoreProvider {
    private static com.braze.events.e eventPublisher;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = BrazeLogger.getBrazeLogTag((Class<?>) DataStoreProvider.class);
    private static final List<ConcurrentHashMap<String, InterfaceC5348h<p327z0.f>>> allCaches = new ArrayList();
    private static final Object scopeCreationLock = new Object();
    private static final ConcurrentHashMap<String, L> dataStoreScopeMap = new ConcurrentHashMap<>();

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0011\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R,\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/braze/storage/DataStoreProvider$Companion;", "", "<init>", "()V", "", "key", "LXa/L;", "getOrCreateScopeForKey$android_sdk_base_release", "(Ljava/lang/String;)LXa/L;", "getOrCreateScopeForKey", "Ljava/util/concurrent/ConcurrentHashMap;", "Lv0/h;", "Lz0/f;", "cache", "Lza/G;", "registerCache$android_sdk_base_release", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "registerCache", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Lcom/braze/events/e;", "eventPublisher", "Lcom/braze/events/e;", "getEventPublisher$android_sdk_base_release", "()Lcom/braze/events/e;", "setEventPublisher$android_sdk_base_release", "(Lcom/braze/events/e;)V", "PERSISTENT_DATASTORE_PREFIX", "BRAZE_DATASTORE_PREFIX", "RUNTIME_CONFIG_PREFIX", "", "FILE_DELETE_MAX_RETRIES", "I", "", "FILE_DELETE_RETRY_DELAY_MS", "J", "", "allCaches", "Ljava/util/List;", "scopeCreationLock", "Ljava/lang/Object;", "dataStoreScopeMap", "Ljava/util/concurrent/ConcurrentHashMap;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getOrCreateScopeForKey$lambda$3$lambda$2(String str, L l10) {
            return "Creating new CoroutineScope for DataStore for key: " + str + " scope: " + l10;
        }

        public final L getOrCreateScopeForKey$android_sdk_base_release(final String key) {
            final L lA;
            C4448t.f(key, "key");
            L l10 = (L) DataStoreProvider.dataStoreScopeMap.get(key);
            if (l10 != null && M.d(l10)) {
                return l10;
            }
            synchronized (DataStoreProvider.scopeCreationLock) {
                try {
                    lA = (L) DataStoreProvider.dataStoreScopeMap.get(key);
                    if (lA == null || !M.d(lA)) {
                        lA = M.a(BrazeCoroutineScope.INSTANCE.getCoroutineContext().plus(S0.b(null, 1, null)));
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) DataStoreProvider.INSTANCE, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.B
                            @Override // Ka.a
                            public final Object invoke() {
                                return DataStoreProvider.Companion.getOrCreateScopeForKey$lambda$3$lambda$2(key, lA);
                            }
                        }, 6, (Object) null);
                        DataStoreProvider.dataStoreScopeMap.put(key, lA);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lA;
        }

        public final String getTAG() {
            return DataStoreProvider.TAG;
        }

        public final void registerCache$android_sdk_base_release(ConcurrentHashMap<String, InterfaceC5348h<p327z0.f>> cache) {
            C4448t.f(cache, "cache");
            if (DataStoreProvider.allCaches.contains(cache)) {
                return;
            }
            DataStoreProvider.allCaches.add(cache);
        }

        public final void setEventPublisher$android_sdk_base_release(com.braze.events.e eVar) {
            DataStoreProvider.eventPublisher = eVar;
        }

        private Companion() {
        }
    }

    public DataStoreProvider(Context context) {
        C4448t.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        C4448t.e(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        INSTANCE.registerCache$android_sdk_base_release(getDataStoreCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File createOrGetDataStore$lambda$9$lambda$6(DataStoreProvider dataStoreProvider, String str) {
        File filesDir = dataStoreProvider.context.getFilesDir();
        C4448t.e(filesDir, "getFilesDir(...)");
        return Ia.f.i(filesDir, "datastore/" + str + ".preferences_pb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p327z0.f createOrGetDataStore$lambda$9$lambda$8(String str, DataStoreProvider dataStoreProvider, CorruptionException exception) {
        C4448t.f(exception, "exception");
        final String str2 = "DataStore file corrupted for " + str + ", resetting to empty preferences";
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) exception, false, new Ka.a() { // from class: a3.z
            @Override // Ka.a
            public final Object invoke() {
                return DataStoreProvider.createOrGetDataStore$lambda$9$lambda$8$lambda$7(str2);
            }
        }, 8, (Object) null);
        dataStoreProvider.publishException(str2, exception);
        return p327z0.g.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishException(String message, Throwable throwable) {
        com.braze.events.e eVar = eventPublisher;
        if (eVar == null) {
            return;
        }
        try {
            C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new b0(eVar, message, throwable, null), 3, null);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.v
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.publishException$lambda$10();
                }
            }, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publishException$lambda$10() {
        return "Failed to publish exception";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readBoolean$lambda$2(DataStoreKey dataStoreKey, Boolean bool) {
        return "Not reading data with with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type - expected boolean. Returning default value:'" + bool + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readInt$lambda$4(DataStoreKey dataStoreKey, Integer num) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type - expected int. Returning default value:'" + num + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readLong$lambda$5(DataStoreKey dataStoreKey, Long l10) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type - expected long. Returning default value:'" + l10 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readString$lambda$3(DataStoreKey dataStoreKey, String str) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type - expected string. Returning default value:'" + str + "'";
    }

    public void batchUpdate(Map<String, ? extends Object> updates, Set<String> removals) throws InterruptedException {
        C4448t.f(updates, "updates");
        C4448t.f(removals, "removals");
        batchUpdates$android_sdk_base_release(updates, removals);
    }

    public final void batchUpdates$android_sdk_base_release(Map<String, ? extends Object> updates, Set<String> removals) throws InterruptedException {
        C4448t.f(updates, "updates");
        C4448t.f(removals, "removals");
        C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new s(this, updates, removals, null));
    }

    public final <T> void clear$android_sdk_base_release(z0.f.a<T> key) throws InterruptedException {
        C4448t.f(key, "key");
        C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new u(this, key, null));
    }

    public final void clearAll$android_sdk_base_release() throws InterruptedException {
        C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new w(this, null));
    }

    public void clearAllData() throws InterruptedException {
        clearAll$android_sdk_base_release();
    }

    public void clearData(DataStoreKey key) throws InterruptedException {
        C4448t.f(key, "key");
        switch (q.f24749a[key.getType().ordinal()]) {
            case 1:
                clear$android_sdk_base_release(p327z0.i.e(key.getKey()));
                return;
            case 2:
                clear$android_sdk_base_release(p327z0.i.c(key.getKey()));
                return;
            case 3:
                clear$android_sdk_base_release(p327z0.i.g(key.getKey()));
                return;
            case 4:
                clear$android_sdk_base_release(p327z0.i.a(key.getKey()));
                return;
            case 5:
                clear$android_sdk_base_release(p327z0.i.d(key.getKey()));
                return;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                clear$android_sdk_base_release(p327z0.i.f(key.getKey()));
                return;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                clear$android_sdk_base_release(p327z0.i.g(key.getKey()));
                return;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                clear$android_sdk_base_release(p327z0.i.g(key.getKey()));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public boolean contains(DataStoreKey key) {
        C4448t.f(key, "key");
        switch (q.f24749a[key.getType().ordinal()]) {
            case 1:
                return contains$android_sdk_base_release(p327z0.i.e(key.getKey()));
            case 2:
                return contains$android_sdk_base_release(p327z0.i.c(key.getKey()));
            case 3:
                return contains$android_sdk_base_release(p327z0.i.g(key.getKey()));
            case 4:
                return contains$android_sdk_base_release(p327z0.i.a(key.getKey()));
            case 5:
                return contains$android_sdk_base_release(p327z0.i.d(key.getKey()));
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return contains$android_sdk_base_release(p327z0.i.f(key.getKey()));
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return contains$android_sdk_base_release(p327z0.i.g(key.getKey()));
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return contains$android_sdk_base_release(p327z0.i.g(key.getKey()));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final <T> boolean contains$android_sdk_base_release(z0.f.a<T> key) {
        C4448t.f(key, "key");
        return ((Boolean) C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new a0(this, key, null))).booleanValue();
    }

    public final InterfaceC5348h<p327z0.f> createOrGetDataStore(List<? extends InterfaceC5346f<p327z0.f>> migrations) {
        C4448t.f(migrations, "migrations");
        final String dataStoreFileName = getDataStoreFileName();
        ConcurrentHashMap<String, InterfaceC5348h<p327z0.f>> dataStoreCache = getDataStoreCache();
        InterfaceC5348h<p327z0.f> interfaceC5348hB = dataStoreCache.get(dataStoreFileName);
        if (interfaceC5348hB == null) {
            interfaceC5348hB = p327z0.e.f61239a.b(new p288w0.b<>(new Ka.l() { // from class: a3.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DataStoreProvider.createOrGetDataStore$lambda$9$lambda$8(dataStoreFileName, this, (CorruptionException) obj);
                }
            }), migrations, getDataStoreScope$android_sdk_base_release(), new Ka.a() { // from class: a3.t
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.createOrGetDataStore$lambda$9$lambda$6(this.f14585a, dataStoreFileName);
                }
            });
            InterfaceC5348h<p327z0.f> interfaceC5348hPutIfAbsent = dataStoreCache.putIfAbsent(dataStoreFileName, interfaceC5348hB);
            if (interfaceC5348hPutIfAbsent != null) {
                interfaceC5348hB = interfaceC5348hPutIfAbsent;
            }
        }
        C4448t.e(interfaceC5348hB, "getOrPut(...)");
        return interfaceC5348hB;
    }

    public final Context getContext() {
        return this.context;
    }

    public abstract /* synthetic */ InterfaceC5348h getDataStore();

    public abstract ConcurrentHashMap<String, InterfaceC5348h<p327z0.f>> getDataStoreCache();

    public abstract /* synthetic */ String getDataStoreFileName();

    public final L getDataStoreScope$android_sdk_base_release() {
        return INSTANCE.getOrCreateScopeForKey$android_sdk_base_release(getDataStoreFileName());
    }

    public final <T> T read$android_sdk_base_release(z0.f.a<T> key, T defaultValue) {
        C4448t.f(key, "key");
        return (T) C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new f0(this, key, defaultValue, null));
    }

    public final Map<z0.f.a<?>, Object> readAll$android_sdk_base_release() {
        return (Map) C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new g0(this, null));
    }

    public Map<z0.f.a<?>, Object> readAllData() {
        return readAll$android_sdk_base_release();
    }

    public Boolean readBoolean(final DataStoreKey key, final Boolean bool) {
        C4448t.f(key, "key");
        try {
            return (Boolean) read$android_sdk_base_release(p327z0.i.a(key.getKey()), bool);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.r
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.readBoolean$lambda$2(key, bool);
                }
            }, 8, (Object) null);
            return bool;
        }
    }

    public Object readData(DataStoreKey key, Object obj) {
        C4448t.f(key, "key");
        try {
            switch (q.f24749a[key.getType().ordinal()]) {
                case 1:
                    z0.f.a<Integer> aVarE = p327z0.i.e(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.Int");
                    return read$android_sdk_base_release(aVarE, (Integer) obj);
                case 2:
                    z0.f.a<Double> aVarC = p327z0.i.c(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.Double");
                    return read$android_sdk_base_release(aVarC, (Double) obj);
                case 3:
                    z0.f.a<String> aVarG = p327z0.i.g(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.String");
                    return read$android_sdk_base_release(aVarG, (String) obj);
                case 4:
                    z0.f.a<Boolean> aVarA = p327z0.i.a(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    return read$android_sdk_base_release(aVarA, (Boolean) obj);
                case 5:
                    z0.f.a<Float> aVarD = p327z0.i.d(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.Float");
                    return read$android_sdk_base_release(aVarD, (Float) obj);
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    z0.f.a<Long> aVarF = p327z0.i.f(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.Long");
                    return read$android_sdk_base_release(aVarF, (Long) obj);
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    z0.f.a<String> aVarG2 = p327z0.i.g(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.String");
                    return read$android_sdk_base_release(aVarG2, (String) obj);
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    z0.f.a<String> aVarG3 = p327z0.i.g(key.getKey());
                    C4448t.d(obj, "null cannot be cast to non-null type kotlin.String");
                    return read$android_sdk_base_release(aVarG3, (String) obj);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            final String str = "Not reading data with key:'" + key + "' type:'" + key.getType() + "' due to mismatched data type. Returning default value:'" + obj + "'";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.x
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.readData$lambda$1(str);
                }
            }, 8, (Object) null);
            publishException(str, e10);
            return obj;
        }
    }

    public Integer readInt(final DataStoreKey key, final Integer num) {
        C4448t.f(key, "key");
        try {
            return (Integer) read$android_sdk_base_release(p327z0.i.e(key.getKey()), num);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.w
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.readInt$lambda$4(key, num);
                }
            }, 8, (Object) null);
            return num;
        }
    }

    public Long readLong(final DataStoreKey key, final Long l10) {
        C4448t.f(key, "key");
        try {
            return (Long) read$android_sdk_base_release(p327z0.i.f(key.getKey()), l10);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.A
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.readLong$lambda$5(key, l10);
                }
            }, 4, (Object) null);
            return l10;
        }
    }

    public String readString(final DataStoreKey key, final String str) {
        C4448t.f(key, "key");
        try {
            return (String) read$android_sdk_base_release(p327z0.i.g(key.getKey()), str);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.s
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.readString$lambda$3(key, str);
                }
            }, 8, (Object) null);
            return str;
        }
    }

    public final <T> void write$android_sdk_base_release(z0.f.a<T> key, T value) throws InterruptedException {
        C4448t.f(key, "key");
        C2053i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new n0(this, value, key, null));
    }

    public void writeData(DataStoreKey key, Object value) {
        C4448t.f(key, "key");
        C4448t.f(value, "value");
        try {
            switch (q.f24749a[key.getType().ordinal()]) {
                case 1:
                    write$android_sdk_base_release(p327z0.i.e(key.getKey()), (Integer) value);
                    return;
                case 2:
                    write$android_sdk_base_release(p327z0.i.c(key.getKey()), (Double) value);
                    return;
                case 3:
                    write$android_sdk_base_release(p327z0.i.g(key.getKey()), (String) value);
                    return;
                case 4:
                    write$android_sdk_base_release(p327z0.i.a(key.getKey()), (Boolean) value);
                    return;
                case 5:
                    write$android_sdk_base_release(p327z0.i.d(key.getKey()), (Float) value);
                    return;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    write$android_sdk_base_release(p327z0.i.f(key.getKey()), (Long) value);
                    return;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    write$android_sdk_base_release(p327z0.i.g(key.getKey()), (String) value);
                    return;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    write$android_sdk_base_release(p327z0.i.g(key.getKey()), (String) value);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            final String str = "Not storing data with key:'" + key + "' value:'" + value + "' type:'" + key.getType() + "' due to mismatched data type.";
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.y
                @Override // Ka.a
                public final Object invoke() {
                    return DataStoreProvider.writeData$lambda$0(str);
                }
            }, 8, (Object) null);
            publishException(str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createOrGetDataStore$lambda$9$lambda$8$lambda$7(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readData$lambda$1(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String writeData$lambda$0(String str) {
        return str;
    }
}
