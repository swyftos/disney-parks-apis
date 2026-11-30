package com.disney.wdpro.opp.dine.mvvm.home.data.db.converters;

import com.disney.wdpro.fnb.commons.shared.a;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindowsType;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBToggleArrivalWindowTypeConverter;", "Lcom/disney/wdpro/fnb/commons/shared/a;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;", "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fromDBToggleArrivalWindowsType", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;)Ljava/lang/String;", "type", "toDBToggleArrivalWindowsType", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DBToggleArrivalWindowTypeConverter extends a {
    public static final int $stable = a.$stable;

    @NotNull
    public final String fromDBToggleArrivalWindowsType(@NotNull DBToggleArrivalWindowsType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.name();
    }

    @NotNull
    public final DBToggleArrivalWindowsType toDBToggleArrivalWindowsType(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return DBToggleArrivalWindowsType.valueOf(type);
    }
}
