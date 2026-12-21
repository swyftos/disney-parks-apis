package com.disney.wdpro.ma.support.core.extensions;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourcesExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/res/Resources;", "", "dimen", "px", "(Landroid/content/res/Resources;I)I", "ma-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ResourcesExtensionsKt {
    public static final int px(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return (int) resources.getDimension(i);
    }
}
