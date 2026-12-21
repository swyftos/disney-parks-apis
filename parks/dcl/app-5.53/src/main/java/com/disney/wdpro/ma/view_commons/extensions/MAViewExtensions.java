package com.disney.wdpro.ma.view_commons.extensions;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAViewExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATypedArrayExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAViewExtensions extends MATypedArrayExtensions, MAViewGroupExtensions {

    /* JADX INFO: compiled from: MAViewExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Typeface getTypeface(MAViewExtensions mAViewExtensions, TypedArray receiver, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(context, "context");
            return MATypedArrayExtensions.DefaultImpls.getTypeface(mAViewExtensions, receiver, context, i, i2);
        }

        public static void runWithSafeRecycle(MAViewExtensions mAViewExtensions, TypedArray receiver, Function1<? super TypedArray, Unit> task) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(task, "task");
            MATypedArrayExtensions.DefaultImpls.runWithSafeRecycle(mAViewExtensions, receiver, task);
        }
    }
}
