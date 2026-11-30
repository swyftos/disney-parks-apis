package ds;

import bs.c;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import fu.AbbreviatedGuest;
import fu.AssetState;
import fu.DownloadLink;
import fu.FirmwarePackage;
import fu.GuestProductDetails;
import fu.ImageAssets;
import fu.InteractiveMediaDeviceState;
import fu.ProductMetaData;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u0019"}, d2 = {"Lds/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/o;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lfu/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "assetMapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lfu/t;", "imdmState", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "a", "(Lfu/t;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Lfu/i;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "c", "(Lfu/i;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "input", "b", "(Lfu/o;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/mapper/HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n27#2,2:77\n29#2,3:80\n1#3:79\n*S KotlinDebug\n*F\n+ 1 HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/mapper/HawkeyeGuestProductDetailsToMagicBandPlusDetailsMapper\n*L\n30#1:77,2\n30#1:80,3\n*E\n"})
public final class a implements ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails> {

    @NotNull
    private final ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> assetMapper;

    @NotNull
    private final o crashHelper;

    @Inject
    public a(@NotNull o oVar, @NotNull ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "assetMapper");
        this.crashHelper = oVar;
        this.assetMapper = modelMapper;
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo a(InteractiveMediaDeviceState imdmState) {
        HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData hawkeyeMbpFirmwareDataC;
        AssetState assetState;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData;
        FirmwarePackage firmwarePackage = imdmState.getFirmwarePackage();
        if (firmwarePackage == null || (hawkeyeMbpFirmwareDataC = c(firmwarePackage)) == null || (assetState = imdmState.getAssetState()) == null || (hawkeyeMbpAssetsData = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) this.assetMapper.map(assetState)) == null) {
            return null;
        }
        return new HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo(hawkeyeMbpFirmwareDataC, hawkeyeMbpAssetsData);
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData c(FirmwarePackage firmwarePackage) {
        DownloadLink downloadLink;
        String link;
        String version = firmwarePackage.getVersion();
        if (version == null || (downloadLink = firmwarePackage.getDownloadLink()) == null || (link = downloadLink.getLink()) == null) {
            return null;
        }
        return new HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData(version, link);
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeMagicBandPlusDetails map(@NotNull GuestProductDetails input) {
        Result.Success failure;
        String description;
        String mapInUse;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfoA;
        AssetState assetState;
        String id;
        HawkeyeProduct.HawkeyeProductTicketType hawkeyeProductTicketTypeValueOf;
        String strName;
        ImageAssets imageInfo;
        ImageAssets imageInfo2;
        String externalUrl;
        Intrinsics.checkNotNullParameter(input, "input");
        o oVar = this.crashHelper;
        try {
            String externalNumber = input.getExternalNumber();
            LocalDateTime assignmentDateTime = input.getAssignmentDateTime();
            if (assignmentDateTime == null) {
                assignmentDateTime = LocalDateTime.now();
            }
            LocalDateTime localDateTime = assignmentDateTime;
            String xbandId = input.getXbandId();
            if (externalNumber == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (xbandId == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String publicId = input.getPublicId();
            if (publicId == null) {
                throw new IllegalArgumentException("publicId must NOT be null");
            }
            ProductMetaData productMetaData = input.getProductMetaData();
            HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = null;
            MAAssetType.MAImageAsset mAImageAsset = (productMetaData == null || (imageInfo2 = productMetaData.getImageInfo()) == null || (externalUrl = imageInfo2.getExternalUrl()) == null) ? null : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(externalUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            ProductMetaData productMetaData2 = input.getProductMetaData();
            if (productMetaData2 == null || (imageInfo = productMetaData2.getImageInfo()) == null || (description = imageInfo.getDescription()) == null) {
                description = "Unknown";
            }
            AbbreviatedGuest associatedGuest = input.getAssociatedGuest();
            if (associatedGuest != null && (id = associatedGuest.getId()) != null) {
                String displayName = associatedGuest.getDisplayName();
                String str = displayName == null ? StringUtils.EMPTY : displayName;
                Boolean primary = associatedGuest.getPrimary();
                boolean zBooleanValue = primary != null ? primary.booleanValue() : false;
                AbbreviatedGuest.EnumC0082a ticketType = associatedGuest.getTicketType();
                if (ticketType == null || (strName = ticketType.name()) == null || (hawkeyeProductTicketTypeValueOf = HawkeyeProduct.HawkeyeProductTicketType.valueOf(strName)) == null) {
                    hawkeyeProductTicketTypeValueOf = HawkeyeProduct.HawkeyeProductTicketType.UNKNOWN;
                }
                HawkeyeProduct.HawkeyeProductTicketType hawkeyeProductTicketType = hawkeyeProductTicketTypeValueOf;
                String ticketName = associatedGuest.getTicketName();
                hawkeyeProductAssociatedGuest = new HawkeyeProduct.HawkeyeProductAssociatedGuest(id, str, zBooleanValue, hawkeyeProductTicketType, ticketName == null ? StringUtils.EMPTY : ticketName);
            }
            Intrinsics.checkNotNull(localDateTime);
            InteractiveMediaDeviceState imdmState = input.getImdmState();
            if (imdmState == null || (assetState = imdmState.getAssetState()) == null || (mapInUse = assetState.getMapInUse()) == null) {
                mapInUse = StringUtils.EMPTY;
            }
            InteractiveMediaDeviceState imdmState2 = input.getImdmState();
            if (imdmState2 == null || (hawkeyeMbpSoftwareInfoA = a(imdmState2)) == null) {
                throw new IllegalArgumentException("MB+ update status was null");
            }
            failure = new Result.Success(new HawkeyeMagicBandPlusDetails(mAImageAsset, description, hawkeyeProductAssociatedGuest, externalNumber, publicId, mapInUse, localDateTime, hawkeyeMbpSoftwareInfoA, c.INSTANCE.a(input.getState(), input.getSecondaryState()), xbandId));
            return (HawkeyeMagicBandPlusDetails) ResultKt.getData(failure);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}
