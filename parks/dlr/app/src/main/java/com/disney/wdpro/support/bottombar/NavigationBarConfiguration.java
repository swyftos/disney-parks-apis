package com.disney.wdpro.support.bottombar;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.w, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/bottombar/w;", "", "", "Lcom/disney/wdpro/support/bottombar/k0;", "tabs", "<init>", "(Ljava/util/List;)V", "a", "(Ljava/util/List;)Lcom/disney/wdpro/support/bottombar/w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigationBarConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final List<TabConfiguration> tabs;

    public NavigationBarConfiguration(@NotNull List<TabConfiguration> list) {
        Intrinsics.checkNotNullParameter(list, "tabs");
        this.tabs = list;
    }

    @NotNull
    public final NavigationBarConfiguration a(@NotNull List<TabConfiguration> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        return new NavigationBarConfiguration(tabs);
    }

    @NotNull
    public final List<TabConfiguration> b() {
        return this.tabs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigationBarConfiguration) && Intrinsics.areEqual(this.tabs, ((NavigationBarConfiguration) other).tabs);
    }

    public int hashCode() {
        return this.tabs.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigationBarConfiguration(tabs=" + this.tabs + ")";
    }
}
