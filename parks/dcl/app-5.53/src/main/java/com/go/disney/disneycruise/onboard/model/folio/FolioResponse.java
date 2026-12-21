package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/FolioResponse;", "Ljava/io/Serializable;", "config", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioConfig;", "content", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", AnalyticsConstants.FOLIO_PRESENCE, "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/FolioConfig;Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;Lcom/go/disney/disneycruise/onboard/model/folio/Folio;)V", "getConfig", "()Lcom/go/disney/disneycruise/onboard/model/folio/FolioConfig;", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "getFolio", "()Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioResponse implements Serializable {
    private final FolioConfig config;
    private final FolioContent content;
    private final Folio folio;

    public FolioResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FolioResponse copy$default(FolioResponse folioResponse, FolioConfig folioConfig, FolioContent folioContent, Folio folio, int i, Object obj) {
        if ((i & 1) != 0) {
            folioConfig = folioResponse.config;
        }
        if ((i & 2) != 0) {
            folioContent = folioResponse.content;
        }
        if ((i & 4) != 0) {
            folio = folioResponse.folio;
        }
        return folioResponse.copy(folioConfig, folioContent, folio);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FolioConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FolioContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Folio getFolio() {
        return this.folio;
    }

    public final FolioResponse copy(FolioConfig config, FolioContent content, Folio folio) {
        return new FolioResponse(config, content, folio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioResponse)) {
            return false;
        }
        FolioResponse folioResponse = (FolioResponse) other;
        return Intrinsics.areEqual(this.config, folioResponse.config) && Intrinsics.areEqual(this.content, folioResponse.content) && Intrinsics.areEqual(this.folio, folioResponse.folio);
    }

    public int hashCode() {
        FolioConfig folioConfig = this.config;
        int iHashCode = (folioConfig == null ? 0 : folioConfig.hashCode()) * 31;
        FolioContent folioContent = this.content;
        int iHashCode2 = (iHashCode + (folioContent == null ? 0 : folioContent.hashCode())) * 31;
        Folio folio = this.folio;
        return iHashCode2 + (folio != null ? folio.hashCode() : 0);
    }

    public String toString() {
        return "FolioResponse(config=" + this.config + ", content=" + this.content + ", folio=" + this.folio + ")";
    }

    public FolioResponse(FolioConfig folioConfig, FolioContent folioContent, Folio folio) {
        this.config = folioConfig;
        this.content = folioContent;
        this.folio = folio;
    }

    public /* synthetic */ FolioResponse(FolioConfig folioConfig, FolioContent folioContent, Folio folio, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : folioConfig, (i & 2) != 0 ? null : folioContent, (i & 4) != 0 ? null : folio);
    }

    public final FolioConfig getConfig() {
        return this.config;
    }

    public final FolioContent getContent() {
        return this.content;
    }

    public final Folio getFolio() {
        return this.folio;
    }
}
