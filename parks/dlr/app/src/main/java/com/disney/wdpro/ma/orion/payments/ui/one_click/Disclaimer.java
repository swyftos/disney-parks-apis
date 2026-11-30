package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;", MAAnalyticsSList.EMPTY, "noLinkText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "linkText", "onLinkTappedAction", "Lkotlin/Function0;", MAAnalyticsSList.EMPTY, "linkErrorFallback", MAAnalyticsSList.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getNoLinkText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLinkText", "getOnLinkTappedAction", "()Lkotlin/jvm/functions/Function0;", "getLinkErrorFallback", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Disclaimer {

    @NotNull
    private final String linkErrorFallback;

    @NotNull
    private final TextWithAccessibility linkText;

    @NotNull
    private final TextWithAccessibility noLinkText;

    @Nullable
    private final Function0<Unit> onLinkTappedAction;

    public Disclaimer(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable Function0<Unit> function0, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "noLinkText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "linkText");
        Intrinsics.checkNotNullParameter(str, "linkErrorFallback");
        this.noLinkText = textWithAccessibility;
        this.linkText = textWithAccessibility2;
        this.onLinkTappedAction = function0;
        this.linkErrorFallback = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Disclaimer copy$default(Disclaimer disclaimer, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Function0 function0, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = disclaimer.noLinkText;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = disclaimer.linkText;
        }
        if ((i & 4) != 0) {
            function0 = disclaimer.onLinkTappedAction;
        }
        if ((i & 8) != 0) {
            str = disclaimer.linkErrorFallback;
        }
        return disclaimer.copy(textWithAccessibility, textWithAccessibility2, function0, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getNoLinkText() {
        return this.noLinkText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLinkText() {
        return this.linkText;
    }

    @Nullable
    public final Function0<Unit> component3() {
        return this.onLinkTappedAction;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLinkErrorFallback() {
        return this.linkErrorFallback;
    }

    @NotNull
    public final Disclaimer copy(@NotNull TextWithAccessibility noLinkText, @NotNull TextWithAccessibility linkText, @Nullable Function0<Unit> onLinkTappedAction, @NotNull String linkErrorFallback) {
        Intrinsics.checkNotNullParameter(noLinkText, "noLinkText");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(linkErrorFallback, "linkErrorFallback");
        return new Disclaimer(noLinkText, linkText, onLinkTappedAction, linkErrorFallback);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Disclaimer)) {
            return false;
        }
        Disclaimer disclaimer = (Disclaimer) other;
        return Intrinsics.areEqual(this.noLinkText, disclaimer.noLinkText) && Intrinsics.areEqual(this.linkText, disclaimer.linkText) && Intrinsics.areEqual(this.onLinkTappedAction, disclaimer.onLinkTappedAction) && Intrinsics.areEqual(this.linkErrorFallback, disclaimer.linkErrorFallback);
    }

    @NotNull
    public final String getLinkErrorFallback() {
        return this.linkErrorFallback;
    }

    @NotNull
    public final TextWithAccessibility getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final TextWithAccessibility getNoLinkText() {
        return this.noLinkText;
    }

    @Nullable
    public final Function0<Unit> getOnLinkTappedAction() {
        return this.onLinkTappedAction;
    }

    public int hashCode() {
        int iHashCode = ((this.noLinkText.hashCode() * 31) + this.linkText.hashCode()) * 31;
        Function0<Unit> function0 = this.onLinkTappedAction;
        return ((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + this.linkErrorFallback.hashCode();
    }

    @NotNull
    public String toString() {
        return "Disclaimer(noLinkText=" + this.noLinkText + ", linkText=" + this.linkText + ", onLinkTappedAction=" + this.onLinkTappedAction + ", linkErrorFallback=" + this.linkErrorFallback + ")";
    }

    public /* synthetic */ Disclaimer(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Function0 function0, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, function0, (i & 8) != 0 ? "Something went wrong" : str);
    }
}
