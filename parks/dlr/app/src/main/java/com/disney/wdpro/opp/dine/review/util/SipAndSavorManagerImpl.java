package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.model.SipAndSavorRecyclerModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/util/SipAndSavorManagerImpl;", "Lcom/disney/wdpro/opp/dine/review/util/SipAndSavorManager;", "mobileOrderCopyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "sipAndSavorConfigRepository", "Lcom/disney/wdpro/opp/dine/common/data/config/SipAndSavorConfigRepository;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/common/data/config/SipAndSavorConfigRepository;Lcom/disney/wdpro/opp/dine/common/OppSession;)V", "getSipAndSavorRecyclerModel", "Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;", "displaySipAndSavorSection", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isSipAndSavorPassFacility", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SipAndSavorManagerImpl implements SipAndSavorManager {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final SipAndSavorConfigRepository sipAndSavorConfigRepository;

    @Inject
    public SipAndSavorManagerImpl(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull SipAndSavorConfigRepository sipAndSavorConfigRepository, @NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        Intrinsics.checkNotNullParameter(sipAndSavorConfigRepository, "sipAndSavorConfigRepository");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.sipAndSavorConfigRepository = sipAndSavorConfigRepository;
        this.oppSession = oppSession;
    }

    private final boolean displaySipAndSavorSection() {
        return isSipAndSavorPassFacility();
    }

    private final boolean isSipAndSavorPassFacility() {
        SipAndSavorConfiguration sipAndSavorConfiguration = this.sipAndSavorConfigRepository.getSipAndSavorConfiguration();
        if (sipAndSavorConfiguration == null) {
            return false;
        }
        List facilities = sipAndSavorConfiguration.getFacilities();
        List list = facilities;
        return (list == null || list.isEmpty() || facilities == null || !facilities.contains(this.oppSession.getFacility().getId())) ? false : true;
    }

    @Override // com.disney.wdpro.opp.dine.review.util.SipAndSavorManager
    @Nullable
    public SipAndSavorRecyclerModel getSipAndSavorRecyclerModel() {
        if (displaySipAndSavorSection()) {
            return new SipAndSavorRecyclerModel(this.mobileOrderCopyProvider.getSipAndSavorSectionHeader(), this.mobileOrderCopyProvider.getSipAndSavorSectionBody(), this.mobileOrderCopyProvider.getSipAndSavorSectionLinkText(), this.mobileOrderCopyProvider.getSipAndSavorSectionCtaText());
        }
        return null;
    }
}
