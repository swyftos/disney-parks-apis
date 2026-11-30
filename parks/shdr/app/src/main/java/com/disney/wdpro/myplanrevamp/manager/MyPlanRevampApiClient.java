package com.disney.wdpro.myplanrevamp.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient;", "", "cancelDspEntitlements", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient$MyPlanCancelDspEvent;", "entitlements", "", "", "MyPlanCancelDspEvent", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MyPlanRevampApiClient {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MyPlanCancelDspEvent cancelDspEntitlements$default(MyPlanRevampApiClient myPlanRevampApiClient, List list, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelDspEntitlements");
            }
            if ((i & 1) != 0) {
                list = CollectionsKt.emptyList();
            }
            return myPlanRevampApiClient.cancelDspEntitlements(list);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient$MyPlanCancelDspEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/lang/Void;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanCancelDspEvent extends ResponseEvent<Void> {
    }

    @UIEvent
    MyPlanCancelDspEvent cancelDspEntitlements(List<String> entitlements);
}
