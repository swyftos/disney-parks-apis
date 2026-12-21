package com.microblink.blinkcard.view.ocrResult;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.microblink.blinkcard.geometry.Point;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.hardware.orientation.OrientationChangeListener;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.metadata.ocr.DisplayableOcrResult;
import com.microblink.blinkcard.results.ocr.CharWithVariants;
import com.microblink.blinkcard.results.ocr.OcrBlock;
import com.microblink.blinkcard.results.ocr.OcrLine;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.viewfinder.points.IDisplayablePointsView;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SuppressLint({"ViewConstructor"})
@Instrumented
public class OcrResultDotsView extends ViewGroup implements IOcrResultView, IDisplayablePointsView, OrientationChangeListener {
    public static final int DEFAULT_NUMBER_OF_DOTS = 50;
    private int IIlIIIllIl;
    private final Handler IlIllIlIIl;
    private boolean IlIllIlllI;
    private final ImageView[] IllIIIIllI;
    private final int IllIIIllII;
    private int lIIIIIllll;
    private final SecureRandom lIlIIIIlIl;
    private final int llIIIlllll;
    private int llIIlIIlll;
    private final ConcurrentLinkedQueue llIIlIlIIl;
    private Orientation lllIIIlIlI;

    /* JADX INFO: renamed from: com.microblink.blinkcard.view.ocrResult.OcrResultDotsView$4, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] llIIlIlIIl;

        static {
            int[] iArr = new int[Orientation.values().length];
            llIIlIlIIl = iArr;
            try {
                iArr[Orientation.ORIENTATION_PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                llIIlIlIIl[Orientation.ORIENTATION_PORTRAIT_UPSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                llIIlIlIIl[Orientation.ORIENTATION_LANDSCAPE_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                llIIlIlIIl[Orientation.ORIENTATION_LANDSCAPE_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public OcrResultDotsView(Context context, int i, Orientation orientation) {
        this(context, i, orientation, 50);
    }

    @Override // com.microblink.blinkcard.view.viewfinder.points.IDisplayablePointsView
    public void addDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("method is intended to be called from non-UI thread");
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Iterator<Point> it = displayablePointsDetection.getTransformedPointSet().getPoints().iterator();
        while (it.hasNext()) {
            this.llIIlIlIIl.add(new Pair(it.next(), lValueOf));
        }
        llIIlIlIIl();
    }

    @Override // com.microblink.blinkcard.view.ocrResult.IOcrResultView
    public void addOcrResult(DisplayableOcrResult displayableOcrResult) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("method is intended to be called from non-UI thread");
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        OcrBlock[] blocks = displayableOcrResult.getOcrResult().getBlocks();
        if (blocks != null) {
            for (OcrBlock ocrBlock : blocks) {
                OcrLine[] lines = ocrBlock.getLines();
                if (lines != null) {
                    for (OcrLine ocrLine : lines) {
                        CharWithVariants[] chars = ocrLine.getChars();
                        if (chars != null) {
                            for (int i = 1; i < chars.length - 1; i++) {
                                RectF rectF = chars[i].getChar().getPosition().toRectF();
                                displayableOcrResult.getTransformMatrix().mapRect(rectF);
                                this.llIIlIlIIl.add(new Pair(new Point(rectF.centerX(), rectF.centerY()), lValueOf));
                            }
                        }
                    }
                }
            }
        }
        llIIlIlIIl();
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public void clearDisplayedContent() {
        this.llIIlIlIIl.clear();
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = (int) (this.llIIIlllll * 0.04761905f);
        this.llIIlIIlll = getWidth();
        this.IIlIIIllIl = getHeight();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                int i7 = i5 / 2;
                childAt.layout(i - i7, i2 - i7, i + i7, i7 + i2);
            }
        }
    }

    @Override // com.microblink.blinkcard.hardware.orientation.OrientationChangeListener
    public void onOrientationChange(Orientation orientation) {
        this.lllIIIlIlI = orientation;
    }

    @Override // com.microblink.blinkcard.view.viewfinder.points.IDisplayablePointsView
    public void setDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        this.llIIlIlIIl.clear();
        addDisplayablePointsDetection(displayablePointsDetection);
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public void setHostActivityOrientation(int i) {
        this.lIIIIIllll = i;
    }

    @Override // com.microblink.blinkcard.view.ocrResult.IOcrResultView
    public void setOcrResult(DisplayableOcrResult displayableOcrResult) {
        this.llIIlIlIIl.clear();
        addOcrResult(displayableOcrResult);
    }

    @SuppressLint({"TrulyRandom"})
    public OcrResultDotsView(Context context, int i, Orientation orientation, int i2) {
        super(context);
        this.llIIlIlIIl = new ConcurrentLinkedQueue();
        this.llIIlIIlll = -1;
        this.IIlIIIllIl = -1;
        this.lIIIIIllll = 1;
        this.lllIIIlIlI = Orientation.ORIENTATION_PORTRAIT;
        this.IlIllIlllI = false;
        setBackgroundColor(0);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("View must be created from main thread");
        }
        if (i2 <= 0) {
            throw new RuntimeException("mNumberOfDots parameter must be positive number");
        }
        this.IllIIIllII = i2;
        this.lIlIIIIlIl = new SecureRandom();
        this.IlIllIlIIl = new Handler();
        this.lIIIIIllll = i;
        if (orientation != null && orientation != Orientation.ORIENTATION_UNKNOWN) {
            this.lllIIIlIlI = orientation;
        }
        this.llIIIlllll = context.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeResource = BitmapFactoryInstrumentation.decodeResource(context.getResources(), R.drawable.mb_dot);
        this.IllIIIIllI = new ImageView[i2];
        for (int i3 = 0; i3 < this.IllIIIllII; i3++) {
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(bitmapDecodeResource);
            imageView.setVisibility(4);
            this.IllIIIIllI[i3] = imageView;
            addView(imageView);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0190  */
    /* JADX WARN: Code duplicated, block: B:61:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v3 */
    private void llIIlIlIIl() {
        float f;
        float f2;
        float f3;
        float f4;
        AnimationSet animationSet;
        float f5;
        if (this.IlIllIlllI || this.llIIlIlIIl.isEmpty()) {
            return;
        }
        int i = 1;
        this.IlIllIlllI = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        while (true) {
            Pair pair = (Pair) this.llIIlIlIIl.poll();
            if (pair == null) {
                break;
            }
            if (((Long) pair.second).longValue() + 1500 > jCurrentTimeMillis) {
                arrayList.add((Point) pair.first);
            }
            i = 1;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        while (arrayList.size() > this.IllIIIllII) {
            arrayList.remove(this.lIlIIIIlIl.nextInt(arrayList.size()));
        }
        int i2 = 2;
        int size = arrayList.size() * 2;
        float[] fArr = new float[size];
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            Point point = (Point) arrayList.get(i4);
            int i5 = i4 * 2;
            fArr[i5] = point.getX();
            fArr[i5 + i] = point.getY();
        }
        int i6 = size / 2;
        int i7 = this.lIIIIIllll;
        int i8 = 9;
        long j = (long) (((i7 == i || i7 == 9) ? this.IIlIIIllIl / this.llIIIlllll : this.llIIlIIlll / this.llIIIlllll) * 150.0f);
        ArrayList arrayList2 = new ArrayList(i6);
        Animation.AnimationListener animationListener = new Animation.AnimationListener() { // from class: com.microblink.blinkcard.view.ocrResult.OcrResultDotsView.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OcrResultDotsView.this.IlIllIlllI = false;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        int i9 = 0;
        while (i9 < i6) {
            int i10 = this.lIIIIIllll;
            if (i10 != 0) {
                if (i10 == i) {
                    float f6 = this.llIIlIIlll;
                    int i11 = i9 * 2;
                    f5 = f6 - (fArr[i11 + 1] * f6);
                    f2 = this.IIlIIIllIl * fArr[i11];
                } else if (i10 == 8) {
                    float f7 = this.llIIlIIlll;
                    int i12 = i9 * 2;
                    f5 = f7 - (fArr[i12] * f7);
                    float f8 = this.IIlIIIllIl;
                    f2 = f8 - (fArr[i12 + i] * f8);
                } else {
                    if (i10 != i8) {
                        Log.w(this, "Can't draw ocr dots for host activity orientation: " + this.lIIIIIllll, new Object[i3]);
                        this.IlIllIlllI = i3;
                        return;
                    }
                    int i13 = i9 * 2;
                    f = fArr[i13 + 1] * this.llIIlIIlll;
                    float f9 = this.IIlIIIllIl;
                    f2 = f9 - (fArr[i13] * f9);
                }
                f = f5;
            } else {
                int i14 = i9 * 2;
                f = fArr[i14] * this.llIIlIIlll;
                f2 = this.IIlIIIllIl * fArr[i14 + i];
            }
            int i15 = AnonymousClass4.llIIlIlIIl[this.lllIIIlIlI.ordinal()];
            if (i15 == i) {
                f3 = f / this.llIIlIIlll;
            } else if (i15 != i2) {
                if (i15 == 3) {
                    f3 = f2 / this.IIlIIIllIl;
                } else {
                    if (i15 != 4) {
                        Log.w(this, "Can't draw ocr dots for recognizer orientation: " + this.lllIIIlIlI, new Object[i3]);
                        this.IlIllIlllI = i3;
                        return;
                    }
                    f4 = (1.0f - (f2 / this.IIlIIIllIl)) * j;
                    arrayList2 = arrayList2;
                }
                long j2 = (long) f4;
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                float f10 = f;
                alphaAnimation.setDuration(200L);
                alphaAnimation.setStartOffset(j2);
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setDuration(200L);
                alphaAnimation2.setStartOffset(j2 + 200);
                TranslateAnimation translateAnimation = new TranslateAnimation(f10, f10, f2, f2);
                translateAnimation.setDuration(0L);
                animationSet = new AnimationSet(false);
                animationSet.addAnimation(alphaAnimation);
                animationSet.addAnimation(alphaAnimation2);
                animationSet.addAnimation(translateAnimation);
                if (i9 == i6 - 1) {
                    animationSet.setStartOffset(0L);
                    animationSet.setDuration(j);
                    animationSet.setAnimationListener(animationListener);
                } else {
                    final ImageView imageView = this.IllIIIIllI[i9];
                    animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: com.microblink.blinkcard.view.ocrResult.OcrResultDotsView.2
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            imageView.setVisibility(4);
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                            imageView.setVisibility(0);
                        }
                    });
                }
                ArrayList arrayList3 = arrayList2;
                arrayList3.add(animationSet);
                i9++;
                arrayList2 = arrayList3;
                i3 = 0;
                i = 1;
                i2 = 2;
                i8 = 9;
            } else {
                f3 = 1.0f - (f / this.llIIlIIlll);
            }
            f4 = f3 * j;
            long j3 = (long) f4;
            AlphaAnimation alphaAnimation3 = new AlphaAnimation(0.0f, 1.0f);
            float f11 = f;
            alphaAnimation3.setDuration(200L);
            alphaAnimation3.setStartOffset(j3);
            AlphaAnimation alphaAnimation4 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation4.setDuration(200L);
            alphaAnimation4.setStartOffset(j3 + 200);
            TranslateAnimation translateAnimation2 = new TranslateAnimation(f11, f11, f2, f2);
            translateAnimation2.setDuration(0L);
            animationSet = new AnimationSet(false);
            animationSet.addAnimation(alphaAnimation3);
            animationSet.addAnimation(alphaAnimation4);
            animationSet.addAnimation(translateAnimation2);
            if (i9 == i6 - 1) {
                animationSet.setStartOffset(0L);
                animationSet.setDuration(j);
                animationSet.setAnimationListener(animationListener);
            } else {
                final ImageView imageView2 = this.IllIIIIllI[i9];
                animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: com.microblink.blinkcard.view.ocrResult.OcrResultDotsView.2
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        imageView2.setVisibility(4);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        imageView2.setVisibility(0);
                    }
                });
            }
            ArrayList arrayList4 = arrayList2;
            arrayList4.add(animationSet);
            i9++;
            arrayList2 = arrayList4;
            i3 = 0;
            i = 1;
            i2 = 2;
            i8 = 9;
        }
        final ArrayList arrayList5 = arrayList2;
        this.IlIllIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.view.ocrResult.OcrResultDotsView.3
            @Override // java.lang.Runnable
            public void run() {
                for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                    OcrResultDotsView.this.IllIIIIllI[i16].startAnimation((Animation) arrayList5.get(i16));
                }
            }
        });
    }
}
