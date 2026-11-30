package com.disney.wdpro.opp.dine.mvvm.warning.domain.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/domain/model/AlcoholWarningCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "topText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "peptasiaIcon", "message", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopText", "()Ljava/lang/String;", "getTitle", "getPeptasiaIcon", "getMessage", "getCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AlcoholWarningCopy {
    public static final int $stable = 0;

    @NotNull
    private final String cta;

    @NotNull
    private final String message;

    @NotNull
    private final String peptasiaIcon;

    @NotNull
    private final String title;

    @NotNull
    private final String topText;

    public AlcoholWarningCopy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "topText");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(str4, "message");
        Intrinsics.checkNotNullParameter(str5, "cta");
        this.topText = str;
        this.title = str2;
        this.peptasiaIcon = str3;
        this.message = str4;
        this.cta = str5;
    }

    public static /* synthetic */ AlcoholWarningCopy copy$default(AlcoholWarningCopy alcoholWarningCopy, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = alcoholWarningCopy.topText;
        }
        if ((i & 2) != 0) {
            str2 = alcoholWarningCopy.title;
        }
        if ((i & 4) != 0) {
            str3 = alcoholWarningCopy.peptasiaIcon;
        }
        if ((i & 8) != 0) {
            str4 = alcoholWarningCopy.message;
        }
        if ((i & 16) != 0) {
            str5 = alcoholWarningCopy.cta;
        }
        String str6 = str5;
        String str7 = str3;
        return alcoholWarningCopy.copy(str, str2, str7, str4, str6);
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
    public final AlcoholWarningCopy copy(@NotNull String topText, @NotNull String title, @NotNull String peptasiaIcon, @NotNull String message, @NotNull String cta) {
        Intrinsics.checkNotNullParameter(topText, "topText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(peptasiaIcon, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new AlcoholWarningCopy(topText, title, peptasiaIcon, message, cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlcoholWarningCopy)) {
            return false;
        }
        AlcoholWarningCopy alcoholWarningCopy = (AlcoholWarningCopy) other;
        return Intrinsics.areEqual(this.topText, alcoholWarningCopy.topText) && Intrinsics.areEqual(this.title, alcoholWarningCopy.title) && Intrinsics.areEqual(this.peptasiaIcon, alcoholWarningCopy.peptasiaIcon) && Intrinsics.areEqual(this.message, alcoholWarningCopy.message) && Intrinsics.areEqual(this.cta, alcoholWarningCopy.cta);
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
        return (((((((this.topText.hashCode() * 31) + this.title.hashCode()) * 31) + this.peptasiaIcon.hashCode()) * 31) + this.message.hashCode()) * 31) + this.cta.hashCode();
    }

    @NotNull
    public String toString() {
        return "AlcoholWarningCopy(topText=" + this.topText + ", title=" + this.title + ", peptasiaIcon=" + this.peptasiaIcon + ", message=" + this.message + ", cta=" + this.cta + ")";
    }
}
