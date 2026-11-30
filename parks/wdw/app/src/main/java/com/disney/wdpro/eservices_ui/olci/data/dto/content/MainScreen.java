package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;", "", "title", "", "primaryButtonText", "loadingText", "alertModal", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlertModal;", ResortConfigurationModel.ERROR_KEY, "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreenError;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlertModal;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreenError;)V", "getTitle", "()Ljava/lang/String;", "getPrimaryButtonText", "getLoadingText", "getAlertModal", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlertModal;", "getError", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreenError;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MainScreen {
    public static final int $stable = 0;

    @Nullable
    private final AlertModal alertModal;

    @Nullable
    private final MainScreenError error;

    @Nullable
    private final String loadingText;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String title;

    public MainScreen(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable AlertModal alertModal, @Nullable MainScreenError mainScreenError) {
        this.title = str;
        this.primaryButtonText = str2;
        this.loadingText = str3;
        this.alertModal = alertModal;
        this.error = mainScreenError;
    }

    public static /* synthetic */ MainScreen copy$default(MainScreen mainScreen, String str, String str2, String str3, AlertModal alertModal, MainScreenError mainScreenError, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mainScreen.title;
        }
        if ((i & 2) != 0) {
            str2 = mainScreen.primaryButtonText;
        }
        if ((i & 4) != 0) {
            str3 = mainScreen.loadingText;
        }
        if ((i & 8) != 0) {
            alertModal = mainScreen.alertModal;
        }
        if ((i & 16) != 0) {
            mainScreenError = mainScreen.error;
        }
        MainScreenError mainScreenError2 = mainScreenError;
        String str4 = str3;
        return mainScreen.copy(str, str2, str4, alertModal, mainScreenError2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AlertModal getAlertModal() {
        return this.alertModal;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MainScreenError getError() {
        return this.error;
    }

    @NotNull
    public final MainScreen copy(@Nullable String title, @Nullable String primaryButtonText, @Nullable String loadingText, @Nullable AlertModal alertModal, @Nullable MainScreenError error) {
        return new MainScreen(title, primaryButtonText, loadingText, alertModal, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainScreen)) {
            return false;
        }
        MainScreen mainScreen = (MainScreen) other;
        return Intrinsics.areEqual(this.title, mainScreen.title) && Intrinsics.areEqual(this.primaryButtonText, mainScreen.primaryButtonText) && Intrinsics.areEqual(this.loadingText, mainScreen.loadingText) && Intrinsics.areEqual(this.alertModal, mainScreen.alertModal) && Intrinsics.areEqual(this.error, mainScreen.error);
    }

    @Nullable
    public final AlertModal getAlertModal() {
        return this.alertModal;
    }

    @Nullable
    public final MainScreenError getError() {
        return this.error;
    }

    @Nullable
    public final String getLoadingText() {
        return this.loadingText;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.primaryButtonText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loadingText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AlertModal alertModal = this.alertModal;
        int iHashCode4 = (iHashCode3 + (alertModal == null ? 0 : alertModal.hashCode())) * 31;
        MainScreenError mainScreenError = this.error;
        return iHashCode4 + (mainScreenError != null ? mainScreenError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MainScreen(title=" + this.title + ", primaryButtonText=" + this.primaryButtonText + ", loadingText=" + this.loadingText + ", alertModal=" + this.alertModal + ", error=" + this.error + ")";
    }
}
