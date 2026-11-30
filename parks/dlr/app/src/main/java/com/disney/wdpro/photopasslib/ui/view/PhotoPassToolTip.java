package com.disney.wdpro.photopasslib.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\tH\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002J\u0006\u0010'\u001a\u00020\"J\u0006\u0010(\u001a\u00020\"J\u0006\u0010)\u001a\u00020\"J\u0010\u0010'\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\fH\u0002J\u0010\u0010(\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/PhotoPassToolTip;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "DEFAULT_FADE_IN_DURATION_MILLIS", "", "DEFAULT_FADE_OUT_DURATION_MILLIS", "DEFAULT_DIVET_WIDTH", "DEFAULT_DIVET_HEIGHT", "textColor", "toolTipBackgroundColor", "defaultStyle", "fadeInDurationMillis", "fadeOutDurationMillis", "scaleOutDurationMillis", "divetWidth", "divetHeight", "toolTipDivet", "Landroid/widget/ImageView;", "textView", "Landroid/widget/TextView;", "isTooltipViewVisible", "", "()Z", "setTooltipViewVisible", "(Z)V", "init", "", "style", "getPixels", "", "dip", "fadeIn", "fadeOut", "scaleOut", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassToolTip extends RelativeLayout {
    public static final int $stable = 8;
    private final int DEFAULT_DIVET_HEIGHT;
    private final int DEFAULT_DIVET_WIDTH;
    private final long DEFAULT_FADE_IN_DURATION_MILLIS;
    private final long DEFAULT_FADE_OUT_DURATION_MILLIS;
    private int defaultStyle;
    private int divetHeight;
    private int divetWidth;
    private long fadeInDurationMillis;
    private long fadeOutDurationMillis;
    private boolean isTooltipViewVisible;
    private long scaleOutDurationMillis;
    private int textColor;
    private TextView textView;
    private int toolTipBackgroundColor;
    private ImageView toolTipDivet;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPassToolTip(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    private final float getPixels(float dip) {
        return TypedValue.applyDimension(1, dip, getResources().getDisplayMetrics());
    }

    private final void init(int style) {
        TextView textView = new TextView(new ContextThemeWrapper(getContext(), style));
        this.textView = textView;
        textView.setId(View.generateViewId());
        textView.setBackgroundResource(R.color.pp_attraction_preview_wall_tool_tip_background);
        textView.setGravity(1);
        int dimensionPixelSize = textView.getResources().getDimensionPixelSize(R.dimen.margin_small);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        layoutParams.setMargins(getResources().getDimensionPixelSize(R.dimen.margin_small), 0, getResources().getDimensionPixelSize(R.dimen.margin_small), 0);
        View view = this.textView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            view = null;
        }
        addView(view, layoutParams);
        ImageView imageView = new ImageView(getContext());
        this.toolTipDivet = imageView;
        imageView.setId(View.generateViewId());
        imageView.setBackgroundResource(R.drawable.tool_tip_divet);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) getPixels(this.divetWidth), (int) getPixels(this.divetHeight));
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        TextView textView2 = this.textView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView2 = null;
        }
        layoutParams2.addRule(3, textView2.getId());
        View view3 = this.toolTipDivet;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolTipDivet");
        } else {
            view2 = view3;
        }
        addView(view2, layoutParams2);
        invalidate();
    }

    public final void fadeIn() {
        this.isTooltipViewVisible = true;
        fadeIn(this.fadeInDurationMillis);
    }

    public final void fadeOut() {
        this.isTooltipViewVisible = false;
        fadeOut(this.fadeOutDurationMillis);
    }

    /* JADX INFO: renamed from: isTooltipViewVisible, reason: from getter */
    public final boolean getIsTooltipViewVisible() {
        return this.isTooltipViewVisible;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        return true;
    }

    public final void scaleOut() {
        this.isTooltipViewVisible = false;
        scaleOut(this.scaleOutDurationMillis);
    }

    public final void setTooltipViewVisible(boolean z) {
        this.isTooltipViewVisible = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPassToolTip(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.DEFAULT_FADE_IN_DURATION_MILLIS = 250L;
        this.DEFAULT_FADE_OUT_DURATION_MILLIS = 400L;
        this.DEFAULT_DIVET_WIDTH = 24;
        this.DEFAULT_DIVET_HEIGHT = 16;
        this.textColor = R.color.red;
        this.toolTipBackgroundColor = R.color.pp_attraction_preview_wall_tool_tip_background;
        int i2 = R.style.TWDCFont_Heavy_B1_D_Bold;
        this.defaultStyle = i2;
        this.fadeInDurationMillis = 250L;
        this.fadeOutDurationMillis = 400L;
        this.scaleOutDurationMillis = 400L;
        this.divetWidth = 24;
        this.divetHeight = 16;
        init(i == 0 ? i2 : i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PhotoPassToolTip);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        if (indexCount >= 0) {
            int i3 = 0;
            while (true) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.PhotoPassToolTip_toolTipFadeInDurationMillis) {
                    this.fadeInDurationMillis = typedArrayObtainStyledAttributes.getInt(index, (int) this.DEFAULT_FADE_IN_DURATION_MILLIS);
                } else if (index == R.styleable.PhotoPassToolTip_toolTipFadeOutDurationMillis) {
                    this.fadeOutDurationMillis = typedArrayObtainStyledAttributes.getInt(index, (int) this.DEFAULT_FADE_OUT_DURATION_MILLIS);
                } else if (index == R.styleable.PhotoPassToolTip_toolTipScaleOutDurationMillis) {
                    this.scaleOutDurationMillis = typedArrayObtainStyledAttributes.getInt(index, (int) this.DEFAULT_FADE_OUT_DURATION_MILLIS);
                } else {
                    ImageView imageView = null;
                    TextView textView = null;
                    TextView textView2 = null;
                    TextView textView3 = null;
                    TextView textView4 = null;
                    TextView textView5 = null;
                    ImageView imageView2 = null;
                    if (index == R.styleable.PhotoPassToolTip_toolTipTextColor) {
                        TextView textView6 = this.textView;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textView");
                        } else {
                            textView = textView6;
                        }
                        textView.setTextColor(typedArrayObtainStyledAttributes.getColor(index, this.textColor));
                    } else if (index == R.styleable.PhotoPassToolTip_toolTipBackgroundColor) {
                        TextView textView7 = this.textView;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textView");
                        } else {
                            textView2 = textView7;
                        }
                        textView2.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(index, this.toolTipBackgroundColor));
                    } else if (index == R.styleable.PhotoPassToolTip_toolTipText) {
                        TextView textView8 = this.textView;
                        if (textView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textView");
                        } else {
                            textView3 = textView8;
                        }
                        textView3.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(typedArrayObtainStyledAttributes.getString(index)));
                    } else if (index == R.styleable.PhotoPassToolTip_toolTipTextStyle) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.defaultStyle);
                        TextView textView9 = this.textView;
                        if (textView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textView");
                        } else {
                            textView4 = textView9;
                        }
                        textView4.setTextAppearance(context, resourceId);
                    } else if (index == R.styleable.PhotoPassToolTip_toolTipLineSpacingExtra) {
                        TextView textView10 = this.textView;
                        if (textView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textView");
                            textView10 = null;
                        }
                        float dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                        TextView textView11 = this.textView;
                        if (textView11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textView");
                        } else {
                            textView5 = textView11;
                        }
                        Intrinsics.checkNotNull(textView5);
                        textView10.setLineSpacing(dimension, textView5.getLineSpacingMultiplier());
                    } else if (index == R.styleable.PhotoPassToolTip_toolTipDivetHeight) {
                        ImageView imageView3 = this.toolTipDivet;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolTipDivet");
                        } else {
                            imageView2 = imageView3;
                        }
                        imageView2.getLayoutParams().height = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.DEFAULT_DIVET_HEIGHT);
                    } else if (index == R.styleable.PhotoPassToolTip_toolTipDivetWidth) {
                        ImageView imageView4 = this.toolTipDivet;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolTipDivet");
                        } else {
                            imageView = imageView4;
                        }
                        imageView.getLayoutParams().width = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.DEFAULT_DIVET_WIDTH);
                    }
                }
                if (i3 == indexCount) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void fadeIn(long fadeInDurationMillis) {
        setAlpha(0.0f);
        setVisibility(0);
        animate().alpha(1.0f).setDuration(fadeInDurationMillis).setListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.photopasslib.ui.view.PhotoPassToolTip.fadeIn.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                PhotoPassToolTip.this.setVisibility(0);
                PhotoPassToolTip.this.setAlpha(1.0f);
            }
        });
    }

    private final void fadeOut(long fadeOutDurationMillis) {
        animate().alpha(0.0f).setDuration(fadeOutDurationMillis).setListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.photopasslib.ui.view.PhotoPassToolTip.fadeOut.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                PhotoPassToolTip.this.setVisibility(8);
                PhotoPassToolTip.this.setAlpha(0.0f);
            }
        });
    }

    private final void scaleOut(long scaleOutDurationMillis) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 1.0f);
        scaleAnimation.setDuration(scaleOutDurationMillis);
        scaleAnimation.setFillAfter(false);
        scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.photopasslib.ui.view.PhotoPassToolTip$scaleOut$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                this.this$0.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        startAnimation(scaleAnimation);
    }
}
