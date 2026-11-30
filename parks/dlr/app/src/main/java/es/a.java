package es;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import fs.HawkeyeClaimableProduct;
import fu.ClaimableProduct;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Les/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/d;", "Lfs/a;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lfu/d$a;", "category", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "a", "(Lfu/d$a;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "input", "b", "(Lfu/d;)Lfs/a;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeClaimableProductMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeClaimableProductMapper.kt\ncom/disney/wdpro/hawkeye/domain/link/mapper/HawkeyeClaimableProductMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,38:1\n27#2,5:39\n27#2,2:44\n29#2,3:48\n1227#3,2:46\n*S KotlinDebug\n*F\n+ 1 HawkeyeClaimableProductMapper.kt\ncom/disney/wdpro/hawkeye/domain/link/mapper/HawkeyeClaimableProductMapper\n*L\n20#1:39,5\n34#1:44,2\n34#1:48,3\n35#1:46,2\n*E\n"})
public final class a implements ModelMapper<ClaimableProduct, HawkeyeClaimableProduct> {

    @NotNull
    private final o crashHelper;

    @Inject
    public a(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    private final HawkeyeGuestProduct.b a(ClaimableProduct.a category) {
        Result.Success failure;
        o oVar = this.crashHelper;
        try {
            for (HawkeyeGuestProduct.b bVar : HawkeyeGuestProduct.b.values()) {
                if (Intrinsics.areEqual(bVar.getValue(), category != null ? category.name() : null)) {
                    failure = new Result.Success(bVar);
                    return (HawkeyeGuestProduct.b) ResultKt.getData(failure);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeClaimableProduct map(@NotNull ClaimableProduct input) {
        Result.Success failure;
        Intrinsics.checkNotNullParameter(input, "input");
        String externalNumber = input.getExternalNumber();
        if (externalNumber == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        o oVar = this.crashHelper;
        try {
            String swid = input.getSwid();
            if (swid == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String displayExternalNumber = input.getDisplayExternalNumber();
            if (displayExternalNumber == null) {
                displayExternalNumber = externalNumber;
            }
            String productId = input.getProductId();
            if (productId == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Boolean claimable = input.getClaimable();
            if (claimable == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            boolean zBooleanValue = claimable.booleanValue();
            HawkeyeGuestProduct.b bVarA = a(input.getCategory());
            if (bVarA == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Boolean isSupportedMediaType = input.getIsSupportedMediaType();
            failure = new Result.Success(new HawkeyeClaimableProduct(swid, externalNumber, displayExternalNumber, productId, zBooleanValue, bVarA, isSupportedMediaType != null ? isSupportedMediaType.booleanValue() : false));
            return (HawkeyeClaimableProduct) ResultKt.getData(failure);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}
