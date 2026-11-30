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
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.microblink.blinkcard.geometry.Point;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.results.ocr.CharWithVariants;
import com.microblink.blinkcard.results.ocr.OcrBlock;
import com.microblink.blinkcard.results.ocr.OcrLine;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import of0.f;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@SuppressLint({"ViewConstructor"})
@Instrumented
public class OcrResultDotsView extends ViewGroup implements mf0.b {
    private final ConcurrentLinkedQueue a;
    private final Handler b;
    private final int c;
    private final int d;
    private final ImageView[] e;
    private final SecureRandom f;
    private int g;
    private int h;
    private int i;
    private mf0.a j;
    private boolean k;

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mf0.a.values().length];
            a = iArr;
            try {
                iArr[mf0.a.ORIENTATION_PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[mf0.a.ORIENTATION_PORTRAIT_UPSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[mf0.a.ORIENTATION_LANDSCAPE_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[mf0.a.ORIENTATION_LANDSCAPE_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public OcrResultDotsView(Context context, int i, mf0.a aVar) {
        this(context, i, aVar, 50);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0190  */
    /* JADX WARN: Code duplicated, block: B:61:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v3 */
    private void f() {
        float f;
        float f2;
        float f3;
        float f4;
        AnimationSet animationSet;
        float f5;
        if (this.k || this.a.isEmpty()) {
            return;
        }
        int i = 1;
        this.k = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        while (true) {
            Pair pair = (Pair) this.a.poll();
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
        while (arrayList.size() > this.c) {
            arrayList.remove(this.f.nextInt(arrayList.size()));
        }
        int i2 = 2;
        int size = arrayList.size() * 2;
        float[] fArr = new float[size];
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            Point point = (Point) arrayList.get(i4);
            int i5 = i4 * 2;
            fArr[i5] = point.a();
            fArr[i5 + i] = point.b();
        }
        int i6 = size / 2;
        int i7 = this.i;
        int i8 = 9;
        long j = (long) (((i7 == i || i7 == 9) ? this.h / this.d : this.g / this.d) * 150.0f);
        ArrayList arrayList2 = new ArrayList(i6);
        com.microblink.blinkcard.view.ocrResult.a aVar = new com.microblink.blinkcard.view.ocrResult.a(this);
        int i9 = 0;
        while (i9 < i6) {
            int i10 = this.i;
            if (i10 != 0) {
                if (i10 == i) {
                    float f6 = this.g;
                    int i11 = i9 * 2;
                    f5 = f6 - (fArr[i11 + 1] * f6);
                    f2 = this.h * fArr[i11];
                } else if (i10 == 8) {
                    float f7 = this.g;
                    int i12 = i9 * 2;
                    f5 = f7 - (fArr[i12] * f7);
                    float f8 = this.h;
                    f2 = f8 - (fArr[i12 + i] * f8);
                } else {
                    if (i10 != i8) {
                        com.microblink.blinkcard.util.b.l(this, "Can't draw ocr dots for host activity orientation: " + this.i, new Object[i3]);
                        this.k = i3;
                        return;
                    }
                    int i13 = i9 * 2;
                    f = fArr[i13 + 1] * this.g;
                    float f9 = this.h;
                    f2 = f9 - (fArr[i13] * f9);
                }
                f = f5;
            } else {
                int i14 = i9 * 2;
                f = fArr[i14] * this.g;
                f2 = this.h * fArr[i14 + i];
            }
            int i15 = a.a[this.j.ordinal()];
            if (i15 == i) {
                f3 = f / this.g;
            } else if (i15 != i2) {
                if (i15 == 3) {
                    f3 = f2 / this.h;
                } else {
                    if (i15 != 4) {
                        com.microblink.blinkcard.util.b.l(this, "Can't draw ocr dots for recognizer orientation: " + this.j, new Object[i3]);
                        this.k = i3;
                        return;
                    }
                    f4 = (1.0f - (f2 / this.h)) * j;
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
                    animationSet.setAnimationListener(aVar);
                } else {
                    animationSet.setAnimationListener(new b(this.e[i9]));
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
                f3 = 1.0f - (f / this.g);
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
                animationSet.setAnimationListener(aVar);
            } else {
                animationSet.setAnimationListener(new b(this.e[i9]));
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
        this.b.post(new c(this, arrayList2));
    }

    @Override // mf0.b
    public void a(mf0.a aVar) {
        this.j = aVar;
    }

    public void c(DisplayablePointsDetection displayablePointsDetection) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("method is intended to be called from non-UI thread");
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Iterator<Point> it = displayablePointsDetection.d().a().iterator();
        while (it.hasNext()) {
            this.a.add(new Pair(it.next(), lValueOf));
        }
        f();
    }

    public void d(wf0.a aVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("method is intended to be called from non-UI thread");
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        OcrBlock[] ocrBlockArrC = aVar.b().c();
        if (ocrBlockArrC != null) {
            for (OcrBlock ocrBlock : ocrBlockArrC) {
                OcrLine[] ocrLineArrB = ocrBlock.b();
                if (ocrLineArrB != null) {
                    for (OcrLine ocrLine : ocrLineArrB) {
                        CharWithVariants[] charWithVariantsArrB = ocrLine.b();
                        if (charWithVariantsArrB != null) {
                            for (int i = 1; i < charWithVariantsArrB.length - 1; i++) {
                                RectF rectFI = charWithVariantsArrB[i].b().d().i();
                                aVar.a().mapRect(rectFI);
                                this.a.add(new Pair(new Point(rectFI.centerX(), rectFI.centerY()), lValueOf));
                            }
                        }
                    }
                }
            }
        }
        f();
    }

    public void e() {
        this.a.clear();
    }

    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = (int) (this.d * 0.04761905f);
        this.g = getWidth();
        this.h = getHeight();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                int i7 = i5 / 2;
                childAt.layout(i - i7, i2 - i7, i + i7, i7 + i2);
            }
        }
    }

    public void setDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        this.a.clear();
        c(displayablePointsDetection);
    }

    public void setHostActivityOrientation(int i) {
        this.i = i;
    }

    public void setOcrResult(wf0.a aVar) {
        this.a.clear();
        d(aVar);
    }

    @SuppressLint({"TrulyRandom"})
    public OcrResultDotsView(Context context, int i, mf0.a aVar, int i2) {
        super(context);
        this.a = new ConcurrentLinkedQueue();
        this.g = -1;
        this.h = -1;
        this.i = 1;
        this.j = mf0.a.ORIENTATION_PORTRAIT;
        this.k = false;
        setBackgroundColor(0);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("View must be created from main thread");
        }
        if (i2 <= 0) {
            throw new RuntimeException("mNumberOfDots parameter must be positive number");
        }
        this.c = i2;
        this.f = new SecureRandom();
        this.b = new Handler();
        this.i = i;
        if (aVar != null && aVar != mf0.a.ORIENTATION_UNKNOWN) {
            this.j = aVar;
        }
        this.d = context.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeResource = BitmapFactoryInstrumentation.decodeResource(context.getResources(), f.e);
        this.e = new ImageView[i2];
        for (int i3 = 0; i3 < this.c; i3++) {
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(bitmapDecodeResource);
            imageView.setVisibility(4);
            this.e[i3] = imageView;
            addView(imageView);
        }
    }
}
