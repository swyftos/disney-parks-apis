package com.disney.wdpro.sag.data.datasource.database;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "", "getScanAndGoConfiguration", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "getFindMerchandiseConfiguration", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "getRemoteCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ScanAndGoRepository {
    @Nullable
    ScanAndGoInfo.FindMerchandiseConfig getFindMerchandiseConfiguration();

    @Nullable
    ScanAndGoCopy getRemoteCopy();

    @Nullable
    ScanAndGoInfo.Config getScanAndGoConfiguration();
}
