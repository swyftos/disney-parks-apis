package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;", "", "seatingAreaDescriptionModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "seatingAreaChartRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaChartRecyclerModel;", "seatingAreaCategoryRecyclerModel", "", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "seatingAreaDisclaimerModel", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaChartRecyclerModel;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;)V", "getSeatingAreaDescriptionModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "getSeatingAreaChartRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaChartRecyclerModel;", "getSeatingAreaCategoryRecyclerModel", "()Ljava/util/List;", "getSeatingAreaDisclaimerModel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaRecyclerModelWrapper {

    @Nullable
    private final List<SeatingAreaCategoryRecyclerModel> seatingAreaCategoryRecyclerModel;

    @Nullable
    private final SeatingAreaChartRecyclerModel seatingAreaChartRecyclerModel;

    @Nullable
    private final SimpleTextRecyclerModel seatingAreaDescriptionModel;

    @Nullable
    private final SimpleTextRecyclerModel seatingAreaDisclaimerModel;

    public SeatingAreaRecyclerModelWrapper(@Nullable SimpleTextRecyclerModel simpleTextRecyclerModel, @Nullable SeatingAreaChartRecyclerModel seatingAreaChartRecyclerModel, @Nullable List<SeatingAreaCategoryRecyclerModel> list, @Nullable SimpleTextRecyclerModel simpleTextRecyclerModel2) {
        this.seatingAreaDescriptionModel = simpleTextRecyclerModel;
        this.seatingAreaChartRecyclerModel = seatingAreaChartRecyclerModel;
        this.seatingAreaCategoryRecyclerModel = list;
        this.seatingAreaDisclaimerModel = simpleTextRecyclerModel2;
    }

    @Nullable
    public final List<SeatingAreaCategoryRecyclerModel> getSeatingAreaCategoryRecyclerModel() {
        return this.seatingAreaCategoryRecyclerModel;
    }

    @Nullable
    public final SeatingAreaChartRecyclerModel getSeatingAreaChartRecyclerModel() {
        return this.seatingAreaChartRecyclerModel;
    }

    @Nullable
    public final SimpleTextRecyclerModel getSeatingAreaDescriptionModel() {
        return this.seatingAreaDescriptionModel;
    }

    @Nullable
    public final SimpleTextRecyclerModel getSeatingAreaDisclaimerModel() {
        return this.seatingAreaDisclaimerModel;
    }

    public /* synthetic */ SeatingAreaRecyclerModelWrapper(SimpleTextRecyclerModel simpleTextRecyclerModel, SeatingAreaChartRecyclerModel seatingAreaChartRecyclerModel, List list, SimpleTextRecyclerModel simpleTextRecyclerModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : simpleTextRecyclerModel, (i & 2) != 0 ? null : seatingAreaChartRecyclerModel, list, (i & 8) != 0 ? null : simpleTextRecyclerModel2);
    }
}
