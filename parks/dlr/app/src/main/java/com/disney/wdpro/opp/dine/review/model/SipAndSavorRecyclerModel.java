package com.disney.wdpro.opp.dine.review.model;

import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.adapter.SipAndSavorDA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerText", "contentText", "learnMoreText", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getHeaderText", "()Ljava/lang/String;", "getContentText", "getLearnMoreText", "getCtaText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SipAndSavorRecyclerModel extends b {
    public static final int $stable = b.$stable;

    @NotNull
    private final String contentText;

    @NotNull
    private final String ctaText;

    @NotNull
    private final String headerText;

    @NotNull
    private final String learnMoreText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SipAndSavorRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        super(false, 1, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(str, "headerText");
        Intrinsics.checkNotNullParameter(str2, "contentText");
        Intrinsics.checkNotNullParameter(str3, "learnMoreText");
        Intrinsics.checkNotNullParameter(str4, "ctaText");
        this.headerText = str;
        this.contentText = str2;
        this.learnMoreText = str3;
        this.ctaText = str4;
    }

    @NotNull
    public final String getContentText() {
        return this.contentText;
    }

    @NotNull
    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final String getLearnMoreText() {
        return this.learnMoreText;
    }

    public int getViewType() {
        return SipAndSavorDA.VIEW_TYPE;
    }
}
