package com.disney.wdpro.mblecore.data.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MbleDataManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J9\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H'J\b\u0010\u0011\u001a\u00020\u0005H&J\b\u0010\u0012\u001a\u00020\u0013H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "", "isValidUser", "", "swid", "", "isValidTokensAvailable", "saveTokenIdList", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "tokenIdList", "", "expirationTTL", "", "dropTTL", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "clearTokenData", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$ClearTokenDataEvent;", "getLastFetchPeriodInHours", "getRandomUnusedToken", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "ClearTokenDataEvent", "SaveTokenIdListEvent", "UnusedTokenEvent", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleDataManager {

    /* JADX INFO: compiled from: MbleDataManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$ClearTokenDataEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ClearTokenDataEvent extends ResponseEvent<Unit> {
    }

    /* JADX INFO: compiled from: MbleDataManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SaveTokenIdListEvent extends ResponseEvent<Unit> {
    }

    /* JADX INFO: compiled from: MbleDataManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnusedTokenEvent extends ResponseEvent<HashMap<String, String>> {
    }

    @UIEvent
    ClearTokenDataEvent clearTokenData();

    String getLastFetchPeriodInHours();

    UnusedTokenEvent getRandomUnusedToken();

    boolean isValidTokensAvailable(String swid);

    boolean isValidUser(String swid);

    SaveTokenIdListEvent saveTokenIdList(List<String> tokenIdList, Long expirationTTL, Long dropTTL, String swid);
}
