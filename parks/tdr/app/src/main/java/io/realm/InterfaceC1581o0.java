package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;

/* JADX INFO: renamed from: io.realm.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1581o0 {
    void Da(MeasureMasterV4 measureMasterV4);

    void Nj(EntryRequestMasterV2 entryRequestMasterV2);

    /* JADX INFO: renamed from: T */
    EntryRequestMasterV2 getEntryRequest();

    /* JADX INFO: renamed from: f0 */
    PremierAccessMasterV3 getPremierAccess();

    /* JADX INFO: renamed from: j8 */
    MeasureMasterV4 getMeasure();

    void ji(PriorityPassMaster priorityPassMaster);

    void mg(StandbyPassMaster standbyPassMaster);

    /* JADX INFO: renamed from: o0 */
    StandbyPassMaster getStandbyPass();

    void ob(PremierAccessMasterV3 premierAccessMasterV3);

    /* JADX INFO: renamed from: s4 */
    PriorityPassMaster getPriorityPass();
}
