package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/CustomLocalDataSourceModel;", "", "localDatasource", "Lcom/disney/wdpro/tangram/config/model/CustomLocalDataSource;", "<init>", "(Lcom/disney/wdpro/tangram/config/model/CustomLocalDataSource;)V", "getLocalDatasource", "()Lcom/disney/wdpro/tangram/config/model/CustomLocalDataSource;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomLocalDataSourceModel {
    private final CustomLocalDataSource localDatasource;

    public CustomLocalDataSourceModel(CustomLocalDataSource localDatasource) {
        Intrinsics.checkNotNullParameter(localDatasource, "localDatasource");
        this.localDatasource = localDatasource;
    }

    public static /* synthetic */ CustomLocalDataSourceModel copy$default(CustomLocalDataSourceModel customLocalDataSourceModel, CustomLocalDataSource customLocalDataSource, int i, Object obj) {
        if ((i & 1) != 0) {
            customLocalDataSource = customLocalDataSourceModel.localDatasource;
        }
        return customLocalDataSourceModel.copy(customLocalDataSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CustomLocalDataSource getLocalDatasource() {
        return this.localDatasource;
    }

    public final CustomLocalDataSourceModel copy(CustomLocalDataSource localDatasource) {
        Intrinsics.checkNotNullParameter(localDatasource, "localDatasource");
        return new CustomLocalDataSourceModel(localDatasource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomLocalDataSourceModel) && Intrinsics.areEqual(this.localDatasource, ((CustomLocalDataSourceModel) other).localDatasource);
    }

    public final CustomLocalDataSource getLocalDatasource() {
        return this.localDatasource;
    }

    public int hashCode() {
        return this.localDatasource.hashCode();
    }

    public String toString() {
        return "CustomLocalDataSourceModel(localDatasource=" + this.localDatasource + ")";
    }
}
