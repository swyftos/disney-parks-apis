package rs;

import android.util.Base64;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import fu.EligibleMediaAssetPackage;
import fu.MBV3Asset;
import fu.MediaAssetPackageEligibility;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import ss.HawkeyeMbpThemeCategory;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lrs/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/w;", StringUtils.EMPTY, "Lss/a;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "input", "a", "(Lfu/w;)Ljava/util/List;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMbpThemeCategoryMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpThemeCategoryMapper.kt\ncom/disney/wdpro/hawkeye/domain/theme/mapper/HawkeyeMbpThemeCategoryMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n27#2,2:40\n29#2,3:59\n126#3:42\n153#3,2:43\n155#3:58\n1617#4,9:45\n1869#4:54\n1870#4:56\n1626#4:57\n1#5:55\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpThemeCategoryMapper.kt\ncom/disney/wdpro/hawkeye/domain/theme/mapper/HawkeyeMbpThemeCategoryMapper\n*L\n19#1:40,2\n19#1:59,3\n20#1:42\n20#1:43,2\n20#1:58\n23#1:45,9\n23#1:54\n23#1:56\n23#1:57\n23#1:55\n*E\n"})
public final class a implements ModelMapper<MediaAssetPackageEligibility, List<? extends HawkeyeMbpThemeCategory>> {

    @NotNull
    private final o crashHelper;

    @Inject
    public a(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<HawkeyeMbpThemeCategory> map(@NotNull MediaAssetPackageEligibility input) throws NoWhenBranchMatchedException {
        Result.Success failure;
        String rawLightSequenceString;
        String mapIdentifier;
        Intrinsics.checkNotNullParameter(input, "input");
        o oVar = this.crashHelper;
        try {
            Map<String, List<EligibleMediaAssetPackage>> mapA = input.a();
            if (mapA == null) {
                throw new Exception("Invalid response");
            }
            ArrayList arrayList = new ArrayList(mapA.size());
            for (Map.Entry<String, List<EligibleMediaAssetPackage>> entry : mapA.entrySet()) {
                String key = entry.getKey();
                List<EligibleMediaAssetPackage> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (EligibleMediaAssetPackage eligibleMediaAssetPackage : value) {
                    MBV3Asset mbv3Asset = eligibleMediaAssetPackage.getMbv3Asset();
                    HawkeyeMbpThemeCategory.HawkeyeMbpThemeAsset hawkeyeMbpThemeAsset = null;
                    if (mbv3Asset != null && (rawLightSequenceString = mbv3Asset.getRawLightSequenceString()) != null && (mapIdentifier = eligibleMediaAssetPackage.getMapIdentifier()) != null) {
                        byte[] bArrDecode = Base64.decode(rawLightSequenceString, 0);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                        hawkeyeMbpThemeAsset = new HawkeyeMbpThemeCategory.HawkeyeMbpThemeAsset(mapIdentifier, bArrDecode);
                    }
                    if (hawkeyeMbpThemeAsset != null) {
                        arrayList2.add(hawkeyeMbpThemeAsset);
                    }
                }
                arrayList.add(new HawkeyeMbpThemeCategory(key, arrayList2));
            }
            failure = new Result.Success(arrayList);
            if (failure instanceof Result.Success) {
                return (List) failure.getData();
            }
            if (failure instanceof Result.Failure) {
                return CollectionsKt.emptyList();
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}
