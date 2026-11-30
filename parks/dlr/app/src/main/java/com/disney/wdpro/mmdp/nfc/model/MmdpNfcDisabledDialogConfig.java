package com.disney.wdpro.mmdp.nfc.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "", "title", "", "message", "settingsCta", "closeCta", "nfcDisabledDialogActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/nfc/model/NfcDisabledDialogAction;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getSettingsCta", "getCloseCta", "getNfcDisabledDialogActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpNfcDisabledDialogConfig {

    @NotNull
    private final String closeCta;

    @NotNull
    private final String message;

    @NotNull
    private final Function1<NfcDisabledDialogAction, Unit> nfcDisabledDialogActionListener;

    @NotNull
    private final String settingsCta;

    @NotNull
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public MmdpNfcDisabledDialogConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Function1<? super NfcDisabledDialogAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "settingsCta");
        Intrinsics.checkNotNullParameter(str4, "closeCta");
        Intrinsics.checkNotNullParameter(function1, "nfcDisabledDialogActionListener");
        this.title = str;
        this.message = str2;
        this.settingsCta = str3;
        this.closeCta = str4;
        this.nfcDisabledDialogActionListener = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpNfcDisabledDialogConfig copy$default(MmdpNfcDisabledDialogConfig mmdpNfcDisabledDialogConfig, String str, String str2, String str3, String str4, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpNfcDisabledDialogConfig.title;
        }
        if ((i & 2) != 0) {
            str2 = mmdpNfcDisabledDialogConfig.message;
        }
        if ((i & 4) != 0) {
            str3 = mmdpNfcDisabledDialogConfig.settingsCta;
        }
        if ((i & 8) != 0) {
            str4 = mmdpNfcDisabledDialogConfig.closeCta;
        }
        if ((i & 16) != 0) {
            function1 = mmdpNfcDisabledDialogConfig.nfcDisabledDialogActionListener;
        }
        Function1 function2 = function1;
        String str5 = str3;
        return mmdpNfcDisabledDialogConfig.copy(str, str2, str5, str4, function2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSettingsCta() {
        return this.settingsCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final Function1<NfcDisabledDialogAction, Unit> component5() {
        return this.nfcDisabledDialogActionListener;
    }

    @NotNull
    public final MmdpNfcDisabledDialogConfig copy(@NotNull String title, @NotNull String message, @NotNull String settingsCta, @NotNull String closeCta, @NotNull Function1<? super NfcDisabledDialogAction, Unit> nfcDisabledDialogActionListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(settingsCta, "settingsCta");
        Intrinsics.checkNotNullParameter(closeCta, "closeCta");
        Intrinsics.checkNotNullParameter(nfcDisabledDialogActionListener, "nfcDisabledDialogActionListener");
        return new MmdpNfcDisabledDialogConfig(title, message, settingsCta, closeCta, nfcDisabledDialogActionListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpNfcDisabledDialogConfig)) {
            return false;
        }
        MmdpNfcDisabledDialogConfig mmdpNfcDisabledDialogConfig = (MmdpNfcDisabledDialogConfig) other;
        return Intrinsics.areEqual(this.title, mmdpNfcDisabledDialogConfig.title) && Intrinsics.areEqual(this.message, mmdpNfcDisabledDialogConfig.message) && Intrinsics.areEqual(this.settingsCta, mmdpNfcDisabledDialogConfig.settingsCta) && Intrinsics.areEqual(this.closeCta, mmdpNfcDisabledDialogConfig.closeCta) && Intrinsics.areEqual(this.nfcDisabledDialogActionListener, mmdpNfcDisabledDialogConfig.nfcDisabledDialogActionListener);
    }

    @NotNull
    public final String getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Function1<NfcDisabledDialogAction, Unit> getNfcDisabledDialogActionListener() {
        return this.nfcDisabledDialogActionListener;
    }

    @NotNull
    public final String getSettingsCta() {
        return this.settingsCta;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.settingsCta.hashCode()) * 31) + this.closeCta.hashCode()) * 31) + this.nfcDisabledDialogActionListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpNfcDisabledDialogConfig(title=" + this.title + ", message=" + this.message + ", settingsCta=" + this.settingsCta + ", closeCta=" + this.closeCta + ", nfcDisabledDialogActionListener=" + this.nfcDisabledDialogActionListener + ")";
    }
}
