package com.disney.wdpro.dinecheckin.contact;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "", "<init>", "()V", "Initialized", "NextButtonClicked", "EditButtonClicked", "UpdateSubtitle", "OnNameTextFieldFocused", "OnNameTextFieldLostFocus", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$EditButtonClicked;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$Initialized;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$NextButtonClicked;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldFocused;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldLostFocus;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$UpdateSubtitle;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ContactState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState$EditButtonClicked;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EditButtonClicked extends ContactState {
        public static final int $stable = 0;

        @NotNull
        public static final EditButtonClicked INSTANCE = new EditButtonClicked();

        private EditButtonClicked() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState$Initialized;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends ContactState {
        public static final int $stable = 0;

        @NotNull
        private final ContactModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull ContactModelWrapper contactModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(contactModelWrapper, "modelWrapper");
            this.modelWrapper = contactModelWrapper;
        }

        @NotNull
        public final ContactModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState$NextButtonClicked;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "subtitle", "", "<init>", "(Ljava/lang/String;)V", "getSubtitle", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NextButtonClicked extends ContactState {
        public static final int $stable = 0;

        @NotNull
        private final String subtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NextButtonClicked(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "subtitle");
            this.subtitle = str;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldFocused;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "nameType", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;)V", "getNameType", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OnNameTextFieldFocused extends ContactState {
        public static final int $stable = 0;

        @NotNull
        private final CheckInNameFloatLabelTextField.NameType nameType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnNameTextFieldFocused(@NotNull CheckInNameFloatLabelTextField.NameType nameType) {
            super(null);
            Intrinsics.checkNotNullParameter(nameType, "nameType");
            this.nameType = nameType;
        }

        @NotNull
        public final CheckInNameFloatLabelTextField.NameType getNameType() {
            return this.nameType;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldLostFocus;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "nameType", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;)V", "getNameType", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OnNameTextFieldLostFocus extends ContactState {
        public static final int $stable = 0;

        @NotNull
        private final CheckInNameFloatLabelTextField.NameType nameType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnNameTextFieldLostFocus(@NotNull CheckInNameFloatLabelTextField.NameType nameType) {
            super(null);
            Intrinsics.checkNotNullParameter(nameType, "nameType");
            this.nameType = nameType;
        }

        @NotNull
        public final CheckInNameFloatLabelTextField.NameType getNameType() {
            return this.nameType;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/ContactState$UpdateSubtitle;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "subtitle", "", "<init>", "(Ljava/lang/String;)V", "getSubtitle", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateSubtitle extends ContactState {
        public static final int $stable = 0;

        @NotNull
        private final String subtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSubtitle(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "subtitle");
            this.subtitle = str;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }
    }

    public /* synthetic */ ContactState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ContactState() {
    }
}
