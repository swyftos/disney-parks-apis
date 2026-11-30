package com.disney.wdpro.dinecheckin.partymix.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "", "<init>", "()V", "Enabled", "Disabled", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState$Disabled;", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState$Enabled;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class QuestionnaireButtonState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState$Disabled;", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Disabled extends QuestionnaireButtonState {
        public static final int $stable = 0;

        @NotNull
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disabled(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState$Enabled;", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Enabled extends QuestionnaireButtonState {
        public static final int $stable = 0;

        @NotNull
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Enabled(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }
    }

    public /* synthetic */ QuestionnaireButtonState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private QuestionnaireButtonState() {
    }
}
