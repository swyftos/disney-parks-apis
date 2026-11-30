package com.braze.storage;

import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.storage.DataStoreProvider;
import com.braze.support.BrazeLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 J2\u00020\u0001:\u0001JB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010#\u001a\u00020\t2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120!H\u0016¢\u0006\u0004\b#\u0010$J+\u0010(\u001a\u00020\t\"\u0004\b\u0000\u0010%2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b&\u0010'J3\u0010,\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010%*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\b\u0010)\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\u000f\"\b\b\u0000\u0010%*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u00010\u0018H\u0001¢\u0006\u0004\b/\u0010\u001bJ#\u00103\u001a\u00020\t\"\u0004\b\u0000\u0010%2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0001¢\u0006\u0004\b1\u00102J\u000f\u00105\u001a\u00020\tH\u0001¢\u0006\u0004\b4\u0010\u001fJ1\u00107\u001a\u00020\t2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120!H\u0001¢\u0006\u0004\b6\u0010$J+\u0010=\u001a\b\u0012\u0004\u0012\u00020:0<2\u0014\b\u0002\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0908H\u0004¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010AR&\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0<0B8$X¤\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/braze/storage/DataStoreProvider;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/braze/enums/DataStoreKey;", "key", "value", ResidentOffersDataFactory.EMPTY_STRING, "writeData", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Object;)V", "default", "readData", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Object;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "readBoolean", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Boolean;)Ljava/lang/Boolean;", ResidentOffersDataFactory.EMPTY_STRING, "readString", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "readInt", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Integer;)Ljava/lang/Integer;", ResidentOffersDataFactory.EMPTY_STRING, "Lk5/f$a;", "readAllData", "()Ljava/util/Map;", "clearData", "(Lcom/braze/enums/DataStoreKey;)V", "clearAllData", "()V", "updates", ResidentOffersDataFactory.EMPTY_STRING, "removals", "batchUpdate", "(Ljava/util/Map;Ljava/util/Set;)V", "T", "write$android_sdk_base_release", "(Lk5/f$a;Ljava/lang/Object;)V", "write", "defaultValue", "read$android_sdk_base_release", "(Lk5/f$a;Ljava/lang/Object;)Ljava/lang/Object;", "read", "contains", "(Lk5/f$a;)Z", "readAll$android_sdk_base_release", "readAll", "clear$android_sdk_base_release", "(Lk5/f$a;)V", "clear", "clearAll$android_sdk_base_release", "clearAll", "batchUpdates$android_sdk_base_release", "batchUpdates", ResidentOffersDataFactory.EMPTY_STRING, "Lg5/g;", "Lk5/f;", "migrations", "Lg5/i;", "createOrGetDataStore", "(Ljava/util/List;)Lg5/i;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Lkotlinx/coroutines/p0;", "getDataStoreScope$android_sdk_base_release", "()Lkotlinx/coroutines/p0;", "dataStoreScope", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DataStoreProvider {
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = BrazeLogger.getBrazeLogTag((Class<?>) DataStoreProvider.class);
    private static final List<ConcurrentHashMap<String, g5.i<k5.f>>> allCaches = new ArrayList();
    private static final Object scopeCreationLock = new Object();
    private static final ConcurrentHashMap<String, kotlinx.coroutines.p0> dataStoreScopeMap = new ConcurrentHashMap<>();

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0007\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0011\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R,\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/braze/storage/DataStoreProvider$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "key", "Lkotlinx/coroutines/p0;", "getOrCreateScopeForKey$android_sdk_base_release", "(Ljava/lang/String;)Lkotlinx/coroutines/p0;", "getOrCreateScopeForKey", "Ljava/util/concurrent/ConcurrentHashMap;", "Lg5/i;", "Lk5/f;", "cache", ResidentOffersDataFactory.EMPTY_STRING, "registerCache$android_sdk_base_release", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "registerCache", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "allCaches", "Ljava/util/List;", "scopeCreationLock", "Ljava/lang/Object;", "dataStoreScopeMap", "Ljava/util/concurrent/ConcurrentHashMap;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getOrCreateScopeForKey$lambda$3$lambda$2(String str, kotlinx.coroutines.p0 p0Var) {
            return "Creating new CoroutineScope for DataStore for key: " + str + " scope: " + p0Var;
        }

        public final kotlinx.coroutines.p0 getOrCreateScopeForKey$android_sdk_base_release(final String key) {
            final kotlinx.coroutines.p0 p0VarA;
            Intrinsics.checkNotNullParameter(key, "key");
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) DataStoreProvider.dataStoreScopeMap.get(key);
            if (p0Var != null && kotlinx.coroutines.q0.i(p0Var)) {
                return p0Var;
            }
            synchronized (DataStoreProvider.scopeCreationLock) {
                try {
                    p0VarA = (kotlinx.coroutines.p0) DataStoreProvider.dataStoreScopeMap.get(key);
                    if (p0VarA == null || !kotlinx.coroutines.q0.i(p0VarA)) {
                        p0VarA = kotlinx.coroutines.q0.a(BrazeCoroutineScope.INSTANCE.getCoroutineContext().plus(b3.b((f2) null, 1, (Object) null)));
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) DataStoreProvider.INSTANCE, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.z
                            public final Object invoke() {
                                return DataStoreProvider.Companion.getOrCreateScopeForKey$lambda$3$lambda$2(key, p0VarA);
                            }
                        }, 6, (Object) null);
                        DataStoreProvider.dataStoreScopeMap.put(key, p0VarA);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return p0VarA;
        }

        public final String getTAG() {
            return DataStoreProvider.TAG;
        }

        public final void registerCache$android_sdk_base_release(ConcurrentHashMap<String, g5.i<k5.f>> cache) {
            Intrinsics.checkNotNullParameter(cache, "cache");
            DataStoreProvider.allCaches.add(cache);
        }

        private Companion() {
        }
    }

    public DataStoreProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        INSTANCE.registerCache$android_sdk_base_release(getDataStoreCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File createOrGetDataStore$lambda$6$lambda$5(DataStoreProvider dataStoreProvider, String str) {
        File filesDir = dataStoreProvider.context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        return FilesKt.resolve(filesDir, "datastore/" + str + ".preferences_pb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readBoolean$lambda$2(DataStoreKey dataStoreKey, Boolean bool) {
        return "Not reading data with with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + bool + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readData$lambda$1(DataStoreKey dataStoreKey, Object obj) {
        return "Not reading data with with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + obj + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readInt$lambda$4(DataStoreKey dataStoreKey, Integer num) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + num + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readString$lambda$3(DataStoreKey dataStoreKey, String str) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String writeData$lambda$0(DataStoreKey dataStoreKey, Object obj) {
        return "Not storing data with key:'" + dataStoreKey + "' value:'" + obj + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type.";
    }

    public void batchUpdate(Map<String, ? extends Object> updates, Set<String> removals) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(removals, "removals");
        batchUpdates$android_sdk_base_release(updates, removals);
    }

    public final void batchUpdates$android_sdk_base_release(Map<String, ? extends Object> updates, Set<String> removals) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(removals, "removals");
        kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new q(this, removals, updates, null));
    }

    public final <T> void clear$android_sdk_base_release(k5.f.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new t(this, key, null));
    }

    public final void clearAll$android_sdk_base_release() {
        kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new v(this, null));
    }

    public void clearAllData() {
        clearAll$android_sdk_base_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void clearData(DataStoreKey key) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (o.a[key.getType().ordinal()]) {
            case 1:
                clear$android_sdk_base_release(k5.i.e(key.getKey()));
                return;
            case 2:
                clear$android_sdk_base_release(k5.i.c(key.getKey()));
                return;
            case 3:
                clear$android_sdk_base_release(k5.i.g(key.getKey()));
                return;
            case 4:
                clear$android_sdk_base_release(k5.i.a(key.getKey()));
                return;
            case 5:
                clear$android_sdk_base_release(k5.i.d(key.getKey()));
                return;
            case 6:
                clear$android_sdk_base_release(k5.i.f(key.getKey()));
                return;
            case 7:
                clear$android_sdk_base_release(k5.i.g(key.getKey()));
                return;
            case 8:
                clear$android_sdk_base_release(k5.i.g(key.getKey()));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public <T> boolean contains(k5.f.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Boolean) kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new z(this, key, null))).booleanValue();
    }

    public final g5.i<k5.f> createOrGetDataStore(List<? extends g5.g<k5.f>> migrations) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        final String dataStoreFileName = getDataStoreFileName();
        ConcurrentHashMap<String, g5.i<k5.f>> dataStoreCache = getDataStoreCache();
        g5.i<k5.f> iVarC = dataStoreCache.get(dataStoreFileName);
        if (iVarC == null) {
            iVarC = k5.e.c(k5.e.a, (h5.b) null, migrations, getDataStoreScope$android_sdk_base_release(), new Function0() { // from class: ag.w
                public final Object invoke() {
                    return DataStoreProvider.createOrGetDataStore$lambda$6$lambda$5(this.a, dataStoreFileName);
                }
            }, 1, (Object) null);
            g5.i<k5.f> iVarPutIfAbsent = dataStoreCache.putIfAbsent(dataStoreFileName, iVarC);
            if (iVarPutIfAbsent != null) {
                iVarC = iVarPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(iVarC, "getOrPut(...)");
        return iVarC;
    }

    public final Context getContext() {
        return this.context;
    }

    public abstract /* synthetic */ g5.i getDataStore();

    public abstract ConcurrentHashMap<String, g5.i<k5.f>> getDataStoreCache();

    public abstract /* synthetic */ String getDataStoreFileName();

    public final kotlinx.coroutines.p0 getDataStoreScope$android_sdk_base_release() {
        return INSTANCE.getOrCreateScopeForKey$android_sdk_base_release(getDataStoreFileName());
    }

    public final <T> T read$android_sdk_base_release(k5.f.a<T> key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new d0(this, defaultValue, key, null));
    }

    public final Map<k5.f.a<?>, Object> readAll$android_sdk_base_release() {
        return (Map) kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new e0(this, null));
    }

    public Map<k5.f.a<?>, Object> readAllData() {
        return readAll$android_sdk_base_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public Boolean readBoolean(final DataStoreKey key, final Boolean bool) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return (Boolean) read$android_sdk_base_release(k5.i.a(key.getKey()), bool);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.t
                public final Object invoke() {
                    return DataStoreProvider.readBoolean$lambda$2(key, bool);
                }
            }, 8, (Object) null);
            return bool;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public Object readData(final DataStoreKey key, final Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "default");
        try {
            switch (o.a[key.getType().ordinal()]) {
                case 1:
                    return read$android_sdk_base_release(k5.i.e(key.getKey()), (Integer) obj);
                case 2:
                    return read$android_sdk_base_release(k5.i.c(key.getKey()), (Double) obj);
                case 3:
                    return read$android_sdk_base_release(k5.i.g(key.getKey()), (String) obj);
                case 4:
                    return read$android_sdk_base_release(k5.i.a(key.getKey()), (Boolean) obj);
                case 5:
                    return read$android_sdk_base_release(k5.i.d(key.getKey()), (Float) obj);
                case 6:
                    return read$android_sdk_base_release(k5.i.f(key.getKey()), (Long) obj);
                case 7:
                    return read$android_sdk_base_release(k5.i.g(key.getKey()), (String) obj);
                case 8:
                    return read$android_sdk_base_release(k5.i.g(key.getKey()), (String) obj);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.v
                public final Object invoke() {
                    return DataStoreProvider.readData$lambda$1(key, obj);
                }
            }, 8, (Object) null);
            return obj;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public Integer readInt(final DataStoreKey key, final Integer num) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return (Integer) read$android_sdk_base_release(k5.i.e(key.getKey()), num);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.y
                public final Object invoke() {
                    return DataStoreProvider.readInt$lambda$4(key, num);
                }
            }, 8, (Object) null);
            return num;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public String readString(final DataStoreKey key, final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return (String) read$android_sdk_base_release(k5.i.g(key.getKey()), str);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.x
                public final Object invoke() {
                    return DataStoreProvider.readString$lambda$3(key, str);
                }
            }, 8, (Object) null);
            return str;
        }
    }

    public final <T> void write$android_sdk_base_release(k5.f.a<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        kotlinx.coroutines.i.e(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new l0(this, value, key, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void writeData(final DataStoreKey key, final Object value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            switch (o.a[key.getType().ordinal()]) {
                case 1:
                    write$android_sdk_base_release(k5.i.e(key.getKey()), (Integer) value);
                    return;
                case 2:
                    write$android_sdk_base_release(k5.i.c(key.getKey()), (Double) value);
                    return;
                case 3:
                    write$android_sdk_base_release(k5.i.g(key.getKey()), (String) value);
                    return;
                case 4:
                    write$android_sdk_base_release(k5.i.a(key.getKey()), (Boolean) value);
                    return;
                case 5:
                    write$android_sdk_base_release(k5.i.d(key.getKey()), (Float) value);
                    return;
                case 6:
                    write$android_sdk_base_release(k5.i.f(key.getKey()), (Long) value);
                    return;
                case 7:
                    write$android_sdk_base_release(k5.i.g(key.getKey()), (String) value);
                    return;
                case 8:
                    write$android_sdk_base_release(k5.i.g(key.getKey()), (String) value);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.u
                public final Object invoke() {
                    return DataStoreProvider.writeData$lambda$0(key, value);
                }
            }, 8, (Object) null);
        }
    }
}
