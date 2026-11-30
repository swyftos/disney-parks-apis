package com.disney.wdpro.support.bottombar;

import android.app.Activity;
import com.disney.wdpro.async_messaging.salesforce.SalesForceActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/park/di/u;", "", "<init>", "()V", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "a", "()Ljava/util/Set;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class u {
    public static final int $stable = 0;

    @NotNull
    public static final u INSTANCE = new u();

    private u() {
    }

    @JvmStatic
    @Named("ExcludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> a() {
        return SetsKt.setOf(new Class[]{SplashActivity.class, SalesForceActivity.class});
    }
}
