package at;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.s;
import su.x;
import su.y;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0019\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lat/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/x;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "", "placeholderAsset", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(ILcom/disney/wdpro/analytics/o;)V", "Lsu/x$a;", "category", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "b", "(Lsu/x$a;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "input", "a", "(Lsu/x;)Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "I", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductToHawkeyeProductMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductToHawkeyeProductMapper.kt\ncom/disney/wdpro/hawkeye/domain/products/mapper/ProductToHawkeyeProductMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,80:1\n1#2:81\n1400#3,2:82\n*S KotlinDebug\n*F\n+ 1 ProductToHawkeyeProductMapper.kt\ncom/disney/wdpro/hawkeye/domain/products/mapper/ProductToHawkeyeProductMapper\n*L\n75#1:82,2\n*E\n"})
public final class a implements ModelMapper<x, HawkeyeProduct> {

    @NotNull
    private final o crashHelper;
    private final int placeholderAsset;

    /* JADX INFO: renamed from: at.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0000a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[x.b.values().length];
            try {
                iArr[x.b.GUEST_LOST_OR_STOLEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[x.c.values().length];
            try {
                iArr2[x.c.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[x.c.INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public a(int i, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.placeholderAsset = i;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:15:0x0027 A[RETURN] */
    private final HawkeyeGuestProduct.b b(x.a category) {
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
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeProduct map(@NotNull x input) {
        String strD;
        String strA;
        String strA2;
        HawkeyeProduct.HawkeyeProductStatus hawkeyeProductStatus;
        String strC;
        HawkeyeProduct.HawkeyeProductTicketType hawkeyeProductTicketTypeValueOf;
        String strName;
        s sVarA;
        Intrinsics.checkNotNullParameter(input, "input");
        String strE = input.e();
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = null;
        if (strE == null || (strD = input.d()) == null) {
            return null;
        }
        s sVarF = input.f();
        String strB = sVarF != null ? sVarF.b() : null;
        String str = !(strB == null || strB.length() == 0) ? strB : null;
        MAImageAssetType.MAImageUrl mAImageUrl = str != null ? new MAImageAssetType.MAImageUrl(str, Integer.valueOf(this.placeholderAsset), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null) : new MAImageAssetType.MAResourceImage(this.placeholderAsset, (Float) null, 2, (DefaultConstructorMarker) null);
        y yVarG = input.g();
        if (yVarG == null || (sVarA = yVarG.a()) == null || (strA = sVarA.a()) == null) {
            this.crashHelper.recordHandledException(new IllegalArgumentException("No image asset came for the MB+ " + strE));
            strA = "Unknown Device";
        }
        String str2 = strA;
        String strJ = input.j();
        if (strJ == null) {
            return null;
        }
        HawkeyeVid hawkeyeVid = new HawkeyeVid(strE, strD);
        s sVarF2 = input.f();
        if (sVarF2 == null || (strA2 = sVarF2.a()) == null) {
            strA2 = "";
        }
        HawkeyeProduct.HawkeyeProductImageAsset hawkeyeProductImageAsset = new HawkeyeProduct.HawkeyeProductImageAsset(strA2, new MAAssetType.MAImageAsset(mAImageUrl, (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
        su.a aVarB = input.b();
        if (aVarB != null && (strC = aVarB.c()) != null) {
            String strB2 = aVarB.b();
            String str3 = strB2 == null ? "" : strB2;
            Boolean boolD = aVarB.d();
            boolean zBooleanValue = boolD != null ? boolD.booleanValue() : false;
            su.a.a aVarF = aVarB.f();
            if (aVarF == null || (strName = aVarF.name()) == null || (hawkeyeProductTicketTypeValueOf = HawkeyeProduct.HawkeyeProductTicketType.valueOf(strName)) == null) {
                hawkeyeProductTicketTypeValueOf = HawkeyeProduct.HawkeyeProductTicketType.UNKNOWN;
            }
            HawkeyeProduct.HawkeyeProductTicketType hawkeyeProductTicketType = hawkeyeProductTicketTypeValueOf;
            String strE2 = aVarB.e();
            hawkeyeProductAssociatedGuest = new HawkeyeProduct.HawkeyeProductAssociatedGuest(strC, str3, zBooleanValue, hawkeyeProductTicketType, strE2 == null ? "" : strE2);
        }
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest2 = hawkeyeProductAssociatedGuest;
        x.c cVarI = input.i();
        int i = cVarI == null ? -1 : C0000a.$EnumSwitchMapping$1[cVarI.ordinal()];
        if (i == 1) {
            hawkeyeProductStatus = HawkeyeProduct.HawkeyeProductStatus.ACTIVE;
        } else if (i != 2) {
            hawkeyeProductStatus = HawkeyeProduct.HawkeyeProductStatus.UNKNOWN;
        } else {
            x.b bVarH = input.h();
            hawkeyeProductStatus = (bVarH != null ? C0000a.$EnumSwitchMapping$0[bVarH.ordinal()] : -1) == 1 ? HawkeyeProduct.HawkeyeProductStatus.LOST_OR_STOLEN : HawkeyeProduct.HawkeyeProductStatus.INACTIVE;
        }
        return new HawkeyeProduct(strJ, hawkeyeVid, hawkeyeProductStatus, hawkeyeProductImageAsset, hawkeyeProductAssociatedGuest2, b(input.c()), str2, input.a());
    }
}
