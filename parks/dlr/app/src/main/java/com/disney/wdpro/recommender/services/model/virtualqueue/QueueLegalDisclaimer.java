package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueLegalDisclaimer;", "", "showOnIntro", "", "showOnConfirmation", "showOnMyLines", "disclaimerText", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getShowOnIntro", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowOnConfirmation", "getShowOnMyLines", "getDisclaimerText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueueLegalDisclaimer;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class QueueLegalDisclaimer {

    @Nullable
    private final String disclaimerText;

    @Nullable
    private final Boolean showOnConfirmation;

    @Nullable
    private final Boolean showOnIntro;

    @Nullable
    private final Boolean showOnMyLines;

    public QueueLegalDisclaimer() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ QueueLegalDisclaimer copy$default(QueueLegalDisclaimer queueLegalDisclaimer, Boolean bool, Boolean bool2, Boolean bool3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = queueLegalDisclaimer.showOnIntro;
        }
        if ((i & 2) != 0) {
            bool2 = queueLegalDisclaimer.showOnConfirmation;
        }
        if ((i & 4) != 0) {
            bool3 = queueLegalDisclaimer.showOnMyLines;
        }
        if ((i & 8) != 0) {
            str = queueLegalDisclaimer.disclaimerText;
        }
        return queueLegalDisclaimer.copy(bool, bool2, bool3, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getShowOnIntro() {
        return this.showOnIntro;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getShowOnConfirmation() {
        return this.showOnConfirmation;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getShowOnMyLines() {
        return this.showOnMyLines;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @NotNull
    public final QueueLegalDisclaimer copy(@Nullable Boolean showOnIntro, @Nullable Boolean showOnConfirmation, @Nullable Boolean showOnMyLines, @Nullable String disclaimerText) {
        return new QueueLegalDisclaimer(showOnIntro, showOnConfirmation, showOnMyLines, disclaimerText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueLegalDisclaimer)) {
            return false;
        }
        QueueLegalDisclaimer queueLegalDisclaimer = (QueueLegalDisclaimer) other;
        return Intrinsics.areEqual(this.showOnIntro, queueLegalDisclaimer.showOnIntro) && Intrinsics.areEqual(this.showOnConfirmation, queueLegalDisclaimer.showOnConfirmation) && Intrinsics.areEqual(this.showOnMyLines, queueLegalDisclaimer.showOnMyLines) && Intrinsics.areEqual(this.disclaimerText, queueLegalDisclaimer.disclaimerText);
    }

    @Nullable
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    public final Boolean getShowOnConfirmation() {
        return this.showOnConfirmation;
    }

    @Nullable
    public final Boolean getShowOnIntro() {
        return this.showOnIntro;
    }

    @Nullable
    public final Boolean getShowOnMyLines() {
        return this.showOnMyLines;
    }

    public int hashCode() {
        Boolean bool = this.showOnIntro;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.showOnConfirmation;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showOnMyLines;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.disclaimerText;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QueueLegalDisclaimer(showOnIntro=" + this.showOnIntro + ", showOnConfirmation=" + this.showOnConfirmation + ", showOnMyLines=" + this.showOnMyLines + ", disclaimerText=" + this.disclaimerText + ")";
    }

    public QueueLegalDisclaimer(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str) {
        this.showOnIntro = bool;
        this.showOnConfirmation = bool2;
        this.showOnMyLines = bool3;
        this.disclaimerText = str;
    }

    public /* synthetic */ QueueLegalDisclaimer(Boolean bool, Boolean bool2, Boolean bool3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : str);
    }
}
