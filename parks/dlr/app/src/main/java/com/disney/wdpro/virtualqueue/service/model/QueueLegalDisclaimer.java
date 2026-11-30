package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u00020\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/QueueLegalDisclaimer;", "Ljava/io/Serializable;", "showOnIntro", "", "showOnConfirmation", "showOnMyLines", "disclaimerText", "", "<init>", "(ZZZLjava/lang/String;)V", "getShowOnIntro", "()Z", "setShowOnIntro", "(Z)V", "getShowOnConfirmation", "setShowOnConfirmation", "getShowOnMyLines", "setShowOnMyLines", "getDisclaimerText", "()Ljava/lang/String;", "setDisclaimerText", "(Ljava/lang/String;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QueueLegalDisclaimer implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private String disclaimerText;
    private boolean showOnConfirmation;
    private boolean showOnIntro;
    private boolean showOnMyLines;

    public QueueLegalDisclaimer() {
        this(false, false, false, null, 15, null);
    }

    @NotNull
    public final String getDisclaimerText() {
        String str = this.disclaimerText;
        return str == null ? "" : str;
    }

    public final boolean getShowOnConfirmation() {
        return this.showOnConfirmation;
    }

    public final boolean getShowOnIntro() {
        return this.showOnIntro;
    }

    public final boolean getShowOnMyLines() {
        return this.showOnMyLines;
    }

    public final void setDisclaimerText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.disclaimerText = str;
    }

    public final void setShowOnConfirmation(boolean z) {
        this.showOnConfirmation = z;
    }

    public final void setShowOnIntro(boolean z) {
        this.showOnIntro = z;
    }

    public final void setShowOnMyLines(boolean z) {
        this.showOnMyLines = z;
    }

    public QueueLegalDisclaimer(boolean z, boolean z2, boolean z3, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "disclaimerText");
        this.showOnIntro = z;
        this.showOnConfirmation = z2;
        this.showOnMyLines = z3;
        this.disclaimerText = str;
    }

    public /* synthetic */ QueueLegalDisclaimer(boolean z, boolean z2, boolean z3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? "" : str);
    }
}
