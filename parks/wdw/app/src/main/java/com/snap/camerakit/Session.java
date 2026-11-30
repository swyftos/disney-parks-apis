package com.snap.camerakit;

import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import wl0.t;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0014J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/snap/camerakit/Session;", "Ljava/io/Closeable;", "", "close", "()V", "Lcom/snap/camerakit/Session$Processor;", "getProcessor", "()Lcom/snap/camerakit/Session$Processor;", "processor", "Lcom/snap/camerakit/lenses/LensesComponent;", "getLenses", "()Lcom/snap/camerakit/lenses/LensesComponent;", "lenses", "Lxl0/b;", "getAdjustments", "()Lxl0/b;", "adjustments", "Companion", "Builder", "a", "Processor", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Session extends Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H&¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00170\u0011H&¢\u0006\u0004\b\u0018\u0010\u0014J\u001d\u0010\u001a\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011H&¢\u0006\u0004\b\u001a\u0010\u0014J\u001d\u0010\u001c\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011H&¢\u0006\u0004\b\u001c\u0010\u0014J\u001d\u0010\u001e\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0011H&¢\u0006\u0004\b\u001e\u0010\u0014J\u001d\u0010 \u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0011H&¢\u0006\u0004\b \u0010\u0014J\"\u0010%\u001a\u00020\u00002\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#H&¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0!H&¢\u0006\u0004\b)\u0010&J\u000f\u0010+\u001a\u00020*H'¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/snap/camerakit/Session$Builder;", "", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "applicationId", "(Ljava/lang/String;)Lcom/snap/camerakit/Session$Builder;", "apiToken", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "configureWith", "(Ljava/lang/String;Ljava/lang/String;)Lcom/snap/camerakit/Session$Builder;", "Landroid/view/ViewStub;", "viewStub", "attachTo", "(Landroid/view/ViewStub;)Lcom/snap/camerakit/Session$Builder;", "", "withPreview", "(Landroid/view/ViewStub;Z)Lcom/snap/camerakit/Session$Builder;", "Lwl0/t;", "Lcom/snap/camerakit/ImageProcessor;", "imageProcessorSource", "(Lwl0/t;)Lcom/snap/camerakit/Session$Builder;", "Lcom/snap/camerakit/a;", "audioProcessorSource", "Lcom/snap/camerakit/h;", "userProcessorSource", "Lcom/snap/camerakit/d;", "locationProcessorSource", "Lcom/snap/camerakit/f;", "safeRenderAreaProcessorSource", "Lcom/snap/camerakit/e;", "mediaProcessorSource", "Lcom/snap/camerakit/c;", "legalProcessorSource", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Builder;", "Lkotlin/jvm/JvmSuppressWildcards;", "withBuilder", "configureLenses", "(Lcom/snap/camerakit/common/Consumer;)Lcom/snap/camerakit/Session$Builder;", "", "errorHandler", "handleErrorsWith", "Lcom/snap/camerakit/Session;", "build", "()Lcom/snap/camerakit/Session;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Builder {
        Builder apiToken(String value);

        @Deprecated(message = "Application ID does not need to be provided anymore.")
        Builder applicationId(String value);

        Builder attachTo(ViewStub viewStub);

        Builder attachTo(ViewStub viewStub, boolean withPreview);

        Builder audioProcessorSource(t<a> value);

        Session build();

        Builder configureLenses(Consumer<LensesComponent.Builder> withBuilder);

        Builder configureWith(String key, String value);

        Builder handleErrorsWith(Consumer<Throwable> errorHandler);

        Builder imageProcessorSource(t<ImageProcessor> value);

        Builder legalProcessorSource(t<c> value);

        Builder locationProcessorSource(t<d> value);

        Builder mediaProcessorSource(t<e> value);

        Builder safeRenderAreaProcessorSource(t<f> value);

        Builder userProcessorSource(t<h> value);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/Session$Processor;", "Lcom/snap/camerakit/ImageProcessor;", "Lcom/snap/camerakit/a;", "Lcom/snap/camerakit/h;", "Lcom/snap/camerakit/d;", "Lcom/snap/camerakit/f;", "Lcom/snap/camerakit/e;", "Lcom/snap/camerakit/c;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Processor extends ImageProcessor, com.snap.camerakit.a, h, d, f, e, c {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a {
            public static Closeable a(Processor processor, ImageProcessor.Input input, Set<? extends ImageProcessor.Input.d> set) {
                return ImageProcessor.a.a(processor, input, set);
            }

            public static Closeable b(Processor processor, ImageProcessor.c cVar, Set<? extends ImageProcessor.c.e> set) {
                return ImageProcessor.a.b(processor, cVar, set);
            }
        }

        @Override // com.snap.camerakit.ImageProcessor
        /* synthetic */ Closeable connectInput(ImageProcessor.Input input);

        @Override // com.snap.camerakit.ImageProcessor
        /* synthetic */ Closeable connectInput(ImageProcessor.Input input, Set set);

        @Override // com.snap.camerakit.a
        /* synthetic */ Closeable connectInput(com.snap.camerakit.a.InterfaceC0011a interfaceC0011a);

        @Override // com.snap.camerakit.c
        /* synthetic */ Closeable connectInput(c.a aVar);

        @Override // com.snap.camerakit.d
        /* synthetic */ Closeable connectInput(d.a aVar);

        @Override // com.snap.camerakit.e
        /* synthetic */ Closeable connectInput(e.a aVar);

        @Override // com.snap.camerakit.f
        /* synthetic */ Closeable connectInput(f.a aVar);

        @Override // com.snap.camerakit.h
        /* synthetic */ Closeable connectInput(h.a aVar);

        @Override // com.snap.camerakit.ImageProcessor
        /* synthetic */ Closeable connectOutput(ImageProcessor.c cVar);

        @Override // com.snap.camerakit.ImageProcessor
        /* synthetic */ Closeable connectOutput(ImageProcessor.c cVar, Set set);

        @Override // com.snap.camerakit.c
        /* synthetic */ Closeable observe(Consumer consumer);

        @Override // com.snap.camerakit.ImageProcessor
        /* synthetic */ Closeable observeRequiredCapabilities(Consumer consumer);

        @Override // com.snap.camerakit.c
        /* synthetic */ void waitFor(c.a.b bVar, Consumer consumer);
    }

    /* JADX INFO: renamed from: com.snap.camerakit.Session$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/Session$a;", "", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    xl0.b getAdjustments();

    LensesComponent getLenses();

    Processor getProcessor();
}
