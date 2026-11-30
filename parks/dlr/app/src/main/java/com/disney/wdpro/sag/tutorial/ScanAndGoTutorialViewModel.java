package com.disney.wdpro.sag.tutorial;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.tutorial.domain.TutorialUseCases;
import com.disney.wdpro.sag.tutorial.model.TutorialAccessibility;
import com.disney.wdpro.sag.tutorial.model.TutorialAnalytics;
import com.disney.wdpro.sag.tutorial.model.TutorialLaunchSource;
import com.disney.wdpro.sag.tutorial.model.TutorialStep;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00020/B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020(0+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/sag/tutorial/domain/TutorialUseCases;", "useCases", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/tutorial/domain/TutorialUseCases;)V", "", "position", "getLottieAsset", "(I)I", "Lcom/disney/wdpro/sag/tutorial/model/TutorialLaunchSource;", "launchSource", "", "getTutorialSteps", "(Lcom/disney/wdpro/sag/tutorial/model/TutorialLaunchSource;)V", "Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;", "model", "trackState", "(Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;)V", "trackActionNext", "", "action", "trackActionDismiss", "(Ljava/lang/String;Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;)V", "Landroidx/lifecycle/e0;", "owner", "onDestroy", "(Landroidx/lifecycle/e0;)V", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/tutorial/domain/TutorialUseCases;", "", "isFirstTimeLaunched", "Z", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents;", "tutorialEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getTutorialEventsLiveData", "()Landroidx/lifecycle/m0;", "tutorialEventsLiveData", "Companion", "TutorialEvents", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoTutorialViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoTutorialViewModel.kt\ncom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1573#2:126\n1604#2,4:127\n*S KotlinDebug\n*F\n+ 1 ScanAndGoTutorialViewModel.kt\ncom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel\n*L\n47#1:126\n47#1:127,4\n*E\n"})
public final class ScanAndGoTutorialViewModel extends r1 implements DefaultLifecycleObserver {
    private static final int INVALID_RAW_RESOURCE = -1;

    @NotNull
    private final ScanAndGoAnalyticsHelper analyticsHelper;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;
    private final boolean isFirstTimeLaunched;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<TutorialEvents> tutorialEventsMutableLiveData;

    @NotNull
    private final TutorialUseCases useCases;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents;", "", "<init>", "()V", "LoadStep", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents$LoadStep;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class TutorialEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents$LoadStep;", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents;", "models", "", "Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "<init>", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LoadStep extends TutorialEvents {
            public static final int $stable = 8;

            @NotNull
            private final List<TutorialStep> models;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadStep(@NotNull List<TutorialStep> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "models");
                this.models = list;
            }

            @NotNull
            public final List<TutorialStep> getModels() {
                return this.models;
            }
        }

        public /* synthetic */ TutorialEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TutorialEvents() {
        }
    }

    @Inject
    public ScanAndGoTutorialViewModel(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull TutorialUseCases tutorialUseCases) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(tutorialUseCases, "useCases");
        this.copyProvider = scanAndGoCopyProvider;
        this.analyticsHelper = scanAndGoAnalyticsHelper;
        this.useCases = tutorialUseCases;
        this.isFirstTimeLaunched = !tutorialUseCases.isTutorialAlreadySeen().invoke();
        this.tutorialEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final int getLottieAsset(int position) {
        if (position == 0) {
            return R.raw.mobilecheckouttutorial1;
        }
        if (position == 1) {
            return R.raw.mobilecheckouttutorial2;
        }
        if (position != 2) {
            return -1;
        }
        return R.raw.mobilecheckouttutorial3;
    }

    public static /* synthetic */ void getTutorialSteps$default(ScanAndGoTutorialViewModel scanAndGoTutorialViewModel, TutorialLaunchSource tutorialLaunchSource, int i, Object obj) {
        if ((i & 1) != 0) {
            tutorialLaunchSource = TutorialLaunchSource.BAG;
        }
        scanAndGoTutorialViewModel.getTutorialSteps(tutorialLaunchSource);
    }

    @NotNull
    public final m0<TutorialEvents> getTutorialEventsLiveData() {
        return this.tutorialEventsMutableLiveData;
    }

    public final void getTutorialSteps(@NotNull TutorialLaunchSource launchSource) {
        TutorialLaunchSource tutorialLaunchSource = launchSource;
        Intrinsics.checkNotNullParameter(tutorialLaunchSource, "launchSource");
        List<String> listTutorialMessages = this.copyProvider.tutorialMessages();
        List<String> listTutorialMessagesAccessibility = this.copyProvider.tutorialMessagesAccessibility();
        List<String> list = listTutorialMessages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            boolean z = i == listTutorialMessages.size() - 1;
            String tutorialCloseButtonText = (z && tutorialLaunchSource == TutorialLaunchSource.STORE_LIST) ? this.copyProvider.getTutorialCloseButtonText() : this.copyProvider.getTutorialPrimaryCta(i, listTutorialMessages.size());
            String tutorialCloseButtonText2 = (z && tutorialLaunchSource == TutorialLaunchSource.STORE_LIST) ? this.copyProvider.getTutorialCloseButtonText() : this.copyProvider.getTutorialPrimaryCtaAccessibility(i, listTutorialMessages.size());
            String strTutorialAnalyticsStep = this.copyProvider.tutorialAnalyticsStep(i2);
            int lottieAsset = getLottieAsset(i);
            String tutorialDismissButtonText = this.copyProvider.getTutorialDismissButtonText(i);
            String str2 = str;
            String tutorialStepMessage = this.copyProvider.getTutorialStepMessage(i);
            if (tutorialStepMessage != null) {
                str2 = tutorialStepMessage;
            }
            String strTutorialStepText = this.copyProvider.tutorialStepText(i);
            String str3 = str2;
            int size = listTutorialMessages.size();
            String strTutorialAnalyticsLinkType = this.copyProvider.tutorialAnalyticsLinkType(tutorialCloseButtonText);
            ScanAndGoCopyProvider scanAndGoCopyProvider = this.copyProvider;
            String strC = y.c(strTutorialAnalyticsStep);
            if (strC == null) {
                strC = "";
            }
            List<String> list2 = listTutorialMessages;
            arrayList.add(new TutorialStep(str3, lottieAsset, tutorialDismissButtonText, tutorialCloseButtonText, strTutorialStepText, size, i, new TutorialAnalytics(strTutorialAnalyticsStep, strTutorialAnalyticsLinkType, scanAndGoCopyProvider.tutorialAnalyticsPageDetailName(strC), this.copyProvider.tutorialAssetId(lottieAsset)), new TutorialAccessibility(this.copyProvider.tutorialDismissDescription(tutorialDismissButtonText), this.copyProvider.tutorialLottieAnimationDescription(i), this.copyProvider.tutorialStepDescription(i, list2.size()), listTutorialMessagesAccessibility.get(i), tutorialCloseButtonText2)));
            tutorialLaunchSource = launchSource;
            i = i2;
            listTutorialMessages = list2;
        }
        this.tutorialEventsMutableLiveData.setValue(new TutorialEvents.LoadStep(CollectionsKt.toList(arrayList)));
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public void onDestroy(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.useCases.getSetTutorialAsSeen().invoke();
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ /* synthetic */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void trackActionDismiss(@Nullable String action, @Nullable TutorialAnalytics model) {
        this.analyticsHelper.trackActionTutorialDismiss(action, model);
    }

    public final void trackActionNext(@Nullable TutorialAnalytics model) {
        this.analyticsHelper.trackActionTutorialNext(model);
    }

    public final void trackState(@Nullable TutorialAnalytics model) {
        this.analyticsHelper.trackStateTutorialStep(model, this.isFirstTimeLaunched);
    }
}
