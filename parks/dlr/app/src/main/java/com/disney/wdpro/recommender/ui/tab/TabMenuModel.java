package com.disney.wdpro.recommender.ui.tab;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000e\u0010(\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b+J=\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010-\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u001aHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e¨\u00061"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;", "", ServicesConstants.NAME, "", "lottieUrl", "state", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuState;", "playEnterAnimation", "", "playExitAnimation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/tab/TabMenuState;ZZ)V", "getName", "()Ljava/lang/String;", "getLottieUrl", "getState", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuState;", "setState", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuState;)V", "getPlayEnterAnimation$recommender_lib_release", "()Z", "setPlayEnterAnimation$recommender_lib_release", "(Z)V", "getPlayExitAnimation$recommender_lib_release", "setPlayExitAnimation$recommender_lib_release", "leftMargin", "", "getLeftMargin", "()I", "setLeftMargin", "(I)V", "rightMargin", "getRightMargin", "setRightMargin", "width", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component4$recommender_lib_release", "component5", "component5$recommender_lib_release", "copy", "equals", "other", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TabMenuModel {
    public static final int $stable = 8;
    private int leftMargin;

    @Nullable
    private final String lottieUrl;

    @NotNull
    private final String name;
    private boolean playEnterAnimation;
    private boolean playExitAnimation;
    private int rightMargin;

    @NotNull
    private TabMenuState state;
    private int width;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuModel(@NotNull String str) {
        this(str, null, null, false, false, 30, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
    }

    public static /* synthetic */ TabMenuModel copy$default(TabMenuModel tabMenuModel, String str, String str2, TabMenuState tabMenuState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tabMenuModel.name;
        }
        if ((i & 2) != 0) {
            str2 = tabMenuModel.lottieUrl;
        }
        if ((i & 4) != 0) {
            tabMenuState = tabMenuModel.state;
        }
        if ((i & 8) != 0) {
            z = tabMenuModel.playEnterAnimation;
        }
        if ((i & 16) != 0) {
            z2 = tabMenuModel.playExitAnimation;
        }
        boolean z3 = z2;
        TabMenuState tabMenuState2 = tabMenuState;
        return tabMenuModel.copy(str, str2, tabMenuState2, z, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TabMenuState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component4$recommender_lib_release, reason: from getter */
    public final boolean getPlayEnterAnimation() {
        return this.playEnterAnimation;
    }

    /* JADX INFO: renamed from: component5$recommender_lib_release, reason: from getter */
    public final boolean getPlayExitAnimation() {
        return this.playExitAnimation;
    }

    @NotNull
    public final TabMenuModel copy(@NotNull String name, @Nullable String lottieUrl, @NotNull TabMenuState state, boolean playEnterAnimation, boolean playExitAnimation) {
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(state, "state");
        return new TabMenuModel(name, lottieUrl, state, playEnterAnimation, playExitAnimation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabMenuModel)) {
            return false;
        }
        TabMenuModel tabMenuModel = (TabMenuModel) other;
        return Intrinsics.areEqual(this.name, tabMenuModel.name) && Intrinsics.areEqual(this.lottieUrl, tabMenuModel.lottieUrl) && this.state == tabMenuModel.state && this.playEnterAnimation == tabMenuModel.playEnterAnimation && this.playExitAnimation == tabMenuModel.playExitAnimation;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    @Nullable
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getPlayEnterAnimation$recommender_lib_release() {
        return this.playEnterAnimation;
    }

    public final boolean getPlayExitAnimation$recommender_lib_release() {
        return this.playExitAnimation;
    }

    public final int getRightMargin() {
        return this.rightMargin;
    }

    @NotNull
    public final TabMenuState getState() {
        return this.state;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.lottieUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.playEnterAnimation)) * 31) + Boolean.hashCode(this.playExitAnimation);
    }

    public final void setLeftMargin(int i) {
        this.leftMargin = i;
    }

    public final void setPlayEnterAnimation$recommender_lib_release(boolean z) {
        this.playEnterAnimation = z;
    }

    public final void setPlayExitAnimation$recommender_lib_release(boolean z) {
        this.playExitAnimation = z;
    }

    public final void setRightMargin(int i) {
        this.rightMargin = i;
    }

    public final void setState(@NotNull TabMenuState tabMenuState) {
        Intrinsics.checkNotNullParameter(tabMenuState, "<set-?>");
        this.state = tabMenuState;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @NotNull
    public String toString() {
        return "TabMenuModel(name=" + this.name + ", lottieUrl=" + this.lottieUrl + ", state=" + this.state + ", playEnterAnimation=" + this.playEnterAnimation + ", playExitAnimation=" + this.playExitAnimation + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuModel(@NotNull String str, @Nullable String str2) {
        this(str, str2, null, false, false, 28, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuModel(@NotNull String str, @Nullable String str2, @NotNull TabMenuState tabMenuState) {
        this(str, str2, tabMenuState, false, false, 24, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(tabMenuState, "state");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuModel(@NotNull String str, @Nullable String str2, @NotNull TabMenuState tabMenuState, boolean z) {
        this(str, str2, tabMenuState, z, false, 16, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(tabMenuState, "state");
    }

    @JvmOverloads
    public TabMenuModel(@NotNull String str, @Nullable String str2, @NotNull TabMenuState tabMenuState, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(tabMenuState, "state");
        this.name = str;
        this.lottieUrl = str2;
        this.state = tabMenuState;
        this.playEnterAnimation = z;
        this.playExitAnimation = z2;
    }

    public /* synthetic */ TabMenuModel(String str, String str2, TabMenuState tabMenuState, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? TabMenuState.NEUTRAL : tabMenuState, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }
}
