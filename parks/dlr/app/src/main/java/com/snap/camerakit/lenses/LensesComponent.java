package com.snap.camerakit.lenses;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewStub;
import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001:\u000f\u001c\u001d\u001e\u001f !\"#$%&'()*J\b\u0010\u001a\u001a\u00020\u001bH&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent;", "Ljava/io/Closeable;", "audio", "Lcom/snap/camerakit/lenses/LensesComponent$Audio;", "getAudio", "()Lcom/snap/camerakit/lenses/LensesComponent$Audio;", "carousel", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel;", "getCarousel", "()Lcom/snap/camerakit/lenses/LensesComponent$Carousel;", "preferences", "Lcom/snap/camerakit/lenses/LensesComponent$Preferences;", "getPreferences", "()Lcom/snap/camerakit/lenses/LensesComponent$Preferences;", "prefetcher", "Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher;", "getPrefetcher", "()Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher;", "processor", "Lcom/snap/camerakit/lenses/LensesComponent$Processor;", "getProcessor", "()Lcom/snap/camerakit/lenses/LensesComponent$Processor;", "repository", "Lcom/snap/camerakit/lenses/LensesComponent$Repository;", "getRepository", "()Lcom/snap/camerakit/lenses/LensesComponent$Repository;", "close", Utils.Str.EMPTY_STRING, "Audio", "Builder", "Cache", "Carousel", "Hints", "HttpHandler", "Lens", "LoadingOverlay", "MediaPicker", "Noop", "Preferences", "Prefetcher", "Processor", "RemoteApiService", "Repository", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public interface LensesComponent extends Closeable {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\t\nJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Audio;", Utils.Str.EMPTY_STRING, "adjust", Utils.Str.EMPTY_STRING, "adjustment", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment;", "callback", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "Adjustment", "Noop", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Audio {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment;", Utils.Str.EMPTY_STRING, "()V", "Volume", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Adjustment {

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume;", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment;", "()V", "Mute", "UnMute", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume$Mute;", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume$UnMute;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Volume extends Adjustment {

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume$Mute;", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Mute extends Volume {
                    public static final Mute INSTANCE = new Mute();

                    private Mute() {
                        super(null);
                    }

                    public String toString() {
                        return "Adjustment.Volume.Mute";
                    }
                }

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume$UnMute;", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment$Volume;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class UnMute extends Volume {
                    public static final UnMute INSTANCE = new UnMute();

                    private UnMute() {
                        super(null);
                    }

                    public String toString() {
                        return "Adjustment.Volume.UnMute";
                    }
                }

                public /* synthetic */ Volume(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Volume() {
                    super(null);
                }
            }

            public /* synthetic */ Adjustment(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Adjustment() {
            }
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void adjust$default(Audio audio, Adjustment adjustment, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjust");
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.b
                        public final void accept(Object obj2) {
                            LensesComponent.Audio.DefaultImpls.adjust$lambda$0((Boolean) obj2);
                        }
                    };
                }
                audio.adjust(adjustment, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void adjust$lambda$0(Boolean bool) {
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Audio$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$Audio;", "()V", "adjust", Utils.Str.EMPTY_STRING, "adjustment", "Lcom/snap/camerakit/lenses/LensesComponent$Audio$Adjustment;", "callback", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements Audio {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Audio
            public void adjust(Adjustment adjustment, Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }
        }

        void adjust(Adjustment adjustment, Consumer<Boolean> callback);
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H'J\u001b\u0010\u0007\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH&J\u001b\u0010\f\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\b\u000bH&J\u001b\u0010\u000e\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0002\b\u000bH&J\u001b\u0010\u0010\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0002\b\u000bH&J\u001b\u0010\u0012\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00130\t¢\u0006\u0002\b\u000bH&J\u001b\u0010\u0014\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00150\t¢\u0006\u0002\b\u000bH&J\u001b\u0010\u0016\u001a\u00020\u00002\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00170\t¢\u0006\u0002\b\u000bH&J\u0012\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Builder;", Utils.Str.EMPTY_STRING, "attachWidgetsTo", "viewStub", "Landroid/view/ViewStub;", "build", "Lcom/snap/camerakit/lenses/LensesComponent;", "configureCache", "withConfiguration", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Cache$Configuration;", "Lkotlin/jvm/JvmSuppressWildcards;", "configureCarousel", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Configuration;", "configureHints", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$Configuration;", "configureHttpHandler", "Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Configuration;", "configureLoadingOverlay", "Lcom/snap/camerakit/lenses/LensesComponent$LoadingOverlay$Configuration;", "configureMediaPicker", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$Configuration;", "configureProcessor", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Configuration;", "dispatchTouchEventsTo", "view", "Landroid/view/View;", "remoteApiServiceFactory", "value", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Factory;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Builder {
        Builder attachWidgetsTo(ViewStub viewStub);

        LensesComponent build();

        Builder configureCache(Consumer<Cache.Configuration> withConfiguration);

        Builder configureCarousel(Consumer<Carousel.Configuration> withConfiguration);

        Builder configureHints(Consumer<Hints.Configuration> withConfiguration);

        Builder configureHttpHandler(Consumer<HttpHandler.Configuration> withConfiguration);

        Builder configureLoadingOverlay(Consumer<LoadingOverlay.Configuration> withConfiguration);

        Builder configureMediaPicker(Consumer<MediaPicker.Configuration> withConfiguration);

        Builder configureProcessor(Consumer<Processor.Configuration> withConfiguration);

        Builder dispatchTouchEventsTo(View view);

        Builder remoteApiServiceFactory(RemoteApiService.Factory value);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Cache;", Utils.Str.EMPTY_STRING, "Configuration", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Cache {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Cache$Configuration;", Utils.Str.EMPTY_STRING, "lensContentMaxSize", Utils.Str.EMPTY_STRING, "getLensContentMaxSize", "()J", "setLensContentMaxSize", "(J)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {
            long getLensContentMaxSize();

            void setLensContentMaxSize(long j);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014J$\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H'¨\u0006\u0015"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel;", Utils.Str.EMPTY_STRING, "activate", Utils.Str.EMPTY_STRING, "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "callback", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "deactivate", "observe", "Ljava/io/Closeable;", "onEvent", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;", "Configuration", "Event", "ItemOptions", "LayoutPlacement", "Noop", "Side", "View", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Carousel {

        @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020G0FH&J\u001b\u0010H\u001a\u00020\u00002\u0011\u0010I\u001a\r\u0012\u0004\u0012\u00020J0F¢\u0006\u0002\bKH&J!\u0010L\u001a\u00020\u00002\u0012\u0010M\u001a\n\u0012\u0006\b\u0001\u0012\u00020*0N\"\u00020*H\u0016¢\u0006\u0002\u0010OR\"\u0010\u0002\u001a\u00020\u00038&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u0018\u0010\r\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u0018\u0010\u0010\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00148gX¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u0018\u0010\u001c\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u0018\u0010\u001f\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00148gX¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010%\u001a\u0004\u0018\u00010\u00148gX¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)00X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u00010\u00148gX¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0016\"\u0004\b7\u0010\u0018R\u001c\u00108\u001a\u0004\u0018\u00010\u00148gX¦\u000e¢\u0006\f\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u0010\u0018R\u001a\u0010;\u001a\u0004\u0018\u00010<X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006P"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Configuration;", Utils.Str.EMPTY_STRING, "activateIdle", Utils.Str.EMPTY_STRING, "getActivateIdle$annotations", "()V", "getActivateIdle", "()Z", "setActivateIdle", "(Z)V", "activateOnStart", "getActivateOnStart", "setActivateOnStart", "activateOnTap", "getActivateOnTap", "setActivateOnTap", "closeButtonEnabled", "getCloseButtonEnabled", "setCloseButtonEnabled", "closeButtonMarginBottomDimenRes", Utils.Str.EMPTY_STRING, "getCloseButtonMarginBottomDimenRes", "()Ljava/lang/Integer;", "setCloseButtonMarginBottomDimenRes", "(Ljava/lang/Integer;)V", "deactivateOnClose", "getDeactivateOnClose", "setDeactivateOnClose", "disableIdle", "getDisableIdle", "setDisableIdle", "enabled", "getEnabled", "setEnabled", "heightDimenRes", "getHeightDimenRes", "setHeightDimenRes", "marginBottomDimenRes", "getMarginBottomDimenRes", "setMarginBottomDimenRes", "observedGroupIds", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "getObservedGroupIds", "()Ljava/util/Set;", "setObservedGroupIds", "(Ljava/util/Set;)V", "observedGroupIdsProvider", "Ljava/util/concurrent/Callable;", "getObservedGroupIdsProvider", "()Ljava/util/concurrent/Callable;", "setObservedGroupIdsProvider", "(Ljava/util/concurrent/Callable;)V", "paddingBottomDimenRes", "getPaddingBottomDimenRes", "setPaddingBottomDimenRes", "paddingTopDimenRes", "getPaddingTopDimenRes", "setPaddingTopDimenRes", "view", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View;", "getView", "()Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View;", "setView", "(Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View;)V", "attachViewTo", Utils.Str.EMPTY_STRING, "layoutPlacement", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement;", "onViewStub", "Lcom/snap/camerakit/common/Consumer;", "Landroid/view/ViewStub;", "configureEachItem", "withOptions", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$ItemOptions;", "Lkotlin/jvm/JvmSuppressWildcards;", "observeGroupIds", "groupIds", Utils.Str.EMPTY_STRING, "([Ljava/lang/String;)Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Configuration;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {

            @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class DefaultImpls {
                @Deprecated(message = "Idle state can be disabled using 'disableIdle' which makes this option lose it's actual meaning, please use 'activateOnStart' instead", replaceWith = @ReplaceWith(expression = "activateOnStart", imports = {}))
                public static /* synthetic */ void getActivateIdle$annotations() {
                }

                public static Configuration observeGroupIds(Configuration configuration, String... strArr) {
                    configuration.setObservedGroupIds(new LinkedHashSet(Arrays.asList(Arrays.copyOf(strArr, strArr.length))));
                    return configuration;
                }
            }

            void attachViewTo(LayoutPlacement layoutPlacement, Consumer<ViewStub> onViewStub);

            Configuration configureEachItem(Consumer<ItemOptions> withOptions);

            boolean getActivateIdle();

            boolean getActivateOnStart();

            boolean getActivateOnTap();

            boolean getCloseButtonEnabled();

            Integer getCloseButtonMarginBottomDimenRes();

            boolean getDeactivateOnClose();

            boolean getDisableIdle();

            boolean getEnabled();

            Integer getHeightDimenRes();

            Integer getMarginBottomDimenRes();

            Set<String> getObservedGroupIds();

            Callable<Set<String>> getObservedGroupIdsProvider();

            Integer getPaddingBottomDimenRes();

            Integer getPaddingTopDimenRes();

            View getView();

            Configuration observeGroupIds(String... groupIds);

            void setActivateIdle(boolean z);

            void setActivateOnStart(boolean z);

            void setActivateOnTap(boolean z);

            void setCloseButtonEnabled(boolean z);

            void setCloseButtonMarginBottomDimenRes(Integer num);

            void setDeactivateOnClose(boolean z);

            void setDisableIdle(boolean z);

            void setEnabled(boolean z);

            void setHeightDimenRes(Integer num);

            void setMarginBottomDimenRes(Integer num);

            void setObservedGroupIds(Set<String> set);

            void setObservedGroupIdsProvider(Callable<Set<String>> callable);

            void setPaddingBottomDimenRes(Integer num);

            void setPaddingTopDimenRes(Integer num);

            void setView(View view);
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void activate$default(Carousel carousel, Lens lens, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: activate");
                }
                if ((i & 1) != 0) {
                    lens = null;
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.c
                        public final void accept(Object obj2) {
                            LensesComponent.Carousel.DefaultImpls.activate$lambda$0((Boolean) obj2);
                        }
                    };
                }
                carousel.activate(lens, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void activate$lambda$0(Boolean bool) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void deactivate$default(Carousel carousel, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deactivate");
                }
                if ((i & 1) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.d
                        public final void accept(Object obj2) {
                            LensesComponent.Carousel.DefaultImpls.deactivate$lambda$1((Boolean) obj2);
                        }
                    };
                }
                carousel.deactivate(consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void deactivate$lambda$1(Boolean bool) {
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;", Utils.Str.EMPTY_STRING, "()V", "Activated", "Deactivated", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Deactivated;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Event {

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;", "()V", "Idle", "WithLens", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated$Idle;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated$WithLens;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Activated extends Event {

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated$Idle;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Idle extends Activated {
                    public static final Idle INSTANCE = new Idle();

                    private Idle() {
                        super(null);
                    }

                    public String toString() {
                        return "Idle";
                    }
                }

                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated$WithLens;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;)V", "getLens", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class WithLens extends Activated {
                    private final Lens lens;

                    public WithLens(Lens lens) {
                        super(null);
                        this.lens = lens;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return WithLens.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.lens, ((WithLens) other).lens);
                    }

                    public final Lens getLens() {
                        return this.lens;
                    }

                    public int hashCode() {
                        return this.lens.hashCode();
                    }

                    public String toString() {
                        return "WithLens(lens=" + this.lens + ')';
                    }
                }

                public /* synthetic */ Activated(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Activated() {
                    super(null);
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Deactivated;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Deactivated extends Event {
                public static final Deactivated INSTANCE = new Deactivated();

                private Deactivated() {
                    super(null);
                }

                public String toString() {
                    return "Deactivated";
                }
            }

            public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Event() {
            }
        }

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u00020\u001dX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$ItemOptions;", Utils.Str.EMPTY_STRING, "contentDescription", Utils.Str.EMPTY_STRING, "getContentDescription", "()Ljava/lang/String;", "setContentDescription", "(Ljava/lang/String;)V", "enabled", Utils.Str.EMPTY_STRING, "getEnabled", "()Z", "setEnabled", "(Z)V", "index", Utils.Str.EMPTY_STRING, "getIndex", "()I", "setIndex", "(I)V", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "getLens", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "lenses", Utils.Str.EMPTY_STRING, "getLenses", "()Ljava/util/List;", "side", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Side;", "getSide", "()Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Side;", "setSide", "(Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Side;)V", "moveToLeft", Utils.Str.EMPTY_STRING, "moveToRight", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface ItemOptions {

            @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class DefaultImpls {
                public static void moveToLeft(ItemOptions itemOptions) {
                    itemOptions.setSide(Side.LEFT);
                }

                public static void moveToRight(ItemOptions itemOptions) {
                    itemOptions.setSide(Side.RIGHT);
                }
            }

            String getContentDescription();

            boolean getEnabled();

            int getIndex();

            Lens getLens();

            List<Lens> getLenses();

            Side getSide();

            void moveToLeft();

            void moveToRight();

            void setContentDescription(String str);

            void setEnabled(boolean z);

            void setIndex(int i);

            void setSide(Side side);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement;", Utils.Str.EMPTY_STRING, "()V", "Above", "Behind", "InFront", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement$Above;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement$Behind;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement$InFront;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class LayoutPlacement {

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement$Above;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Above extends LayoutPlacement {
                public static final Above INSTANCE = new Above();

                private Above() {
                    super(null);
                }

                public String toString() {
                    return "Above";
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement$Behind;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Behind extends LayoutPlacement {
                public static final Behind INSTANCE = new Behind();

                private Behind() {
                    super(null);
                }

                public String toString() {
                    return "Behind";
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement$InFront;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$LayoutPlacement;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class InFront extends LayoutPlacement {
                public static final InFront INSTANCE = new InFront();

                private InFront() {
                    super(null);
                }

                public String toString() {
                    return "InFront";
                }
            }

            public /* synthetic */ LayoutPlacement(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private LayoutPlacement() {
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel;", "()V", "activate", Utils.Str.EMPTY_STRING, "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "callback", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "deactivate", "observe", "Ljava/io/Closeable;", "onEvent", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements Carousel {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void observe$lambda$0() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Carousel
            public void activate(Lens lens, Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Carousel
            public void deactivate(Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Carousel
            public Closeable observe(Consumer<Event> onEvent) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.e
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Carousel.Noop.observe$lambda$0();
                    }
                };
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Side;", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public enum Side {
            LEFT,
            RIGHT
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0007\b\tJ\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H'¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View;", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model;", "observe", "Ljava/io/Closeable;", "onEvent", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event;", "Event", "Item", "Model", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface View extends Consumer<Model> {

            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event;", Utils.Str.EMPTY_STRING, "()V", "CloseButtonClicked", "ItemSelected", "VisibleItemsChanged", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event$CloseButtonClicked;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event$ItemSelected;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event$VisibleItemsChanged;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Event {

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event$CloseButtonClicked;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class CloseButtonClicked extends Event {
                    public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();

                    private CloseButtonClicked() {
                        super(null);
                    }

                    public String toString() {
                        return "CloseButtonClicked";
                    }
                }

                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event$ItemSelected;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event;", "item", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", "(Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;)V", "getItem", "()Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class ItemSelected extends Event {
                    private final Item item;

                    public ItemSelected(Item item) {
                        super(null);
                        this.item = item;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return ItemSelected.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.item, ((ItemSelected) other).item);
                    }

                    public final Item getItem() {
                        return this.item;
                    }

                    public int hashCode() {
                        return this.item.hashCode();
                    }

                    public String toString() {
                        return "ItemSelected(item=" + this.item + ')';
                    }
                }

                @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event$VisibleItemsChanged;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Event;", "visibleItems", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", "(Ljava/util/List;)V", "getVisibleItems", "()Ljava/util/List;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class VisibleItemsChanged extends Event {

                    /* JADX INFO: renamed from: visibleItems, reason: from kotlin metadata and from toString */
                    private final List<Item> items;

                    /* JADX WARN: Multi-variable type inference failed */
                    public VisibleItemsChanged(List<? extends Item> list) {
                        super(null);
                        this.items = list;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return VisibleItemsChanged.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.items, ((VisibleItemsChanged) other).items);
                    }

                    public final List<Item> getVisibleItems() {
                        return this.items;
                    }

                    public int hashCode() {
                        return this.items.hashCode();
                    }

                    public String toString() {
                        return "VisibleItemsChanged(items=" + this.items + ')';
                    }
                }

                public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Event() {
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", Utils.Str.EMPTY_STRING, "id", Utils.Str.EMPTY_STRING, "getId", "()Ljava/lang/String;", "Idle", "Lens", "LoadingState", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public interface Item {

                @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$Idle;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", "()V", "id", Utils.Str.EMPTY_STRING, "getId", "()Ljava/lang/String;", "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Idle implements Item {
                    public static final Idle INSTANCE = new Idle();
                    private static final String id = "Idle";

                    private Idle() {
                    }

                    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel.View.Item
                    public String getId() {
                        return id;
                    }

                    public String toString() {
                        return "Item.Idle";
                    }
                }

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$Lens;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", "contentDescription", Utils.Str.EMPTY_STRING, "getContentDescription", "()Ljava/lang/String;", "iconUri", "getIconUri", "observeLoadingState", "Ljava/io/Closeable;", "onLoadingState", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public interface Lens extends Item {
                    String getContentDescription();

                    String getIconUri();

                    Closeable observeLoadingState(Consumer<LoadingState> onLoadingState);
                }

                @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState;", Utils.Str.EMPTY_STRING, "()V", "Done", "Idle", "InProgress", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState$Done;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState$Idle;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState$InProgress;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static abstract class LoadingState {

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState$Done;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                    public static final class Done extends LoadingState {
                        public static final Done INSTANCE = new Done();

                        private Done() {
                            super(null);
                        }

                        public String toString() {
                            return "LoadingState.Done";
                        }
                    }

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState$Idle;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                    public static final class Idle extends LoadingState {
                        public static final Idle INSTANCE = new Idle();

                        private Idle() {
                            super(null);
                        }

                        public String toString() {
                            return "LoadingState.Idle";
                        }
                    }

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState$InProgress;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item$LoadingState;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                    public static final class InProgress extends LoadingState {
                        public static final InProgress INSTANCE = new InProgress();

                        private InProgress() {
                            super(null);
                        }

                        public String toString() {
                            return "LoadingState.InProgress";
                        }
                    }

                    public /* synthetic */ LoadingState(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private LoadingState() {
                    }
                }

                String getId();
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model;", Utils.Str.EMPTY_STRING, "()V", "Hidden", "Visible", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model$Hidden;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model$Visible;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Model {

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model$Hidden;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Hidden extends Model {
                    public static final Hidden INSTANCE = new Hidden();

                    private Hidden() {
                        super(null);
                    }

                    public String toString() {
                        return "Hidden";
                    }
                }

                @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model$Visible;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Model;", "items", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$View$Item;", "selectedItemPosition", Utils.Str.EMPTY_STRING, "closeable", Utils.Str.EMPTY_STRING, "(Ljava/util/List;IZ)V", "getCloseable", "()Z", "getItems", "()Ljava/util/List;", "getSelectedItemPosition", "()I", "equals", "other", Utils.Str.EMPTY_STRING, "hashCode", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Visible extends Model {
                    private final boolean closeable;
                    private final List<Item> items;
                    private final int selectedItemPosition;

                    public /* synthetic */ Visible(List list, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                        this(list, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? true : z);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!Visible.class.equals(other != null ? other.getClass() : null)) {
                            return false;
                        }
                        Visible visible = (Visible) other;
                        return Objects.equals(this.items, visible.items) && this.selectedItemPosition == visible.selectedItemPosition && this.closeable == visible.closeable;
                    }

                    public final boolean getCloseable() {
                        return this.closeable;
                    }

                    public final List<Item> getItems() {
                        return this.items;
                    }

                    public final int getSelectedItemPosition() {
                        return this.selectedItemPosition;
                    }

                    public int hashCode() {
                        int iHashCode = (this.items.hashCode() * 31) + this.selectedItemPosition;
                        return this.closeable ? (iHashCode * 31) + 1 : iHashCode;
                    }

                    public String toString() {
                        return "Visible(items=" + this.items + ", selectedItemPosition=" + this.selectedItemPosition + ", closeable=" + this.closeable + ')';
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public Visible(List<? extends Item> list, int i, boolean z) {
                        super(null);
                        this.items = list;
                        this.selectedItemPosition = i;
                        this.closeable = z;
                    }
                }

                public /* synthetic */ Model(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Model() {
                }
            }

            /* synthetic */ void accept(Object obj);

            Closeable observe(Consumer<Event> onEvent);
        }

        void activate(Lens lens, Consumer<Boolean> callback);

        void deactivate(Consumer<Boolean> callback);

        Closeable observe(Consumer<Event> onEvent);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class DefaultImpls {
        public static Audio getAudio(LensesComponent lensesComponent) {
            return Audio.Noop.INSTANCE;
        }

        public static Carousel getCarousel(LensesComponent lensesComponent) {
            return Carousel.Noop.INSTANCE;
        }

        public static Preferences getPreferences(LensesComponent lensesComponent) {
            return Preferences.Noop.INSTANCE;
        }

        public static Prefetcher getPrefetcher(LensesComponent lensesComponent) {
            return Prefetcher.Noop.INSTANCE;
        }

        public static Processor getProcessor(LensesComponent lensesComponent) {
            return Processor.Noop.INSTANCE;
        }

        public static Repository getRepository(LensesComponent lensesComponent) {
            return Repository.Noop.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Hints;", Utils.Str.EMPTY_STRING, "Configuration", "View", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Hints {

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Hints$Configuration;", Utils.Str.EMPTY_STRING, "enabled", Utils.Str.EMPTY_STRING, "getEnabled", "()Z", "setEnabled", "(Z)V", "view", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$View;", "getView", "()Lcom/snap/camerakit/lenses/LensesComponent$Hints$View;", "setView", "(Lcom/snap/camerakit/lenses/LensesComponent$Hints$View;)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {
            boolean getEnabled();

            View getView();

            void setEnabled(boolean z);

            void setView(View view);
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Hints$View;", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model;", "Model", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface View extends Consumer<Model> {

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model;", Utils.Str.EMPTY_STRING, "()V", "Displayed", "Hidden", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model$Displayed;", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model$Hidden;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Model {

                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model$Displayed;", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model;", "text", Utils.Str.EMPTY_STRING, "autoHide", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Z)V", "id", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAutoHide", "()Z", "getId", "()Ljava/lang/String;", "getText", "equals", "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Displayed extends Model {
                    private final boolean autoHide;
                    private final String id;
                    private final String text;

                    public Displayed(String str, String str2, boolean z) {
                        super(null);
                        this.id = str;
                        this.text = str2;
                        this.autoHide = z;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!Displayed.class.equals(other != null ? other.getClass() : null)) {
                            return false;
                        }
                        Displayed displayed = (Displayed) other;
                        return Objects.equals(this.id, displayed.id) && Objects.equals(this.text, displayed.text) && Boolean.valueOf(this.autoHide).equals(Boolean.valueOf(displayed.autoHide));
                    }

                    public final boolean getAutoHide() {
                        return this.autoHide;
                    }

                    public final String getId() {
                        return this.id;
                    }

                    public final String getText() {
                        return this.text;
                    }

                    public int hashCode() {
                        return (((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.autoHide);
                    }

                    public String toString() {
                        return "Displayed(id='" + this.id + "', text='" + this.text + "', autoHide=" + this.autoHide + ')';
                    }

                    @Deprecated(message = "Constructor that is missing 'id' parameter is not used anymore")
                    public Displayed(String str, boolean z) {
                        this(str, str, z);
                    }
                }

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model$Hidden;", "Lcom/snap/camerakit/lenses/LensesComponent$Hints$View$Model;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Hidden extends Model {
                    public static final Hidden INSTANCE = new Hidden();

                    private Hidden() {
                        super(null);
                    }

                    public String toString() {
                        return "Hidden";
                    }
                }

                public /* synthetic */ Model(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Model() {
                }
            }

            /* synthetic */ void accept(Object obj);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0003\t\n\u000bJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler;", Utils.Str.EMPTY_STRING, "apply", Utils.Str.EMPTY_STRING, "request", "Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request;", "onResponse", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Response;", "Configuration", "Request", "Response", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface HttpHandler {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Configuration;", Utils.Str.EMPTY_STRING, "httpHandler", "Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler;", "getHttpHandler", "()Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler;", "setHttpHandler", "(Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler;)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {
            HttpHandler getHttpHandler();

            void setHttpHandler(HttpHandler httpHandler);
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001dBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request;", Utils.Str.EMPTY_STRING, "id", Utils.Str.EMPTY_STRING, "lensId", "url", "method", "Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request$Method;", "body", Utils.Str.EMPTY_STRING, "headers", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request$Method;[BLjava/util/Map;)V", "getBody", "()[B", "getHeaders", "()Ljava/util/Map;", "getId", "()Ljava/lang/String;", "getLensId", "getMethod", "()Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request$Method;", "getUrl", "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", Utils.Str.EMPTY_STRING, "toString", "Method", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Request {
            private final byte[] body;
            private final Map<String, String> headers;
            private final String id;
            private final String lensId;
            private final Method method;
            private final String url;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request$Method;", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;I)V", HybridContentServer.WebRequestMethodType.GET, HybridContentServer.WebRequestMethodType.POST, HybridContentServer.WebRequestMethodType.PUT, HybridContentServer.WebRequestMethodType.DELETE, "PATCH", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public enum Method {
                GET,
                POST,
                PUT,
                DELETE,
                PATCH
            }

            public Request(String str, String str2, String str3, Method method, byte[] bArr, Map<String, String> map) {
                this.id = str;
                this.lensId = str2;
                this.url = str3;
                this.method = method;
                this.body = bArr;
                this.headers = map;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Request.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                Request request = (Request) other;
                return Objects.equals(this.lensId, request.lensId) && Objects.equals(this.url, request.url) && Objects.equals(this.method, request.method) && Objects.equals(this.headers, request.headers) && Arrays.equals(this.body, request.body);
            }

            public final byte[] getBody() {
                return this.body;
            }

            public final Map<String, String> getHeaders() {
                return this.headers;
            }

            public final String getId() {
                return this.id;
            }

            public final String getLensId() {
                return this.lensId;
            }

            public final Method getMethod() {
                return this.method;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return (((((((this.lensId.hashCode() * 31) + this.url.hashCode()) * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31) + Arrays.hashCode(this.body);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append("HttpRequest(url='");
                sb.append(this.url);
                sb.append("', method='");
                sb.append(this.method);
                sb.append("', headers=");
                sb.append(this.headers);
                sb.append(", body=byte[");
                byte[] bArr = this.body;
                sb.append(bArr != null ? Integer.valueOf(bArr.length) : null);
                sb.append("])");
                return sb.toString();
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Response;", Utils.Str.EMPTY_STRING, "request", "Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request;", "code", Utils.Str.EMPTY_STRING, "headers", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "body", Utils.Str.EMPTY_STRING, "(Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request;ILjava/util/Map;[B)V", "getBody", "()[B", "getCode", "()I", "getHeaders", "()Ljava/util/Map;", "getRequest", "()Lcom/snap/camerakit/lenses/LensesComponent$HttpHandler$Request;", "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Response {
            private final byte[] body;
            private final int code;
            private final Map<String, String> headers;
            private final Request request;

            public Response(Request request, int i, Map<String, String> map, byte[] bArr) {
                this.request = request;
                this.code = i;
                this.headers = map;
                this.body = bArr;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Response.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                Response response = (Response) other;
                return Objects.equals(this.request, response.request) && this.code == response.code && Objects.equals(this.headers, response.headers) && Arrays.equals(this.body, response.body);
            }

            public final byte[] getBody() {
                return this.body;
            }

            public final int getCode() {
                return this.code;
            }

            public final Map<String, String> getHeaders() {
                return this.headers;
            }

            public final Request getRequest() {
                return this.request;
            }

            public int hashCode() {
                return (((((this.request.hashCode() * 31) + this.code) * 31) + this.headers.hashCode()) * 31) + Arrays.hashCode(this.body);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append("HttpResponse(status=");
                sb.append(this.code);
                sb.append(", headers=");
                sb.append(this.headers);
                sb.append(", body=byte[");
                byte[] bArr = this.body;
                sb.append(bArr != null ? Integer.valueOf(bArr.length) : null);
                sb.append("])");
                return sb.toString();
            }
        }

        void apply(Request request, Consumer<Response> onResponse);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\bf\u0018\u0000 %2\u00020\u0001:\u0005%&'()R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\tR\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00188&X§\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0012R\u001e\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\"X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens;", Utils.Str.EMPTY_STRING, "facingPreference", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Facing;", "getFacingPreference", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens$Facing;", "groupId", Utils.Str.EMPTY_STRING, "getGroupId", "()Ljava/lang/String;", "iconUri", "getIconUri$annotations", "()V", "getIconUri", "icons", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image;", "getIcons", "()Ljava/util/Set;", "id", "getId", "name", "getName", "preview", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Preview;", "getPreview$annotations", "getPreview", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens$Preview;", "previews", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media;", "getPreviews", "snapcodes", "getSnapcodes", "vendorData", Utils.Str.EMPTY_STRING, "getVendorData", "()Ljava/util/Map;", "Companion", "Facing", "LaunchData", "Media", "Preview", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Lens {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Companion;", Utils.Str.EMPTY_STRING, "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class DefaultImpls {
            @Deprecated(message = "Use the icons member field which provides access to all available icon media formats. Note that the PNG icon resources are deprecated, the WebP icon resources are recommended due to their smaller binary size.", replaceWith = @ReplaceWith(expression = "icons.find { it is LensesComponent.Lens.Media.Image.Png }?.uri", imports = {}))
            public static /* synthetic */ void getIconUri$annotations() {
            }

            @Deprecated(message = "Use the previews member field which provides access to all available preview media formats.", replaceWith = @ReplaceWith(expression = "previews.find { it is LensesComponent.Lens.Media.Image.Webp }?.let { LensesComponent.Lens.Preview.Image(it.uri) }", imports = {}))
            public static /* synthetic */ void getPreview$annotations() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Facing;", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;I)V", "FRONT", "BACK", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public enum Facing {
            FRONT,
            BACK
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000 \u00032\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;", Utils.Str.EMPTY_STRING, "Builder", "Companion", "Empty", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface LaunchData {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = Companion.$$INSTANCE;

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0018\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J)\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\"\u00020\bH&¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J)\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\n\"\u00020\u0006H&¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData$Builder;", Utils.Str.EMPTY_STRING, "build", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;", "putNumber", "key", Utils.Str.EMPTY_STRING, "value", Utils.Str.EMPTY_STRING, "putNumbers", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;[Ljava/lang/Number;)Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData$Builder;", "putString", "putStrings", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData$Builder;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public interface Builder {
                LaunchData build();

                Builder putNumber(String key, Number value);

                Builder putNumbers(String key, Number... value);

                Builder putString(String key, String value);

                Builder putStrings(String key, String... value);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData$Companion;", Utils.Str.EMPTY_STRING, "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Companion {
                static final /* synthetic */ Companion $$INSTANCE = new Companion();

                private Companion() {
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData$Empty;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Empty implements LaunchData {
                public static final Empty INSTANCE = new Empty();

                private Empty() {
                }

                public String toString() {
                    return "Empty";
                }
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media;", Utils.Str.EMPTY_STRING, "uri", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "DeepLink", "Image", "Sequence", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$DeepLink;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Sequence;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Media {
            private final String uri;

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$DeepLink;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media;", "uri", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class DeepLink extends Media {
                private final String uri;

                public DeepLink(String str) {
                    super(str, null);
                    this.uri = str;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return DeepLink.class.equals(other != null ? other.getClass() : null) && Objects.equals(getUri(), ((DeepLink) other).getUri());
                }

                @Override // com.snap.camerakit.lenses.LensesComponent.Lens.Media
                public String getUri() {
                    return this.uri;
                }

                public int hashCode() {
                    return getUri().hashCode();
                }

                public String toString() {
                    return "DeepLink(uri='" + getUri() + "')";
                }
            }

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0005\u0006B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media;", "uri", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;)V", "Png", "Webp", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image$Png;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image$Webp;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Image extends Media {

                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image$Png;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image;", "uri", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Png extends Image {
                    private final String uri;

                    public Png(String str) {
                        super(str, null);
                        this.uri = str;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return Png.class.equals(other != null ? other.getClass() : null) && Objects.equals(getUri(), ((Png) other).getUri());
                    }

                    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.Media
                    public String getUri() {
                        return this.uri;
                    }

                    public int hashCode() {
                        return getUri().hashCode();
                    }

                    public String toString() {
                        return "Png(uri='" + getUri() + "')";
                    }
                }

                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image$Webp;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image;", "uri", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Webp extends Image {
                    private final String uri;

                    public Webp(String str) {
                        super(str, null);
                        this.uri = str;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return Webp.class.equals(other != null ? other.getClass() : null) && Objects.equals(getUri(), ((Webp) other).getUri());
                    }

                    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.Media
                    public String getUri() {
                        return this.uri;
                    }

                    public int hashCode() {
                        return getUri().hashCode();
                    }

                    public String toString() {
                        return "Webp(uri='" + getUri() + "')";
                    }
                }

                public /* synthetic */ Image(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                private Image(String str) {
                    super(str, null);
                }
            }

            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001\nB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u0082\u0001\u0001\u000b¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Sequence;", "T", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media;", "uri", Utils.Str.EMPTY_STRING, "values", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/util/Collection;)V", "getValues", "()Ljava/util/Collection;", "Webp", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Sequence$Webp;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Sequence<T extends Media> extends Media {
                private final Collection<T> values;

                /* JADX INFO: renamed from: com.snap.camerakit.lenses.LensesComponent$Lens$Media$Sequence$Webp, reason: from toString */
                @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Sequence$Webp;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Sequence;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Media$Image$Webp;", "uri", Utils.Str.EMPTY_STRING, "values", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/util/Collection;)V", "getValues", "()Ljava/util/Collection;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class WebP extends Sequence<Image.Webp> {
                    private final Collection<Image.Webp> values;

                    public WebP(String str, Collection<Image.Webp> collection) {
                        super(str, collection, null);
                        this.values = collection;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return WebP.class.equals(other != null ? other.getClass() : null) && Objects.equals(getValues(), ((WebP) other).getValues());
                    }

                    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.Media.Sequence
                    public Collection<Image.Webp> getValues() {
                        return this.values;
                    }

                    public int hashCode() {
                        return getValues().hashCode();
                    }

                    public String toString() {
                        return "WebP(values='" + getValues() + "')";
                    }
                }

                public /* synthetic */ Sequence(String str, Collection collection, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, collection);
                }

                public Collection<T> getValues() {
                    return this.values;
                }

                /* JADX WARN: Multi-variable type inference failed */
                private Sequence(String str, Collection<? extends T> collection) {
                    super(str, null);
                    this.values = collection;
                }
            }

            public /* synthetic */ Media(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public String getUri() {
                return this.uri;
            }

            private Media(String str) {
                this.uri = str;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Preview;", Utils.Str.EMPTY_STRING, "()V", "Image", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Preview$Image;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        @Deprecated(message = "Replaced by LensesComponent.Lens.Media which represents all available formats. To be removed in 1.19.0.")
        public static abstract class Preview {

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Lens$Preview$Image;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$Preview;", "uri", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Image extends Preview {
                private final String uri;

                public Image(String str) {
                    super(null);
                    this.uri = str;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return Image.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.uri, ((Image) other).uri);
                }

                public final String getUri() {
                    return this.uri;
                }

                public int hashCode() {
                    return this.uri.hashCode();
                }

                public String toString() {
                    return "Image(uri='" + this.uri + "')";
                }
            }

            public /* synthetic */ Preview(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Preview() {
            }
        }

        Facing getFacingPreference();

        String getGroupId();

        String getIconUri();

        Set<Media.Image> getIcons();

        String getId();

        String getName();

        Preview getPreview();

        Set<Media> getPreviews();

        Set<Media> getSnapcodes();

        Map<String, String> getVendorData();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$LoadingOverlay;", Utils.Str.EMPTY_STRING, "Configuration", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface LoadingOverlay {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$LoadingOverlay$Configuration;", Utils.Str.EMPTY_STRING, "enabled", Utils.Str.EMPTY_STRING, "getEnabled", "()Z", "setEnabled", "(Z)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {
            boolean getEnabled();

            void setEnabled(boolean z);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker;", Utils.Str.EMPTY_STRING, "Configuration", "View", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface MediaPicker {

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$Configuration;", Utils.Str.EMPTY_STRING, "enabled", Utils.Str.EMPTY_STRING, "getEnabled", "()Z", "setEnabled", "(Z)V", "view", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View;", "getView", "()Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View;", "setView", "(Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View;)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {
            boolean getEnabled();

            View getView();

            void setEnabled(boolean z);

            void setView(View view);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0007\b\tJ\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H'¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View;", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model;", "observe", "Ljava/io/Closeable;", "onEvent", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event;", "Event", "Item", "Model", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface View extends Consumer<Model> {

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event;", Utils.Str.EMPTY_STRING, "()V", "ItemSelected", "LastItemVisible", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event$ItemSelected;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event$LastItemVisible;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Event {

                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event$ItemSelected;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event;", "item", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;", "(Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;)V", "getItem", "()Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class ItemSelected extends Event {
                    private final Item item;

                    public ItemSelected(Item item) {
                        super(null);
                        this.item = item;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return ItemSelected.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.item, ((ItemSelected) other).item);
                    }

                    public final Item getItem() {
                        return this.item;
                    }

                    public int hashCode() {
                        return this.item.hashCode();
                    }

                    public String toString() {
                        return "MediaPicker.View.Event.ItemSelected(item=" + this.item + ')';
                    }
                }

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event$LastItemVisible;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Event;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class LastItemVisible extends Event {
                    public static final LastItemVisible INSTANCE = new LastItemVisible();

                    private LastItemVisible() {
                        super(null);
                    }

                    public String toString() {
                        return "MediaPicker.View.Event.LastItemVisible";
                    }
                }

                public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Event() {
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;", Utils.Str.EMPTY_STRING, "()V", "Loading", "Media", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item$Loading;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item$Media;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Item {

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item$Loading;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Loading extends Item {
                    public static final Loading INSTANCE = new Loading();

                    private Loading() {
                        super(null);
                    }

                    public String toString() {
                        return "MediaPicker.View.Item.Loading";
                    }
                }

                @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item$Media;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;", "id", Utils.Str.EMPTY_STRING, "iconUri", "cropRect", "Landroid/graphics/RectF;", "label", "selected", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/RectF;Ljava/lang/String;Z)V", "getCropRect", "()Landroid/graphics/RectF;", "getIconUri", "()Ljava/lang/String;", "getId", "getLabel", "getSelected", "()Z", "equals", "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Media extends Item {
                    private final RectF cropRect;
                    private final String iconUri;
                    private final String id;
                    private final String label;
                    private final boolean selected;

                    public Media(String str, String str2, RectF rectF, String str3, boolean z) {
                        super(null);
                        this.id = str;
                        this.iconUri = str2;
                        this.cropRect = rectF;
                        this.label = str3;
                        this.selected = z;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!Media.class.equals(other != null ? other.getClass() : null)) {
                            return false;
                        }
                        Media media = (Media) other;
                        return Objects.equals(this.id, media.id) && Objects.equals(this.iconUri, media.iconUri) && this.selected == media.selected && Objects.equals(this.cropRect, media.cropRect) && Objects.equals(this.label, media.label);
                    }

                    public final RectF getCropRect() {
                        return this.cropRect;
                    }

                    public final String getIconUri() {
                        return this.iconUri;
                    }

                    public final String getId() {
                        return this.id;
                    }

                    public final String getLabel() {
                        return this.label;
                    }

                    public final boolean getSelected() {
                        return this.selected;
                    }

                    public int hashCode() {
                        int iHashCode = this.id.hashCode();
                        String str = this.iconUri;
                        if (str != null) {
                            iHashCode = (iHashCode * 31) + str.hashCode();
                        }
                        if (this.selected) {
                            iHashCode = (iHashCode * 31) + 1;
                        }
                        RectF rectF = this.cropRect;
                        if (rectF != null) {
                            iHashCode = (iHashCode * 31) + rectF.hashCode();
                        }
                        return (iHashCode * 31) + this.label.hashCode();
                    }

                    public String toString() {
                        return "MediaPicker.View.Item.Media(id=" + this.id + ", iconUri=" + this.iconUri + ", selected=" + this.selected + ", cropRect=" + this.cropRect + ", label=" + this.label + ')';
                    }
                }

                public /* synthetic */ Item(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Item() {
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model;", Utils.Str.EMPTY_STRING, "()V", "Hidden", "Visible", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model$Hidden;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model$Visible;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static abstract class Model {

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model$Hidden;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Hidden extends Model {
                    public static final Hidden INSTANCE = new Hidden();

                    private Hidden() {
                        super(null);
                    }

                    public String toString() {
                        return "MediaPicker.View.Model.Hidden";
                    }
                }

                @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model$Visible;", "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Model;", "items", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/lenses/LensesComponent$MediaPicker$View$Item;", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
                public static final class Visible extends Model {
                    private final List<Item> items;

                    /* JADX WARN: Multi-variable type inference failed */
                    public Visible(List<? extends Item> list) {
                        super(null);
                        this.items = list;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return Visible.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.items, ((Visible) other).items);
                    }

                    public final List<Item> getItems() {
                        return this.items;
                    }

                    public int hashCode() {
                        return this.items.hashCode();
                    }

                    public String toString() {
                        return "MediaPicker.View.Model.Visible(items=" + this.items + ')';
                    }
                }

                public /* synthetic */ Model(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Model() {
                }
            }

            /* synthetic */ void accept(Object obj);

            Closeable observe(Consumer<Event> onEvent);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent;", "()V", "close", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Noop implements LensesComponent {
        public static final Noop INSTANCE = new Noop();

        private Noop() {
        }

        @Override // com.snap.camerakit.lenses.LensesComponent, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // com.snap.camerakit.lenses.LensesComponent
        public Audio getAudio() {
            return DefaultImpls.getAudio(this);
        }

        @Override // com.snap.camerakit.lenses.LensesComponent
        public Carousel getCarousel() {
            return DefaultImpls.getCarousel(this);
        }

        @Override // com.snap.camerakit.lenses.LensesComponent
        public Preferences getPreferences() {
            return DefaultImpls.getPreferences(this);
        }

        @Override // com.snap.camerakit.lenses.LensesComponent
        public Prefetcher getPrefetcher() {
            return DefaultImpls.getPrefetcher(this);
        }

        @Override // com.snap.camerakit.lenses.LensesComponent
        public Processor getProcessor() {
            return DefaultImpls.getProcessor(this);
        }

        @Override // com.snap.camerakit.lenses.LensesComponent
        public Repository getRepository() {
            return DefaultImpls.getRepository(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Preferences;", Utils.Str.EMPTY_STRING, "clear", Utils.Str.EMPTY_STRING, "callback", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "Noop", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Preferences {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void clear$default(Preferences preferences, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clear");
                }
                if ((i & 1) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.f
                        public final void accept(Object obj2) {
                            LensesComponent.Preferences.DefaultImpls.clear$lambda$0((Boolean) obj2);
                        }
                    };
                }
                preferences.clear(consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void clear$lambda$0(Boolean bool) {
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Preferences$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$Preferences;", "()V", "clear", Utils.Str.EMPTY_STRING, "callback", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements Preferences {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Preferences
            public void clear(Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }
        }

        void clear(Consumer<Boolean> callback);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\r\u000eJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'J&\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H'¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher;", Utils.Str.EMPTY_STRING, "observe", "Ljava/io/Closeable;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "callback", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher$Status;", "run", "lenses", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "Noop", "Status", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Prefetcher {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Closeable observe$default(Prefetcher prefetcher, Lens lens, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observe");
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.g
                        public final void accept(Object obj2) {
                            LensesComponent.Prefetcher.DefaultImpls.observe$lambda$1((LensesComponent.Prefetcher.Status) obj2);
                        }
                    };
                }
                return prefetcher.observe(lens, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void observe$lambda$1(Status status) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Closeable run$default(Prefetcher prefetcher, List list, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: run");
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.h
                        public final void accept(Object obj2) {
                            LensesComponent.Prefetcher.DefaultImpls.run$lambda$0((Boolean) obj2);
                        }
                    };
                }
                return prefetcher.run(list, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void run$lambda$0(Boolean bool) {
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J$\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher;", "()V", "observe", "Ljava/io/Closeable;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "callback", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher$Status;", "run", "lenses", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements Prefetcher {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void observe$lambda$1() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void run$lambda$0() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Prefetcher
            public Closeable observe(Lens lens, Consumer<Status> callback) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.j
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Prefetcher.Noop.observe$lambda$1();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Prefetcher
            public Closeable run(List<? extends Lens> lenses, Consumer<Boolean> callback) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.i
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Prefetcher.Noop.run$lambda$0();
                    }
                };
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Prefetcher$Status;", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;I)V", "UNLOADED", "LOADING", "LOADED", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public enum Status {
            UNLOADED,
            LOADING,
            LOADED
        }

        Closeable observe(Lens lens, Consumer<Status> callback);

        Closeable run(List<? extends Lens> lenses, Consumer<Boolean> callback);
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0005\u001b\u001c\u001d\u001e\u001fJ'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u0011J;\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\r\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\f2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\tH'¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor;", "Lcom/snap/camerakit/ImageProcessor;", "Lcom/snap/camerakit/a;", "Lcom/snap/camerakit/h;", "Lcom/snap/camerakit/d;", "Lcom/snap/camerakit/f;", "Lcom/snap/camerakit/e;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "lens", "Lcom/snap/camerakit/common/Consumer;", Utils.Str.EMPTY_STRING, "callback", Utils.Str.EMPTY_STRING, "apply", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;Lcom/snap/camerakit/common/Consumer;)V", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;", "launchData", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;Lcom/snap/camerakit/common/Consumer;)V", "reset", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;ZLcom/snap/camerakit/common/Consumer;)V", "clear", "(Lcom/snap/camerakit/common/Consumer;)V", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", "onEvent", "Ljava/io/Closeable;", "observe", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "Configuration", "Event", "Failure", "InputFrameRotationBehavior", "Noop", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Processor extends ImageProcessor, com.snap.camerakit.a, com.snap.camerakit.h, com.snap.camerakit.d, com.snap.camerakit.f, com.snap.camerakit.e {

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\u0012\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Configuration;", Utils.Str.EMPTY_STRING, "inputFrameRotationBehavior", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$InputFrameRotationBehavior;", "getInputFrameRotationBehavior", "()Lcom/snap/camerakit/lenses/LensesComponent$Processor$InputFrameRotationBehavior;", "setInputFrameRotationBehavior", "(Lcom/snap/camerakit/lenses/LensesComponent$Processor$InputFrameRotationBehavior;)V", "useDeviceOrientationForFaceDetection", Utils.Str.EMPTY_STRING, "getUseDeviceOrientationForFaceDetection$annotations", "()V", "getUseDeviceOrientationForFaceDetection", "()Z", "setUseDeviceOrientationForFaceDetection", "(Z)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Configuration {

            @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class DefaultImpls {
                public static /* synthetic */ void getUseDeviceOrientationForFaceDetection$annotations() {
                }
            }

            InputFrameRotationBehavior getInputFrameRotationBehavior();

            boolean getUseDeviceOrientationForFaceDetection();

            void setInputFrameRotationBehavior(InputFrameRotationBehavior inputFrameRotationBehavior);

            void setUseDeviceOrientationForFaceDetection(boolean z);
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class DefaultImpls {
            public static void apply(Processor processor, Lens lens, Consumer<Boolean> consumer) {
                processor.apply(lens, Lens.LaunchData.Empty.INSTANCE, consumer);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void apply$default(Processor processor, Lens lens, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
                }
                if ((i & 2) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.l
                        public final void accept(Object obj2) {
                            LensesComponent.Processor.DefaultImpls.apply$lambda$0((Boolean) obj2);
                        }
                    };
                }
                processor.apply(lens, consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void apply$lambda$0(Boolean bool) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void apply$lambda$1(Boolean bool) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void apply$lambda$2(Boolean bool) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void clear$default(Processor processor, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clear");
                }
                if ((i & 1) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.n
                        public final void accept(Object obj2) {
                            LensesComponent.Processor.DefaultImpls.clear$lambda$3((Boolean) obj2);
                        }
                    };
                }
                processor.clear(consumer);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void clear$lambda$3(Boolean bool) {
            }

            public static Closeable connectInput(Processor processor, ImageProcessor.Input input, Set<? extends ImageProcessor.Input.d> set) {
                return ImageProcessor.a.a(processor, input, set);
            }

            public static Closeable connectOutput(Processor processor, ImageProcessor.c cVar, Set<? extends ImageProcessor.c.e> set) {
                return ImageProcessor.a.b(processor, cVar, set);
            }

            public static void apply(Processor processor, Lens lens, Lens.LaunchData launchData, Consumer<Boolean> consumer) {
                processor.apply(lens, launchData, false, consumer);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void apply$default(Processor processor, Lens lens, Lens.LaunchData launchData, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
                }
                if ((i & 2) != 0) {
                    launchData = Lens.LaunchData.Empty.INSTANCE;
                }
                if ((i & 4) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.k
                        public final void accept(Object obj2) {
                            LensesComponent.Processor.DefaultImpls.apply$lambda$1((Boolean) obj2);
                        }
                    };
                }
                processor.apply(lens, launchData, consumer);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void apply$default(Processor processor, Lens lens, Lens.LaunchData launchData, boolean z, Consumer consumer, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
                }
                if ((i & 2) != 0) {
                    launchData = Lens.LaunchData.Empty.INSTANCE;
                }
                if ((i & 4) != 0) {
                    z = false;
                }
                if ((i & 8) != 0) {
                    consumer = new Consumer() { // from class: com.snap.camerakit.lenses.m
                        public final void accept(Object obj2) {
                            LensesComponent.Processor.DefaultImpls.apply$lambda$2((Boolean) obj2);
                        }
                    };
                }
                processor.apply(lens, launchData, z, consumer);
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", Utils.Str.EMPTY_STRING, "()V", "Applied", "FirstFrameProcessed", "Idle", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$Applied;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$FirstFrameProcessed;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$Idle;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Event {

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$Applied;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;)V", "getLens", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Applied extends Event {
                private final Lens lens;

                public Applied(Lens lens) {
                    super(null);
                    this.lens = lens;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return Applied.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.lens, ((Applied) other).lens);
                }

                public final Lens getLens() {
                    return this.lens;
                }

                public int hashCode() {
                    return this.lens.hashCode();
                }

                public String toString() {
                    return "Applied(lens=" + this.lens + ')';
                }
            }

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$FirstFrameProcessed;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;)V", "getLens", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class FirstFrameProcessed extends Event {
                private final Lens lens;

                public FirstFrameProcessed(Lens lens) {
                    super(null);
                    this.lens = lens;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return FirstFrameProcessed.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.lens, ((FirstFrameProcessed) other).lens);
                }

                public final Lens getLens() {
                    return this.lens;
                }

                public int hashCode() {
                    return this.lens.hashCode();
                }

                public String toString() {
                    return "FirstFrameProcessed(lens=" + this.lens + ')';
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$Idle;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Idle extends Event {
                public static final Idle INSTANCE = new Idle();

                private Idle() {
                    super(null);
                }

                public String toString() {
                    return "Idle";
                }
            }

            public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Event() {
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\b\t\nB\u001f\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", Utils.Str.EMPTY_STRING, "cause", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Internal", "Lens", "LibraryLoading", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure$Internal;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure$Lens;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure$LibraryLoading;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Failure extends RuntimeException {

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure$Internal;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure;", "cause", Utils.Str.EMPTY_STRING, "(Ljava/lang/Throwable;)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Internal extends Failure {
                /* JADX WARN: Multi-variable type inference failed */
                public Internal() {
                    this(null, 1, 0 == true ? 1 : 0);
                }

                public Internal(Throwable th) {
                    super("Internal error while running lens processor", th, null);
                }

                public /* synthetic */ Internal(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : th);
                }
            }

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure$Lens;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure;", "id", Utils.Str.EMPTY_STRING, "cause", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getId", "()Ljava/lang/String;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Lens extends Failure {
                private final String id;

                public /* synthetic */ Lens(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i & 2) != 0 ? null : th);
                }

                public final String getId() {
                    return this.id;
                }

                public Lens(String str, Throwable th) {
                    super("Failure while processing lens with id: [" + str + ']', th, null);
                    this.id = str;
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure$LibraryLoading;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Failure;", "cause", Utils.Str.EMPTY_STRING, "(Ljava/lang/Throwable;)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class LibraryLoading extends Failure {
                /* JADX WARN: Multi-variable type inference failed */
                public LibraryLoading() {
                    this(null, 1, 0 == true ? 1 : 0);
                }

                public LibraryLoading(Throwable th) {
                    super("Failure while loading libraries", th, null);
                }

                public /* synthetic */ LibraryLoading(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : th);
                }
            }

            public /* synthetic */ Failure(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, th);
            }

            public /* synthetic */ Failure(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : th, null);
            }

            private Failure(String str, Throwable th) {
                super(str, th);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$InputFrameRotationBehavior;", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;I)V", "ASSUME_PORTRAIT_ORIENTATION", "USE_SCREEN_ORIENTATION", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public enum InputFrameRotationBehavior {
            ASSUME_PORTRAIT_ORIENTATION,
            USE_SCREEN_ORIENTATION
        }

        @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020 H\u0016¢\u0006\u0004\b\u0018\u0010!J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\"H\u0016¢\u0006\u0004\b\u0018\u0010#J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J#\u0010+\u001a\u00020\u00132\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0\nH\u0016¢\u0006\u0004\b+\u0010\u0015¨\u0006,"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Processor$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor;", "<init>", "()V", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;", "launchData", Utils.Str.EMPTY_STRING, "reset", "Lcom/snap/camerakit/common/Consumer;", "callback", Utils.Str.EMPTY_STRING, "apply", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;Lcom/snap/camerakit/lenses/LensesComponent$Lens$LaunchData;ZLcom/snap/camerakit/common/Consumer;)V", "clear", "(Lcom/snap/camerakit/common/Consumer;)V", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", "onEvent", "Ljava/io/Closeable;", "observe", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "Lcom/snap/camerakit/ImageProcessor$Input;", "input", "connectInput", "(Lcom/snap/camerakit/ImageProcessor$Input;)Ljava/io/Closeable;", "Lcom/snap/camerakit/a$a;", "(Lcom/snap/camerakit/a$a;)Ljava/io/Closeable;", "Lcom/snap/camerakit/h$a;", "(Lcom/snap/camerakit/h$a;)Ljava/io/Closeable;", "Lcom/snap/camerakit/d$a;", "(Lcom/snap/camerakit/d$a;)Ljava/io/Closeable;", "Lcom/snap/camerakit/f$a;", "(Lcom/snap/camerakit/f$a;)Ljava/io/Closeable;", "Lcom/snap/camerakit/e$a;", "(Lcom/snap/camerakit/e$a;)Ljava/io/Closeable;", "Lcom/snap/camerakit/ImageProcessor$c;", "output", "connectOutput", "(Lcom/snap/camerakit/ImageProcessor$c;)Ljava/io/Closeable;", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/ImageProcessor$Input$b;", "onCapabilitiesRequested", "observeRequiredCapabilities", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements Processor {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectInput$lambda$1() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectInput$lambda$2() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectInput$lambda$3() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectInput$lambda$4() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectInput$lambda$5() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectInput$lambda$6() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void connectOutput$lambda$7() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void observe$lambda$0() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void observeRequiredCapabilities$lambda$8() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public void apply(Lens lens, Consumer<Boolean> consumer) {
                DefaultImpls.apply(this, lens, consumer);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public void clear(Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(com.snap.camerakit.a.a input) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.u
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectInput$lambda$2();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectOutput(ImageProcessor.c output) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.q
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectOutput$lambda$7();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable observe(Consumer<Event> onEvent) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.v
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.observe$lambda$0();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable observeRequiredCapabilities(Consumer<Set<ImageProcessor.Input.b>> onCapabilitiesRequested) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.s
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.observeRequiredCapabilities$lambda$8();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public void apply(Lens lens, Lens.LaunchData launchData, Consumer<Boolean> consumer) {
                DefaultImpls.apply(this, lens, launchData, consumer);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(ImageProcessor.Input input) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.w
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectInput$lambda$1();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectOutput(ImageProcessor.c cVar, Set<? extends ImageProcessor.c.e> set) {
                return DefaultImpls.connectOutput(this, cVar, set);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public void apply(Lens lens, Lens.LaunchData launchData, boolean reset, Consumer<Boolean> callback) {
                callback.accept(Boolean.FALSE);
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(com.snap.camerakit.d.a input) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.p
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectInput$lambda$4();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(com.snap.camerakit.e.a input) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.o
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectInput$lambda$6();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(com.snap.camerakit.f.a input) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.t
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectInput$lambda$5();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(com.snap.camerakit.h.a input) {
                return new Closeable() { // from class: com.snap.camerakit.lenses.r
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Processor.Noop.connectInput$lambda$3();
                    }
                };
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Processor
            public Closeable connectInput(ImageProcessor.Input input, Set<? extends ImageProcessor.Input.d> set) {
                return DefaultImpls.connectInput(this, input, set);
            }
        }

        void apply(Lens lens, Consumer<Boolean> callback);

        void apply(Lens lens, Lens.LaunchData launchData, Consumer<Boolean> callback);

        void apply(Lens lens, Lens.LaunchData launchData, boolean reset, Consumer<Boolean> callback);

        void clear(Consumer<Boolean> callback);

        /* synthetic */ Closeable connectInput(ImageProcessor.Input input);

        /* synthetic */ Closeable connectInput(ImageProcessor.Input input, Set set);

        /* synthetic */ Closeable connectInput(com.snap.camerakit.a.a aVar);

        /* synthetic */ Closeable connectInput(com.snap.camerakit.d.a aVar);

        /* synthetic */ Closeable connectInput(com.snap.camerakit.e.a aVar);

        /* synthetic */ Closeable connectInput(com.snap.camerakit.f.a aVar);

        /* synthetic */ Closeable connectInput(com.snap.camerakit.h.a aVar);

        /* synthetic */ Closeable connectOutput(ImageProcessor.c cVar);

        /* synthetic */ Closeable connectOutput(ImageProcessor.c cVar, Set set);

        Closeable observe(Consumer<Event> onEvent);

        /* synthetic */ Closeable observeRequiredCapabilities(Consumer consumer);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \f2\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010J\b\u0010\u0002\u001a\u00020\u0003H&J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u0011"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService;", "Ljava/io/Closeable;", "close", Utils.Str.EMPTY_STRING, "process", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call;", "request", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Request;", "onResponse", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response;", "Call", "Companion", "Factory", "Noop", "Request", "Response", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface RemoteApiService extends Closeable {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call;", Utils.Str.EMPTY_STRING, "()V", "Answered", "Ignored", "Ongoing", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call$Answered;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call$Ignored;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call$Ongoing;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Call {

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call$Answered;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Answered extends Call {
                public static final Answered INSTANCE = new Answered();

                private Answered() {
                    super(null);
                }

                public String toString() {
                    return "Answered";
                }
            }

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call$Ignored;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Ignored extends Call {
                public static final Ignored INSTANCE = new Ignored();

                private Ignored() {
                    super(null);
                }

                public String toString() {
                    return "Ignored";
                }
            }

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0001J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call$Ongoing;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call;", "Ljava/io/Closeable;", "closeable", "(Ljava/io/Closeable;)V", "getCloseable", "()Ljava/io/Closeable;", "close", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Ongoing extends Call implements Closeable {
                private final Closeable closeable;

                public Ongoing(Closeable closeable) {
                    super(null);
                    this.closeable = closeable;
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    this.closeable.close();
                }

                public final Closeable getCloseable() {
                    return this.closeable;
                }

                public String toString() {
                    return "Ongoing(closeable=" + this.closeable + ')';
                }
            }

            public /* synthetic */ Call(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Call() {
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Companion;", Utils.Str.EMPTY_STRING, "()V", "BYTES_CONTENT_TO_STRING_MAX_SIZE", Utils.Str.EMPTY_STRING, "safeContentToString", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final int BYTES_CONTENT_TO_STRING_MAX_SIZE = 2048;

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final String safeContentToString(byte[] bArr) {
                if (bArr.length <= BYTES_CONTENT_TO_STRING_MAX_SIZE) {
                    return Arrays.toString(bArr);
                }
                return "{byte[" + bArr.length + "]}";
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Factory;", Utils.Str.EMPTY_STRING, "supportedApiSpecIds", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "getSupportedApiSpecIds", "()Ljava/util/Set;", "createFor", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "Noop", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public interface Factory {

            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Factory$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Factory;", "()V", "supportedApiSpecIds", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "getSupportedApiSpecIds", "()Ljava/util/Set;", "createFor", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Noop implements Factory {
                public static final Noop INSTANCE = new Noop();
                private static final Set<String> supportedApiSpecIds = SetsKt.emptySet();

                private Noop() {
                }

                @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService.Factory
                public RemoteApiService createFor(Lens lens) {
                    return Noop.INSTANCE;
                }

                @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService.Factory
                public Set<String> getSupportedApiSpecIds() {
                    return supportedApiSpecIds;
                }
            }

            RemoteApiService createFor(Lens lens);

            Set<String> getSupportedApiSpecIds();
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService;", "()V", "close", Utils.Str.EMPTY_STRING, "process", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Call;", "request", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Request;", "onResponse", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements RemoteApiService {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService
            public Call process(Request request, Consumer<Response> onResponse) {
                return Call.Ignored.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Request;", Utils.Str.EMPTY_STRING, "id", Utils.Str.EMPTY_STRING, "apiSpecId", "endpointId", "parameters", Utils.Str.EMPTY_STRING, "body", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V", "getApiSpecId", "()Ljava/lang/String;", "getBody", "()[B", "getEndpointId", "getId", "getParameters", "()Ljava/util/Map;", "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Request {
            private final String apiSpecId;
            private final byte[] body;
            private final String endpointId;
            private final String id;
            private final Map<String, String> parameters;

            public Request(String str, String str2, String str3, Map<String, String> map, byte[] bArr) {
                this.id = str;
                this.apiSpecId = str2;
                this.endpointId = str3;
                this.parameters = map;
                this.body = bArr;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Request.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                Request request = (Request) other;
                return Objects.equals(this.id, request.id) && Objects.equals(this.apiSpecId, request.apiSpecId) && Objects.equals(this.endpointId, request.endpointId) && Objects.equals(this.parameters, request.parameters) && Arrays.equals(this.body, request.body);
            }

            public final String getApiSpecId() {
                return this.apiSpecId;
            }

            public final byte[] getBody() {
                return this.body;
            }

            public final String getEndpointId() {
                return this.endpointId;
            }

            public final String getId() {
                return this.id;
            }

            public final Map<String, String> getParameters() {
                return this.parameters;
            }

            public int hashCode() {
                return (((((((this.id.hashCode() * 31) + this.apiSpecId.hashCode()) * 31) + this.endpointId.hashCode()) * 31) + this.parameters.hashCode()) * 31) + Arrays.hashCode(this.body);
            }

            public String toString() {
                return "Request(id='" + this.id + "', apiSpecId='" + this.apiSpecId + "', endpointId='" + this.endpointId + "', parameters=" + this.parameters + ", body=" + RemoteApiService.INSTANCE.safeContentToString(this.body) + ')';
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response;", Utils.Str.EMPTY_STRING, "request", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Request;", "status", "Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response$Status;", "metadata", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "body", Utils.Str.EMPTY_STRING, "(Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Request;Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response$Status;Ljava/util/Map;[B)V", "getBody", "()[B", "getMetadata", "()Ljava/util/Map;", "getRequest", "()Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Request;", "getStatus", "()Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response$Status;", "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", Utils.Str.EMPTY_STRING, "toString", "Status", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Response {
            private final byte[] body;
            private final Map<String, String> metadata;
            private final Request request;
            private final Status status;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$RemoteApiService$Response$Status;", Utils.Str.EMPTY_STRING, "(Ljava/lang/String;I)V", "SUCCESS", "REDIRECTED", "BAD_REQUEST", "ACCESS_DENIED", "NOT_FOUND", "TIMEOUT", "REQUEST_TOO_LARGE", "INTERNAL_SERVICE_ERROR", "CANCELLED", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public enum Status {
                SUCCESS,
                REDIRECTED,
                BAD_REQUEST,
                ACCESS_DENIED,
                NOT_FOUND,
                TIMEOUT,
                REQUEST_TOO_LARGE,
                INTERNAL_SERVICE_ERROR,
                CANCELLED
            }

            public Response(Request request, Status status, Map<String, String> map, byte[] bArr) {
                this.request = request;
                this.status = status;
                this.metadata = map;
                this.body = bArr;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Response.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                Response response = (Response) other;
                return Objects.equals(this.request, response.request) && Objects.equals(this.status, response.status) && Objects.equals(this.metadata, response.metadata) && Arrays.equals(this.body, response.body);
            }

            public final byte[] getBody() {
                return this.body;
            }

            public final Map<String, String> getMetadata() {
                return this.metadata;
            }

            public final Request getRequest() {
                return this.request;
            }

            public final Status getStatus() {
                return this.status;
            }

            public int hashCode() {
                return (((((this.request.hashCode() * 31) + this.status.hashCode()) * 31) + this.metadata.hashCode()) * 31) + Arrays.hashCode(this.body);
            }

            public String toString() {
                return "Response(request=" + this.request + ", status=" + this.status + ", metadata=" + this.metadata + ", body=" + RemoteApiService.INSTANCE.safeContentToString(this.body) + ')';
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        void close();

        Call process(Request request, Consumer<Response> onResponse);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u000b\f\rJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository;", Utils.Str.EMPTY_STRING, "get", Utils.Str.EMPTY_STRING, "queryCriteria", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria;", "onResult", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;", "observe", "Ljava/io/Closeable;", "Noop", "QueryCriteria", "Result", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface Repository {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$Noop;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository;", "()V", "get", Utils.Str.EMPTY_STRING, "queryCriteria", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria;", "onResult", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;", "observe", "Ljava/io/Closeable;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class Noop implements Repository {
            public static final Noop INSTANCE = new Noop();

            private Noop() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void observe$lambda$0() {
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Repository
            public void get(QueryCriteria queryCriteria, Consumer<Result> onResult) throws IOException {
                observe(queryCriteria, onResult).close();
            }

            @Override // com.snap.camerakit.lenses.LensesComponent.Repository
            public Closeable observe(QueryCriteria queryCriteria, Consumer<Result> onResult) {
                if ((queryCriteria instanceof QueryCriteria.Available) || (queryCriteria instanceof QueryCriteria.ById)) {
                    onResult.accept(Result.None.INSTANCE);
                }
                return new Closeable() { // from class: com.snap.camerakit.lenses.x
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        LensesComponent.Repository.Noop.observe$lambda$0();
                    }
                };
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria;", Utils.Str.EMPTY_STRING, "()V", "Available", "ById", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria$Available;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria$ById;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class QueryCriteria {

            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria$Available;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria;", "groupIds", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "([Ljava/lang/String;)V", Utils.Str.EMPTY_STRING, "(Ljava/util/Set;)V", "getGroupIds", "()Ljava/util/Set;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Available extends QueryCriteria {
                private final Set<String> groupIds;

                public Available(Set<String> set) {
                    super(null);
                    this.groupIds = set;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return Available.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.groupIds, ((Available) other).groupIds);
                }

                public final Set<String> getGroupIds() {
                    return this.groupIds;
                }

                public int hashCode() {
                    return this.groupIds.hashCode();
                }

                public String toString() {
                    return "Available(groupIds=" + this.groupIds + ')';
                }

                public Available(String... strArr) {
                    this(new LinkedHashSet(Arrays.asList(Arrays.copyOf(strArr, strArr.length))));
                }
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria$ById;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$QueryCriteria;", "id", Utils.Str.EMPTY_STRING, "groupId", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getId", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class ById extends QueryCriteria {
                private final String groupId;
                private final String id;

                public ById(String str, String str2) {
                    super(null);
                    this.id = str;
                    this.groupId = str2;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!ById.class.equals(other != null ? other.getClass() : null)) {
                        return false;
                    }
                    ById byId = (ById) other;
                    return Objects.equals(this.id, byId.id) && Objects.equals(this.groupId, byId.groupId);
                }

                public final String getGroupId() {
                    return this.groupId;
                }

                public final String getId() {
                    return this.id;
                }

                public int hashCode() {
                    return (this.id.hashCode() * 31) + this.groupId.hashCode();
                }

                public String toString() {
                    return "ById(id='" + this.id + "', groupId='" + this.groupId + "')";
                }
            }

            public /* synthetic */ QueryCriteria(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private QueryCriteria() {
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;", Utils.Str.EMPTY_STRING, "()V", "None", "Some", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result$None;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result$Some;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static abstract class Result {

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result$None;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;", "()V", "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class None extends Result {
                public static final None INSTANCE = new None();

                private None() {
                    super(null);
                }

                public String toString() {
                    return "None";
                }
            }

            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Result() {
            }

            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result$Some;", "Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;", "lens", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;)V", "lenses", Utils.Str.EMPTY_STRING, "(Ljava/util/List;)V", "getLenses", "()Ljava/util/List;", "equals", Utils.Str.EMPTY_STRING, "other", Utils.Str.EMPTY_STRING, "hashCode", Utils.Str.EMPTY_STRING, "toString", Utils.Str.EMPTY_STRING, "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
            public static final class Some extends Result {
                private final List<Lens> lenses;

                /* JADX WARN: Multi-variable type inference failed */
                public Some(List<? extends Lens> list) {
                    super(null);
                    this.lenses = list;
                    if (list.isEmpty()) {
                        throw new IllegalStateException("Provided lenses list is empty");
                    }
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return Some.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.lenses, ((Some) other).lenses);
                }

                public final List<Lens> getLenses() {
                    return this.lenses;
                }

                public int hashCode() {
                    return this.lenses.hashCode();
                }

                public String toString() {
                    return "Some(lenses=" + this.lenses + ')';
                }

                public Some(Lens lens) {
                    this((List<? extends Lens>) Collections.singletonList(lens));
                }
            }
        }

        void get(QueryCriteria queryCriteria, Consumer<Result> onResult);

        Closeable observe(QueryCriteria queryCriteria, Consumer<Result> onResult);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    Audio getAudio();

    Carousel getCarousel();

    Preferences getPreferences();

    Prefetcher getPrefetcher();

    Processor getProcessor();

    Repository getRepository();
}
