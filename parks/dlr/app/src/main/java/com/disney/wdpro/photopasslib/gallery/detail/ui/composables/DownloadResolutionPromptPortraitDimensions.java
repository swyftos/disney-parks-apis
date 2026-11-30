package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001a\u0010\u001f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptDimensions;", "<init>", "()V", "Lx3/h;", "cardCornerRadius", "F", "getCardCornerRadius-D9Ej5fM", "()F", "cancelBorderWidth", "getCancelBorderWidth-D9Ej5fM", "buttonWidth", "getButtonWidth-D9Ej5fM", "buttonRadius", "getButtonRadius-D9Ej5fM", "buttonHorizontalPadding", "getButtonHorizontalPadding-D9Ej5fM", "buttonVerticalPadding", "getButtonVerticalPadding-D9Ej5fM", "buttonHeight", "getButtonHeight-D9Ej5fM", "cardPadding", "getCardPadding-D9Ej5fM", "cardTopPadding", "getCardTopPadding-D9Ej5fM", "titleStartPadding", "getTitleStartPadding-D9Ej5fM", "mediumButtonTopPadding", "getMediumButtonTopPadding-D9Ej5fM", "normalTopPadding", "getNormalTopPadding-D9Ej5fM", "dividerTopPadding", "getDividerTopPadding-D9Ej5fM", "dividerHeight", "getDividerHeight-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadResolutionPrompt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadResolutionPrompt.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,253:1\n113#2:254\n113#2:255\n113#2:256\n113#2:257\n113#2:258\n113#2:259\n113#2:260\n113#2:261\n113#2:262\n113#2:263\n113#2:264\n113#2:265\n113#2:266\n113#2:267\n*S KotlinDebug\n*F\n+ 1 DownloadResolutionPrompt.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptPortraitDimensions\n*L\n220#1:254\n221#1:255\n222#1:256\n223#1:257\n224#1:258\n225#1:259\n226#1:260\n227#1:261\n228#1:262\n229#1:263\n230#1:264\n231#1:265\n232#1:266\n233#1:267\n*E\n"})
final class DownloadResolutionPromptPortraitDimensions implements DownloadResolutionPromptDimensions {
    private final float buttonHorizontalPadding;
    private final float buttonVerticalPadding;
    private final float cardCornerRadius;
    private final float cardTopPadding;
    private final float dividerTopPadding;
    private final float mediumButtonTopPadding;
    private final float normalTopPadding;
    private final float titleStartPadding;
    private final float cancelBorderWidth = x3.h.h(2);
    private final float buttonWidth = x3.h.h(294);
    private final float buttonRadius = x3.h.h(22);
    private final float buttonHeight = x3.h.h(40);
    private final float cardPadding = x3.h.h(24);
    private final float dividerHeight = x3.h.h(1);

    public DownloadResolutionPromptPortraitDimensions() {
        float f = 20;
        this.cardCornerRadius = x3.h.h(f);
        float f2 = 16;
        this.buttonHorizontalPadding = x3.h.h(f2);
        float f3 = 8;
        this.buttonVerticalPadding = x3.h.h(f3);
        this.cardTopPadding = x3.h.h(f2);
        this.titleStartPadding = x3.h.h(f3);
        this.mediumButtonTopPadding = x3.h.h(f);
        this.normalTopPadding = x3.h.h(f2);
        this.dividerTopPadding = x3.h.h(f2);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getButtonHeight-D9Ej5fM, reason: from getter */
    public float getButtonHeight() {
        return this.buttonHeight;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getButtonHorizontalPadding-D9Ej5fM, reason: from getter */
    public float getButtonHorizontalPadding() {
        return this.buttonHorizontalPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getButtonRadius-D9Ej5fM, reason: from getter */
    public float getButtonRadius() {
        return this.buttonRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getButtonVerticalPadding-D9Ej5fM, reason: from getter */
    public float getButtonVerticalPadding() {
        return this.buttonVerticalPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getButtonWidth-D9Ej5fM, reason: from getter */
    public float getButtonWidth() {
        return this.buttonWidth;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getCancelBorderWidth-D9Ej5fM, reason: from getter */
    public float getCancelBorderWidth() {
        return this.cancelBorderWidth;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getCardCornerRadius-D9Ej5fM, reason: from getter */
    public float getCardCornerRadius() {
        return this.cardCornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getCardPadding-D9Ej5fM, reason: from getter */
    public float getCardPadding() {
        return this.cardPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getCardTopPadding-D9Ej5fM, reason: from getter */
    public float getCardTopPadding() {
        return this.cardTopPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getDividerHeight-D9Ej5fM, reason: from getter */
    public float getDividerHeight() {
        return this.dividerHeight;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getDividerTopPadding-D9Ej5fM, reason: from getter */
    public float getDividerTopPadding() {
        return this.dividerTopPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getMediumButtonTopPadding-D9Ej5fM, reason: from getter */
    public float getMediumButtonTopPadding() {
        return this.mediumButtonTopPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getNormalTopPadding-D9Ej5fM, reason: from getter */
    public float getNormalTopPadding() {
        return this.normalTopPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptDimensions
    /* JADX INFO: renamed from: getTitleStartPadding-D9Ej5fM, reason: from getter */
    public float getTitleStartPadding() {
        return this.titleStartPadding;
    }
}
