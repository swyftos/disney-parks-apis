package com.disney.wdpro.popup;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.popup.handler.AbsHandler;
import com.disney.wdpro.popup.track.Track$BaseProperties;
import com.disney.wdpro.popup.track.Track$ClickProperties;
import com.disney.wdpro.popup.track.Track$CloseProperties;
import com.disney.wdpro.popup.track.Track$ViewProperties;
import com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt;
import com.disney.wdpro.popup.util.ViewUtil;
import com.disney.wdpro.popup.viewmodel.PopupViewModel;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class PopupHelper$showCard$1$1$composeView$1$1 implements Function2 {
    final /* synthetic */ Ref$ObjectRef $analyticsHelper;
    final /* synthetic */ AbsHandler $handler;
    final /* synthetic */ Ref$ObjectRef $observer;
    final /* synthetic */ State $popupData$delegate;
    final /* synthetic */ ComposeView $this_apply;
    final /* synthetic */ Activity $this_apply$1;
    final /* synthetic */ PopupViewModel $this_apply$2;

    PopupHelper$showCard$1$1$composeView$1$1(ComposeView composeView, Activity activity, Ref$ObjectRef ref$ObjectRef, AbsHandler absHandler, PopupViewModel popupViewModel, State state, Ref$ObjectRef ref$ObjectRef2) {
        this.$this_apply = composeView;
        this.$this_apply$1 = activity;
        this.$observer = ref$ObjectRef;
        this.$handler = absHandler;
        this.$this_apply$2 = popupViewModel;
        this.$popupData$delegate = state;
        this.$analyticsHelper = ref$ObjectRef2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(ComposeView composeView, Activity activity, Ref$ObjectRef ref$ObjectRef, AbsHandler absHandler, PopupViewModel popupViewModel, State state, Ref$ObjectRef ref$ObjectRef2, String str) {
        PopupHelper.showCard$lambda$6$lambda$5$removeComposeView(ref$ObjectRef, absHandler, activity, popupViewModel, composeView);
        Intent intent = new Intent(composeView.getContext(), (Class<?>) DeepLinkDispatcherActivity.class);
        intent.setData(Uri.parse(PopupHelper.showCard$lambda$6$lambda$0(state).getDeeplink()));
        activity.startActivity(intent);
        PopupHelper.showCard$lambda$6$lambda$5$trackEvent(ref$ObjectRef2, PopupHelper.showCard$lambda$6$lambda$0(state).getClickEvent(), Track$BaseProperties.build$default(Track$ClickProperties.INSTANCE, PopupHelper.showCard$lambda$6$lambda$0(state), 0, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(ComposeView composeView, Ref$ObjectRef ref$ObjectRef, AbsHandler absHandler, Activity activity, PopupViewModel popupViewModel, State state, Ref$ObjectRef ref$ObjectRef2) {
        PopupHelper.showCard$lambda$6$lambda$5$removeComposeView(ref$ObjectRef, absHandler, activity, popupViewModel, composeView);
        PopupHelper.showCard$lambda$6$lambda$5$trackEvent(ref$ObjectRef2, PopupHelper.showCard$lambda$6$lambda$0(state).getCloseEvent(), Track$BaseProperties.build$default(Track$CloseProperties.INSTANCE, PopupHelper.showCard$lambda$6$lambda$0(state), 0, 2, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1141150079, i, -1, "com.disney.wdpro.popup.PopupHelper.showCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PopupHelper.kt:76)");
        }
        final ComposeView composeView = this.$this_apply;
        final Activity activity = this.$this_apply$1;
        final Ref$ObjectRef ref$ObjectRef = this.$observer;
        final AbsHandler absHandler = this.$handler;
        final PopupViewModel popupViewModel = this.$this_apply$2;
        final State state = this.$popupData$delegate;
        final Ref$ObjectRef ref$ObjectRef2 = this.$analyticsHelper;
        Function1 function1 = new Function1() { // from class: com.disney.wdpro.popup.PopupHelper$showCard$1$1$composeView$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PopupHelper$showCard$1$1$composeView$1$1.invoke$lambda$0(composeView, activity, ref$ObjectRef, absHandler, popupViewModel, state, ref$ObjectRef2, (String) obj);
            }
        };
        final ComposeView composeView2 = this.$this_apply;
        final Ref$ObjectRef ref$ObjectRef3 = this.$observer;
        final AbsHandler absHandler2 = this.$handler;
        final Activity activity2 = this.$this_apply$1;
        final PopupViewModel popupViewModel2 = this.$this_apply$2;
        final State state2 = this.$popupData$delegate;
        final Ref$ObjectRef ref$ObjectRef4 = this.$analyticsHelper;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.popup.PopupHelper$showCard$1$1$composeView$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return PopupHelper$showCard$1$1$composeView$1$1.invoke$lambda$1(composeView2, ref$ObjectRef3, absHandler2, activity2, popupViewModel2, state2, ref$ObjectRef4);
            }
        };
        PopupHelper.showCard$lambda$6$lambda$5$trackEvent(this.$analyticsHelper, PopupHelper.showCard$lambda$6$lambda$0(this.$popupData$delegate).getViewEvent(), Track$BaseProperties.build$default(Track$ViewProperties.INSTANCE, PopupHelper.showCard$lambda$6$lambda$0(this.$popupData$delegate), 0, 2, null));
        BottomBannerOnlyImageKt.showBottomBannerOnlyImage(PopupHelper.showCard$lambda$6$lambda$0(this.$popupData$delegate), ViewUtil.INSTANCE.getPaddingBottom(PopupHelper.showCard$lambda$6$lambda$5$getContainerView(this.$this_apply$1)), function1, function0, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
