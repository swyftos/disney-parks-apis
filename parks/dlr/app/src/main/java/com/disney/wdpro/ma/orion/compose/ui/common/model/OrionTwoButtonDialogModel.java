package com.disney.wdpro.ma.orion.compose.ui.common.model;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "leftButton", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel$OrionDialogCtaWithListener;", "rightButton", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel$OrionDialogCtaWithListener;Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel$OrionDialogCtaWithListener;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getLeftButton", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel$OrionDialogCtaWithListener;", "getRightButton", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "OrionDialogCtaWithListener", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTwoButtonDialogModel {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility description;

    @NotNull
    private final OrionDialogCtaWithListener leftButton;

    @NotNull
    private final OrionDialogCtaWithListener rightButton;

    @NotNull
    private final TextWithAccessibility title;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel$OrionDialogCtaWithListener;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "listener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionDialogCtaWithListener {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> listener;

        @NotNull
        private final TextWithAccessibility text;

        public OrionDialogCtaWithListener(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(function0, "listener");
            this.text = textWithAccessibility;
            this.listener = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionDialogCtaWithListener copy$default(OrionDialogCtaWithListener orionDialogCtaWithListener, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionDialogCtaWithListener.text;
            }
            if ((i & 2) != 0) {
                function0 = orionDialogCtaWithListener.listener;
            }
            return orionDialogCtaWithListener.copy(textWithAccessibility, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.listener;
        }

        @NotNull
        public final OrionDialogCtaWithListener copy(@NotNull TextWithAccessibility text, @NotNull Function0<Unit> listener) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new OrionDialogCtaWithListener(text, listener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionDialogCtaWithListener)) {
                return false;
            }
            OrionDialogCtaWithListener orionDialogCtaWithListener = (OrionDialogCtaWithListener) other;
            return Intrinsics.areEqual(this.text, orionDialogCtaWithListener.text) && Intrinsics.areEqual(this.listener, orionDialogCtaWithListener.listener);
        }

        @NotNull
        public final Function0<Unit> getListener() {
            return this.listener;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.listener.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionDialogCtaWithListener(text=" + this.text + ", listener=" + this.listener + ")";
        }
    }

    public OrionTwoButtonDialogModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionDialogCtaWithListener orionDialogCtaWithListener, @NotNull OrionDialogCtaWithListener orionDialogCtaWithListener2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(orionDialogCtaWithListener, "leftButton");
        Intrinsics.checkNotNullParameter(orionDialogCtaWithListener2, "rightButton");
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.leftButton = orionDialogCtaWithListener;
        this.rightButton = orionDialogCtaWithListener2;
    }

    public static /* synthetic */ OrionTwoButtonDialogModel copy$default(OrionTwoButtonDialogModel orionTwoButtonDialogModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, OrionDialogCtaWithListener orionDialogCtaWithListener, OrionDialogCtaWithListener orionDialogCtaWithListener2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionTwoButtonDialogModel.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionTwoButtonDialogModel.description;
        }
        if ((i & 4) != 0) {
            orionDialogCtaWithListener = orionTwoButtonDialogModel.leftButton;
        }
        if ((i & 8) != 0) {
            orionDialogCtaWithListener2 = orionTwoButtonDialogModel.rightButton;
        }
        return orionTwoButtonDialogModel.copy(textWithAccessibility, textWithAccessibility2, orionDialogCtaWithListener, orionDialogCtaWithListener2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionDialogCtaWithListener getLeftButton() {
        return this.leftButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionDialogCtaWithListener getRightButton() {
        return this.rightButton;
    }

    @NotNull
    public final OrionTwoButtonDialogModel copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull OrionDialogCtaWithListener leftButton, @NotNull OrionDialogCtaWithListener rightButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(leftButton, "leftButton");
        Intrinsics.checkNotNullParameter(rightButton, "rightButton");
        return new OrionTwoButtonDialogModel(title, description, leftButton, rightButton);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTwoButtonDialogModel)) {
            return false;
        }
        OrionTwoButtonDialogModel orionTwoButtonDialogModel = (OrionTwoButtonDialogModel) other;
        return Intrinsics.areEqual(this.title, orionTwoButtonDialogModel.title) && Intrinsics.areEqual(this.description, orionTwoButtonDialogModel.description) && Intrinsics.areEqual(this.leftButton, orionTwoButtonDialogModel.leftButton) && Intrinsics.areEqual(this.rightButton, orionTwoButtonDialogModel.rightButton);
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final OrionDialogCtaWithListener getLeftButton() {
        return this.leftButton;
    }

    @NotNull
    public final OrionDialogCtaWithListener getRightButton() {
        return this.rightButton;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.leftButton.hashCode()) * 31) + this.rightButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTwoButtonDialogModel(title=" + this.title + ", description=" + this.description + ", leftButton=" + this.leftButton + ", rightButton=" + this.rightButton + ")";
    }
}
