package com.amplitude.android.internal;

import android.content.res.Resources;
import android.view.View;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006R\u0015\u0010\u0007\u001a\u00020\b*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u0004\u0018\u00010\b*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/amplitude/android/internal/ViewResourceUtils;", "", "()V", "isIdGenerated", "", "Landroid/view/View;", "(Landroid/view/View;)Z", "resourceId", "", "getResourceId", "(Landroid/view/View;)Ljava/lang/String;", "resourceIdWithFallback", "getResourceIdWithFallback", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewResourceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewResourceUtils.kt\ncom/amplitude/android/internal/ViewResourceUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class ViewResourceUtils {

    @NotNull
    public static final ViewResourceUtils INSTANCE = new ViewResourceUtils();

    private ViewResourceUtils() {
    }

    @Nullable
    public final String getResourceIdWithFallback(@NotNull View view) {
        Object string;
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            string = Result.constructor-impl(INSTANCE.getResourceId(view));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            string = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(string) != null) {
            if (view.getId() == -1) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("0x");
                String string2 = Integer.toString(view.getId(), CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string2, "toString(this, checkRadix(radix))");
                sb.append(string2);
                string = sb.toString();
            }
        }
        return (String) string;
    }

    @NotNull
    public final String getResourceId(@NotNull View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getId() == -1 || isIdGenerated(view)) {
            throw new Resources.NotFoundException();
        }
        Resources resources = view.getContext().getResources();
        String resourceEntryName = resources != null ? resources.getResourceEntryName(view.getId()) : null;
        return resourceEntryName == null ? "" : resourceEntryName;
    }

    private final boolean isIdGenerated(View view) {
        return (view.getId() & (-16777216)) == 0 && (view.getId() & 16777215) != 0;
    }
}
