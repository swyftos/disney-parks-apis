package com.disney.wdpro.tangram.core.resolver;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram/core/resolver/BaseResolver;", "T", "C", "Lcom/disney/wdpro/tangram/core/resolver/Resolver;", "<init>", "()V", "mMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "getMMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "setMMap", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "mSparseArray", "getMSparseArray", "setMSparseArray", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "type", "gen", "(Ljava/lang/Object;)Ljava/lang/String;", "register", "", "(Ljava/lang/String;Ljava/lang/Object;)V", "has", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseResolver<T, C> implements Resolver<T, C> {
    private ConcurrentHashMap<T, String> mMap = new ConcurrentHashMap<>(64);
    private ConcurrentHashMap<String, T> mSparseArray = new ConcurrentHashMap<>(64);

    protected final ConcurrentHashMap<T, String> getMMap() {
        return this.mMap;
    }

    protected final ConcurrentHashMap<String, T> getMSparseArray() {
        return this.mSparseArray;
    }

    @Override // com.disney.wdpro.tangram.core.resolver.Resolver
    public boolean has(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.mSparseArray.containsKey(type);
    }

    @Override // com.disney.wdpro.tangram.core.resolver.Resolver
    public void register(String type, T gen) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.mMap.put(gen, type);
        this.mSparseArray.put(type, gen);
    }

    protected final void setMMap(ConcurrentHashMap<T, String> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.mMap = concurrentHashMap;
    }

    protected final void setMSparseArray(ConcurrentHashMap<String, T> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.mSparseArray = concurrentHashMap;
    }

    @Override // com.disney.wdpro.tangram.core.resolver.Resolver
    public int size() {
        return this.mSparseArray.size();
    }

    public String toString() {
        String string = this.mSparseArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.tangram.core.resolver.Resolver
    public String type(T gen) {
        String str = this.mMap.get(gen);
        return str == null ? "unknown" : str;
    }
}
