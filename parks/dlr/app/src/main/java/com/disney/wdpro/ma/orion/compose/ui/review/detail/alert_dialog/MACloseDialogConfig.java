package com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog;

import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003J\u0085\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogConfig;", "", "titleConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "msgConfig", "leftBtnConfig", "rightBtnConfig", "isVisible", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/ShowCloseDialog;", "onDismiss", "Lkotlin/Function0;", "", "onBackPress", "onLeftBtnClick", "onRightBtnClick", "backgroundConfig", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MABackgroundStyleConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/ShowCloseDialog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MABackgroundStyleConfig;)V", "getTitleConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getMsgConfig", "getLeftBtnConfig", "getRightBtnConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/ShowCloseDialog;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "getOnBackPress", "getOnLeftBtnClick", "getOnRightBtnClick", "getBackgroundConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MABackgroundStyleConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MACloseDialogConfig {
    public static final int $stable = MATextStyleConfig.$stable;

    @NotNull
    private final MABackgroundStyleConfig backgroundConfig;

    @NotNull
    private final ShowCloseDialog isVisible;

    @NotNull
    private final MATextStyleConfig leftBtnConfig;

    @NotNull
    private final MATextStyleConfig msgConfig;

    @NotNull
    private final Function0<Unit> onBackPress;

    @NotNull
    private final Function0<Unit> onDismiss;

    @NotNull
    private final Function0<Unit> onLeftBtnClick;

    @NotNull
    private final Function0<Unit> onRightBtnClick;

    @NotNull
    private final MATextStyleConfig rightBtnConfig;

    @NotNull
    private final MATextStyleConfig titleConfig;

    public MACloseDialogConfig(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2, @NotNull MATextStyleConfig mATextStyleConfig3, @NotNull MATextStyleConfig mATextStyleConfig4, @NotNull ShowCloseDialog showCloseDialog, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, @NotNull MABackgroundStyleConfig mABackgroundStyleConfig) {
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(mATextStyleConfig2, "msgConfig");
        Intrinsics.checkNotNullParameter(mATextStyleConfig3, "leftBtnConfig");
        Intrinsics.checkNotNullParameter(mATextStyleConfig4, "rightBtnConfig");
        Intrinsics.checkNotNullParameter(showCloseDialog, "isVisible");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onBackPress");
        Intrinsics.checkNotNullParameter(function2, "onLeftBtnClick");
        Intrinsics.checkNotNullParameter(function3, "onRightBtnClick");
        Intrinsics.checkNotNullParameter(mABackgroundStyleConfig, "backgroundConfig");
        this.titleConfig = mATextStyleConfig;
        this.msgConfig = mATextStyleConfig2;
        this.leftBtnConfig = mATextStyleConfig3;
        this.rightBtnConfig = mATextStyleConfig4;
        this.isVisible = showCloseDialog;
        this.onDismiss = function0;
        this.onBackPress = function1;
        this.onLeftBtnClick = function2;
        this.onRightBtnClick = function3;
        this.backgroundConfig = mABackgroundStyleConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MACloseDialogConfig copy$default(MACloseDialogConfig mACloseDialogConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MATextStyleConfig mATextStyleConfig3, MATextStyleConfig mATextStyleConfig4, ShowCloseDialog showCloseDialog, Function0 function0, Function0 function1, Function0 function2, Function0 function3, MABackgroundStyleConfig mABackgroundStyleConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            mATextStyleConfig = mACloseDialogConfig.titleConfig;
        }
        if ((i & 2) != 0) {
            mATextStyleConfig2 = mACloseDialogConfig.msgConfig;
        }
        if ((i & 4) != 0) {
            mATextStyleConfig3 = mACloseDialogConfig.leftBtnConfig;
        }
        if ((i & 8) != 0) {
            mATextStyleConfig4 = mACloseDialogConfig.rightBtnConfig;
        }
        if ((i & 16) != 0) {
            showCloseDialog = mACloseDialogConfig.isVisible;
        }
        if ((i & 32) != 0) {
            function0 = mACloseDialogConfig.onDismiss;
        }
        if ((i & 64) != 0) {
            function1 = mACloseDialogConfig.onBackPress;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            function2 = mACloseDialogConfig.onLeftBtnClick;
        }
        if ((i & 256) != 0) {
            function3 = mACloseDialogConfig.onRightBtnClick;
        }
        if ((i & 512) != 0) {
            mABackgroundStyleConfig = mACloseDialogConfig.backgroundConfig;
        }
        Function0 function4 = function3;
        MABackgroundStyleConfig mABackgroundStyleConfig2 = mABackgroundStyleConfig;
        Function0 function5 = function1;
        Function0 function6 = function2;
        ShowCloseDialog showCloseDialog2 = showCloseDialog;
        Function0 function7 = function0;
        return mACloseDialogConfig.copy(mATextStyleConfig, mATextStyleConfig2, mATextStyleConfig3, mATextStyleConfig4, showCloseDialog2, function7, function5, function6, function4, mABackgroundStyleConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MATextStyleConfig getTitleConfig() {
        return this.titleConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MABackgroundStyleConfig getBackgroundConfig() {
        return this.backgroundConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MATextStyleConfig getMsgConfig() {
        return this.msgConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MATextStyleConfig getLeftBtnConfig() {
        return this.leftBtnConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MATextStyleConfig getRightBtnConfig() {
        return this.rightBtnConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ShowCloseDialog getIsVisible() {
        return this.isVisible;
    }

    @NotNull
    public final Function0<Unit> component6() {
        return this.onDismiss;
    }

    @NotNull
    public final Function0<Unit> component7() {
        return this.onBackPress;
    }

    @NotNull
    public final Function0<Unit> component8() {
        return this.onLeftBtnClick;
    }

    @NotNull
    public final Function0<Unit> component9() {
        return this.onRightBtnClick;
    }

    @NotNull
    public final MACloseDialogConfig copy(@NotNull MATextStyleConfig titleConfig, @NotNull MATextStyleConfig msgConfig, @NotNull MATextStyleConfig leftBtnConfig, @NotNull MATextStyleConfig rightBtnConfig, @NotNull ShowCloseDialog isVisible, @NotNull Function0<Unit> onDismiss, @NotNull Function0<Unit> onBackPress, @NotNull Function0<Unit> onLeftBtnClick, @NotNull Function0<Unit> onRightBtnClick, @NotNull MABackgroundStyleConfig backgroundConfig) {
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(msgConfig, "msgConfig");
        Intrinsics.checkNotNullParameter(leftBtnConfig, "leftBtnConfig");
        Intrinsics.checkNotNullParameter(rightBtnConfig, "rightBtnConfig");
        Intrinsics.checkNotNullParameter(isVisible, "isVisible");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onBackPress, "onBackPress");
        Intrinsics.checkNotNullParameter(onLeftBtnClick, "onLeftBtnClick");
        Intrinsics.checkNotNullParameter(onRightBtnClick, "onRightBtnClick");
        Intrinsics.checkNotNullParameter(backgroundConfig, "backgroundConfig");
        return new MACloseDialogConfig(titleConfig, msgConfig, leftBtnConfig, rightBtnConfig, isVisible, onDismiss, onBackPress, onLeftBtnClick, onRightBtnClick, backgroundConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MACloseDialogConfig)) {
            return false;
        }
        MACloseDialogConfig mACloseDialogConfig = (MACloseDialogConfig) other;
        return Intrinsics.areEqual(this.titleConfig, mACloseDialogConfig.titleConfig) && Intrinsics.areEqual(this.msgConfig, mACloseDialogConfig.msgConfig) && Intrinsics.areEqual(this.leftBtnConfig, mACloseDialogConfig.leftBtnConfig) && Intrinsics.areEqual(this.rightBtnConfig, mACloseDialogConfig.rightBtnConfig) && Intrinsics.areEqual(this.isVisible, mACloseDialogConfig.isVisible) && Intrinsics.areEqual(this.onDismiss, mACloseDialogConfig.onDismiss) && Intrinsics.areEqual(this.onBackPress, mACloseDialogConfig.onBackPress) && Intrinsics.areEqual(this.onLeftBtnClick, mACloseDialogConfig.onLeftBtnClick) && Intrinsics.areEqual(this.onRightBtnClick, mACloseDialogConfig.onRightBtnClick) && Intrinsics.areEqual(this.backgroundConfig, mACloseDialogConfig.backgroundConfig);
    }

    @NotNull
    public final MABackgroundStyleConfig getBackgroundConfig() {
        return this.backgroundConfig;
    }

    @NotNull
    public final MATextStyleConfig getLeftBtnConfig() {
        return this.leftBtnConfig;
    }

    @NotNull
    public final MATextStyleConfig getMsgConfig() {
        return this.msgConfig;
    }

    @NotNull
    public final Function0<Unit> getOnBackPress() {
        return this.onBackPress;
    }

    @NotNull
    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    @NotNull
    public final Function0<Unit> getOnLeftBtnClick() {
        return this.onLeftBtnClick;
    }

    @NotNull
    public final Function0<Unit> getOnRightBtnClick() {
        return this.onRightBtnClick;
    }

    @NotNull
    public final MATextStyleConfig getRightBtnConfig() {
        return this.rightBtnConfig;
    }

    @NotNull
    public final MATextStyleConfig getTitleConfig() {
        return this.titleConfig;
    }

    public int hashCode() {
        return (((((((((((((((((this.titleConfig.hashCode() * 31) + this.msgConfig.hashCode()) * 31) + this.leftBtnConfig.hashCode()) * 31) + this.rightBtnConfig.hashCode()) * 31) + this.isVisible.hashCode()) * 31) + this.onDismiss.hashCode()) * 31) + this.onBackPress.hashCode()) * 31) + this.onLeftBtnClick.hashCode()) * 31) + this.onRightBtnClick.hashCode()) * 31) + this.backgroundConfig.hashCode();
    }

    @NotNull
    public final ShowCloseDialog isVisible() {
        return this.isVisible;
    }

    @NotNull
    public String toString() {
        return "MACloseDialogConfig(titleConfig=" + this.titleConfig + ", msgConfig=" + this.msgConfig + ", leftBtnConfig=" + this.leftBtnConfig + ", rightBtnConfig=" + this.rightBtnConfig + ", isVisible=" + this.isVisible + ", onDismiss=" + this.onDismiss + ", onBackPress=" + this.onBackPress + ", onLeftBtnClick=" + this.onLeftBtnClick + ", onRightBtnClick=" + this.onRightBtnClick + ", backgroundConfig=" + this.backgroundConfig + ")";
    }

    public /* synthetic */ MACloseDialogConfig(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MATextStyleConfig mATextStyleConfig3, MATextStyleConfig mATextStyleConfig4, ShowCloseDialog showCloseDialog, Function0 function0, Function0 function1, Function0 function2, Function0 function3, MABackgroundStyleConfig mABackgroundStyleConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mATextStyleConfig, mATextStyleConfig2, mATextStyleConfig3, mATextStyleConfig4, showCloseDialog, function0, function1, function2, function3, (i & 512) != 0 ? new MABackgroundStyleConfig(0L, null, 3, null) : mABackgroundStyleConfig);
    }
}
