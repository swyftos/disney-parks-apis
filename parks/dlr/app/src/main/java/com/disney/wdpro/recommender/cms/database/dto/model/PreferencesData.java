package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b*\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\t¨\u0006/"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "", "<init>", "()V", "continueCta", "", "getContinueCta", "()Ljava/lang/String;", "setContinueCta", "(Ljava/lang/String;)V", "continueRopeDropCta", "getContinueRopeDropCta", "setContinueRopeDropCta", "heightDescription", "getHeightDescription", "setHeightDescription", "heightTitle", "getHeightTitle", "setHeightTitle", "pageDescription", "getPageDescription", "setPageDescription", "pageTitle", "getPageTitle", "setPageTitle", "saveLoaderText", "getSaveLoaderText", "setSaveLoaderText", "screenTitle", "getScreenTitle", "setScreenTitle", "accessibilityDescription", "getAccessibilityDescription", "setAccessibilityDescription", "accessibilityTitle", "getAccessibilityTitle", "setAccessibilityTitle", "validatePreferencesErrorMessage", "getValidatePreferencesErrorMessage", "setValidatePreferencesErrorMessage", "validatePreferencesErrorTitle", "getValidatePreferencesErrorTitle", "setValidatePreferencesErrorTitle", "validatePreferencesErrorTryAgain", "getValidatePreferencesErrorTryAgain", "setValidatePreferencesErrorTryAgain", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class PreferencesData {

    @NotNull
    public static final String KEY = "PreferencesScreen";

    @NotNull
    private String continueCta = "";

    @NotNull
    private String continueRopeDropCta = "";

    @NotNull
    private String heightDescription = "";

    @NotNull
    private String heightTitle = "";

    @NotNull
    private String pageDescription = "";

    @NotNull
    private String pageTitle = "";

    @NotNull
    private String saveLoaderText = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String accessibilityDescription = "";

    @NotNull
    private String accessibilityTitle = "";

    @NotNull
    private String validatePreferencesErrorMessage = "";

    @NotNull
    private String validatePreferencesErrorTitle = "";

    @NotNull
    private String validatePreferencesErrorTryAgain = "";

    @NotNull
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    @NotNull
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final String getContinueRopeDropCta() {
        return this.continueRopeDropCta;
    }

    @NotNull
    public final String getHeightDescription() {
        return this.heightDescription;
    }

    @NotNull
    public final String getHeightTitle() {
        return this.heightTitle;
    }

    @NotNull
    public final String getPageDescription() {
        return this.pageDescription;
    }

    @NotNull
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final String getSaveLoaderText() {
        return this.saveLoaderText;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getValidatePreferencesErrorMessage() {
        return this.validatePreferencesErrorMessage;
    }

    @NotNull
    public final String getValidatePreferencesErrorTitle() {
        return this.validatePreferencesErrorTitle;
    }

    @NotNull
    public final String getValidatePreferencesErrorTryAgain() {
        return this.validatePreferencesErrorTryAgain;
    }

    public final void setAccessibilityDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityDescription = str;
    }

    public final void setAccessibilityTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTitle = str;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setContinueRopeDropCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueRopeDropCta = str;
    }

    public final void setHeightDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.heightDescription = str;
    }

    public final void setHeightTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.heightTitle = str;
    }

    public final void setPageDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageDescription = str;
    }

    public final void setPageTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageTitle = str;
    }

    public final void setSaveLoaderText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveLoaderText = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setValidatePreferencesErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePreferencesErrorMessage = str;
    }

    public final void setValidatePreferencesErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePreferencesErrorTitle = str;
    }

    public final void setValidatePreferencesErrorTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePreferencesErrorTryAgain = str;
    }
}
