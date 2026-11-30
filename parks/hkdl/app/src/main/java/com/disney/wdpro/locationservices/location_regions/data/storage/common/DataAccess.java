package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0001H¦@¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0002\u0010\bJ\u0019\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0002\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "DataType", "QueryParam", C4Constants.LogDomain.DEFAULT, "create", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "param", "(Ljava/lang/Object;Ljava/lang/Object;)V", "read", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "(Ljava/lang/Object;)V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DataAccess<DataType, QueryParam> {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void create$default(DataAccess dataAccess, Object obj, Object obj2, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        dataAccess.create(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void delete$default(DataAccess dataAccess, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        dataAccess.delete(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object read$default(DataAccess dataAccess, Object obj, Continuation continuation, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: read");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        return dataAccess.read(obj, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void update$default(DataAccess dataAccess, Object obj, Object obj2, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        dataAccess.update(obj, obj2);
    }

    void create(DataType data, QueryParam param);

    void delete(QueryParam param);

    Object read(QueryParam queryparam, Continuation<? super DataType> continuation);

    void update(DataType data, QueryParam param);
}
