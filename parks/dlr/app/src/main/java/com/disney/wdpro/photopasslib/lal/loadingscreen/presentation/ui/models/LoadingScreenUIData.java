package com.disney.wdpro.photopasslib.lal.loadingscreen.presentation.ui.models;

import com.disney.wdpro.photopass.services.dto.CBText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/loadingscreen/presentation/ui/models/LoadingScreenUIData;", "", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "errorMessage", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getErrorMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoadingScreenUIData {
    public static final int $stable = 8;

    @Nullable
    private final CBText errorMessage;

    @Nullable
    private final CBText title;

    public LoadingScreenUIData(@Nullable CBText cBText, @Nullable CBText cBText2) {
        this.title = cBText;
        this.errorMessage = cBText2;
    }

    public static /* synthetic */ LoadingScreenUIData copy$default(LoadingScreenUIData loadingScreenUIData, CBText cBText, CBText cBText2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = loadingScreenUIData.title;
        }
        if ((i & 2) != 0) {
            cBText2 = loadingScreenUIData.errorMessage;
        }
        return loadingScreenUIData.copy(cBText, cBText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final LoadingScreenUIData copy(@Nullable CBText title, @Nullable CBText errorMessage) {
        return new LoadingScreenUIData(title, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingScreenUIData)) {
            return false;
        }
        LoadingScreenUIData loadingScreenUIData = (LoadingScreenUIData) other;
        return Intrinsics.areEqual(this.title, loadingScreenUIData.title) && Intrinsics.areEqual(this.errorMessage, loadingScreenUIData.errorMessage);
    }

    @Nullable
    public final CBText getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.errorMessage;
        return iHashCode + (cBText2 != null ? cBText2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoadingScreenUIData(title=" + this.title + ", errorMessage=" + this.errorMessage + ")";
    }
}
