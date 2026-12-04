package com.braze.location;

import Ka.l;
import Q4.j;
import Ua.s;
import X4.f;
import X4.g;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.location.GooglePlayLocationUtils;
import com.braze.models.BrazeGeofence;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.GeofenceDataStoreProvider;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.LocationServices;
import hb.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.collections.q;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.x;
import ob.c;
import za.G;

/* JADX INFO: compiled from: GooglePlayLocationUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0014\u0010\u0015Jm\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\u001b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0004\u0012\u00020\u000f0\u001a2\u001a\b\u0002\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u000f0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J5\u0010!\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0015¨\u0006$"}, d2 = {"Lcom/braze/location/GooglePlayLocationUtils;", "", "<init>", "()V", "Lcom/braze/storage/GeofenceDataStoreProvider;", "dataStoreProvider", "", "Lcom/braze/models/BrazeGeofence;", "retrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release", "(Lcom/braze/storage/GeofenceDataStoreProvider;)Ljava/util/List;", "retrieveRegisteredGeofencesFromLocalStorage", "Landroid/content/Context;", "context", "", "obsoleteGeofenceIds", "Lza/G;", "removeGeofencesRegisteredWithGeofencingClient$android_sdk_location_release", "(Landroid/content/Context;Ljava/util/List;Lcom/braze/storage/GeofenceDataStoreProvider;)V", "removeGeofencesRegisteredWithGeofencingClient", "newGeofencesToRegister", "storeRegisteredGeofencesToLocalStorage$android_sdk_location_release", "(Ljava/util/List;Lcom/braze/storage/GeofenceDataStoreProvider;)V", "storeRegisteredGeofencesToLocalStorage", "desiredGeofencesToRegister", "Landroid/app/PendingIntent;", "geofenceRequestIntent", "Lkotlin/Function1;", "removalFunction", "registerFunction", "registerGeofencesWithGooglePlayIfNecessary", "(Landroid/content/Context;Ljava/util/List;Landroid/app/PendingIntent;Lcom/braze/storage/GeofenceDataStoreProvider;LKa/l;LKa/l;)V", "deleteRegisteredGeofenceCache", "(Lcom/braze/storage/GeofenceDataStoreProvider;)V", "registerGeofencesWithGeofencingClient", "(Landroid/content/Context;Ljava/util/List;Landroid/app/PendingIntent;Lcom/braze/storage/GeofenceDataStoreProvider;)V", "removeGeofencesFromLocalStorage", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
public final class GooglePlayLocationUtils {
    public static final GooglePlayLocationUtils INSTANCE = new GooglePlayLocationUtils();

    private GooglePlayLocationUtils() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void deleteRegisteredGeofenceCache(GeofenceDataStoreProvider dataStoreProvider) throws NoWhenBranchMatchedException {
        t.f(dataStoreProvider, "dataStoreProvider");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.w
            public final Object invoke() {
                return GooglePlayLocationUtils.deleteRegisteredGeofenceCache$lambda$21();
            }
        }, 7, (Object) null);
        dataStoreProvider.clearData(DataStoreKey.REGISTERED_GEOFENCES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteRegisteredGeofenceCache$lambda$21() {
        return "Deleting registered geofence cache.";
    }

    private final void registerGeofencesWithGeofencingClient(Context context, final List<BrazeGeofence> newGeofencesToRegister, PendingIntent geofenceRequestIntent, final GeofenceDataStoreProvider dataStoreProvider) {
        ArrayList arrayList = new ArrayList(q.v(newGeofencesToRegister, 10));
        Iterator<T> it = newGeofencesToRegister.iterator();
        while (it.hasNext()) {
            arrayList.add(GooglePlayLocationUtilsKt.toGeofence((BrazeGeofence) it.next()));
        }
        j jVarC = new j.a().b(arrayList).d(0).c();
        t.e(jVarC, "build(...)");
        X4.j jVarI = LocationServices.b(context).i(jVarC, geofenceRequestIntent);
        final l lVar = new l() { // from class: L2.W
            public final Object invoke(Object obj) {
                return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$24(newGeofencesToRegister, dataStoreProvider, (Void) obj);
            }
        };
        jVarI.g(new g() { // from class: L2.X
            public final void onSuccess(Object obj) {
                lVar.invoke(obj);
            }
        }).d(new f() { // from class: L2.Y
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void b(Exception exc) throws NoWhenBranchMatchedException {
                GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32(exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G registerGeofencesWithGeofencingClient$lambda$24(List list, GeofenceDataStoreProvider geofenceDataStoreProvider, Void r10) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        GooglePlayLocationUtils googlePlayLocationUtils = INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) googlePlayLocationUtils, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.U
            public final Object invoke() {
                return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$24$lambda$23();
            }
        }, 7, (Object) null);
        googlePlayLocationUtils.storeRegisteredGeofencesToLocalStorage$android_sdk_location_release(list, geofenceDataStoreProvider);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$24$lambda$23() {
        return "Geofences successfully registered with Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void registerGeofencesWithGeofencingClient$lambda$32(Exception exc) throws NoWhenBranchMatchedException {
        if (!(exc instanceof ApiException)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: L2.S
                public final Object invoke() {
                    return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32$lambda$31();
                }
            }, 4, (Object) null);
            return;
        }
        final int iB = ((ApiException) exc).b();
        if (iB == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.P
                public final Object invoke() {
                    return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32$lambda$29();
                }
            }, 7, (Object) null);
            return;
        }
        switch (iB) {
            case 1000:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.O
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32$lambda$28(iB);
                    }
                }, 6, (Object) null);
                break;
            case 1001:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.M
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32$lambda$26(iB);
                    }
                }, 6, (Object) null);
                break;
            case 1002:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.N
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32$lambda$27(iB);
                    }
                }, 6, (Object) null);
                break;
            default:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.Q
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGeofencingClient$lambda$32$lambda$30(iB);
                    }
                }, 6, (Object) null);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$32$lambda$26(int i5) {
        return "Geofences not registered with Google Play Services due to GEOFENCE_TOO_MANY_GEOFENCES: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$32$lambda$27(int i5) {
        return "Geofences not registered with Google Play Services due to GEOFENCE_TOO_MANY_PENDING_INTENTS: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$32$lambda$28(int i5) {
        return "Geofences not registered with Google Play Services due to GEOFENCE_NOT_AVAILABLE: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$32$lambda$29() {
        return "Received Geofence registration success code in failure block with Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$32$lambda$30(int i5) {
        return "Geofence pending result returned unknown status code: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGeofencingClient$lambda$32$lambda$31() {
        return "Geofence exception encountered while adding geofences.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void registerGeofencesWithGooglePlayIfNecessary(Context context, final List<BrazeGeofence> desiredGeofencesToRegister, PendingIntent geofenceRequestIntent, GeofenceDataStoreProvider dataStoreProvider, l<? super List<String>, G> removalFunction, l<? super List<BrazeGeofence>, G> registerFunction) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        t.f(desiredGeofencesToRegister, "desiredGeofencesToRegister");
        t.f(geofenceRequestIntent, "geofenceRequestIntent");
        t.f(dataStoreProvider, "dataStoreProvider");
        t.f(removalFunction, "removalFunction");
        t.f(registerFunction, "registerFunction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        GooglePlayLocationUtils googlePlayLocationUtils = INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) googlePlayLocationUtils, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.Z
            public final Object invoke() {
                return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$2(desiredGeofencesToRegister);
            }
        }, 6, (Object) null);
        try {
            List<BrazeGeofence> listRetrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release = googlePlayLocationUtils.retrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release(dataStoreProvider);
            LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(q.v(listRetrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release, 10)), 16));
            for (Object obj : listRetrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release) {
                linkedHashMap.put(((BrazeGeofence) obj).getId(), obj);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listRetrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release) {
                BrazeGeofence brazeGeofence = (BrazeGeofence) obj2;
                if (desiredGeofencesToRegister == null || !desiredGeofencesToRegister.isEmpty()) {
                    Iterator<T> it = desiredGeofencesToRegister.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!t.a(((BrazeGeofence) it.next()).getId(), brazeGeofence.getId()));
                }
                arrayList.add(obj2);
            }
            final ArrayList arrayList2 = new ArrayList(q.v(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((BrazeGeofence) it2.next()).getId());
            }
            final ArrayList arrayList3 = new ArrayList();
            for (final BrazeGeofence brazeGeofence2 : desiredGeofencesToRegister) {
                BrazeGeofence brazeGeofence3 = (BrazeGeofence) linkedHashMap.get(brazeGeofence2.getId());
                if (brazeGeofence3 == null || !brazeGeofence2.equivalentServerData(brazeGeofence3)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.a0
                        public final Object invoke() {
                            return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$7(brazeGeofence2);
                        }
                    }, 7, (Object) null);
                    arrayList3.add(brazeGeofence2);
                }
            }
            if (arrayList2.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.c0
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$9();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.b0
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$8(arrayList2);
                    }
                }, 7, (Object) null);
                removalFunction.invoke(arrayList2);
            }
            if (arrayList3.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.y
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$11();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.x
                    public final Object invoke() {
                        return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$10(arrayList3);
                    }
                }, 7, (Object) null);
                registerFunction.invoke(arrayList3);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: L2.z
                public final Object invoke() {
                    return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$12();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void registerGeofencesWithGooglePlayIfNecessary$default(final Context context, List list, final PendingIntent pendingIntent, final GeofenceDataStoreProvider geofenceDataStoreProvider, l lVar, l lVar2, int i5, Object obj) throws NoWhenBranchMatchedException {
        if ((i5 & 16) != 0) {
            lVar = new l() { // from class: L2.H
                public final Object invoke(Object obj2) {
                    return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$0(context, geofenceDataStoreProvider, (List) obj2);
                }
            };
        }
        l lVar3 = lVar;
        if ((i5 & 32) != 0) {
            lVar2 = new l() { // from class: L2.T
                public final Object invoke(Object obj2) {
                    return GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$lambda$1(context, pendingIntent, geofenceDataStoreProvider, (List) obj2);
                }
            };
        }
        registerGeofencesWithGooglePlayIfNecessary(context, list, pendingIntent, geofenceDataStoreProvider, lVar3, lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G registerGeofencesWithGooglePlayIfNecessary$lambda$0(Context context, GeofenceDataStoreProvider geofenceDataStoreProvider, List list) {
        t.f(list, "it");
        INSTANCE.removeGeofencesRegisteredWithGeofencingClient$android_sdk_location_release(context, list, geofenceDataStoreProvider);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G registerGeofencesWithGooglePlayIfNecessary$lambda$1(Context context, PendingIntent pendingIntent, GeofenceDataStoreProvider geofenceDataStoreProvider, List list) {
        t.f(list, "it");
        INSTANCE.registerGeofencesWithGeofencingClient(context, list, pendingIntent, geofenceDataStoreProvider);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$10(List list) {
        return "Registering " + list + " new geofences with Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$11() {
        return "No new geofences need to be registered with Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$12() {
        return "Exception while adding geofences.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$2(List list) {
        return "registerGeofencesWithGooglePlayIfNecessary called with " + list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$7(BrazeGeofence brazeGeofence) {
        return "Geofence with id: " + brazeGeofence.getId() + " is new or has been updated.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$8(List list) {
        return "Un-registering " + list + " obsolete geofences from Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerGeofencesWithGooglePlayIfNecessary$lambda$9() {
        return "No obsolete geofences need to be unregistered from Google Play Services.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void removeGeofencesFromLocalStorage(List<String> obsoleteGeofenceIds, GeofenceDataStoreProvider dataStoreProvider) throws NoWhenBranchMatchedException {
        String strB;
        List<BrazeGeofence> listE1 = q.e1(retrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release(dataStoreProvider));
        ArrayList arrayList = new ArrayList();
        for (BrazeGeofence brazeGeofence : listE1) {
            if (!obsoleteGeofenceIds.contains(brazeGeofence.getId())) {
                arrayList.add(brazeGeofence);
            }
        }
        final DataStoreKey dataStoreKey = DataStoreKey.REGISTERED_GEOFENCES;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$removeGeofencesFromLocalStorage$$inlined$writeList$1
                public final String invoke() {
                    return "Key " + dataStoreKey.getKey() + " is not a LIST type. Cannot write key:" + dataStoreKey.getKey();
                }
            }, 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                c cVarD = aVar.d();
                Qa.q qVarJ = O.j(BrazeGeofence.class);
                x.a("kotlinx.serialization.serializer.withModule");
                strB = aVar.b(new lb.f(r.b(cVarD, qVarJ)), arrayList);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$removeGeofencesFromLocalStorage$$inlined$writeList$2
                    public final String invoke() {
                        return "Failed to serialize data to JSON";
                    }
                }, 4, (Object) null);
                strB = arrayList instanceof Map ? "{}" : "[]";
            }
            dataStoreProvider.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$removeGeofencesFromLocalStorage$$inlined$writeList$3
                public final String invoke() {
                    return "Failed to write list to DataStore for key: " + dataStoreKey.getKey();
                }
            }, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G removeGeofencesRegisteredWithGeofencingClient$lambda$34(List list, GeofenceDataStoreProvider geofenceDataStoreProvider, Void r10) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        GooglePlayLocationUtils googlePlayLocationUtils = INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) googlePlayLocationUtils, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.D
            public final Object invoke() {
                return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$34$lambda$33();
            }
        }, 7, (Object) null);
        googlePlayLocationUtils.removeGeofencesFromLocalStorage(list, geofenceDataStoreProvider);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$34$lambda$33() {
        return "Geofences successfully un-registered with Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void removeGeofencesRegisteredWithGeofencingClient$lambda$42(Exception exc) throws NoWhenBranchMatchedException {
        if (!(exc instanceof ApiException)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: L2.L
                public final Object invoke() {
                    return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$41();
                }
            }, 4, (Object) null);
            return;
        }
        final int iB = ((ApiException) exc).b();
        if (iB == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.J
                public final Object invoke() {
                    return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$39();
                }
            }, 7, (Object) null);
            return;
        }
        switch (iB) {
            case 1000:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.I
                    public final Object invoke() {
                        return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$38(iB);
                    }
                }, 6, (Object) null);
                break;
            case 1001:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.F
                    public final Object invoke() {
                        return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$36(iB);
                    }
                }, 6, (Object) null);
                break;
            case 1002:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.G
                    public final Object invoke() {
                        return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$37(iB);
                    }
                }, 6, (Object) null);
                break;
            default:
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) INSTANCE, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.K
                    public final Object invoke() {
                        return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$40(iB);
                    }
                }, 6, (Object) null);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$36(int i5) {
        return "Geofences cannot be un-registered with Google Play Services due to GEOFENCE_TOO_MANY_GEOFENCES: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$37(int i5) {
        return "Geofences cannot be un-registered with Google Play Services due to GEOFENCE_TOO_MANY_PENDING_INTENTS: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$38(int i5) {
        return "Geofences cannot be un-registered with Google Play Services due to GEOFENCE_NOT_AVAILABLE: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$39() {
        return "Received Geofence un-registration success code in failure block with Google Play Services.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$40(int i5) {
        return "Geofence pending result returned unknown status code: " + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeGeofencesRegisteredWithGeofencingClient$lambda$42$lambda$41() {
        return "Geofence exception encountered while removing geofences.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String retrieveRegisteredGeofencesFromLocalStorage$lambda$13() {
        return "Did not find stored geofences.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String storeRegisteredGeofencesToLocalStorage$lambda$43(List list) {
        return "Writing registered geofences: " + list + " to local storage.";
    }

    public final void removeGeofencesRegisteredWithGeofencingClient$android_sdk_location_release(Context context, final List<String> obsoleteGeofenceIds, final GeofenceDataStoreProvider dataStoreProvider) {
        t.f(context, "context");
        t.f(obsoleteGeofenceIds, "obsoleteGeofenceIds");
        t.f(dataStoreProvider, "dataStoreProvider");
        X4.j jVarA = LocationServices.b(context).a(obsoleteGeofenceIds);
        final l lVar = new l() { // from class: L2.A
            public final Object invoke(Object obj) {
                return GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$34(obsoleteGeofenceIds, dataStoreProvider, (Void) obj);
            }
        };
        jVarA.g(new g() { // from class: L2.B
            public final void onSuccess(Object obj) {
                lVar.invoke(obj);
            }
        }).d(new f() { // from class: L2.C
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void b(Exception exc) throws NoWhenBranchMatchedException {
                GooglePlayLocationUtils.removeGeofencesRegisteredWithGeofencingClient$lambda$42(exc);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<BrazeGeofence> retrieveRegisteredGeofencesFromLocalStorage$android_sdk_location_release(GeofenceDataStoreProvider dataStoreProvider) throws NoWhenBranchMatchedException {
        List<BrazeGeofence> arrayList;
        List listK;
        t.f(dataStoreProvider, "dataStoreProvider");
        final DataStoreKey dataStoreKey = DataStoreKey.REGISTERED_GEOFENCES;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$retrieveRegisteredGeofencesFromLocalStorage$$inlined$readList$1
                public final String invoke() {
                    return "Key " + dataStoreKey.getKey() + " is not a LIST type. Returning empty list.";
                }
            }, 12, (Object) null);
            arrayList = new ArrayList<>();
        } else {
            try {
                Object data = dataStoreProvider.readData(dataStoreKey, "");
                t.d(data, "null cannot be cast to non-null type kotlin.String");
                final String str = (String) data;
                if (s.i0(str)) {
                    arrayList = new ArrayList<>();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (s.i0(str) || t.a(s.d1(str).toString(), "null")) {
                        listK = q.k();
                    } else {
                        try {
                            mb.b.a aVar = mb.b.d;
                            c cVarD = aVar.d();
                            Qa.q qVarJ = O.j(BrazeGeofence.class);
                            x.a("kotlinx.serialization.serializer.withModule");
                            listK = (List) aVar.a(new lb.f(r.b(cVarD, qVarJ)), str);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$retrieveRegisteredGeofencesFromLocalStorage$$inlined$readList$2
                                public final String invoke() {
                                    return "Failed to parse JSON list: '" + str + "'";
                                }
                            }, 4, (Object) null);
                            listK = q.k();
                        }
                    }
                    arrayList = q.e1(listK);
                }
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$retrieveRegisteredGeofencesFromLocalStorage$$inlined$readList$3
                    public final String invoke() {
                        return "Failed to read list from DataStore for key: " + dataStoreKey.getKey();
                    }
                }, 8, (Object) null);
                arrayList = new ArrayList<>();
            }
        }
        if (arrayList.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.E
                public final Object invoke() {
                    return GooglePlayLocationUtils.retrieveRegisteredGeofencesFromLocalStorage$lambda$13();
                }
            }, 7, (Object) null);
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void storeRegisteredGeofencesToLocalStorage$android_sdk_location_release(final List<BrazeGeofence> newGeofencesToRegister, GeofenceDataStoreProvider dataStoreProvider) throws NoWhenBranchMatchedException {
        String strB;
        t.f(newGeofencesToRegister, "newGeofencesToRegister");
        t.f(dataStoreProvider, "dataStoreProvider");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.V
            public final Object invoke() {
                return GooglePlayLocationUtils.storeRegisteredGeofencesToLocalStorage$lambda$43(newGeofencesToRegister);
            }
        }, 7, (Object) null);
        final DataStoreKey dataStoreKey = DataStoreKey.REGISTERED_GEOFENCES;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$storeRegisteredGeofencesToLocalStorage$$inlined$writeList$1
                public final String invoke() {
                    return "Key " + dataStoreKey.getKey() + " is not a LIST type. Cannot write key:" + dataStoreKey.getKey();
                }
            }, 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                c cVarD = aVar.d();
                Qa.q qVarJ = O.j(BrazeGeofence.class);
                x.a("kotlinx.serialization.serializer.withModule");
                strB = aVar.b(new lb.f(r.b(cVarD, qVarJ)), newGeofencesToRegister);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$storeRegisteredGeofencesToLocalStorage$$inlined$writeList$2
                    public final String invoke() {
                        return "Failed to serialize data to JSON";
                    }
                }, 4, (Object) null);
                strB = newGeofencesToRegister instanceof Map ? "{}" : "[]";
            }
            dataStoreProvider.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new Ka.a<String>() { // from class: com.braze.location.GooglePlayLocationUtils$storeRegisteredGeofencesToLocalStorage$$inlined$writeList$3
                public final String invoke() {
                    return "Failed to write list to DataStore for key: " + dataStoreKey.getKey();
                }
            }, 8, (Object) null);
        }
    }
}
