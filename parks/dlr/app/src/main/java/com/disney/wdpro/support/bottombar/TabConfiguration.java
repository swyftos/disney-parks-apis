package com.disney.wdpro.support.bottombar;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.NavigationEntry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.k0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\"\b\u0002\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0015\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJÞ\u0001\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\"\b\u0002\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0015\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b1\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b2\u0010\u001eR#\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u00103\u001a\u0004\b4\u00105R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u00103\u001a\u0004\b6\u00105R1\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0015\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b:\u0010-R\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b;\u0010-¨\u0006<"}, d2 = {"Lcom/disney/wdpro/support/bottombar/k0;", "", "", "id", "label", "selectedIconUrl", "unselectedIconUrl", "selectedFallbackAsset", "unselectedFallbackAsset", "", "showNotification", "", "notificationCount", "notificationTextSingular", "notificationTextPlural", "Lkotlin/Function0;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Landroidx/fragment/app/Fragment;", "contentFactory", "Lkotlin/Pair;", "", "analytics", "isDefault", "defaultShowGradient", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/Pair;ZZ)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/Pair;ZZ)Lcom/disney/wdpro/support/bottombar/k0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "f", "l", "o", "k", "n", "Z", "m", "()Z", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "j", "i", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "d", "Lkotlin/Pair;", "c", "()Lkotlin/Pair;", "p", "getDefaultShowGradient", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabConfiguration {
    public static final int $stable = 8;

    @Nullable
    private final Pair<String, Map<String, String>> analytics;

    @Nullable
    private final Function0<Fragment> contentFactory;
    private final boolean defaultShowGradient;

    @NotNull
    private final String id;
    private final boolean isDefault;

    @NotNull
    private final String label;

    @Nullable
    private final Function0<NavigationEntry<?>> navigationEntry;

    @Nullable
    private final Integer notificationCount;

    @Nullable
    private final String notificationTextPlural;

    @Nullable
    private final String notificationTextSingular;

    @NotNull
    private final String selectedFallbackAsset;

    @Nullable
    private final String selectedIconUrl;
    private final boolean showNotification;

    @NotNull
    private final String unselectedFallbackAsset;

    @Nullable
    private final String unselectedIconUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public TabConfiguration(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, boolean z, @Nullable Integer num, @Nullable String str7, @Nullable String str8, @Nullable Function0<? extends NavigationEntry<?>> function0, @Nullable Function0<? extends Fragment> function1, @Nullable Pair<String, ? extends Map<String, String>> pair, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "label");
        Intrinsics.checkNotNullParameter(str5, "selectedFallbackAsset");
        Intrinsics.checkNotNullParameter(str6, "unselectedFallbackAsset");
        this.id = str;
        this.label = str2;
        this.selectedIconUrl = str3;
        this.unselectedIconUrl = str4;
        this.selectedFallbackAsset = str5;
        this.unselectedFallbackAsset = str6;
        this.showNotification = z;
        this.notificationCount = num;
        this.notificationTextSingular = str7;
        this.notificationTextPlural = str8;
        this.navigationEntry = function0;
        this.contentFactory = function1;
        this.analytics = pair;
        this.isDefault = z2;
        this.defaultShowGradient = z3;
    }

    @NotNull
    public final TabConfiguration a(@NotNull String id, @NotNull String label, @Nullable String selectedIconUrl, @Nullable String unselectedIconUrl, @NotNull String selectedFallbackAsset, @NotNull String unselectedFallbackAsset, boolean showNotification, @Nullable Integer notificationCount, @Nullable String notificationTextSingular, @Nullable String notificationTextPlural, @Nullable Function0<? extends NavigationEntry<?>> navigationEntry, @Nullable Function0<? extends Fragment> contentFactory, @Nullable Pair<String, ? extends Map<String, String>> analytics, boolean isDefault, boolean defaultShowGradient) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(selectedFallbackAsset, "selectedFallbackAsset");
        Intrinsics.checkNotNullParameter(unselectedFallbackAsset, "unselectedFallbackAsset");
        return new TabConfiguration(id, label, selectedIconUrl, unselectedIconUrl, selectedFallbackAsset, unselectedFallbackAsset, showNotification, notificationCount, notificationTextSingular, notificationTextPlural, navigationEntry, contentFactory, analytics, isDefault, defaultShowGradient);
    }

    @Nullable
    public final Pair<String, Map<String, String>> c() {
        return this.analytics;
    }

    @Nullable
    public final Function0<Fragment> d() {
        return this.contentFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabConfiguration)) {
            return false;
        }
        TabConfiguration tabConfiguration = (TabConfiguration) other;
        return Intrinsics.areEqual(this.id, tabConfiguration.id) && Intrinsics.areEqual(this.label, tabConfiguration.label) && Intrinsics.areEqual(this.selectedIconUrl, tabConfiguration.selectedIconUrl) && Intrinsics.areEqual(this.unselectedIconUrl, tabConfiguration.unselectedIconUrl) && Intrinsics.areEqual(this.selectedFallbackAsset, tabConfiguration.selectedFallbackAsset) && Intrinsics.areEqual(this.unselectedFallbackAsset, tabConfiguration.unselectedFallbackAsset) && this.showNotification == tabConfiguration.showNotification && Intrinsics.areEqual(this.notificationCount, tabConfiguration.notificationCount) && Intrinsics.areEqual(this.notificationTextSingular, tabConfiguration.notificationTextSingular) && Intrinsics.areEqual(this.notificationTextPlural, tabConfiguration.notificationTextPlural) && Intrinsics.areEqual(this.navigationEntry, tabConfiguration.navigationEntry) && Intrinsics.areEqual(this.contentFactory, tabConfiguration.contentFactory) && Intrinsics.areEqual(this.analytics, tabConfiguration.analytics) && this.isDefault == tabConfiguration.isDefault && this.defaultShowGradient == tabConfiguration.defaultShowGradient;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final Function0<NavigationEntry<?>> g() {
        return this.navigationEntry;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getNotificationCount() {
        return this.notificationCount;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.label.hashCode()) * 31;
        String str = this.selectedIconUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.unselectedIconUrl;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectedFallbackAsset.hashCode()) * 31) + this.unselectedFallbackAsset.hashCode()) * 31) + Boolean.hashCode(this.showNotification)) * 31;
        Integer num = this.notificationCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.notificationTextSingular;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.notificationTextPlural;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Function0<NavigationEntry<?>> function0 = this.navigationEntry;
        int iHashCode7 = (iHashCode6 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Fragment> function1 = this.contentFactory;
        int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Pair<String, Map<String, String>> pair = this.analytics;
        return ((((iHashCode8 + (pair != null ? pair.hashCode() : 0)) * 31) + Boolean.hashCode(this.isDefault)) * 31) + Boolean.hashCode(this.defaultShowGradient);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getNotificationTextPlural() {
        return this.notificationTextPlural;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getNotificationTextSingular() {
        return this.notificationTextSingular;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSelectedFallbackAsset() {
        return this.selectedFallbackAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSelectedIconUrl() {
        return this.selectedIconUrl;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getShowNotification() {
        return this.showNotification;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getUnselectedFallbackAsset() {
        return this.unselectedFallbackAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getUnselectedIconUrl() {
        return this.unselectedIconUrl;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    @NotNull
    public String toString() {
        return "TabConfiguration(id=" + this.id + ", label=" + this.label + ", selectedIconUrl=" + this.selectedIconUrl + ", unselectedIconUrl=" + this.unselectedIconUrl + ", selectedFallbackAsset=" + this.selectedFallbackAsset + ", unselectedFallbackAsset=" + this.unselectedFallbackAsset + ", showNotification=" + this.showNotification + ", notificationCount=" + this.notificationCount + ", notificationTextSingular=" + this.notificationTextSingular + ", notificationTextPlural=" + this.notificationTextPlural + ", navigationEntry=" + this.navigationEntry + ", contentFactory=" + this.contentFactory + ", analytics=" + this.analytics + ", isDefault=" + this.isDefault + ", defaultShowGradient=" + this.defaultShowGradient + ")";
    }

    public /* synthetic */ TabConfiguration(String str, String str2, String str3, String str4, String str5, String str6, boolean z, Integer num, String str7, String str8, Function0 function0, Function0 function1, Pair pair, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, str5, str6, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : function0, (i & 2048) != 0 ? null : function1, (i & 4096) != 0 ? null : pair, (i & 8192) != 0 ? false : z2, (i & 16384) != 0 ? true : z3);
    }
}
