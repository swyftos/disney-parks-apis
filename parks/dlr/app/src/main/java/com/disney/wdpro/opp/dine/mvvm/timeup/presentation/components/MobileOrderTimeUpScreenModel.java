package com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bodyMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBodyMessage", "()Ljava/lang/String;", "getPrimaryButtonText", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderTimeUpScreenModel {
    public static final int $stable = 0;

    @NotNull
    private final String bodyMessage;

    @NotNull
    private final String primaryButtonText;

    public MobileOrderTimeUpScreenModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "bodyMessage");
        Intrinsics.checkNotNullParameter(str2, "primaryButtonText");
        this.bodyMessage = str;
        this.primaryButtonText = str2;
    }

    public static /* synthetic */ MobileOrderTimeUpScreenModel copy$default(MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderTimeUpScreenModel.bodyMessage;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderTimeUpScreenModel.primaryButtonText;
        }
        return mobileOrderTimeUpScreenModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBodyMessage() {
        return this.bodyMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    public final MobileOrderTimeUpScreenModel copy(@NotNull String bodyMessage, @NotNull String primaryButtonText) {
        Intrinsics.checkNotNullParameter(bodyMessage, "bodyMessage");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new MobileOrderTimeUpScreenModel(bodyMessage, primaryButtonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderTimeUpScreenModel)) {
            return false;
        }
        MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel = (MobileOrderTimeUpScreenModel) other;
        return Intrinsics.areEqual(this.bodyMessage, mobileOrderTimeUpScreenModel.bodyMessage) && Intrinsics.areEqual(this.primaryButtonText, mobileOrderTimeUpScreenModel.primaryButtonText);
    }

    @NotNull
    public final String getBodyMessage() {
        return this.bodyMessage;
    }

    @NotNull
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public int hashCode() {
        return (this.bodyMessage.hashCode() * 31) + this.primaryButtonText.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderTimeUpScreenModel(bodyMessage=" + this.bodyMessage + ", primaryButtonText=" + this.primaryButtonText + ")";
    }
}
