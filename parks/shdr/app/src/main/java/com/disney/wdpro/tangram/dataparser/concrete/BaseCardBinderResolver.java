package com.disney.wdpro.tangram.dataparser.concrete;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.tangram.core.protocol.LayoutBinderResolver;
import com.disney.wdpro.tangram.util.Preconditions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/BaseCardBinderResolver;", "Lcom/disney/wdpro/tangram/core/protocol/LayoutBinderResolver;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "Lcom/disney/wdpro/tangram/dataparser/concrete/BaseLayoutBinder;", "delegate", "Lcom/disney/wdpro/tangram/dataparser/concrete/CardResolver;", "<init>", "(Lcom/disney/wdpro/tangram/dataparser/concrete/CardResolver;)V", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "type", "", "gen", "create", "register", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseCardBinderResolver extends LayoutBinderResolver<Card, BaseLayoutBinder> {
    private final CardResolver delegate;

    public BaseCardBinderResolver(CardResolver delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Object objCheckNotNull = Preconditions.checkNotNull(delegate, "delegate resolver should not be null", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(...)");
        this.delegate = (CardResolver) objCheckNotNull;
    }

    @Override // com.disney.wdpro.tangram.core.resolver.InstanceResolver, com.disney.wdpro.tangram.core.resolver.Resolver
    public BaseLayoutBinder create(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.delegate.hasType(type)) {
            return new BaseLayoutBinder();
        }
        return null;
    }

    @Override // com.disney.wdpro.tangram.core.resolver.BaseResolver, com.disney.wdpro.tangram.core.resolver.Resolver
    public void register(String type, BaseLayoutBinder gen) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(gen, "gen");
        throw new UnsupportedOperationException("BaseCardBinderResolver doesn't support register new type");
    }

    @Override // com.disney.wdpro.tangram.core.resolver.BaseResolver, com.disney.wdpro.tangram.core.resolver.Resolver
    public int size() {
        return this.delegate.size();
    }

    @Override // com.disney.wdpro.tangram.core.resolver.BaseResolver, com.disney.wdpro.tangram.core.resolver.Resolver
    public String type(BaseLayoutBinder gen) {
        Intrinsics.checkNotNullParameter(gen, "gen");
        throw new UnsupportedOperationException("BaseCardBinderResolver doesn't support check type by controller");
    }
}
