package com.disney.wdpro.photopasscommons.ext;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0011\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/commons/f;", "fragment", "", "c", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/commons/f;)V", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "anim", "Landroid/app/Activity;", "activity", "", "pushToBackStack", "d", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/commons/f;Lcom/disney/wdpro/aligator/NavigationEntry$b;Landroid/app/Activity;Z)V", "Landroid/content/Context;", "", "url", "e", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "message", "", "cause", "a", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Ljava/lang/Throwable;)V", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class q {
    @JvmOverloads
    public static final void a(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull String str, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        oVar.recordHandledException(new Exception(str, th));
    }

    public static /* synthetic */ void b(com.disney.wdpro.analytics.o oVar, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        a(oVar, str, th);
    }

    public static final void c(@NotNull com.disney.wdpro.aligator.c cVar, @NotNull com.disney.wdpro.commons.f fVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(fVar, "fragment");
        cVar.v(fVar).m().navigate();
    }

    public static final void d(@NotNull com.disney.wdpro.aligator.c cVar, @NotNull com.disney.wdpro.commons.f fVar, @NotNull NavigationEntry.b bVar, @NotNull Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(fVar, "fragment");
        Intrinsics.checkNotNullParameter(bVar, "anim");
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentNavigationEntry.b bVarV = cVar.v(fVar);
        if (!z) {
            bVarV.m();
        }
        bVarV.withAnimations(bVar).navigate();
        activity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    public static final void e(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        context.startActivity(intent);
    }
}
