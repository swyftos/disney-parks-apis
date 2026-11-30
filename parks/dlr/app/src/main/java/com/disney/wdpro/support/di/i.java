package com.disney.wdpro.support.di;

import android.content.Context;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/di/i;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/y;", "sharedPreferences", "Lz70/b;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/y;)Lz70/b;", "La80/b;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/y;)La80/b;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final z70.b a(@NotNull Context context, @NotNull com.disney.wdpro.commons.utils.y sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return new z70.a(context, sharedPreferences);
    }

    @Singleton
    @NotNull
    public final a80.b b(@NotNull Context context, @NotNull com.disney.wdpro.commons.utils.y sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return new a80.a(context, sharedPreferences);
    }
}
