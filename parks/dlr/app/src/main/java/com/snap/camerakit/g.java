package com.snap.camerakit;

import android.content.Context;
import androidx.lifecycle.e0;
import dk0.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0087\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/Session$a;", "Landroid/content/Context;", "context", "Lcom/snap/camerakit/Session$Builder;", "b", "(Lcom/snap/camerakit/Session$a;Landroid/content/Context;)Lcom/snap/camerakit/Session$Builder;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderBlock", "Lcom/snap/camerakit/Session;", "a", "(Lcom/snap/camerakit/Session$a;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Lcom/snap/camerakit/Session;", "camera-kit-kotlin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class g {
    @NotNull
    public static final Session a(@NotNull Session.Companion companion, @NotNull Context context, @NotNull Function1<? super Session.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "builderBlock");
        Session.Builder builderB = b(companion, context);
        function1.invoke(builderB);
        return builderB.build();
    }

    @NotNull
    public static final Session.Builder b(@NotNull Session.Companion companion, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return r.a(context, context instanceof e0 ? (e0) context : null);
    }
}
