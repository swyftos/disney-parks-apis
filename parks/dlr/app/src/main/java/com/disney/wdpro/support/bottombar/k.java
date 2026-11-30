package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0007\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\"\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u0019R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b$\u0010\u0019R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b/\u0010#¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/bottombar/k;", "Lcom/disney/wdpro/support/views/j;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "entry", "", "txt", CBSpecialEventsConstants.ICON, "", "isSelectable", "accessibilityHint", "", "analyticsText", "animationAsset", "", "animationDelay", "", "itemAnalytics", "isTabVisible", "<init>", "(Ljavax/inject/Provider;IIZILjava/lang/String;Ljava/lang/String;JLjava/util/Map;Z)V", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "textResource", "()I", "iconResource", "Ljavax/inject/Provider;", "I", "getTxt", "i", "setIcon", "(I)V", "Z", "j", "()Z", "e", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "g", "J", "h", "()J", "Ljava/util/Map;", "getItemAnalytics", "()Ljava/util/Map;", "k", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k extends com.disney.wdpro.support.views.j {
    public static final int $stable = 8;
    private final int accessibilityHint;

    @NotNull
    private final String analyticsText;

    @Nullable
    private final String animationAsset;
    private final long animationDelay;

    @NotNull
    private final Provider<NavigationEntry<? extends Object>> entry;
    private int icon;
    private final boolean isSelectable;
    private final boolean isTabVisible;

    @Nullable
    private final Map<String, String> itemAnalytics;
    private final int txt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@NotNull Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, int i3, @NotNull String str, @Nullable String str2, long j, @Nullable Map<String, String> map) {
        this(provider, i, i2, z, i3, str, str2, j, map, false, 512, null);
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getAccessibilityHint() {
        return this.accessibilityHint;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getAnalyticsText() {
        return this.analyticsText;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getAnimationAsset() {
        return this.animationAsset;
    }

    @Override // com.disney.wdpro.support.views.j
    @NotNull
    public NavigationEntry<?> getNavigationEntry() {
        Object obj = this.entry.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (NavigationEntry) obj;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getAnimationDelay() {
        return this.animationDelay;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @Override // com.disney.wdpro.support.views.j
    public int iconResource() {
        return this.icon;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsTabVisible() {
        return this.isTabVisible;
    }

    @Override // com.disney.wdpro.support.views.j
    /* JADX INFO: renamed from: textResource, reason: from getter */
    public int getTxt() {
        return this.txt;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@NotNull Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, @NotNull String str) {
        this(provider, i, i2, z, 0, str, null, 0L, null, false, 976, null);
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
    }

    @JvmOverloads
    public k(@NotNull Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, int i3, @NotNull String str, @Nullable String str2, long j, @Nullable Map<String, String> map, boolean z2) {
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
        this.entry = provider;
        this.txt = i;
        this.icon = i2;
        this.isSelectable = z;
        this.accessibilityHint = i3;
        this.analyticsText = str;
        this.animationAsset = str2;
        this.animationDelay = j;
        this.itemAnalytics = map;
        this.isTabVisible = z2;
    }

    public /* synthetic */ k(Provider provider, int i, int i2, boolean z, int i3, String str, String str2, long j, Map map, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, i, i2, (i4 & 8) != 0 ? true : z, (i4 & 16) != 0 ? -1 : i3, str, (i4 & 64) != 0 ? null : str2, (i4 & 128) != 0 ? 0L : j, (i4 & 256) != 0 ? null : map, (i4 & 512) != 0 ? true : z2);
    }
}
