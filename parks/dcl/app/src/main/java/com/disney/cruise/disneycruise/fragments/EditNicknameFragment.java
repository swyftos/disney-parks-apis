package com.disney.cruise.disneycruise.fragments;

import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.utils.AccessibilityHelper;
import com.disney.cruise.disneycruise.viewmodels.EditNicknameViewModel;
import com.disney.cruise.disneycruise.viewmodels.EditNicknameViewModelFactory;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;

/* JADX INFO: loaded from: classes3.dex */
public class EditNicknameFragment extends BaseFragment {
    private static final String TAG = "EditNicknameFragment";
    private EditNicknameViewModel editNicknameViewModel;
    private GuestData guestData;
    private ContentLoadingDialog loaderDialog;
    private MyAccountAnalytics myAccountAnalytics;
    private MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private FloatLabelTextField nicknameTextField;

    public static EditNicknameFragment newInstance() {
        return new EditNicknameFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_edit_nickname, container, false);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclApplication) getActivity().getApplication()).getDclOnBoardCommonsComponent();
        this.myAccountAnalytics = new MyAccountAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.myAccountMetricsAnalytics = new MyAccountMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.nicknameTextField = (FloatLabelTextField) view.findViewById(R$id.nickname);
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        this.loaderDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(R$string.loading);
        ChatComponent chatComponent = ((ChatComponentProvider) getActivity().getApplication()).getChatComponent();
        EditNicknameViewModel editNicknameViewModel = (EditNicknameViewModel) ViewModelProviders.of(this, new EditNicknameViewModelFactory(chatComponent.provideContactRepository(), chatComponent.provideNicknameManager(), this.myAccountMetricsAnalytics)).get(EditNicknameViewModel.class);
        this.editNicknameViewModel = editNicknameViewModel;
        editNicknameViewModel.getUpdateNicknameStatusLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.EditNicknameFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.updateUi((Resource) obj);
            }
        });
        setupNicknameField();
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        clearTextFieldFocus();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.EditNicknameFragment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$vo$Status;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$com$go$disney$disneycruise$vo$Status = iArr;
            try {
                iArr[Status.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$vo$Status[Status.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$vo$Status[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUi(Resource<Void> objectResource) {
        if (objectResource != null) {
            int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$vo$Status[objectResource.status.ordinal()];
            if (i == 1) {
                this.loaderDialog.show();
                return;
            }
            if (i == 2) {
                getActivity().setResult(-1);
                this.loaderDialog.dismiss();
                showServiceErrorBanner(getText(R$string.my_account_edit_nickname_confirmation), (CharSequence) null, false, new ReportPrefs(true, null));
            } else {
                if (i != 3) {
                    return;
                }
                this.loaderDialog.instantDismiss();
                showGeneralServiceErrorBanner();
            }
        }
    }

    private void setupNicknameField() {
        this.nicknameTextField.setErrorMessage(getString(R$string.my_account_edit_nickname_empty_error));
        this.nicknameTextField.getEditText().setInputType(524288);
        this.nicknameTextField.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.nicknameTextField.getEditText().setText(this.guestData.getNickname());
        this.nicknameTextField.getEditText().setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.EditNicknameFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setupNicknameField$0(view);
            }
        });
        this.nicknameTextField.getEditText().setInputType(16385);
        this.nicknameTextField.getEditText().setSelection(this.nicknameTextField.getEditText().getText().length());
        this.nicknameTextField.requestFocus();
        this.nicknameTextField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.cruise.disneycruise.fragments.EditNicknameFragment$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.lambda$setupNicknameField$1(textView, i, keyEvent);
            }
        });
        clearTextFieldFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNicknameField$0(View view) {
        this.myAccountAnalytics.trackProfileNameChangeAction();
        this.myAccountMetricsAnalytics.trackProfileNameChangeAction(TAG);
        hideCurrentErrorBanner();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupNicknameField$1(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        updateNickname(textView.getText().toString().trim(), textView);
        this.nicknameTextField.getEditText().clearFocus();
        return true;
    }

    private void clearTextFieldFocus() {
        if (AccessibilityHelper.isAccessibilityEnabled()) {
            this.nicknameTextField.clearFocus();
        }
    }

    private void updateNickname(final String nickname, View view) {
        if (TextUtils.isEmpty(nickname)) {
            view.sendAccessibilityEvent(8);
        } else {
            this.editNicknameViewModel.updateNickname(nickname);
        }
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        this.myAccountAnalytics.trackEditNameState();
        this.myAccountMetricsAnalytics.trackEditNameState(TAG);
    }
}
