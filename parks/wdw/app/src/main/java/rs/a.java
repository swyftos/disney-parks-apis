package rs;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ps.c;
import su.g;
import su.i;
import su.o;
import su.s;
import su.t;
import su.y;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u0019"}, d2 = {"Lrs/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/o;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lsu/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "assetMapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lsu/t;", "imdmState", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "a", "(Lsu/t;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Lsu/i;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "c", "(Lsu/i;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "input", "b", "(Lsu/o;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/mapper/HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n27#2,2:77\n29#2,3:80\n1#3:79\n*S KotlinDebug\n*F\n+ 1 HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/mapper/HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper\n*L\n30#1:77,2\n30#1:80,3\n*E\n"})
public final class a implements ModelMapper<o, HawkeyeMagicBandPlusDetails> {

    @NotNull
    private final ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> assetMapper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Inject
    public a(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "assetMapper");
        this.crashHelper = oVar;
        this.assetMapper = modelMapper;
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo a(t imdmState) {
        HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData hawkeyeMbpFirmwareDataC;
        su.b bVarA;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData;
        i iVarB = imdmState.b();
        if (iVarB == null || (hawkeyeMbpFirmwareDataC = c(iVarB)) == null || (bVarA = imdmState.a()) == null || (hawkeyeMbpAssetsData = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) this.assetMapper.map(bVarA)) == null) {
            return null;
        }
        return new HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo(hawkeyeMbpFirmwareDataC, hawkeyeMbpAssetsData);
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData c(i iVar) {
        g gVarA;
        String strA;
        String strB = iVar.b();
        if (strB == null || (gVarA = iVar.a()) == null || (strA = gVarA.a()) == null) {
            return null;
        }
        return new HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData(strB, strA);
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeMagicBandPlusDetails map(@NotNull o input) {
        Result.Success failure;
        String strA;
        String strA2;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfoA;
        su.b bVarA;
        String strC;
        HawkeyeProduct.HawkeyeProductTicketType hawkeyeProductTicketTypeValueOf;
        String strName;
        s sVarA;
        s sVarA2;
        String strB;
        Intrinsics.checkNotNullParameter(input, "input");
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        try {
            String strC2 = input.c();
            LocalDateTime localDateTimeA = input.a();
            if (localDateTimeA == null) {
                localDateTimeA = LocalDateTime.now();
            }
            LocalDateTime localDateTime = localDateTimeA;
            String strI = input.i();
            if (strC2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (strI == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String strF = input.f();
            if (strF == null) {
                throw new IllegalArgumentException("publicId must NOT be null");
            }
            y yVarE = input.e();
            HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = null;
            MAAssetType.MAImageAsset mAImageAsset = (yVarE == null || (sVarA2 = yVarE.a()) == null || (strB = sVarA2.b()) == null) ? null : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(strB, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            y yVarE2 = input.e();
            if (yVarE2 == null || (sVarA = yVarE2.a()) == null || (strA = sVarA.a()) == null) {
                strA = "Unknown";
            }
            su.a aVarB = input.b();
            if (aVarB != null && (strC = aVarB.c()) != null) {
                String strB2 = aVarB.b();
                String str = strB2 == null ? "" : strB2;
                Boolean boolD = aVarB.d();
                boolean zBooleanValue = boolD != null ? boolD.booleanValue() : false;
                su.a.a aVarF = aVarB.f();
                if (aVarF == null || (strName = aVarF.name()) == null || (hawkeyeProductTicketTypeValueOf = HawkeyeProduct.HawkeyeProductTicketType.valueOf(strName)) == null) {
                    hawkeyeProductTicketTypeValueOf = HawkeyeProduct.HawkeyeProductTicketType.UNKNOWN;
                }
                HawkeyeProduct.HawkeyeProductTicketType hawkeyeProductTicketType = hawkeyeProductTicketTypeValueOf;
                String strE = aVarB.e();
                hawkeyeProductAssociatedGuest = new HawkeyeProduct.HawkeyeProductAssociatedGuest(strC, str, zBooleanValue, hawkeyeProductTicketType, strE == null ? "" : strE);
            }
            Intrinsics.checkNotNull(localDateTime);
            t tVarD = input.d();
            if (tVarD == null || (bVarA = tVarD.a()) == null || (strA2 = bVarA.a()) == null) {
                strA2 = "";
            }
            t tVarD2 = input.d();
            if (tVarD2 == null || (hawkeyeMbpSoftwareInfoA = a(tVarD2)) == null) {
                throw new IllegalArgumentException("MB+ update status was null");
            }
            failure = new Result.Success(new HawkeyeMagicBandPlusDetails(mAImageAsset, strA, hawkeyeProductAssociatedGuest, strC2, strF, strA2, localDateTime, hawkeyeMbpSoftwareInfoA, c.INSTANCE.a(input.h(), input.g()), strI));
            return (HawkeyeMagicBandPlusDetails) ResultKt.getData(failure);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}
