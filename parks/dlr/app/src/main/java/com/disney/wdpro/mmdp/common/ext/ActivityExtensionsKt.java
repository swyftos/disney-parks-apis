package com.disney.wdpro.mmdp.common.ext;

import android.content.ComponentCallbacks2;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.di.MmdpUiSubComponentProvider;
import com.disney.wdpro.mmdp.di.header.HeaderActivityModule;
import com.disney.wdpro.mmdp.di.header.HeaderActivitySubComponent;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a8\u0010\u001c\u001a\u00020\u0006*\u00020\u00042#\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\"²\u0006\f\u0010\u001e\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u001f8\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/fragment/app/r;", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderViewModel;", "headerViewModelFactory", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "", "linkHeaderViewModel", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Landroid/graphics/drawable/Drawable;", "backNavigationIconDrawable", "", "backNavigationIconColor", "", "backNavigationIconAccessibility", "addNavigationIconToSnowballHeader", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/support/widget/SnowballHeader;Landroid/graphics/drawable/Drawable;ILjava/lang/String;)V", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "buildHeaderActivitySubComponent", "(Landroidx/fragment/app/r;)Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "overridePendingTransitionEnterNextAnimation", "(Landroidx/fragment/app/r;)V", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "listener", "setNavigationOnClickListener", "(Lcom/disney/wdpro/support/widget/SnowballHeader;Lkotlin/jvm/functions/Function1;)V", "disneyBlueColor", "Lr70/a;", "backArrowDrawable", "closeDrawable", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityExtensions.kt\ncom/disney/wdpro/mmdp/common/ext/ActivityExtensionsKt\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,127:1\n19#2,3:128\n22#2:132\n29#2:133\n29#2:134\n29#2:135\n29#2:136\n29#2:137\n29#2:138\n29#2:139\n19#3:131\n*S KotlinDebug\n*F\n+ 1 ActivityExtensions.kt\ncom/disney/wdpro/mmdp/common/ext/ActivityExtensionsKt\n*L\n31#1:128,3\n31#1:132\n32#1:133\n33#1:134\n34#1:135\n35#1:136\n42#1:137\n72#1:138\n80#1:139\n31#1:131\n*E\n"})
public final class ActivityExtensionsKt {
    public static final void addNavigationIconToSnowballHeader(@NotNull final r rVar, @NotNull SnowballHeader snowballHeader, @NotNull Drawable drawable, int i, @Nullable String str) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(snowballHeader, "snowballHeader");
        Intrinsics.checkNotNullParameter(drawable, "backNavigationIconDrawable");
        snowballHeader.setNavigationIcon(drawable);
        snowballHeader.setNavigationIconColor(i);
        if (str != null) {
            snowballHeader.getToolbar().setNavigationContentDescription(str);
        }
        snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mmdp.common.ext.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rVar.onBackPressed();
            }
        });
    }

    public static /* synthetic */ void addNavigationIconToSnowballHeader$default(r rVar, SnowballHeader snowballHeader, Drawable drawable, int i, String str, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = null;
        }
        addNavigationIconToSnowballHeader(rVar, snowballHeader, drawable, i, str);
    }

    @NotNull
    public static final HeaderActivitySubComponent buildHeaderActivitySubComponent(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        ComponentCallbacks2 application = rVar.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.MmdpUiSubComponentProvider");
        return ((MmdpUiSubComponentProvider) application).getMmdpUiSubComponent().plus(new HeaderActivityModule(rVar));
    }

    public static final void linkHeaderViewModel(@NotNull final r rVar, @NotNull ViewModelFactory<HeaderViewModel> viewModelFactory, @NotNull final SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(viewModelFactory, "headerViewModelFactory");
        Intrinsics.checkNotNullParameter(snowballHeader, "snowballHeader");
        snowballHeader.getHeaderViewTitle().setMeasureAllChildren(false);
        HeaderViewModel headerViewModel = (HeaderViewModel) v1.f(rVar, viewModelFactory).a(HeaderViewModel.class);
        headerViewModel.getHeaderTitleLiveData$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                snowballHeader.setHeaderTitle((String) t);
            }
        });
        headerViewModel.getHeaderTitleContentDescriptionLiveData$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                snowballHeader.setTitleContentDescription((String) t);
            }
        });
        headerViewModel.getFocusTitleForAccessibility$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                snowballHeader.focusTitleInAccessibilityMode();
            }
        });
        headerViewModel.getShowTitleLiveData$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                if (Intrinsics.areEqual((Boolean) t, Boolean.TRUE)) {
                    snowballHeader.show();
                } else {
                    snowballHeader.hide();
                }
            }
        });
        headerViewModel.getRightViewTextLiveData$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$5
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                View view = (View) t;
                if (view != null) {
                    snowballHeader.addRightView(view);
                    return;
                }
                RelativeLayout rightViewContainer = snowballHeader.getRightViewContainer();
                if (rightViewContainer != null) {
                    rightViewContainer.removeAllViews();
                }
            }
        });
        final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mmdp.common.ext.b
            public final Object invoke() {
                return Integer.valueOf(ActivityExtensionsKt.linkHeaderViewModel$lambda$5(rVar));
            }
        });
        final Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mmdp.common.ext.c
            public final Object invoke() {
                return ActivityExtensionsKt.linkHeaderViewModel$lambda$7(rVar);
            }
        });
        final Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mmdp.common.ext.d
            public final Object invoke() {
                return ActivityExtensionsKt.linkHeaderViewModel$lambda$9(rVar);
            }
        });
        headerViewModel.getShowBackNavigationIconLiveData$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$6
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                if (Intrinsics.areEqual((Boolean) t, Boolean.TRUE)) {
                    ActivityExtensionsKt.addNavigationIconToSnowballHeader(rVar, snowballHeader, ActivityExtensionsKt.linkHeaderViewModel$lambda$8(lazy2), ActivityExtensionsKt.linkHeaderViewModel$lambda$6(lazy), rVar.getString(R.string.mmdp_back_text));
                } else {
                    snowballHeader.setNavigationIcon((Drawable) null);
                }
            }
        });
        headerViewModel.getShowCloseNavigationIconLiveData$mmdp_lib_release().observe(rVar, new s0() { // from class: com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt$linkHeaderViewModel$$inlined$observe$7
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                if (Intrinsics.areEqual((Boolean) t, Boolean.TRUE)) {
                    ActivityExtensionsKt.addNavigationIconToSnowballHeader(rVar, snowballHeader, ActivityExtensionsKt.linkHeaderViewModel$lambda$10(lazy3), ActivityExtensionsKt.linkHeaderViewModel$lambda$6(lazy), rVar.getString(R.string.mmdp_close_text));
                } else {
                    snowballHeader.setNavigationIcon((Drawable) null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r70.a linkHeaderViewModel$lambda$10(Lazy<r70.a> lazy) {
        return (r70.a) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int linkHeaderViewModel$lambda$5(r rVar) {
        return androidx.core.content.a.getColor(rVar, R.color.primary_button_default_bkg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int linkHeaderViewModel$lambda$6(Lazy<Integer> lazy) {
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r70.a linkHeaderViewModel$lambda$7(r rVar) {
        return new r70.a(rVar, R.font.peptasia, R.string.mmdp_peptacia_icon_back_arraw, rVar.getResources().getInteger(R.integer.mmdp_back_navigation_icon_size), (Integer) null, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r70.a linkHeaderViewModel$lambda$8(Lazy<r70.a> lazy) {
        return (r70.a) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r70.a linkHeaderViewModel$lambda$9(r rVar) {
        return new r70.a(rVar, R.font.peptasia, R.string.icon_close, rVar.getResources().getInteger(R.integer.mmdp_back_navigation_icon_size), (Integer) null, 16, (DefaultConstructorMarker) null);
    }

    public static final void overridePendingTransitionEnterNextAnimation(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        rVar.overridePendingTransition(R.anim.slide_in_from_right, R.anim.slide_out_to_left);
    }

    public static final void setNavigationOnClickListener(@NotNull SnowballHeader snowballHeader, @Nullable final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<this>");
        snowballHeader.getToolbar().setNavigationOnClickListener(function1 != null ? new View.OnClickListener() { // from class: com.disney.wdpro.mmdp.common.ext.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(view);
            }
        } : null);
    }
}
