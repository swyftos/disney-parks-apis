package com.disney.wdpro.ma.orion.payments.ui.one_click.factory;

import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OneClickScreenStateFactory;", MAAnalyticsSList.EMPTY, "createScreenState", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "Companion", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OneClickScreenStateFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String PHONE_FORMATTER_DEFAULT_COUNTRY_ISO = "US";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OneClickScreenStateFactory$Companion;", MAAnalyticsSList.EMPTY, "<init>", "()V", "PHONE_FORMATTER_DEFAULT_COUNTRY_ISO", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String PHONE_FORMATTER_DEFAULT_COUNTRY_ISO = "US";

        private Companion() {
        }
    }

    @NotNull
    OrionOneClickViewModel.ScreenState createScreenState();
}
