package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.games.paddleboat.GameControllerManager;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b^\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bï\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b!\u0010\"J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jñ\u0002\u0010`\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010dHÖ\u0003J\t\u0010e\u001a\u00020fHÖ\u0001J\t\u0010g\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010$R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010$R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010$R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010$R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010$¨\u0006h"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerBinding;", "Ljava/io/Serializable;", "emptyImage", "", "emptyText", "buttonText", "ticketsListTitle", "ticketsListCanSelect", "ticketsListCantSelect", "addMore", "pleaseSelectToastText", "confirmPopupTitle", "confirmPopupText", "confirmPopupOK", "confirmPopupCancel", "errorPopupTitle", "errorPopupText", "errorPopupRefresh", "errorPopupTryLater", "alreadBoundText", "invalidTicketText", "inBlacklistText", "usedTicketTodayText", "ticketsListAnnualPassID", "ticketsListTicketID", "ticketsListTicketIDEnd", "ticketsListAPNotActivated", "ticketsListAPLinkedToAnotherAccount", "ticketsListTicketLinkedToAnotherAccount", "ticketsListTicketCantLink", "bindingBindedPageTitle", "bindingBindedPagePromptText", "bindingIntroPageURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmptyImage", "()Ljava/lang/String;", "getEmptyText", "getButtonText", "getTicketsListTitle", "getTicketsListCanSelect", "getTicketsListCantSelect", "getAddMore", "getPleaseSelectToastText", "getConfirmPopupTitle", "getConfirmPopupText", "getConfirmPopupOK", "getConfirmPopupCancel", "getErrorPopupTitle", "getErrorPopupText", "getErrorPopupRefresh", "getErrorPopupTryLater", "getAlreadBoundText", "getInvalidTicketText", "getInBlacklistText", "getUsedTicketTodayText", "getTicketsListAnnualPassID", "getTicketsListTicketID", "getTicketsListTicketIDEnd", "getTicketsListAPNotActivated", "getTicketsListAPLinkedToAnotherAccount", "getTicketsListTicketLinkedToAnotherAccount", "getTicketsListTicketCantLink", "getBindingBindedPageTitle", "getBindingBindedPagePromptText", "getBindingIntroPageURL", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerBinding implements Serializable {

    @SerializedName("glimmerBindingAddMore")
    private final String addMore;

    @SerializedName("glimmerBindingAlreadBoundText")
    private final String alreadBoundText;

    @SerializedName("glimmerBindingBindedPagePromptText")
    private final String bindingBindedPagePromptText;

    @SerializedName("glimmerBindingBindedPageTitle")
    private final String bindingBindedPageTitle;

    @SerializedName("glimmerBindingIntroPageURL")
    private final String bindingIntroPageURL;

    @SerializedName("glimmerBindingButtonText")
    private final String buttonText;

    @SerializedName("glimmerBindingConfirmPopupCancel")
    private final String confirmPopupCancel;

    @SerializedName("glimmerBindingConfirmPopupOK")
    private final String confirmPopupOK;

    @SerializedName("glimmerBindingConfirmPopupText")
    private final String confirmPopupText;

    @SerializedName("glimmerBindingConfirmPopupTitle")
    private final String confirmPopupTitle;

    @SerializedName("glimmerBindingEmptyImage")
    private final String emptyImage;

    @SerializedName("glimmerBindingEmptyText")
    private final String emptyText;

    @SerializedName("glimmerBindingErrorPopupRefresh")
    private final String errorPopupRefresh;

    @SerializedName("glimmerBindingErrorPopupText")
    private final String errorPopupText;

    @SerializedName("glimmerBindingErrorPopupTitle")
    private final String errorPopupTitle;

    @SerializedName("glimmerBindingErrorPopupTryLater")
    private final String errorPopupTryLater;

    @SerializedName("glimmerBindingInBlacklistText")
    private final String inBlacklistText;

    @SerializedName("glimmerBindingInvalidTicketText")
    private final String invalidTicketText;

    @SerializedName("glimmerBindingPleaseSelectToastText")
    private final String pleaseSelectToastText;

    @SerializedName("glimmerBindingTicketsListAPLinkedToAnotherAccount")
    private final String ticketsListAPLinkedToAnotherAccount;

    @SerializedName("glimmerBindingTicketsListAPNotActivated")
    private final String ticketsListAPNotActivated;

    @SerializedName("glimmerBindingTicketsListAnnualPassID")
    private final String ticketsListAnnualPassID;

    @SerializedName("glimmerBindingTicketsListCanSelect")
    private final String ticketsListCanSelect;

    @SerializedName("glimmerBindingTicketsListCantSelect")
    private final String ticketsListCantSelect;

    @SerializedName("glimmerBindingTicketsListTicketCantLink")
    private final String ticketsListTicketCantLink;

    @SerializedName("glimmerBindingTicketsListTicketID")
    private final String ticketsListTicketID;

    @SerializedName("glimmerBindingTicketsListTicketIDEnd")
    private final String ticketsListTicketIDEnd;

    @SerializedName("glimmerBindingTicketsListTicketLinkedToAnotherAccount")
    private final String ticketsListTicketLinkedToAnotherAccount;

    @SerializedName("glimmerBindingTicketsListTitle")
    private final String ticketsListTitle;

    @SerializedName("glimmerBindingUsedTicketTodayText")
    private final String usedTicketTodayText;

    public GlimmerBinding() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741823, null);
    }

    public GlimmerBinding(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30) {
        this.emptyImage = str;
        this.emptyText = str2;
        this.buttonText = str3;
        this.ticketsListTitle = str4;
        this.ticketsListCanSelect = str5;
        this.ticketsListCantSelect = str6;
        this.addMore = str7;
        this.pleaseSelectToastText = str8;
        this.confirmPopupTitle = str9;
        this.confirmPopupText = str10;
        this.confirmPopupOK = str11;
        this.confirmPopupCancel = str12;
        this.errorPopupTitle = str13;
        this.errorPopupText = str14;
        this.errorPopupRefresh = str15;
        this.errorPopupTryLater = str16;
        this.alreadBoundText = str17;
        this.invalidTicketText = str18;
        this.inBlacklistText = str19;
        this.usedTicketTodayText = str20;
        this.ticketsListAnnualPassID = str21;
        this.ticketsListTicketID = str22;
        this.ticketsListTicketIDEnd = str23;
        this.ticketsListAPNotActivated = str24;
        this.ticketsListAPLinkedToAnotherAccount = str25;
        this.ticketsListTicketLinkedToAnotherAccount = str26;
        this.ticketsListTicketCantLink = str27;
        this.bindingBindedPageTitle = str28;
        this.bindingBindedPagePromptText = str29;
        this.bindingIntroPageURL = str30;
    }

    public /* synthetic */ GlimmerBinding(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? null : str17, (i & 131072) != 0 ? null : str18, (i & 262144) != 0 ? null : str19, (i & PKIFailureInfo.signerNotTrusted) != 0 ? null : str20, (i & 1048576) != 0 ? null : str21, (i & 2097152) != 0 ? null : str22, (i & 4194304) != 0 ? null : str23, (i & 8388608) != 0 ? null : str24, (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? null : str25, (i & GameControllerManager.DEVICEFLAG_LIGHT_RGB) != 0 ? null : str26, (i & 67108864) != 0 ? null : str27, (i & 134217728) != 0 ? null : str28, (i & 268435456) != 0 ? null : str29, (i & 536870912) != 0 ? null : str30);
    }

    public static /* synthetic */ GlimmerBinding copy$default(GlimmerBinding glimmerBinding, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, int i, Object obj) {
        String str31;
        String str32;
        String str33 = (i & 1) != 0 ? glimmerBinding.emptyImage : str;
        String str34 = (i & 2) != 0 ? glimmerBinding.emptyText : str2;
        String str35 = (i & 4) != 0 ? glimmerBinding.buttonText : str3;
        String str36 = (i & 8) != 0 ? glimmerBinding.ticketsListTitle : str4;
        String str37 = (i & 16) != 0 ? glimmerBinding.ticketsListCanSelect : str5;
        String str38 = (i & 32) != 0 ? glimmerBinding.ticketsListCantSelect : str6;
        String str39 = (i & 64) != 0 ? glimmerBinding.addMore : str7;
        String str40 = (i & 128) != 0 ? glimmerBinding.pleaseSelectToastText : str8;
        String str41 = (i & 256) != 0 ? glimmerBinding.confirmPopupTitle : str9;
        String str42 = (i & 512) != 0 ? glimmerBinding.confirmPopupText : str10;
        String str43 = (i & 1024) != 0 ? glimmerBinding.confirmPopupOK : str11;
        String str44 = (i & 2048) != 0 ? glimmerBinding.confirmPopupCancel : str12;
        String str45 = (i & 4096) != 0 ? glimmerBinding.errorPopupTitle : str13;
        String str46 = (i & 8192) != 0 ? glimmerBinding.errorPopupText : str14;
        String str47 = str33;
        String str48 = (i & 16384) != 0 ? glimmerBinding.errorPopupRefresh : str15;
        String str49 = (i & 32768) != 0 ? glimmerBinding.errorPopupTryLater : str16;
        String str50 = (i & 65536) != 0 ? glimmerBinding.alreadBoundText : str17;
        String str51 = (i & 131072) != 0 ? glimmerBinding.invalidTicketText : str18;
        String str52 = (i & 262144) != 0 ? glimmerBinding.inBlacklistText : str19;
        String str53 = (i & PKIFailureInfo.signerNotTrusted) != 0 ? glimmerBinding.usedTicketTodayText : str20;
        String str54 = (i & 1048576) != 0 ? glimmerBinding.ticketsListAnnualPassID : str21;
        String str55 = (i & 2097152) != 0 ? glimmerBinding.ticketsListTicketID : str22;
        String str56 = (i & 4194304) != 0 ? glimmerBinding.ticketsListTicketIDEnd : str23;
        String str57 = (i & 8388608) != 0 ? glimmerBinding.ticketsListAPNotActivated : str24;
        String str58 = (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? glimmerBinding.ticketsListAPLinkedToAnotherAccount : str25;
        String str59 = (i & GameControllerManager.DEVICEFLAG_LIGHT_RGB) != 0 ? glimmerBinding.ticketsListTicketLinkedToAnotherAccount : str26;
        String str60 = (i & 67108864) != 0 ? glimmerBinding.ticketsListTicketCantLink : str27;
        String str61 = (i & 134217728) != 0 ? glimmerBinding.bindingBindedPageTitle : str28;
        String str62 = (i & 268435456) != 0 ? glimmerBinding.bindingBindedPagePromptText : str29;
        if ((i & 536870912) != 0) {
            str32 = str62;
            str31 = glimmerBinding.bindingIntroPageURL;
        } else {
            str31 = str30;
            str32 = str62;
        }
        return glimmerBinding.copy(str47, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, str61, str32, str31);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmptyImage() {
        return this.emptyImage;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getConfirmPopupText() {
        return this.confirmPopupText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getConfirmPopupOK() {
        return this.confirmPopupOK;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getConfirmPopupCancel() {
        return this.confirmPopupCancel;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getErrorPopupTitle() {
        return this.errorPopupTitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getErrorPopupText() {
        return this.errorPopupText;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getErrorPopupRefresh() {
        return this.errorPopupRefresh;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getErrorPopupTryLater() {
        return this.errorPopupTryLater;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAlreadBoundText() {
        return this.alreadBoundText;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getInvalidTicketText() {
        return this.invalidTicketText;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getInBlacklistText() {
        return this.inBlacklistText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmptyText() {
        return this.emptyText;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getUsedTicketTodayText() {
        return this.usedTicketTodayText;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getTicketsListAnnualPassID() {
        return this.ticketsListAnnualPassID;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getTicketsListTicketID() {
        return this.ticketsListTicketID;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getTicketsListTicketIDEnd() {
        return this.ticketsListTicketIDEnd;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTicketsListAPNotActivated() {
        return this.ticketsListAPNotActivated;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTicketsListAPLinkedToAnotherAccount() {
        return this.ticketsListAPLinkedToAnotherAccount;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getTicketsListTicketLinkedToAnotherAccount() {
        return this.ticketsListTicketLinkedToAnotherAccount;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getTicketsListTicketCantLink() {
        return this.ticketsListTicketCantLink;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getBindingBindedPageTitle() {
        return this.bindingBindedPageTitle;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getBindingBindedPagePromptText() {
        return this.bindingBindedPagePromptText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getBindingIntroPageURL() {
        return this.bindingIntroPageURL;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTicketsListTitle() {
        return this.ticketsListTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTicketsListCanSelect() {
        return this.ticketsListCanSelect;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTicketsListCantSelect() {
        return this.ticketsListCantSelect;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAddMore() {
        return this.addMore;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPleaseSelectToastText() {
        return this.pleaseSelectToastText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConfirmPopupTitle() {
        return this.confirmPopupTitle;
    }

    public final GlimmerBinding copy(String emptyImage, String emptyText, String buttonText, String ticketsListTitle, String ticketsListCanSelect, String ticketsListCantSelect, String addMore, String pleaseSelectToastText, String confirmPopupTitle, String confirmPopupText, String confirmPopupOK, String confirmPopupCancel, String errorPopupTitle, String errorPopupText, String errorPopupRefresh, String errorPopupTryLater, String alreadBoundText, String invalidTicketText, String inBlacklistText, String usedTicketTodayText, String ticketsListAnnualPassID, String ticketsListTicketID, String ticketsListTicketIDEnd, String ticketsListAPNotActivated, String ticketsListAPLinkedToAnotherAccount, String ticketsListTicketLinkedToAnotherAccount, String ticketsListTicketCantLink, String bindingBindedPageTitle, String bindingBindedPagePromptText, String bindingIntroPageURL) {
        return new GlimmerBinding(emptyImage, emptyText, buttonText, ticketsListTitle, ticketsListCanSelect, ticketsListCantSelect, addMore, pleaseSelectToastText, confirmPopupTitle, confirmPopupText, confirmPopupOK, confirmPopupCancel, errorPopupTitle, errorPopupText, errorPopupRefresh, errorPopupTryLater, alreadBoundText, invalidTicketText, inBlacklistText, usedTicketTodayText, ticketsListAnnualPassID, ticketsListTicketID, ticketsListTicketIDEnd, ticketsListAPNotActivated, ticketsListAPLinkedToAnotherAccount, ticketsListTicketLinkedToAnotherAccount, ticketsListTicketCantLink, bindingBindedPageTitle, bindingBindedPagePromptText, bindingIntroPageURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerBinding)) {
            return false;
        }
        GlimmerBinding glimmerBinding = (GlimmerBinding) other;
        return Intrinsics.areEqual(this.emptyImage, glimmerBinding.emptyImage) && Intrinsics.areEqual(this.emptyText, glimmerBinding.emptyText) && Intrinsics.areEqual(this.buttonText, glimmerBinding.buttonText) && Intrinsics.areEqual(this.ticketsListTitle, glimmerBinding.ticketsListTitle) && Intrinsics.areEqual(this.ticketsListCanSelect, glimmerBinding.ticketsListCanSelect) && Intrinsics.areEqual(this.ticketsListCantSelect, glimmerBinding.ticketsListCantSelect) && Intrinsics.areEqual(this.addMore, glimmerBinding.addMore) && Intrinsics.areEqual(this.pleaseSelectToastText, glimmerBinding.pleaseSelectToastText) && Intrinsics.areEqual(this.confirmPopupTitle, glimmerBinding.confirmPopupTitle) && Intrinsics.areEqual(this.confirmPopupText, glimmerBinding.confirmPopupText) && Intrinsics.areEqual(this.confirmPopupOK, glimmerBinding.confirmPopupOK) && Intrinsics.areEqual(this.confirmPopupCancel, glimmerBinding.confirmPopupCancel) && Intrinsics.areEqual(this.errorPopupTitle, glimmerBinding.errorPopupTitle) && Intrinsics.areEqual(this.errorPopupText, glimmerBinding.errorPopupText) && Intrinsics.areEqual(this.errorPopupRefresh, glimmerBinding.errorPopupRefresh) && Intrinsics.areEqual(this.errorPopupTryLater, glimmerBinding.errorPopupTryLater) && Intrinsics.areEqual(this.alreadBoundText, glimmerBinding.alreadBoundText) && Intrinsics.areEqual(this.invalidTicketText, glimmerBinding.invalidTicketText) && Intrinsics.areEqual(this.inBlacklistText, glimmerBinding.inBlacklistText) && Intrinsics.areEqual(this.usedTicketTodayText, glimmerBinding.usedTicketTodayText) && Intrinsics.areEqual(this.ticketsListAnnualPassID, glimmerBinding.ticketsListAnnualPassID) && Intrinsics.areEqual(this.ticketsListTicketID, glimmerBinding.ticketsListTicketID) && Intrinsics.areEqual(this.ticketsListTicketIDEnd, glimmerBinding.ticketsListTicketIDEnd) && Intrinsics.areEqual(this.ticketsListAPNotActivated, glimmerBinding.ticketsListAPNotActivated) && Intrinsics.areEqual(this.ticketsListAPLinkedToAnotherAccount, glimmerBinding.ticketsListAPLinkedToAnotherAccount) && Intrinsics.areEqual(this.ticketsListTicketLinkedToAnotherAccount, glimmerBinding.ticketsListTicketLinkedToAnotherAccount) && Intrinsics.areEqual(this.ticketsListTicketCantLink, glimmerBinding.ticketsListTicketCantLink) && Intrinsics.areEqual(this.bindingBindedPageTitle, glimmerBinding.bindingBindedPageTitle) && Intrinsics.areEqual(this.bindingBindedPagePromptText, glimmerBinding.bindingBindedPagePromptText) && Intrinsics.areEqual(this.bindingIntroPageURL, glimmerBinding.bindingIntroPageURL);
    }

    public final String getAddMore() {
        return this.addMore;
    }

    public final String getAlreadBoundText() {
        return this.alreadBoundText;
    }

    public final String getBindingBindedPagePromptText() {
        return this.bindingBindedPagePromptText;
    }

    public final String getBindingBindedPageTitle() {
        return this.bindingBindedPageTitle;
    }

    public final String getBindingIntroPageURL() {
        return this.bindingIntroPageURL;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getConfirmPopupCancel() {
        return this.confirmPopupCancel;
    }

    public final String getConfirmPopupOK() {
        return this.confirmPopupOK;
    }

    public final String getConfirmPopupText() {
        return this.confirmPopupText;
    }

    public final String getConfirmPopupTitle() {
        return this.confirmPopupTitle;
    }

    public final String getEmptyImage() {
        return this.emptyImage;
    }

    public final String getEmptyText() {
        return this.emptyText;
    }

    public final String getErrorPopupRefresh() {
        return this.errorPopupRefresh;
    }

    public final String getErrorPopupText() {
        return this.errorPopupText;
    }

    public final String getErrorPopupTitle() {
        return this.errorPopupTitle;
    }

    public final String getErrorPopupTryLater() {
        return this.errorPopupTryLater;
    }

    public final String getInBlacklistText() {
        return this.inBlacklistText;
    }

    public final String getInvalidTicketText() {
        return this.invalidTicketText;
    }

    public final String getPleaseSelectToastText() {
        return this.pleaseSelectToastText;
    }

    public final String getTicketsListAPLinkedToAnotherAccount() {
        return this.ticketsListAPLinkedToAnotherAccount;
    }

    public final String getTicketsListAPNotActivated() {
        return this.ticketsListAPNotActivated;
    }

    public final String getTicketsListAnnualPassID() {
        return this.ticketsListAnnualPassID;
    }

    public final String getTicketsListCanSelect() {
        return this.ticketsListCanSelect;
    }

    public final String getTicketsListCantSelect() {
        return this.ticketsListCantSelect;
    }

    public final String getTicketsListTicketCantLink() {
        return this.ticketsListTicketCantLink;
    }

    public final String getTicketsListTicketID() {
        return this.ticketsListTicketID;
    }

    public final String getTicketsListTicketIDEnd() {
        return this.ticketsListTicketIDEnd;
    }

    public final String getTicketsListTicketLinkedToAnotherAccount() {
        return this.ticketsListTicketLinkedToAnotherAccount;
    }

    public final String getTicketsListTitle() {
        return this.ticketsListTitle;
    }

    public final String getUsedTicketTodayText() {
        return this.usedTicketTodayText;
    }

    public int hashCode() {
        String str = this.emptyImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emptyText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ticketsListTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ticketsListCanSelect;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ticketsListCantSelect;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.addMore;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pleaseSelectToastText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.confirmPopupTitle;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.confirmPopupText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.confirmPopupOK;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.confirmPopupCancel;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.errorPopupTitle;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.errorPopupText;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.errorPopupRefresh;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.errorPopupTryLater;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.alreadBoundText;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.invalidTicketText;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.inBlacklistText;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.usedTicketTodayText;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.ticketsListAnnualPassID;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.ticketsListTicketID;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.ticketsListTicketIDEnd;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.ticketsListAPNotActivated;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.ticketsListAPLinkedToAnotherAccount;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.ticketsListTicketLinkedToAnotherAccount;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.ticketsListTicketCantLink;
        int iHashCode27 = (iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.bindingBindedPageTitle;
        int iHashCode28 = (iHashCode27 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.bindingBindedPagePromptText;
        int iHashCode29 = (iHashCode28 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.bindingIntroPageURL;
        return iHashCode29 + (str30 != null ? str30.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerBinding(emptyImage=" + this.emptyImage + ", emptyText=" + this.emptyText + ", buttonText=" + this.buttonText + ", ticketsListTitle=" + this.ticketsListTitle + ", ticketsListCanSelect=" + this.ticketsListCanSelect + ", ticketsListCantSelect=" + this.ticketsListCantSelect + ", addMore=" + this.addMore + ", pleaseSelectToastText=" + this.pleaseSelectToastText + ", confirmPopupTitle=" + this.confirmPopupTitle + ", confirmPopupText=" + this.confirmPopupText + ", confirmPopupOK=" + this.confirmPopupOK + ", confirmPopupCancel=" + this.confirmPopupCancel + ", errorPopupTitle=" + this.errorPopupTitle + ", errorPopupText=" + this.errorPopupText + ", errorPopupRefresh=" + this.errorPopupRefresh + ", errorPopupTryLater=" + this.errorPopupTryLater + ", alreadBoundText=" + this.alreadBoundText + ", invalidTicketText=" + this.invalidTicketText + ", inBlacklistText=" + this.inBlacklistText + ", usedTicketTodayText=" + this.usedTicketTodayText + ", ticketsListAnnualPassID=" + this.ticketsListAnnualPassID + ", ticketsListTicketID=" + this.ticketsListTicketID + ", ticketsListTicketIDEnd=" + this.ticketsListTicketIDEnd + ", ticketsListAPNotActivated=" + this.ticketsListAPNotActivated + ", ticketsListAPLinkedToAnotherAccount=" + this.ticketsListAPLinkedToAnotherAccount + ", ticketsListTicketLinkedToAnotherAccount=" + this.ticketsListTicketLinkedToAnotherAccount + ", ticketsListTicketCantLink=" + this.ticketsListTicketCantLink + ", bindingBindedPageTitle=" + this.bindingBindedPageTitle + ", bindingBindedPagePromptText=" + this.bindingBindedPagePromptText + ", bindingIntroPageURL=" + this.bindingIntroPageURL + ")";
    }
}
