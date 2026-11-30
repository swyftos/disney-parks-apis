package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.mvp.model.EditRequestsModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0012J\u0012\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0012J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0012J&\u0010\u0011\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0016J+\u0010\u0016\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J6\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001b2\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u001b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010 \u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditRequestsPresenter;", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditRequestsModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditRequestsModel;)V", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditRequestsView;", "setView", "", "loadData", "initComponents", "setFirstRequest", "firstRequest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "setSecondRequest", "secondRequest", "setRoomLocationRequests", "selectedEntry", "setPickerValues", "firstSelectedEntry", "secondSelectedEntry", "saveSelectedRequests", "roomReadyOverLocation", "", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Ljava/lang/Boolean;)V", "updatedContent", "", "accommodationProfiles", "trackRoomLocationRequestsBackButton", "trackRoomLocationRequestsDismissButton", "trackRoomLocationRequestsPrioritizeButton", "trackRoomLocationRequestsListButton", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditRequestsPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditRequestsPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditRequestsPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public class EditRequestsPresenter {
    public static final int $stable = 8;

    @NotNull
    private EditRequestsModel model;

    @Nullable
    private EditRequestsView view;

    @Inject
    public EditRequestsPresenter(@NotNull EditRequestsModel editRequestsModel) {
        Intrinsics.checkNotNullParameter(editRequestsModel, MMEConstants.ML_MODEL);
        this.model = editRequestsModel;
    }

    private void initComponents() {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            Activity activity = editRequestsView.getActivity();
            AccommodationProfile firstRequestSelected = this.model.getFirstRequestSelected(activity);
            AccommodationProfile secondRequestSelected = this.model.getSecondRequestSelected(activity);
            editRequestsView.updatePickersContent();
            setFirstRequest(firstRequestSelected);
            setSecondRequest(secondRequestSelected);
            editRequestsView.setTitleAndContentDescription();
            editRequestsView.setContentInfo();
            editRequestsView.setRoomReadyOverLocation();
            editRequestsView.updatePickersContent();
        }
    }

    private void setFirstRequest(AccommodationProfile firstRequest) {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            editRequestsView.setFirstRequest(firstRequest);
        }
    }

    private void setSecondRequest(AccommodationProfile secondRequest) {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            editRequestsView.setSecondRequest(secondRequest);
        }
    }

    public void loadData() {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            editRequestsView.setViewModel(this.model.getRequestViewModel(editRequestsView.getActivity()));
            initComponents();
            this.model.trackStateRoomLocationRequestsScreen(editRequestsView.getActivity());
        }
    }

    public void saveSelectedRequests(@Nullable AccommodationProfile firstRequest, @Nullable AccommodationProfile secondRequest, @Nullable Boolean roomReadyOverLocation) {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            this.model.saveSelectedRequests(editRequestsView.getActivity(), firstRequest, secondRequest, roomReadyOverLocation);
            this.model.trackRoomLocationRequestsContinueButton(editRequestsView.getActivity());
            editRequestsView.goBack();
        }
    }

    public void setPickerValues(@Nullable AccommodationProfile firstSelectedEntry, @Nullable AccommodationProfile secondSelectedEntry) {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            if (firstSelectedEntry != null && firstSelectedEntry.isNoneField()) {
                editRequestsView.clearFirstRequest();
            } else if (secondSelectedEntry == null || !secondSelectedEntry.isNoneField()) {
                editRequestsView.updatePickersContent();
            } else {
                editRequestsView.clearSecondRequest();
            }
        }
    }

    public void setRoomLocationRequests(@Nullable AccommodationProfile firstRequest, @Nullable AccommodationProfile secondRequest, @Nullable AccommodationProfile selectedEntry) {
        if (this.view != null) {
            trackRoomLocationRequestsListButton(selectedEntry);
            setPickerValues(firstRequest, secondRequest);
        }
    }

    public void setView(@Nullable EditRequestsView view) {
        this.view = view;
    }

    public void trackRoomLocationRequestsBackButton() {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            this.model.trackRoomLocationRequestsBackButton(editRequestsView.getActivity());
        }
    }

    public void trackRoomLocationRequestsDismissButton() {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            this.model.trackRoomLocationRequestsDismissButton(editRequestsView.getActivity());
        }
    }

    public void trackRoomLocationRequestsListButton(@Nullable AccommodationProfile selectedEntry) {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            if (selectedEntry == null) {
                this.model.trackRoomLocationRequestsListButton(false, editRequestsView.getActivity());
            } else {
                if (selectedEntry.isNoneField()) {
                    return;
                }
                this.model.trackRoomLocationRequestsListButton(true, editRequestsView.getActivity());
            }
        }
    }

    public void trackRoomLocationRequestsPrioritizeButton(boolean roomReadyOverLocation) {
        EditRequestsView editRequestsView = this.view;
        if (editRequestsView != null) {
            this.model.trackRoomLocationRequestsPrioritizeButton(roomReadyOverLocation, editRequestsView.getActivity());
        }
    }

    @NotNull
    public List<AccommodationProfile> updatedContent(@Nullable List<? extends AccommodationProfile> accommodationProfiles, @Nullable AccommodationProfile firstRequest, @Nullable AccommodationProfile secondRequest) {
        ArrayList arrayList = new ArrayList();
        AccommodationProfile accommodationProfile = new AccommodationProfile(0L, null, null, null, false, 31, null);
        accommodationProfile.setNoneField();
        arrayList.add(accommodationProfile);
        if (accommodationProfiles != null) {
            arrayList.addAll(accommodationProfiles);
        }
        if (firstRequest != null) {
            arrayList.remove(firstRequest);
        }
        if (secondRequest != null) {
            arrayList.remove(secondRequest);
        }
        return arrayList;
    }
}
