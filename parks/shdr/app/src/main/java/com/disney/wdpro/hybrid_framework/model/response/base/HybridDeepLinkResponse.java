package com.disney.wdpro.hybrid_framework.model.response.base;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridDeepLinkResponse;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridDeepLinkResponseItem;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridDeepLinkResponse extends ArrayList<HybridDeepLinkResponseItem> {
    public /* bridge */ boolean contains(HybridDeepLinkResponseItem hybridDeepLinkResponseItem) {
        return super.contains((Object) hybridDeepLinkResponseItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof HybridDeepLinkResponseItem) {
            return contains((HybridDeepLinkResponseItem) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(HybridDeepLinkResponseItem hybridDeepLinkResponseItem) {
        return super.indexOf((Object) hybridDeepLinkResponseItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof HybridDeepLinkResponseItem) {
            return indexOf((HybridDeepLinkResponseItem) obj);
        }
        return -1;
    }

    public /* bridge */ int lastIndexOf(HybridDeepLinkResponseItem hybridDeepLinkResponseItem) {
        return super.lastIndexOf((Object) hybridDeepLinkResponseItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof HybridDeepLinkResponseItem) {
            return lastIndexOf((HybridDeepLinkResponseItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ HybridDeepLinkResponseItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ boolean remove(HybridDeepLinkResponseItem hybridDeepLinkResponseItem) {
        return super.remove((Object) hybridDeepLinkResponseItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof HybridDeepLinkResponseItem) {
            return remove((HybridDeepLinkResponseItem) obj);
        }
        return false;
    }

    public /* bridge */ HybridDeepLinkResponseItem removeAt(int i) {
        return (HybridDeepLinkResponseItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }
}
