package com.disney.wdpro.dine.mvvm.assistance;

import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "cbCommerceDineDetailManager", "<init>", "(Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapper;Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;)V", "", "onPhoneClicked", "()V", "", "assistanceType", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "reservationInfo", "initializeData", "(ILcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;)V", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapper;", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "", "diningAssistancePhoneNumber", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState;", "callForAssistanceModelLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "getCallForAssistanceModelLiveData$dine_ui_release", "()Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCallForAssistanceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallForAssistanceViewModel.kt\ncom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceViewModel\n+ 2 StringExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/StringExtensionsKt\n*L\n1#1,116:1\n39#2,12:117\n39#2,12:129\n39#2,12:141\n39#2,12:153\n*S KotlinDebug\n*F\n+ 1 CallForAssistanceViewModel.kt\ncom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceViewModel\n*L\n49#1:117,12\n65#1:129,12\n79#1:141,12\n94#1:153,12\n*E\n"})
public final class CallForAssistanceViewModel extends r1 {

    @NotNull
    private final b<CallForAssistanceState> callForAssistanceModelLiveData;

    @NotNull
    private final CBCommerceDineDetailManager cbCommerceDineDetailManager;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineConfiguration dineConfiguration;
    private String diningAssistancePhoneNumber;

    @Nullable
    private CallForAssistanceDineReservation reservationInfo;

    @NotNull
    private final CallForAssistanceResourceWrapper resourceWrapper;

    @Inject
    public CallForAssistanceViewModel(@NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull DineConfiguration dineConfiguration, @NotNull CallForAssistanceResourceWrapper callForAssistanceResourceWrapper, @NotNull CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(callForAssistanceResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(cBCommerceDineDetailManager, "cbCommerceDineDetailManager");
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.dineConfiguration = dineConfiguration;
        this.resourceWrapper = callForAssistanceResourceWrapper;
        this.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
        this.callForAssistanceModelLiveData = new b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPhoneClicked() {
        CallForAssistanceDineReservation callForAssistanceDineReservation = this.reservationInfo;
        if (callForAssistanceDineReservation != null) {
            this.dineAnalyticsHelper.trackActionCallForAssistance(callForAssistanceDineReservation);
        }
        b<CallForAssistanceState> bVar = this.callForAssistanceModelLiveData;
        String str = this.diningAssistancePhoneNumber;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningAssistancePhoneNumber");
            str = null;
        }
        bVar.setValue(new CallForAssistanceState.PhoneClicked(str));
    }

    @NotNull
    public final b<CallForAssistanceState> getCallForAssistanceModelLiveData$dine_ui_release() {
        return this.callForAssistanceModelLiveData;
    }

    public final void initializeData(int assistanceType, @Nullable CallForAssistanceDineReservation reservationInfo) {
        String facilityId;
        CallForAssistanceState.Initialized initialized;
        SpannableString spannableString;
        String str;
        SpannableString spannableString2;
        String str2;
        SpannableString spannableString3;
        SpannableString spannableString4;
        if (reservationInfo != null) {
            this.reservationInfo = reservationInfo;
            this.dineAnalyticsHelper.trackStateCallForAssistance(reservationInfo);
        }
        if (reservationInfo == null || (facilityId = reservationInfo.getFacilityId()) == null) {
            facilityId = "";
        }
        this.diningAssistancePhoneNumber = CallForAssistanceUtilKt.getPhoneNumber(facilityId, this.dineConfiguration.getDiningAssistancePhoneNumber(), this.resourceWrapper);
        b<CallForAssistanceState> bVar = this.callForAssistanceModelLiveData;
        if (assistanceType != 1) {
            String str3 = null;
            if (assistanceType != 2) {
                if (assistanceType != 3) {
                    if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
                        String unableToModifyString = this.cbCommerceDineDetailManager.getUnableToModifyString("title");
                        String unableToModifyString2 = this.cbCommerceDineDetailManager.getUnableToModifyString(CBDineDetailConstants.PLEASE_CALL);
                        String unableToModifyString3 = this.cbCommerceDineDetailManager.getUnableToModifyString("description");
                        String unableToModifyString4 = this.cbCommerceDineDetailManager.getUnableToModifyString(CBDineDetailConstants.NUMBER);
                        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) unableToModifyString3, unableToModifyString4, 0, false, 6, (Object) null);
                        if (iIndexOf$default == -1) {
                            spannableString4 = new SpannableString(unableToModifyString3);
                        } else {
                            SpannableString spannableString5 = new SpannableString(unableToModifyString3);
                            spannableString5.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceViewModel$initializeData$$inlined$makeSubstringClickable$4
                                @Override // android.text.style.ClickableSpan
                                public void onClick(View widget) {
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    this.$receiver$inlined.onPhoneClicked();
                                }
                            }, iIndexOf$default, unableToModifyString4.length() + iIndexOf$default, 33);
                            spannableString4 = spannableString5;
                        }
                        initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(unableToModifyString, null, unableToModifyString2, spannableString4, this.cbCommerceDineDetailManager.getUnableToModifyString("disclaimer"), 2, null));
                    } else {
                        initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(this.cbCommerceDineDetailManager.getUnableToModifyString("title"), this.cbCommerceDineDetailManager.getUnableToModifyString("description"), null, null, null, 28, null));
                    }
                } else if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
                    String connectivityTitle = this.resourceWrapper.getConnectivityTitle();
                    String connectivityDescription = this.resourceWrapper.getConnectivityDescription();
                    String connectivityCallText = this.resourceWrapper.getConnectivityCallText();
                    CallForAssistanceResourceWrapper callForAssistanceResourceWrapper = this.resourceWrapper;
                    String str4 = this.diningAssistancePhoneNumber;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diningAssistancePhoneNumber");
                        str4 = null;
                    }
                    String connectivityCallNumber = callForAssistanceResourceWrapper.getConnectivityCallNumber(str4);
                    String str5 = this.diningAssistancePhoneNumber;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diningAssistancePhoneNumber");
                        str2 = null;
                    } else {
                        str2 = str5;
                    }
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) connectivityCallNumber, str2, 0, false, 6, (Object) null);
                    if (iIndexOf$default2 == -1) {
                        spannableString3 = new SpannableString(connectivityCallNumber);
                    } else {
                        SpannableString spannableString6 = new SpannableString(connectivityCallNumber);
                        spannableString6.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceViewModel$initializeData$$inlined$makeSubstringClickable$3
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View widget) {
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                this.$receiver$inlined.onPhoneClicked();
                            }
                        }, iIndexOf$default2, str2.length() + iIndexOf$default2, 33);
                        spannableString3 = spannableString6;
                    }
                    initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(connectivityTitle, connectivityDescription, connectivityCallText, spannableString3, null, 16, null));
                } else {
                    initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(this.resourceWrapper.getConnectivityTitle(), this.resourceWrapper.getConnectivityDescription(), null, null, null, 28, null));
                }
            } else if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
                String underageTitle = this.resourceWrapper.getUnderageTitle();
                String underageCallText = this.resourceWrapper.getUnderageCallText();
                CallForAssistanceResourceWrapper callForAssistanceResourceWrapper2 = this.resourceWrapper;
                String str6 = this.diningAssistancePhoneNumber;
                if (str6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diningAssistancePhoneNumber");
                    str6 = null;
                }
                String underageCallNumber = callForAssistanceResourceWrapper2.getUnderageCallNumber(str6);
                String str7 = this.diningAssistancePhoneNumber;
                if (str7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diningAssistancePhoneNumber");
                    str = null;
                } else {
                    str = str7;
                }
                int iIndexOf$default3 = StringsKt.indexOf$default((CharSequence) underageCallNumber, str, 0, false, 6, (Object) null);
                if (iIndexOf$default3 == -1) {
                    spannableString2 = new SpannableString(underageCallNumber);
                } else {
                    SpannableString spannableString7 = new SpannableString(underageCallNumber);
                    spannableString7.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceViewModel$initializeData$$inlined$makeSubstringClickable$2
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            this.$receiver$inlined.onPhoneClicked();
                        }
                    }, iIndexOf$default3, str.length() + iIndexOf$default3, 33);
                    spannableString2 = spannableString7;
                }
                initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(underageTitle, null, underageCallText, spannableString2, null, 18, null));
            } else {
                String underageTitle2 = this.resourceWrapper.getUnderageTitle();
                CallForAssistanceResourceWrapper callForAssistanceResourceWrapper3 = this.resourceWrapper;
                String str8 = this.diningAssistancePhoneNumber;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diningAssistancePhoneNumber");
                } else {
                    str3 = str8;
                }
                initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(underageTitle2, callForAssistanceResourceWrapper3.getUnderageCallNumber(str3), null, null, null, 28, null));
            }
        } else if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
            String unableToCancelString = this.cbCommerceDineDetailManager.getUnableToCancelString("title");
            String unableToCancelString2 = this.cbCommerceDineDetailManager.getUnableToCancelString(CBDineDetailConstants.PLEASE_CALL);
            String unableToCancelString3 = this.cbCommerceDineDetailManager.getUnableToCancelString("description");
            String unableToCancelString4 = this.cbCommerceDineDetailManager.getUnableToCancelString(CBDineDetailConstants.NUMBER);
            int iIndexOf$default4 = StringsKt.indexOf$default((CharSequence) unableToCancelString3, unableToCancelString4, 0, false, 6, (Object) null);
            if (iIndexOf$default4 == -1) {
                spannableString = new SpannableString(unableToCancelString3);
            } else {
                SpannableString spannableString8 = new SpannableString(unableToCancelString3);
                spannableString8.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceViewModel$initializeData$$inlined$makeSubstringClickable$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.$receiver$inlined.onPhoneClicked();
                    }
                }, iIndexOf$default4, unableToCancelString4.length() + iIndexOf$default4, 33);
                spannableString = spannableString8;
            }
            initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(unableToCancelString, null, unableToCancelString2, spannableString, null, 18, null));
        } else {
            initialized = new CallForAssistanceState.Initialized(new CallForAssistanceModel(this.cbCommerceDineDetailManager.getUnableToCancelString("title"), this.cbCommerceDineDetailManager.getUnableToCancelString("description"), null, null, null, 28, null));
        }
        bVar.setValue(initialized);
    }
}
