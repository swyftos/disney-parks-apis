package com.disney.hkdlcore.extensions;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.Modifier;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.AutomationID;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.HKDLCoreConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.tabs.TabLayout;
import d3.d0;
import d3.f0;
import d3.u;
import h4.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u000e\u001a\u00020\t*\u00020\u00102\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0001*\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u001c\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010!\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010$\u001a\u00020\u0001*\u00020\u00002\u0006\u0010#\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010#\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b#\u0010\u0003\u001a\u0011\u0010&\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b&\u0010\u0003\u001a\u0011\u0010'\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b'\u0010\u0003\u001a1\u0010,\u001a\u00020\u0001*\u00020\u00002\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a¢\u0006\u0004\b,\u0010-\u001a\u0019\u00101\u001a\u00020\u0001*\u00020.2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102\u001a1\u00107\u001a\u00020\u0001*\u00020\u00002\u0006\u00104\u001a\u0002032\u0016\b\u0002\u00106\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u000105¢\u0006\u0004\b7\u00108\u001a)\u00109\u001a\u00020\t*\u0002032\u0016\b\u0002\u00106\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u000105¢\u0006\u0004\b9\u0010:\u001a%\u0010?\u001a\u00020\u0001*\u00020;2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=¢\u0006\u0004\b?\u0010@\u001a\u001f\u0010C\u001a\u0004\u0018\u00010B*\u0004\u0018\u00010\b2\b\b\u0001\u0010A\u001a\u00020\u001a¢\u0006\u0004\bC\u0010D\u001a\u001d\u0010G\u001a\u00020E*\u00020E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bG\u0010H¨\u0006I"}, d2 = {"Landroid/view/View;", C4Constants.LogDomain.DEFAULT, "focusAndShowKeyboard", "(Landroid/view/View;)V", "hideKeyboard", "Landroid/widget/TextView;", "setAutoBold", "(Landroid/widget/TextView;)V", "Landroid/content/Context;", C4Constants.LogDomain.DEFAULT, "key", C4Constants.LogDomain.DEFAULT, "isLocalizeNotFound", "(Landroid/content/Context;Ljava/lang/String;)Z", "localize", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/android/material/tabs/TabLayout;", "applyDisneyStyle", "(Lcom/google/android/material/tabs/TabLayout;)V", "Lcom/google/android/material/tabs/TabLayout$f;", C4Constants.LogDomain.DEFAULT, "textSize", "Landroid/graphics/Typeface;", "typeface", C4Constants.LogDomain.DEFAULT, "typefaceStyle", "setFont", "(Lcom/google/android/material/tabs/TabLayout$f;FLandroid/graphics/Typeface;I)V", "isExpanding", C4Constants.LogDomain.DEFAULT, "duration", "animateExpansion", "(Landroid/view/View;ZJ)V", "visible", "visibleGone", "(Landroid/view/View;Z)V", "invisible", "gone", "left", "top", "right", "bottom", "setMargins", "(Landroid/view/View;IIII)V", "Lcom/disney/hkdlcore/databinding/EmptyViewBinding;", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "status", "set", "(Lcom/disney/hkdlcore/databinding/EmptyViewBinding;Lcom/disney/hkdlcore/models/ui/EmptyStatus;)V", "Lcom/disney/hkdlcore/constants/AutomationID;", "const", C4Constants.LogDomain.DEFAULT, "map", "setContentDesc", "(Landroid/view/View;Lcom/disney/hkdlcore/constants/AutomationID;Ljava/util/Map;)V", "applyValue", "(Lcom/disney/hkdlcore/constants/AutomationID;Ljava/util/Map;)Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView;", C4Constants.LogDomain.DEFAULT, "Landroidx/recyclerview/widget/RecyclerView$p;", "decorations", "replaceItemDecorations", "(Landroidx/recyclerview/widget/RecyclerView;[Landroidx/recyclerview/widget/RecyclerView$p;)V", "drawableRes", "Landroid/graphics/drawable/Drawable;", "getDrawableOrNull", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "Landroidx/compose/ui/Modifier;", "contentDescription", "setSemanticsDescription", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\ncom/disney/hkdlcore/extensions/ViewKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,389:1\n1869#2,2:390\n1869#2,2:392\n216#3,2:394\n13805#4,2:396\n*S KotlinDebug\n*F\n+ 1 View.kt\ncom/disney/hkdlcore/extensions/ViewKt\n*L\n134#1:390,2\n143#1:392,2\n292#1:394,2\n302#1:396,2\n*E\n"})
public final class ViewKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EmptyStatus.values().length];
            try {
                iArr[EmptyStatus.CheckoutEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EmptyStatus.MyPurchaseEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EmptyStatus.OrderHistoryListEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EmptyStatus.OnePlatformEmpty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EmptyStatus.OnePlatformStoreClose.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EmptyStatus.SystemError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EmptyStatus.VoucherEmpty.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EmptyStatus.FoodOrderListEmpty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EmptyStatus.RoleBenefitError.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void animateExpansion(final View view, final boolean z, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        view.measure(View.MeasureSpec.makeMeasureSpec(((View) parent).getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        final int measuredHeight = view.getMeasuredHeight();
        final int measuredHeight2 = view.getMeasuredHeight();
        Animation animation = new Animation() { // from class: com.disney.hkdlcore.extensions.ViewKt$animateExpansion$animation$1
            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                if (z) {
                    view.getLayoutParams().height = interpolatedTime == 1.0f ? -2 : (int) (measuredHeight * interpolatedTime);
                    view.requestLayout();
                } else {
                    if (interpolatedTime == 1.0f) {
                        ViewKt.gone(view);
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int i = measuredHeight2;
                    layoutParams.height = i - ((int) (i * interpolatedTime));
                    view.requestLayout();
                }
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        if (z) {
            view.getLayoutParams().height = 1;
            visible(view);
        }
        animation.setDuration(j);
        view.startAnimation(animation);
    }

    public static /* synthetic */ void animateExpansion$default(View view, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 250;
        }
        animateExpansion(view, z, j);
    }

    public static final void applyDisneyStyle(final TabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        final Function2 function2 = new Function2() { // from class: com.disney.hkdlcore.extensions.e
            public final Object invoke(Object obj, Object obj2) {
                return ViewKt.applyDisneyStyle$lambda$0(tabLayout, (TabLayout.f) obj, ((Boolean) obj2).booleanValue());
            }
        };
        tabLayout.h(new TabLayout.d() { // from class: com.disney.hkdlcore.extensions.ViewKt.applyDisneyStyle.1
            public void onTabReselected(TabLayout.f tab) {
            }

            public void onTabSelected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                function2.invoke(tab, Boolean.TRUE);
            }

            public void onTabUnselected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                function2.invoke(tab, Boolean.FALSE);
            }
        });
        IntIterator it = RangesKt.until(0, tabLayout.getTabCount()).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            TabLayout.f fVarB = tabLayout.B(iNextInt);
            if (fVarB != null) {
                function2.invoke(fVarB, Boolean.valueOf(iNextInt == tabLayout.getSelectedTabPosition()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyDisneyStyle$lambda$0(TabLayout tabLayout, TabLayout.f fVar, boolean z) {
        Intrinsics.checkNotNullParameter(fVar, "tab");
        setFont(fVar, tabLayout.getResources().getDimension(j70.d.font_size_16), h.h(tabLayout.getContext(), z ? j70.f.inspiretwdc_heavy : j70.f.inspiretwdc_roman), z ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static final String applyValue(AutomationID automationID, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(automationID, "<this>");
        String value = automationID.getValue();
        if (map == null) {
            return value;
        }
        String strReplace$default = value;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, String.valueOf(entry.getKey()), String.valueOf(entry.getValue()), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public static /* synthetic */ String applyValue$default(AutomationID automationID, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        return applyValue(automationID, map);
    }

    public static final void focusAndShowKeyboard(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.requestFocus();
        if (view.hasWindowFocus()) {
            focusAndShowKeyboard$showTheKeyboardNow(view);
        } else {
            view.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.disney.hkdlcore.extensions.ViewKt.focusAndShowKeyboard.1
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public void onWindowFocusChanged(boolean hasFocus) {
                    if (hasFocus) {
                        ViewKt.focusAndShowKeyboard$showTheKeyboardNow(view);
                        view.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusAndShowKeyboard$showTheKeyboardNow(final View view) {
        if (view.isFocused()) {
            view.post(new Runnable() { // from class: com.disney.hkdlcore.extensions.f
                @Override // java.lang.Runnable
                public final void run() {
                    ViewKt.focusAndShowKeyboard$showTheKeyboardNow$lambda$0(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusAndShowKeyboard$showTheKeyboardNow$lambda$0(View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(view, 1);
    }

    public static final Drawable getDrawableOrNull(Context context, int i) {
        Object obj;
        if (context == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(androidx.core.content.a.getDrawable(context, i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Drawable) (Result.isFailure-impl(obj) ? null : obj);
    }

    public static final void gone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void hideKeyboard(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final void invisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean isLocalizeNotFound(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return Intrinsics.areEqual(localize(context, str), str);
    }

    public static final String localize(Context context, String str) {
        HKDLCoreComponent hKDLCoreComponent;
        HKDLCoreConfig hKDLCoreConfigConfig;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object applicationContext = context.getApplicationContext();
        HKDLCoreComponentProvider hKDLCoreComponentProvider = applicationContext instanceof HKDLCoreComponentProvider ? (HKDLCoreComponentProvider) applicationContext : null;
        Map<String, String> localizations = (hKDLCoreComponentProvider == null || (hKDLCoreComponent = hKDLCoreComponentProvider.getHKDLCoreComponent()) == null || (hKDLCoreConfigConfig = hKDLCoreComponent.config()) == null) ? null : hKDLCoreConfigConfig.getLocalizations();
        String str2 = localizations != null ? localizations.get(str) : null;
        return (str2 == null || str2.length() <= 0) ? str : str2;
    }

    public static final void replaceItemDecorations(RecyclerView recyclerView, RecyclerView.p... pVarArr) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(pVarArr, "decorations");
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            recyclerView.y1(0);
        }
        for (RecyclerView.p pVar : pVarArr) {
            recyclerView.s(pVar);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void set(EmptyViewBinding emptyViewBinding, EmptyStatus emptyStatus) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(emptyViewBinding, "<this>");
        Intrinsics.checkNotNullParameter(emptyStatus, "status");
        Context context = emptyViewBinding.getRoot().getContext();
        emptyViewBinding.imgEmpty.setImageDrawable(androidx.core.content.a.getDrawable(context, emptyStatus.getDrawableID()));
        HyperionButton hyperionButton = emptyViewBinding.btnAction;
        Intrinsics.checkNotNull(context);
        String action = emptyStatus.getAction();
        String str2 = C4Constants.LogDomain.DEFAULT;
        if (action == null) {
            action = C4Constants.LogDomain.DEFAULT;
        }
        hyperionButton.setText(localize(context, action));
        Intrinsics.checkNotNull(hyperionButton);
        visibleGone(hyperionButton, emptyStatus.getAction() != null);
        HyperionButton hyperionButton2 = emptyViewBinding.btn2Action;
        String action2 = emptyStatus.getAction2();
        if (action2 != null) {
            str2 = action2;
        }
        hyperionButton2.setText(localize(context, str2));
        Intrinsics.checkNotNull(hyperionButton2);
        String action3 = emptyStatus.getAction2();
        visibleGone(hyperionButton2, !(action3 == null || StringsKt.isBlank(action3)));
        boolean zIsLocalizeNotFound = isLocalizeNotFound(context, emptyStatus.getTitle());
        boolean zIsLocalizeNotFound2 = isLocalizeNotFound(context, emptyStatus.getContent());
        emptyViewBinding.tvEmptyTitle.setText((zIsLocalizeNotFound || zIsLocalizeNotFound2) ? localize(context, "general_error.title.backend.text") : localize(context, emptyStatus.getTitle()));
        emptyViewBinding.tvEmptyContent.setText((zIsLocalizeNotFound || zIsLocalizeNotFound2) ? localize(context, "general_error.paragraph.backend.text") : localize(context, emptyStatus.getContent()));
        switch (WhenMappings.$EnumSwitchMapping$0[emptyStatus.ordinal()]) {
            case 1:
                str = "emptyBasket";
                break;
            case 2:
                str = "emptyPurchase";
                break;
            case 3:
                str = "emptyOrderHistoryList";
                break;
            case 4:
                str = "emptyProductList";
                break;
            case 5:
                str = "storeClose";
                break;
            case 6:
                str = "pageLoadError";
                break;
            case 7:
                str = "emptyVoucher";
                break;
            case 8:
                str = "emptyFoodOrderDetail";
                break;
            case 9:
                str = "roleBenefitError";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{errorType}", str));
        ImageView imageView = emptyViewBinding.imgEmpty;
        Intrinsics.checkNotNullExpressionValue(imageView, "imgEmpty");
        setContentDesc(imageView, AutomationID.GENERAL_CON_ERROR_TYPE_IMG_ICON, mapMapOf);
        TextView textView = emptyViewBinding.tvEmptyTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "tvEmptyTitle");
        setContentDesc(textView, AutomationID.GENERAL_CON_ERROR_TYPE_LBL_SUBTITLE, mapMapOf);
        TextView textView2 = emptyViewBinding.tvEmptyContent;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvEmptyContent");
        setContentDesc(textView2, AutomationID.GENERAL_CON_ERROR_TYPE_LBL_DESCR, mapMapOf);
        HyperionButton hyperionButton3 = emptyViewBinding.btnAction;
        Intrinsics.checkNotNullExpressionValue(hyperionButton3, "btnAction");
        setContentDesc(hyperionButton3, AutomationID.GENERAL_CON_ERROR_TYPE_BTN, mapMapOf);
    }

    public static final void setAutoBold(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null).length() == 0) {
            textView.setTypeface(textView.getTypeface(), 0);
        } else {
            textView.setTypeface(textView.getTypeface(), 1);
        }
    }

    public static final void setContentDesc(View view, AutomationID automationID, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(automationID, "const");
        view.setContentDescription(applyValue(automationID, map));
    }

    public static /* synthetic */ void setContentDesc$default(View view, AutomationID automationID, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        setContentDesc(view, automationID, map);
    }

    public static final void setFont(TabLayout.f fVar, float f, Typeface typeface, int i) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        ViewGroup viewGroup = fVar.i;
        if (viewGroup == null) {
            viewGroup = null;
        }
        if (viewGroup != null) {
            IntIterator it = RangesKt.until(0, viewGroup.getChildCount()).iterator();
            while (it.hasNext()) {
                View childAt = viewGroup.getChildAt(it.nextInt());
                TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
                if (textView != null) {
                    textView.setTextSize(f);
                    textView.setTypeface(typeface, i);
                    textView.setAllCaps(false);
                }
            }
        }
    }

    public static final void setMargins(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    public static final Modifier setSemanticsDescription(Modifier modifier, final String str) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return u.f(modifier, false, new Function1() { // from class: com.disney.hkdlcore.extensions.d
            public final Object invoke(Object obj) {
                return ViewKt.setSemanticsDescription$lambda$0(str, (f0) obj);
            }
        }, 1, (Object) null);
    }

    public static /* synthetic */ Modifier setSemanticsDescription$default(Modifier modifier, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return setSemanticsDescription(modifier, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSemanticsDescription$lambda$0(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str == null) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    public static final void visible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void visibleGone(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            visible(view);
        } else {
            gone(view);
        }
    }

    public static final String localize(Fragment fragment, String str) {
        String strLocalize;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Context context = fragment.getContext();
        return (context == null || (strLocalize = localize(context, str)) == null) ? str : strLocalize;
    }
}
