package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ConfirmDialogModel;", OppStringUtils.EMPTY_STRING, "title", OppStringUtils.EMPTY_STRING, "message", "positiveActionText", "negativeActionText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getPositiveActionText", "getNegativeActionText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConfirmDialogModel {
    public static final int $stable = 0;

    @NotNull
    private final String message;

    @NotNull
    private final String negativeActionText;

    @NotNull
    private final String positiveActionText;

    @NotNull
    private final String title;

    public ConfirmDialogModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "positiveActionText");
        Intrinsics.checkNotNullParameter(str4, "negativeActionText");
        this.title = str;
        this.message = str2;
        this.positiveActionText = str3;
        this.negativeActionText = str4;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getNegativeActionText() {
        return this.negativeActionText;
    }

    @NotNull
    public final String getPositiveActionText() {
        return this.positiveActionText;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
