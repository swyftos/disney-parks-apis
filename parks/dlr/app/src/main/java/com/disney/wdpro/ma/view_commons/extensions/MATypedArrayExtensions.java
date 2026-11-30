package com.disney.wdpro.ma.view_commons.extensions;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import com.disney.wdpro.ma.view_commons.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\bH\u0016J%\u0010\n\u001a\u00020\u000b*\u00020\u00042\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000eH\u0016¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MATypedArrayExtensions;", "", "getTypeface", "Landroid/graphics/Typeface;", "Landroid/content/res/TypedArray;", "context", "Landroid/content/Context;", "fontStyleable", "", "defaultFont", "runWithSafeRecycle", "", "task", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MATypedArrayExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Nullable
        public static Typeface getTypeface(@NotNull MATypedArrayExtensions mATypedArrayExtensions, @NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(typedArray, "$receiver");
            Intrinsics.checkNotNullParameter(context, "context");
            return MATypedArrayExtensions.super.getTypeface(typedArray, context, i, i2);
        }

        @Deprecated
        public static void runWithSafeRecycle(@NotNull MATypedArrayExtensions mATypedArrayExtensions, @NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
            Intrinsics.checkNotNullParameter(typedArray, "$receiver");
            Intrinsics.checkNotNullParameter(function1, "task");
            MATypedArrayExtensions.super.runWithSafeRecycle(typedArray, function1);
        }
    }

    static /* synthetic */ Typeface getTypeface$default(MATypedArrayExtensions mATypedArrayExtensions, TypedArray typedArray, Context context, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTypeface");
        }
        if ((i3 & 4) != 0) {
            i2 = R.font.inspiretwdc_roman;
        }
        return mATypedArrayExtensions.getTypeface(typedArray, context, i, i2);
    }

    @Nullable
    default Typeface getTypeface(@NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (typedArray.hasValue(i)) {
            i2 = typedArray.getResourceId(i, i2);
        }
        return h.h(context, i2);
    }

    default void runWithSafeRecycle(@NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        Intrinsics.checkNotNullParameter(function1, "task");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(function1.invoke(typedArray));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        try {
            typedArray.recycle();
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            th4.printStackTrace();
        }
    }
}
