package com.disney.wdpro.eservices_ui.key.mvp.presenter;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.mvp.model.MagicBandReminderModel;
import com.disney.wdpro.eservices_ui.key.mvp.view.MagicBandReminderView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mvp/presenter/MagicBandReminderPresenter;", "", "model", "Lcom/disney/wdpro/eservices_ui/key/mvp/model/MagicBandReminderModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/mvp/model/MagicBandReminderModel;)V", "view", "Lcom/disney/wdpro/eservices_ui/key/mvp/view/MagicBandReminderView;", "setView", "", "loadData", "onLearnMoreButtonPressed", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MagicBandReminderPresenter {

    @NotNull
    private final MagicBandReminderModel model;

    @Nullable
    private MagicBandReminderView view;

    @Inject
    public MagicBandReminderPresenter(@NotNull MagicBandReminderModel magicBandReminderModel) {
        Intrinsics.checkNotNullParameter(magicBandReminderModel, "model");
        this.model = magicBandReminderModel;
    }

    public final void loadData() {
        MagicBandReminderView magicBandReminderView;
        Activity activity;
        MagicBandReminderView magicBandReminderView2;
        Activity activity2;
        MagicBandReminderView magicBandReminderView3;
        Activity activity3;
        MagicBandReminderView magicBandReminderView4;
        Activity activity4;
        MagicBandReminderView magicBandReminderView5 = this.view;
        if (magicBandReminderView5 != null) {
            String magicBandReminderTitle = this.model.getMagicBandReminderTitle();
            String str = "";
            if (magicBandReminderTitle == null && ((magicBandReminderView4 = this.view) == null || (activity4 = magicBandReminderView4.getActivity()) == null || (magicBandReminderTitle = activity4.getString(R.string.remember_magic_band_title)) == null)) {
                magicBandReminderTitle = "";
            }
            String magicBandReminderDescription = this.model.getMagicBandReminderDescription();
            if (magicBandReminderDescription == null && ((magicBandReminderView3 = this.view) == null || (activity3 = magicBandReminderView3.getActivity()) == null || (magicBandReminderDescription = activity3.getString(R.string.remember_magic_band_description)) == null)) {
                magicBandReminderDescription = "";
            }
            String magicBandReminderPrimaryButton = this.model.getMagicBandReminderPrimaryButton();
            if (magicBandReminderPrimaryButton == null && ((magicBandReminderView2 = this.view) == null || (activity2 = magicBandReminderView2.getActivity()) == null || (magicBandReminderPrimaryButton = activity2.getString(R.string.remember_magic_band_primary_button)) == null)) {
                magicBandReminderPrimaryButton = "";
            }
            String magicBandSecondaryButton = this.model.getMagicBandSecondaryButton();
            if (magicBandSecondaryButton != null || ((magicBandReminderView = this.view) != null && (activity = magicBandReminderView.getActivity()) != null && (magicBandSecondaryButton = activity.getString(R.string.remember_magic_band_secondary_button)) != null)) {
                str = magicBandSecondaryButton;
            }
            magicBandReminderView5.setInfo(magicBandReminderTitle, magicBandReminderDescription, magicBandReminderPrimaryButton, str, this.model.getMagicBandIconPath());
        }
    }

    public final void onLearnMoreButtonPressed() {
        MagicBandReminderView magicBandReminderView;
        String magicAccessLearnMoreDeeplink = this.model.getMagicAccessLearnMoreDeeplink();
        if (magicAccessLearnMoreDeeplink == null || (magicBandReminderView = this.view) == null) {
            return;
        }
        magicBandReminderView.goToLearnMore(magicAccessLearnMoreDeeplink);
    }

    public final void setView(@NotNull MagicBandReminderView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }
}
