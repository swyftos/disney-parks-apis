package androidx.camera.core;

import androidx.camera.core.processing.SurfaceProcessorInternal;
import androidx.camera.core.processing.SurfaceProcessorWithExecutor;
import androidx.camera.core.processing.TargetUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class CameraEffect {
    public static final int IMAGE_CAPTURE = 4;
    public static final int OUTPUT_OPTION_ONE_FOR_ALL_TARGETS = 0;
    public static final int OUTPUT_OPTION_ONE_FOR_EACH_TARGET = 1;
    public static final int PREVIEW = 1;
    private static final List<Integer> SURFACE_PROCESSOR_TARGETS = Arrays.asList(1, 2, 3, 7);
    public static final int TRANSFORMATION_ARBITRARY = 0;
    public static final int TRANSFORMATION_CAMERA_AND_SURFACE_ROTATION = 1;
    public static final int TRANSFORMATION_PASSTHROUGH = 2;
    public static final int VIDEO_CAPTURE = 2;
    private final x4.b<Throwable> mErrorListener;
    private final Executor mExecutor;
    private final ImageProcessor mImageProcessor;
    private final int mOutputOption;
    private final SurfaceProcessor mSurfaceProcessor;
    private final int mTargets;
    private final int mTransformation;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Formats {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OutputOptions {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Targets {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Transformations {
    }

    protected CameraEffect(int i6, Executor executor, ImageProcessor imageProcessor, x4.b<Throwable> bVar) {
        x4.j.b(i6 == 4, "Currently ImageProcessor can only target IMAGE_CAPTURE.");
        this.mTargets = i6;
        this.mTransformation = 0;
        this.mOutputOption = 0;
        this.mExecutor = executor;
        this.mSurfaceProcessor = null;
        this.mImageProcessor = imageProcessor;
        this.mErrorListener = bVar;
    }

    public SurfaceProcessorInternal createSurfaceProcessorInternal() {
        return new SurfaceProcessorWithExecutor(this);
    }

    public x4.b<Throwable> getErrorListener() {
        return this.mErrorListener;
    }

    public Executor getExecutor() {
        return this.mExecutor;
    }

    public ImageProcessor getImageProcessor() {
        return this.mImageProcessor;
    }

    public int getOutputOption() {
        return this.mOutputOption;
    }

    public SurfaceProcessor getSurfaceProcessor() {
        return this.mSurfaceProcessor;
    }

    public int getTargets() {
        return this.mTargets;
    }

    public int getTransformation() {
        return this.mTransformation;
    }

    protected CameraEffect(int i6, int i7, Executor executor, SurfaceProcessor surfaceProcessor, x4.b<Throwable> bVar) {
        this(i6, 0, i7, executor, surfaceProcessor, bVar);
    }

    protected CameraEffect(int i6, int i7, int i8, Executor executor, SurfaceProcessor surfaceProcessor, x4.b<Throwable> bVar) {
        TargetUtils.checkSupportedTargets(SURFACE_PROCESSOR_TARGETS, i6);
        this.mTargets = i6;
        this.mOutputOption = i7;
        this.mTransformation = i8;
        this.mExecutor = executor;
        this.mSurfaceProcessor = surfaceProcessor;
        this.mImageProcessor = null;
        this.mErrorListener = bVar;
    }

    protected CameraEffect(int i6, Executor executor, SurfaceProcessor surfaceProcessor, x4.b<Throwable> bVar) {
        this(i6, 0, 0, executor, surfaceProcessor, bVar);
    }
}
