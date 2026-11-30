package com.disney.wdpro.recommender.services.genie_vas;

import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nH\u0016R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderMAHeaderProvider;", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "guestSwidProvider", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getGuestSwidProvider", "()Lkotlin/jvm/functions/Function0;", "getMAHeaderMap", "", "Companion", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderMAHeaderProvider implements MAHeaderProvider {

    @NotNull
    private static final String CONVERSATION_ID_HEADER = "x-conversation-id";

    @NotNull
    private static final String CORRELATION_ID_HEADER = "x-correlation-id";

    @NotNull
    private static final String USER_ID_HEADER = "x-user-id";

    @NotNull
    private final Function0<String> guestSwidProvider;

    public RecommenderMAHeaderProvider(@NotNull Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "guestSwidProvider");
        this.guestSwidProvider = function0;
    }

    @NotNull
    public final Function0<String> getGuestSwidProvider() {
        return this.guestSwidProvider;
    }

    @NotNull
    public Map<String, String> getMAHeaderMap() {
        String str = (String) this.guestSwidProvider.invoke();
        if (str == null) {
            str = "";
        }
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(CORRELATION_ID_HEADER, UUID.randomUUID().toString()), TuplesKt.to(CONVERSATION_ID_HEADER, UUID.randomUUID().toString()), TuplesKt.to(USER_ID_HEADER, str)});
    }
}
