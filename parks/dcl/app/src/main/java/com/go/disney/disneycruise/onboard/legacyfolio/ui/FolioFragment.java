package com.go.disney.disneycruise.onboard.legacyfolio.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.FolioDownloadState;
import com.go.disney.disneycruise.onboard.legacyfolio.di.DclOnBoardLegacyFolioComponentProvider;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.FolioAdapter;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioSummaryView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioTotalBalanceView;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager;
import java.io.File;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class FolioFragment extends DclFragment implements FolioSummaryView.DownloadFolioButtonClickListener {
    private static final String DOWNLOAD_FOLIO_PDF_NAME = "GuestFolio.pdf";

    @Inject
    FolioAdapter folioAdapter;

    @Inject
    FolioAnalytics folioAnalytics;
    private Observer folioObserver;
    private RecyclerView folioRecyclerView;
    private FolioTotalBalanceView folioTotalBalanceView;
    private FolioViewModel folioViewModel;

    @Inject
    FolioViewModelFactory folioViewModelFactory;
    private Observer guestFolioDownloadObserver;
    private boolean isDownloadFolio;

    @Inject
    RemoteConfig remoteConfig;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static AlertDialog getAlertDialog(Context context, int message, int[] actions) {
        return new AlertDialog.Builder(context).setMessage(message).setPositiveButton(actions[0], new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).setNegativeButton(actions[1], new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardLegacyFolioComponentProvider) getActivity().getApplication()).getDclOnBoardLegacyFolioComponent().inject(this);
        this.folioViewModel = (FolioViewModel) ViewModelProviders.of(this, this.folioViewModelFactory).get(FolioViewModel.class);
        this.folioObserver = new Observer<Resource<Folio>>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment.3
            @Override // androidx.lifecycle.Observer
            public void onChanged(Resource<Folio> folioResource) {
                int i = AnonymousClass5.$SwitchMap$com$go$disney$disneycruise$vo$Status[folioResource.status.ordinal()];
                if (i == 1) {
                    FolioFragment.this.hideContentLoadingDialog();
                    FolioFragment.this.showGeneralServiceErrorBanner(false);
                    return;
                }
                if (i != 2) {
                    Folio folio = folioResource.data;
                    FolioFragment.this.folioTotalBalanceView.bind(folio);
                    FolioFragment folioFragment = FolioFragment.this;
                    folioFragment.folioAdapter.setSavePdfClickListener(folioFragment);
                    FolioFragment.this.folioAdapter.setFolio(folio);
                    FolioFragment.this.hideContentLoadingDialog();
                    FolioFragment.this.folioTotalBalanceView.setVisibility(0);
                    FolioFragment.this.folioRecyclerView.setVisibility(0);
                    FolioFragment.this.trackState(folio);
                    return;
                }
                FolioFragment.this.folioTotalBalanceView.setVisibility(8);
                FolioFragment.this.folioRecyclerView.setVisibility(8);
                FolioFragment.this.showContentLoadingDialog(R.string.folio_loader_message);
            }
        };
        this.folioViewModel.getFolioLiveData().observe(this, this.folioObserver);
        this.guestFolioDownloadObserver = new Observer<FolioDownloadState>() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment.4
            @Override // androidx.lifecycle.Observer
            public void onChanged(FolioDownloadState folioDownloadState) {
                FolioFragment.this.onGuestFolioDownloadState(folioDownloadState);
            }
        };
        this.folioViewModel.getGuestFolioDownloadLiveData().observe(this, this.guestFolioDownloadObserver);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$vo$Status;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$com$go$disney$disneycruise$vo$Status = iArr;
            try {
                iArr[Status.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$vo$Status[Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_legacy_folio, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.folioTotalBalanceView = (FolioTotalBalanceView) view.findViewById(R.id.total_balance_view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.folioRecyclerView = recyclerView;
        recyclerView.setAdapter(this.folioAdapter);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        RecyclerView.LayoutManager stickyHeadersLinearLayoutManager;
        super.onResume();
        if (this.isDownloadFolio) {
            return;
        }
        if (AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            stickyHeadersLinearLayoutManager = new LinearLayoutManager(getContext());
        } else {
            stickyHeadersLinearLayoutManager = new StickyHeadersLinearLayoutManager(getContext());
        }
        this.folioRecyclerView.setLayoutManager(stickyHeadersLinearLayoutManager);
        this.folioViewModel.refreshFolio();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.folioViewModel.removeCallbacks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackState(Folio folio) {
        this.folioAnalytics.trackFolioState(folio);
    }

    @Override // com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioSummaryView.DownloadFolioButtonClickListener
    public void onDownLoadFolioButtonClick() {
        downloadFolio();
    }

    private void downloadFolio() {
        this.isDownloadFolio = true;
        showContentLoadingDialog(R.string.pdf_loader_message);
        this.folioViewModel.callGetGuestFolioDownload(new File(requireContext().getExternalFilesDir(null), "GuestFolio.pdf"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGuestFolioDownloadState(FolioDownloadState folioDownloadState) {
        this.isDownloadFolio = false;
        hideContentLoadingDialog();
        if (folioDownloadState instanceof FolioDownloadState.GuestFolioDownloadSuccess) {
            openPdf();
        } else if (folioDownloadState instanceof FolioDownloadState.GuestFolioDownloadError) {
            showGeneralServiceErrorBanner(false, new ReportPrefs(false, this.remoteConfig.getGuestFolioDownloadEndpointPath()));
        }
    }

    private void openPdf() {
        File externalFilesDir = requireContext().getExternalFilesDir(null);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            return;
        }
        File file = new File(requireContext().getExternalFilesDir(null), "GuestFolio.pdf");
        if (file.exists()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(67108864);
            intent.setFlags(268435456);
            intent.setDataAndType(FileProvider.getUriForFile(getContext(), getContext().getApplicationContext().getPackageName() + AtHomeFolioViewModel.PDF_AUTHORITY, file), "application/pdf");
            intent.addFlags(1);
            intent.addFlags(1073741824);
            getContext().startActivity(Intent.createChooser(intent, "Open Download Folder"));
        }
    }
}
