package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaChartRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "chartDescription", "chartImageUrl", "chartContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getChartDescription", "()Ljava/lang/String;", "getChartImageUrl", "getChartContentDescription", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaChartRecyclerModel implements g {

    @Nullable
    private final String chartContentDescription;

    @Nullable
    private final String chartDescription;

    @Nullable
    private final String chartImageUrl;

    public SeatingAreaChartRecyclerModel() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final String getChartContentDescription() {
        return this.chartContentDescription;
    }

    @Nullable
    public final String getChartDescription() {
        return this.chartDescription;
    }

    @Nullable
    public final String getChartImageUrl() {
        return this.chartImageUrl;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 1600;
    }

    public SeatingAreaChartRecyclerModel(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.chartDescription = str;
        this.chartImageUrl = str2;
        this.chartContentDescription = str3;
    }

    public /* synthetic */ SeatingAreaChartRecyclerModel(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
