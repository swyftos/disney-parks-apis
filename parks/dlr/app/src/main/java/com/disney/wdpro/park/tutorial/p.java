package com.disney.wdpro.park.tutorial;

import android.content.Context;
import com.disney.wdpro.commons.utils.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/tutorial/p;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/finder/b;", "finderConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/finder/b;)V", "Lcom/disney/wdpro/park/tutorial/o;", "a", "()Lcom/disney/wdpro/park/tutorial/o;", "", "b", "()Z", "Landroid/content/Context;", "Lcom/disney/wdpro/park/finder/b;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p {

    @NotNull
    public static final String KEY_LAST_TUTORIAL_VERSION_INSTALLED = "lastVersionInstalled";

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.park.finder.b finderConfig;
    public static final int $stable = 8;

    @Inject
    public p(@NotNull Context context, @NotNull com.disney.wdpro.park.finder.b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "finderConfig");
        this.context = context;
        this.finderConfig = bVar;
    }

    @NotNull
    public final o a() {
        int iH = x.h(this.context, KEY_LAST_TUTORIAL_VERSION_INSTALLED, -1);
        if (iH == -1) {
            return o.INSTALL;
        }
        return iH < this.finderConfig.e() ? o.UPGRADE : o.NONE;
    }

    public final boolean b() {
        return (this.finderConfig.f() || a() == o.NONE) ? false : true;
    }
}
