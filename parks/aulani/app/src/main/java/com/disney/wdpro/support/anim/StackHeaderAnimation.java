package com.disney.wdpro.support.anim;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.widget.TextSwitcher;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: StackHeaderAnimation.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 $2\u00020\u0001:\u0001$B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J \u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0016J\u0006\u0010!\u001a\u00020\u001aJ\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/anim/StackHeaderAnimation;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "context", "Landroid/content/Context;", "header", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "imageHeight", "", "(Landroid/content/Context;Lcom/disney/wdpro/support/widget/SnowballHeader;F)V", "disneyBlue", "", "endPosition", "evaluator", "Landroid/animation/ArgbEvaluator;", "headerContainer", "Landroid/view/View;", "heatherFunctionIntercept", "heatherFunctionSlope", "imageFunctionIntercept", "imageFunctionSlope", "initialToolbarElevation", "startPosition", "toolbarText", "totalScrolled", "white", "createAnimationFunctions", "", "evaluateFunctions", "onScrolled", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "dy", "reset", "setToolbarAlpha", "alphaPercentage", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class StackHeaderAnimation extends RecyclerView.OnScrollListener {
    public static final float START_POSITION_IMAGE_HEIGHT_RATIO = 0.33333334f;
    private final Context context;
    private final int disneyBlue;
    private float endPosition;
    private ArgbEvaluator evaluator;
    private final SnowballHeader header;
    private View headerContainer;
    private float heatherFunctionIntercept;
    private float heatherFunctionSlope;
    private float imageFunctionIntercept;
    private float imageFunctionSlope;
    private final float imageHeight;
    private final float initialToolbarElevation;
    private float startPosition;
    private View toolbarText;
    private int totalScrolled;
    private final int white;

    public StackHeaderAnimation(Context context, SnowballHeader snowballHeader, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snowballHeader, "header");
        this.context = context;
        this.header = snowballHeader;
        this.imageHeight = f;
        this.evaluator = new ArgbEvaluator();
        int color = ContextCompat.getColor(context, R.color.white);
        this.white = color;
        this.disneyBlue = ContextCompat.getColor(context, R.color.disney_blue);
        this.initialToolbarElevation = context.getResources().getDimension(R.dimen.abc_action_bar_elevation_material);
        createAnimationFunctions();
        snowballHeader.setVisibility(0);
        snowballHeader.setNavigationIconColor(color);
        TextSwitcher headerViewTitle = snowballHeader.getHeaderViewTitle();
        Intrinsics.checkNotNullExpressionValue(headerViewTitle, "header.headerViewTitle");
        this.toolbarText = headerViewTitle;
        snowballHeader.findViewById(R.id.snowball_toolbar).setBackgroundColor(0);
        Object parent = snowballHeader.getParent();
        View view = parent instanceof View ? (View) parent : null;
        this.headerContainer = view;
        if (view != null) {
            view.setElevation(0.0f);
        }
        snowballHeader.getDividerView().setVisibility(8);
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
            reset();
        }
        this.totalScrolled += dy;
        evaluateFunctions();
    }

    private final void createAnimationFunctions() {
        Resources resources = this.context.getResources();
        float f = this.imageHeight;
        this.startPosition = (-f) * 0.33333334f;
        float dimension = (-f) + resources.getDimension(R.dimen.snowball_header_height);
        this.endPosition = dimension;
        float f2 = this.startPosition;
        float f3 = f2 - dimension;
        float f4 = (-1.0f) / f3;
        this.heatherFunctionSlope = f4;
        this.heatherFunctionIntercept = (-f2) * f4;
        float f5 = 1.0f / f3;
        this.imageFunctionSlope = f5;
        this.imageFunctionIntercept = (-dimension) * f5;
    }

    public final void reset() {
        this.totalScrolled = 0;
    }

    private final void evaluateFunctions() {
        if (this.imageHeight >= 0.0f) {
            float f = -this.totalScrolled;
            if (f <= this.endPosition) {
                setToolbarAlpha(1.0f);
                this.header.setNavigationIconColor(this.disneyBlue);
                return;
            } else {
                if (f >= this.startPosition) {
                    setToolbarAlpha(0.0f);
                    this.header.setNavigationIconColor(this.white);
                    return;
                }
                float f2 = (this.heatherFunctionSlope * f) + this.heatherFunctionIntercept;
                SnowballHeader snowballHeader = this.header;
                Object objEvaluate = this.evaluator.evaluate(f2, Integer.valueOf(this.white), Integer.valueOf(this.disneyBlue));
                Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                snowballHeader.setNavigationIconColor(((Integer) objEvaluate).intValue());
                setToolbarAlpha(f2);
                return;
            }
        }
        this.header.setAlpha(1.0f);
    }

    private final void setToolbarAlpha(float alphaPercentage) {
        this.toolbarText.setAlpha(alphaPercentage);
        View view = this.headerContainer;
        if (view != null) {
            view.setElevation(this.initialToolbarElevation * alphaPercentage);
        }
        this.header.setBackgroundColor(Color.argb(MathKt.roundToInt(alphaPercentage * 255), 255, 255, 255));
    }
}
