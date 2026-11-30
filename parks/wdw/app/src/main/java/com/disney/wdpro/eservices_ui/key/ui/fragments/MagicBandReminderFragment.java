package com.disney.wdpro.eservices_ui.key.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.component.ResortKeyComponentProvider;
import com.disney.wdpro.eservices_ui.key.databinding.FragmentMagicBandReminderBinding;
import com.disney.wdpro.eservices_ui.key.mvp.presenter.MagicBandReminderPresenter;
import com.disney.wdpro.eservices_ui.key.mvp.view.MagicBandReminderView;
import com.squareup.picasso.Picasso;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
public class MagicBandReminderFragment extends f implements View.OnClickListener, MagicBandReminderView {
    private FragmentMagicBandReminderBinding binding;

    @Inject
    public MagicBandReminderPresenter presenter;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.presenter.onLearnMoreButtonPressed();
    }

    public static MagicBandReminderFragment newInstance() {
        return new MagicBandReminderFragment();
    }

    @Override // com.disney.wdpro.eservices_ui.key.mvp.view.MagicBandReminderView
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super/*androidx.fragment.app.Fragment*/.getActivity();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.eservices_ui.key.mvp.view.MagicBandReminderView
    public void goToLearnMore(String str) {
        if (getActivity() != null) {
            getActivity().navigateToLearnMore(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((ResortKeyComponentProvider) getActivity().getApplication()).getResortKeyComponent().inject(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentMagicBandReminderBinding fragmentMagicBandReminderBindingInflate = FragmentMagicBandReminderBinding.inflate(LayoutInflater.from(getContext()), viewGroup, false);
        this.binding = fragmentMagicBandReminderBindingInflate;
        fragmentMagicBandReminderBindingInflate.btnPrimaryMb.setOnClickListener(this);
        this.binding.btnSecondaryMb.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.key.ui.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        return this.binding.getRoot();
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.presenter.loadData();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.presenter.setView(this);
    }

    @Override // com.disney.wdpro.eservices_ui.key.mvp.view.MagicBandReminderView
    public void setInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5) {
        this.binding.magicBandReminderTitle.setText(str);
        this.binding.magicBandReminderDescription.setText(str2);
        this.binding.btnPrimaryMb.setText(str3);
        this.binding.btnSecondaryMb.setText(str4);
        if (str5 == null || str5.isEmpty()) {
            this.binding.magicBandReminderImageView.setImageResource(R.drawable.ic_mb_reminder);
        } else {
            Picasso.get().load(str5).into(this.binding.magicBandReminderImageView);
        }
    }
}
