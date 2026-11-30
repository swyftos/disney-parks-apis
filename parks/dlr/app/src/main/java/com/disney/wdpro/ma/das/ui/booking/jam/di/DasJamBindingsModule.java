package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContentRepository;
import com.disney.wdpro.ma.das.ui.booking.jam.DasJamSectionMapper;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.jam.MAJamSectionMapper;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\n\u001a\u00020\u000bH'J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u000e\u001a\u00020\u000fH!¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/di/DasJamBindingsModule;", "", "<init>", "()V", "bindJAMSectionMapper", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "", "mapper", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionMapper;", "bindsJAMContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "impl", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContentRepository;", "bindsJAMContentRepository$ma_das_ui_release", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class DasJamBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract MAJamSectionMapper<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit> bindJAMSectionMapper(@NotNull DasJamSectionMapper mapper);

    @NotNull
    public abstract MAScreenContentSuspendRepository<DasJamScreenContent> bindsJAMContentRepository$ma_das_ui_release(@NotNull DasJamScreenContentRepository impl);
}
