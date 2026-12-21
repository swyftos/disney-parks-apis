package com.disney.wdpro.ma.view_commons.dimension;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: MADimensionToPixelTransformer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "T", "", "transform", "context", "Landroid/content/Context;", "spec", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "(Landroid/content/Context;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)Ljava/lang/Object;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MADimensionSpecTransformer<T> {
    T transform(Context context, MADimensionSpec spec);
}
