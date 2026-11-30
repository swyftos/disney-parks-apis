package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.support.core.extensions.IterableExtensionsKt;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ov.a;
import qm.n;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \u0010\t\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ^\u0010\u0018\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u00150\u0014j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015`\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR.\u0010\t\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepositoryImpl;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "Lov/a;", "avatarApiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lkotlin/Pair;", "Lcom/disney/wdpro/facility/model/Avatar;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "mapper", "Lqm/n;", "crashHelper", "<init>", "(Lov/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lqm/n;)V", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTOConfiguration;", "maAvatarDTOConfiguration", "urlToMAAssetTransformer", "Lkotlin/Function1;", "", "customFilterPredicate", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getAll", "(Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTOConfiguration;Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lov/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lqm/n;", "ma-avatar_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAvatarRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAvatarRepositoryImpl.kt\ncom/disney/wdpro/ma/support/avatar/MAAvatarRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n27#2,2:40\n29#2,3:65\n1563#3:42\n1634#3,3:43\n1617#3,9:46\n1869#3:55\n1870#3:57\n1626#3:58\n1208#3,2:59\n1236#3,4:61\n1#4:56\n*S KotlinDebug\n*F\n+ 1 MAAvatarRepositoryImpl.kt\ncom/disney/wdpro/ma/support/avatar/MAAvatarRepositoryImpl\n*L\n22#1:40,2\n22#1:65,3\n28#1:42\n28#1:43,3\n31#1:46,9\n31#1:55\n31#1:57\n31#1:58\n33#1:59,2\n33#1:61,4\n31#1:56\n*E\n"})
public final class MAAvatarRepositoryImpl implements MAAvatarRepository {
    private final a avatarApiClient;
    private final n crashHelper;
    private final ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> mapper;

    @Inject
    public MAAvatarRepositoryImpl(a aVar, ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> modelMapper, n nVar) {
        Intrinsics.checkNotNullParameter(aVar, "avatarApiClient");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.avatarApiClient = aVar;
        this.mapper = modelMapper;
        this.crashHelper = nVar;
    }

    @Override // com.disney.wdpro.ma.support.avatar.MAAvatarRepository
    public Object getAll(MAAvatarDTOConfiguration mAAvatarDTOConfiguration, MAAvatarURLToMAAssetTransformer mAAvatarURLToMAAssetTransformer, Function1<? super MAAvatarDTO, Boolean> function1, Continuation<? super Result<? extends Map<String, MAAvatarDTO>>> continuation) {
        n nVar = this.crashHelper;
        try {
            List entries = this.avatarApiClient.a(mAAvatarDTOConfiguration.getMediaType()).getEntries();
            Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
            List list = entries;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(TuplesKt.to((Avatar) it.next(), mAAvatarURLToMAAssetTransformer));
            }
            ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> modelMapper = this.mapper;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                MAAvatarDTO mAAvatarDTO = (MAAvatarDTO) modelMapper.map((Pair) it2.next());
                if (mAAvatarDTO != null) {
                    arrayList2.add(mAAvatarDTO);
                }
            }
            List listFilterIfPredicateNotNull = IterableExtensionsKt.filterIfPredicateNotNull(arrayList2, function1);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listFilterIfPredicateNotNull, 10)), 16));
            for (Object obj : listFilterIfPredicateNotNull) {
                linkedHashMap.put(StringsKt.substringBefore$default(((MAAvatarDTO) obj).getId(), ";entityType=Avatar", (String) null, 2, (Object) null), obj);
            }
            return new Result.Success(linkedHashMap);
        } catch (Exception e) {
            nVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
