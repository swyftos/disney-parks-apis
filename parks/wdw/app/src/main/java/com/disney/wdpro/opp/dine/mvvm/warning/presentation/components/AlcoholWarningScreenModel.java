package com.disney.wdpro.opp.dine.mvvm.warning.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/components/AlcoholWarningScreenModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "topText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "peptasiaIcon", "message", "cta", "onCtaClick", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTopText", "()Ljava/lang/String;", "getTitle", "getPeptasiaIcon", "getMessage", "getCta", "getOnCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AlcoholWarningScreenModel {
    public static final int $stable = 0;

    @NotNull
    private final String cta;

    @NotNull
    private final String message;

    @NotNull
    private final Function0<Unit> onCtaClick;

    @NotNull
    private final String peptasiaIcon;

    @NotNull
    private final String title;

    @NotNull
    private final String topText;

    public AlcoholWarningScreenModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "topText");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(str4, "message");
        Intrinsics.checkNotNullParameter(str5, "cta");
        Intrinsics.checkNotNullParameter(function0, "onCtaClick");
        this.topText = str;
        this.title = str2;
        this.peptasiaIcon = str3;
        this.message = str4;
        this.cta = str5;
        this.onCtaClick = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlcoholWarningScreenModel copy$default(AlcoholWarningScreenModel alcoholWarningScreenModel, String str, String str2, String str3, String str4, String str5, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = alcoholWarningScreenModel.topText;
        }
        if ((i & 2) != 0) {
            str2 = alcoholWarningScreenModel.title;
        }
        if ((i & 4) != 0) {
            str3 = alcoholWarningScreenModel.peptasiaIcon;
        }
        if ((i & 8) != 0) {
            str4 = alcoholWarningScreenModel.message;
        }
        if ((i & 16) != 0) {
            str5 = alcoholWarningScreenModel.cta;
        }
        if ((i & 32) != 0) {
            function0 = alcoholWarningScreenModel.onCtaClick;
        }
        String str6 = str5;
        Function0 function1 = function0;
        return alcoholWarningScreenModel.copy(str, str2, str3, str4, str6, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopText() {
        return this.topText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    public final Function0<Unit> component6() {
        return this.onCtaClick;
    }

    @NotNull
    public final AlcoholWarningScreenModel copy(@NotNull String topText, @NotNull String title, @NotNull String peptasiaIcon, @NotNull String message, @NotNull String cta, @NotNull Function0<Unit> onCtaClick) {
        Intrinsics.checkNotNullParameter(topText, "topText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(peptasiaIcon, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        return new AlcoholWarningScreenModel(topText, title, peptasiaIcon, message, cta, onCtaClick);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlcoholWarningScreenModel)) {
            return false;
        }
        AlcoholWarningScreenModel alcoholWarningScreenModel = (AlcoholWarningScreenModel) other;
        return Intrinsics.areEqual(this.topText, alcoholWarningScreenModel.topText) && Intrinsics.areEqual(this.title, alcoholWarningScreenModel.title) && Intrinsics.areEqual(this.peptasiaIcon, alcoholWarningScreenModel.peptasiaIcon) && Intrinsics.areEqual(this.message, alcoholWarningScreenModel.message) && Intrinsics.areEqual(this.cta, alcoholWarningScreenModel.cta) && Intrinsics.areEqual(this.onCtaClick, alcoholWarningScreenModel.onCtaClick);
    }

    @NotNull
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Function0<Unit> getOnCtaClick() {
        return this.onCtaClick;
    }

    @NotNull
    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTopText() {
        return this.topText;
    }

    public int hashCode() {
        return (((((((((this.topText.hashCode() * 31) + this.title.hashCode()) * 31) + this.peptasiaIcon.hashCode()) * 31) + this.message.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.onCtaClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "AlcoholWarningScreenModel(topText=" + this.topText + ", title=" + this.title + ", peptasiaIcon=" + this.peptasiaIcon + ", message=" + this.message + ", cta=" + this.cta + ", onCtaClick=" + this.onCtaClick + ")";
    }
}
