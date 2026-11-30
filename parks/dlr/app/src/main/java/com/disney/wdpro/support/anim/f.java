package com.disney.wdpro.support.anim;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.widget.TextSwitcher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 .2\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001bR\u0018\u0010-\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010$¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/anim/f;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "header", "", "imageHeight", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/widget/SnowballHeader;F)V", "", "a", "()V", "b", "alphaPercentage", "d", "(F)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "c", "Landroid/content/Context;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "F", "heatherFunctionSlope", "heatherFunctionIntercept", "imageFunctionSlope", "imageFunctionIntercept", "startPosition", "endPosition", "Landroid/view/View;", "toolbarText", "Landroid/view/View;", "totalScrolled", "I", "Landroid/animation/ArgbEvaluator;", "evaluator", "Landroid/animation/ArgbEvaluator;", "white", "disneyBlue", "initialToolbarElevation", "headerContainer", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class f extends RecyclerView.v {
    public static final float START_POSITION_IMAGE_HEIGHT_RATIO = 0.33333334f;

    @NotNull
    private final Context context;
    private final int disneyBlue;
    private float endPosition;

    @NotNull
    private ArgbEvaluator evaluator;

    @NotNull
    private final SnowballHeader header;

    @Nullable
    private View headerContainer;
    private float heatherFunctionIntercept;
    private float heatherFunctionSlope;
    private float imageFunctionIntercept;
    private float imageFunctionSlope;
    private final float imageHeight;
    private final float initialToolbarElevation;
    private float startPosition;

    @NotNull
    private View toolbarText;
    private int totalScrolled;
    private final int white;
    public static final int $stable = 8;

    public f(@NotNull Context context, @NotNull SnowballHeader snowballHeader, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snowballHeader, "header");
        this.context = context;
        this.header = snowballHeader;
        this.imageHeight = f;
        this.evaluator = new ArgbEvaluator();
        int color = androidx.core.content.a.getColor(context, h70.c.white);
        this.white = color;
        this.disneyBlue = androidx.core.content.a.getColor(context, h70.c.disney_blue);
        this.initialToolbarElevation = context.getResources().getDimension(h70.d.abc_action_bar_elevation_material);
        a();
        snowballHeader.setVisibility(0);
        snowballHeader.setNavigationIconColor(color);
        TextSwitcher headerViewTitle = snowballHeader.getHeaderViewTitle();
        Intrinsics.checkNotNullExpressionValue(headerViewTitle, "getHeaderViewTitle(...)");
        this.toolbarText = headerViewTitle;
        snowballHeader.getToolbar().setBackgroundColor(0);
        Object parent = snowballHeader.getParent();
        View view = parent instanceof View ? (View) parent : null;
        this.headerContainer = view;
        if (view != null) {
            view.setElevation(0.0f);
        }
        snowballHeader.getDividerView().setVisibility(8);
    }

    private final void a() {
        Resources resources = this.context.getResources();
        float f = this.imageHeight;
        this.startPosition = (-f) * 0.33333334f;
        float dimension = (-f) + resources.getDimension(h70.d.snowball_header_height);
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

    private final void b() {
        if (this.imageHeight < 0.0f) {
            this.header.setAlpha(1.0f);
            return;
        }
        float f = -this.totalScrolled;
        if (f <= this.endPosition) {
            d(1.0f);
            this.header.setNavigationIconColor(this.disneyBlue);
        } else {
            if (f >= this.startPosition) {
                d(0.0f);
                this.header.setNavigationIconColor(this.white);
                return;
            }
            float f2 = (this.heatherFunctionSlope * f) + this.heatherFunctionIntercept;
            SnowballHeader snowballHeader = this.header;
            Object objEvaluate = this.evaluator.evaluate(f2, Integer.valueOf(this.white), Integer.valueOf(this.disneyBlue));
            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            snowballHeader.setNavigationIconColor(((Integer) objEvaluate).intValue());
            d(f2);
        }
    }

    private final void d(float alphaPercentage) {
        this.toolbarText.setAlpha(alphaPercentage);
        View view = this.headerContainer;
        if (view != null) {
            view.setElevation(this.initialToolbarElevation * alphaPercentage);
        }
        this.header.setBackgroundColor(Color.argb(MathKt.roundToInt(alphaPercentage * 255), 255, 255, 255));
    }

    public final void c() {
        this.totalScrolled = 0;
    }

    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
            c();
        }
        this.totalScrolled += dy;
        b();
    }
}
