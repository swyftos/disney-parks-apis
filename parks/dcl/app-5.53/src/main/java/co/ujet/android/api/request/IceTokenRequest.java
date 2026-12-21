package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lco/ujet/android/api/request/IceTokenRequest;", "", "", "", "voipProviders", "[Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nIceTokenRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IceTokenRequest.kt\nco/ujet/android/api/request/IceTokenRequest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,10:1\n1557#2:11\n1628#2,3:12\n37#3,2:15\n*S KotlinDebug\n*F\n+ 1 IceTokenRequest.kt\nco/ujet/android/api/request/IceTokenRequest\n*L\n8#1:11\n8#1:12,3\n8#1:15,2\n*E\n"})
public final class IceTokenRequest {

    @SerializedName("voip_providers")
    private final String[] voipProviders;

    public IceTokenRequest(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "callTransportFactories");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((CallTransportFactory) it.next()).getTransportType());
        }
        this.voipProviders = (String[]) arrayList2.toArray(new String[0]);
    }
}
