package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "startOrderButtonText", "tutorialDisclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getStartOrderButtonText", "()Ljava/lang/String;", "getTutorialDisclaimer", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TutorialInterstitialRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;

    @NotNull
    private final String startOrderButtonText;

    @NotNull
    private final String tutorialDisclaimer;

    public TutorialInterstitialRecyclerModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "startOrderButtonText");
        Intrinsics.checkNotNullParameter(str2, "tutorialDisclaimer");
        this.startOrderButtonText = str;
        this.tutorialDisclaimer = str2;
    }

    @NotNull
    public final String getStartOrderButtonText() {
        return this.startOrderButtonText;
    }

    @NotNull
    public final String getTutorialDisclaimer() {
        return this.tutorialDisclaimer;
    }

    public int getViewType() {
        return OPPAdapterConstants.TUTORIAL_INTERSTITIAL_VIEW_TYPE;
    }
}
