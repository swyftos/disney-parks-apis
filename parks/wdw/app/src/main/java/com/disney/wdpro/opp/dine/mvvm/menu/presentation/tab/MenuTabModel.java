package com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lottieUrl", "isSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", "wasAnimated", "playEnterAnimation", "playExitAnimation", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZ)V", "getName", "()Ljava/lang/String;", "getLottieUrl", "()Z", "setSelected", "(Z)V", "getId", "setId", "(Ljava/lang/String;)V", "getWasAnimated$opp_dine_ui_release", "setWasAnimated$opp_dine_ui_release", "getPlayEnterAnimation$opp_dine_ui_release", "setPlayEnterAnimation$opp_dine_ui_release", "getPlayExitAnimation$opp_dine_ui_release", "setPlayExitAnimation$opp_dine_ui_release", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuTabModel {
    public static final int $stable = 8;

    @Nullable
    private String id;
    private boolean isSelected;

    @Nullable
    private final String lottieUrl;

    @NotNull
    private final String name;
    private boolean playEnterAnimation;
    private boolean playExitAnimation;
    private boolean wasAnimated;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabModel(@NotNull String str, @Nullable String str2) {
        this(str, null, false, str2, false, false, false, 118, null);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: getPlayEnterAnimation$opp_dine_ui_release, reason: from getter */
    public final boolean getPlayEnterAnimation() {
        return this.playEnterAnimation;
    }

    /* JADX INFO: renamed from: getPlayExitAnimation$opp_dine_ui_release, reason: from getter */
    public final boolean getPlayExitAnimation() {
        return this.playExitAnimation;
    }

    /* JADX INFO: renamed from: getWasAnimated$opp_dine_ui_release, reason: from getter */
    public final boolean getWasAnimated() {
        return this.wasAnimated;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setPlayEnterAnimation$opp_dine_ui_release(boolean z) {
        this.playEnterAnimation = z;
    }

    public final void setPlayExitAnimation$opp_dine_ui_release(boolean z) {
        this.playExitAnimation = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setWasAnimated$opp_dine_ui_release(boolean z) {
        this.wasAnimated = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabModel(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, false, str3, false, false, false, 116, null);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabModel(@NotNull String str, @Nullable String str2, boolean z, @Nullable String str3) {
        this(str, str2, z, str3, false, false, false, 112, null);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabModel(@NotNull String str, @Nullable String str2, boolean z, @Nullable String str3, boolean z2) {
        this(str, str2, z, str3, z2, false, false, 96, null);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabModel(@NotNull String str, @Nullable String str2, boolean z, @Nullable String str3, boolean z2, boolean z3) {
        this(str, str2, z, str3, z2, z3, false, 64, null);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    @JvmOverloads
    public MenuTabModel(@NotNull String str, @Nullable String str2, boolean z, @Nullable String str3, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.lottieUrl = str2;
        this.isSelected = z;
        this.id = str3;
        this.wasAnimated = z2;
        this.playEnterAnimation = z3;
        this.playExitAnimation = z4;
    }

    public /* synthetic */ MenuTabModel(String str, String str2, boolean z, String str3, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z, str3, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4);
    }
}
