package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasCMSDocumentIdSlug;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasDetailMainDocumentIdSlug;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasSharedPreferences;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.FdsConfigDocumentIdSlug;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DefaultDasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001d\u0010\u0019¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/das/ui/di/DasUiModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "provideSharedPreferences$ma_das_ui_release", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "provideSharedPreferences", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "provideDasDestination$ma_das_ui_release", "(Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "provideDasDestination", "Lcom/disney/wdpro/ma/das/ui/common/config/DefaultDasFlowConfiguration;", "dasFlowConfiguration", "Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "provideDasFlowConfiguration$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/config/DefaultDasFlowConfiguration;)Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "provideDasFlowConfiguration", "destination", "", "provideCMSDocumentIdSlug$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)Ljava/lang/String;", "provideCMSDocumentIdSlug", "provideDetailMainDocumentIdSlug$ma_das_ui_release", "provideDetailMainDocumentIdSlug", "provideConfigDocumentIdSlug$ma_das_ui_release", "provideConfigDocumentIdSlug", "Companion", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasUiModule {
    public static final int $stable = 0;

    @NotNull
    private static final String DAS_SHARED_PREFERENCES = "das_preferences";

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasDestination.values().length];
            try {
                iArr[DasDestination.HKDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasDestination.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DasDestination.DLR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DasDestination.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Singleton
    @DasCMSDocumentIdSlug
    @NotNull
    public final String provideCMSDocumentIdSlug$ma_das_ui_release(@NotNull DasDestination destination) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        int i = WhenMappings.$EnumSwitchMapping$0[destination.ordinal()];
        if (i == 1) {
            return "das-main";
        }
        if (i == 2 || i == 3 || i == 4) {
            return "fds-android";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @FdsConfigDocumentIdSlug
    @Singleton
    @NotNull
    public final String provideConfigDocumentIdSlug$ma_das_ui_release(@NotNull DasDestination destination) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        int i = WhenMappings.$EnumSwitchMapping$0[destination.ordinal()];
        if (i == 1) {
            return "das-config";
        }
        if (i == 2 || i == 3 || i == 4) {
            return "fds-config-android";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Singleton
    @NotNull
    public final DasDestination provideDasDestination$ma_das_ui_release(@NotNull n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        String strH = parkAppConfiguration.h();
        if (strH != null) {
            int iHashCode = strH.hashCode();
            if (iHashCode != 67786) {
                if (iHashCode != 85802) {
                    if (iHashCode == 2219211 && strH.equals("HKDL")) {
                        return DasDestination.HKDL;
                    }
                } else if (strH.equals("WDW")) {
                    return DasDestination.WDW;
                }
            } else if (strH.equals("DLR")) {
                return DasDestination.DLR;
            }
        }
        return DasDestination.UNKNOWN;
    }

    @Singleton
    @NotNull
    public final DasFlowConfiguration provideDasFlowConfiguration$ma_das_ui_release(@NotNull DefaultDasFlowConfiguration dasFlowConfiguration) {
        Intrinsics.checkNotNullParameter(dasFlowConfiguration, "dasFlowConfiguration");
        return dasFlowConfiguration;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @DasDetailMainDocumentIdSlug
    @Singleton
    @NotNull
    public final String provideDetailMainDocumentIdSlug$ma_das_ui_release(@NotNull DasDestination destination) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        int i = WhenMappings.$EnumSwitchMapping$0[destination.ordinal()];
        if (i == 1) {
            return "detail-main";
        }
        if (i == 2 || i == 3 || i == 4) {
            return "fds-android";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Singleton
    @DasSharedPreferences
    @NotNull
    public final SharedPreferences provideSharedPreferences$ma_das_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(DAS_SHARED_PREFERENCES, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
