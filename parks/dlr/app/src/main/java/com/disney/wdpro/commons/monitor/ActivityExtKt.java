package com.disney.wdpro.commons.monitor;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.dinecheckin.dine.view.BackKeyListener;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0010\u001a\u00020\u0006\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\f*\u00020\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Landroidx/fragment/app/r;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "headerViewModelFactory", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "", "linkHeaderViewModel", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/fnb/commons/k;Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "", "isBackPressHandled", "(Landroidx/fragment/app/r;)Z", "Landroidx/fragment/app/Fragment;", "T", "Lkotlin/Function1;", "block", "runIfCurrentFragmentIs", "(Landroidx/fragment/app/r;Lkotlin/jvm/functions/Function1;)V", "overridePendingTransitionEnterNextAnimation", "(Landroidx/fragment/app/r;)V", "overridePendingTransitionExitNextAnimation", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,88:1\n19#2,3:89\n22#2:93\n29#2:94\n29#2:95\n29#2:96\n29#2:97\n29#2:98\n29#2:99\n19#3:92\n*S KotlinDebug\n*F\n+ 1 ActivityExt.kt\ncom/disney/wdpro/dinecheckin/ext/ActivityExtKt\n*L\n19#1:89,3\n19#1:93\n20#1:94\n21#1:95\n22#1:96\n29#1:97\n36#1:98\n43#1:99\n19#1:92\n*E\n"})
public final class ActivityExtKt {
    public static final boolean isBackPressHandled(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        List<BackKeyListener> listE0 = rVar.getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (BackKeyListener backKeyListener : listE0) {
            if ((backKeyListener instanceof BackKeyListener) && backKeyListener.isResumed()) {
                return backKeyListener.isBackPressHandled();
            }
        }
        return false;
    }

    public static final void linkHeaderViewModel(@NotNull r rVar, @NotNull k<HeaderViewModel> kVar, @NotNull final SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(kVar, "headerViewModelFactory");
        Intrinsics.checkNotNullParameter(snowballHeader, "snowballHeader");
        HeaderViewModel headerViewModel = (HeaderViewModel) v1.f(rVar, kVar).a(HeaderViewModel.class);
        headerViewModel.getHeaderTitleLiveData().observe(rVar, new s0() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                snowballHeader.setHeaderTitle((String) t);
            }
        });
        headerViewModel.getHeaderTitleContentDescriptionLiveData().observe(rVar, new s0() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                snowballHeader.setTitleContentDescription((String) t);
            }
        });
        headerViewModel.getShowTitleLiveData().observe(rVar, new s0() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                if (Intrinsics.areEqual((Boolean) t, Boolean.TRUE)) {
                    snowballHeader.show();
                } else {
                    snowballHeader.hide();
                }
            }
        });
        headerViewModel.getRightViewTextLiveData().observe(rVar, new s0() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$$inlined$observe$4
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
        headerViewModel.getToggleHeaderVisibilityLiveData().observe(rVar, new s0() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$$inlined$observe$5
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                if (Intrinsics.areEqual((Boolean) t, Boolean.FALSE)) {
                    snowballHeader.hide();
                } else {
                    snowballHeader.show();
                }
            }
        });
        headerViewModel.getHeaderNavigationIcon().observe(rVar, new s0() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$$inlined$observe$6
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                final HeaderActions.HeaderNavigationAction headerNavigationAction = (HeaderActions.HeaderNavigationAction) t;
                snowballHeader.setNavigationIcon(headerNavigationAction != null ? headerNavigationAction.getNavigationIcon() : 0);
                snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.ext.ActivityExtKt$linkHeaderViewModel$6$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Function0<Unit> navigationIconListener;
                        HeaderActions.HeaderNavigationAction headerNavigationAction2 = headerNavigationAction;
                        if (headerNavigationAction2 == null || (navigationIconListener = headerNavigationAction2.getNavigationIconListener()) == null) {
                            return;
                        }
                        navigationIconListener.invoke();
                    }
                });
            }
        });
    }

    public static final void overridePendingTransitionEnterNextAnimation(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        rVar.overridePendingTransition(R.anim.slide_in_from_right, R.anim.slide_out_to_left);
    }

    public static final void overridePendingTransitionExitNextAnimation(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        rVar.overridePendingTransition(R.anim.slide_in_from_left, R.anim.slide_out_to_right);
    }

    public static final /* synthetic */ <T extends Fragment> void runIfCurrentFragmentIs(r rVar, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        for (Fragment fragment : rVar.getSupportFragmentManager().E0()) {
            if (fragment.isResumed()) {
                Intrinsics.reifiedOperationMarker(3, "T");
                function1.invoke(fragment);
            }
        }
    }
}
