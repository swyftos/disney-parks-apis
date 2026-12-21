package com.go.disney.disneycruise.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.tagmanager.DataLayer;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TouchImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 Ã\u00012\u00020\u0001:\u0014Ä\u0001Å\u0001Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Ã\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fJ'\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010#\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J/\u0010/\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J'\u00105\u001a\u0002042\u0006\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020-H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u0002042\u0006\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;H\u0003¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010C¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010F¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u0018H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0019\u0010R\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bR\u0010SJ\u0019\u0010V\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010TH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020XH\u0016¢\u0006\u0004\b\\\u0010]J\u0011\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\b2\u0006\u0010&\u001a\u00020^H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020\b2\u0006\u0010d\u001a\u00020cH\u0014¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020\b2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\b¢\u0006\u0004\bk\u0010\fJ\u0015\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u000f¢\u0006\u0004\bm\u0010nJ%\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000f¢\u0006\u0004\bm\u0010oJ/\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000f2\b\u0010p\u001a\u0004\u0018\u00010X¢\u0006\u0004\bm\u0010qJ\u0015\u0010m\u001a\u00020\b2\u0006\u0010r\u001a\u00020\u0000¢\u0006\u0004\bm\u0010sJ\u001f\u0010v\u001a\u00020\b2\u0006\u0010t\u001a\u00020\u00182\u0006\u0010u\u001a\u00020\u0018H\u0014¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020-2\u0006\u0010x\u001a\u00020\u0018H\u0016¢\u0006\u0004\by\u0010zR$\u0010|\u001a\u00020\u000f2\u0006\u0010{\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0082\u0001R\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u0084\u0001R\u0018\u0010\u0085\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010}R\u0018\u0010\u0086\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010}R\u0018\u0010\u0087\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010}R\u0018\u0010\u0088\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010}R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u008f\u0001\u001a\t\u0018\u00010\u008e\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0094\u0001R \u0010\u0097\u0001\u001a\t\u0018\u00010\u0096\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009a\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009a\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009a\u0001R\u0018\u0010\u009e\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010}R\u0018\u0010\u009f\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010}R\u0018\u0010 \u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010}R\u0018\u0010¡\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010}R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0016\u0010¯\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010\u007fR\u0016\u0010±\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010\u007fR\u0014\u0010²\u0001\u001a\u00020-8F¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R\u0015\u0010·\u0001\u001a\u00030´\u00018F¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001R(\u0010»\u0001\u001a\u00020\u000f2\u0007\u0010¸\u0001\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¹\u0001\u0010\u007f\"\u0005\bº\u0001\u0010nR(\u0010¿\u0001\u001a\u00020\u000f2\u0007\u0010¼\u0001\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b½\u0001\u0010\u007f\"\u0005\b¾\u0001\u0010nR\u0016\u0010Â\u0001\u001a\u0004\u0018\u0001048F¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Í\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "sharedConstructing", "(Landroid/content/Context;)V", "savePreviousImageValues", "()V", "fixTrans", "fixScaleTrans", "", "trans", "viewSize", "contentSize", "getFixTrans", "(FFF)F", "delta", "getFixDragTrans", "fitImageToView", "", "mode", "size", "drawableWidth", "setViewSize", "(III)I", "axis", "prevImageSize", "imageSize", "prevViewSize", "drawableSize", "translateMatrixAfterRotate", "(IFFFIII)V", "Lcom/go/disney/disneycruise/widget/TouchImageView$State;", "state", "setState", "(Lcom/go/disney/disneycruise/widget/TouchImageView$State;)V", "", "deltaScale", "focusX", "focusY", "", "stretchImageToSuper", "scaleImage", "(DFFZ)V", "x", "y", "clipToBitmap", "Landroid/graphics/PointF;", "transformCoordTouchToBitmap", "(FFZ)Landroid/graphics/PointF;", "bx", "by", "transformCoordBitmapToTouch", "(FF)Landroid/graphics/PointF;", "Ljava/lang/Runnable;", "runnable", "compatPostOnAnimation", "(Ljava/lang/Runnable;)V", "Landroid/view/View$OnTouchListener;", "l", "setOnTouchListener", "(Landroid/view/View$OnTouchListener;)V", "Lcom/go/disney/disneycruise/widget/TouchImageView$OnTouchImageViewListener;", "setOnTouchImageViewListener", "(Lcom/go/disney/disneycruise/widget/TouchImageView$OnTouchImageViewListener;)V", "Landroid/view/GestureDetector$OnDoubleTapListener;", "setOnDoubleTapListener", "(Landroid/view/GestureDetector$OnDoubleTapListener;)V", "resId", "setImageResource", "(I)V", "Landroid/graphics/Bitmap;", "bm", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/net/Uri;", "uri", "setImageURI", "(Landroid/net/Uri;)V", "Landroid/widget/ImageView$ScaleType;", "type", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "resetZoom", "scale", "setZoom", "(F)V", "(FFF)V", "scaleType", "(FFFLandroid/widget/ImageView$ScaleType;)V", "img", "(Lcom/go/disney/disneycruise/widget/TouchImageView;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "direction", "canScrollHorizontally", "(I)Z", "value", "currentZoom", "F", "getCurrentZoom", "()F", "Landroid/graphics/Matrix;", "mMatrix", "Landroid/graphics/Matrix;", "prevMatrix", "Lcom/go/disney/disneycruise/widget/TouchImageView$State;", "minScale", "maxScale", "superMinScale", "superMaxScale", "", "m", "[F", "mContext", "Landroid/content/Context;", "Lcom/go/disney/disneycruise/widget/TouchImageView$Fling;", "fling", "Lcom/go/disney/disneycruise/widget/TouchImageView$Fling;", "mScaleType", "Landroid/widget/ImageView$ScaleType;", "imageRenderedAtLeastOnce", "Z", "onDrawReady", "Lcom/go/disney/disneycruise/widget/TouchImageView$ZoomVariables;", "delayedZoomVariables", "Lcom/go/disney/disneycruise/widget/TouchImageView$ZoomVariables;", "viewWidth", "I", "viewHeight", "prevViewWidth", "prevViewHeight", "matchViewWidth", "matchViewHeight", "prevMatchViewWidth", "prevMatchViewHeight", "Landroid/view/ScaleGestureDetector;", "mScaleDetector", "Landroid/view/ScaleGestureDetector;", "Landroid/view/GestureDetector;", "mGestureDetector", "Landroid/view/GestureDetector;", "doubleTapListener", "Landroid/view/GestureDetector$OnDoubleTapListener;", "userTouchListener", "Landroid/view/View$OnTouchListener;", "touchImageViewListener", "Lcom/go/disney/disneycruise/widget/TouchImageView$OnTouchImageViewListener;", "getImageWidth", "imageWidth", "getImageHeight", "imageHeight", "isZoomed", "()Z", "Landroid/graphics/RectF;", "getZoomedRect", "()Landroid/graphics/RectF;", "zoomedRect", "max", "getMaxZoom", "setMaxZoom", "maxZoom", "min", "getMinZoom", "setMinZoom", "minZoom", "getScrollPosition", "()Landroid/graphics/PointF;", "scrollPosition", "Companion", "State", "GestureListener", "OnTouchImageViewListener", "DoubleTapZoom", "PrivateOnTouchListener", "ScaleListener", "Fling", "CompatScroller", "ZoomVariables", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class TouchImageView extends AppCompatImageView {
    private float currentZoom;
    private ZoomVariables delayedZoomVariables;
    private GestureDetector.OnDoubleTapListener doubleTapListener;
    private Fling fling;
    private boolean imageRenderedAtLeastOnce;
    private float[] m;
    private Context mContext;
    private GestureDetector mGestureDetector;
    private Matrix mMatrix;
    private ScaleGestureDetector mScaleDetector;
    private ImageView.ScaleType mScaleType;
    private float matchViewHeight;
    private float matchViewWidth;
    private float maxScale;
    private float minScale;
    private boolean onDrawReady;
    private float prevMatchViewHeight;
    private float prevMatchViewWidth;
    private Matrix prevMatrix;
    private int prevViewHeight;
    private int prevViewWidth;
    private State state;
    private float superMaxScale;
    private float superMinScale;
    private OnTouchImageViewListener touchImageViewListener;
    private View.OnTouchListener userTouchListener;
    private int viewHeight;
    private int viewWidth;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$OnTouchImageViewListener;", "", "onMove", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnTouchImageViewListener {
        void onMove();
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$State;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "DRAG", "ZOOM", "FLING", "ANIMATE_ZOOM", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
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
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getFixDragTrans(float delta, float viewSize, float contentSize) {
        if (contentSize <= viewSize) {
            return 0.0f;
        }
        return delta;
    }

    private final float getFixTrans(float trans, float viewSize, float contentSize) {
        float f;
        float f2;
        if (contentSize <= viewSize) {
            f2 = viewSize - contentSize;
            f = 0.0f;
        } else {
            f = viewSize - contentSize;
            f2 = 0.0f;
        }
        if (trans < f) {
            return (-trans) + f;
        }
        if (trans > f2) {
            return (-trans) + f2;
        }
        return 0.0f;
    }

    public final float getCurrentZoom() {
        return this.currentZoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        sharedConstructing(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sharedConstructing(Context context) {
        super/*android.view.View*/.setClickable(true);
        this.mContext = context;
        this.mScaleDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.mGestureDetector = new GestureDetector(context, new GestureListener());
        this.mMatrix = new Matrix();
        this.prevMatrix = new Matrix();
        this.m = new float[9];
        this.currentZoom = 1.0f;
        if (this.mScaleType == null) {
            this.mScaleType = ImageView.ScaleType.FIT_CENTER;
        }
        this.minScale = 1.0f;
        this.maxScale = 3.0f;
        this.superMinScale = 1.0f * 0.75f;
        this.superMaxScale = 3.0f * 1.25f;
        setImageMatrix(this.mMatrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.onDrawReady = false;
        super/*android.view.View*/.setOnTouchListener(new PrivateOnTouchListener());
    }

    public void setOnTouchListener(View.OnTouchListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.userTouchListener = l;
    }

    public final void setOnTouchImageViewListener(OnTouchImageViewListener l) {
        this.touchImageViewListener = l;
    }

    public final void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener l) {
        this.doubleTapListener = l;
    }

    public void setImageResource(int resId) {
        super.setImageResource(resId);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setImageBitmap(Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        super.setImageBitmap(bm);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        savePreviousImageValues();
        fitImageToView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScaleType(ImageView.ScaleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == ImageView.ScaleType.FIT_START || type == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (type == scaleType) {
            super/*android.widget.ImageView*/.setScaleType(scaleType);
            return;
        }
        this.mScaleType = type;
        if (this.onDrawReady) {
            setZoom(this);
        }
    }

    public ImageView.ScaleType getScaleType() {
        ImageView.ScaleType scaleType = this.mScaleType;
        Intrinsics.checkNotNull(scaleType);
        return scaleType;
    }

    public final boolean isZoomed() {
        return !(this.currentZoom == 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RectF getZoomedRect() {
        if (this.mScaleType == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(0.0f, 0.0f, true);
        PointF pointFTransformCoordTouchToBitmap2 = transformCoordTouchToBitmap(this.viewWidth, this.viewHeight, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFTransformCoordTouchToBitmap.x / intrinsicWidth, pointFTransformCoordTouchToBitmap.y / intrinsicHeight, pointFTransformCoordTouchToBitmap2.x / intrinsicWidth, pointFTransformCoordTouchToBitmap2.y / intrinsicHeight);
    }

    private final void savePreviousImageValues() {
        Matrix matrix = this.mMatrix;
        if (matrix == null || this.viewHeight == 0 || this.viewWidth == 0) {
            return;
        }
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        Matrix matrix2 = this.prevMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setValues(this.m);
        this.prevMatchViewHeight = this.matchViewHeight;
        this.prevMatchViewWidth = this.matchViewWidth;
        this.prevViewHeight = this.viewHeight;
        this.prevViewWidth = this.viewWidth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super/*android.view.View*/.onSaveInstanceState());
        bundle.putFloat("saveScale", this.currentZoom);
        bundle.putFloat("matchViewHeight", this.matchViewHeight);
        bundle.putFloat("matchViewWidth", this.matchViewWidth);
        bundle.putInt("viewWidth", this.viewWidth);
        bundle.putInt("viewHeight", this.viewHeight);
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        bundle.putFloatArray("matrix", this.m);
        bundle.putBoolean("imageRendered", this.imageRenderedAtLeastOnce);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.currentZoom = bundle.getFloat("saveScale");
            this.m = bundle.getFloatArray("matrix");
            Matrix matrix = this.prevMatrix;
            Intrinsics.checkNotNull(matrix);
            matrix.setValues(this.m);
            this.prevMatchViewHeight = bundle.getFloat("matchViewHeight");
            this.prevMatchViewWidth = bundle.getFloat("matchViewWidth");
            this.prevViewHeight = bundle.getInt("viewHeight");
            this.prevViewWidth = bundle.getInt("viewWidth");
            this.imageRenderedAtLeastOnce = bundle.getBoolean("imageRendered");
            super/*android.view.View*/.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super/*android.view.View*/.onRestoreInstanceState(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.onDrawReady = true;
        this.imageRenderedAtLeastOnce = true;
        ZoomVariables zoomVariables = this.delayedZoomVariables;
        if (zoomVariables != null) {
            Intrinsics.checkNotNull(zoomVariables);
            float scale = zoomVariables.getScale();
            ZoomVariables zoomVariables2 = this.delayedZoomVariables;
            Intrinsics.checkNotNull(zoomVariables2);
            float focusX = zoomVariables2.getFocusX();
            ZoomVariables zoomVariables3 = this.delayedZoomVariables;
            Intrinsics.checkNotNull(zoomVariables3);
            float focusY = zoomVariables3.getFocusY();
            ZoomVariables zoomVariables4 = this.delayedZoomVariables;
            Intrinsics.checkNotNull(zoomVariables4);
            setZoom(scale, focusX, focusY, zoomVariables4.getScaleType());
            this.delayedZoomVariables = null;
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super/*android.view.View*/.onConfigurationChanged(newConfig);
        savePreviousImageValues();
    }

    /* JADX INFO: renamed from: getMaxZoom, reason: from getter */
    public final float getMaxScale() {
        return this.maxScale;
    }

    public final void setMaxZoom(float f) {
        this.maxScale = f;
        this.superMaxScale = f * 1.25f;
    }

    /* JADX INFO: renamed from: getMinZoom, reason: from getter */
    public final float getMinScale() {
        return this.minScale;
    }

    public final void setMinZoom(float f) {
        this.minScale = f;
        this.superMinScale = f * 0.75f;
    }

    public final void resetZoom() {
        this.currentZoom = 1.0f;
        fitImageToView();
    }

    public final void setZoom(float scale) {
        setZoom(scale, 0.5f, 0.5f);
    }

    public final void setZoom(float scale, float focusX, float focusY) {
        setZoom(scale, focusX, focusY, this.mScaleType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setZoom(float scale, float focusX, float focusY, ImageView.ScaleType scaleType) {
        if (!this.onDrawReady) {
            this.delayedZoomVariables = new ZoomVariables(scale, focusX, focusY, scaleType);
            return;
        }
        if (scaleType != this.mScaleType) {
            Intrinsics.checkNotNull(scaleType);
            setScaleType(scaleType);
        }
        resetZoom();
        scaleImage(scale, this.viewWidth / 2, this.viewHeight / 2, true);
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        float[] fArr = this.m;
        Intrinsics.checkNotNull(fArr);
        fArr[2] = -((focusX * getImageWidth()) - (this.viewWidth * 0.5f));
        float[] fArr2 = this.m;
        Intrinsics.checkNotNull(fArr2);
        fArr2[5] = -((focusY * getImageHeight()) - (this.viewHeight * 0.5f));
        Matrix matrix2 = this.mMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setValues(this.m);
        fixTrans();
        setImageMatrix(this.mMatrix);
    }

    public final void setZoom(TouchImageView img) {
        Intrinsics.checkNotNullParameter(img, "img");
        PointF scrollPosition = img.getScrollPosition();
        float f = img.currentZoom;
        Intrinsics.checkNotNull(scrollPosition);
        setZoom(f, scrollPosition.x, scrollPosition.y, img.getScaleType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(this.viewWidth / 2, this.viewHeight / 2, true);
        pointFTransformCoordTouchToBitmap.x /= intrinsicWidth;
        pointFTransformCoordTouchToBitmap.y /= intrinsicHeight;
        return pointFTransformCoordTouchToBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fixTrans() {
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        float[] fArr = this.m;
        Intrinsics.checkNotNull(fArr);
        float f = fArr[2];
        float[] fArr2 = this.m;
        Intrinsics.checkNotNull(fArr2);
        float f2 = fArr2[5];
        float fixTrans = getFixTrans(f, this.viewWidth, getImageWidth());
        float fixTrans2 = getFixTrans(f2, this.viewHeight, getImageHeight());
        if (fixTrans == 0.0f && fixTrans2 == 0.0f) {
            return;
        }
        Matrix matrix2 = this.mMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.postTranslate(fixTrans, fixTrans2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fixScaleTrans() {
        fixTrans();
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        if (getImageWidth() < this.viewWidth) {
            float[] fArr = this.m;
            Intrinsics.checkNotNull(fArr);
            fArr[2] = (this.viewWidth - getImageWidth()) / 2;
        }
        if (getImageHeight() < this.viewHeight) {
            float[] fArr2 = this.m;
            Intrinsics.checkNotNull(fArr2);
            fArr2[5] = (this.viewHeight - getImageHeight()) / 2;
        }
        Matrix matrix2 = this.mMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setValues(this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageWidth() {
        return this.matchViewWidth * this.currentZoom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageHeight() {
        return this.matchViewHeight * this.currentZoom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        this.viewWidth = setViewSize(mode, size, intrinsicWidth);
        int viewSize = setViewSize(mode2, size2, intrinsicHeight);
        this.viewHeight = viewSize;
        setMeasuredDimension(this.viewWidth, viewSize);
        fitImageToView();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.widget.ImageView, com.go.disney.disneycruise.widget.TouchImageView] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v29 */
    private final void fitImageToView() {
        ?? r1;
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.mMatrix == null || this.prevMatrix == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f = intrinsicWidth;
        float fMax = this.viewWidth / f;
        float f2 = intrinsicHeight;
        float f3 = this.viewHeight / f2;
        ImageView.ScaleType scaleType = this.mScaleType;
        int i = scaleType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[scaleType.ordinal()];
        if (i == 1) {
            fMax = 1.0f;
        } else if (i == 2) {
            fMax = Math.max(fMax, f3);
        } else if (i == 3) {
            float fMin = Math.min(1.0f, Math.min(fMax, f3));
            fMax = Math.min(fMin, fMin);
        } else {
            if (i == 4) {
                fMax = Math.min(fMax, f3);
            } else if (i != 5) {
                throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
            }
            int i2 = this.viewWidth;
            float f4 = i2 - (fMax * f);
            int i3 = this.viewHeight;
            float f5 = i3 - (f3 * f2);
            this.matchViewWidth = i2 - f4;
            this.matchViewHeight = i3 - f5;
            if (isZoomed() && !this.imageRenderedAtLeastOnce) {
                Matrix matrix = this.mMatrix;
                Intrinsics.checkNotNull(matrix);
                matrix.setScale(fMax, f3);
                Matrix matrix2 = this.mMatrix;
                Intrinsics.checkNotNull(matrix2);
                float f6 = 2;
                matrix2.postTranslate(f4 / f6, f5 / f6);
                this.currentZoom = 1.0f;
                r1 = this;
            } else {
                if (this.prevMatchViewWidth != 0.0f || this.prevMatchViewHeight == 0.0f) {
                    savePreviousImageValues();
                }
                Matrix matrix3 = this.prevMatrix;
                Intrinsics.checkNotNull(matrix3);
                matrix3.getValues(this.m);
                float[] fArr = this.m;
                Intrinsics.checkNotNull(fArr);
                fArr[0] = (this.matchViewWidth / f) * this.currentZoom;
                float[] fArr2 = this.m;
                Intrinsics.checkNotNull(fArr2);
                fArr2[4] = (this.matchViewHeight / f2) * this.currentZoom;
                float[] fArr3 = this.m;
                Intrinsics.checkNotNull(fArr3);
                float f7 = fArr3[2];
                float[] fArr4 = this.m;
                Intrinsics.checkNotNull(fArr4);
                float f8 = fArr4[5];
                translateMatrixAfterRotate(2, f7, this.prevMatchViewWidth * this.currentZoom, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
                TouchImageView touchImageView = this;
                touchImageView.translateMatrixAfterRotate(5, f8, this.prevMatchViewHeight * this.currentZoom, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
                Matrix matrix4 = touchImageView.mMatrix;
                Intrinsics.checkNotNull(matrix4);
                matrix4.setValues(touchImageView.m);
                r1 = touchImageView;
            }
            r1.fixTrans();
            r1.setImageMatrix(r1.mMatrix);
        }
        f3 = fMax;
        int i4 = this.viewWidth;
        float f9 = i4 - (fMax * f);
        int i5 = this.viewHeight;
        float f10 = i5 - (f3 * f2);
        this.matchViewWidth = i4 - f9;
        this.matchViewHeight = i5 - f10;
        if (isZoomed()) {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            Matrix matrix5 = this.prevMatrix;
            Intrinsics.checkNotNull(matrix5);
            matrix5.getValues(this.m);
            float[] fArr5 = this.m;
            Intrinsics.checkNotNull(fArr5);
            fArr5[0] = (this.matchViewWidth / f) * this.currentZoom;
            float[] fArr6 = this.m;
            Intrinsics.checkNotNull(fArr6);
            fArr6[4] = (this.matchViewHeight / f2) * this.currentZoom;
            float[] fArr7 = this.m;
            Intrinsics.checkNotNull(fArr7);
            float f11 = fArr7[2];
            float[] fArr8 = this.m;
            Intrinsics.checkNotNull(fArr8);
            float f12 = fArr8[5];
            translateMatrixAfterRotate(2, f11, this.prevMatchViewWidth * this.currentZoom, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
            TouchImageView touchImageView2 = this;
            touchImageView2.translateMatrixAfterRotate(5, f12, this.prevMatchViewHeight * this.currentZoom, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
            Matrix matrix6 = touchImageView2.mMatrix;
            Intrinsics.checkNotNull(matrix6);
            matrix6.setValues(touchImageView2.m);
            r1 = touchImageView2;
        } else {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            Matrix matrix7 = this.prevMatrix;
            Intrinsics.checkNotNull(matrix7);
            matrix7.getValues(this.m);
            float[] fArr9 = this.m;
            Intrinsics.checkNotNull(fArr9);
            fArr9[0] = (this.matchViewWidth / f) * this.currentZoom;
            float[] fArr10 = this.m;
            Intrinsics.checkNotNull(fArr10);
            fArr10[4] = (this.matchViewHeight / f2) * this.currentZoom;
            float[] fArr11 = this.m;
            Intrinsics.checkNotNull(fArr11);
            float f13 = fArr11[2];
            float[] fArr12 = this.m;
            Intrinsics.checkNotNull(fArr12);
            float f14 = fArr12[5];
            translateMatrixAfterRotate(2, f13, this.prevMatchViewWidth * this.currentZoom, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
            TouchImageView touchImageView3 = this;
            touchImageView3.translateMatrixAfterRotate(5, f14, this.prevMatchViewHeight * this.currentZoom, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
            Matrix matrix8 = touchImageView3.mMatrix;
            Intrinsics.checkNotNull(matrix8);
            matrix8.setValues(touchImageView3.m);
            r1 = touchImageView3;
        }
        r1.fixTrans();
        r1.setImageMatrix(r1.mMatrix);
    }

    private final int setViewSize(int mode, int size, int drawableWidth) {
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : drawableWidth;
        }
        return Math.min(drawableWidth, size);
    }

    private final void translateMatrixAfterRotate(int axis, float trans, float prevImageSize, float imageSize, int prevViewSize, int viewSize, int drawableSize) {
        float f = viewSize;
        if (imageSize < f) {
            float[] fArr = this.m;
            Intrinsics.checkNotNull(fArr);
            float[] fArr2 = this.m;
            Intrinsics.checkNotNull(fArr2);
            fArr[axis] = (f - (drawableSize * fArr2[0])) * 0.5f;
            return;
        }
        if (trans > 0.0f) {
            float[] fArr3 = this.m;
            Intrinsics.checkNotNull(fArr3);
            fArr3[axis] = -((imageSize - f) * 0.5f);
        } else {
            float fAbs = (Math.abs(trans) + (prevViewSize * 0.5f)) / prevImageSize;
            float[] fArr4 = this.m;
            Intrinsics.checkNotNull(fArr4);
            fArr4[axis] = -((fAbs * imageSize) - (f * 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(State state) {
        this.state = state;
    }

    public boolean canScrollHorizontally(int direction) {
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        float[] fArr = this.m;
        Intrinsics.checkNotNull(fArr);
        float f = fArr[2];
        if (getImageWidth() < this.viewWidth) {
            return false;
        }
        if (f < -1.0f || direction >= 0) {
            return (Math.abs(f) + ((float) this.viewWidth)) + ((float) 1) < getImageWidth() || direction <= 0;
        }
        return false;
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J*\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;)V", "onSingleTapConfirmed", "", "e", "Landroid/view/MotionEvent;", "onLongPress", "", "onFling", "e1", "e2", "velocityX", "", "velocityY", "onDoubleTap", "onDoubleTapEvent", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            if (TouchImageView.this.doubleTapListener != null) {
                GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
                Intrinsics.checkNotNull(onDoubleTapListener);
                return onDoubleTapListener.onSingleTapConfirmed(e);
            }
            return TouchImageView.this.performClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            if (TouchImageView.this.fling != null) {
                Fling fling = TouchImageView.this.fling;
                Intrinsics.checkNotNull(fling);
                fling.cancelFling();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.fling = touchImageView.new Fling((int) velocityX, (int) velocityY);
            TouchImageView touchImageView2 = TouchImageView.this;
            Fling fling2 = touchImageView2.fling;
            Intrinsics.checkNotNull(fling2);
            touchImageView2.compatPostOnAnimation(fling2);
            return super.onFling(e1, e2, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            boolean zOnDoubleTap;
            Intrinsics.checkNotNullParameter(e, "e");
            if (TouchImageView.this.doubleTapListener != null) {
                GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
                Intrinsics.checkNotNull(onDoubleTapListener);
                zOnDoubleTap = onDoubleTapListener.onDoubleTap(e);
            } else {
                zOnDoubleTap = false;
            }
            if (TouchImageView.this.state != State.NONE) {
                return zOnDoubleTap;
            }
            TouchImageView.this.compatPostOnAnimation(TouchImageView.this.new DoubleTapZoom(TouchImageView.this.getCurrentZoom() == TouchImageView.this.minScale ? TouchImageView.this.maxScale : TouchImageView.this.minScale, e.getX(), e.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            if (TouchImageView.this.doubleTapListener == null) {
                return false;
            }
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
            Intrinsics.checkNotNull(onDoubleTapListener);
            return onDoubleTapListener.onDoubleTapEvent(e);
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0003H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$DoubleTapZoom;", "Ljava/lang/Runnable;", "targetZoom", "", "focusX", "focusY", "stretchImageToSuper", "", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;FFFZ)V", "startTime", "", "startZoom", "bitmapX", "bitmapY", "interpolator", "Landroid/view/animation/AccelerateDecelerateInterpolator;", "startTouch", "Landroid/graphics/PointF;", "endTouch", "run", "", "translateImageToCenterTouchPosition", "t", "interpolate", "calculateDeltaScale", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class DoubleTapZoom implements Runnable {
        private final float bitmapX;
        private final float bitmapY;
        private final PointF endTouch;
        private final AccelerateDecelerateInterpolator interpolator = new AccelerateDecelerateInterpolator();
        private final long startTime;
        private final PointF startTouch;
        private final float startZoom;
        private final boolean stretchImageToSuper;
        private final float targetZoom;

        public DoubleTapZoom(float f, float f2, float f3, boolean z) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = TouchImageView.this.getCurrentZoom();
            this.targetZoom = f;
            this.stretchImageToSuper = z;
            PointF pointFTransformCoordTouchToBitmap = TouchImageView.this.transformCoordTouchToBitmap(f2, f3, false);
            float f4 = pointFTransformCoordTouchToBitmap.x;
            this.bitmapX = f4;
            float f5 = pointFTransformCoordTouchToBitmap.y;
            this.bitmapY = f5;
            this.startTouch = TouchImageView.this.transformCoordBitmapToTouch(f4, f5);
            this.endTouch = new PointF(TouchImageView.this.viewWidth / 2, TouchImageView.this.viewHeight / 2);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.ImageView, com.go.disney.disneycruise.widget.TouchImageView] */
        @Override // java.lang.Runnable
        public void run() {
            float fInterpolate = interpolate();
            TouchImageView.this.scaleImage(calculateDeltaScale(fInterpolate), this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(fInterpolate);
            TouchImageView.this.fixScaleTrans();
            ?? r1 = TouchImageView.this;
            r1.setImageMatrix(((TouchImageView) r1).mMatrix);
            if (TouchImageView.this.touchImageViewListener != null) {
                OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
                Intrinsics.checkNotNull(onTouchImageViewListener);
                onTouchImageViewListener.onMove();
            }
            if (fInterpolate < 1.0f) {
                TouchImageView.this.compatPostOnAnimation(this);
            } else {
                TouchImageView.this.setState(State.NONE);
            }
        }

        private final void translateImageToCenterTouchPosition(float t) {
            PointF pointF = this.startTouch;
            float f = pointF.x;
            PointF pointF2 = this.endTouch;
            float f2 = f + ((pointF2.x - f) * t);
            float f3 = pointF.y;
            float f4 = f3 + (t * (pointF2.y - f3));
            PointF pointFTransformCoordBitmapToTouch = TouchImageView.this.transformCoordBitmapToTouch(this.bitmapX, this.bitmapY);
            Matrix matrix = TouchImageView.this.mMatrix;
            Intrinsics.checkNotNull(matrix);
            matrix.postTranslate(f2 - pointFTransformCoordBitmapToTouch.x, f4 - pointFTransformCoordBitmapToTouch.y);
        }

        private final float interpolate() {
            return this.interpolator.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / 500.0f));
        }

        private final double calculateDeltaScale(float t) {
            float f = this.startZoom;
            return ((double) (f + (t * (this.targetZoom - f)))) / ((double) TouchImageView.this.getCurrentZoom());
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$PrivateOnTouchListener;", "Landroid/view/View$OnTouchListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;)V", "last", "Landroid/graphics/PointF;", "onTouch", "", "v", "Landroid/view/View;", DataLayer.EVENT_KEY, "Landroid/view/MotionEvent;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class PrivateOnTouchListener implements View.OnTouchListener {
        private final PointF last = new PointF();

        public PrivateOnTouchListener() {
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00b2  */
        /* JADX WARN: Type inference failed for: r0v15, types: [android.widget.ImageView, com.go.disney.disneycruise.widget.TouchImageView] */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
            ScaleGestureDetector scaleGestureDetector = TouchImageView.this.mScaleDetector;
            Intrinsics.checkNotNull(scaleGestureDetector);
            scaleGestureDetector.onTouchEvent(event);
            GestureDetector gestureDetector = TouchImageView.this.mGestureDetector;
            Intrinsics.checkNotNull(gestureDetector);
            gestureDetector.onTouchEvent(event);
            PointF pointF = new PointF(event.getX(), event.getY());
            State state = TouchImageView.this.state;
            State state2 = State.NONE;
            if (state == state2 || TouchImageView.this.state == State.DRAG || TouchImageView.this.state == State.FLING) {
                int action = event.getAction();
                if (action == 0) {
                    this.last.set(pointF);
                    if (TouchImageView.this.fling != null) {
                        Fling fling = TouchImageView.this.fling;
                        Intrinsics.checkNotNull(fling);
                        fling.cancelFling();
                    }
                    TouchImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                        TouchImageView.this.setState(state2);
                    }
                } else if (TouchImageView.this.state == State.DRAG) {
                    float f = pointF.x;
                    PointF pointF2 = this.last;
                    float f2 = f - pointF2.x;
                    float f3 = pointF.y - pointF2.y;
                    TouchImageView touchImageView = TouchImageView.this;
                    float fixDragTrans = touchImageView.getFixDragTrans(f2, touchImageView.viewWidth, TouchImageView.this.getImageWidth());
                    TouchImageView touchImageView2 = TouchImageView.this;
                    float fixDragTrans2 = touchImageView2.getFixDragTrans(f3, touchImageView2.viewHeight, TouchImageView.this.getImageHeight());
                    Matrix matrix = TouchImageView.this.mMatrix;
                    Intrinsics.checkNotNull(matrix);
                    matrix.postTranslate(fixDragTrans, fixDragTrans2);
                    TouchImageView.this.fixTrans();
                    this.last.set(pointF.x, pointF.y);
                }
            }
            ?? r0 = TouchImageView.this;
            r0.setImageMatrix(((TouchImageView) r0).mMatrix);
            if (TouchImageView.this.userTouchListener != null) {
                View.OnTouchListener onTouchListener = TouchImageView.this.userTouchListener;
                Intrinsics.checkNotNull(onTouchListener);
                onTouchListener.onTouch(v, event);
            }
            if (TouchImageView.this.touchImageViewListener != null) {
                OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
                Intrinsics.checkNotNull(onTouchImageViewListener);
                onTouchImageViewListener.onMove();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;)V", "onScaleBegin", "", "detector", "Landroid/view/ScaleGestureDetector;", "onScale", "onScaleEnd", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            TouchImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            TouchImageView.this.scaleImage(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY(), true);
            if (TouchImageView.this.touchImageViewListener == null) {
                return true;
            }
            OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
            Intrinsics.checkNotNull(onTouchImageViewListener);
            onTouchImageViewListener.onMove();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            super.onScaleEnd(detector);
            TouchImageView.this.setState(State.NONE);
            float currentZoom = TouchImageView.this.getCurrentZoom();
            boolean z = true;
            if (TouchImageView.this.getCurrentZoom() > TouchImageView.this.maxScale) {
                currentZoom = TouchImageView.this.maxScale;
            } else if (TouchImageView.this.getCurrentZoom() < TouchImageView.this.minScale) {
                currentZoom = TouchImageView.this.minScale;
            } else {
                z = false;
            }
            float f = currentZoom;
            if (z) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.compatPostOnAnimation(touchImageView.new DoubleTapZoom(f, touchImageView.viewWidth / 2, TouchImageView.this.viewHeight / 2, true));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleImage(double deltaScale, float focusX, float focusY, boolean stretchImageToSuper) {
        float f;
        float f2;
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
        if (f4 > f2) {
            this.currentZoom = f2;
            deltaScale = f2 / f3;
        } else if (f4 < f) {
            this.currentZoom = f;
            deltaScale = f / f3;
        }
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        float f5 = (float) deltaScale;
        matrix.postScale(f5, f5, focusX, focusY);
        fixScaleTrans();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final PointF transformCoordTouchToBitmap(float x, float y, boolean clipToBitmap) {
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.m;
        Intrinsics.checkNotNull(fArr);
        float f = fArr[2];
        float[] fArr2 = this.m;
        Intrinsics.checkNotNull(fArr2);
        float f2 = fArr2[5];
        float imageWidth = ((x - f) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((y - f2) * intrinsicHeight) / getImageHeight();
        if (clipToBitmap) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final PointF transformCoordBitmapToTouch(float bx, float by) {
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.getValues(this.m);
        float intrinsicWidth = bx / getDrawable().getIntrinsicWidth();
        float intrinsicHeight = by / getDrawable().getIntrinsicHeight();
        float[] fArr = this.m;
        Intrinsics.checkNotNull(fArr);
        float imageWidth = fArr[2] + (getImageWidth() * intrinsicWidth);
        float[] fArr2 = this.m;
        Intrinsics.checkNotNull(fArr2);
        return new PointF(imageWidth, fArr2[5] + (getImageHeight() * intrinsicHeight));
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR(\u0010\r\u001a\b\u0018\u00010\u000bR\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$Fling;", "Ljava/lang/Runnable;", "", "velocityX", "velocityY", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;II)V", "", "cancelFling", "()V", "run", "Lcom/go/disney/disneycruise/widget/TouchImageView$CompatScroller;", "Lcom/go/disney/disneycruise/widget/TouchImageView;", "scroller", "Lcom/go/disney/disneycruise/widget/TouchImageView$CompatScroller;", "getScroller", "()Lcom/go/disney/disneycruise/widget/TouchImageView$CompatScroller;", "setScroller", "(Lcom/go/disney/disneycruise/widget/TouchImageView$CompatScroller;)V", "currX", "I", "getCurrX", "()I", "setCurrX", "(I)V", "currY", "getCurrY", "setCurrY", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class Fling implements Runnable {
        private int currX;
        private int currY;
        private CompatScroller scroller;

        public Fling(int i, int i2) {
            int imageWidth;
            int i3;
            int imageHeight;
            int i4;
            TouchImageView.this.setState(State.FLING);
            this.scroller = TouchImageView.this.new CompatScroller(TouchImageView.this.mContext);
            Matrix matrix = TouchImageView.this.mMatrix;
            Intrinsics.checkNotNull(matrix);
            matrix.getValues(TouchImageView.this.m);
            float[] fArr = TouchImageView.this.m;
            Intrinsics.checkNotNull(fArr);
            int i5 = (int) fArr[2];
            float[] fArr2 = TouchImageView.this.m;
            Intrinsics.checkNotNull(fArr2);
            int i6 = (int) fArr2[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.viewWidth) {
                imageWidth = TouchImageView.this.viewWidth - ((int) TouchImageView.this.getImageWidth());
                i3 = 0;
            } else {
                imageWidth = i5;
                i3 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.viewHeight) {
                imageHeight = TouchImageView.this.viewHeight - ((int) TouchImageView.this.getImageHeight());
                i4 = 0;
            } else {
                imageHeight = i6;
                i4 = imageHeight;
            }
            CompatScroller compatScroller = this.scroller;
            Intrinsics.checkNotNull(compatScroller);
            compatScroller.fling(i5, i6, i, i2, imageWidth, i3, imageHeight, i4);
            this.currX = i5;
            this.currY = i6;
        }

        public final void cancelFling() {
            if (this.scroller != null) {
                TouchImageView.this.setState(State.NONE);
                CompatScroller compatScroller = this.scroller;
                Intrinsics.checkNotNull(compatScroller);
                compatScroller.forceFinished(true);
            }
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [android.widget.ImageView, com.go.disney.disneycruise.widget.TouchImageView] */
        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.touchImageViewListener != null) {
                OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
                Intrinsics.checkNotNull(onTouchImageViewListener);
                onTouchImageViewListener.onMove();
            }
            CompatScroller compatScroller = this.scroller;
            Intrinsics.checkNotNull(compatScroller);
            if (compatScroller.isFinished()) {
                this.scroller = null;
                return;
            }
            CompatScroller compatScroller2 = this.scroller;
            Intrinsics.checkNotNull(compatScroller2);
            if (compatScroller2.computeScrollOffset()) {
                CompatScroller compatScroller3 = this.scroller;
                Intrinsics.checkNotNull(compatScroller3);
                int currX = compatScroller3.getCurrX();
                CompatScroller compatScroller4 = this.scroller;
                Intrinsics.checkNotNull(compatScroller4);
                int currY = compatScroller4.getCurrY();
                int i = currX - this.currX;
                int i2 = currY - this.currY;
                this.currX = currX;
                this.currY = currY;
                Matrix matrix = TouchImageView.this.mMatrix;
                Intrinsics.checkNotNull(matrix);
                matrix.postTranslate(i, i2);
                TouchImageView.this.fixTrans();
                ?? r0 = TouchImageView.this;
                r0.setImageMatrix(((TouchImageView) r0).mMatrix);
                TouchImageView.this.compatPostOnAnimation(this);
            }
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0083\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010\u0017\"\u0004\b(\u0010\u0015R\u0011\u0010)\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b)\u0010\u0017R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010.\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u0010+¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$CompatScroller;", "", "Landroid/content/Context;", "context", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;Landroid/content/Context;)V", "", "startX", "startY", "velocityX", "velocityY", "minX", "maxX", "minY", "maxY", "", "fling", "(IIIIIIII)V", "", "finished", "forceFinished", "(Z)V", "computeScrollOffset", "()Z", "Landroid/widget/Scroller;", "scroller", "Landroid/widget/Scroller;", "getScroller", "()Landroid/widget/Scroller;", "setScroller", "(Landroid/widget/Scroller;)V", "Landroid/widget/OverScroller;", "overScroller", "Landroid/widget/OverScroller;", "getOverScroller", "()Landroid/widget/OverScroller;", "setOverScroller", "(Landroid/widget/OverScroller;)V", "isPreGingerbread", "Z", "setPreGingerbread", "isFinished", "getCurrX", "()I", "currX", "getCurrY", "currY", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @TargetApi(9)
    private final class CompatScroller {
        private boolean isPreGingerbread = false;
        private OverScroller overScroller;
        private Scroller scroller;

        public CompatScroller(Context context) {
            this.overScroller = new OverScroller(context);
        }

        public final void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
            if (this.isPreGingerbread) {
                Scroller scroller = this.scroller;
                Intrinsics.checkNotNull(scroller);
                scroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            } else {
                OverScroller overScroller = this.overScroller;
                Intrinsics.checkNotNull(overScroller);
                overScroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            }
        }

        public final void forceFinished(boolean finished) {
            if (this.isPreGingerbread) {
                Scroller scroller = this.scroller;
                Intrinsics.checkNotNull(scroller);
                scroller.forceFinished(finished);
            } else {
                OverScroller overScroller = this.overScroller;
                Intrinsics.checkNotNull(overScroller);
                overScroller.forceFinished(finished);
            }
        }

        public final boolean isFinished() {
            if (this.isPreGingerbread) {
                Scroller scroller = this.scroller;
                Intrinsics.checkNotNull(scroller);
                return scroller.isFinished();
            }
            OverScroller overScroller = this.overScroller;
            Intrinsics.checkNotNull(overScroller);
            return overScroller.isFinished();
        }

        public final boolean computeScrollOffset() {
            if (this.isPreGingerbread) {
                Scroller scroller = this.scroller;
                Intrinsics.checkNotNull(scroller);
                return scroller.computeScrollOffset();
            }
            OverScroller overScroller = this.overScroller;
            Intrinsics.checkNotNull(overScroller);
            overScroller.computeScrollOffset();
            OverScroller overScroller2 = this.overScroller;
            Intrinsics.checkNotNull(overScroller2);
            return overScroller2.computeScrollOffset();
        }

        public final int getCurrX() {
            if (this.isPreGingerbread) {
                Scroller scroller = this.scroller;
                Intrinsics.checkNotNull(scroller);
                return scroller.getCurrX();
            }
            OverScroller overScroller = this.overScroller;
            Intrinsics.checkNotNull(overScroller);
            return overScroller.getCurrX();
        }

        public final int getCurrY() {
            if (this.isPreGingerbread) {
                Scroller scroller = this.scroller;
                Intrinsics.checkNotNull(scroller);
                return scroller.getCurrY();
            }
            OverScroller overScroller = this.overScroller;
            Intrinsics.checkNotNull(overScroller);
            return overScroller.getCurrY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(16)
    public final void compatPostOnAnimation(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/widget/TouchImageView$ZoomVariables;", "", "", "scale", "focusX", "focusY", "Landroid/widget/ImageView$ScaleType;", "scaleType", "<init>", "(Lcom/go/disney/disneycruise/widget/TouchImageView;FFFLandroid/widget/ImageView$ScaleType;)V", "F", "getScale", "()F", "setScale", "(F)V", "getFocusX", "setFocusX", "getFocusY", "setFocusY", "Landroid/widget/ImageView$ScaleType;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class ZoomVariables {
        private float focusX;
        private float focusY;
        private float scale;
        private ImageView.ScaleType scaleType;

        public ZoomVariables(float f, float f2, float f3, ImageView.ScaleType scaleType) {
            this.scale = f;
            this.focusX = f2;
            this.focusY = f3;
            this.scaleType = scaleType;
        }

        public final float getScale() {
            return this.scale;
        }

        public final float getFocusX() {
            return this.focusX;
        }

        public final float getFocusY() {
            return this.focusY;
        }

        public final ImageView.ScaleType getScaleType() {
            return this.scaleType;
        }
    }
}
