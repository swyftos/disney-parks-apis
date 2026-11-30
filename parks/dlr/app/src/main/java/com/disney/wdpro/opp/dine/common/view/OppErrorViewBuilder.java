package com.disney.wdpro.opp.dine.common.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder;", "", "icon", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$AlertIcon;", "header", "", "message", "retryButtonText", "retryButtonAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$AlertIcon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getIcon", "()Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$AlertIcon;", "getHeader", "()Ljava/lang/String;", "getMessage", "getRetryButtonText", "getRetryButtonAction", "()Lkotlin/jvm/functions/Function0;", "Builder", "AlertIcon", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppErrorViewBuilder {
    public static final int $stable = 0;

    @Nullable
    private final String header;

    @NotNull
    private final AlertIcon icon;

    @Nullable
    private final String message;

    @NotNull
    private final Function0<Unit> retryButtonAction;

    @Nullable
    private final String retryButtonText;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$AlertIcon;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "WARNING", "DINNING", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AlertIcon {
        UNKNOWN,
        WARNING,
        DINNING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AlertIcon> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u0014\u0010\n\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$Builder;", "", "<init>", "()V", "icon", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$AlertIcon;", "header", "", "message", "retryButtonText", "retryButtonAction", "Lkotlin/Function0;", "", "noAction", "action", "build", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOppErrorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OppErrorView.kt\ncom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String header;

        @Nullable
        private String message;

        @Nullable
        private String retryButtonText;

        @NotNull
        private AlertIcon icon = AlertIcon.UNKNOWN;

        @NotNull
        private Function0<Unit> retryButtonAction = noAction();

        private final Function0<Unit> noAction() {
            return new Function0() { // from class: u20.b
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }

        @NotNull
        public final OppErrorViewBuilder build() {
            return new OppErrorViewBuilder(this.icon, this.header, this.message, this.retryButtonText, this.retryButtonAction, null);
        }

        @NotNull
        public final Builder header(@NotNull String header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
            return this;
        }

        @NotNull
        public final Builder icon(@NotNull AlertIcon icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            return this;
        }

        @NotNull
        public final Builder message(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            return this;
        }

        @NotNull
        public final Builder retryButtonAction(@NotNull Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.retryButtonAction = action;
            return this;
        }

        @NotNull
        public final Builder retryButtonText(@NotNull String retryButtonText) {
            Intrinsics.checkNotNullParameter(retryButtonText, "retryButtonText");
            this.retryButtonText = retryButtonText;
            return this;
        }
    }

    public /* synthetic */ OppErrorViewBuilder(AlertIcon alertIcon, String str, String str2, String str3, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(alertIcon, str, str2, str3, function0);
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final AlertIcon getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Function0<Unit> getRetryButtonAction() {
        return this.retryButtonAction;
    }

    @Nullable
    public final String getRetryButtonText() {
        return this.retryButtonText;
    }

    private OppErrorViewBuilder(AlertIcon alertIcon, String str, String str2, String str3, Function0<Unit> function0) {
        this.icon = alertIcon;
        this.header = str;
        this.message = str2;
        this.retryButtonText = str3;
        this.retryButtonAction = function0;
    }
}
