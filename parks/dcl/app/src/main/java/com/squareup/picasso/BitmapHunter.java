package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;
import org.jivesoftware.smackx.iot.discovery.element.IoTRemoved;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
class BitmapHunter implements Runnable {
    Action action;
    List<Action> actions;
    final Cache cache;
    final Request data;
    final Dispatcher dispatcher;
    Exception exception;
    int exifOrientation;
    Future<?> future;
    final String key;
    Picasso.LoadedFrom loadedFrom;
    final int memoryPolicy;
    int networkPolicy;
    final Picasso picasso;
    Picasso.Priority priority;
    final RequestHandler requestHandler;
    Bitmap result;
    int retryCount;
    final int sequence = SEQUENCE_GENERATOR.incrementAndGet();
    final Stats stats;
    private static final Object DECODE_LOCK = new Object();
    private static final ThreadLocal<StringBuilder> NAME_BUILDER = new ThreadLocal<StringBuilder>() { // from class: com.squareup.picasso.BitmapHunter.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };
    private static final AtomicInteger SEQUENCE_GENERATOR = new AtomicInteger();
    private static final RequestHandler ERRORING_HANDLER = new RequestHandler() { // from class: com.squareup.picasso.BitmapHunter.2
        @Override // com.squareup.picasso.RequestHandler
        public boolean canHandleRequest(Request request) {
            return true;
        }

        @Override // com.squareup.picasso.RequestHandler
        public RequestHandler.Result load(Request request, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + request);
        }
    };

    static int getExifRotation(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    static int getExifTranslation(int i) {
        return (i == 2 || i == 7 || i == 4 || i == 5) ? -1 : 1;
    }

    private static boolean shouldResize(boolean z, int i, int i2, int i3, int i4) {
        if (!z) {
            return true;
        }
        if (i3 == 0 || i <= i3) {
            return i4 != 0 && i2 > i4;
        }
        return true;
    }

    BitmapHunter(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action, RequestHandler requestHandler) {
        this.picasso = picasso;
        this.dispatcher = dispatcher;
        this.cache = cache;
        this.stats = stats;
        this.action = action;
        this.key = action.getKey();
        this.data = action.getRequest();
        this.priority = action.getPriority();
        this.memoryPolicy = action.getMemoryPolicy();
        this.networkPolicy = action.getNetworkPolicy();
        this.requestHandler = requestHandler;
        this.retryCount = requestHandler.getRetryCount();
    }

    static Bitmap decodeStream(Source source, Request request) throws IOException {
        BufferedSource bufferedSourceBuffer = Okio.buffer(source);
        boolean zIsWebPFile = Utils.isWebPFile(bufferedSourceBuffer);
        boolean z = request.purgeable;
        BitmapFactory.Options optionsCreateBitmapOptions = RequestHandler.createBitmapOptions(request);
        boolean zRequiresInSampleSize = RequestHandler.requiresInSampleSize(optionsCreateBitmapOptions);
        if (zIsWebPFile) {
            byte[] byteArray = bufferedSourceBuffer.readByteArray();
            if (zRequiresInSampleSize) {
                BitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, optionsCreateBitmapOptions);
                RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, optionsCreateBitmapOptions, request);
            }
            return BitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, optionsCreateBitmapOptions);
        }
        InputStream inputStream = bufferedSourceBuffer.inputStream();
        if (zRequiresInSampleSize) {
            MarkableInputStream markableInputStream = new MarkableInputStream(inputStream);
            markableInputStream.allowMarksToExpire(false);
            long jSavePosition = markableInputStream.savePosition(1024);
            BitmapFactoryInstrumentation.decodeStream(markableInputStream, null, optionsCreateBitmapOptions);
            RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, optionsCreateBitmapOptions, request);
            markableInputStream.reset(jSavePosition);
            markableInputStream.allowMarksToExpire(true);
            inputStream = markableInputStream;
        }
        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStream, null, optionsCreateBitmapOptions);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            updateThreadName(this.data);
            if (this.picasso.loggingEnabled) {
                Utils.log("Hunter", "executing", Utils.getLogIdsForHunter(this));
            }
            Bitmap bitmapHunt = hunt();
            this.result = bitmapHunt;
            if (bitmapHunt == null) {
                this.dispatcher.dispatchFailed(this);
            } else {
                this.dispatcher.dispatchComplete(this);
            }
        } catch (IOException e) {
            this.exception = e;
            this.dispatcher.dispatchRetry(this);
        } catch (NetworkRequestHandler.ResponseException e2) {
            if (!NetworkPolicy.isOfflineOnly(e2.networkPolicy) || e2.code != 504) {
                this.exception = e2;
            }
            this.dispatcher.dispatchFailed(this);
        } catch (Exception e3) {
            this.exception = e3;
            this.dispatcher.dispatchFailed(this);
        } catch (OutOfMemoryError e4) {
            StringWriter stringWriter = new StringWriter();
            this.stats.createSnapshot().dump(new PrintWriter(stringWriter));
            this.exception = new RuntimeException(stringWriter.toString(), e4);
            this.dispatcher.dispatchFailed(this);
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    Bitmap hunt() throws IOException {
        Bitmap bitmapTransformResult;
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy)) {
            bitmapTransformResult = this.cache.get(this.key);
            if (bitmapTransformResult != null) {
                this.stats.dispatchCacheHit();
                this.loadedFrom = Picasso.LoadedFrom.MEMORY;
                if (this.picasso.loggingEnabled) {
                    Utils.log("Hunter", "decoded", this.data.logId(), "from cache");
                }
                return bitmapTransformResult;
            }
        } else {
            bitmapTransformResult = null;
        }
        int i = this.retryCount == 0 ? NetworkPolicy.OFFLINE.index : this.networkPolicy;
        this.networkPolicy = i;
        RequestHandler.Result resultLoad = this.requestHandler.load(this.data, i);
        if (resultLoad != null) {
            this.loadedFrom = resultLoad.getLoadedFrom();
            this.exifOrientation = resultLoad.getExifOrientation();
            bitmapTransformResult = resultLoad.getBitmap();
            if (bitmapTransformResult == null) {
                Source source = resultLoad.getSource();
                try {
                    Bitmap bitmapDecodeStream = decodeStream(source, this.data);
                    try {
                        source.close();
                    } catch (IOException unused) {
                    }
                    bitmapTransformResult = bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        source.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            }
        }
        if (bitmapTransformResult != null) {
            if (this.picasso.loggingEnabled) {
                Utils.log("Hunter", "decoded", this.data.logId());
            }
            this.stats.dispatchBitmapDecoded(bitmapTransformResult);
            if (this.data.needsTransformation() || this.exifOrientation != 0) {
                synchronized (DECODE_LOCK) {
                    try {
                        if (this.data.needsMatrixTransform() || this.exifOrientation != 0) {
                            bitmapTransformResult = transformResult(this.data, bitmapTransformResult, this.exifOrientation);
                            if (this.picasso.loggingEnabled) {
                                Utils.log("Hunter", "transformed", this.data.logId());
                            }
                        }
                        if (this.data.hasCustomTransformations()) {
                            bitmapTransformResult = applyCustomTransformations(this.data.transformations, bitmapTransformResult);
                            if (this.picasso.loggingEnabled) {
                                Utils.log("Hunter", "transformed", this.data.logId(), "from custom transformations");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (bitmapTransformResult != null) {
                    this.stats.dispatchBitmapTransformed(bitmapTransformResult);
                }
            }
        }
        return bitmapTransformResult;
    }

    void attach(Action action) {
        boolean z = this.picasso.loggingEnabled;
        Request request = action.request;
        if (this.action == null) {
            this.action = action;
            if (z) {
                List<Action> list = this.actions;
                if (list == null || list.isEmpty()) {
                    Utils.log("Hunter", "joined", request.logId(), "to empty hunter");
                    return;
                } else {
                    Utils.log("Hunter", "joined", request.logId(), Utils.getLogIdsForHunter(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.actions == null) {
            this.actions = new ArrayList(3);
        }
        this.actions.add(action);
        if (z) {
            Utils.log("Hunter", "joined", request.logId(), Utils.getLogIdsForHunter(this, "to "));
        }
        Picasso.Priority priority = action.getPriority();
        if (priority.ordinal() > this.priority.ordinal()) {
            this.priority = priority;
        }
    }

    void detach(Action action) {
        boolean zRemove;
        if (this.action == action) {
            this.action = null;
            zRemove = true;
        } else {
            List<Action> list = this.actions;
            zRemove = list != null ? list.remove(action) : false;
        }
        if (zRemove && action.getPriority() == this.priority) {
            this.priority = computeNewPriority();
        }
        if (this.picasso.loggingEnabled) {
            Utils.log("Hunter", IoTRemoved.ELEMENT, action.request.logId(), Utils.getLogIdsForHunter(this, "from "));
        }
    }

    private Picasso.Priority computeNewPriority() {
        Picasso.Priority priority = Picasso.Priority.LOW;
        List<Action> list = this.actions;
        boolean z = (list == null || list.isEmpty()) ? false : true;
        Action action = this.action;
        if (action == null && !z) {
            return priority;
        }
        if (action != null) {
            priority = action.getPriority();
        }
        if (z) {
            int size = this.actions.size();
            for (int i = 0; i < size; i++) {
                Picasso.Priority priority2 = this.actions.get(i).getPriority();
                if (priority2.ordinal() > priority.ordinal()) {
                    priority = priority2;
                }
            }
        }
        return priority;
    }

    boolean cancel() {
        List<Action> list;
        Future<?> future;
        return this.action == null && ((list = this.actions) == null || list.isEmpty()) && (future = this.future) != null && future.cancel(false);
    }

    boolean isCancelled() {
        Future<?> future = this.future;
        return future != null && future.isCancelled();
    }

    boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        int i = this.retryCount;
        if (i <= 0) {
            return false;
        }
        this.retryCount = i - 1;
        return this.requestHandler.shouldRetry(z, networkInfo);
    }

    boolean supportsReplay() {
        return this.requestHandler.supportsReplay();
    }

    Bitmap getResult() {
        return this.result;
    }

    String getKey() {
        return this.key;
    }

    int getMemoryPolicy() {
        return this.memoryPolicy;
    }

    Request getData() {
        return this.data;
    }

    Action getAction() {
        return this.action;
    }

    Picasso getPicasso() {
        return this.picasso;
    }

    List<Action> getActions() {
        return this.actions;
    }

    Exception getException() {
        return this.exception;
    }

    Picasso.LoadedFrom getLoadedFrom() {
        return this.loadedFrom;
    }

    Picasso.Priority getPriority() {
        return this.priority;
    }

    static void updateThreadName(Request request) {
        String name = request.getName();
        StringBuilder sb = NAME_BUILDER.get();
        sb.ensureCapacity(name.length() + 8);
        sb.replace(8, sb.length(), name);
        Thread.currentThread().setName(sb.toString());
    }

    static BitmapHunter forRequest(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action) {
        Request request = action.getRequest();
        List<RequestHandler> requestHandlers = picasso.getRequestHandlers();
        int size = requestHandlers.size();
        for (int i = 0; i < size; i++) {
            RequestHandler requestHandler = requestHandlers.get(i);
            if (requestHandler.canHandleRequest(request)) {
                return new BitmapHunter(picasso, dispatcher, cache, stats, action, requestHandler);
            }
        }
        return new BitmapHunter(picasso, dispatcher, cache, stats, action, ERRORING_HANDLER);
    }

    static Bitmap applyCustomTransformations(List<Transformation> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            final Transformation transformation = list.get(i);
            try {
                Bitmap bitmapTransform = transformation.transform(bitmap);
                if (bitmapTransform == null) {
                    final StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(transformation.key());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<Transformation> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().key());
                        sb.append('\n');
                    }
                    Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.4
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                }
                if (bitmapTransform == bitmap && bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.5
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                }
                if (bitmapTransform != bitmap && !bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.6
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
                i++;
                bitmap = bitmapTransform;
            } catch (RuntimeException e) {
                Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.3
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException("Transformation " + transformation.key() + " crashed with exception.", e);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0210  */
    /* JADX WARN: Code duplicated, block: B:98:0x0276  */
    static Bitmap transformResult(Request request, Bitmap bitmap, int i) {
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        int i7;
        float f9;
        float f10;
        float f11;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Bitmap bitmapCreateBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z2 = request.onlyScaleDown;
        Matrix matrix = new Matrix();
        if (request.needsMatrixTransform() || i != 0) {
            int iFloor = request.targetWidth;
            int iFloor2 = request.targetHeight;
            float f12 = request.rotationDegrees;
            if (f12 != 0.0f) {
                double d = f12;
                double dCos = Math.cos(Math.toRadians(d));
                double dSin = Math.sin(Math.toRadians(d));
                if (request.hasRotationPivot) {
                    matrix.setRotate(f12, request.rotationPivotX, request.rotationPivotY);
                    float f13 = request.rotationPivotX;
                    double d2 = 1.0d - dCos;
                    float f14 = request.rotationPivotY;
                    double d3 = (((double) f13) * d2) + (((double) f14) * dSin);
                    double d4 = (((double) f14) * d2) - (((double) f13) * dSin);
                    int i15 = request.targetWidth;
                    double d5 = (((double) i15) * dCos) + d3;
                    double d6 = (((double) i15) * dSin) + d4;
                    int i16 = request.targetHeight;
                    double d7 = ((((double) i15) * dCos) + d3) - (((double) i16) * dSin);
                    i2 = width;
                    double d8 = (((double) i15) * dSin) + d4 + (((double) i16) * dCos);
                    i3 = height;
                    double d9 = d3 - (((double) i16) * dSin);
                    double d10 = (((double) i16) * dCos) + d4;
                    double dMax = Math.max(d9, Math.max(d7, Math.max(d3, d5)));
                    double dMin = Math.min(d9, Math.min(d7, Math.min(d3, d5)));
                    double dMax2 = Math.max(d10, Math.max(d8, Math.max(d4, d6)));
                    double dMin2 = Math.min(d10, Math.min(d8, Math.min(d4, d6)));
                    int iFloor3 = (int) Math.floor(dMax - dMin);
                    iFloor2 = (int) Math.floor(dMax2 - dMin2);
                    iFloor = iFloor3;
                    z = z2;
                } else {
                    i2 = width;
                    i3 = height;
                    matrix.setRotate(f12);
                    int i17 = request.targetWidth;
                    double d11 = ((double) i17) * dCos;
                    double d12 = ((double) i17) * dSin;
                    int i18 = request.targetHeight;
                    double d13 = (((double) i17) * dCos) - (((double) i18) * dSin);
                    double d14 = (((double) i17) * dSin) + (((double) i18) * dCos);
                    double d15 = -(((double) i18) * dSin);
                    double d16 = ((double) i18) * dCos;
                    z = z2;
                    double dMax3 = Math.max(d15, Math.max(d13, Math.max(FolioConstants.AMOUNT_ZERO, d11)));
                    double dMin3 = Math.min(d15, Math.min(d13, Math.min(FolioConstants.AMOUNT_ZERO, d11)));
                    double dMax4 = Math.max(d16, Math.max(d14, Math.max(FolioConstants.AMOUNT_ZERO, d12)));
                    double dMin4 = Math.min(d16, Math.min(d14, Math.min(FolioConstants.AMOUNT_ZERO, d12)));
                    iFloor = (int) Math.floor(dMax3 - dMin3);
                    iFloor2 = (int) Math.floor(dMax4 - dMin4);
                }
            } else {
                i2 = width;
                i3 = height;
                z = z2;
            }
            if (i != 0) {
                int exifRotation = getExifRotation(i);
                int exifTranslation = getExifTranslation(i);
                if (exifRotation != 0) {
                    matrix.preRotate(exifRotation);
                    if (exifRotation == 90 || exifRotation == 270) {
                        matrix = matrix;
                        matrix = matrix;
                        int i19 = iFloor2;
                        iFloor2 = iFloor;
                        iFloor = i19;
                    }
                } else {
                    matrix = matrix;
                }
                matrix = matrix;
                if (exifTranslation != 1) {
                    matrix.postScale(exifTranslation, 1.0f);
                }
            } else {
                matrix = matrix;
            }
            if (request.centerCrop) {
                if (iFloor != 0) {
                    i6 = i2;
                    f9 = iFloor / i6;
                    i7 = i3;
                } else {
                    i6 = i2;
                    i7 = i3;
                    f9 = iFloor2 / i7;
                }
                if (iFloor2 != 0) {
                    f10 = iFloor2;
                    f11 = i7;
                } else {
                    f10 = iFloor;
                    f11 = i6;
                }
                float f15 = f10 / f11;
                if (f9 > f15) {
                    int iCeil = (int) Math.ceil(i7 * (f15 / f9));
                    int i20 = request.centerCropGravity;
                    if ((i20 & 48) == 48) {
                        i9 = 0;
                    } else {
                        i9 = (i20 & 80) == 80 ? i7 - iCeil : (i7 - iCeil) / 2;
                    }
                    i8 = iCeil;
                    f15 = iFloor2 / iCeil;
                } else {
                    if (f9 < f15) {
                        int iCeil2 = (int) Math.ceil(i6 * (f9 / f15));
                        int i21 = request.centerCropGravity;
                        if ((i21 & 3) == 3) {
                            i10 = 0;
                        } else {
                            i10 = (i21 & 5) == 5 ? i6 - iCeil2 : (i6 - iCeil2) / 2;
                        }
                        i11 = i10;
                        i6 = iCeil2;
                        i8 = i7;
                        f9 = iFloor / iCeil2;
                        z = z;
                        i9 = 0;
                    } else {
                        f9 = f15;
                        i8 = i7;
                        i9 = 0;
                    }
                    if (shouldResize(z, i6, i7, iFloor, iFloor2)) {
                        matrix.preScale(f9, f15);
                    }
                    i12 = i9;
                    i13 = i11;
                    i4 = i6;
                    i14 = i8;
                }
                i11 = 0;
                if (shouldResize(z, i6, i7, iFloor, iFloor2)) {
                    matrix.preScale(f9, f15);
                }
                i12 = i9;
                i13 = i11;
                i4 = i6;
                i14 = i8;
            } else {
                boolean z3 = z;
                i4 = i2;
                i5 = i3;
                if (request.centerInside) {
                    if (iFloor != 0) {
                        f5 = iFloor;
                        f6 = i4;
                    } else {
                        f5 = iFloor2;
                        f6 = i5;
                    }
                    float f16 = f5 / f6;
                    if (iFloor2 != 0) {
                        f7 = iFloor2;
                        f8 = i5;
                    } else {
                        f7 = iFloor;
                        f8 = i4;
                    }
                    float f17 = f7 / f8;
                    if (f16 >= f17) {
                        f16 = f17;
                    }
                    if (shouldResize(z3, i4, i5, iFloor, iFloor2)) {
                        matrix.preScale(f16, f16);
                    }
                } else if ((iFloor != 0 || iFloor2 != 0) && (iFloor != i4 || iFloor2 != i5)) {
                    if (iFloor != 0) {
                        f = iFloor;
                        f2 = i4;
                    } else {
                        f = iFloor2;
                        f2 = i5;
                    }
                    float f18 = f / f2;
                    if (iFloor2 != 0) {
                        f3 = iFloor2;
                        f4 = i5;
                    } else {
                        f3 = iFloor;
                        f4 = i4;
                    }
                    float f19 = f3 / f4;
                    if (shouldResize(z3, i4, i5, iFloor, iFloor2)) {
                        matrix.preScale(f18, f19);
                    }
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i13, i12, i4, i14, matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                return bitmap;
            }
            bitmap.recycle();
            return bitmapCreateBitmap;
        }
        i4 = width;
        i5 = height;
        i14 = i5;
        i13 = 0;
        i12 = 0;
        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i13, i12, i4, i14, matrix, true);
        if (bitmapCreateBitmap != bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
