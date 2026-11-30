package com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_important_details;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataScope;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/di/prearrival_important_details/OrionPreArrivalImportantDetailsDynamicDataModule;", "", "<init>", "()V", "provideDynamicPreArrivalImportantDetailsDocumentId", "", "channel", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "provideDynamicPreArrivalImportantDetailsDocumentIdSlug", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPreArrivalImportantDetailsDynamicDataModule {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAParkAppDestination.values().length];
            try {
                iArr[MAParkAppDestination.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAParkAppDestination.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @OrionDynamicDataScope
    @OrionPreArrivalImportantDetailsDocumentId
    @NotNull
    public final String provideDynamicPreArrivalImportantDetailsDocumentId(@NotNull OrionCouchbaseChannel channel, @NotNull MAParkAppConfiguration parkAppConfiguration) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        String completeName = channel.getCompleteName();
        MAParkAppDestination destinationCode = parkAppConfiguration.getDestinationCode();
        int i = destinationCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()];
        if (i == -1) {
            throw new IllegalStateException("Unknown destination code");
        }
        if (i == 1) {
            str = "prearrival";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "premier";
        }
        return completeName + "." + str + "-important-details";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @OrionDynamicDataScope
    @OrionPreArrivalImportantDetailsDocumentIdSlug
    @NotNull
    public final String provideDynamicPreArrivalImportantDetailsDocumentIdSlug(@NotNull MAParkAppConfiguration parkAppConfiguration) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        MAParkAppDestination destinationCode = parkAppConfiguration.getDestinationCode();
        int i = destinationCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()];
        if (i == -1) {
            throw new IllegalStateException("Unknown destination code");
        }
        if (i == 1) {
            str = "prearrival";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "premier";
        }
        return str + "-important-details";
    }
}
