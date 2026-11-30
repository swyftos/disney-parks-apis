package com.disney.wdpro.recommender.cms.database.dto.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b-\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\t¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturesData;", "", "<init>", "()V", "peekViewHeaderTitle", "", "getPeekViewHeaderTitle", "()Ljava/lang/String;", "setPeekViewHeaderTitle", "(Ljava/lang/String;)V", "peekViewItemAudioDeepLink", "getPeekViewItemAudioDeepLink", "setPeekViewItemAudioDeepLink", "peekViewItemAudioIcon", "getPeekViewItemAudioIcon", "setPeekViewItemAudioIcon", "peekViewItemAudioTitle", "getPeekViewItemAudioTitle", "setPeekViewItemAudioTitle", "peekViewItemPhotoDeepLink", "getPeekViewItemPhotoDeepLink", "setPeekViewItemPhotoDeepLink", "peekViewItemPhotoIcon", "getPeekViewItemPhotoIcon", "setPeekViewItemPhotoIcon", "peekViewItemPhotoLensesDeepLink", "getPeekViewItemPhotoLensesDeepLink", "setPeekViewItemPhotoLensesDeepLink", "peekViewItemPhotoLensesIcon", "getPeekViewItemPhotoLensesIcon", "setPeekViewItemPhotoLensesIcon", "peekViewItemPhotoLensesMinAppVersion", "getPeekViewItemPhotoLensesMinAppVersion", "setPeekViewItemPhotoLensesMinAppVersion", "peekViewItemPhotoLensesTitle", "getPeekViewItemPhotoLensesTitle", "setPeekViewItemPhotoLensesTitle", "peekViewItemPhotoTitle", "getPeekViewItemPhotoTitle", "setPeekViewItemPhotoTitle", "unavailableDialogTitle", "getUnavailableDialogTitle", "setUnavailableDialogTitle", "unavailableDialogMessage", "getUnavailableDialogMessage", "setUnavailableDialogMessage", "unavailableDialogCta", "getUnavailableDialogCta", "setUnavailableDialogCta", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusFeaturesData {

    @NotNull
    public static final String KEY = "geniePlusFeaturesScreen";

    @NotNull
    private String peekViewHeaderTitle = "";

    @NotNull
    private String peekViewItemAudioDeepLink = "";

    @NotNull
    private String peekViewItemAudioIcon = "";

    @NotNull
    private String peekViewItemAudioTitle = "";

    @NotNull
    private String peekViewItemPhotoDeepLink = "";

    @NotNull
    private String peekViewItemPhotoIcon = "";

    @NotNull
    private String peekViewItemPhotoLensesDeepLink = "";

    @NotNull
    private String peekViewItemPhotoLensesIcon = "";

    @NotNull
    private String peekViewItemPhotoLensesMinAppVersion = "";

    @NotNull
    private String peekViewItemPhotoLensesTitle = "";

    @NotNull
    private String peekViewItemPhotoTitle = "";

    @NotNull
    private String unavailableDialogTitle = "";

    @NotNull
    private String unavailableDialogMessage = "";

    @NotNull
    private String unavailableDialogCta = "";

    @NotNull
    public final String getPeekViewHeaderTitle() {
        return this.peekViewHeaderTitle;
    }

    @NotNull
    public final String getPeekViewItemAudioDeepLink() {
        return this.peekViewItemAudioDeepLink;
    }

    @NotNull
    public final String getPeekViewItemAudioIcon() {
        return this.peekViewItemAudioIcon;
    }

    @NotNull
    public final String getPeekViewItemAudioTitle() {
        return this.peekViewItemAudioTitle;
    }

    @NotNull
    public final String getPeekViewItemPhotoDeepLink() {
        return this.peekViewItemPhotoDeepLink;
    }

    @NotNull
    public final String getPeekViewItemPhotoIcon() {
        return this.peekViewItemPhotoIcon;
    }

    @NotNull
    public final String getPeekViewItemPhotoLensesDeepLink() {
        return this.peekViewItemPhotoLensesDeepLink;
    }

    @NotNull
    public final String getPeekViewItemPhotoLensesIcon() {
        return this.peekViewItemPhotoLensesIcon;
    }

    @NotNull
    public final String getPeekViewItemPhotoLensesMinAppVersion() {
        return this.peekViewItemPhotoLensesMinAppVersion;
    }

    @NotNull
    public final String getPeekViewItemPhotoLensesTitle() {
        return this.peekViewItemPhotoLensesTitle;
    }

    @NotNull
    public final String getPeekViewItemPhotoTitle() {
        return this.peekViewItemPhotoTitle;
    }

    @NotNull
    public final String getUnavailableDialogCta() {
        return this.unavailableDialogCta;
    }

    @NotNull
    public final String getUnavailableDialogMessage() {
        return this.unavailableDialogMessage;
    }

    @NotNull
    public final String getUnavailableDialogTitle() {
        return this.unavailableDialogTitle;
    }

    public final void setPeekViewHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewHeaderTitle = str;
    }

    public final void setPeekViewItemAudioDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemAudioDeepLink = str;
    }

    public final void setPeekViewItemAudioIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemAudioIcon = str;
    }

    public final void setPeekViewItemAudioTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemAudioTitle = str;
    }

    public final void setPeekViewItemPhotoDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoDeepLink = str;
    }

    public final void setPeekViewItemPhotoIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoIcon = str;
    }

    public final void setPeekViewItemPhotoLensesDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoLensesDeepLink = str;
    }

    public final void setPeekViewItemPhotoLensesIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoLensesIcon = str;
    }

    public final void setPeekViewItemPhotoLensesMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoLensesMinAppVersion = str;
    }

    public final void setPeekViewItemPhotoLensesTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoLensesTitle = str;
    }

    public final void setPeekViewItemPhotoTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewItemPhotoTitle = str;
    }

    public final void setUnavailableDialogCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDialogCta = str;
    }

    public final void setUnavailableDialogMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDialogMessage = str;
    }

    public final void setUnavailableDialogTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDialogTitle = str;
    }
}
