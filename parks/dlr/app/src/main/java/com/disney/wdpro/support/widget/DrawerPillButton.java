package com.disney.wdpro.support.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJG\u0010\u0014\u001a\u00020\u00132\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\u00020\u00172\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!JÅ\u0001\u0010+\u001a\u00020\u001a2\"\u0010#\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\"\u0010$\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\"\u0010%\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\"\u0010&\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u001a2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u001a2\u0006\u0010?\u001a\u0002012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\u001a2\u0006\u0010E\u001a\u000201¢\u0006\u0004\bF\u00104R\u0016\u0010G\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010I\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010Q\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR&\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR&\u0010T\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR&\u0010U\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR&\u0010V\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010SR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010XR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010XR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010XR\u0016\u0010]\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010`\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010XR\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0014\u0010h\u001a\u00020K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lcom/disney/wdpro/support/widget/DrawerPillButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "background", "defaultColor", "angle", "", "buttonCornerRadius", "strokeColor", "Landroid/graphics/drawable/GradientDrawable;", "d", "(Ljava/util/ArrayList;Ljava/lang/String;IFI)Landroid/graphics/drawable/GradientDrawable;", "normalColorsList", "", "f", "(Ljava/util/ArrayList;Ljava/lang/String;)[I", "", "m", "()V", "Lcom/disney/wdpro/support/widget/h;", "iconPosition", "Landroid/widget/TextView;", "g", "(Lcom/disney/wdpro/support/widget/h;)Landroid/widget/TextView;", "Lx4/e;", "normalBackground", "pressedBackground", "selectedBackground", "disabledBackground", "normalStrokeColor", "pressedStrokeColor", "selectedStrokeColor", "disabledStrokeColor", "h", "(Lx4/e;Lx4/e;Lx4/e;Lx4/e;FIIII)V", "Landroid/view/View$OnClickListener;", "clickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "selected", "setSelected", "(Z)V", "Lcom/disney/wdpro/support/widget/k;", "listener", "setOnCheckedChangeListener", "(Lcom/disney/wdpro/support/widget/k;)V", "text", "setText", "(Ljava/lang/String;)V", "", "getText", "()Ljava/lang/CharSequence;", "show", "k", "(ZLcom/disney/wdpro/support/widget/h;)V", CBSpecialEventsConstants.ICON, "i", "(Ljava/lang/String;Lcom/disney/wdpro/support/widget/h;)V", "enable", "e", "checkedModeEnabled", "Z", "onCheckedChangeListener", "Lcom/disney/wdpro/support/widget/k;", "Lcom/disney/wdpro/support/views/n;", "externalClickListener", "Lcom/disney/wdpro/support/views/n;", "pbIconLeft", "Landroid/widget/TextView;", "pbIconRight", "pbText", "normalStateColors", "Ljava/util/ArrayList;", "pressedStateColors", "disabledStateColors", "selectedStateColors", "defaultGradientAngle", "I", "bgNormalGradientAngle", "bgPressedGradientAngle", "bgSelectedGradientAngle", "bgDisabledGradientAngle", "defaultNormalBackground", "Ljava/lang/String;", "defaultPressedBackground", "defaultSelectedBackground", "defaultDisabledBackground", "defaultStrokeWidth", "defaultRadius", "F", "cornerRadius", "getDebouncedOnClickListener", "()Lcom/disney/wdpro/support/views/n;", "debouncedOnClickListener", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawerPillButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawerPillButton.kt\ncom/disney/wdpro/support/widget/DrawerPillButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,393:1\n1563#2:394\n1634#2,3:395\n*S KotlinDebug\n*F\n+ 1 DrawerPillButton.kt\ncom/disney/wdpro/support/widget/DrawerPillButton\n*L\n197#1:394\n197#1:395,3\n*E\n"})
public final class DrawerPillButton extends FrameLayout {
    public static final int $stable = 8;
    private int bgDisabledGradientAngle;
    private int bgNormalGradientAngle;
    private int bgPressedGradientAngle;
    private int bgSelectedGradientAngle;
    private boolean checkedModeEnabled;
    private float cornerRadius;

    @NotNull
    private String defaultDisabledBackground;
    private int defaultGradientAngle;

    @NotNull
    private String defaultNormalBackground;

    @NotNull
    private String defaultPressedBackground;
    private float defaultRadius;

    @NotNull
    private String defaultSelectedBackground;
    private int defaultStrokeWidth;

    @NotNull
    private ArrayList<String> disabledStateColors;

    @Nullable
    private com.disney.wdpro.support.views.n externalClickListener;

    @NotNull
    private ArrayList<String> normalStateColors;

    @Nullable
    private k onCheckedChangeListener;

    @NotNull
    private TextView pbIconLeft;

    @NotNull
    private TextView pbIconRight;

    @NotNull
    private TextView pbText;

    @NotNull
    private ArrayList<String> pressedStateColors;

    @NotNull
    private ArrayList<String> selectedStateColors;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/widget/DrawerPillButton$a", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends com.disney.wdpro.support.views.n {
        a() {
        }

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View v) {
            if (DrawerPillButton.this.checkedModeEnabled) {
                DrawerPillButton.this.m();
            }
            com.disney.wdpro.support.views.n nVar = DrawerPillButton.this.externalClickListener;
            if (nVar != null) {
                nVar.onClick(v);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DrawerPillButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final GradientDrawable d(ArrayList<String> background, String defaultColor, int angle, float buttonCornerRadius, int strokeColor) {
        GradientDrawable gradientDrawable = new GradientDrawable(com.disney.wdpro.facility.flex.h.INSTANCE.b(angle), f(background, defaultColor));
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadius(buttonCornerRadius);
        gradientDrawable.setStroke(this.defaultStrokeWidth, strokeColor);
        return gradientDrawable;
    }

    private final int[] f(ArrayList<String> normalColorsList, String defaultColor) {
        if (normalColorsList.isEmpty()) {
            return new int[]{Color.parseColor(defaultColor), Color.parseColor(defaultColor)};
        }
        if (normalColorsList.size() < 2) {
            return new int[]{Color.parseColor(normalColorsList.get(0)), Color.parseColor(normalColorsList.get(0))};
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(normalColorsList, 10));
        Iterator<T> it = normalColorsList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    private final TextView g(h iconPosition) {
        return h.RIGHT == iconPosition ? this.pbIconRight : this.pbIconLeft;
    }

    private final com.disney.wdpro.support.views.n getDebouncedOnClickListener() {
        return new a();
    }

    public static /* synthetic */ void j(DrawerPillButton drawerPillButton, String str, h hVar, int i, Object obj) {
        if ((i & 2) != 0) {
            hVar = h.RIGHT;
        }
        drawerPillButton.i(str, hVar);
    }

    public static /* synthetic */ void l(DrawerPillButton drawerPillButton, boolean z, h hVar, int i, Object obj) {
        if ((i & 2) != 0) {
            hVar = h.RIGHT;
        }
        drawerPillButton.k(z, hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        setSelected(!isSelected());
        invalidate();
    }

    public final void e(boolean enable) {
        this.checkedModeEnabled = enable;
    }

    @Nullable
    public final CharSequence getText() {
        return this.pbText.getText();
    }

    public final void h(@NotNull x4.e<ArrayList<String>, Integer> normalBackground, @NotNull x4.e<ArrayList<String>, Integer> pressedBackground, @NotNull x4.e<ArrayList<String>, Integer> selectedBackground, @NotNull x4.e<ArrayList<String>, Integer> disabledBackground, float buttonCornerRadius, int normalStrokeColor, int pressedStrokeColor, int selectedStrokeColor, int disabledStrokeColor) {
        Intrinsics.checkNotNullParameter(normalBackground, "normalBackground");
        Intrinsics.checkNotNullParameter(pressedBackground, "pressedBackground");
        Intrinsics.checkNotNullParameter(selectedBackground, "selectedBackground");
        Intrinsics.checkNotNullParameter(disabledBackground, "disabledBackground");
        Object obj = normalBackground.a;
        Intrinsics.checkNotNullExpressionValue(obj, "first");
        String str = this.defaultNormalBackground;
        Object obj2 = normalBackground.b;
        Intrinsics.checkNotNullExpressionValue(obj2, "second");
        GradientDrawable gradientDrawableD = d((ArrayList) obj, str, ((Number) obj2).intValue(), buttonCornerRadius, normalStrokeColor);
        Object obj3 = pressedBackground.a;
        Intrinsics.checkNotNullExpressionValue(obj3, "first");
        String str2 = this.defaultPressedBackground;
        Object obj4 = pressedBackground.b;
        Intrinsics.checkNotNullExpressionValue(obj4, "second");
        GradientDrawable gradientDrawableD2 = d((ArrayList) obj3, str2, ((Number) obj4).intValue(), buttonCornerRadius, pressedStrokeColor);
        Object obj5 = selectedBackground.a;
        Intrinsics.checkNotNullExpressionValue(obj5, "first");
        String str3 = this.defaultSelectedBackground;
        Object obj6 = selectedBackground.b;
        Intrinsics.checkNotNullExpressionValue(obj6, "second");
        GradientDrawable gradientDrawableD3 = d((ArrayList) obj5, str3, ((Number) obj6).intValue(), buttonCornerRadius, selectedStrokeColor);
        Object obj7 = disabledBackground.a;
        Intrinsics.checkNotNullExpressionValue(obj7, "first");
        String str4 = this.defaultDisabledBackground;
        Object obj8 = disabledBackground.b;
        Intrinsics.checkNotNullExpressionValue(obj8, "second");
        GradientDrawable gradientDrawableD4 = d((ArrayList) obj7, str4, ((Number) obj8).intValue(), buttonCornerRadius, disabledStrokeColor);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableD4);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawableD2);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawableD3);
        stateListDrawable.addState(new int[0], gradientDrawableD);
        setBackground(stateListDrawable);
    }

    public final void i(@NotNull String icon, @NotNull h iconPosition) {
        Intrinsics.checkNotNullParameter(icon, CBSpecialEventsConstants.ICON);
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        g(iconPosition).setText(icon);
    }

    public final void k(boolean show, @NotNull h iconPosition) {
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        g(iconPosition).setVisibility(show ? 0 : 8);
    }

    public final void setOnCheckedChangeListener(@Nullable k listener) {
        this.onCheckedChangeListener = listener;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener clickListener) {
        if (clickListener instanceof com.disney.wdpro.support.views.n) {
            super.setOnClickListener(clickListener);
        } else {
            if (clickListener != null) {
                throw new IllegalArgumentException("Use DebouncedOnClickListener instead of View.OnClickListener to avoid duplicated click events");
            }
            this.externalClickListener = null;
        }
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        k kVar = this.onCheckedChangeListener;
        if (kVar != null) {
            kVar.a(this, selected);
        }
    }

    public final void setText(@Nullable String text) {
        if (!fb.m.b(text)) {
            this.pbText.setVisibility(8);
        } else {
            this.pbText.setVisibility(0);
            this.pbText.setText(text);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DrawerPillButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int integer = getResources().getInteger(h70.h.drawer_pill_button_default_gradient_angle);
        this.defaultGradientAngle = integer;
        this.bgNormalGradientAngle = integer;
        this.bgPressedGradientAngle = integer;
        this.bgSelectedGradientAngle = integer;
        this.bgDisabledGradientAngle = integer;
        com.disney.wdpro.facility.flex.h hVar = com.disney.wdpro.facility.flex.h.INSTANCE;
        this.defaultNormalBackground = hVar.a(context, h70.c.transparent);
        this.defaultPressedBackground = hVar.a(context, h70.c.hyperion_blue_actionable);
        this.defaultSelectedBackground = hVar.a(context, h70.c.hyperion_blue_focus);
        this.defaultDisabledBackground = hVar.a(context, h70.c.hyperion_blue_disabled);
        this.defaultStrokeWidth = getResources().getDimensionPixelSize(h70.d.drawer_pill_button_stroke_width);
        float dimension = getResources().getDimension(h70.d.drawer_pill_button_default_radius);
        this.defaultRadius = dimension;
        this.cornerRadius = dimension;
        LayoutInflater.from(context).inflate(h70.i.drawer_pill_button, (ViewGroup) this, true);
        View viewFindViewById = findViewById(h70.g.pb_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.pbText = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(h70.g.pb_icon_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.pbIconLeft = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(h70.g.pb_icon_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.pbIconRight = (TextView) viewFindViewById3;
        setClickable(true);
        setFocusable(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h70.n.PillButton, 0, 0);
        try {
            this.checkedModeEnabled = typedArrayObtainStyledAttributes.getBoolean(h70.n.PillButton_pbCheckableMode, false);
            String string = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBackgroundColorNormal);
            this.normalStateColors = new ArrayList<>(StringsKt.split$default(string == null ? this.defaultNormalBackground : string, new String[]{","}, false, 0, 6, (Object) null));
            int integer2 = typedArrayObtainStyledAttributes.getInteger(h70.n.PillButton_pbBackgroundNormalGradientAngle, this.defaultGradientAngle);
            this.bgNormalGradientAngle = integer2;
            x4.e<ArrayList<String>, Integer> eVar = new x4.e<>(this.normalStateColors, Integer.valueOf(integer2));
            String string2 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBackgroundColorPressed);
            this.pressedStateColors = new ArrayList<>(StringsKt.split$default(string2 == null ? this.defaultPressedBackground : string2, new String[]{","}, false, 0, 6, (Object) null));
            int integer3 = typedArrayObtainStyledAttributes.getInteger(h70.n.PillButton_pbBackgroundPressedGradientAngle, this.defaultGradientAngle);
            this.bgPressedGradientAngle = integer3;
            x4.e<ArrayList<String>, Integer> eVar2 = new x4.e<>(this.pressedStateColors, Integer.valueOf(integer3));
            String string3 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBackgroundColorSelected);
            this.selectedStateColors = new ArrayList<>(StringsKt.split$default(string3 == null ? this.defaultSelectedBackground : string3, new String[]{","}, false, 0, 6, (Object) null));
            int integer4 = typedArrayObtainStyledAttributes.getInteger(h70.n.PillButton_pbBackgroundSelectedGradientAngle, this.defaultGradientAngle);
            this.bgSelectedGradientAngle = integer4;
            x4.e<ArrayList<String>, Integer> eVar3 = new x4.e<>(this.selectedStateColors, Integer.valueOf(integer4));
            String string4 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBackgroundColorDisabled);
            this.disabledStateColors = new ArrayList<>(StringsKt.split$default(string4 == null ? this.defaultDisabledBackground : string4, new String[]{","}, false, 0, 6, (Object) null));
            int integer5 = typedArrayObtainStyledAttributes.getInteger(h70.n.PillButton_pbBackgroundDisabledGradientAngle, this.defaultGradientAngle);
            this.bgDisabledGradientAngle = integer5;
            x4.e<ArrayList<String>, Integer> eVar4 = new x4.e<>(this.disabledStateColors, Integer.valueOf(integer5));
            this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(h70.n.PillButton_pbCornerRadius, this.defaultRadius);
            String strA = hVar.a(context, h70.c.drawer_pill_button_border_stroke_color);
            String string5 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBorderColor);
            if (string5 != null) {
                strA = string5;
            }
            String string6 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBorderColorNormal);
            if (string6 != null) {
                strA = string6;
            }
            String string7 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBorderColorPressed);
            string7 = string7 == null ? strA : string7;
            String string8 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBorderColorSelected);
            string8 = string8 == null ? strA : string8;
            String string9 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbBorderColorDisabled);
            if (string9 == null) {
                string9 = strA;
                str = string9;
            } else {
                str = strA;
            }
            h(eVar, eVar2, eVar3, eVar4, this.cornerRadius, Color.parseColor(str), Color.parseColor(string7), Color.parseColor(string8), Color.parseColor(string9));
            String string10 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbIconRight);
            if (string10 == null || StringsKt.isBlank(string10)) {
                this.pbIconRight.setVisibility(8);
            } else {
                this.pbIconRight.setText(string10);
                this.pbIconRight.setVisibility(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(h70.n.PillButton_pbRightIconStyle, 0);
            if (resourceId != 0) {
                this.pbIconRight.setTextAppearance(resourceId);
            }
            k(typedArrayObtainStyledAttributes.getBoolean(h70.n.PillButton_pbShowRightIcon, false), h.RIGHT);
            String string11 = typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbIconRight);
            if (string11 == null || StringsKt.isBlank(string11)) {
                this.pbIconLeft.setVisibility(8);
            } else {
                this.pbIconLeft.setText(string11);
                this.pbIconLeft.setVisibility(0);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(h70.n.PillButton_pbRightIconStyle, 0);
            if (resourceId2 != 0) {
                this.pbIconLeft.setTextAppearance(resourceId2);
            }
            k(typedArrayObtainStyledAttributes.getBoolean(h70.n.PillButton_pbShowLeftIcon, false), h.LEFT);
            setText(typedArrayObtainStyledAttributes.getString(h70.n.PillButton_pbText));
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(h70.n.PillButton_pbFont, 0);
            if (resourceId3 != 0) {
                this.pbText.setTypeface(l4.h.h(context, resourceId3));
            }
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(h70.n.PillButton_pbTextSize, 0.0f);
            if (dimension2 != 0.0f) {
                this.pbText.setTextSize(dimension2);
            }
            typedArrayObtainStyledAttributes.recycle();
            setOnClickListener(getDebouncedOnClickListener());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ DrawerPillButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
