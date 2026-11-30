package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "", "<init>", "()V", "GifFrame", "Gif", "StaticImage", "Lcom/disney/wdpro/support/dashboard/ImageTargetType$Gif;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType$GifFrame;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType$StaticImage;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ImageTargetType {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType$Gif;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "<init>", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Gif extends ImageTargetType {
        public static final int $stable = 0;

        @NotNull
        public static final Gif INSTANCE = new Gif();

        private Gif() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType$GifFrame;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "<init>", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GifFrame extends ImageTargetType {
        public static final int $stable = 0;

        @NotNull
        public static final GifFrame INSTANCE = new GifFrame();

        private GifFrame() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageTargetType$StaticImage;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "<init>", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StaticImage extends ImageTargetType {
        public static final int $stable = 0;

        @NotNull
        public static final StaticImage INSTANCE = new StaticImage();

        private StaticImage() {
            super(null);
        }
    }

    public /* synthetic */ ImageTargetType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ImageTargetType() {
    }
}
