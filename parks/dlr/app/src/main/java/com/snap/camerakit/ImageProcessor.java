package com.snap.camerakit;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0017¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0017¢\u0006\u0004\b\r\u0010\u0010J#\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u0011H'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/snap/camerakit/ImageProcessor;", "Ldk0/k;", "Lcom/snap/camerakit/ImageProcessor$Input;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/ImageProcessor$Input;)Ljava/io/Closeable;", "", "Lcom/snap/camerakit/ImageProcessor$Input$d;", "options", "(Lcom/snap/camerakit/ImageProcessor$Input;Ljava/util/Set;)Ljava/io/Closeable;", "Lcom/snap/camerakit/ImageProcessor$c;", "output", "connectOutput", "(Lcom/snap/camerakit/ImageProcessor$c;)Ljava/io/Closeable;", "Lcom/snap/camerakit/ImageProcessor$c$e;", "(Lcom/snap/camerakit/ImageProcessor$c;Ljava/util/Set;)Ljava/io/Closeable;", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/ImageProcessor$Input$b;", "onCapabilitiesRequested", "observeRequiredCapabilities", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "b", "Input", "c", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ImageProcessor extends k {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000 \n2\u00020\u0001:\u0005\n\u0005\u0017\u001a\u001bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input;", "", "", "textureId", "", "b", "(I)V", "Lcom/snap/camerakit/common/Consumer;", "onFrameAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "Lcom/snap/camerakit/ImageProcessor$Input$Frame;", "readFrame", "()Lcom/snap/camerakit/ImageProcessor$Input$Frame;", "getWidth", "()I", "width", "getHeight", "height", "getRotationDegrees", "rotationDegrees", "", "c", "()Z", "facingFront", "Frame", "d", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Input {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.a;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$Frame;", "", "", "c", "()V", "", "b", "()[F", "transformationMatrix", "", "d", "()F", "horizontalFieldOfView", "a", "verticalFieldOfView", "", "getTimestamp", "()J", "timestamp", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public interface Frame {
            float a();

            float[] b();

            void c();

            float d();

            long getTimestamp();
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$a;", "Lcom/snap/camerakit/ImageProcessor$Input;", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "<init>", "(Landroid/graphics/SurfaceTexture;)V", "b", "Landroid/graphics/SurfaceTexture;", "getSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class a implements Input {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final SurfaceTexture surfaceTexture;

            public a(SurfaceTexture surfaceTexture) {
                this.surfaceTexture = surfaceTexture;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$b;", "", "<init>", "(Ljava/lang/String;I)V", "SURFACE_TRACKING", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum b {
            SURFACE_TRACKING
        }

        /* JADX INFO: renamed from: com.snap.camerakit.ImageProcessor$Input$c, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$c;", "", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion a = new Companion();

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$d;", "", "<init>", "()V", "a", "b", "c", "Lcom/snap/camerakit/ImageProcessor$Input$d$a;", "Lcom/snap/camerakit/ImageProcessor$Input$d$b;", "Lcom/snap/camerakit/ImageProcessor$Input$d$c;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class d {

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$d$a;", "Lcom/snap/camerakit/ImageProcessor$Input$d;", "<init>", "()V", "a", "Lcom/snap/camerakit/ImageProcessor$Input$d$a$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static abstract class a extends d {

                /* JADX INFO: renamed from: com.snap.camerakit.ImageProcessor$Input$d$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$d$a$a;", "Lcom/snap/camerakit/ImageProcessor$Input$d$a;", "", "aspectRatioNumerator", "aspectRatioDenominator", "<init>", "(II)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                public static final class C0013a extends a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    private final int aspectRatioNumerator;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    private final int aspectRatioDenominator;

                    public C0013a(int i, int i2) {
                        super(null);
                        this.aspectRatioNumerator = i;
                        this.aspectRatioDenominator = i2;
                        if (i <= 0 || i2 <= 0) {
                            throw new IllegalArgumentException(("Invalid aspect ratio " + i + '/' + i2 + '.').toString());
                        }
                    }

                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final int getAspectRatioDenominator() {
                        return this.aspectRatioDenominator;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final int getAspectRatioNumerator() {
                        return this.aspectRatioNumerator;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!C0013a.class.equals(other != null ? other.getClass() : null)) {
                            return false;
                        }
                        C0013a c0013a = (C0013a) other;
                        return this.aspectRatioNumerator == c0013a.aspectRatioNumerator && this.aspectRatioDenominator == c0013a.aspectRatioDenominator;
                    }

                    public int hashCode() {
                        return (Integer.hashCode(this.aspectRatioNumerator) * 31) + Integer.hashCode(this.aspectRatioDenominator);
                    }

                    public String toString() {
                        return "Input.Option.Crop.Center(aspectRatio=" + this.aspectRatioNumerator + '/' + this.aspectRatioDenominator + ')';
                    }
                }

                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private a() {
                    super(null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$d$b;", "Lcom/snap/camerakit/ImageProcessor$Input$d;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class b extends d {
                public static final b a = new b();

                private b() {
                    super(null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$d$c;", "Lcom/snap/camerakit/ImageProcessor$Input$d;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class c extends d {
                public static final c a = new c();

                private c() {
                    super(null);
                }
            }

            public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private d() {
            }
        }

        Closeable a(Consumer<Input> onFrameAvailable);

        void b(int textureId);

        boolean c();

        int getHeight();

        int getRotationDegrees();

        int getWidth();

        Frame readFrame();
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public static Closeable a(ImageProcessor imageProcessor, Input input, Set<? extends Input.d> set) {
            return imageProcessor.connectInput(input);
        }

        public static Closeable b(ImageProcessor imageProcessor, c cVar, Set<? extends c.e> set) {
            return imageProcessor.connectOutput(cVar);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\tB\u001d\b\u0004\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$b;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "message", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "a", "Lcom/snap/camerakit/ImageProcessor$b$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class b extends RuntimeException {

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$b$a;", "Lcom/snap/camerakit/ImageProcessor$b;", "", "message", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends b {
            public a(String str, Throwable th) {
                super(str, th, null);
            }

            public /* synthetic */ a(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : th);
            }
        }

        public /* synthetic */ b(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, th);
        }

        private b(String str, Throwable th) {
            super(str, th);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0005\u0003\r\u000e\u000f\u0010J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c;", "", "Lcom/snap/camerakit/ImageProcessor$c$d;", "a", "()Lcom/snap/camerakit/ImageProcessor$c$d;", "Lcom/snap/camerakit/ImageProcessor$c$f;", "getPurpose", "()Lcom/snap/camerakit/ImageProcessor$c$f;", "purpose", "", "getRotationDegrees", "()I", "rotationDegrees", "b", "d", "e", "f", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface c {

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$a;", "Lcom/snap/camerakit/ImageProcessor$c;", "Landroid/view/Surface;", "surface", "Lcom/snap/camerakit/ImageProcessor$c$f;", "purpose", "<init>", "(Landroid/view/Surface;Lcom/snap/camerakit/ImageProcessor$c$f;)V", "a", "Landroid/view/Surface;", "b", "()Landroid/view/Surface;", "Lcom/snap/camerakit/ImageProcessor$c$f;", "getPurpose", "()Lcom/snap/camerakit/ImageProcessor$c$f;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class a implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Surface surface;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final f purpose;

            public a(Surface surface, f fVar) {
                this.surface = surface;
                this.purpose = fVar;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public Surface getSurface() {
                return this.surface;
            }

            @Override // com.snap.camerakit.ImageProcessor.c
            public f getPurpose() {
                return this.purpose;
            }

            @Override // com.snap.camerakit.ImageProcessor.c
            public int getRotationDegrees() {
                return C0014c.a(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$b;", "Lcom/snap/camerakit/ImageProcessor$c;", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Lcom/snap/camerakit/ImageProcessor$c$f;", "purpose", "<init>", "(Landroid/graphics/SurfaceTexture;Lcom/snap/camerakit/ImageProcessor$c$f;)V", "a", "Landroid/graphics/SurfaceTexture;", "b", "()Landroid/graphics/SurfaceTexture;", "Lcom/snap/camerakit/ImageProcessor$c$f;", "getPurpose", "()Lcom/snap/camerakit/ImageProcessor$c$f;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class b implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final SurfaceTexture surfaceTexture;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final f purpose;

            public b(SurfaceTexture surfaceTexture, f fVar) {
                this.surfaceTexture = surfaceTexture;
                this.purpose = fVar;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public SurfaceTexture getSurfaceTexture() {
                return this.surfaceTexture;
            }

            @Override // com.snap.camerakit.ImageProcessor.c
            public f getPurpose() {
                return this.purpose;
            }

            @Override // com.snap.camerakit.ImageProcessor.c
            public int getRotationDegrees() {
                return C0014c.a(this);
            }
        }

        /* JADX INFO: renamed from: com.snap.camerakit.ImageProcessor$c$c, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0014c {
            public static int a(c cVar) {
                return Integer.MIN_VALUE;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$d;", "", "", "c", "()V", "", "getTimestamp", "()J", "timestamp", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public interface d {
            void c();

            long getTimestamp();
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$e;", "", "<init>", "()V", "a", "b", "Lcom/snap/camerakit/ImageProcessor$c$e$a;", "Lcom/snap/camerakit/ImageProcessor$c$e$b;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class e {

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$e$a;", "Lcom/snap/camerakit/ImageProcessor$c$e;", "", "color", "I", "a", "()I", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a extends e {
                public final int a() {
                    throw null;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$e$b;", "Lcom/snap/camerakit/ImageProcessor$c$e;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class b extends e {
                public static final b a = new b();

                private b() {
                    super(null);
                }
            }

            public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private e() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$c$f;", "", "<init>", "(Ljava/lang/String;I)V", "PREVIEW", "RECORDING", "SNAPSHOT", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum f {
            PREVIEW,
            RECORDING,
            SNAPSHOT
        }

        d a();

        f getPurpose();

        int getRotationDegrees();
    }

    Closeable connectInput(Input input);

    Closeable connectInput(Input input, Set<? extends Input.d> options);

    Closeable connectOutput(c output);

    Closeable connectOutput(c output, Set<? extends c.e> options);

    Closeable observeRequiredCapabilities(Consumer<Set<Input.b>> onCapabilitiesRequested);
}
