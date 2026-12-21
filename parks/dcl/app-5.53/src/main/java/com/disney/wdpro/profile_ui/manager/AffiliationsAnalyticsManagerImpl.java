package com.disney.wdpro.profile_ui.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AffiliationsAnalyticsManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl;", "Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "profileManagerAsyncApiCalls", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAffiliationsAnalyticsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AffiliationsAnalyticsManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1603#2,9:38\n1855#2:47\n1856#2:49\n1612#2:50\n1#3:48\n*S KotlinDebug\n*F\n+ 1 AffiliationsAnalyticsManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl\n*L\n33#1:38,9\n33#1:47\n33#1:49\n33#1:50\n33#1:48\n*E\n"})
public final class AffiliationsAnalyticsManagerImpl implements AffiliationsAnalyticsManager {
    private final AnalyticsHelper analyticsHelper;
    private final ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls;

    @Inject
    public AffiliationsAnalyticsManagerImpl(ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(profileManagerAsyncApiCalls, "profileManagerAsyncApiCalls");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.profileManagerAsyncApiCalls = profileManagerAsyncApiCalls;
        this.analyticsHelper = analyticsHelper;
    }
}
