package com.disney.wdpro.dinecheckin.partymix;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.contact.QuestionnaireContactViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.review.NotificationViewModel;
import com.disney.wdpro.fnb.commons.k;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class QuestionnaireFragment_MembersInjector implements sk0.b<QuestionnaireFragment> {
    private final tk0.j<k<DineCheckInActivityViewModel>> activityViewModelFactoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<DineCheckInCopyProvider> copyProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<HeaderActions> headerActionsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<k<NotificationViewModel>> notificationViewModelFactoryProvider;
    private final tk0.j<k<QuestionnaireContactViewModel>> questionnaireContactViewModelFactoryProvider;
    private final tk0.j<k<QuestionnaireViewModel>> questionnaireViewModelFactoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private QuestionnaireFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<com.disney.wdpro.analytics.k> jVar9, tk0.j<DineCheckInCopyProvider> jVar10, tk0.j<k<DineCheckInActivityViewModel>> jVar11, tk0.j<HeaderActions> jVar12, tk0.j<k<QuestionnaireViewModel>> jVar13, tk0.j<k<QuestionnaireContactViewModel>> jVar14, tk0.j<k<NotificationViewModel>> jVar15) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.analyticsHelperProvider2 = jVar9;
        this.copyProvider = jVar10;
        this.activityViewModelFactoryProvider = jVar11;
        this.headerActionsProvider = jVar12;
        this.questionnaireViewModelFactoryProvider = jVar13;
        this.questionnaireContactViewModelFactoryProvider = jVar14;
        this.notificationViewModelFactoryProvider = jVar15;
    }

    public static sk0.b<QuestionnaireFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<com.disney.wdpro.analytics.k> jVar9, tk0.j<DineCheckInCopyProvider> jVar10, tk0.j<k<DineCheckInActivityViewModel>> jVar11, tk0.j<HeaderActions> jVar12, tk0.j<k<QuestionnaireViewModel>> jVar13, tk0.j<k<QuestionnaireContactViewModel>> jVar14, tk0.j<k<NotificationViewModel>> jVar15) {
        return new QuestionnaireFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectNotificationViewModelFactory(QuestionnaireFragment questionnaireFragment, k<NotificationViewModel> kVar) {
        questionnaireFragment.notificationViewModelFactory = kVar;
    }

    public static void injectQuestionnaireContactViewModelFactory(QuestionnaireFragment questionnaireFragment, k<QuestionnaireContactViewModel> kVar) {
        questionnaireFragment.questionnaireContactViewModelFactory = kVar;
    }

    public static void injectQuestionnaireViewModelFactory(QuestionnaireFragment questionnaireFragment, k<QuestionnaireViewModel> kVar) {
        questionnaireFragment.questionnaireViewModelFactory = kVar;
    }

    public void injectMembers(QuestionnaireFragment questionnaireFragment) {
        com.disney.wdpro.commons.g.d(questionnaireFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(questionnaireFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(questionnaireFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(questionnaireFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(questionnaireFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(questionnaireFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(questionnaireFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(questionnaireFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(questionnaireFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(questionnaireFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        BaseCheckInFragment_MembersInjector.injectActivityViewModelFactory(questionnaireFragment, (k) this.activityViewModelFactoryProvider.get());
        BaseCheckInFragment_MembersInjector.injectHeaderActions(questionnaireFragment, (HeaderActions) this.headerActionsProvider.get());
        injectQuestionnaireViewModelFactory(questionnaireFragment, (k) this.questionnaireViewModelFactoryProvider.get());
        injectQuestionnaireContactViewModelFactory(questionnaireFragment, (k) this.questionnaireContactViewModelFactoryProvider.get());
        injectNotificationViewModelFactory(questionnaireFragment, (k) this.notificationViewModelFactoryProvider.get());
    }
}
