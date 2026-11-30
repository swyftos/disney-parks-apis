package com.disney.cruise.disneycruise.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.PermissionPinsAdapter;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.viewmodels.PermissionPinsViewModel;
import com.disney.cruise.disneycruise.viewmodels.PermissionPinsViewModelFactory;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionPinsFragment extends BaseFragment implements PermissionPinsAdapter.OnChangeGuestStateListener {
    private PermissionPinsAdapter adapter;
    private ContentLoadingDialog loaderDialog;
    private MyAccountAnalytics myAccountAnalytics;
    private NotificationsSettings notificationsSettings;
    private PermissionPinsViewModel permissionPinsViewModel;

    public static PermissionPinsFragment newInstance() {
        return new PermissionPinsFragment();
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.notificationsSettings = ((DclApplication) getActivity().getApplication()).getDclOnBoardCommonsComponent().provideNotificationsSettings();
        ChatComponent chatComponent = ((ChatComponentProvider) getActivity().getApplication()).getChatComponent();
        this.myAccountAnalytics = new MyAccountAnalytics(chatComponent.provideDclOnBoardAnalyticsHelper());
        this.permissionPinsViewModel = (PermissionPinsViewModel) ViewModelProviders.of(this, new PermissionPinsViewModelFactory(chatComponent.provideContactRepository())).get(PermissionPinsViewModel.class);
        this.loaderDialog = new ContentLoadingDialog(getContext());
        this.adapter = new PermissionPinsAdapter(this.myAccountAnalytics, this, this.notificationsSettings.pushNotificationsEnabledByServiceToggle());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_permission_pins, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.minor_activation_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(this.adapter);
        this.permissionPinsViewModel.getStateroomMinorsLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.PermissionPinsFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$0((List) obj);
            }
        });
        this.loaderDialog.show();
        this.permissionPinsViewModel.getNewPinLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.PermissionPinsFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$1((Resource) obj);
            }
        });
        this.permissionPinsViewModel.getDeactivateMinorLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.PermissionPinsFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$2((Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(List list) {
        if (list != null) {
            this.adapter.setChatContacts(list);
            this.loaderDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(Resource resource) {
        if (resource == null) {
            return;
        }
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$vo$Status[resource.status.ordinal()];
        if (i == 1) {
            this.loaderDialog.setMessage(R$string.loading);
            this.loaderDialog.show();
        } else if (i == 2) {
            this.loaderDialog.dismiss();
        } else {
            if (i != 3) {
                return;
            }
            this.loaderDialog.dismiss();
            showGeneralServiceErrorBanner();
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.PermissionPinsFragment$1, reason: invalid class name */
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
    public /* synthetic */ void lambda$onViewCreated$2(Resource resource) {
        if (resource == null) {
            return;
        }
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$vo$Status[resource.status.ordinal()];
        if (i == 1) {
            this.loaderDialog.setMessage(R$string.loading);
            this.loaderDialog.show();
        } else if (i == 2) {
            this.loaderDialog.dismiss();
        } else {
            if (i != 3) {
                return;
            }
            this.adapter.notifyDataSetChanged();
            this.loaderDialog.dismiss();
            showGeneralServiceErrorBanner();
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.PermissionPinsAdapter.OnChangeGuestStateListener
    public void onActivateGuest(final ChatContact contact) {
        this.permissionPinsViewModel.requestNewGuestPin(contact);
    }

    @Override // com.disney.cruise.disneycruise.adapters.PermissionPinsAdapter.OnChangeGuestStateListener
    public void onDeactivateGuest(final ChatContact contact) {
        this.permissionPinsViewModel.deactivateMinor(contact);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        this.myAccountAnalytics.trackPermissionPinsState();
    }
}
