package com.disney.wdpro.hawkeye.headless.api.repository;

import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInfo;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInformationRepository;
import com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformation;
import com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeRoomHandshakeInformationRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/repository/HawkeyeRoomHandshakeInformationRepository;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformationDAO;", "handshakeInfoDao", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformationDAO;)V", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformation;", "roomModel", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInfo;", "mapRoomHandshakeInfoToModel", "(Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformation;)Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInfo;", "handshakeInfo", "", "save", "(Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInfo;)V", "", "last4OfVid", "getWithLast4OfVid", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInfo;", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformationDAO;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeRoomHandshakeInformationRepository implements HawkeyeHandshakeInformationRepository {
    private final HawkeyeDeviceHandshakeInformationDAO handshakeInfoDao;

    public HawkeyeRoomHandshakeInformationRepository(HawkeyeDeviceHandshakeInformationDAO handshakeInfoDao) {
        Intrinsics.checkNotNullParameter(handshakeInfoDao, "handshakeInfoDao");
        this.handshakeInfoDao = handshakeInfoDao;
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInformationRepository
    public void save(HawkeyeHandshakeInfo handshakeInfo) {
        Intrinsics.checkNotNullParameter(handshakeInfo, "handshakeInfo");
        this.handshakeInfoDao.insert(new HawkeyeDeviceHandshakeInformation(handshakeInfo.getPhysicalAddress(), handshakeInfo.getSerialNumber(), handshakeInfo.getEndpointId(), handshakeInfo.getMtu(), handshakeInfo.getMaxTransactionalSize()));
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInformationRepository
    public HawkeyeHandshakeInfo getWithLast4OfVid(String last4OfVid) {
        HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation;
        Intrinsics.checkNotNullParameter(last4OfVid, "last4OfVid");
        List<HawkeyeDeviceHandshakeInformation> withLast4OfVid = this.handshakeInfoDao.getWithLast4OfVid(last4OfVid);
        if (withLast4OfVid == null || (hawkeyeDeviceHandshakeInformation = (HawkeyeDeviceHandshakeInformation) CollectionsKt.firstOrNull((List) withLast4OfVid)) == null) {
            return null;
        }
        return mapRoomHandshakeInfoToModel(hawkeyeDeviceHandshakeInformation);
    }

    private final HawkeyeHandshakeInfo mapRoomHandshakeInfoToModel(HawkeyeDeviceHandshakeInformation roomModel) {
        return new HawkeyeHandshakeInfo(roomModel.getPhysicalAddress(), roomModel.getEndpointId(), roomModel.getMtu(), roomModel.getMaxTransactionalSize(), roomModel.getVid());
    }
}
