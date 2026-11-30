package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/OpenGatingRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "reserveDiningButtonText", "gatingTitle", "gatingSubtitleOneText", "gatingSubtitleOneLabel", "gatingSubtitleTwoText", "gatingSubtitleTwoLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getReserveDiningButtonText", "()Ljava/lang/String;", "getGatingTitle", "getGatingSubtitleOneText", "getGatingSubtitleOneLabel", "getGatingSubtitleTwoText", "getGatingSubtitleTwoLabel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenGatingRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;

    @NotNull
    private final String gatingSubtitleOneLabel;

    @NotNull
    private final String gatingSubtitleOneText;

    @NotNull
    private final String gatingSubtitleTwoLabel;

    @NotNull
    private final String gatingSubtitleTwoText;

    @NotNull
    private final String gatingTitle;

    @NotNull
    private final String reserveDiningButtonText;

    public OpenGatingRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "reserveDiningButtonText");
        Intrinsics.checkNotNullParameter(str2, "gatingTitle");
        Intrinsics.checkNotNullParameter(str3, "gatingSubtitleOneText");
        Intrinsics.checkNotNullParameter(str4, "gatingSubtitleOneLabel");
        Intrinsics.checkNotNullParameter(str5, "gatingSubtitleTwoText");
        Intrinsics.checkNotNullParameter(str6, "gatingSubtitleTwoLabel");
        this.reserveDiningButtonText = str;
        this.gatingTitle = str2;
        this.gatingSubtitleOneText = str3;
        this.gatingSubtitleOneLabel = str4;
        this.gatingSubtitleTwoText = str5;
        this.gatingSubtitleTwoLabel = str6;
    }

    @NotNull
    public final String getGatingSubtitleOneLabel() {
        return this.gatingSubtitleOneLabel;
    }

    @NotNull
    public final String getGatingSubtitleOneText() {
        return this.gatingSubtitleOneText;
    }

    @NotNull
    public final String getGatingSubtitleTwoLabel() {
        return this.gatingSubtitleTwoLabel;
    }

    @NotNull
    public final String getGatingSubtitleTwoText() {
        return this.gatingSubtitleTwoText;
    }

    @NotNull
    public final String getGatingTitle() {
        return this.gatingTitle;
    }

    @NotNull
    public final String getReserveDiningButtonText() {
        return this.reserveDiningButtonText;
    }

    public int getViewType() {
        return 6100;
    }
}
