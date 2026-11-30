package com.disney.wdpro.sag.data.configuration;

import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoInfo;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "repository", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "<init>", "(Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;Lcom/disney/wdpro/commons/settings/f;)V", "", "getStartUrl", "()Ljava/lang/String;", "Lcom/disney/wdpro/commons/settings/f;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "info", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "Environment", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FindMerchandiseConfiguration {
    public static final int $stable = 8;

    @Nullable
    private ScanAndGoInfo.FindMerchandiseConfig info;

    @NotNull
    private final f secretConfig;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration$Environment;", "", "<init>", "(Ljava/lang/String;I)V", "production", "stage", "latest", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private enum Environment {
        production,
        stage,
        latest;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Environment> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public FindMerchandiseConfiguration(@NotNull ScanAndGoRepository scanAndGoRepository, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "repository");
        Intrinsics.checkNotNullParameter(fVar, "secretConfig");
        this.secretConfig = fVar;
        this.info = scanAndGoRepository.getFindMerchandiseConfiguration();
    }

    @Nullable
    public final String getStartUrl() {
        ScanAndGoInfo.FindMerchandiseConfig findMerchandiseConfig = this.info;
        ScanAndGoInfo.FindMerchandiseConfig.UrlValue startUrl = findMerchandiseConfig != null ? findMerchandiseConfig.getStartUrl() : null;
        String selectedEnvironment = this.secretConfig.getSelectedEnvironment();
        int iHashCode = selectedEnvironment.hashCode();
        if (iHashCode != -1109880953) {
            if (iHashCode != 109757182) {
                if (iHashCode == 1753018553 && selectedEnvironment.equals("production")) {
                    if (startUrl != null) {
                        return startUrl.getProd();
                    }
                    return null;
                }
            } else if (selectedEnvironment.equals("stage")) {
                if (startUrl != null) {
                    return startUrl.getStage();
                }
                return null;
            }
        } else if (selectedEnvironment.equals("latest")) {
            if (startUrl != null) {
                return startUrl.getLatest();
            }
            return null;
        }
        if (startUrl != null) {
            return startUrl.getStage();
        }
        return null;
    }
}
