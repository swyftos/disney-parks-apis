package com.disney.wdpro.popup;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Observer;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.focus.manager.AppStateManager;
import com.disney.wdpro.popup.handler.AbsHandler;
import com.disney.wdpro.popup.handler.FragmentHandler;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import com.disney.wdpro.popup.util.ViewUtil;
import com.disney.wdpro.popup.viewmodel.PopupViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopupHelper {
    private PopupViewModel popupVM;

    public PopupHelper(PopupViewModel popupViewModel) {
        this.popupVM = popupViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecondTemplateBean showCard$lambda$6$lambda$0(State state) {
        return (SecondTemplateBean) state.getValue();
    }

    private static final void showCard$lambda$6$lambda$5$addComposeView(Activity activity, View view) {
        ViewUtil.INSTANCE.removeViewFromParent(view);
        showCard$lambda$6$lambda$5$getContainerView(activity).addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewGroup showCard$lambda$6$lambda$5$getContainerView(Activity activity) {
        return ViewUtil.INSTANCE.getContentView(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCard$lambda$6$lambda$5$lambda$4(final ComposeView composeView, State state, final Ref$ObjectRef ref$ObjectRef, final AbsHandler absHandler, final Activity activity, final PopupViewModel popupViewModel, boolean z) {
        if (!z) {
            composeView.setVisibility(8);
            return;
        }
        composeView.setVisibility(0);
        if (showCard$lambda$6$lambda$0(state).getCloseCountDown() > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.popup.PopupHelper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PopupHelper.showCard$lambda$6$lambda$5$removeComposeView(ref$ObjectRef, absHandler, activity, popupViewModel, composeView);
                }
            }, ((long) showCard$lambda$6$lambda$0(state).getCloseCountDown()) * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCard$lambda$6$lambda$5$removeComposeView(Ref$ObjectRef ref$ObjectRef, AbsHandler absHandler, Activity activity, PopupViewModel popupViewModel, View view) {
        Observer observer = (Observer) ref$ObjectRef.element;
        if (observer != null) {
            popupViewModel.getCardVisible().removeObserver(observer);
        }
        absHandler.unHandle(activity);
        ViewUtil.INSTANCE.removeViewFromParent(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCard$lambda$6$lambda$5$trackEvent(Ref$ObjectRef ref$ObjectRef, String str, Map map) {
        AnalyticsHelper analyticsHelper;
        if (TextUtils.isEmpty(str) || map == null || map.isEmpty() || (analyticsHelper = (AnalyticsHelper) ref$ObjectRef.element) == null) {
            return;
        }
        analyticsHelper.trackEvent(str, map);
    }

    public final void showCard() {
        final PopupViewModel popupViewModel = this.popupVM;
        if (popupViewModel != null) {
            final State popupData = popupViewModel.getPopupData();
            final ComponentActivity topActivity = AppStateManager.INSTANCE.getTopActivity();
            if (topActivity == null || !(topActivity instanceof ComponentActivity)) {
                return;
            }
            final FragmentHandler fragmentHandler = new FragmentHandler(this.popupVM);
            fragmentHandler.handle(topActivity);
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ComponentActivity componentActivity = topActivity;
            if (componentActivity.getApplication() instanceof CommonsComponentProvider) {
                ComponentCallbacks2 application = componentActivity.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
                CommonsComponent commonsComponent = ((CommonsComponentProvider) application).getCommonsComponent();
                ref$ObjectRef2.element = commonsComponent != null ? commonsComponent.getAnalyticsHelper() : null;
            }
            final ComposeView composeView = new ComposeView(topActivity, null, 0, 6, null);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1141150079, true, new PopupHelper$showCard$1$1$composeView$1$1(composeView, topActivity, ref$ObjectRef, fragmentHandler, popupViewModel, popupData, ref$ObjectRef2)));
            ref$ObjectRef.element = new Observer() { // from class: com.disney.wdpro.popup.PopupHelper$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PopupHelper.showCard$lambda$6$lambda$5$lambda$4(composeView, popupData, ref$ObjectRef, fragmentHandler, topActivity, popupViewModel, ((Boolean) obj).booleanValue());
                }
            };
            popupViewModel.getCardVisible().observe(componentActivity, (Observer) ref$ObjectRef.element);
            showCard$lambda$6$lambda$5$addComposeView(topActivity, composeView);
        }
    }
}
