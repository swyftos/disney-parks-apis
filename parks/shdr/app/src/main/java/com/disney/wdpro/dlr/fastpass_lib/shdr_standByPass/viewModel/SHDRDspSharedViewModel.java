package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.H5PartyMemberModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestInfo;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRH5PartyToDSPModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u00101\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u00101\u001a\u00020\u0018J\u000e\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0006J\u0006\u00104\u001a\u00020\rJ\u0006\u00105\u001a\u00020\rJ\u0006\u0010&\u001a\u00020\rJ\u0006\u00106\u001a\u00020\rJ\u0006\u0010,\u001a\u00020\rJ\u0006\u0010/\u001a\u00020\rJ\u000e\u0010\u001d\u001a\u00020\r2\u0006\u00101\u001a\u00020\u001cJ\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u000209R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\nR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\nR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\nR\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\nR\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\nR\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\nR\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\n¨\u0006:"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_currentFragment", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/fragment/app/Fragment;", "currentFragment", "Landroidx/lifecycle/LiveData;", "getCurrentFragment", "()Landroidx/lifecycle/LiveData;", "_linkTicketComplete", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "", "linkTicketComplete", "getLinkTicketComplete", "_linkTicket", "linkTicket", "getLinkTicket", "_navigateToChooseAnExperience", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "navigateToChooseAnExperience", "getNavigateToChooseAnExperience", "_navigateToReviewAndConfirm", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "navigateToReviewAndConfirm", "getNavigateToReviewAndConfirm", "_navigateToExperienceDetail", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "navigateToExperienceDetail", "getNavigateToExperienceDetail", "_editGroup", "editGroup", "getEditGroup", "_changeCategory", "changeCategory", "getChangeCategory", "_navigateToDpa", "navigateToDpa", "getNavigateToDpa", "_backToCreateParty", "backToCreateParty", "getBackToCreateParty", "_navigateToMyPlan", HybridActionConstants.ACTION_NAVIGATION_TO_MY_PLAN, "getNavigateToMyPlan", "_navigateToHomePage", "navigateToHomePage", "getNavigateToHomePage", "arguments", "onFragmentChange", "fragment", "onEditGroup", "onChangeCategory", "onBackToCreateParty", "generateChooseAnExperienceArguments", "h5ToDspModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRH5PartyToDSPModel;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRDspSharedViewModel extends ViewModel {
    private final SingleLiveEvent<Unit> _backToCreateParty;
    private final SingleLiveEvent<Unit> _changeCategory;
    private final MutableLiveData _currentFragment;
    private final SingleLiveEvent<Unit> _editGroup;
    private final SingleLiveEvent<Unit> _linkTicket;
    private final SingleLiveEvent<Unit> _linkTicketComplete;
    private final SingleLiveEvent<SHDRChooseAnExperienceArguments> _navigateToChooseAnExperience;
    private final SingleLiveEvent<Unit> _navigateToDpa;
    private final SingleLiveEvent<SHDRExperienceDetailArguments> _navigateToExperienceDetail;
    private final SingleLiveEvent<Unit> _navigateToHomePage;
    private final SingleLiveEvent<Unit> _navigateToMyPlan;
    private final SingleLiveEvent<SHDRReviewAndConfirmArguments> _navigateToReviewAndConfirm;
    private final LiveData backToCreateParty;
    private final LiveData changeCategory;
    private final LiveData currentFragment;
    private final LiveData editGroup;
    private final LiveData linkTicket;
    private final LiveData linkTicketComplete;
    private final LiveData navigateToChooseAnExperience;
    private final LiveData navigateToDpa;
    private final LiveData navigateToExperienceDetail;
    private final LiveData navigateToHomePage;
    private final LiveData navigateToMyPlan;
    private final LiveData navigateToReviewAndConfirm;

    @Inject
    public SHDRDspSharedViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._currentFragment = mutableLiveData;
        this.currentFragment = mutableLiveData;
        SingleLiveEvent<Unit> singleLiveEvent = new SingleLiveEvent<>();
        this._linkTicketComplete = singleLiveEvent;
        this.linkTicketComplete = singleLiveEvent;
        SingleLiveEvent<Unit> singleLiveEvent2 = new SingleLiveEvent<>();
        this._linkTicket = singleLiveEvent2;
        this.linkTicket = singleLiveEvent2;
        SingleLiveEvent<SHDRChooseAnExperienceArguments> singleLiveEvent3 = new SingleLiveEvent<>();
        this._navigateToChooseAnExperience = singleLiveEvent3;
        this.navigateToChooseAnExperience = singleLiveEvent3;
        SingleLiveEvent<SHDRReviewAndConfirmArguments> singleLiveEvent4 = new SingleLiveEvent<>();
        this._navigateToReviewAndConfirm = singleLiveEvent4;
        this.navigateToReviewAndConfirm = singleLiveEvent4;
        SingleLiveEvent<SHDRExperienceDetailArguments> singleLiveEvent5 = new SingleLiveEvent<>();
        this._navigateToExperienceDetail = singleLiveEvent5;
        this.navigateToExperienceDetail = singleLiveEvent5;
        SingleLiveEvent<Unit> singleLiveEvent6 = new SingleLiveEvent<>();
        this._editGroup = singleLiveEvent6;
        this.editGroup = singleLiveEvent6;
        SingleLiveEvent<Unit> singleLiveEvent7 = new SingleLiveEvent<>();
        this._changeCategory = singleLiveEvent7;
        this.changeCategory = singleLiveEvent7;
        SingleLiveEvent<Unit> singleLiveEvent8 = new SingleLiveEvent<>();
        this._navigateToDpa = singleLiveEvent8;
        this.navigateToDpa = singleLiveEvent8;
        SingleLiveEvent<Unit> singleLiveEvent9 = new SingleLiveEvent<>();
        this._backToCreateParty = singleLiveEvent9;
        this.backToCreateParty = singleLiveEvent9;
        SingleLiveEvent<Unit> singleLiveEvent10 = new SingleLiveEvent<>();
        this._navigateToMyPlan = singleLiveEvent10;
        this.navigateToMyPlan = singleLiveEvent10;
        SingleLiveEvent<Unit> singleLiveEvent11 = new SingleLiveEvent<>();
        this._navigateToHomePage = singleLiveEvent11;
        this.navigateToHomePage = singleLiveEvent11;
    }

    public final SHDRChooseAnExperienceArguments generateChooseAnExperienceArguments(SHDRH5PartyToDSPModel h5ToDspModel) {
        Intrinsics.checkNotNullParameter(h5ToDspModel, "h5ToDspModel");
        List<H5PartyMemberModel> member = h5ToDspModel.getMember();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(member, 10));
        for (H5PartyMemberModel h5PartyMemberModel : member) {
            String originalVisualId = h5PartyMemberModel.getOriginalVisualId();
            String imageUrl = h5PartyMemberModel.getImageUrl();
            String guestName = h5PartyMemberModel.getGuestName();
            boolean z = !h5PartyMemberModel.isAP();
            String name = h5PartyMemberModel.getName();
            if (name == null) {
                name = h5PartyMemberModel.getNameEn();
            }
            arrayList.add(new SHDRGuestInfo(originalVisualId, imageUrl, guestName, name, z));
        }
        return new SHDRChooseAnExperienceArguments(h5ToDspModel.getCategoryCode(), arrayList, h5ToDspModel.getSbpFacilitySequence());
    }

    public final LiveData getBackToCreateParty() {
        return this.backToCreateParty;
    }

    public final LiveData getChangeCategory() {
        return this.changeCategory;
    }

    public final LiveData getCurrentFragment() {
        return this.currentFragment;
    }

    public final LiveData getEditGroup() {
        return this.editGroup;
    }

    public final LiveData getLinkTicket() {
        return this.linkTicket;
    }

    public final LiveData getLinkTicketComplete() {
        return this.linkTicketComplete;
    }

    public final LiveData getNavigateToChooseAnExperience() {
        return this.navigateToChooseAnExperience;
    }

    public final LiveData getNavigateToDpa() {
        return this.navigateToDpa;
    }

    public final LiveData getNavigateToExperienceDetail() {
        return this.navigateToExperienceDetail;
    }

    public final LiveData getNavigateToHomePage() {
        return this.navigateToHomePage;
    }

    public final LiveData getNavigateToMyPlan() {
        return this.navigateToMyPlan;
    }

    public final LiveData getNavigateToReviewAndConfirm() {
        return this.navigateToReviewAndConfirm;
    }

    public final void linkTicket() {
        this._linkTicket.setValue(Unit.INSTANCE);
    }

    public final void navigateToChooseAnExperience(SHDRChooseAnExperienceArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this._navigateToChooseAnExperience.setValue(arguments);
    }

    public final void navigateToDpa() {
        this._navigateToDpa.setValue(Unit.INSTANCE);
    }

    public final void navigateToExperienceDetail(SHDRExperienceDetailArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this._navigateToExperienceDetail.setValue(arguments);
    }

    public final void navigateToHomePage() {
        this._navigateToHomePage.setValue(Unit.INSTANCE);
    }

    public final void navigateToMyPlan() {
        this._navigateToMyPlan.setValue(Unit.INSTANCE);
    }

    public final void navigateToReviewAndConfirm(SHDRReviewAndConfirmArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this._navigateToReviewAndConfirm.setValue(arguments);
    }

    public final void onBackToCreateParty() {
        this._backToCreateParty.setValue(Unit.INSTANCE);
    }

    public final void onChangeCategory() {
        this._changeCategory.setValue(Unit.INSTANCE);
    }

    public final void onEditGroup() {
        this._editGroup.setValue(Unit.INSTANCE);
    }

    public final void onFragmentChange(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this._currentFragment.setValue(fragment);
    }
}
