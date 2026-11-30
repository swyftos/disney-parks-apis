package com.disney.wdpro.park.model;

import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/model/DynamicActionItem;", "Lcom/disney/wdpro/park/model/ActionItem;", "title", "", "subTitle", "contentDescription", "stringIcon", "lottieIcon", "lottieURL", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "analyticsText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;)V", "getStringIcon", "()Ljava/lang/String;", "setStringIcon", "(Ljava/lang/String;)V", "getLottieIcon", "setLottieIcon", "getLottieURL", "setLottieURL", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DynamicActionItem extends ActionItem {
    public static final int $stable = 8;

    @Nullable
    private String lottieIcon;

    @Nullable
    private String lottieURL;

    @Nullable
    private NavigationEntry<?> navigationEntry;

    @Nullable
    private String stringIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str7) {
        super(str, str2, str3, -1, null, navigationEntry, str7, 0, false, null, null, 1936, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str7, "analyticsText");
        this.stringIcon = str4;
        this.lottieIcon = str5;
        this.lottieURL = str6;
        this.navigationEntry = navigationEntry;
    }

    @Nullable
    public final String getLottieIcon() {
        return this.lottieIcon;
    }

    @Nullable
    public final String getLottieURL() {
        return this.lottieURL;
    }

    @Override // com.disney.wdpro.park.model.ActionItem
    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        return this.navigationEntry;
    }

    @Nullable
    public final String getStringIcon() {
        return this.stringIcon;
    }

    public final void setLottieIcon(@Nullable String str) {
        this.lottieIcon = str;
    }

    public final void setLottieURL(@Nullable String str) {
        this.lottieURL = str;
    }

    public void setNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
        this.navigationEntry = navigationEntry;
    }

    public final void setStringIcon(@Nullable String str) {
        this.stringIcon = str;
    }

    public /* synthetic */ DynamicActionItem(String str, String str2, String str3, String str4, String str5, String str6, NavigationEntry navigationEntry, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, navigationEntry, str7);
    }
}
