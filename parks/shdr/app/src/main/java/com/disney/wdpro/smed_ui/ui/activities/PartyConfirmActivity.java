package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.adapter.PartyConfirmAdapter;
import com.disney.wdpro.smed_ui.create_party.common.SafeLinkMovementMethod;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.model.PartyMemberModel;
import com.disney.wdpro.smed_ui.model.PartyToSmedModel;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.ConflictMember;
import com.disney.wdpro.smed_ui.service.model.RunLuckyBackToPartyData;
import com.disney.wdpro.smed_ui.service.model.RunLuckyData;
import com.disney.wdpro.smed_ui.service.model.RunLuckyDrawResponse;
import com.disney.wdpro.smed_ui.ui.dialog.ConfirmConflictDialogKt;
import com.disney.wdpro.smed_ui.ui.dialog.ConflictDialog;
import com.disney.wdpro.smed_ui.ui.fragment.TCDialogFragment;
import com.disney.wdpro.smed_ui.ui.fragment.TCFragmentState;
import com.disney.wdpro.smed_ui.ui.fragment.TCViewModel;
import com.disney.wdpro.smed_ui.utils.ExtensUtilsKt;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyCreateParty;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.disney.wdpro.support.dialog.DisneyProgressDialog;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 V2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109H\u0014J\b\u0010:\u001a\u000207H\u0014J\b\u0010;\u001a\u000207H\u0002J\b\u0010<\u001a\u000207H\u0002J\u001c\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@H\u0002J\b\u0010B\u001a\u000207H\u0002J\b\u0010C\u001a\u000207H\u0002J\u0010\u0010D\u001a\u0002072\u0006\u0010E\u001a\u00020FH\u0007J\u0016\u0010G\u001a\u00020@2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020J0IH\u0002J\u0010\u0010K\u001a\u0002072\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u0002072\u0006\u0010O\u001a\u00020@H\u0002J\b\u0010P\u001a\u000207H\u0002J\b\u0010Q\u001a\u000207H\u0002J\b\u0010R\u001a\u000207H\u0002J\b\u0010S\u001a\u000207H\u0002J\b\u0010T\u001a\u000207H\u0016J\b\u0010U\u001a\u000207H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/PartyConfirmActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "harmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "getHarmonyManager", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "setHarmonyManager", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "titleBackLinearLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "pastRootView", "Landroid/widget/ImageView;", "partyConfirmRV", "Landroidx/recyclerview/widget/RecyclerView;", "partyConfirmCheckbox", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "partyConfirmMessage", "Lcom/google/android/material/textview/MaterialTextView;", "partyConfirmErrorNotice", "partyConfirmButton", "partyConfirmViewModel", "Lcom/disney/wdpro/smed_ui/ui/activities/PartyConfirmViewModel;", "tcViewModel", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCViewModel;", "tcDialogFragment", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCDialogFragment;", "dialog", "Lcom/disney/wdpro/support/dialog/DisneyProgressDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "initView", "initCheckBoxView", "isHighLightMatch", "", "highLight", "", "body", "initRecycleView", "initObservers", "onRunLuckyDrawResponse", "event", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager$RunLuckyDrawEvent;", "appendErrorString", "conflicts", "", "Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", HybridActionConstants.ACTION_NAVIGATION_SMED_TO_PARTY, "data", "Lcom/disney/wdpro/smed_ui/service/model/RunLuckyBackToPartyData;", "navigateToLuckDraw", "requestPartyId", "showErrorBanner", "initLoadingDialog", "showDialog", "dismissDialog", "onBackPressed", "finish", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PartyConfirmActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AuthenticationManager authenticationManager;
    private DisneyProgressDialog dialog;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;

    @Inject
    public HarmonyManager harmonyManager;
    private LinearLayoutCompat partyConfirmButton;
    private MaterialCheckBox partyConfirmCheckbox;
    private MaterialTextView partyConfirmErrorNotice;
    private MaterialTextView partyConfirmMessage;
    private RecyclerView partyConfirmRV;
    private PartyConfirmViewModel partyConfirmViewModel;
    private ImageView pastRootView;
    private TCDialogFragment tcDialogFragment;
    private TCViewModel tcViewModel;
    private LinearLayoutCompat titleBackLinearLayout;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/PartyConfirmActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "memberModels", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String memberModels) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(memberModels, "memberModels");
            Intent intentPutExtra = new Intent(context, (Class<?>) PartyConfirmActivity.class).putExtra(HarmonyConstantsKt.PARTY_MEMBER_MODELS, memberModels);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }

    private final String appendErrorString(List<ConflictMember> conflicts) {
        StringBuilder sb = new StringBuilder();
        for (ConflictMember conflictMember : conflicts) {
            sb.append("error ");
            String message = conflictMember.getMessage();
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = message.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb.append(lowerCase);
            sb.append(Constants.SEMICOLON_STRING);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void dismissDialog() {
        DisneyProgressDialog disneyProgressDialog = this.dialog;
        DisneyProgressDialog disneyProgressDialog2 = null;
        if (disneyProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog = null;
        }
        if (disneyProgressDialog.isShowing()) {
            DisneyProgressDialog disneyProgressDialog3 = this.dialog;
            if (disneyProgressDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                disneyProgressDialog2 = disneyProgressDialog3;
            }
            disneyProgressDialog2.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initCheckBoxView() {
        String string;
        MaterialTextView materialTextView = this.partyConfirmErrorNotice;
        LinearLayoutCompat linearLayoutCompat = null;
        if (materialTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmErrorNotice");
            materialTextView = null;
        }
        PartyConfirmViewModel partyConfirmViewModel = this.partyConfirmViewModel;
        if (partyConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel = null;
        }
        HarmonyCreateParty.TermsAndConditions termsAndCondition = partyConfirmViewModel.getTermsAndCondition();
        if (termsAndCondition == null || (string = termsAndCondition.getErrorNotice()) == null) {
            string = getString(R.string.harmony_party_confirm_error_notice);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        materialTextView.setText(string);
        String string2 = getString(R.string.premium_harmony_reg_chk_read_terms_conditions_check);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.premium_harmony_reg_chk_read_terms_conditions);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        PartyConfirmViewModel partyConfirmViewModel2 = this.partyConfirmViewModel;
        if (partyConfirmViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel2 = null;
        }
        HarmonyCreateParty.TermsAndConditions termsAndCondition2 = partyConfirmViewModel2.getTermsAndCondition();
        String highlight = termsAndCondition2 != null ? termsAndCondition2.getHighlight() : null;
        PartyConfirmViewModel partyConfirmViewModel3 = this.partyConfirmViewModel;
        if (partyConfirmViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel3 = null;
        }
        HarmonyCreateParty.TermsAndConditions termsAndCondition3 = partyConfirmViewModel3.getTermsAndCondition();
        if (isHighLightMatch(highlight, termsAndCondition3 != null ? termsAndCondition3.getBody() : null)) {
            PartyConfirmViewModel partyConfirmViewModel4 = this.partyConfirmViewModel;
            if (partyConfirmViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                partyConfirmViewModel4 = null;
            }
            HarmonyCreateParty.TermsAndConditions termsAndCondition4 = partyConfirmViewModel4.getTermsAndCondition();
            string2 = termsAndCondition4 != null ? termsAndCondition4.getBody() : null;
            Intrinsics.checkNotNull(string2);
            PartyConfirmViewModel partyConfirmViewModel5 = this.partyConfirmViewModel;
            if (partyConfirmViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                partyConfirmViewModel5 = null;
            }
            HarmonyCreateParty.TermsAndConditions termsAndCondition5 = partyConfirmViewModel5.getTermsAndCondition();
            string3 = termsAndCondition5 != null ? termsAndCondition5.getHighlight() : null;
            Intrinsics.checkNotNull(string3);
        }
        String str = string2;
        String str2 = string3;
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity.initCheckBoxView.1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                PartyConfirmActivity.this.tcDialogFragment = TCDialogFragment.INSTANCE.newInstance();
                TCDialogFragment tCDialogFragment = PartyConfirmActivity.this.tcDialogFragment;
                if (tCDialogFragment != null) {
                    tCDialogFragment.show(PartyConfirmActivity.this.getSupportFragmentManager(), "confirm_tc_dialog");
                }
                TCViewModel tCViewModel = PartyConfirmActivity.this.tcViewModel;
                MaterialTextView materialTextView2 = null;
                if (tCViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tcViewModel");
                    tCViewModel = null;
                }
                tCViewModel.changeState(TCFragmentState.Show);
                MaterialTextView materialTextView3 = PartyConfirmActivity.this.partyConfirmMessage;
                if (materialTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("partyConfirmMessage");
                } else {
                    materialTextView2 = materialTextView3;
                }
                materialTextView2.setHighlightColor(PartyConfirmActivity.this.getResources().getColor(android.R.color.transparent));
                SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(PartyConfirmActivity.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
                ds.setUnderlineText(true);
                ds.clearShadowLayer();
            }
        }, iIndexOf$default, str2.length() + iIndexOf$default, 33);
        MaterialTextView materialTextView2 = this.partyConfirmMessage;
        if (materialTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmMessage");
            materialTextView2 = null;
        }
        materialTextView2.setText(spannableString);
        MaterialTextView materialTextView3 = this.partyConfirmMessage;
        if (materialTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmMessage");
            materialTextView3 = null;
        }
        materialTextView3.setMovementMethod(SafeLinkMovementMethod.getInstance());
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final MaterialCheckBox materialCheckBox = this.partyConfirmCheckbox;
        if (materialCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmCheckbox");
            materialCheckBox = null;
        }
        materialCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PartyConfirmActivity.initCheckBoxView$lambda$2$lambda$1(ref$BooleanRef, this, materialCheckBox, compoundButton, z);
            }
        });
        LinearLayoutCompat linearLayoutCompat2 = this.partyConfirmButton;
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmButton");
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PartyConfirmActivity.initCheckBoxView$lambda$4$lambda$3(ref$BooleanRef, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initCheckBoxView$lambda$2$lambda$1(Ref$BooleanRef ref$BooleanRef, PartyConfirmActivity partyConfirmActivity, MaterialCheckBox materialCheckBox, CompoundButton buttonView, boolean z) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        ref$BooleanRef.element = z;
        View view = null;
        if (z) {
            MaterialCheckBox materialCheckBox2 = partyConfirmActivity.partyConfirmCheckbox;
            if (materialCheckBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmCheckbox");
                materialCheckBox2 = null;
            }
            materialCheckBox2.setButtonDrawable(AppCompatResources.getDrawable(partyConfirmActivity, com.disney.wdpro.support.R.drawable.shdr_mulan_checkbox));
            LinearLayoutCompat linearLayoutCompat = partyConfirmActivity.partyConfirmButton;
            if (linearLayoutCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmButton");
                linearLayoutCompat = null;
            }
            linearLayoutCompat.setBackground(materialCheckBox.getResources().getDrawable(com.disney.wdpro.support.R.drawable.mulan_positive_button_bg));
            MaterialTextView materialTextView = partyConfirmActivity.partyConfirmErrorNotice;
            if (materialTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmErrorNotice");
            } else {
                view = materialTextView;
            }
            view.setVisibility(8);
        } else {
            LinearLayoutCompat linearLayoutCompat2 = partyConfirmActivity.partyConfirmButton;
            if (linearLayoutCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmButton");
            } else {
                view = linearLayoutCompat2;
            }
            view.setBackground(materialCheckBox.getResources().getDrawable(com.disney.wdpro.support.R.drawable.mulan_disable_button_bg));
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(buttonView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initCheckBoxView$lambda$4$lambda$3(Ref$BooleanRef ref$BooleanRef, PartyConfirmActivity partyConfirmActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        PartyConfirmViewModel partyConfirmViewModel = null;
        MaterialTextView materialTextView = null;
        if (ref$BooleanRef.element) {
            try {
                HarmonyAnalyticsHelper harmonyAnalyticsHelper = partyConfirmActivity.getHarmonyAnalyticsHelper();
                HarmonyAnalyticsHelper harmonyAnalyticsHelper2 = partyConfirmActivity.getHarmonyAnalyticsHelper();
                PartyConfirmViewModel partyConfirmViewModel2 = partyConfirmActivity.partyConfirmViewModel;
                if (partyConfirmViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                    partyConfirmViewModel2 = null;
                }
                String vidAPSize = partyConfirmViewModel2.getVidAPSize();
                PartyConfirmViewModel partyConfirmViewModel3 = partyConfirmActivity.partyConfirmViewModel;
                if (partyConfirmViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                    partyConfirmViewModel3 = null;
                }
                String vidTicketSize = partyConfirmViewModel3.getVidTicketSize();
                PartyConfirmViewModel partyConfirmViewModel4 = partyConfirmActivity.partyConfirmViewModel;
                if (partyConfirmViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                    partyConfirmViewModel4 = null;
                }
                harmonyAnalyticsHelper.trackCTAClickWithPartySize(HarmonyAnalyticsValue.PAGE_READY_TO_DRAW, HarmonyAnalyticsValue.CTA_LETS_DRAW, harmonyAnalyticsHelper2.getPartySizeMap(vidAPSize, vidTicketSize, partyConfirmViewModel4.getVidSize()));
                partyConfirmActivity.showDialog();
                HarmonyManager harmonyManager = partyConfirmActivity.getHarmonyManager();
                String userSwid = partyConfirmActivity.getAuthenticationManager().getUserSwid();
                PartyConfirmViewModel partyConfirmViewModel5 = partyConfirmActivity.partyConfirmViewModel;
                if (partyConfirmViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                } else {
                    partyConfirmViewModel = partyConfirmViewModel5;
                }
                harmonyManager.runLuckyDraw(userSwid, partyConfirmViewModel.getVid());
            } catch (IOException e) {
                ExceptionHandler.normal(e).handleException();
                Unit unit = Unit.INSTANCE;
            }
        } else {
            MaterialCheckBox materialCheckBox = partyConfirmActivity.partyConfirmCheckbox;
            if (materialCheckBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmCheckbox");
                materialCheckBox = null;
            }
            materialCheckBox.setButtonDrawable(AppCompatResources.getDrawable(partyConfirmActivity, com.disney.wdpro.support.R.drawable.shdr_mulan_svg_checkbox_light));
            MaterialTextView materialTextView2 = partyConfirmActivity.partyConfirmErrorNotice;
            if (materialTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmErrorNotice");
            } else {
                materialTextView = materialTextView2;
            }
            materialTextView.setVisibility(0);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        DisneyProgressDialog disneyProgressDialog = new DisneyProgressDialog(this, com.disney.wdpro.support.R.style.StyledDialog);
        this.dialog = disneyProgressDialog;
        disneyProgressDialog.setCancelable(true);
    }

    private final void initObservers() {
        TCViewModel tCViewModel = this.tcViewModel;
        if (tCViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcViewModel");
            tCViewModel = null;
        }
        tCViewModel.getTcDialogState().observe(this, new PartyConfirmActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyConfirmActivity.initObservers$lambda$7(this.f$0, (TCFragmentState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$7(PartyConfirmActivity partyConfirmActivity, TCFragmentState tCFragmentState) {
        TCDialogFragment tCDialogFragment;
        if (tCFragmentState == TCFragmentState.Dismiss && (tCDialogFragment = partyConfirmActivity.tcDialogFragment) != null) {
            tCDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initRecycleView() {
        int i = R.layout.item_lucky_confirm_member;
        PartyConfirmViewModel partyConfirmViewModel = this.partyConfirmViewModel;
        RecyclerView recyclerView = null;
        if (partyConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel = null;
        }
        PartyConfirmAdapter partyConfirmAdapter = new PartyConfirmAdapter(this, i, partyConfirmViewModel.getPartyToSmedModel().getMember(), getAcpUtils());
        RecyclerView recyclerView2 = this.partyConfirmRV;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmRV");
            recyclerView2 = null;
        }
        recyclerView2.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.partyConfirmRV;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmRV");
            recyclerView3 = null;
        }
        recyclerView3.setNestedScrollingEnabled(false);
        RecyclerView recyclerView4 = this.partyConfirmRV;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmRV");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView5 = this.partyConfirmRV;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmRV");
        } else {
            recyclerView = recyclerView5;
        }
        recyclerView.setAdapter(partyConfirmAdapter);
        partyConfirmAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyConfirmActivity.initRecycleView$lambda$5(((Integer) obj).intValue());
            }
        });
        partyConfirmAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PartyConfirmActivity.initRecycleView$lambda$6(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initRecycleView$lambda$5(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initRecycleView$lambda$6(int i) {
        return true;
    }

    private final void initView() {
        String confirmPageBg;
        HarmonyCreateParty.TermsAndConditions termsAndConditions;
        ImageView imageView = this.pastRootView;
        LinearLayoutCompat linearLayoutCompat = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pastRootView");
            imageView = null;
        }
        RequestManager requestManagerWith = Glide.with(imageView.getContext());
        HarmonyCreateParty harmonyCreateParty = getAcpUtils().getHarmonyCreateParty();
        if (harmonyCreateParty == null || (termsAndConditions = harmonyCreateParty.getTermsAndConditions()) == null || (confirmPageBg = termsAndConditions.getConfirmPageBg()) == null) {
            confirmPageBg = "";
        }
        RequestBuilder requestBuilderPlaceholder = requestManagerWith.load(confirmPageBg).placeholder(R.drawable.confirm_page_bg);
        ImageView imageView2 = this.pastRootView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pastRootView");
            imageView2 = null;
        }
        requestBuilderPlaceholder.into(imageView2);
        LinearLayoutCompat linearLayoutCompat2 = this.titleBackLinearLayout;
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBackLinearLayout");
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PartyConfirmActivity.initView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(PartyConfirmActivity partyConfirmActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        partyConfirmActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final boolean isHighLightMatch(String highLight, String body) {
        return highLight != null && highLight.length() > 0 && body != null && body.length() > 0 && StringsKt.contains((CharSequence) body, (CharSequence) highLight, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToLuckDraw(String requestPartyId) {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(LuckyDrawAnimActivity.INSTANCE.createIntent(this, requestPartyId)).withAnimations(new SlidingUpAnimation())).withLoginCheck()).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRunLuckyDrawResponse$lambda$12(List list, final PartyConfirmActivity partyConfirmActivity, final RunLuckyBackToPartyData runLuckyBackToPartyData, ConflictDialog.Builder buildConflictDialog) {
        Intrinsics.checkNotNullParameter(buildConflictDialog, "$this$buildConflictDialog");
        buildConflictDialog.setConflicts(list);
        buildConflictDialog.setBackToPartyButtonClickListener(new Function0() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return PartyConfirmActivity.onRunLuckyDrawResponse$lambda$12$lambda$11(this.f$0, runLuckyBackToPartyData);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRunLuckyDrawResponse$lambda$12$lambda$11(PartyConfirmActivity partyConfirmActivity, RunLuckyBackToPartyData runLuckyBackToPartyData) {
        partyConfirmActivity.smedBackToParty(runLuckyBackToPartyData);
        return Unit.INSTANCE;
    }

    private final void showDialog() {
        DisneyProgressDialog disneyProgressDialog = this.dialog;
        DisneyProgressDialog disneyProgressDialog2 = null;
        if (disneyProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog = null;
        }
        if (disneyProgressDialog.isShowing()) {
            return;
        }
        DisneyProgressDialog disneyProgressDialog3 = this.dialog;
        if (disneyProgressDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            disneyProgressDialog2 = disneyProgressDialog3;
        }
        disneyProgressDialog2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorBanner() {
        MulanBanner.from(getString(R.string.harmony_error_banner_conflicts_message), this).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void smedBackToParty(RunLuckyBackToPartyData data) {
        Intent intentPutExtra = new Intent().putExtra(HarmonyConstantsKt.PARTY_MEMBER_CONFLICTS, ExtensUtilsKt.toJson(data));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(com.disney.wdpro.support.R.anim.do_nothing, com.disney.wdpro.support.R.anim.slide_out_to_right);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = this.harmonyAnalyticsHelper;
        if (harmonyAnalyticsHelper != null) {
            return harmonyAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyAnalyticsHelper");
        return null;
    }

    public final HarmonyManager getHarmonyManager() {
        HarmonyManager harmonyManager = this.harmonyManager;
        if (harmonyManager != null) {
            return harmonyManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyManager");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        String string;
        PartyToSmedModel partyToSmedModel;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_party_confirm);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        this.partyConfirmViewModel = (PartyConfirmViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(PartyConfirmViewModel.class);
        this.tcViewModel = (TCViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TCViewModel.class);
        this.titleBackLinearLayout = (LinearLayoutCompat) findViewById(R.id.titleBackLinearLayout);
        this.pastRootView = (ImageView) findViewById(R.id.pastRootView);
        this.partyConfirmRV = (RecyclerView) findViewById(R.id.partyConfirmRV);
        this.partyConfirmCheckbox = (MaterialCheckBox) findViewById(R.id.partyConfirmCheckbox);
        this.partyConfirmMessage = (MaterialTextView) findViewById(R.id.partyConfirmMessage);
        this.partyConfirmErrorNotice = (MaterialTextView) findViewById(R.id.partyConfirmErrorNotice);
        this.partyConfirmButton = (LinearLayoutCompat) findViewById(R.id.partyConfirmButton);
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(HarmonyConstantsKt.PARTY_MEMBER_MODELS)) == null || (partyToSmedModel = (PartyToSmedModel) ExtensUtilsKt.toObj(string, PartyToSmedModel.class)) == null) {
            throw new IllegalStateException("data code could not be null");
        }
        PartyConfirmViewModel partyConfirmViewModel = this.partyConfirmViewModel;
        if (partyConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel = null;
        }
        partyConfirmViewModel.init(partyToSmedModel);
        initView();
        initLoadingDialog();
        initCheckBoxView();
        initRecycleView();
        initObservers();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = getHarmonyAnalyticsHelper();
        HarmonyAnalyticsHelper harmonyAnalyticsHelper2 = getHarmonyAnalyticsHelper();
        PartyConfirmViewModel partyConfirmViewModel = this.partyConfirmViewModel;
        PartyConfirmViewModel partyConfirmViewModel2 = null;
        if (partyConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel = null;
        }
        String vidAPSize = partyConfirmViewModel.getVidAPSize();
        PartyConfirmViewModel partyConfirmViewModel3 = this.partyConfirmViewModel;
        if (partyConfirmViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
            partyConfirmViewModel3 = null;
        }
        String vidTicketSize = partyConfirmViewModel3.getVidTicketSize();
        PartyConfirmViewModel partyConfirmViewModel4 = this.partyConfirmViewModel;
        if (partyConfirmViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
        } else {
            partyConfirmViewModel2 = partyConfirmViewModel4;
        }
        harmonyAnalyticsHelper.trackPageViewWithPartySize(HarmonyAnalyticsValue.PAGE_READY_TO_DRAW, harmonyAnalyticsHelper2.getPartySizeMap(vidAPSize, vidTicketSize, partyConfirmViewModel2.getVidSize()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onRunLuckyDrawResponse(HarmonyManager.RunLuckyDrawEvent event) {
        String request_party_id;
        Object next;
        String guestName;
        Intrinsics.checkNotNullParameter(event, "event");
        dismissDialog();
        if (!event.isSuccess() || event.getPayload() == null || !Intrinsics.areEqual("success", event.getPayload().getResult_code())) {
            showErrorBanner();
            return;
        }
        RunLuckyDrawResponse payload = event.getPayload();
        Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.service.model.RunLuckyDrawResponse");
        RunLuckyDrawResponse runLuckyDrawResponse = payload;
        RunLuckyData data = runLuckyDrawResponse.getData();
        PartyConfirmViewModel partyConfirmViewModel = null;
        final List<ConflictMember> conflicts = data != null ? data.getConflicts() : null;
        if (conflicts == null || conflicts.isEmpty()) {
            RunLuckyData data2 = runLuckyDrawResponse.getData();
            if (data2 == null || (request_party_id = data2.getRequest_party_id()) == null) {
                return;
            }
            String str = request_party_id.length() > 0 ? request_party_id : null;
            if (str != null) {
                navigateToLuckDraw(str);
                return;
            }
            return;
        }
        for (ConflictMember conflictMember : conflicts) {
            PartyConfirmViewModel partyConfirmViewModel2 = this.partyConfirmViewModel;
            if (partyConfirmViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
                partyConfirmViewModel2 = null;
            }
            Iterator<T> it = partyConfirmViewModel2.getPartyToSmedModel().getMember().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(conflictMember.getGuest_xid(), ((PartyMemberModel) next).getOriginalVisualId()));
            PartyMemberModel partyMemberModel = (PartyMemberModel) next;
            if (partyMemberModel != null && (guestName = partyMemberModel.getGuestName()) != null) {
                conflictMember.setGuestName(guestName);
            }
        }
        PartyConfirmViewModel partyConfirmViewModel3 = this.partyConfirmViewModel;
        if (partyConfirmViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyConfirmViewModel");
        } else {
            partyConfirmViewModel = partyConfirmViewModel3;
        }
        final RunLuckyBackToPartyData runLuckyBackToPartyData = new RunLuckyBackToPartyData(partyConfirmViewModel.getPartyToSmedModel().getPartyId(), conflicts);
        getHarmonyAnalyticsHelper().trackPopupView(HarmonyAnalyticsValue.PAGE_DRAW_ANIMATION, appendErrorString(conflicts));
        ConfirmConflictDialogKt.buildConflictDialog(this, getAcpUtils(), new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartyConfirmActivity.onRunLuckyDrawResponse$lambda$12(conflicts, this, runLuckyBackToPartyData, (ConflictDialog.Builder) obj);
            }
        }).show();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public final void setHarmonyManager(HarmonyManager harmonyManager) {
        Intrinsics.checkNotNullParameter(harmonyManager, "<set-?>");
        this.harmonyManager = harmonyManager;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
