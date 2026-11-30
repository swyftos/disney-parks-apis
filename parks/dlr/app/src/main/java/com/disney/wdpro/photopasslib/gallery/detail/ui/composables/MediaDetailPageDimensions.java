package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageDimensions;", "", "Lx3/h;", "getChromeMargin-D9Ej5fM", "()F", "chromeMargin", "getToastWidth-D9Ej5fM", "toastWidth", "getDownloadProgressContainerWidth-D9Ej5fM", "downloadProgressContainerWidth", "getDownloadProgressContainerHeight-D9Ej5fM", "downloadProgressContainerHeight", "getDownloadProgressBottomPadding-D9Ej5fM", "downloadProgressBottomPadding", "getButtonsContainerHeight-D9Ej5fM", "buttonsContainerHeight", "getVideoControlsWidth-D9Ej5fM", "videoControlsWidth", "getVideoControlsOverlap-D9Ej5fM", "videoControlsOverlap", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaDetailPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDetailPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,330:1\n113#2:331\n113#2:332\n113#2:333\n113#2:334\n113#2:335\n113#2:336\n*S KotlinDebug\n*F\n+ 1 MediaDetailPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageDimensions\n*L\n247#1:331\n248#1:332\n249#1:333\n250#1:334\n251#1:335\n252#1:336\n*E\n"})
public interface MediaDetailPageDimensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: getButtonsContainerHeight-D9Ej5fM, reason: not valid java name */
        public static float m293getButtonsContainerHeightD9Ej5fM(@NotNull MediaDetailPageDimensions mediaDetailPageDimensions) {
            return MediaDetailPageDimensions.super.mo285getButtonsContainerHeightD9Ej5fM();
        }

        @Deprecated
        /* JADX INFO: renamed from: getChromeMargin-D9Ej5fM, reason: not valid java name */
        public static float m294getChromeMarginD9Ej5fM(@NotNull MediaDetailPageDimensions mediaDetailPageDimensions) {
            return MediaDetailPageDimensions.super.mo286getChromeMarginD9Ej5fM();
        }

        @Deprecated
        /* JADX INFO: renamed from: getDownloadProgressBottomPadding-D9Ej5fM, reason: not valid java name */
        public static float m295getDownloadProgressBottomPaddingD9Ej5fM(@NotNull MediaDetailPageDimensions mediaDetailPageDimensions) {
            return MediaDetailPageDimensions.super.mo287getDownloadProgressBottomPaddingD9Ej5fM();
        }

        @Deprecated
        /* JADX INFO: renamed from: getDownloadProgressContainerHeight-D9Ej5fM, reason: not valid java name */
        public static float m296getDownloadProgressContainerHeightD9Ej5fM(@NotNull MediaDetailPageDimensions mediaDetailPageDimensions) {
            return MediaDetailPageDimensions.super.mo288getDownloadProgressContainerHeightD9Ej5fM();
        }

        @Deprecated
        /* JADX INFO: renamed from: getDownloadProgressContainerWidth-D9Ej5fM, reason: not valid java name */
        public static float m297getDownloadProgressContainerWidthD9Ej5fM(@NotNull MediaDetailPageDimensions mediaDetailPageDimensions) {
            return MediaDetailPageDimensions.super.mo289getDownloadProgressContainerWidthD9Ej5fM();
        }

        @Deprecated
        /* JADX INFO: renamed from: getToastWidth-D9Ej5fM, reason: not valid java name */
        public static float m298getToastWidthD9Ej5fM(@NotNull MediaDetailPageDimensions mediaDetailPageDimensions) {
            return MediaDetailPageDimensions.super.mo290getToastWidthD9Ej5fM();
        }
    }

    /* JADX INFO: renamed from: getButtonsContainerHeight-D9Ej5fM, reason: not valid java name */
    default float mo285getButtonsContainerHeightD9Ej5fM() {
        return x3.h.h(98);
    }

    /* JADX INFO: renamed from: getChromeMargin-D9Ej5fM, reason: not valid java name */
    default float mo286getChromeMarginD9Ej5fM() {
        return x3.h.h(20);
    }

    /* JADX INFO: renamed from: getDownloadProgressBottomPadding-D9Ej5fM, reason: not valid java name */
    default float mo287getDownloadProgressBottomPaddingD9Ej5fM() {
        return x3.h.h(32);
    }

    /* JADX INFO: renamed from: getDownloadProgressContainerHeight-D9Ej5fM, reason: not valid java name */
    default float mo288getDownloadProgressContainerHeightD9Ej5fM() {
        return x3.h.h(72);
    }

    /* JADX INFO: renamed from: getDownloadProgressContainerWidth-D9Ej5fM, reason: not valid java name */
    default float mo289getDownloadProgressContainerWidthD9Ej5fM() {
        return x3.h.h(390);
    }

    /* JADX INFO: renamed from: getToastWidth-D9Ej5fM, reason: not valid java name */
    default float mo290getToastWidthD9Ej5fM() {
        return x3.h.h(358);
    }

    /* JADX INFO: renamed from: getVideoControlsOverlap-D9Ej5fM, reason: not valid java name */
    float mo291getVideoControlsOverlapD9Ej5fM();

    /* JADX INFO: renamed from: getVideoControlsWidth-D9Ej5fM, reason: not valid java name */
    float mo292getVideoControlsWidthD9Ej5fM();
}
