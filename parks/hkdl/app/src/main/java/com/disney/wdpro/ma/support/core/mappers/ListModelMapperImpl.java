package com.disney.wdpro.ma.support.core.mappers;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/core/mappers/ListModelMapperImpl;", "I", "O", "Lcom/disney/wdpro/ma/support/core/mappers/ListModelMapper;", "modelMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "map", MMEConstants.EMPTY, "input", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelMapper.kt\ncom/disney/wdpro/ma/support/core/mappers/ListModelMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,15:1\n1563#2:16\n1634#2,3:17\n*S KotlinDebug\n*F\n+ 1 ModelMapper.kt\ncom/disney/wdpro/ma/support/core/mappers/ListModelMapperImpl\n*L\n13#1:16\n13#1:17,3\n*E\n"})
public final class ListModelMapperImpl<I, O> implements ListModelMapper<I, O> {
    private final ModelMapper<I, O> modelMapper;

    public ListModelMapperImpl(ModelMapper<I, O> modelMapper) {
        Intrinsics.checkNotNullParameter(modelMapper, "modelMapper");
        this.modelMapper = modelMapper;
    }

    @Override // com.disney.wdpro.ma.support.core.mappers.ModelMapper
    public List<O> map(List<? extends I> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List<? extends I> list = input;
        ModelMapper<I, O> modelMapper = this.modelMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(modelMapper.map((I) it.next()));
        }
        return arrayList;
    }
}
