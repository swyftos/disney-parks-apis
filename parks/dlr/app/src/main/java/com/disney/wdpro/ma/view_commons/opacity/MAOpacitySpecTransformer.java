package com.disney.wdpro.ma.view_commons.opacity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpecTransformer;", "T", "", "transform", "spec", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "(Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;)Ljava/lang/Object;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAOpacitySpecTransformer<T> {
    T transform(@NotNull MAOpacitySpec spec);
}
