package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.e0;
import com.disney.wdpro.facility.flex.c0;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.business.APIConstants;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 _2\u00020\u0001:\u0001\u0013B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0018¢\u0006\u0004\b!\u0010\u001bJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b#\u0010\u001bJ\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020-0,¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010K\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010M\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010LR\u0014\u0010N\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010LR\u0014\u0010U\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010LR\u0016\u0010V\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010PR\u0018\u0010W\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010PR\u0016\u0010X\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\\R\"\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020-0,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lcom/disney/wdpro/support/widget/Loader;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "Landroid/content/res/TypedArray;", APIConstants.UrlParams.ATTRIBUTES, "b", "(Landroid/content/res/TypedArray;)V", "", "paddingValues", "c", "([I)V", "a", "", "getPivotX", "()F", "getPivotY", "", CBSpecialEventsConstants.TITLE, "setMessage", "(Ljava/lang/String;)V", "Landroidx/lifecycle/e0;", "lifecycleOwner", "setLifecycleOwner", "(Landroidx/lifecycle/e0;)V", "tag", "setTrackingTag", "className", "setTrackingClassName", "Lcom/disney/wdpro/analytics/t$c;", "teamName", "setTrackingTeamName", "(Lcom/disney/wdpro/analytics/t$c;)V", "Lcom/disney/wdpro/analytics/t$b;", "spinnerType", "setTrackingSpinnerType", "(Lcom/disney/wdpro/analytics/t$b;)V", "", "", "setTrackingAdditionalAttributes", "(Ljava/util/Map;)V", "", "visibility", "setVisibility", "(I)V", "Lcom/disney/wdpro/analytics/t;", "timeTracker", "Lcom/disney/wdpro/analytics/t;", "getTimeTracker", "()Lcom/disney/wdpro/analytics/t;", "setTimeTracker", "(Lcom/disney/wdpro/analytics/t;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "spinnerImageView", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "Landroid/widget/ImageView;", "warningImageView", "Landroid/widget/ImageView;", "distanceToBottom", "I", "loaderImageMarginTopText", "loaderSize", CBSpecialEventsConstants.MESSAGE, "Ljava/lang/String;", "", "customLayoutParams", "Z", "loaderMessageStyle", "loaderMessageFont", "trackingTag", "trackingClassName", "trackingTeamName", "Lcom/disney/wdpro/analytics/t$c;", "trackingSpinnerType", "Lcom/disney/wdpro/analytics/t$b;", "Landroidx/lifecycle/e0;", "trackingAdditionalAttributes", "Ljava/util/Map;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Loader.kt\ncom/disney/wdpro/support/widget/Loader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,541:1\n1#2:542\n255#3:543\n255#3:544\n*S KotlinDebug\n*F\n+ 1 Loader.kt\ncom/disney/wdpro/support/widget/Loader\n*L\n508#1:543\n525#1:544\n*E\n"})
public final class Loader extends RelativeLayout {
    private static final int UNDEFINE_COLOR = -1;
    private boolean customLayoutParams;
    private final int distanceToBottom;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @Nullable
    private e0 lifecycleOwner;
    private final int loaderImageMarginTopText;
    private final int loaderMessageFont;
    private final int loaderMessageStyle;
    private final int loaderSize;

    @Nullable
    private String message;

    @NotNull
    private final ProgressWheel spinnerImageView;
    private TextView textView;

    @Inject
    public com.disney.wdpro.analytics.t timeTracker;

    @NotNull
    private Map<String, ? extends Object> trackingAdditionalAttributes;

    @Nullable
    private String trackingClassName;

    @NotNull
    private com.disney.wdpro.analytics.t.b trackingSpinnerType;

    @NotNull
    private String trackingTag;

    @NotNull
    private com.disney.wdpro.analytics.t.c trackingTeamName;
    private ImageView warningImageView;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Loader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.trackingTag = "Loader";
        this.trackingTeamName = com.disney.wdpro.analytics.t.c.OTHER;
        this.trackingSpinnerType = com.disney.wdpro.analytics.t.b.PARTIAL;
        this.trackingAdditionalAttributes = MapsKt.emptyMap();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h70.n.Loader, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.message = typedArrayObtainStyledAttributes.getString(h70.n.Loader_loader_message);
        String string = typedArrayObtainStyledAttributes.getString(h70.n.Loader_loader_gluetext_message);
        int i = typedArrayObtainStyledAttributes.getInt(h70.n.Loader_gluetextdoc, 0);
        this.loaderMessageStyle = typedArrayObtainStyledAttributes.getResourceId(h70.n.Loader_loader_message_style, h70.m.TWDCFont_Light_B2_D);
        this.loaderMessageFont = typedArrayObtainStyledAttributes.getResourceId(h70.n.Loader_loader_message_font, h70.f.twdc_font_light);
        this.distanceToBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(h70.n.Loader_distance_to_bottom, 0);
        int color = typedArrayObtainStyledAttributes.getColor(h70.n.Loader_progress_wheel_background, -1);
        this.loaderImageMarginTopText = typedArrayObtainStyledAttributes.getDimensionPixelSize(h70.n.Loader_loader_image_margin_top, getResources().getDimensionPixelSize(h70.d.loader_image_margin_top));
        this.loaderSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(h70.n.Loader_progress_wheel_size, getResources().getDimensionPixelSize(h70.d.loader_width));
        ProgressWheel progressWheel = new ProgressWheel(context, attributeSet);
        this.spinnerImageView = progressWheel;
        if (color != -1) {
            progressWheel.setBackgroundColor(color);
        }
        if (!isInEditMode()) {
            d();
            if (string != null && this.glueTextUtil != null) {
                String strD = getGlueTextUtil().d(string, com.disney.wdpro.facility.flex.l.a(i));
                if (strD.length() > 0) {
                    this.message = strD;
                }
            }
            b(typedArrayObtainStyledAttributes);
            a();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void a() {
        if (!this.customLayoutParams) {
            setPadding(0, getResources().getDimensionPixelSize(h70.d.loader_padding_top), 0, 0);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.textView = new TextView(getContext());
        layoutParams.addRule(14);
        TextView textView = this.textView;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        com.disney.wdpro.facility.flex.e0.v(textView);
        TextView textView2 = this.textView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView2 = null;
        }
        textView2.setTextAppearance(this.loaderMessageStyle);
        TextView textView3 = this.textView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView3 = null;
        }
        textView3.setTypeface(com.disney.wdpro.support.font.a.h(getContext(), this.loaderMessageFont));
        TextView textView4 = this.textView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView4 = null;
        }
        textView4.setGravity(17);
        TextView textView5 = this.textView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView5 = null;
        }
        textView5.setLayoutParams(layoutParams);
        String str = this.message;
        if (str != null) {
            TextView textView6 = this.textView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView6 = null;
            }
            textView6.setText(str);
        }
        int i = this.loaderSize;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i);
        if (this.message != null) {
            layoutParams2.setMargins(0, this.loaderImageMarginTopText, 0, 0);
        }
        layoutParams2.addRule(13);
        TextView textView7 = this.textView;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView7 = null;
        }
        layoutParams2.addRule(3, textView7.getId());
        this.spinnerImageView.setLayoutParams(layoutParams2);
        com.disney.wdpro.facility.flex.e0.v(this.spinnerImageView);
        ImageView imageView = new ImageView(getContext());
        this.warningImageView = imageView;
        imageView.setLayoutParams(layoutParams2);
        ImageView imageView2 = this.warningImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningImageView");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = this.warningImageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningImageView");
            imageView3 = null;
        }
        imageView3.setImageResource(h70.e.ic_alert_gray_big);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(0, this.distanceToBottom);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.spinnerImageView.getId());
        View view2 = new View(getContext());
        view2.setLayoutParams(layoutParams3);
        View view3 = this.textView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            view3 = null;
        }
        addView(view3);
        addView(this.spinnerImageView);
        View view4 = this.warningImageView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningImageView");
        } else {
            view = view4;
        }
        addView(view);
        addView(view2);
    }

    private final void b(TypedArray attributes) {
        if (attributes == null) {
            return;
        }
        if (attributes.hasValue(h70.n.Loader_padding)) {
            int dimensionPixelSize = attributes.getDimensionPixelSize(h70.n.Loader_padding, 0);
            int[] iArr = new int[4];
            for (int i = 0; i < 4; i++) {
                iArr[i] = dimensionPixelSize;
            }
            c(iArr);
            return;
        }
        boolean zHasValue = attributes.hasValue(h70.n.Loader_padding_left);
        boolean zHasValue2 = attributes.hasValue(h70.n.Loader_padding_top);
        boolean zHasValue3 = attributes.hasValue(h70.n.Loader_padding_right);
        boolean zHasValue4 = attributes.hasValue(h70.n.Loader_padding_bottom);
        if (zHasValue || zHasValue2 || zHasValue3 || zHasValue4) {
            c(new int[]{attributes.getDimensionPixelSize(h70.n.Loader_padding_left, 0), attributes.getDimensionPixelSize(h70.n.Loader_padding_top, 0), attributes.getDimensionPixelSize(h70.n.Loader_padding_right, 0), attributes.getDimensionPixelSize(h70.n.Loader_padding_bottom, 0)});
        }
    }

    private final void c(int[] paddingValues) {
        setPadding(paddingValues[0], paddingValues[1], paddingValues[2], paddingValues[3]);
        this.customLayoutParams = true;
    }

    private final void d() {
        try {
            Object applicationContext = getContext().getApplicationContext();
            if (!(applicationContext instanceof h70.p)) {
                throw new IllegalStateException("Application must implement SupportComponentProvider");
            }
            ((h70.p) applicationContext).q().e(this);
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @Override // android.view.View
    public float getPivotX() {
        return this.spinnerImageView.getPivotX();
    }

    @Override // android.view.View
    public float getPivotY() {
        return this.spinnerImageView.getPivotY();
    }

    @NotNull
    public final com.disney.wdpro.analytics.t getTimeTracker() {
        com.disney.wdpro.analytics.t tVar = this.timeTracker;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    public final void setGlueTextUtil(@NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.glueTextUtil = lVar;
    }

    public final void setLifecycleOwner(@NotNull e0 lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
    }

    public final void setMessage(@Nullable String title) {
        if (title != null) {
            TextView textView = this.textView;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView = null;
            }
            textView.setText(title);
            ViewGroup.LayoutParams layoutParams = this.spinnerImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).setMargins(0, this.loaderImageMarginTopText, 0, 0);
            this.spinnerImageView.invalidate();
            TextView textView3 = this.textView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
            } else {
                textView2 = textView3;
            }
            textView2.invalidate();
        }
    }

    public final void setTimeTracker(@NotNull com.disney.wdpro.analytics.t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "<set-?>");
        this.timeTracker = tVar;
    }

    public final void setTrackingAdditionalAttributes(@NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(attributes, APIConstants.UrlParams.ATTRIBUTES);
        this.trackingAdditionalAttributes = attributes;
    }

    public final void setTrackingClassName(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.trackingClassName = className;
    }

    public final void setTrackingSpinnerType(@NotNull com.disney.wdpro.analytics.t.b spinnerType) {
        Intrinsics.checkNotNullParameter(spinnerType, "spinnerType");
        this.trackingSpinnerType = spinnerType;
    }

    public final void setTrackingTag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.trackingTag = tag;
    }

    public final void setTrackingTeamName(@NotNull com.disney.wdpro.analytics.t.c teamName) {
        Intrinsics.checkNotNullParameter(teamName, "teamName");
        this.trackingTeamName = teamName;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        if (this.timeTracker != null) {
            if (visibility == 0 && getVisibility() != 0) {
                String strC = this.trackingClassName;
                if (strC == null) {
                    strC = c0.c(this.lifecycleOwner, getContext(), "Loader", this.trackingTag);
                }
                com.disney.wdpro.analytics.t.o(getTimeTracker(), this.trackingTag, strC, this.trackingTeamName, this.trackingSpinnerType, this.trackingAdditionalAttributes, false, (Integer) null, 96, (Object) null);
            } else if ((visibility == 8 || visibility == 4) && getVisibility() == 0) {
                com.disney.wdpro.analytics.t.r(getTimeTracker(), this.trackingTag, false, (Integer) null, 6, (Object) null);
            }
        }
        super.setVisibility(visibility);
        this.spinnerImageView.setVisibility(visibility);
        TextView textView = this.textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        textView.setVisibility(visibility);
    }
}
