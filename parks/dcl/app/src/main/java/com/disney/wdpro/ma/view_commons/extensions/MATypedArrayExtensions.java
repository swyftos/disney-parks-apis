package com.disney.wdpro.ma.view_commons.extensions;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.ma.view_commons.R$font;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MATypedArrayExtensions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MATypedArrayExtensions;", "", "Landroid/content/res/TypedArray;", "Landroid/content/Context;", "context", "", "fontStyleable", "defaultFont", "Landroid/graphics/Typeface;", "getTypeface", "(Landroid/content/res/TypedArray;Landroid/content/Context;II)Landroid/graphics/Typeface;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MATypedArrayExtensions {
    Typeface getTypeface(TypedArray typedArray, Context context, int i, int i2);

    /* JADX INFO: compiled from: MATypedArrayExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Typeface getTypeface$default(MATypedArrayExtensions mATypedArrayExtensions, TypedArray typedArray, Context context, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTypeface");
            }
            if ((i3 & 4) != 0) {
                i2 = R$font.inspiretwdc_roman;
            }
            return mATypedArrayExtensions.getTypeface(typedArray, context, i, i2);
        }

        public static Typeface getTypeface(MATypedArrayExtensions mATypedArrayExtensions, TypedArray receiver, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(context, "context");
            if (receiver.hasValue(i)) {
                i2 = receiver.getResourceId(i, i2);
            }
            return ResourcesCompat.getFont(context, i2);
        }

        public static void runWithSafeRecycle(MATypedArrayExtensions mATypedArrayExtensions, TypedArray receiver, Function1<? super TypedArray, Unit> task) {
            Object objM7411constructorimpl;
            Object objM7411constructorimpl2;
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(task, "task");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(task.invoke(receiver));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
            if (thM7414exceptionOrNullimpl != null) {
                thM7414exceptionOrNullimpl.printStackTrace();
            }
            try {
                receiver.recycle();
                objM7411constructorimpl2 = Result.m7411constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM7411constructorimpl2 = Result.m7411constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM7414exceptionOrNullimpl2 = Result.m7414exceptionOrNullimpl(objM7411constructorimpl2);
            if (thM7414exceptionOrNullimpl2 != null) {
                thM7414exceptionOrNullimpl2.printStackTrace();
            }
        }
    }
}
