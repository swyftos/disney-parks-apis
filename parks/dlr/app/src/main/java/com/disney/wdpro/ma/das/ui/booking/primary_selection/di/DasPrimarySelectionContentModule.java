package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/di/DasPrimarySelectionContentModule;", "", "<init>", "()V", "bindDasPrimarySelectionScreenContent", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContent;", "contentRepo", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepository;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class DasPrimarySelectionContentModule {
    public static final int $stable = 0;

    @NotNull
    public abstract MAScreenContentSuspendRepository<DasPrimarySelectionScreenContent> bindDasPrimarySelectionScreenContent(@NotNull DasPrimarySelectionScreenContentRepository contentRepo);
}
