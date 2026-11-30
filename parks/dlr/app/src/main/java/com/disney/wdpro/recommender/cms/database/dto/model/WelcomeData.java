package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b$\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001pB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\u001a\u00101\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R\u001a\u00104\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010%\"\u0004\b6\u0010'R\u001a\u00107\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010%\"\u0004\b9\u0010'R\u001a\u0010:\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010%\"\u0004\b<\u0010'R\u001a\u0010=\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'R\u001a\u0010@\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010%\"\u0004\bB\u0010'R\u001a\u0010C\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010%\"\u0004\bE\u0010'R\u001a\u0010F\u001a\u00020GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001a\u0010[\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001a\u0010^\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001a\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001a\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\t¨\u0006q"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "", "<init>", "()V", "bullet1Icon", "", "getBullet1Icon", "()Ljava/lang/String;", "setBullet1Icon", "(Ljava/lang/String;)V", "bullet2Icon", "getBullet2Icon", "setBullet2Icon", "bullet3Icon", "getBullet3Icon", "setBullet3Icon", "bullet1Description", "getBullet1Description", "setBullet1Description", "bullet1Accessibility", "getBullet1Accessibility", "setBullet1Accessibility", "bullet2Description", "getBullet2Description", "setBullet2Description", "bullet2Accessibility", "getBullet2Accessibility", "setBullet2Accessibility", "bullet3Description", "getBullet3Description", "setBullet3Description", "bullet3Accessibility", "getBullet3Accessibility", "setBullet3Accessibility", "maxDaysSinceWelcomeSeen", "", "getMaxDaysSinceWelcomeSeen", "()I", "setMaxDaysSinceWelcomeSeen", "(I)V", "characterAnimation", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "getCharacterAnimation", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "setCharacterAnimation", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;)V", "characterIntroStartFrame", "getCharacterIntroStartFrame", "setCharacterIntroStartFrame", "characterIntroEndFrame", "getCharacterIntroEndFrame", "setCharacterIntroEndFrame", "characterIdleStartFrame", "getCharacterIdleStartFrame", "setCharacterIdleStartFrame", "characterIdleEndFrame", "getCharacterIdleEndFrame", "setCharacterIdleEndFrame", "characterSpecialStartFrame", "getCharacterSpecialStartFrame", "setCharacterSpecialStartFrame", "characterSpecialEndFrame", "getCharacterSpecialEndFrame", "setCharacterSpecialEndFrame", "characterOutroStartFrame", "getCharacterOutroStartFrame", "setCharacterOutroStartFrame", "characterOutroEndFrame", "getCharacterOutroEndFrame", "setCharacterOutroEndFrame", "characterEnableSpecial", "", "getCharacterEnableSpecial", "()Z", "setCharacterEnableSpecial", "(Z)V", "characterSpecialDelay", "", "getCharacterSpecialDelay", "()F", "setCharacterSpecialDelay", "(F)V", "characterSpecialThreshold", "getCharacterSpecialThreshold", "setCharacterSpecialThreshold", "characterPauseIcon", "getCharacterPauseIcon", "setCharacterPauseIcon", "characterPlayIcon", "getCharacterPlayIcon", "setCharacterPlayIcon", "continueCta", "getContinueCta", "setContinueCta", "skipCta", "getSkipCta", "setSkipCta", "skipCtaDeeplinkUrl", "getSkipCtaDeeplinkUrl", "setSkipCtaDeeplinkUrl", "tipBoardDeepLink", "getTipBoardDeepLink", "setTipBoardDeepLink", "welcomeHeader", "getWelcomeHeader", "setWelcomeHeader", "welcomeDescription", "getWelcomeDescription", "setWelcomeDescription", "accessibilityGenieLamp", "getAccessibilityGenieLamp", "setAccessibilityGenieLamp", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class WelcomeData {

    @NotNull
    public static final String KEY = "welcomeScreen";
    private boolean characterEnableSpecial;
    private float characterSpecialDelay;
    private float characterSpecialThreshold;

    @NotNull
    private String bullet1Icon = "";

    @NotNull
    private String bullet2Icon = "";

    @NotNull
    private String bullet3Icon = "";

    @NotNull
    private String bullet1Description = "";

    @NotNull
    private String bullet1Accessibility = "";

    @NotNull
    private String bullet2Description = "";

    @NotNull
    private String bullet2Accessibility = "";

    @NotNull
    private String bullet3Description = "";

    @NotNull
    private String bullet3Accessibility = "";
    private int maxDaysSinceWelcomeSeen = -1;

    @NotNull
    private MediaFileData characterAnimation = new MediaFileData();
    private int characterIntroStartFrame = -1;
    private int characterIntroEndFrame = -1;
    private int characterIdleStartFrame = -1;
    private int characterIdleEndFrame = -1;
    private int characterSpecialStartFrame = -1;
    private int characterSpecialEndFrame = -1;
    private int characterOutroStartFrame = -1;
    private int characterOutroEndFrame = -1;

    @NotNull
    private String characterPauseIcon = "";

    @NotNull
    private String characterPlayIcon = "";

    @NotNull
    private String continueCta = "";

    @NotNull
    private String skipCta = "";

    @NotNull
    private String skipCtaDeeplinkUrl = "";

    @NotNull
    private String tipBoardDeepLink = "";

    @NotNull
    private String welcomeHeader = "";

    @NotNull
    private String welcomeDescription = "";

    @NotNull
    private String accessibilityGenieLamp = "";

    @NotNull
    public final String getAccessibilityGenieLamp() {
        return this.accessibilityGenieLamp;
    }

    @NotNull
    public final String getBullet1Accessibility() {
        return this.bullet1Accessibility;
    }

    @NotNull
    public final String getBullet1Description() {
        return this.bullet1Description;
    }

    @NotNull
    public final String getBullet1Icon() {
        return this.bullet1Icon;
    }

    @NotNull
    public final String getBullet2Accessibility() {
        return this.bullet2Accessibility;
    }

    @NotNull
    public final String getBullet2Description() {
        return this.bullet2Description;
    }

    @NotNull
    public final String getBullet2Icon() {
        return this.bullet2Icon;
    }

    @NotNull
    public final String getBullet3Accessibility() {
        return this.bullet3Accessibility;
    }

    @NotNull
    public final String getBullet3Description() {
        return this.bullet3Description;
    }

    @NotNull
    public final String getBullet3Icon() {
        return this.bullet3Icon;
    }

    @NotNull
    public final MediaFileData getCharacterAnimation() {
        return this.characterAnimation;
    }

    public final boolean getCharacterEnableSpecial() {
        return this.characterEnableSpecial;
    }

    public final int getCharacterIdleEndFrame() {
        return this.characterIdleEndFrame;
    }

    public final int getCharacterIdleStartFrame() {
        return this.characterIdleStartFrame;
    }

    public final int getCharacterIntroEndFrame() {
        return this.characterIntroEndFrame;
    }

    public final int getCharacterIntroStartFrame() {
        return this.characterIntroStartFrame;
    }

    public final int getCharacterOutroEndFrame() {
        return this.characterOutroEndFrame;
    }

    public final int getCharacterOutroStartFrame() {
        return this.characterOutroStartFrame;
    }

    @NotNull
    public final String getCharacterPauseIcon() {
        return this.characterPauseIcon;
    }

    @NotNull
    public final String getCharacterPlayIcon() {
        return this.characterPlayIcon;
    }

    public final float getCharacterSpecialDelay() {
        return this.characterSpecialDelay;
    }

    public final int getCharacterSpecialEndFrame() {
        return this.characterSpecialEndFrame;
    }

    public final int getCharacterSpecialStartFrame() {
        return this.characterSpecialStartFrame;
    }

    public final float getCharacterSpecialThreshold() {
        return this.characterSpecialThreshold;
    }

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    public final int getMaxDaysSinceWelcomeSeen() {
        return this.maxDaysSinceWelcomeSeen;
    }

    @NotNull
    public final String getSkipCta() {
        return this.skipCta;
    }

    @NotNull
    public final String getSkipCtaDeeplinkUrl() {
        return this.skipCtaDeeplinkUrl;
    }

    @NotNull
    public final String getTipBoardDeepLink() {
        return this.tipBoardDeepLink;
    }

    @NotNull
    public final String getWelcomeDescription() {
        return this.welcomeDescription;
    }

    @NotNull
    public final String getWelcomeHeader() {
        return this.welcomeHeader;
    }

    public final void setAccessibilityGenieLamp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityGenieLamp = str;
    }

    public final void setBullet1Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet1Accessibility = str;
    }

    public final void setBullet1Description(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet1Description = str;
    }

    public final void setBullet1Icon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet1Icon = str;
    }

    public final void setBullet2Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet2Accessibility = str;
    }

    public final void setBullet2Description(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet2Description = str;
    }

    public final void setBullet2Icon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet2Icon = str;
    }

    public final void setBullet3Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet3Accessibility = str;
    }

    public final void setBullet3Description(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet3Description = str;
    }

    public final void setBullet3Icon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bullet3Icon = str;
    }

    public final void setCharacterAnimation(@NotNull MediaFileData mediaFileData) {
        Intrinsics.checkNotNullParameter(mediaFileData, "<set-?>");
        this.characterAnimation = mediaFileData;
    }

    public final void setCharacterEnableSpecial(boolean z) {
        this.characterEnableSpecial = z;
    }

    public final void setCharacterIdleEndFrame(int i) {
        this.characterIdleEndFrame = i;
    }

    public final void setCharacterIdleStartFrame(int i) {
        this.characterIdleStartFrame = i;
    }

    public final void setCharacterIntroEndFrame(int i) {
        this.characterIntroEndFrame = i;
    }

    public final void setCharacterIntroStartFrame(int i) {
        this.characterIntroStartFrame = i;
    }

    public final void setCharacterOutroEndFrame(int i) {
        this.characterOutroEndFrame = i;
    }

    public final void setCharacterOutroStartFrame(int i) {
        this.characterOutroStartFrame = i;
    }

    public final void setCharacterPauseIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.characterPauseIcon = str;
    }

    public final void setCharacterPlayIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.characterPlayIcon = str;
    }

    public final void setCharacterSpecialDelay(float f) {
        this.characterSpecialDelay = f;
    }

    public final void setCharacterSpecialEndFrame(int i) {
        this.characterSpecialEndFrame = i;
    }

    public final void setCharacterSpecialStartFrame(int i) {
        this.characterSpecialStartFrame = i;
    }

    public final void setCharacterSpecialThreshold(float f) {
        this.characterSpecialThreshold = f;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setMaxDaysSinceWelcomeSeen(int i) {
        this.maxDaysSinceWelcomeSeen = i;
    }

    public final void setSkipCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skipCta = str;
    }

    public final void setSkipCtaDeeplinkUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skipCtaDeeplinkUrl = str;
    }

    public final void setTipBoardDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tipBoardDeepLink = str;
    }

    public final void setWelcomeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.welcomeDescription = str;
    }

    public final void setWelcomeHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.welcomeHeader = str;
    }
}
