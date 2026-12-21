package co.ujet.android.api.request;

import co.ujet.android.common.log.UjetLogEntity;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.commons.libs.uson.Uson;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R,\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lco/ujet/android/api/request/LogsRequest;", "Ljava/io/Serializable;", "", "logsCount", "I", "getLogsCount", "()I", "", "", "", "", "logs", "Ljava/util/List;", "getLogs", "()Ljava/util/List;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLogsRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogsRequest.kt\nco/ujet/android/api/request/LogsRequest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1557#2:25\n1628#2,3:26\n*S KotlinDebug\n*F\n+ 1 LogsRequest.kt\nco/ujet/android/api/request/LogsRequest\n*L\n14#1:25\n14#1:26,3\n*E\n"})
public final class LogsRequest implements Serializable {
    public static final Uson a;

    @SerializedName("logs")
    private final List<Map<String, Object>> logs;

    @SerializedName("num_of_logs")
    private final int logsCount;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/request/LogsRequest$Companion;", "", "Lco/ujet/android/commons/libs/uson/Serializer;", "serializer", "Lco/ujet/android/commons/libs/uson/Serializer;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    static {
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        a = uson;
    }

    public LogsRequest(List list) {
        Intrinsics.checkNotNullParameter(list, "logsData");
        this.logsCount = list.size();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((UjetLogEntity) it.next()).getLogData());
        }
        this.logs = arrayList;
    }

    public final String a() {
        String strSerialize = a.serialize(this);
        Intrinsics.checkNotNullExpressionValue(strSerialize, "serializer.serialize(this@LogsRequest)");
        return strSerialize;
    }
}
