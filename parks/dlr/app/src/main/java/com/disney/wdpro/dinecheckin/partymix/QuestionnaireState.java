package com.disney.wdpro.dinecheckin.partymix;

import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "", "<init>", "()V", "Initialized", "Transition", "UpdateSubtitle", "UpdateSectionButton", "ShowMultiSelectionFooter", "HideMultiSelectionFooter", "UpdateStepperValues", "ShowParentSectionWarning", "HideParentSectionWarning", "LaunchBrowser", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$HideMultiSelectionFooter;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$HideParentSectionWarning;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$Initialized;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$LaunchBrowser;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$ShowMultiSelectionFooter;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$ShowParentSectionWarning;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$Transition;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$UpdateSectionButton;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$UpdateStepperValues;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$UpdateSubtitle;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class QuestionnaireState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$HideMultiSelectionFooter;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "<init>", "(Ljava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideMultiSelectionFooter extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HideMultiSelectionFooter(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            this.sectionId = str;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$HideParentSectionWarning;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "<init>", "(Ljava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideParentSectionWarning extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HideParentSectionWarning(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            this.sectionId = str;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$Initialized;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends QuestionnaireState {
        public static final int $stable = 8;

        @NotNull
        private final QuestionnaireModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull QuestionnaireModelWrapper questionnaireModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(questionnaireModelWrapper, "modelWrapper");
            this.modelWrapper = questionnaireModelWrapper;
        }

        @NotNull
        public final QuestionnaireModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$LaunchBrowser;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LaunchBrowser extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchBrowser(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$ShowMultiSelectionFooter;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "<init>", "(Ljava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowMultiSelectionFooter extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowMultiSelectionFooter(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            this.sectionId = str;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$ShowParentSectionWarning;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "<init>", "(Ljava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowParentSectionWarning extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowParentSectionWarning(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            this.sectionId = str;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$Transition;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "fromId", "", "toId", "isEdit", "", "revertHeaderToInactive", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getFromId", "()Ljava/lang/String;", "getToId", "()Z", "getRevertHeaderToInactive", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Transition extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String fromId;
        private final boolean isEdit;
        private final boolean revertHeaderToInactive;

        @NotNull
        private final String toId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Transition(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "fromId");
            Intrinsics.checkNotNullParameter(str2, "toId");
            this.fromId = str;
            this.toId = str2;
            this.isEdit = z;
            this.revertHeaderToInactive = z2;
        }

        @NotNull
        public final String getFromId() {
            return this.fromId;
        }

        public final boolean getRevertHeaderToInactive() {
            return this.revertHeaderToInactive;
        }

        @NotNull
        public final String getToId() {
            return this.toId;
        }

        /* JADX INFO: renamed from: isEdit, reason: from getter */
        public final boolean getIsEdit() {
            return this.isEdit;
        }

        public /* synthetic */ Transition(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, (i & 8) != 0 ? false : z2);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$UpdateSectionButton;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "buttonState", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;)V", "getSectionId", "()Ljava/lang/String;", "getButtonState", "()Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateSectionButton extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final QuestionnaireButtonState buttonState;

        @NotNull
        private final String sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSectionButton(@NotNull String str, @NotNull QuestionnaireButtonState questionnaireButtonState) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            Intrinsics.checkNotNullParameter(questionnaireButtonState, "buttonState");
            this.sectionId = str;
            this.buttonState = questionnaireButtonState;
        }

        @NotNull
        public final QuestionnaireButtonState getButtonState() {
            return this.buttonState;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$UpdateStepperValues;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "<init>", "(Ljava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateStepperValues extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateStepperValues(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            this.sectionId = str;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState$UpdateSubtitle;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "sectionId", "", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "getSubtitle", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateSubtitle extends QuestionnaireState {
        public static final int $stable = 0;

        @NotNull
        private final String sectionId;

        @NotNull
        private final String subtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSubtitle(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "sectionId");
            Intrinsics.checkNotNullParameter(str2, "subtitle");
            this.sectionId = str;
            this.subtitle = str2;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }
    }

    public /* synthetic */ QuestionnaireState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private QuestionnaireState() {
    }
}
