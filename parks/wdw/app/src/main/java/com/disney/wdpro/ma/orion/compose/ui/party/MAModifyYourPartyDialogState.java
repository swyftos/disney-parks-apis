package com.disney.wdpro.ma.orion.compose.ui.party;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;", "", "DialogWithDismiss", "NoDialog", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState$DialogWithDismiss;", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState$NoDialog;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAModifyYourPartyDialogState {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState$DialogWithDismiss;", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "btnText", "onBtnClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessage", "getBtnText", "getOnBtnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DialogWithDismiss implements MAModifyYourPartyDialogState {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility btnText;

        @NotNull
        private final TextWithAccessibility message;

        @NotNull
        private final Function0<Unit> onBtnClick;

        @NotNull
        private final TextWithAccessibility title;

        public DialogWithDismiss(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "message");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "btnText");
            Intrinsics.checkNotNullParameter(function0, "onBtnClick");
            this.title = textWithAccessibility;
            this.message = textWithAccessibility2;
            this.btnText = textWithAccessibility3;
            this.onBtnClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DialogWithDismiss copy$default(DialogWithDismiss dialogWithDismiss, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = dialogWithDismiss.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = dialogWithDismiss.message;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = dialogWithDismiss.btnText;
            }
            if ((i & 8) != 0) {
                function0 = dialogWithDismiss.onBtnClick;
            }
            return dialogWithDismiss.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, function0);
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
        public final Function0<Unit> component4() {
            return this.onBtnClick;
        }

        @NotNull
        public final DialogWithDismiss copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility message, @NotNull TextWithAccessibility btnText, @NotNull Function0<Unit> onBtnClick) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(btnText, "btnText");
            Intrinsics.checkNotNullParameter(onBtnClick, "onBtnClick");
            return new DialogWithDismiss(title, message, btnText, onBtnClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogWithDismiss)) {
                return false;
            }
            DialogWithDismiss dialogWithDismiss = (DialogWithDismiss) other;
            return Intrinsics.areEqual(this.title, dialogWithDismiss.title) && Intrinsics.areEqual(this.message, dialogWithDismiss.message) && Intrinsics.areEqual(this.btnText, dialogWithDismiss.btnText) && Intrinsics.areEqual(this.onBtnClick, dialogWithDismiss.onBtnClick);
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
        public final Function0<Unit> getOnBtnClick() {
            return this.onBtnClick;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.btnText.hashCode()) * 31) + this.onBtnClick.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogWithDismiss(title=" + this.title + ", message=" + this.message + ", btnText=" + this.btnText + ", onBtnClick=" + this.onBtnClick + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState$NoDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoDialog implements MAModifyYourPartyDialogState {
        public static final int $stable = 0;

        @NotNull
        public static final NoDialog INSTANCE = new NoDialog();

        private NoDialog() {
        }
    }
}
