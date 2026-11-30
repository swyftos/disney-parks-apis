package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0017\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\"\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!¨\u00062"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;", "Ljava/io/Serializable;", "title", "", ResortConfigurationModel.MB_DESC_KEY, "stepOne", "stepTwo", "", "helpMessage", "primaryButtonTitle", "secondaryButtonTitle", "bottomSheetTitle", "bottomSheetDescriptionStates", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/State;", "bottomSheetSuccess", "nfcPermission", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InLineModel;", "networkError", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/NetworkErrorModel;", "nfcError", "nfcUnlinkedBandError", "eligibleError", "serverError", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/ServerErrorModel;", "tapToScanAnimationUrl", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/Component;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InLineModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/NetworkErrorModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InLineModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InLineModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InLineModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/ServerErrorModel;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getStepOne", "getStepTwo", "()Ljava/util/Map;", "getHelpMessage", "getPrimaryButtonTitle", "getSecondaryButtonTitle", "getBottomSheetTitle", "getBottomSheetDescriptionStates", "getBottomSheetSuccess", "getNfcPermission", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InLineModel;", "getNetworkError", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/NetworkErrorModel;", "getNfcError", "getNfcUnlinkedBandError", "getEligibleError", "getServerError", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/ServerErrorModel;", "getTapToScanAnimationUrl", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class EncodeModel implements Serializable {

    @Nullable
    private final Map<String, State> bottomSheetDescriptionStates;

    @Nullable
    private final String bottomSheetSuccess;

    @Nullable
    private final String bottomSheetTitle;

    @Nullable
    private final String description;

    @Nullable
    private final InLineModel eligibleError;

    @Nullable
    private final String helpMessage;

    @Nullable
    private final NetworkErrorModel networkError;

    @Nullable
    private final InLineModel nfcError;

    @Nullable
    private final InLineModel nfcPermission;

    @Nullable
    private final InLineModel nfcUnlinkedBandError;

    @Nullable
    private final String primaryButtonTitle;

    @Nullable
    private final String secondaryButtonTitle;

    @Nullable
    private final ServerErrorModel serverError;

    @Nullable
    private final String stepOne;

    @Nullable
    private final Map<String, String> stepTwo;

    @Nullable
    private final Map<String, Component> tapToScanAnimationUrl;

    @Nullable
    private final String title;

    public EncodeModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    @Nullable
    public Map<String, State> getBottomSheetDescriptionStates() {
        return this.bottomSheetDescriptionStates;
    }

    @Nullable
    public String getBottomSheetSuccess() {
        return this.bottomSheetSuccess;
    }

    @Nullable
    public String getBottomSheetTitle() {
        return this.bottomSheetTitle;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public InLineModel getEligibleError() {
        return this.eligibleError;
    }

    @Nullable
    public String getHelpMessage() {
        return this.helpMessage;
    }

    @Nullable
    public NetworkErrorModel getNetworkError() {
        return this.networkError;
    }

    @Nullable
    public InLineModel getNfcError() {
        return this.nfcError;
    }

    @Nullable
    public InLineModel getNfcPermission() {
        return this.nfcPermission;
    }

    @Nullable
    public InLineModel getNfcUnlinkedBandError() {
        return this.nfcUnlinkedBandError;
    }

    @Nullable
    public String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    @Nullable
    public String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    @Nullable
    public ServerErrorModel getServerError() {
        return this.serverError;
    }

    @Nullable
    public String getStepOne() {
        return this.stepOne;
    }

    @Nullable
    public Map<String, String> getStepTwo() {
        return this.stepTwo;
    }

    @Nullable
    public Map<String, Component> getTapToScanAnimationUrl() {
        return this.tapToScanAnimationUrl;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EncodeModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Map<String, ? extends State> map2, @Nullable String str8, @Nullable InLineModel inLineModel, @Nullable NetworkErrorModel networkErrorModel, @Nullable InLineModel inLineModel2, @Nullable InLineModel inLineModel3, @Nullable InLineModel inLineModel4, @Nullable ServerErrorModel serverErrorModel, @Nullable Map<String, ? extends Component> map3) {
        this.title = str;
        this.description = str2;
        this.stepOne = str3;
        this.stepTwo = map;
        this.helpMessage = str4;
        this.primaryButtonTitle = str5;
        this.secondaryButtonTitle = str6;
        this.bottomSheetTitle = str7;
        this.bottomSheetDescriptionStates = map2;
        this.bottomSheetSuccess = str8;
        this.nfcPermission = inLineModel;
        this.networkError = networkErrorModel;
        this.nfcError = inLineModel2;
        this.nfcUnlinkedBandError = inLineModel3;
        this.eligibleError = inLineModel4;
        this.serverError = serverErrorModel;
        this.tapToScanAnimationUrl = map3;
    }

    public /* synthetic */ EncodeModel(String str, String str2, String str3, Map map, String str4, String str5, String str6, String str7, Map map2, String str8, InLineModel inLineModel, NetworkErrorModel networkErrorModel, InLineModel inLineModel2, InLineModel inLineModel3, InLineModel inLineModel4, ServerErrorModel serverErrorModel, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : str7, (i & 256) != 0 ? null : map2, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : inLineModel, (i & 2048) != 0 ? null : networkErrorModel, (i & 4096) != 0 ? null : inLineModel2, (i & 8192) != 0 ? null : inLineModel3, (i & 16384) != 0 ? null : inLineModel4, (i & 32768) != 0 ? null : serverErrorModel, (i & 65536) != 0 ? null : map3);
    }
}
