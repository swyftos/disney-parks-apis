package com.disney.wdpro.hawkeye.domain.media.mbp.mapper;

import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeMagicBandPlusTokens;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.GetBleTokenStateResponse;
import fu.GetBleTokensResponse;
import fu.TokenResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/mapper/c;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/k;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "<init>", "()V", "input", "a", "(Lfu/k;)Ljava/util/List;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeTokensResponseToMbpTokensMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeTokensResponseToMbpTokensMapper.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/mapper/HawkeyeTokensResponseToMbpTokensMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n136#2,9:36\n216#2:45\n217#2:63\n145#2:64\n2746#3,3:46\n1617#3,9:49\n1869#3:58\n1870#3:60\n1626#3:61\n1#4:59\n1#4:62\n*S KotlinDebug\n*F\n+ 1 HawkeyeTokensResponseToMbpTokensMapper.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/mapper/HawkeyeTokensResponseToMbpTokensMapper\n*L\n12#1:36,9\n12#1:45\n12#1:63\n12#1:64\n16#1:46,3\n19#1:49,9\n19#1:58\n19#1:60\n19#1:61\n19#1:59\n12#1:62\n*E\n"})
public final class c implements ModelMapper<GetBleTokensResponse, List<? extends HawkeyeMagicBandPlusTokens>> {
    @Inject
    public c() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<HawkeyeMagicBandPlusTokens> map(@NotNull GetBleTokensResponse input) {
        HawkeyeMagicBandPlusTokens hawkeyeMagicBandPlusTokens;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, GetBleTokenStateResponse> mapA = input.a();
        if (mapA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, GetBleTokenStateResponse> entry : mapA.entrySet()) {
            Objects.toString(entry.getKey());
            List<TokenResponse> listB = entry.getValue().b();
            if (listB != null) {
                List<TokenResponse> list = listB;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((TokenResponse) it.next()).getHex() == null) {
                            listB = null;
                            break;
                        }
                    }
                }
                if (listB != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = listB.iterator();
                    while (it2.hasNext()) {
                        String hex = ((TokenResponse) it2.next()).getHex();
                        if (hex != null) {
                            arrayList2.add(hex);
                        }
                    }
                    Long expiration = entry.getValue().getExpiration();
                    if (expiration != null) {
                        hawkeyeMagicBandPlusTokens = new HawkeyeMagicBandPlusTokens(entry.getKey(), arrayList2, expiration.longValue() * 1000);
                    } else {
                        hawkeyeMagicBandPlusTokens = null;
                    }
                } else {
                    hawkeyeMagicBandPlusTokens = null;
                }
            } else {
                hawkeyeMagicBandPlusTokens = null;
            }
            if (hawkeyeMagicBandPlusTokens != null) {
                arrayList.add(hawkeyeMagicBandPlusTokens);
            }
        }
        return arrayList;
    }
}
