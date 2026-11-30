package com.adobe.marketing.mobile.internal.util;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.e0;
import androidx.lifecycle.y1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/c;", "", "<init>", "()V", "Landroid/app/Activity;", "activityToAttach", "", "a", "(Landroid/app/Activity;)V", "activityToDetach", "b", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {
    public final void a(@NotNull Activity activityToAttach) {
        Intrinsics.checkNotNullParameter(activityToAttach, "activityToAttach");
        View decorView = activityToAttach.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "activityToAttach.window.decorView");
        if (y1.a(decorView) != null) {
            return;
        }
        b bVar = new b();
        bVar.e();
        bVar.b(decorView);
    }

    public final void b(@NotNull Activity activityToDetach) {
        Intrinsics.checkNotNullParameter(activityToDetach, "activityToDetach");
        View decorView = activityToDetach.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "activityToDetach.window.decorView");
        e0 e0VarA = y1.a(decorView);
        if (e0VarA instanceof b) {
            b bVar = (b) e0VarA;
            bVar.c(decorView);
            bVar.f();
        }
    }
}
