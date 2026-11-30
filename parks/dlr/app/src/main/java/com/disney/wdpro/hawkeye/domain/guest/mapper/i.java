package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import fu.ImageAssets;
import fu.Product;
import fu.ProductMetaData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/i;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lfu/x$a;", "category", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "c", "(Lfu/x$a;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "Lfu/x$c;", "state", "Lfu/x$b;", "secondaryState", "Lbs/c;", "a", "(Lfu/x$c;Lfu/x$b;)Lbs/c;", "input", "b", "(Lfu/x;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeProductToHawkeyeGuestProductMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeProductToHawkeyeGuestProductMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeProductToHawkeyeGuestProductMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,69:1\n27#2,5:70\n71#3,2:75\n1400#4,2:77\n*S KotlinDebug\n*F\n+ 1 HawkeyeProductToHawkeyeGuestProductMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeProductToHawkeyeGuestProductMapper\n*L\n24#1:70,5\n47#1:75,2\n55#1:77,2\n*E\n"})
public final class i implements ModelMapper<Product, HawkeyeGuestProduct> {

    @NotNull
    private final o crashHelper;

    @Inject
    public i(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    private final bs.c a(Product.c state, Product.b secondaryState) {
        if (state == Product.c.ACTIVE) {
            return bs.c.ACTIVATED;
        }
        Product.c cVar = Product.c.INACTIVE;
        if (state == cVar && secondaryState == Product.b.KEEPSAKE) {
            return bs.c.DEACTIVATED;
        }
        return (state == cVar && secondaryState == Product.b.GUEST_LOST_OR_STOLEN) ? bs.c.LOST_STOLEN : bs.c.UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:15:0x0027 A[RETURN] */
    private final HawkeyeGuestProduct.b c(Product.a category) {
        if (category == null) {
            return HawkeyeGuestProduct.b.UNKNOWN;
        }
        for (HawkeyeGuestProduct.b bVar : HawkeyeGuestProduct.b.values()) {
            if (Intrinsics.areEqual(bVar.getValue(), category.name())) {
                if (bVar == null) {
                    return HawkeyeGuestProduct.b.UNKNOWN;
                }
                return bVar;
            }
        }
        bVar = null;
        if (bVar == null) {
            return HawkeyeGuestProduct.b.UNKNOWN;
        }
        return bVar;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeGuestProduct map(@NotNull Product input) {
        Result.Success failure;
        String description;
        ImageAssets imageInfo;
        String externalUrl;
        ImageAssets imageInfo2;
        Intrinsics.checkNotNullParameter(input, "input");
        o oVar = this.crashHelper;
        try {
            String externalNumber = input.getExternalNumber();
            if (externalNumber == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String displayExternalNumber = input.getDisplayExternalNumber();
            String str = displayExternalNumber == null ? externalNumber : displayExternalNumber;
            String xbandId = input.getXbandId();
            if (xbandId == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProductMetaData productMetaData = input.getProductMetaData();
            if (productMetaData == null || (imageInfo2 = productMetaData.getImageInfo()) == null || (description = imageInfo2.getDescription()) == null) {
                this.crashHelper.recordHandledException(new IllegalArgumentException("No image asset came for the MB+ " + externalNumber));
                description = "Unknown Device";
            }
            String str2 = description;
            ProductMetaData productMetaData2 = input.getProductMetaData();
            MAAssetType.MAImageAsset mAImageAsset = null;
            if (productMetaData2 != null && (imageInfo = productMetaData2.getImageInfo()) != null && (externalUrl = imageInfo.getExternalUrl()) != null && externalUrl.length() > 0) {
                mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(externalUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            }
            failure = new Result.Success(new HawkeyeGuestProduct(externalNumber, str, str2, mAImageAsset, input.getAssignmentDateTime(), a(input.getStatus(), input.getSecondaryState()), c(input.getCategory()), xbandId));
            if (failure instanceof Result.Failure) {
                this.crashHelper.recordHandledException(new Exception(((Result.Failure) failure).getException().getMessage()));
            }
            return (HawkeyeGuestProduct) ResultKt.getData(failure);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}
