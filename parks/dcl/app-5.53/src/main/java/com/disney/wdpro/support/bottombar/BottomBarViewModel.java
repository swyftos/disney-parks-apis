package com.disney.wdpro.support.bottombar;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.ParkAppIdentifier;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: BottomBarViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0017\u0018\u0000 82\u00020\u0001:\u00018B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u001b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u001b0\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030!0\u001aH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0#H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u0014\u0010\b\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\b\u0010/R\u0014\u0010\n\u001a\u00020\t8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\n\u00100R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030!0\u001a8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\"\u00101R&\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u001b0\u001a8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0#8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b$\u00103R&\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u001b0\u001e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/google/common/collect/ImmutableList;", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "itms", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "badgeCounterViewModel", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Lcom/google/common/collect/ImmutableList;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "", "position", "", "navigate", "", "setSelectedTabPosition", "(IZ)V", "Landroid/os/Bundle;", "saveState", "()Landroid/os/Bundle;", "state", "restoreState", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "tabBarItemSelected", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "navigateToSelectedItem", "()Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "", "items", "Landroidx/lifecycle/LiveData;", "badgeInBottomBar", "()Landroidx/lifecycle/LiveData;", "", "subscriber", "Lkotlinx/coroutines/flow/Flow;", "getMessages", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "trackNotificationBadgeImpression", "()V", "Lcom/google/common/collect/ImmutableList;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Landroidx/lifecycle/MutableLiveData;", "selectedTabBarItem", "Landroidx/lifecycle/LiveData;", "navigateTo", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "updatingTabs", "Z", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBottomBarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomBarViewModel.kt\ncom/disney/wdpro/support/bottombar/BottomBarViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
public class BottomBarViewModel extends ViewModel {
    private static boolean hasTrackedNotificationBadgeImpression;
    private final AnalyticsHelper analyticsHelper;
    private final BadgeCounterViewModel badgeCounterViewModel;
    private final LiveData<Boolean> badgeInBottomBar;
    private final MutableLiveData<List<BottomTabBarItem>> items;
    private final ImmutableList<BottomTabBarItem> itms;
    private final SingleLiveEvent<Pair<Integer, BottomTabBarItem>> navigateTo;
    private final ParkAppConfiguration parkAppConfiguration;
    private final MutableLiveData<Pair<Integer, BottomTabBarItem>> selectedTabBarItem;
    private boolean updatingTabs;

    @Inject
    public BottomBarViewModel(ImmutableList<BottomTabBarItem> immutableList, AnalyticsHelper analyticsHelper, BadgeCounterViewModel badgeCounterViewModel, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(immutableList, "itms");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.itms = immutableList;
        this.analyticsHelper = analyticsHelper;
        this.badgeCounterViewModel = badgeCounterViewModel;
        this.parkAppConfiguration = parkAppConfiguration;
        MutableLiveData<List<BottomTabBarItem>> mutableLiveData = new MutableLiveData<>();
        this.items = mutableLiveData;
        this.selectedTabBarItem = new MutableLiveData<>();
        this.navigateTo = new SingleLiveEvent<>();
        mutableLiveData.setValue(immutableList);
        this.badgeInBottomBar = badgeCounterViewModel.getBadgeInBottomBar();
    }

    public void setSelectedTabPosition(int position, boolean navigate) {
        Pair pair;
        if (this.updatingTabs) {
            return;
        }
        List list = (List) this.items.getValue();
        Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0) {
            this.updatingTabs = true;
            if (((BottomTabBarItem) this.itms.get(position)).getIsSelectable() && ((pair = (Pair) this.selectedTabBarItem.getValue()) == null || position != ((Number) pair.getFirst()).intValue())) {
                this.selectedTabBarItem.setValue(new Pair(Integer.valueOf(position), this.itms.get(position)));
            } else {
                MutableLiveData<Pair<Integer, BottomTabBarItem>> mutableLiveData = this.selectedTabBarItem;
                mutableLiveData.setValue(mutableLiveData.getValue());
            }
            if (navigate) {
                this.navigateTo.setValue(new Pair<>(Integer.valueOf(position), this.itms.get(position)));
                String analyticsText = ((BottomTabBarItem) this.itms.get(position)).getAnalyticsText();
                String str = analyticsText.length() > 0 ? analyticsText : null;
                if (str != null) {
                    this.analyticsHelper.trackAction(str, MapsKt.mapOf(TuplesKt.to("link.category", "GlobalNav")));
                }
            }
            this.updatingTabs = false;
        }
    }

    public Bundle saveState() {
        Bundle bundle = new Bundle();
        Pair pair = (Pair) this.selectedTabBarItem.getValue();
        bundle.putInt("position", pair != null ? ((Number) pair.getFirst()).intValue() : 0);
        return bundle;
    }

    public void restoreState(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setSelectedTabPosition(state.getInt("position"), false);
    }

    public MutableLiveData<Pair<Integer, BottomTabBarItem>> tabBarItemSelected() {
        return this.selectedTabBarItem;
    }

    public SingleLiveEvent<Pair<Integer, BottomTabBarItem>> navigateToSelectedItem() {
        return this.navigateTo;
    }

    public MutableLiveData<List<BottomTabBarItem>> items() {
        return this.items;
    }

    public LiveData<Boolean> badgeInBottomBar() {
        return this.badgeInBottomBar;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.BottomBarViewModel$getMessages$1, reason: invalid class name */
    /* JADX INFO: compiled from: BottomBarViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomBarViewModel$getMessages$1", f = "BottomBarViewModel.kt", i = {}, l = {109, 109}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $subscriber;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$subscriber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = BottomBarViewModel.this.new AnonymousClass1(this.$subscriber, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                BadgeCounterViewModel badgeCounterViewModel = BottomBarViewModel.this.badgeCounterViewModel;
                String str = this.$subscriber;
                this.L$0 = flowCollector;
                this.label = 1;
                obj = badgeCounterViewModel.getMessages(str, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = null;
            this.label = 2;
        }
    }

    public Flow<Integer> getMessages(String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return FlowKt.flow(new AnonymousClass1(subscriber, null));
    }

    public void trackNotificationBadgeImpression() {
        if (hasTrackedNotificationBadgeImpression) {
            return;
        }
        ParkAppIdentifier appIdentifier = this.parkAppConfiguration.getAppIdentifier();
        Intrinsics.checkNotNullExpressionValue(appIdentifier, "parkAppConfiguration.appIdentifier");
        String strName = appIdentifier.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.analyticsHelper.trackAction(lowerCase + "_notifications_badge_impression", MapsKt.mapOf(TuplesKt.to("link.category", "GlobalNav")));
        hasTrackedNotificationBadgeImpression = true;
    }
}
