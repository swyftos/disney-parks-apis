package com.disney.wdpro.recommender.cms.database.dto;

import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.CommonData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.NonAttractionData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.PositionData;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "", "<init>", "()V", "lastUpdate", "", "getLastUpdate", "()Ljava/lang/String;", "setLastUpdate", "(Ljava/lang/String;)V", RecommenderThemerConstants.NAME, "getName", "setName", CommonData.KEY, "Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/CommonData;", "getCommon", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/CommonData;", "setCommon", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/CommonData;)V", PositionData.KEY, "Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/PositionData;", "getPosition", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/PositionData;", "setPosition", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/PositionData;)V", NonAttractionData.KEY, "Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/NonAttractionData;", "getNonAttractionEvent", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/NonAttractionData;", "setNonAttractionEvent", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/NonAttractionData;)V", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class VirtualQueueDocument {

    @NotNull
    private String lastUpdate = "";

    @NotNull
    private String name = "";

    @NotNull
    private CommonData common = new CommonData();

    @NotNull
    private PositionData position = new PositionData();

    @NotNull
    private NonAttractionData nonAttractionEvent = new NonAttractionData();

    @NotNull
    public final CommonData getCommon() {
        return this.common;
    }

    @NotNull
    public final String getLastUpdate() {
        return this.lastUpdate;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final NonAttractionData getNonAttractionEvent() {
        return this.nonAttractionEvent;
    }

    @NotNull
    public final PositionData getPosition() {
        return this.position;
    }

    public final void setCommon(@NotNull CommonData commonData) {
        Intrinsics.checkNotNullParameter(commonData, "<set-?>");
        this.common = commonData;
    }

    public final void setLastUpdate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastUpdate = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNonAttractionEvent(@NotNull NonAttractionData nonAttractionData) {
        Intrinsics.checkNotNullParameter(nonAttractionData, "<set-?>");
        this.nonAttractionEvent = nonAttractionData;
    }

    public final void setPosition(@NotNull PositionData positionData) {
        Intrinsics.checkNotNullParameter(positionData, "<set-?>");
        this.position = positionData;
    }
}
