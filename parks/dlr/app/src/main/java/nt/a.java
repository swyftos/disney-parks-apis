package nt;

import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInfo;
import com.disney.wdpro.hawkeye.headless.agt.handshake.c;
import com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformation;
import com.disney.wdpro.hawkeye.headless.device_db.handshake.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnt/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/b;", "handshakeInfoDao", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/b;)V", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/a;", "roomModel", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", "c", "(Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/a;)Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", "handshakeInfo", StringUtils.EMPTY, "b", "(Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;)V", StringUtils.EMPTY, "last4OfVid", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/b;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeRoomHandshakeInformationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeRoomHandshakeInformationRepository.kt\ncom/disney/wdpro/hawkeye/headless/api/repository/HawkeyeRoomHandshakeInformationRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class a implements c {

    @NotNull
    private final b handshakeInfoDao;

    public a(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "handshakeInfoDao");
        this.handshakeInfoDao = bVar;
    }

    private final HawkeyeHandshakeInfo c(HawkeyeDeviceHandshakeInformation roomModel) {
        return new HawkeyeHandshakeInfo(roomModel.getPhysicalAddress(), roomModel.getEndpointId(), roomModel.getMtu(), roomModel.getMaxTransactionalSize(), roomModel.getVid());
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.handshake.c
    @Nullable
    public HawkeyeHandshakeInfo a(@Nullable String last4OfVid) {
        List<HawkeyeDeviceHandshakeInformation> listA;
        HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation;
        if (last4OfVid == null || (listA = this.handshakeInfoDao.a(last4OfVid)) == null || (hawkeyeDeviceHandshakeInformation = (HawkeyeDeviceHandshakeInformation) CollectionsKt.firstOrNull(listA)) == null) {
            return null;
        }
        return c(hawkeyeDeviceHandshakeInformation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.handshake.c
    public void b(@NotNull HawkeyeHandshakeInfo handshakeInfo) {
        Intrinsics.checkNotNullParameter(handshakeInfo, "handshakeInfo");
        this.handshakeInfoDao.b(new HawkeyeDeviceHandshakeInformation(handshakeInfo.getPhysicalAddress(), handshakeInfo.getSerialNumber(), handshakeInfo.getEndpointId(), handshakeInfo.getMtu(), handshakeInfo.getMaxTransactionalSize()));
    }
}
