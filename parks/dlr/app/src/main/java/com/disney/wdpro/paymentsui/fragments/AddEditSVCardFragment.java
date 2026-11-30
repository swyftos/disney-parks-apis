package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.input.FloatLabelTextField;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\b\u0007*\u0001q\b&\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0019\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020(2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b,\u0010-J%\u00101\u001a\u00020\f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130.2\u0006\u00100\u001a\u00020\u000fH\u0004¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u000203H\u0004¢\u0006\u0004\b5\u00106J\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u000207H\u0004¢\u0006\u0004\b5\u00108J\u0015\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u00020\u000f¢\u0006\u0004\b:\u0010\u0012R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010TR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010VR\"\u0010X\u001a\u00020W8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010V\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u001cR.\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010hR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010iR$\u0010j\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0018\u0010p\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010VR\u0014\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u0004\u0018\u00010;8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "Lcom/disney/wdpro/commons/f;", "", "displaySecCode", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "displayCardType", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsServiceClass", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Ljava/lang/Class;)V", "analyticsService", "", "startAnalyticsService", "(Ljava/lang/Class;)V", "", "pan", "svCardTextWatcher", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "switchToDisplayMode", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "showWarningForDelete", "()V", "resetViewAfterDelete", "displaySVSecCode", "setdisplaySVSecCode", "(Ljava/lang/Boolean;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "cards", "imageSrc", "loadStoredValueData", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/support/input/FloatLabelTextField;)V", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionContentAwareTextField;", "(Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionContentAwareTextField;)V", "prevText", "focusOnCardNumberField", "Lrm/i;", "_binding", "Lrm/i;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "getPayViewModel", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "setPayViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "keyDel", "Z", "removingSpace", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "getDeleteWarning", "()Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "setDeleteWarning", "(Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;)V", "getDisplaySecCode", "()Ljava/lang/Boolean;", "setDisplaySecCode", "", "analyticsContextMap", "Ljava/util/Map;", "getAnalyticsContextMap", "()Ljava/util/Map;", "setAnalyticsContextMap", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "Ljava/lang/Class;", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "getAService$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "setAService$dpay_ui_release", "(Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "mBound", "com/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment$dpayAnalyticsConnection$1;", "getBinding$dpay_ui_release", "()Lrm/i;", "binding", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddEditSVCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditSVCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,346:1\n1#2:347\n1869#3,2:348\n55#4,4:350\n55#4,4:354\n*S KotlinDebug\n*F\n+ 1 AddEditSVCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment\n*L\n185#1:348,2\n252#1:350,4\n255#1:354,4\n*E\n"})
public abstract class AddEditSVCardFragment extends com.disney.wdpro.commons.f {

    @Nullable
    private rm.i _binding;

    @Nullable
    private DpayAnalyticsService aService;

    @NotNull
    private Map<String, String> analyticsContextMap;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    protected DpayAlertDialog deleteWarning;

    @NotNull
    private CardTypeEnum displayCardType;

    @Nullable
    private Boolean displaySVSecCode;

    @Nullable
    private Boolean displaySecCode;

    @NotNull
    private final AddEditSVCardFragment$dpayAnalyticsConnection$1 dpayAnalyticsConnection;
    private boolean keyDel;

    @Nullable
    private Boolean mBound;
    protected PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private boolean removingSpace;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$dpayAnalyticsConnection$1] */
    public AddEditSVCardFragment(@Nullable Boolean bool, @NotNull CardTypeEnum cardTypeEnum, @Nullable Class<DpayAnalyticsService> cls) {
        Intrinsics.checkNotNullParameter(cardTypeEnum, "displayCardType");
        Boolean bool2 = Boolean.FALSE;
        this.displaySVSecCode = bool2;
        this.displaySecCode = bool;
        this.analyticsContextMap = new LinkedHashMap();
        this.displayCardType = cardTypeEnum;
        this.analyticsService = cls;
        this.mBound = bool2;
        this.dpayAnalyticsConnection = new ServiceConnection() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$dpayAnalyticsConnection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName className, IBinder service) {
                Intrinsics.checkNotNullParameter(className, "className");
                Intrinsics.checkNotNullParameter(service, "service");
                this.this$0.setAService$dpay_ui_release(((DpayAnalyticsService.DpayAnalyticsBinder) service).getThis$0());
                this.this$0.mBound = Boolean.TRUE;
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName arg0) {
                Intrinsics.checkNotNullParameter(arg0, "arg0");
                this.this$0.mBound = Boolean.FALSE;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$0(AddEditSVCardFragment addEditSVCardFragment) {
        addEditSVCardFragment.showWarningForDelete();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$1(rm.i iVar) {
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$2(rm.i iVar) {
        if (iVar.svSecurityCodeField.getVisibility() == 0) {
            iVar.storedValueSecCodeErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0$0(rm.i iVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        iVar.svCardNumberField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0$1(rm.i iVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        iVar.svSecurityCodeField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0$2(AddEditSVCardFragment addEditSVCardFragment, View view, int i, KeyEvent keyEvent) {
        addEditSVCardFragment.keyDel = i == 67;
        addEditSVCardFragment.removingSpace = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$3(AddEditSVCardFragment addEditSVCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "pan");
        addEditSVCardFragment.svCardTextWatcher(str);
        return Unit.INSTANCE;
    }

    private final void resetViewAfterDelete() {
        rm.i iVar = get_binding();
        if (iVar != null) {
            RelativeLayout relativeLayout = iVar.svNicknameInputLayout;
            int i = 0;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            TextView textView = iVar.storedValueNicknameErrorLabel;
            if (textView != null) {
                textView.setVisibility(8);
            }
            iVar.svNicknameField.clear();
            iVar.svCardPostUsage.setVisibility(8);
            iVar.svCardNumberField.setVisibility(0);
            iVar.storedValueInputErrorLabel.setVisibility(0);
            iVar.storedValueSecCodeErrorLabel.setVisibility(8);
            iVar.svCardInputLayout.setVisibility(0);
            if (CardValidator.INSTANCE.getFinancialSettingsHelper().getShouldScanGiftCards()) {
                iVar.scanStoredValueCardButton.setVisibility(0);
            }
            Boolean bool = this.displaySVSecCode;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
                if (this.displaySVSecCode != null && !zBooleanValue) {
                    i = 8;
                }
                dpayHyperionContentAwareTextField.setVisibility(i);
            }
        }
    }

    private final void setdisplaySVSecCode(Boolean displaySVSecCode) {
        this.displaySVSecCode = displaySVSecCode;
    }

    private final void showWarningForDelete() {
        getDeleteWarning().show();
    }

    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        requireActivity().bindService(new Intent(requireContext(), analyticsService), this.dpayAnalyticsConnection, 1);
    }

    private final void svCardTextWatcher(String pan) {
        rm.i iVar = get_binding();
        if (iVar != null) {
            if (this.keyDel) {
                if (this.removingSpace) {
                    return;
                }
                if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
                    String strSubstring = pan.substring(0, pan.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    iVar.svCardNumberField.getEditText().setText(strSubstring);
                    iVar.svCardNumberField.getEditText().setSelection(strSubstring.length());
                }
                this.removingSpace = true;
                this.keyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + " ";
                iVar.svCardNumberField.getEditText().setText(str);
                iVar.svCardNumberField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || !(pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                    return;
                }
                String strAddSpacesToNumber = CardValidator.INSTANCE.addSpacesToNumber(pan);
                iVar.svCardNumberField.getEditText().setText(strAddSpacesToNumber);
                iVar.svCardNumberField.getEditText().setSelection(strAddSpacesToNumber.length());
                return;
            }
            String strSubstring2 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = pan.substring(pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + " " + strSubstring3;
            iVar.svCardNumberField.getEditText().setText(str2);
            iVar.svCardNumberField.getEditText().setSelection(str2.length());
        }
    }

    private final void switchToDisplayMode(DisplayCard card) {
        rm.i iVar = get_binding();
        if (iVar != null) {
            RelativeLayout relativeLayout = iVar.svNicknameInputLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            TextView textView = iVar.storedValueNicknameErrorLabel;
            if (textView != null) {
                textView.setVisibility(8);
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svCardNumberField;
            if (dpayHyperionContentAwareTextField != null) {
                dpayHyperionContentAwareTextField.setVisibility(8);
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svSecurityCodeField;
            if (dpayHyperionContentAwareTextField2 != null) {
                dpayHyperionContentAwareTextField2.setVisibility(8);
            }
            iVar.storedValueInputErrorLabel.setVisibility(8);
            iVar.storedValueSecCodeErrorLabel.setVisibility(8);
            iVar.svCardInputLayout.setVisibility(8);
            iVar.scanStoredValueCardButton.setVisibility(8);
            if (card.getIssuer() != IssuerNameEnum.GC) {
                LinearLayout linearLayout = iVar.svCardDisplayLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "svCardDisplayLayout");
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = linearLayout.getChildAt(i);
                    StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
                    if (storedValueSummaryView != null) {
                        storedValueSummaryView.showRewardTokenLabel();
                    }
                }
                return;
            }
            LinearLayout linearLayout2 = iVar.svCardDisplayLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "svCardDisplayLayout");
            int childCount2 = linearLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = linearLayout2.getChildAt(i2);
                StoredValueSummaryView storedValueSummaryView2 = childAt2 instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt2 : null;
                if (storedValueSummaryView2 != null) {
                    storedValueSummaryView2.showGiftTokenLabel();
                }
            }
            TextView textView2 = iVar.svCardPostUsage;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
    }

    protected final void clearFloatingLabel(@NotNull FloatLabelTextField input) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
    }

    public final void focusOnCardNumberField(@NotNull String prevText) {
        Intrinsics.checkNotNullParameter(prevText, "prevText");
        rm.i iVar = get_binding();
        if (iVar != null) {
            iVar.svCardNumberField.requestFocus();
            if (prevText.length() < 19) {
                iVar.svCardNumberField.getEditText().setText(prevText);
                iVar.svCardNumberField.getEditText().setSelection(prevText.length());
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getAService$dpay_ui_release, reason: from getter */
    public final DpayAnalyticsService getAService() {
        return this.aService;
    }

    @NotNull
    protected final Map<String, String> getAnalyticsContextMap() {
        return this.analyticsContextMap;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    /* JADX INFO: renamed from: getBinding$dpay_ui_release, reason: from getter */
    public final rm.i get_binding() {
        return this._binding;
    }

    @NotNull
    protected final DpayAlertDialog getDeleteWarning() {
        DpayAlertDialog dpayAlertDialog = this.deleteWarning;
        if (dpayAlertDialog != null) {
            return dpayAlertDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
        return null;
    }

    @Nullable
    protected final Boolean getDisplaySecCode() {
        return this.displaySecCode;
    }

    @NotNull
    protected final PaymentViewModel getPayViewModel() {
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel != null) {
            return paymentViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        return null;
    }

    @NotNull
    public final PaymentViewModelFactory getPayViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected final void loadStoredValueData(@NotNull List<DisplayCard> cards, @NotNull String imageSrc) throws NoWhenBranchMatchedException, IOException {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        rm.i iVar = get_binding();
        if (iVar != null && (linearLayout2 = iVar.svCardDisplayLayout) != null) {
            linearLayout2.removeAllViews();
        }
        if (cards.isEmpty()) {
            resetViewAfterDelete();
            return;
        }
        DisplayCard displayCard = null;
        displayCard = null;
        boolean z = false;
        for (DisplayCard displayCard2 : cards) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            StoredValueSummaryView storedValueSummaryView = new StoredValueSummaryView(contextRequireContext, null);
            storedValueSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            storedValueSummaryView.updateView(displayCard2, imageSrc, false, false);
            rm.i iVar2 = get_binding();
            if (iVar2 != null && (linearLayout = iVar2.svCardDisplayLayout) != null) {
                linearLayout.addView(storedValueSummaryView);
            }
            storedValueSummaryView.handleDeleteButton(true, new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.s5
                public final Object invoke() {
                    return AddEditSVCardFragment.loadStoredValueData$lambda$0$0(this.a);
                }
            });
            z = true;
        }
        if (!z) {
            resetViewAfterDelete();
            return;
        }
        if (displayCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstInList");
        } else {
            displayCard = displayCard2;
        }
        switchToDisplayMode(displayCard);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setPayViewModel((PaymentViewModel) androidx.lifecycle.v1.d(this, getPayViewModelFactory()).a(PaymentViewModel.class));
        Class<DpayAnalyticsService> cls = this.analyticsService;
        if (cls != null) {
            startAnalyticsService(cls);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        String strPaymentCopy;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.i.c(inflater, container, false);
        rm.i iVar = get_binding();
        RelativeLayout relativeLayoutB = iVar != null ? iVar.b() : null;
        setdisplaySVSecCode(this.displaySecCode);
        final rm.i iVar2 = get_binding();
        if (iVar2 != null) {
            iVar2.storedValueNicknameErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_name_error"));
            iVar2.storedValueInputErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_num_error"));
            iVar2.storedValueSecCodeErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_sec_error"));
            iVar2.scanStoredValueCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_scan_barcode_label"));
            iVar2.svSaveCardToProfile.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile"));
            iVar2.svSaveCardToProfileHint.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info"));
            iVar2.walletLimitPrompt.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_limit_error"));
            iVar2.svNicknameInputLayout.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_input_label_desc"));
            iVar2.svCardInputLayout.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_input_label_desc"));
            iVar2.svNicknameField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_nickname_label"));
            iVar2.svNicknameField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_nickname_label"));
            iVar2.svCardNumberField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_input_label"));
            iVar2.svCardNumberField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_input_label"));
            iVar2.svSecurityCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_label"));
            iVar2.svSecurityCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_error"));
            iVar2.svCardNumberField.addFilter(new InputFilter.LengthFilter(19));
            Boolean bool = this.displaySVSecCode;
            if (bool != null && !bool.booleanValue()) {
                iVar2.svSecurityCodeField.setVisibility(8);
            }
            iVar2.svCardNumberField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.t5
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditSVCardFragment.onCreateView$lambda$0$1(iVar2);
                }
            });
            iVar2.svSecurityCodeField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.u5
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditSVCardFragment.onCreateView$lambda$0$2(iVar2);
                }
            });
            EditText editText = iVar2.svSecurityCodeField.getEditText();
            editText.setTypeface(Typeface.DEFAULT);
            editText.setTransformationMethod(new PasswordTransformationMethod());
            editText.setInputType(2);
            if (this.displayCardType == CardTypeEnum.GIFT_CARD) {
                editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(8)});
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar2.svSecurityCodeField;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                dpayHyperionContentAwareTextField.setLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_ean_label"));
                TextView textView = iVar2.storedValueSecCodeErrorLabel;
                ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
                if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getEanErrorMessage(contentCopyData)) == null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_ean_error");
                }
                textView.setText(strPaymentCopy);
                return relativeLayoutB;
            }
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        return relativeLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        final rm.i iVar = get_binding();
        if (iVar != null) {
            iVar.svCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.v5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return AddEditSVCardFragment.onViewCreated$lambda$0$0(iVar, textView, i, keyEvent);
                }
            });
            iVar.svSecurityCodeField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.w5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return AddEditSVCardFragment.onViewCreated$lambda$0$1(iVar, textView, i, keyEvent);
                }
            });
            iVar.svCardNumberField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.x5
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return AddEditSVCardFragment.onViewCreated$lambda$0$2(this.a, view2, i, keyEvent);
                }
            });
            EditText editText = iVar.svCardNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.y5
                public final Object invoke(Object obj) {
                    return AddEditSVCardFragment.onViewCreated$lambda$0$3(this.a, (String) obj);
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
            clearFloatingLabel(dpayHyperionContentAwareTextField);
        }
    }

    public final void setAService$dpay_ui_release(@Nullable DpayAnalyticsService dpayAnalyticsService) {
        this.aService = dpayAnalyticsService;
    }

    protected final void setAnalyticsContextMap(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.analyticsContextMap = map;
    }

    protected final void setDeleteWarning(@NotNull DpayAlertDialog dpayAlertDialog) {
        Intrinsics.checkNotNullParameter(dpayAlertDialog, "<set-?>");
        this.deleteWarning = dpayAlertDialog;
    }

    protected final void setDisplaySecCode(@Nullable Boolean bool) {
        this.displaySecCode = bool;
    }

    protected final void setPayViewModel(@NotNull PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<set-?>");
        this.payViewModel = paymentViewModel;
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    protected final void clearFloatingLabel(@NotNull DpayHyperionContentAwareTextField input) {
        String strPaymentCopy;
        String eanErrorMessage;
        Intrinsics.checkNotNullParameter(input, "input");
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
        input.hideLabel();
        rm.i iVar = get_binding();
        if (iVar != null) {
            iVar.storedValueInputErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_num_error"));
            TextView textView = iVar.storedValueSecCodeErrorLabel;
            if (this.displayCardType == CardTypeEnum.REWARDS_CARD) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_sec_error");
            } else {
                ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
                strPaymentCopy = (contentCopyData == null || (eanErrorMessage = ContentCopyHelperKt.getEanErrorMessage(contentCopyData)) == null) ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_ean_error") : eanErrorMessage;
            }
            textView.setText(strPaymentCopy);
            iVar.storedValueSecCodeErrorLabel.setVisibility(8);
            iVar.storedValueInputErrorLabel.setVisibility(4);
        }
    }
}
