package com.disney.wdpro.recommender.services.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/MetaTierConstantsGenieCards;", "", "<init>", "()V", "RESORT", "", "getRESORT", "()I", "PARK_PASS", "getPARK_PASS", "DEFAULT", "getDEFAULT", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MetaTierConstantsGenieCards {
    public static final int $stable = 0;
    private static final int DEFAULT = 0;

    @NotNull
    public static final MetaTierConstantsGenieCards INSTANCE = new MetaTierConstantsGenieCards();
    private static final int RESORT = -1;
    private static final int PARK_PASS = -2;

    private MetaTierConstantsGenieCards() {
    }

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getPARK_PASS() {
        return PARK_PASS;
    }

    public final int getRESORT() {
        return RESORT;
    }
}
