package qp;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qp.q, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001f\u0010\u0010R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"Lqp/q;", StringUtils.EMPTY, StringUtils.EMPTY, "peptasiaDismissIcon", Breadcrumb.MESSAGE_KEY, "positiveCta", "Lkotlin/Function0;", StringUtils.EMPTY, "onPositiveAction", "negativeCta", "onNegativeAction", "onDismissAction", "accessibilityDismiss", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "b", "g", "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "c", "d", "getOnDismissAction", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FnbConfirmationDialogModel {
    public static final int $stable = 0;

    @NotNull
    private final String accessibilityDismiss;

    @NotNull
    private final String message;

    @NotNull
    private final String negativeCta;

    @NotNull
    private final Function0<Unit> onDismissAction;

    @NotNull
    private final Function0<Unit> onNegativeAction;

    @NotNull
    private final Function0<Unit> onPositiveAction;

    @NotNull
    private final String peptasiaDismissIcon;

    @NotNull
    private final String positiveCta;

    public FnbConfirmationDialogModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function0<Unit> function0, @NotNull String str4, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "peptasiaDismissIcon");
        Intrinsics.checkNotNullParameter(str2, Breadcrumb.MESSAGE_KEY);
        Intrinsics.checkNotNullParameter(str3, "positiveCta");
        Intrinsics.checkNotNullParameter(function0, "onPositiveAction");
        Intrinsics.checkNotNullParameter(str4, "negativeCta");
        Intrinsics.checkNotNullParameter(function1, "onNegativeAction");
        Intrinsics.checkNotNullParameter(function2, "onDismissAction");
        Intrinsics.checkNotNullParameter(str5, "accessibilityDismiss");
        this.peptasiaDismissIcon = str;
        this.message = str2;
        this.positiveCta = str3;
        this.onPositiveAction = function0;
        this.negativeCta = str4;
        this.onNegativeAction = function1;
        this.onDismissAction = function2;
        this.accessibilityDismiss = str5;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibilityDismiss() {
        return this.accessibilityDismiss;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNegativeCta() {
        return this.negativeCta;
    }

    @NotNull
    public final Function0<Unit> d() {
        return this.onNegativeAction;
    }

    @NotNull
    public final Function0<Unit> e() {
        return this.onPositiveAction;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FnbConfirmationDialogModel)) {
            return false;
        }
        FnbConfirmationDialogModel fnbConfirmationDialogModel = (FnbConfirmationDialogModel) other;
        return Intrinsics.areEqual(this.peptasiaDismissIcon, fnbConfirmationDialogModel.peptasiaDismissIcon) && Intrinsics.areEqual(this.message, fnbConfirmationDialogModel.message) && Intrinsics.areEqual(this.positiveCta, fnbConfirmationDialogModel.positiveCta) && Intrinsics.areEqual(this.onPositiveAction, fnbConfirmationDialogModel.onPositiveAction) && Intrinsics.areEqual(this.negativeCta, fnbConfirmationDialogModel.negativeCta) && Intrinsics.areEqual(this.onNegativeAction, fnbConfirmationDialogModel.onNegativeAction) && Intrinsics.areEqual(this.onDismissAction, fnbConfirmationDialogModel.onDismissAction) && Intrinsics.areEqual(this.accessibilityDismiss, fnbConfirmationDialogModel.accessibilityDismiss);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPeptasiaDismissIcon() {
        return this.peptasiaDismissIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPositiveCta() {
        return this.positiveCta;
    }

    public int hashCode() {
        return (((((((((((((this.peptasiaDismissIcon.hashCode() * 31) + this.message.hashCode()) * 31) + this.positiveCta.hashCode()) * 31) + this.onPositiveAction.hashCode()) * 31) + this.negativeCta.hashCode()) * 31) + this.onNegativeAction.hashCode()) * 31) + this.onDismissAction.hashCode()) * 31) + this.accessibilityDismiss.hashCode();
    }

    @NotNull
    public String toString() {
        return "FnbConfirmationDialogModel(peptasiaDismissIcon=" + this.peptasiaDismissIcon + ", message=" + this.message + ", positiveCta=" + this.positiveCta + ", onPositiveAction=" + this.onPositiveAction + ", negativeCta=" + this.negativeCta + ", onNegativeAction=" + this.onNegativeAction + ", onDismissAction=" + this.onDismissAction + ", accessibilityDismiss=" + this.accessibilityDismiss + ")";
    }
}
