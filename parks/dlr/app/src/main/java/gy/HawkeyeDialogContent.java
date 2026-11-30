package gy;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gy.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lgy/a;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dialogTitle", "dialogMessage", "dialogCancelText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeDialogContent {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility dialogCancelText;

    @NotNull
    private final TextWithAccessibility dialogMessage;

    @NotNull
    private final TextWithAccessibility dialogTitle;

    public HawkeyeDialogContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "dialogTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "dialogMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "dialogCancelText");
        this.dialogTitle = textWithAccessibility;
        this.dialogMessage = textWithAccessibility2;
        this.dialogCancelText = textWithAccessibility3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getDialogCancelText() {
        return this.dialogCancelText;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getDialogMessage() {
        return this.dialogMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getDialogTitle() {
        return this.dialogTitle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDialogContent)) {
            return false;
        }
        HawkeyeDialogContent hawkeyeDialogContent = (HawkeyeDialogContent) other;
        return Intrinsics.areEqual(this.dialogTitle, hawkeyeDialogContent.dialogTitle) && Intrinsics.areEqual(this.dialogMessage, hawkeyeDialogContent.dialogMessage) && Intrinsics.areEqual(this.dialogCancelText, hawkeyeDialogContent.dialogCancelText);
    }

    public int hashCode() {
        return (((this.dialogTitle.hashCode() * 31) + this.dialogMessage.hashCode()) * 31) + this.dialogCancelText.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeDialogContent(dialogTitle=" + this.dialogTitle + ", dialogMessage=" + this.dialogMessage + ", dialogCancelText=" + this.dialogCancelText + ")";
    }
}
