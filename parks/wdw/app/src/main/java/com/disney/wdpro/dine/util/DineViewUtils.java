package com.disney.wdpro.dine.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.i;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.linkhelper.RichTextView;
import com.disney.wdpro.support.widget.l;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.y;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Transformation;

/* JADX INFO: loaded from: classes34.dex */
@Instrumented
public class DineViewUtils {
    public static final int DEFAULT_ANIMATION_TIME = 500;
    private static final int DEFAULT_ZERO_SIZE_VALUE = 0;
    public static final int DURATION_MULTIPLIER = 2;
    private static final int NORMAL_DEGREE_VALUE = 0;
    public static final float OPACITY_VALUE_CONFIRM = 0.8f;
    private static final float PIVOT_X_CENTER_COORDINATE = 0.5f;
    private static final float PIVOT_Y_CENTER_COORDINATE = 0.5f;
    public static final int POSITION_ORIGIN = 0;
    public static final int QUICK_RETURN_ANIMATION_DURATION = 300;
    public static final int QUICK_RETURN_CTA_ANIMATION_DURATION = 250;
    private static final int ROTATED_DEGREE_VALUE = 135;
    private static final RotateAnimation ROTATE_ANIMATION = new RotateAnimation(0.0f, 135.0f, 1, 0.5f, 1, 0.5f);
    private static final RotateAnimation REVERSE_ROTATE_ANIMATION = new RotateAnimation(135.0f, 0.0f, 1, 0.5f, 1, 0.5f);

    public static class CircleCropTransform implements Transformation {
        public String key() {
            return "circle";
        }

        public Bitmap transform(Bitmap bitmap) {
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
            if (bitmapCreateBitmap != bitmap) {
                bitmap.recycle();
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, bitmap.getConfig());
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
            paint.setAntiAlias(true);
            float f = iMin / 2.0f;
            canvas.drawCircle(f, f, f, paint);
            bitmapCreateBitmap.recycle();
            return bitmapCreateBitmap2;
        }
    }

    private static class SpanWithoutUnderline extends ClickableSpan {
        private SpanWithoutUnderline() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void buildCreditCardPoliciesLink(RichTextView richTextView, Context context, final PaymentInfoDA.ActionsListener actionsListener) {
        String string = context.getString(R.string.dine_credit_card_guarantee_message);
        int iIndexOf = string.indexOf("Guest Policies");
        int iLastIndexOf = string.lastIndexOf("for this");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.util.DineViewUtils.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                actionsListener.onViewGuestPolicies();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
            }
        }, iIndexOf, iLastIndexOf, 33);
        if (richTextView.getLinksClickable()) {
            richTextView.setMovementMethod(LinkMovementMethod.getInstance());
            richTextView.setHighlightColor(context.getResources().getColor(android.R.color.transparent));
        }
        richTextView.setText(spannableString);
    }

    public static TextView createNumberStepperView(Context context) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        Typeface typeface = Typefaces.get(context, "fonts/inspiretwdc_light.ttf");
        i.n(textView, R.style.sb_dine_party_size_number_view);
        textView.setTypeface(typeface);
        return textView;
    }

    public static void focusForAccessibility(final View view) {
        if (view == null) {
            return;
        }
        view.setFocusable(true);
        view.post(new Runnable() { // from class: com.disney.wdpro.dine.util.b
            @Override // java.lang.Runnable
            public final void run() {
                view.sendAccessibilityEvent(8);
            }
        });
    }

    private static l getRoundedImageFromResource(int i, Context context) {
        return new l(BitmapFactoryInstrumentation.decodeResource(context.getResources(), i));
    }

    public static void loadPlaceHolderImage(String str, Context context, TextView textView) {
        if (y.b(str)) {
            textView.setText(context.getString(R.string.icon_dining));
        } else {
            textView.setText(str);
        }
    }

    public static void loadRoundedAvatarFromUrl(String str, Context context, ImageView imageView) {
        loadRoundedImageFromUrl(str, context, imageView, R.drawable.default_avatar);
    }

    public static void loadRoundedImageFromDrawable(int i, Context context, ImageView imageView) {
        imageView.setImageDrawable(new l(BitmapFactoryInstrumentation.decodeResource(context.getResources(), i)));
    }

    public static void loadRoundedImageFromUrl(String str, final Context context, final ImageView imageView, final TextView textView) {
        Picasso.get().load(str).transform(new CircleCropTransform()).into(imageView, new Callback() { // from class: com.disney.wdpro.dine.util.DineViewUtils.1
            public void onError(Exception exc) {
                DineViewUtils.loadPlaceHolderImage(null, context, textView);
            }

            public void onSuccess() {
                textView.setVisibility(8);
                imageView.setVisibility(0);
            }
        });
    }

    public static void setAppBarLayoutChildScrollFlag(View view, int i) {
        if (view.getLayoutParams() instanceof AppBarLayout.e) {
            view.getLayoutParams().g(i);
            view.requestLayout();
        }
    }

    public static void setImageToCard(Context context, ImageView imageView, TextView textView, String str, String str2) {
        if (textView != null) {
            textView.setVisibility(0);
            loadPlaceHolderImage(str2, context, textView);
        }
        if (y.b(str)) {
            return;
        }
        loadRoundedImageFromUrl(str, context, imageView, textView);
    }

    private static void loadRoundedImageFromUrl(String str, Context context, ImageView imageView, int i) {
        l roundedImageFromResource = getRoundedImageFromResource(i, context);
        if (!y.b(str)) {
            Picasso.get().load(str).transform(new CircleCropTransform()).placeholder(roundedImageFromResource).error(roundedImageFromResource).into(imageView);
        } else {
            imageView.setImageDrawable(roundedImageFromResource);
        }
    }
}
