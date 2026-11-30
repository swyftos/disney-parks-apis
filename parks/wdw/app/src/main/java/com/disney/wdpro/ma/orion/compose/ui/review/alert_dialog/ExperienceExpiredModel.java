package com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003Ju\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ExperienceExpiredModel;", "", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "btnText", "isVisible", "Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ShowDialog;", "isDismissible", "", "isOnBackPressDialogDismissible", "onDismiss", "Lkotlin/Function0;", "", "onBtnClick", "onBackPress", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ShowDialog;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessage", "getBtnText", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ShowDialog;", "()Z", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "getOnBtnClick", "getOnBackPress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceExpiredModel {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility btnText;
    private final boolean isDismissible;
    private final boolean isOnBackPressDialogDismissible;

    @NotNull
    private final ShowDialog isVisible;

    @NotNull
    private final TextWithAccessibility message;

    @NotNull
    private final Function0<Unit> onBackPress;

    @NotNull
    private final Function0<Unit> onBtnClick;

    @NotNull
    private final Function0<Unit> onDismiss;

    @NotNull
    private final TextWithAccessibility title;

    public ExperienceExpiredModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull ShowDialog showDialog, boolean z, boolean z2, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "message");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "btnText");
        Intrinsics.checkNotNullParameter(showDialog, "isVisible");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onBtnClick");
        Intrinsics.checkNotNullParameter(function2, "onBackPress");
        this.title = textWithAccessibility;
        this.message = textWithAccessibility2;
        this.btnText = textWithAccessibility3;
        this.isVisible = showDialog;
        this.isDismissible = z;
        this.isOnBackPressDialogDismissible = z2;
        this.onDismiss = function0;
        this.onBtnClick = function1;
        this.onBackPress = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExperienceExpiredModel copy$default(ExperienceExpiredModel experienceExpiredModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, ShowDialog showDialog, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = experienceExpiredModel.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = experienceExpiredModel.message;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = experienceExpiredModel.btnText;
        }
        if ((i & 8) != 0) {
            showDialog = experienceExpiredModel.isVisible;
        }
        if ((i & 16) != 0) {
            z = experienceExpiredModel.isDismissible;
        }
        if ((i & 32) != 0) {
            z2 = experienceExpiredModel.isOnBackPressDialogDismissible;
        }
        if ((i & 64) != 0) {
            function0 = experienceExpiredModel.onDismiss;
        }
        if ((i & 128) != 0) {
            function1 = experienceExpiredModel.onBtnClick;
        }
        if ((i & 256) != 0) {
            function2 = experienceExpiredModel.onBackPress;
        }
        Function0 function3 = function1;
        Function0 function4 = function2;
        boolean z3 = z2;
        Function0 function5 = function0;
        boolean z4 = z;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        return experienceExpiredModel.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility4, showDialog, z4, z3, function5, function3, function4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getBtnText() {
        return this.btnText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ShowDialog getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDismissible() {
        return this.isDismissible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOnBackPressDialogDismissible() {
        return this.isOnBackPressDialogDismissible;
    }

    @NotNull
    public final Function0<Unit> component7() {
        return this.onDismiss;
    }

    @NotNull
    public final Function0<Unit> component8() {
        return this.onBtnClick;
    }

    @NotNull
    public final Function0<Unit> component9() {
        return this.onBackPress;
    }

    @NotNull
    public final ExperienceExpiredModel copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility message, @NotNull TextWithAccessibility btnText, @NotNull ShowDialog isVisible, boolean isDismissible, boolean isOnBackPressDialogDismissible, @NotNull Function0<Unit> onDismiss, @NotNull Function0<Unit> onBtnClick, @NotNull Function0<Unit> onBackPress) {
        Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(isVisible, "isVisible");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onBtnClick, "onBtnClick");
        Intrinsics.checkNotNullParameter(onBackPress, "onBackPress");
        return new ExperienceExpiredModel(title, message, btnText, isVisible, isDismissible, isOnBackPressDialogDismissible, onDismiss, onBtnClick, onBackPress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceExpiredModel)) {
            return false;
        }
        ExperienceExpiredModel experienceExpiredModel = (ExperienceExpiredModel) other;
        return Intrinsics.areEqual(this.title, experienceExpiredModel.title) && Intrinsics.areEqual(this.message, experienceExpiredModel.message) && Intrinsics.areEqual(this.btnText, experienceExpiredModel.btnText) && Intrinsics.areEqual(this.isVisible, experienceExpiredModel.isVisible) && this.isDismissible == experienceExpiredModel.isDismissible && this.isOnBackPressDialogDismissible == experienceExpiredModel.isOnBackPressDialogDismissible && Intrinsics.areEqual(this.onDismiss, experienceExpiredModel.onDismiss) && Intrinsics.areEqual(this.onBtnClick, experienceExpiredModel.onBtnClick) && Intrinsics.areEqual(this.onBackPress, experienceExpiredModel.onBackPress);
    }

    @NotNull
    public final TextWithAccessibility getBtnText() {
        return this.btnText;
    }

    @NotNull
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    public final Function0<Unit> getOnBackPress() {
        return this.onBackPress;
    }

    @NotNull
    public final Function0<Unit> getOnBtnClick() {
        return this.onBtnClick;
    }

    @NotNull
    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.btnText.hashCode()) * 31) + this.isVisible.hashCode()) * 31) + Boolean.hashCode(this.isDismissible)) * 31) + Boolean.hashCode(this.isOnBackPressDialogDismissible)) * 31) + this.onDismiss.hashCode()) * 31) + this.onBtnClick.hashCode()) * 31) + this.onBackPress.hashCode();
    }

    public final boolean isDismissible() {
        return this.isDismissible;
    }

    public final boolean isOnBackPressDialogDismissible() {
        return this.isOnBackPressDialogDismissible;
    }

    @NotNull
    public final ShowDialog isVisible() {
        return this.isVisible;
    }

    @NotNull
    public String toString() {
        return "ExperienceExpiredModel(title=" + this.title + ", message=" + this.message + ", btnText=" + this.btnText + ", isVisible=" + this.isVisible + ", isDismissible=" + this.isDismissible + ", isOnBackPressDialogDismissible=" + this.isOnBackPressDialogDismissible + ", onDismiss=" + this.onDismiss + ", onBtnClick=" + this.onBtnClick + ", onBackPress=" + this.onBackPress + ")";
    }

    public /* synthetic */ ExperienceExpiredModel(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, ShowDialog showDialog, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, showDialog, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? new Function0() { // from class: w00.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 128) != 0 ? new Function0() { // from class: w00.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function1, (i & 256) != 0 ? new Function0() { // from class: w00.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function2);
    }
}
