package apptentive.com.android.feedback.messagecenter.view.custom;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u0000 \u009e\u00012\u00020\u0001:\u0014\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010H\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u0007H\u0016J\u0010\u0010J\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u0007H\u0016J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u00020LH\u0002J\b\u0010P\u001a\u00020LH\u0002J\b\u0010Q\u001a\u00020LH\u0002J\u0012\u0010R\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\u0012\u0010U\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J \u0010V\u001a\u00020\n2\u0006\u0010W\u001a\u00020\n2\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\nH\u0002J(\u0010Z\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n2\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\nH\u0002J\b\u0010]\u001a\u00020AH\u0016JB\u0010^\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n2\u0006\u0010_\u001a\u00020\n2\u0006\u0010`\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u00072\b\u0010c\u001a\u0004\u0018\u00010/H\u0002J\u0010\u0010d\u001a\u00020L2\u0006\u0010e\u001a\u00020fH\u0016J\u0010\u0010g\u001a\u00020L2\u0006\u0010h\u001a\u00020iH\u0014J\u0018\u0010j\u001a\u00020L2\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u0007H\u0014J\u0010\u0010m\u001a\u00020L2\u0006\u0010n\u001a\u00020oH\u0014J\b\u0010p\u001a\u00020oH\u0014J(\u0010q\u001a\u00020L2\u0006\u0010r\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u00072\u0006\u0010u\u001a\u00020\u0007H\u0014J\u0012\u0010v\u001a\u00020\u001a2\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\b\u0010w\u001a\u00020LH\u0002J\b\u0010x\u001a\u00020LH\u0002J(\u0010y\u001a\u00020L2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\n2\u0006\u0010}\u001a\u00020\n2\u0006\u0010~\u001a\u00020\u001aH\u0002J\u0014\u0010\u007f\u001a\u00020L2\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016J\u0013\u0010\u0082\u0001\u001a\u00020L2\b\u0010S\u001a\u0004\u0018\u00010TH\u0016J\u0012\u0010\u0083\u0001\u001a\u00020L2\u0007\u0010\u0084\u0001\u001a\u00020\u0007H\u0016J\u0015\u0010\u0085\u0001\u001a\u00020L2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016J\u0012\u0010\u0088\u0001\u001a\u00020L2\u0007\u0010\u0089\u0001\u001a\u00020\nH\u0002J\u0014\u0010\u008a\u0001\u001a\u00020L2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010DH\u0016J\u0012\u0010\u008c\u0001\u001a\u00020L2\u0007\u0010\u008d\u0001\u001a\u00020AH\u0016J\u0011\u0010\u008e\u0001\u001a\u00020L2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J$\u0010\u008f\u0001\u001a\u00020\u00072\u0007\u0010\u0090\u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u0007\u0010\u0092\u0001\u001a\u00020\u0007H\u0002J\u0012\u0010\u0093\u0001\u001a\u00020L2\u0007\u0010\u0094\u0001\u001a\u00020\u0000H\u0002J-\u0010\u0093\u0001\u001a\u00020L2\u0007\u0010\u0095\u0001\u001a\u00020\n2\u0006\u0010|\u001a\u00020\n2\u0006\u0010}\u001a\u00020\n2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010AH\u0002J\u001b\u0010\u0097\u0001\u001a\u00020:2\u0007\u0010\u0098\u0001\u001a\u00020\n2\u0007\u0010\u0099\u0001\u001a\u00020\nH\u0002J$\u0010\u009a\u0001\u001a\u00020:2\u0007\u0010\u009b\u0001\u001a\u00020\n2\u0007\u0010\u009c\u0001\u001a\u00020\n2\u0007\u0010\u009d\u0001\u001a\u00020\u001aH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u000e\u0010=\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¨\u0001"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentZoom", "", "delayedZoomVariables", "Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$ZoomVariables;", "doubleTapScale", "fling", "Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$Fling;", "floatMatrix", "", "gestureDetector", "Landroid/view/GestureDetector;", "imageActionState", "Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$ImageActionState;", "imageHeight", "getImageHeight", "()F", "imageRenderedAtLeastOnce", "", "imageWidth", "getImageWidth", "isRotateImageToFitScreen", "isZoomEnabled", "isZoomed", "()Z", "matchViewHeight", "matchViewWidth", "maxScale", "maxScaleIsSetByMultiplier", "maxScaleMultiplier", "minScale", "min", "minZoom", "getMinZoom", "setMinZoom", "(F)V", "onDrawReady", "orientation", "orientationChangeFixedPixel", "Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$FixedPixel;", "orientationJustChanged", "prevMatchViewHeight", "prevMatchViewWidth", "prevMatrix", "Landroid/graphics/Matrix;", "prevViewHeight", "prevViewWidth", "scaleDetector", "Landroid/view/ScaleGestureDetector;", "scrollPosition", "Landroid/graphics/PointF;", "getScrollPosition", "()Landroid/graphics/PointF;", "superMaxScale", "superMinScale", "touchMatrix", "touchScaleType", "Landroid/widget/ImageView$ScaleType;", "userSpecifiedMinScale", "userTouchListener", "Landroid/view/View$OnTouchListener;", "viewHeight", "viewSizeChangeFixedPixel", "viewWidth", "canScrollHorizontally", "direction", "canScrollVertically", "compatPostOnAnimation", "", "runnable", "Ljava/lang/Runnable;", "fitImageToView", "fixScaleTrans", "fixTrans", "getDrawableHeight", "drawable", "Landroid/graphics/drawable/Drawable;", "getDrawableWidth", "getFixDragTrans", "delta", "viewSize", "contentSize", "getFixTrans", "trans", "offset", "getScaleType", "newTranslationAfterChange", "prevImageSize", "imageSize", "prevViewSize", "drawableSize", "sizeChangeFixedPixel", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onRestoreInstanceState", "state", "Landroid/os/Parcelable;", "onSaveInstanceState", "onSizeChanged", "w", "h", "oldw", "oldh", "orientationMismatch", "resetZoom", "savePreviousImageValues", "scaleImage", "deltaScale", "", "focusX", "focusY", "stretchImageToSuper", "setImageBitmap", "bm", "Landroid/graphics/Bitmap;", "setImageDrawable", "setImageResource", "resId", "setImageURI", "uri", "Landroid/net/Uri;", "setMaxZoomRatio", "max", "setOnTouchListener", "onTouchListener", "setScaleType", "type", "setState", "setViewSize", "mode", "size", "drawableWidth", "setZoom", "imageSource", "scale", "scaleType", "transformCoordBitmapToTouch", "bx", "by", "transformCoordTouchToBitmap", "x", "y", "clipToBitmap", "Companion", "CompatScroller", "DoubleTapZoom", "FixedPixel", "Fling", "GestureListener", "ImageActionState", "PrivateOnTouchListener", "ScaleListener", "ZoomVariables", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SimpleTouchImageView extends AppCompatImageView {

    @Deprecated
    private static final float AUTOMATIC_MIN_ZOOM = -1.0f;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final int DEFAULT_ZOOM_TIME = 500;

    @Deprecated
    private static final float SUPER_MAX_MULTIPLIER = 1.5f;

    @Deprecated
    private static final float SUPER_MIN_MULTIPLIER = 0.75f;
    private float currentZoom;

    @Nullable
    private ZoomVariables delayedZoomVariables;
    private float doubleTapScale;

    @Nullable
    private Fling fling;

    @NotNull
    private float[] floatMatrix;

    @NotNull
    private GestureDetector gestureDetector;

    @Nullable
    private ImageActionState imageActionState;
    private boolean imageRenderedAtLeastOnce;
    private boolean isRotateImageToFitScreen;
    private boolean isZoomEnabled;
    private float matchViewHeight;
    private float matchViewWidth;
    private float maxScale;
    private boolean maxScaleIsSetByMultiplier;
    private float maxScaleMultiplier;
    private float minScale;
    private boolean onDrawReady;
    private int orientation;

    @Nullable
    private FixedPixel orientationChangeFixedPixel;
    private boolean orientationJustChanged;
    private float prevMatchViewHeight;
    private float prevMatchViewWidth;

    @NotNull
    private Matrix prevMatrix;
    private int prevViewHeight;
    private int prevViewWidth;

    @NotNull
    private ScaleGestureDetector scaleDetector;
    private float superMaxScale;
    private float superMinScale;

    @NotNull
    private Matrix touchMatrix;

    @NotNull
    private ImageView.ScaleType touchScaleType;
    private float userSpecifiedMinScale;

    @Nullable
    private View.OnTouchListener userTouchListener;
    private int viewHeight;

    @Nullable
    private FixedPixel viewSizeChangeFixedPixel;
    private int viewWidth;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$Companion;", "", "()V", "AUTOMATIC_MIN_ZOOM", "", "DEFAULT_ZOOM_TIME", "", "SUPER_MAX_MULTIPLIER", "SUPER_MIN_MULTIPLIER", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\fJF\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\fR\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$CompatScroller;", "", "context", "Landroid/content/Context;", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;Landroid/content/Context;)V", "currX", "", "getCurrX", "()I", "currY", "getCurrY", "isFinished", "", "()Z", "overScroller", "Landroid/widget/OverScroller;", "getOverScroller", "()Landroid/widget/OverScroller;", "setOverScroller", "(Landroid/widget/OverScroller;)V", "computeScrollOffset", "fling", "", "startX", "startY", "velocityX", "velocityY", "minX", "maxX", "minY", "maxY", "forceFinished", "finished", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class CompatScroller {

        @NotNull
        private OverScroller overScroller;

        public CompatScroller(Context context) {
            this.overScroller = new OverScroller(context);
        }

        public final boolean computeScrollOffset() {
            this.overScroller.computeScrollOffset();
            return this.overScroller.computeScrollOffset();
        }

        public final void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
            this.overScroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
        }

        public final void forceFinished(boolean finished) {
            this.overScroller.forceFinished(finished);
        }

        public final int getCurrX() {
            return this.overScroller.getCurrX();
        }

        public final int getCurrY() {
            return this.overScroller.getCurrY();
        }

        @NotNull
        public final OverScroller getOverScroller() {
            return this.overScroller;
        }

        public final boolean isFinished() {
            return this.overScroller.isFinished();
        }

        public final void setOverScroller(@NotNull OverScroller overScroller) {
            Intrinsics.checkNotNullParameter(overScroller, "<set-?>");
            this.overScroller = overScroller;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0003H\u0002R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$DoubleTapZoom;", "Ljava/lang/Runnable;", "targetZoom", "", "focusX", "focusY", "stretchImageToSuper", "", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;FFFZ)V", "bitmapX", "bitmapY", "endTouch", "Landroid/graphics/PointF;", "interpolator", "Landroid/view/animation/AccelerateDecelerateInterpolator;", "startTime", "", "startTouch", "startZoom", "calculateDeltaScale", "", "t", "interpolate", "run", "", "translateImageToCenterTouchPosition", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class DoubleTapZoom implements Runnable {
        private final float bitmapX;
        private final float bitmapY;

        @NotNull
        private final PointF endTouch;

        @NotNull
        private final AccelerateDecelerateInterpolator interpolator = new AccelerateDecelerateInterpolator();
        private final long startTime;

        @NotNull
        private final PointF startTouch;
        private final float startZoom;
        private final boolean stretchImageToSuper;
        private final float targetZoom;

        public DoubleTapZoom(float f, float f2, float f3, boolean z) {
            SimpleTouchImageView.this.setState(ImageActionState.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = SimpleTouchImageView.this.currentZoom;
            this.targetZoom = f;
            this.stretchImageToSuper = z;
            PointF pointFTransformCoordTouchToBitmap = SimpleTouchImageView.this.transformCoordTouchToBitmap(f2, f3, false);
            float f4 = pointFTransformCoordTouchToBitmap.x;
            this.bitmapX = f4;
            float f5 = pointFTransformCoordTouchToBitmap.y;
            this.bitmapY = f5;
            this.startTouch = SimpleTouchImageView.this.transformCoordBitmapToTouch(f4, f5);
            this.endTouch = new PointF(SimpleTouchImageView.this.viewWidth / 2, SimpleTouchImageView.this.viewHeight / 2);
        }

        private final double calculateDeltaScale(float t) {
            float f = this.startZoom;
            return (((double) f) + (((double) t) * ((double) (this.targetZoom - f)))) / ((double) SimpleTouchImageView.this.currentZoom);
        }

        private final float interpolate() {
            return this.interpolator.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / 500.0f));
        }

        private final void translateImageToCenterTouchPosition(float t) {
            PointF pointF = this.startTouch;
            float f = pointF.x;
            PointF pointF2 = this.endTouch;
            float f2 = f + ((pointF2.x - f) * t);
            float f3 = pointF.y;
            float f4 = f3 + (t * (pointF2.y - f3));
            PointF pointFTransformCoordBitmapToTouch = SimpleTouchImageView.this.transformCoordBitmapToTouch(this.bitmapX, this.bitmapY);
            SimpleTouchImageView.this.touchMatrix.postTranslate(f2 - pointFTransformCoordBitmapToTouch.x, f4 - pointFTransformCoordBitmapToTouch.y);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.ImageView, apptentive.com.android.feedback.messagecenter.view.custom.SimpleTouchImageView] */
        @Override // java.lang.Runnable
        public void run() {
            if (SimpleTouchImageView.this.getDrawable() == null) {
                SimpleTouchImageView.this.setState(ImageActionState.NONE);
                return;
            }
            float fInterpolate = interpolate();
            SimpleTouchImageView.this.scaleImage(calculateDeltaScale(fInterpolate), this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(fInterpolate);
            SimpleTouchImageView.this.fixScaleTrans();
            ?? r1 = SimpleTouchImageView.this;
            r1.setImageMatrix(((SimpleTouchImageView) r1).touchMatrix);
            if (fInterpolate < 1.0f) {
                SimpleTouchImageView.this.compatPostOnAnimation(this);
            } else {
                SimpleTouchImageView.this.setState(ImageActionState.NONE);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$FixedPixel;", "", "(Ljava/lang/String;I)V", "CENTER", "TOP_LEFT", "BOTTOM_RIGHT", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum FixedPixel {
        CENTER,
        TOP_LEFT,
        BOTTOM_RIGHT
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001e\u0010\u000e\u001a\u00060\u000fR\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$Fling;", "Ljava/lang/Runnable;", "velocityX", "", "velocityY", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;II)V", "currX", "getCurrX", "()I", "setCurrX", "(I)V", "currY", "getCurrY", "setCurrY", "scroller", "Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$CompatScroller;", "Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;", "getScroller", "()Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$CompatScroller;", "setScroller", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$CompatScroller;)V", "cancelFling", "", "run", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class Fling implements Runnable {
        private int currX;
        private int currY;

        @NotNull
        private CompatScroller scroller;

        /* JADX WARN: Multi-variable type inference failed */
        public Fling(int i, int i2) {
            int imageWidth;
            int i3;
            int imageHeight;
            int i4;
            SimpleTouchImageView.this.setState(ImageActionState.FLING);
            this.scroller = SimpleTouchImageView.this.new CompatScroller(SimpleTouchImageView.this.getContext());
            SimpleTouchImageView.this.touchMatrix.getValues(SimpleTouchImageView.this.floatMatrix);
            int imageWidth2 = (int) SimpleTouchImageView.this.floatMatrix[2];
            int i5 = (int) SimpleTouchImageView.this.floatMatrix[5];
            if (SimpleTouchImageView.this.isRotateImageToFitScreen && SimpleTouchImageView.this.orientationMismatch(SimpleTouchImageView.this.getDrawable())) {
                imageWidth2 -= (int) SimpleTouchImageView.this.getImageWidth();
            }
            int i6 = imageWidth2;
            if (SimpleTouchImageView.this.getImageWidth() > SimpleTouchImageView.this.viewWidth) {
                imageWidth = SimpleTouchImageView.this.viewWidth - ((int) SimpleTouchImageView.this.getImageWidth());
                i3 = 0;
            } else {
                imageWidth = i6;
                i3 = imageWidth;
            }
            if (SimpleTouchImageView.this.getImageHeight() > SimpleTouchImageView.this.viewHeight) {
                imageHeight = SimpleTouchImageView.this.viewHeight - ((int) SimpleTouchImageView.this.getImageHeight());
                i4 = 0;
            } else {
                imageHeight = i5;
                i4 = imageHeight;
            }
            this.scroller.fling(i6, i5, i, i2, imageWidth, i3, imageHeight, i4);
            this.currX = i6;
            this.currY = i5;
        }

        public final void cancelFling() {
            SimpleTouchImageView.this.setState(ImageActionState.NONE);
            this.scroller.forceFinished(true);
        }

        public final int getCurrX() {
            return this.currX;
        }

        public final int getCurrY() {
            return this.currY;
        }

        @NotNull
        public final CompatScroller getScroller() {
            return this.scroller;
        }

        /* JADX WARN: Type inference failed for: r0v9, types: [android.widget.ImageView, apptentive.com.android.feedback.messagecenter.view.custom.SimpleTouchImageView] */
        @Override // java.lang.Runnable
        public void run() {
            if (!this.scroller.isFinished() && this.scroller.computeScrollOffset()) {
                int currX = this.scroller.getCurrX();
                int currY = this.scroller.getCurrY();
                int i = currX - this.currX;
                int i2 = currY - this.currY;
                this.currX = currX;
                this.currY = currY;
                SimpleTouchImageView.this.touchMatrix.postTranslate(i, i2);
                SimpleTouchImageView.this.fixTrans();
                ?? r0 = SimpleTouchImageView.this;
                r0.setImageMatrix(((SimpleTouchImageView) r0).touchMatrix);
                SimpleTouchImageView.this.compatPostOnAnimation(this);
            }
        }

        public final void setCurrX(int i) {
            this.currX = i;
        }

        public final void setCurrY(int i) {
            this.currY = i;
        }

        public final void setScroller(@NotNull CompatScroller compatScroller) {
            Intrinsics.checkNotNullParameter(compatScroller, "<set-?>");
            this.scroller = compatScroller;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J*\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;)V", "onDoubleTap", "", "e", "Landroid/view/MotionEvent;", "onFling", "e1", "e2", "velocityX", "", "velocityY", "onLongPress", "", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            if (!SimpleTouchImageView.this.isZoomEnabled || SimpleTouchImageView.this.imageActionState != ImageActionState.NONE) {
                return false;
            }
            float f = SimpleTouchImageView.this.doubleTapScale == 0.0f ? SimpleTouchImageView.this.maxScale : SimpleTouchImageView.this.doubleTapScale;
            if (SimpleTouchImageView.this.currentZoom != SimpleTouchImageView.this.minScale) {
                f = SimpleTouchImageView.this.minScale;
            }
            SimpleTouchImageView.this.compatPostOnAnimation(SimpleTouchImageView.this.new DoubleTapZoom(f, e.getX(), e.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float velocityX, float velocityY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            Fling fling = SimpleTouchImageView.this.fling;
            if (fling != null) {
                fling.cancelFling();
            }
            SimpleTouchImageView simpleTouchImageView = SimpleTouchImageView.this;
            Fling fling2 = simpleTouchImageView.new Fling((int) velocityX, (int) velocityY);
            SimpleTouchImageView.this.compatPostOnAnimation(fling2);
            simpleTouchImageView.fling = fling2;
            return super.onFling(e1, e2, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            SimpleTouchImageView.this.performLongClick();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$ImageActionState;", "", "(Ljava/lang/String;I)V", "NONE", "DRAG", "ZOOM", "FLING", "ANIMATE_ZOOM", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private enum ImageActionState {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$PrivateOnTouchListener;", "Landroid/view/View$OnTouchListener;", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;)V", "last", "Landroid/graphics/PointF;", "onTouch", "", "v", "Landroid/view/View;", TextModalViewModel.CODE_POINT_EVENT, "Landroid/view/MotionEvent;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class PrivateOnTouchListener implements View.OnTouchListener {

        @NotNull
        private final PointF last = new PointF();

        public PrivateOnTouchListener() {
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
        /* JADX WARN: Type inference failed for: r0v15, types: [android.widget.ImageView, apptentive.com.android.feedback.messagecenter.view.custom.SimpleTouchImageView] */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@NotNull View v, @NotNull MotionEvent event) {
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
            if (SimpleTouchImageView.this.getDrawable() == null) {
                SimpleTouchImageView.this.setState(ImageActionState.NONE);
                return false;
            }
            if (SimpleTouchImageView.this.isZoomEnabled) {
                SimpleTouchImageView.this.scaleDetector.onTouchEvent(event);
            }
            SimpleTouchImageView.this.gestureDetector.onTouchEvent(event);
            PointF pointF = new PointF(event.getX(), event.getY());
            ImageActionState imageActionState = SimpleTouchImageView.this.imageActionState;
            ImageActionState imageActionState2 = ImageActionState.NONE;
            if (imageActionState == imageActionState2 || SimpleTouchImageView.this.imageActionState == ImageActionState.DRAG || SimpleTouchImageView.this.imageActionState == ImageActionState.FLING) {
                int action = event.getAction();
                if (action == 0) {
                    this.last.set(pointF);
                    Fling fling = SimpleTouchImageView.this.fling;
                    if (fling != null) {
                        fling.cancelFling();
                    }
                    SimpleTouchImageView.this.setState(ImageActionState.DRAG);
                } else if (action == 1) {
                    SimpleTouchImageView.this.setState(imageActionState2);
                } else if (action != 2) {
                    if (action == 6) {
                        SimpleTouchImageView.this.setState(imageActionState2);
                    }
                } else if (SimpleTouchImageView.this.imageActionState == ImageActionState.DRAG) {
                    float f = pointF.x;
                    PointF pointF2 = this.last;
                    float f2 = f - pointF2.x;
                    float f3 = pointF.y - pointF2.y;
                    SimpleTouchImageView simpleTouchImageView = SimpleTouchImageView.this;
                    float fixDragTrans = simpleTouchImageView.getFixDragTrans(f2, simpleTouchImageView.viewWidth, SimpleTouchImageView.this.getImageWidth());
                    SimpleTouchImageView simpleTouchImageView2 = SimpleTouchImageView.this;
                    SimpleTouchImageView.this.touchMatrix.postTranslate(fixDragTrans, simpleTouchImageView2.getFixDragTrans(f3, simpleTouchImageView2.viewHeight, SimpleTouchImageView.this.getImageHeight()));
                    SimpleTouchImageView.this.fixTrans();
                    this.last.set(pointF.x, pointF.y);
                }
            }
            ?? r0 = SimpleTouchImageView.this;
            r0.setImageMatrix(((SimpleTouchImageView) r0).touchMatrix);
            View.OnTouchListener onTouchListener = SimpleTouchImageView.this.userTouchListener;
            if (onTouchListener != null) {
                onTouchListener.onTouch(v, event);
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "(Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView;)V", "onScale", "", "detector", "Landroid/view/ScaleGestureDetector;", "onScaleBegin", "onScaleEnd", "", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            SimpleTouchImageView.this.scaleImage(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY(), true);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            SimpleTouchImageView.this.setState(ImageActionState.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            super.onScaleEnd(detector);
            SimpleTouchImageView.this.setState(ImageActionState.NONE);
            float f = SimpleTouchImageView.this.currentZoom;
            boolean z = true;
            if (SimpleTouchImageView.this.currentZoom > SimpleTouchImageView.this.maxScale) {
                f = SimpleTouchImageView.this.maxScale;
            } else if (SimpleTouchImageView.this.currentZoom < SimpleTouchImageView.this.minScale) {
                f = SimpleTouchImageView.this.minScale;
            } else {
                z = false;
            }
            float f2 = f;
            if (z) {
                SimpleTouchImageView simpleTouchImageView = SimpleTouchImageView.this;
                SimpleTouchImageView.this.compatPostOnAnimation(simpleTouchImageView.new DoubleTapZoom(f2, simpleTouchImageView.viewWidth / 2, SimpleTouchImageView.this.viewHeight / 2, true));
            }
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/SimpleTouchImageView$ZoomVariables;", "", "scale", "", "focusX", "focusY", "scaleType", "Landroid/widget/ImageView$ScaleType;", "(FFFLandroid/widget/ImageView$ScaleType;)V", "getFocusX", "()F", "setFocusX", "(F)V", "getFocusY", "setFocusY", "getScale", "setScale", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final /* data */ class ZoomVariables {
        private float focusX;
        private float focusY;
        private float scale;

        @Nullable
        private ImageView.ScaleType scaleType;

        public ZoomVariables(float f, float f2, float f3, @Nullable ImageView.ScaleType scaleType) {
            this.scale = f;
            this.focusX = f2;
            this.focusY = f3;
            this.scaleType = scaleType;
        }

        public static /* synthetic */ ZoomVariables copy$default(ZoomVariables zoomVariables, float f, float f2, float f3, ImageView.ScaleType scaleType, int i, Object obj) {
            if ((i & 1) != 0) {
                f = zoomVariables.scale;
            }
            if ((i & 2) != 0) {
                f2 = zoomVariables.focusX;
            }
            if ((i & 4) != 0) {
                f3 = zoomVariables.focusY;
            }
            if ((i & 8) != 0) {
                scaleType = zoomVariables.scaleType;
            }
            return zoomVariables.copy(f, f2, f3, scaleType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getFocusX() {
            return this.focusX;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getFocusY() {
            return this.focusY;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ImageView.ScaleType getScaleType() {
            return this.scaleType;
        }

        @NotNull
        public final ZoomVariables copy(float scale, float focusX, float focusY, @Nullable ImageView.ScaleType scaleType) {
            return new ZoomVariables(scale, focusX, focusY, scaleType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ZoomVariables)) {
                return false;
            }
            ZoomVariables zoomVariables = (ZoomVariables) other;
            return Float.compare(this.scale, zoomVariables.scale) == 0 && Float.compare(this.focusX, zoomVariables.focusX) == 0 && Float.compare(this.focusY, zoomVariables.focusY) == 0 && this.scaleType == zoomVariables.scaleType;
        }

        public final float getFocusX() {
            return this.focusX;
        }

        public final float getFocusY() {
            return this.focusY;
        }

        public final float getScale() {
            return this.scale;
        }

        @Nullable
        public final ImageView.ScaleType getScaleType() {
            return this.scaleType;
        }

        public int hashCode() {
            int iHashCode = ((((Float.hashCode(this.scale) * 31) + Float.hashCode(this.focusX)) * 31) + Float.hashCode(this.focusY)) * 31;
            ImageView.ScaleType scaleType = this.scaleType;
            return iHashCode + (scaleType == null ? 0 : scaleType.hashCode());
        }

        public final void setFocusX(float f) {
            this.focusX = f;
        }

        public final void setFocusY(float f) {
            this.focusY = f;
        }

        public final void setScale(float f) {
            this.scale = f;
        }

        public final void setScaleType(@Nullable ImageView.ScaleType scaleType) {
            this.scaleType = scaleType;
        }

        @NotNull
        public String toString() {
            return "ZoomVariables(scale=" + this.scale + ", focusX=" + this.focusX + ", focusY=" + this.focusY + ", scaleType=" + this.scaleType + ')';
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SimpleTouchImageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void compatPostOnAnimation(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void fitImageToView() {
        FixedPixel fixedPixel = this.orientationJustChanged ? this.orientationChangeFixedPixel : this.viewSizeChangeFixedPixel;
        this.orientationJustChanged = false;
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.touchMatrix == null || this.prevMatrix == null) {
            return;
        }
        if (this.userSpecifiedMinScale == AUTOMATIC_MIN_ZOOM) {
            setMinZoom(AUTOMATIC_MIN_ZOOM);
            float f = this.currentZoom;
            float f2 = this.minScale;
            if (f < f2) {
                this.currentZoom = f2;
            }
        }
        int drawableWidth = getDrawableWidth(drawable);
        int drawableHeight = getDrawableHeight(drawable);
        float f3 = drawableWidth;
        float fMax = this.viewWidth / f3;
        float f4 = drawableHeight;
        float f5 = this.viewHeight / f4;
        ImageView.ScaleType scaleType = this.touchScaleType;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        switch (iArr[scaleType.ordinal()]) {
            case 1:
                fMax = 1.0f;
                break;
            case 2:
                fMax = Math.max(fMax, f5);
                break;
            case 3:
                float fMin = Math.min(1.0f, Math.min(fMax, f5));
                fMax = Math.min(fMin, fMin);
                break;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
            case 5:
            case 6:
                fMax = Math.min(fMax, f5);
                break;
            default:
                int i = this.viewWidth;
                float f6 = i - (fMax * f3);
                int i2 = this.viewHeight;
                float f7 = i2 - (f5 * f4);
                this.matchViewWidth = i - f6;
                this.matchViewHeight = i2 - f7;
                if (!isZoomed() || this.imageRenderedAtLeastOnce) {
                    if (this.prevMatchViewWidth != 0.0f || this.prevMatchViewHeight == 0.0f) {
                        savePreviousImageValues();
                    }
                    this.prevMatrix.getValues(this.floatMatrix);
                    float[] fArr = this.floatMatrix;
                    float f8 = this.matchViewWidth / f3;
                    float f9 = this.currentZoom;
                    fArr[0] = f8 * f9;
                    fArr[4] = (this.matchViewHeight / f4) * f9;
                    float f10 = fArr[2];
                    float f11 = fArr[5];
                    this.floatMatrix[2] = newTranslationAfterChange(f10, this.prevMatchViewWidth * f9, getImageWidth(), this.prevViewWidth, this.viewWidth, drawableWidth, fixedPixel);
                    this.floatMatrix[5] = newTranslationAfterChange(f11, this.currentZoom * this.prevMatchViewHeight, getImageHeight(), this.prevViewHeight, this.viewHeight, drawableHeight, fixedPixel);
                    this.touchMatrix.setValues(this.floatMatrix);
                } else {
                    if (this.isRotateImageToFitScreen && orientationMismatch(drawable)) {
                        this.touchMatrix.setRotate(90.0f);
                        this.touchMatrix.postTranslate(f3, 0.0f);
                        this.touchMatrix.postScale(fMax, f5);
                    } else {
                        this.touchMatrix.setScale(fMax, f5);
                    }
                    int i3 = iArr[this.touchScaleType.ordinal()];
                    if (i3 == 5) {
                        this.touchMatrix.postTranslate(0.0f, 0.0f);
                    } else if (i3 != 6) {
                        float f12 = 2;
                        this.touchMatrix.postTranslate(f6 / f12, f7 / f12);
                    } else {
                        this.touchMatrix.postTranslate(f6, f7);
                    }
                    this.currentZoom = 1.0f;
                }
                fixTrans();
                setImageMatrix(this.touchMatrix);
        }
        f5 = fMax;
        int i4 = this.viewWidth;
        float f13 = i4 - (fMax * f3);
        int i5 = this.viewHeight;
        float f14 = i5 - (f5 * f4);
        this.matchViewWidth = i4 - f13;
        this.matchViewHeight = i5 - f14;
        if (isZoomed()) {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            this.prevMatrix.getValues(this.floatMatrix);
            float[] fArr2 = this.floatMatrix;
            float f15 = this.matchViewWidth / f3;
            float f16 = this.currentZoom;
            fArr2[0] = f15 * f16;
            fArr2[4] = (this.matchViewHeight / f4) * f16;
            float f17 = fArr2[2];
            float f18 = fArr2[5];
            this.floatMatrix[2] = newTranslationAfterChange(f17, this.prevMatchViewWidth * f16, getImageWidth(), this.prevViewWidth, this.viewWidth, drawableWidth, fixedPixel);
            this.floatMatrix[5] = newTranslationAfterChange(f18, this.currentZoom * this.prevMatchViewHeight, getImageHeight(), this.prevViewHeight, this.viewHeight, drawableHeight, fixedPixel);
            this.touchMatrix.setValues(this.floatMatrix);
        } else {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            this.prevMatrix.getValues(this.floatMatrix);
            float[] fArr3 = this.floatMatrix;
            float f19 = this.matchViewWidth / f3;
            float f110 = this.currentZoom;
            fArr3[0] = f19 * f110;
            fArr3[4] = (this.matchViewHeight / f4) * f110;
            float f111 = fArr3[2];
            float f112 = fArr3[5];
            this.floatMatrix[2] = newTranslationAfterChange(f111, this.prevMatchViewWidth * f110, getImageWidth(), this.prevViewWidth, this.viewWidth, drawableWidth, fixedPixel);
            this.floatMatrix[5] = newTranslationAfterChange(f112, this.currentZoom * this.prevMatchViewHeight, getImageHeight(), this.prevViewHeight, this.viewHeight, drawableHeight, fixedPixel);
            this.touchMatrix.setValues(this.floatMatrix);
        }
        fixTrans();
        setImageMatrix(this.touchMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void fixScaleTrans() {
        fixTrans();
        this.touchMatrix.getValues(this.floatMatrix);
        float imageWidth = getImageWidth();
        int i = this.viewWidth;
        if (imageWidth < i) {
            float imageWidth2 = (i - getImageWidth()) / 2;
            if (this.isRotateImageToFitScreen && orientationMismatch(getDrawable())) {
                imageWidth2 += getImageWidth();
            }
            this.floatMatrix[2] = imageWidth2;
        }
        float imageHeight = getImageHeight();
        int i2 = this.viewHeight;
        if (imageHeight < i2) {
            this.floatMatrix[5] = (i2 - getImageHeight()) / 2;
        }
        this.touchMatrix.setValues(this.floatMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void fixTrans() {
        this.touchMatrix.getValues(this.floatMatrix);
        float[] fArr = this.floatMatrix;
        this.touchMatrix.postTranslate(getFixTrans(fArr[2], this.viewWidth, getImageWidth(), (this.isRotateImageToFitScreen && orientationMismatch(getDrawable())) ? getImageWidth() : 0.0f), getFixTrans(fArr[5], this.viewHeight, getImageHeight(), 0.0f));
    }

    private final int getDrawableHeight(Drawable drawable) {
        if (orientationMismatch(drawable) && this.isRotateImageToFitScreen) {
            if (drawable != null) {
                return drawable.getIntrinsicWidth();
            }
            return 0;
        }
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    private final int getDrawableWidth(Drawable drawable) {
        if (orientationMismatch(drawable) && this.isRotateImageToFitScreen) {
            if (drawable != null) {
                return drawable.getIntrinsicHeight();
            }
            return 0;
        }
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getFixDragTrans(float delta, float viewSize, float contentSize) {
        if (contentSize <= viewSize) {
            return 0.0f;
        }
        return delta;
    }

    private final float getFixTrans(float trans, float viewSize, float contentSize, float offset) {
        float f;
        if (contentSize <= viewSize) {
            f = (viewSize + offset) - contentSize;
        } else {
            offset = (viewSize + offset) - contentSize;
            f = offset;
        }
        if (trans < offset) {
            return (-trans) + offset;
        }
        if (trans > f) {
            return (-trans) + f;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageHeight() {
        return this.matchViewHeight * this.currentZoom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageWidth() {
        return this.matchViewWidth * this.currentZoom;
    }

    /* JADX INFO: renamed from: getMinZoom, reason: from getter */
    private final float getMinScale() {
        return this.minScale;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return new PointF(0.5f, 0.5f);
        }
        int drawableWidth = getDrawableWidth(drawable);
        int drawableHeight = getDrawableHeight(drawable);
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(this.viewWidth / 2.0f, this.viewHeight / 2.0f, true);
        pointFTransformCoordTouchToBitmap.x /= drawableWidth;
        pointFTransformCoordTouchToBitmap.y /= drawableHeight;
        return pointFTransformCoordTouchToBitmap;
    }

    private final boolean isZoomed() {
        return !(this.currentZoom == 1.0f);
    }

    private final float newTranslationAfterChange(float trans, float prevImageSize, float imageSize, int prevViewSize, int viewSize, int drawableSize, FixedPixel sizeChangeFixedPixel) {
        float f = viewSize;
        float f2 = 0.5f;
        if (imageSize < f) {
            return (f - (drawableSize * this.floatMatrix[0])) * 0.5f;
        }
        if (trans > 0.0f) {
            return -((imageSize - f) * 0.5f);
        }
        if (sizeChangeFixedPixel == FixedPixel.BOTTOM_RIGHT) {
            f2 = 1.0f;
        } else if (sizeChangeFixedPixel == FixedPixel.TOP_LEFT) {
            f2 = 0.0f;
        }
        return -(((((-trans) + (prevViewSize * f2)) / prevImageSize) * imageSize) - (f * f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean orientationMismatch(Drawable drawable) {
        return (this.viewWidth > this.viewHeight) != ((drawable != null ? drawable.getIntrinsicWidth() : 0) > (drawable != null ? drawable.getIntrinsicHeight() : 0));
    }

    private final void resetZoom() {
        this.currentZoom = 1.0f;
        fitImageToView();
    }

    private final void savePreviousImageValues() {
        if (this.viewHeight == 0 || this.viewWidth == 0) {
            return;
        }
        this.touchMatrix.getValues(this.floatMatrix);
        this.prevMatrix.setValues(this.floatMatrix);
        this.prevMatchViewHeight = this.matchViewHeight;
        this.prevMatchViewWidth = this.matchViewWidth;
        this.prevViewHeight = this.viewHeight;
        this.prevViewWidth = this.viewWidth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleImage(double deltaScale, float focusX, float focusY, boolean stretchImageToSuper) {
        float f;
        float f2;
        double d;
        if (stretchImageToSuper) {
            f = this.superMinScale;
            f2 = this.superMaxScale;
        } else {
            f = this.minScale;
            f2 = this.maxScale;
        }
        float f3 = this.currentZoom;
        float f4 = ((float) deltaScale) * f3;
        this.currentZoom = f4;
        if (f4 <= f2) {
            if (f4 < f) {
                this.currentZoom = f;
                d = f;
            }
            float f5 = (float) deltaScale;
            this.touchMatrix.postScale(f5, f5, focusX, focusY);
            fixScaleTrans();
        }
        this.currentZoom = f2;
        d = f2;
        deltaScale = d / ((double) f3);
        float f6 = (float) deltaScale;
        this.touchMatrix.postScale(f6, f6, focusX, focusY);
        fixScaleTrans();
    }

    private final void setMaxZoomRatio(float max) {
        this.maxScaleMultiplier = max;
        float f = this.minScale * max;
        this.maxScale = f;
        this.superMaxScale = f * SUPER_MAX_MULTIPLIER;
        this.maxScaleIsSetByMultiplier = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setMinZoom(float f) {
        this.userSpecifiedMinScale = f;
        if (f == AUTOMATIC_MIN_ZOOM) {
            ImageView.ScaleType scaleType = this.touchScaleType;
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
            if (scaleType == scaleType2 || scaleType == ImageView.ScaleType.CENTER_CROP) {
                Drawable drawable = getDrawable();
                int drawableWidth = getDrawableWidth(drawable);
                int drawableHeight = getDrawableHeight(drawable);
                if (drawable != null && drawableWidth > 0 && drawableHeight > 0) {
                    float f2 = this.viewWidth / drawableWidth;
                    float f3 = this.viewHeight / drawableHeight;
                    this.minScale = this.touchScaleType == scaleType2 ? Math.min(f2, f3) : Math.min(f2, f3) / Math.max(f2, f3);
                }
            } else {
                this.minScale = 1.0f;
            }
        } else {
            this.minScale = f;
        }
        if (this.maxScaleIsSetByMultiplier) {
            setMaxZoomRatio(this.maxScaleMultiplier);
        }
        this.superMinScale = this.minScale * SUPER_MIN_MULTIPLIER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(ImageActionState imageActionState) {
        this.imageActionState = imageActionState;
    }

    private final int setViewSize(int mode, int size, int drawableWidth) {
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : drawableWidth;
        }
        return Math.min(drawableWidth, size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setZoom(float scale, float focusX, float focusY, ImageView.ScaleType scaleType) {
        if (!this.onDrawReady) {
            this.delayedZoomVariables = new ZoomVariables(scale, focusX, focusY, scaleType);
            return;
        }
        if (this.userSpecifiedMinScale == AUTOMATIC_MIN_ZOOM) {
            setMinZoom(AUTOMATIC_MIN_ZOOM);
            float f = this.currentZoom;
            float f2 = this.minScale;
            if (f < f2) {
                this.currentZoom = f2;
            }
        }
        if (scaleType != this.touchScaleType) {
            if (scaleType == null) {
                scaleType = ImageView.ScaleType.MATRIX;
            }
            setScaleType(scaleType);
        }
        resetZoom();
        scaleImage(scale, this.viewWidth / 2.0f, this.viewHeight / 2.0f, true);
        this.touchMatrix.getValues(this.floatMatrix);
        float[] fArr = this.floatMatrix;
        float f3 = this.viewWidth;
        float f4 = this.matchViewWidth;
        float f5 = 2;
        float f6 = scale - 1;
        fArr[2] = ((f3 - f4) / f5) - ((focusX * f6) * f4);
        float f7 = this.viewHeight;
        float f8 = this.matchViewHeight;
        fArr[5] = ((f7 - f8) / f5) - ((focusY * f6) * f8);
        this.touchMatrix.setValues(fArr);
        fixTrans();
        savePreviousImageValues();
        setImageMatrix(this.touchMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final PointF transformCoordBitmapToTouch(float bx, float by) {
        this.touchMatrix.getValues(this.floatMatrix);
        return new PointF(this.floatMatrix[2] + (getImageWidth() * (bx / getDrawable().getIntrinsicWidth())), this.floatMatrix[5] + (getImageHeight() * (by / getDrawable().getIntrinsicHeight())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final PointF transformCoordTouchToBitmap(float x, float y, boolean clipToBitmap) {
        this.touchMatrix.getValues(this.floatMatrix);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.floatMatrix;
        float f = fArr[2];
        float f2 = fArr[5];
        float imageWidth = ((x - f) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((y - f2) * intrinsicHeight) / getImageHeight();
        if (clipToBitmap) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    public boolean canScrollHorizontally(int direction) {
        this.touchMatrix.getValues(this.floatMatrix);
        float f = this.floatMatrix[2];
        if (getImageWidth() < this.viewWidth) {
            return false;
        }
        if (f < AUTOMATIC_MIN_ZOOM || direction >= 0) {
            return (Math.abs(f) + ((float) this.viewWidth)) + ((float) 1) < getImageWidth() || direction <= 0;
        }
        return false;
    }

    public boolean canScrollVertically(int direction) {
        this.touchMatrix.getValues(this.floatMatrix);
        float f = this.floatMatrix[5];
        if (getImageHeight() < this.viewHeight) {
            return false;
        }
        if (f < AUTOMATIC_MIN_ZOOM || direction >= 0) {
            return (Math.abs(f) + ((float) this.viewHeight)) + ((float) 1) < getImageHeight() || direction <= 0;
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: getScaleType, reason: from getter */
    public ImageView.ScaleType getTouchScaleType() {
        return this.touchScaleType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super/*android.view.View*/.onConfigurationChanged(newConfig);
        int i = getResources().getConfiguration().orientation;
        if (i != this.orientation) {
            this.orientationJustChanged = true;
            this.orientation = i;
        }
        savePreviousImageValues();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.onDrawReady = true;
        this.imageRenderedAtLeastOnce = true;
        ZoomVariables zoomVariables = this.delayedZoomVariables;
        if (zoomVariables != null) {
            float scale = zoomVariables != null ? zoomVariables.getScale() : 0.0f;
            ZoomVariables zoomVariables2 = this.delayedZoomVariables;
            float focusX = zoomVariables2 != null ? zoomVariables2.getFocusX() : 0.0f;
            ZoomVariables zoomVariables3 = this.delayedZoomVariables;
            float focusY = zoomVariables3 != null ? zoomVariables3.getFocusY() : 0.0f;
            ZoomVariables zoomVariables4 = this.delayedZoomVariables;
            setZoom(scale, focusX, focusY, zoomVariables4 != null ? zoomVariables4.getScaleType() : null);
            this.delayedZoomVariables = null;
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int drawableWidth = getDrawableWidth(drawable);
        int drawableHeight = getDrawableHeight(drawable);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int viewSize = setViewSize(mode, size, drawableWidth);
        int viewSize2 = setViewSize(mode2, size2, drawableHeight);
        if (!this.orientationJustChanged) {
            savePreviousImageValues();
        }
        setMeasuredDimension((viewSize - getPaddingLeft()) - getPaddingRight(), (viewSize2 - getPaddingTop()) - getPaddingBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(@NotNull Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.currentZoom = bundle.getFloat("saveScale");
            float[] floatArray = bundle.getFloatArray("matrix");
            if (floatArray == null) {
                floatArray = new float[0];
            }
            this.floatMatrix = floatArray;
            this.prevMatrix.setValues(floatArray);
            this.prevMatchViewHeight = bundle.getFloat("matchViewHeight");
            this.prevMatchViewWidth = bundle.getFloat("matchViewWidth");
            this.prevViewHeight = bundle.getInt("viewHeight");
            this.prevViewWidth = bundle.getInt("viewWidth");
            this.imageRenderedAtLeastOnce = bundle.getBoolean("imageRendered");
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                this.viewSizeChangeFixedPixel = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel", FixedPixel.class);
                this.orientationChangeFixedPixel = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel", FixedPixel.class);
            } else {
                this.viewSizeChangeFixedPixel = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel");
                this.orientationChangeFixedPixel = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel");
            }
            if (this.orientation != bundle.getInt("orientation")) {
                this.orientationJustChanged = true;
            }
            if (i < 33) {
                state = bundle.getParcelable("instanceState");
                if (state == null) {
                    state = new Bundle();
                }
            } else {
                state = (Parcelable) bundle.getParcelable("instanceState", Parcelable.class);
                if (state == null) {
                    state = new Bundle();
                }
            }
        }
        super/*android.view.View*/.onRestoreInstanceState(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super/*android.view.View*/.onSaveInstanceState());
        bundle.putInt("orientation", this.orientation);
        bundle.putFloat("saveScale", this.currentZoom);
        bundle.putFloat("matchViewHeight", this.matchViewHeight);
        bundle.putFloat("matchViewWidth", this.matchViewWidth);
        bundle.putInt("viewWidth", this.viewWidth);
        bundle.putInt("viewHeight", this.viewHeight);
        this.touchMatrix.getValues(this.floatMatrix);
        bundle.putFloatArray("matrix", this.floatMatrix);
        bundle.putBoolean("imageRendered", this.imageRenderedAtLeastOnce);
        bundle.putSerializable("viewSizeChangeFixedPixel", this.viewSizeChangeFixedPixel);
        bundle.putSerializable("orientationChangeFixedPixel", this.orientationChangeFixedPixel);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        this.viewWidth = w;
        this.viewHeight = h;
        fitImageToView();
    }

    public void setImageBitmap(@Nullable Bitmap bm) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageBitmap(bm);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setImageResource(int resId) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageResource(resId);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setImageURI(@Nullable Uri uri) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageURI(uri);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setOnTouchListener(@Nullable View.OnTouchListener onTouchListener) {
        this.userTouchListener = onTouchListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScaleType(@NotNull ImageView.ScaleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (type == scaleType) {
            super/*android.widget.ImageView*/.setScaleType(scaleType);
            return;
        }
        this.touchScaleType = type;
        if (this.onDrawReady) {
            setZoom(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SimpleTouchImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SimpleTouchImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SimpleTouchImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentZoom = 1.0f;
        this.touchMatrix = new Matrix();
        this.prevMatrix = new Matrix();
        this.isZoomEnabled = true;
        FixedPixel fixedPixel = FixedPixel.CENTER;
        this.orientationChangeFixedPixel = fixedPixel;
        this.viewSizeChangeFixedPixel = fixedPixel;
        this.minScale = 1.0f;
        this.maxScale = 3.0f;
        this.floatMatrix = new float[9];
        this.orientation = getResources().getConfiguration().orientation;
        this.touchScaleType = ImageView.ScaleType.FIT_CENTER;
        this.scaleDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.gestureDetector = new GestureDetector(context, new GestureListener());
        super/*android.view.View*/.setClickable(true);
        this.superMinScale = this.minScale * SUPER_MIN_MULTIPLIER;
        this.superMaxScale = this.maxScale * SUPER_MAX_MULTIPLIER;
        setImageMatrix(this.touchMatrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(ImageActionState.NONE);
        this.onDrawReady = false;
        super/*android.view.View*/.setOnTouchListener(new PrivateOnTouchListener());
    }

    private final void setZoom(SimpleTouchImageView imageSource) {
        PointF scrollPosition = imageSource.getScrollPosition();
        setZoom(imageSource.currentZoom, scrollPosition.x, scrollPosition.y, imageSource.getTouchScaleType());
    }
}
