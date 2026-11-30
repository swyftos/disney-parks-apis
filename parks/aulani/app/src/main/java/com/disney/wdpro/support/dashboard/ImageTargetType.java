package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HybridImageTarget.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "", "()V", "Gif", "GifFrame", "StaticImage", "Lcom/disney/wdpro/support/dashboard/ImageTargetType$Gif;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType$GifFrame;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType$StaticImage;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ImageTargetType {
    public /* synthetic */ ImageTargetType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HybridImageTarget.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType$GifFrame;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "()V", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GifFrame extends ImageTargetType {
        public static final GifFrame INSTANCE = new GifFrame();

        private GifFrame() {
            super(null);
        }
    }

    private ImageTargetType() {
    }

    /* JADX INFO: compiled from: HybridImageTarget.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType$Gif;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "()V", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Gif extends ImageTargetType {
        public static final Gif INSTANCE = new Gif();

        private Gif() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HybridImageTarget.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType$StaticImage;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "()V", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class StaticImage extends ImageTargetType {
        public static final StaticImage INSTANCE = new StaticImage();

        private StaticImage() {
            super(null);
        }
    }
}
