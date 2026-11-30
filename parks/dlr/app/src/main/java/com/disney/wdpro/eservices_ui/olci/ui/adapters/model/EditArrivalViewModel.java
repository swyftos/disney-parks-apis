package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditArrivalViewModel;", "", "arrivalDate", "", "arrivalTime", "arrivalTimeLabel", "defaultArrivalTime", "defaultArrivalTimeLabel", "commonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;)V", "getArrivalDate", "()Ljava/lang/String;", "getArrivalTime", "setArrivalTime", "(Ljava/lang/String;)V", "getArrivalTimeLabel", "setArrivalTimeLabel", "getDefaultArrivalTime", "getDefaultArrivalTimeLabel", "continueButtonText", "getContinueButtonText", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class EditArrivalViewModel {
    public static final int $stable = 8;

    @Nullable
    private final String arrivalDate;

    @Nullable
    private String arrivalTime;

    @Nullable
    private String arrivalTimeLabel;

    @Nullable
    private final CommonContent commonContent;

    @Nullable
    private final String defaultArrivalTime;

    @Nullable
    private final String defaultArrivalTimeLabel;

    public EditArrivalViewModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable CommonContent commonContent) {
        this.arrivalDate = str;
        this.arrivalTime = str2;
        this.arrivalTimeLabel = str3;
        this.defaultArrivalTime = str4;
        this.defaultArrivalTimeLabel = str5;
        this.commonContent = commonContent;
    }

    @Nullable
    public String getArrivalDate() {
        return this.arrivalDate;
    }

    @Nullable
    public String getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    public String getArrivalTimeLabel() {
        return this.arrivalTimeLabel;
    }

    @Nullable
    public String getContinueButtonText() {
        CommonContent commonContent = this.commonContent;
        if (commonContent != null) {
            return commonContent.getContinueLabel();
        }
        return null;
    }

    @Nullable
    public String getDefaultArrivalTime() {
        return this.defaultArrivalTime;
    }

    @Nullable
    public String getDefaultArrivalTimeLabel() {
        return this.defaultArrivalTimeLabel;
    }

    public void setArrivalTime(@Nullable String str) {
        this.arrivalTime = str;
    }

    public void setArrivalTimeLabel(@Nullable String str) {
        this.arrivalTimeLabel = str;
    }
}
