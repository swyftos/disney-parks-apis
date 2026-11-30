package com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/DismissFragmentListener;", "", "onDismiss", "", "onBackPressed", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DismissFragmentListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String RESERVATION_PARAM = "RESERVATION_PARAM";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/DismissFragmentListener$Companion;", "", "<init>", "()V", "RESERVATION_PARAM", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String RESERVATION_PARAM = "RESERVATION_PARAM";

        private Companion() {
        }
    }

    void onBackPressed();

    void onDismiss();
}
