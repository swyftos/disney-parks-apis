package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.model.Affiliations;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl;", "Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "profileManagerAsyncApiCalls", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;Lcom/disney/wdpro/analytics/k;)V", "", "swid", "", "trackAffiliations", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", AnalyticsConstants.AFFILIATIONS, "(Ljava/util/List;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/analytics/k;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAffiliationsAnalyticsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AffiliationsAnalyticsManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1617#2,9:38\n1869#2:47\n1870#2:49\n1626#2:50\n1#3:48\n*S KotlinDebug\n*F\n+ 1 AffiliationsAnalyticsManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl\n*L\n33#1:38,9\n33#1:47\n33#1:49\n33#1:50\n33#1:48\n*E\n"})
public final class AffiliationsAnalyticsManagerImpl implements AffiliationsAnalyticsManager {

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls;

    @Inject
    public AffiliationsAnalyticsManagerImpl(@NotNull ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(profileManagerAsyncApiCalls, "profileManagerAsyncApiCalls");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.profileManagerAsyncApiCalls = profileManagerAsyncApiCalls;
        this.analyticsHelper = kVar;
    }

    @Override // com.disney.wdpro.profile_ui.manager.AffiliationsAnalyticsManager
    public void trackAffiliations(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        try {
            trackAffiliations(this.profileManagerAsyncApiCalls.getAffiliations(swid, AnalyticsConstants.APP_DLR).get().getAffiliationsList());
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    @Override // com.disney.wdpro.profile_ui.manager.AffiliationsAnalyticsManager
    public void trackAffiliations(@Nullable List<Affiliations.Affiliation> affiliations) {
        String strJoinToString$default;
        if (affiliations != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = affiliations.iterator();
            while (it.hasNext()) {
                String affiliationType = ((Affiliations.Affiliation) it.next()).getAffiliationType();
                if (affiliationType != null) {
                    arrayList.add(affiliationType);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, Constants.PIPE_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (strJoinToString$default == null) {
                strJoinToString$default = AnalyticsConstants.MEMBERSHIPS_AND_PASSES_NONE_DATA;
            }
        } else {
            strJoinToString$default = AnalyticsConstants.MEMBERSHIPS_AND_PASSES_NONE_DATA;
        }
        this.analyticsHelper.e("Guest Affiliations", new Map.Entry[]{q1.m(AnalyticsConstants.AFFILIATIONS, strJoinToString$default)});
    }
}
