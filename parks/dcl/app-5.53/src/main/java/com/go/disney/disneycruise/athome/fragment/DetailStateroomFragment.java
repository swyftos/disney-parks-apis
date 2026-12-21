package com.go.disney.disneycruise.athome.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.DetailStateroomAdapter;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DetailStateroomFragment extends AtHomeBaseFragment {
    private LinearLayout actionModifyStateroom;
    private TextView cabinCategory;
    private RelativeLayout confirmation;
    private TextView confirmationNo;
    private TextView deck;
    private DetailStateroomInteractionListener detailStateroomInteractionListener;
    private View dividerView;
    private ConstraintLayout fadeLayout;
    private LinearLayout findDeckPlan;
    private TextView guestCount;
    private LinearLayoutManager layoutManager;
    private LinearLayout modifyStateroom;
    private NestedScrollView nestedScrollView;
    private List<ResProfile> profiles;
    private RecyclerView recyclerView;
    private Item selectedItem;
    private ImageView shipImage;
    private RelativeLayout stateroomDetails;
    private TextView stateroomName;
    private TextView stateroomNo;
    private int stateroomNoYpos;

    public interface DetailStateroomInteractionListener {
        void onDeckPlanClick(Item item);

        void onModifyStateRoomClick(Item item);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static DetailStateroomFragment newInstance(Item item, List<ResProfile> profiles) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.SELECTED_ITEM, item);
        bundle.putSerializable(Constants.USER_PROFILE, new ArrayList(profiles));
        DetailStateroomFragment detailStateroomFragment = new DetailStateroomFragment();
        detailStateroomFragment.setArguments(bundle);
        return detailStateroomFragment;
    }

    public void setListener(DetailStateroomInteractionListener detailStateroomInteractionListener) {
        this.detailStateroomInteractionListener = detailStateroomInteractionListener;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.detail_stateroom_layout, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        if (getArguments() != null) {
            this.selectedItem = (Item) getArguments().getSerializable(Constants.SELECTED_ITEM);
            this.profiles = (ArrayList) getArguments().getSerializable(Constants.USER_PROFILE);
        }
        setDetailsData();
        getStateroomNumberPosition();
        getReservationViewModel().getCurrentReservationData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$0((Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(Pair pair) {
        if (pair == null) {
            requireActivity().navigateBackToReservationList();
            return;
        }
        this.selectedItem = (Item) pair.getFirst();
        this.profiles = (List) pair.getSecond();
        refreshUi();
    }

    private void initView(View view) {
        this.shipImage = (ImageView) view.findViewById(R.id.ship_imageview);
        this.fadeLayout = view.findViewById(R.id.fade_layout);
        this.dividerView = view.findViewById(R.id.view);
        this.actionModifyStateroom = (LinearLayout) view.findViewById(R.id.action_modify_stateroom);
        this.modifyStateroom = (LinearLayout) view.findViewById(R.id.mofify_sateroom);
        this.findDeckPlan = (LinearLayout) view.findViewById(R.id.find_deck_plan);
        this.stateroomNo = (TextView) view.findViewById(R.id.stateroom_no);
        this.confirmationNo = (TextView) view.findViewById(R.id.confirmation_data);
        this.stateroomName = (TextView) view.findViewById(R.id.stateroom_name);
        this.cabinCategory = (TextView) view.findViewById(R.id.cabin_category);
        this.deck = (TextView) view.findViewById(R.id.deck);
        this.guestCount = (TextView) view.findViewById(R.id.guests_count);
        this.recyclerView = view.findViewById(R.id.guests_list);
        this.confirmation = (RelativeLayout) view.findViewById(R.id.confirmation);
        this.stateroomDetails = (RelativeLayout) view.findViewById(R.id.stateroom_details);
        this.layoutManager = new LinearLayoutManager(getActivity(), 0, false);
        NestedScrollView nestedScrollViewFindViewById = view.findViewById(R.id.stateroom_guest_scrollview);
        this.nestedScrollView = nestedScrollViewFindViewById;
        nestedScrollViewFindViewById.setSmoothScrollingEnabled(true);
        this.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment$$ExternalSyntheticLambda3
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                this.f$0.lambda$initView$1(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        if (i2 < i4) {
            fedInOutView(i2);
        }
        if (i2 > i4) {
            fedInOutView(i4);
        }
    }

    private void fedInOutView(int scrollPosition) {
        float fPxToDp = (this.stateroomNoYpos - 53) - Utils.pxToDp(scrollPosition);
        if (fPxToDp <= 120.0f) {
            this.fadeLayout.setAlpha(1.0f - ((120.0f - fPxToDp) / 120.0f));
        } else {
            this.fadeLayout.setAlpha(1.0f);
        }
    }

    private void setRecyclerView() {
        this.recyclerView.setLayoutManager(this.layoutManager);
        this.recyclerView.setNestedScrollingEnabled(false);
        DetailStateroomAdapter detailStateroomAdapter = new DetailStateroomAdapter(this.profiles);
        detailStateroomAdapter.setItems(this.profiles.size());
        this.recyclerView.setAdapter(detailStateroomAdapter);
    }

    @SuppressLint({"StringFormatInvalid"})
    private void setDetailsData() {
        setShipImage();
        this.stateroomNo.setText(getString(R.string.stateroom_text, new Object[]{this.selectedItem.getItemStateroom().getNumber()}));
        this.confirmationNo.setText(this.selectedItem.getConfirmationNumber());
        this.stateroomName.setText(this.selectedItem.getItemStateroom().getName());
        this.cabinCategory.setText(getString(R.string.stateroom_category, new Object[]{this.selectedItem.getItemStateroom().getCabinCategory()}));
        if (TextUtils.isEmpty(this.selectedItem.getItemStateroom().getDeck()) || TextUtils.isEmpty(this.selectedItem.getItemStateroom().getLocation())) {
            this.deck.setVisibility(8);
        } else {
            this.deck.setVisibility(0);
            this.deck.setText(getString(R.string.stateroom_deck, new Object[]{this.selectedItem.getItemStateroom().getDeck(), this.selectedItem.getItemStateroom().getLocation()}));
        }
        this.findDeckPlan.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setDetailsData$2(view);
            }
        });
        if (this.selectedItem.getItemStateroom().isModifiable()) {
            this.modifyStateroom.setVisibility(0);
            this.dividerView.setVisibility(0);
            this.actionModifyStateroom.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$setDetailsData$3(view);
                }
            });
        } else {
            this.modifyStateroom.setVisibility(8);
            this.dividerView.setVisibility(8);
        }
        if (this.profiles.size() == 1) {
            this.guestCount.setText(getString(R.string.stateroom_detail_guest_single_count));
            this.guestCount.setContentDescription(getString(R.string.accessibility_guest_count_one, new Object[]{Integer.valueOf(this.profiles.size())}));
        } else {
            this.guestCount.setText(getString(R.string.stateroom_detail_guest_count, new Object[]{Integer.valueOf(this.profiles.size())}));
            this.guestCount.setContentDescription(getString(R.string.accessibility_guest_count, new Object[]{Integer.valueOf(this.profiles.size())}));
        }
        setStateRoomContentDescription();
        setRecyclerView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDetailsData$2(View view) {
        DetailStateroomInteractionListener detailStateroomInteractionListener = this.detailStateroomInteractionListener;
        if (detailStateroomInteractionListener != null) {
            detailStateroomInteractionListener.onDeckPlanClick(this.selectedItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDetailsData$3(View view) {
        DetailStateroomInteractionListener detailStateroomInteractionListener = this.detailStateroomInteractionListener;
        if (detailStateroomInteractionListener != null) {
            detailStateroomInteractionListener.onModifyStateRoomClick(this.selectedItem);
        }
    }

    private void setStateRoomContentDescription() {
        this.stateroomNo.setContentDescription(getString(R.string.stateroom_text, new Object[]{this.selectedItem.getItemStateroom().getNumber()}));
        this.findDeckPlan.setContentDescription(getString(R.string.accessibility_find_deck_plan));
        this.modifyStateroom.setContentDescription(getString(R.string.accessibility_modify_stateroom));
        this.confirmation.setContentDescription(getString(R.string.accessibility_confirmation, new Object[]{this.selectedItem.getConfirmationNumber().replace("", " ")}));
        this.stateroomDetails.setContentDescription(getString(R.string.accessibility_stateroom_details, new Object[]{this.selectedItem.getItemStateroom().getName(), this.selectedItem.getItemStateroom().getCabinCategory(), this.selectedItem.getItemStateroom().getDeck(), this.selectedItem.getItemStateroom().getLocation()}));
    }

    private void getStateroomNumberPosition() {
        this.stateroomNo.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int[] iArr = new int[2];
                DetailStateroomFragment.this.stateroomNo.getLocationOnScreen(iArr);
                DetailStateroomFragment.this.stateroomNoYpos = Utils.pxToDp(iArr[1]);
                DetailStateroomFragment.this.stateroomNo.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private void setShipImage() {
        final String name = this.selectedItem.getSailingAsset().getResShip().getName();
        final String transcodeTemplate = TextUtils.isEmpty(this.selectedItem.getItemStateroom().getMedias().getStateroomDetailHeroMedia().getTranscodeTemplate()) ? null : this.selectedItem.getItemStateroom().getMedias().getStateroomDetailHeroMedia().getTranscodeTemplate();
        final int deviceWidth = Utils.getDeviceWidth();
        this.shipImage.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                String strReplace;
                DetailStateroomFragment.this.shipImage.getViewTreeObserver().removeOnPreDrawListener(this);
                int height = DetailStateroomFragment.this.shipImage.getHeight();
                String str = transcodeTemplate;
                if (str != null) {
                    strReplace = str.replace("{width}/{height}", deviceWidth + "/" + height);
                } else {
                    strReplace = null;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_MAGIC)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.magic_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_WONDER)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.wonder_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_FANTASY)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.fantasy_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_WISH)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.wish_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_TREASURE)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.treasure_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_ADVENTURE)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.adventure_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                if (name.equalsIgnoreCase(Constants.DISNEY_DESTINY)) {
                    Picasso.get().load(strReplace).placeholder(R$drawable.destiny_placeholder).into(DetailStateroomFragment.this.shipImage);
                    return true;
                }
                Picasso.get().load(strReplace).placeholder(R$drawable.dream_placeholder).into(DetailStateroomFragment.this.shipImage);
                return true;
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().trackState(AnalyticsConstants.STATEROOM_DETAIL_STATE);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void restoreViewsState() {
        this.nestedScrollView.fullScroll(Constants.DEFAULT_CARD_HEIGHT);
        this.nestedScrollView.smoothScrollTo(0, 0);
        this.recyclerView.scrollToPosition(0);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        getReservationViewModel().loadReservationData(this.selectedItem.getId());
    }

    private void refreshUi() {
        setDetailsData();
        getStateroomNumberPosition();
        if (getArguments() != null) {
            getArguments().putSerializable(Constants.SELECTED_ITEM, this.selectedItem);
            getArguments().putSerializable(Constants.USER_PROFILE, new ArrayList(this.profiles));
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onErrorWithRetry(String title, String msg) {
        showErrorBannerWithRetry(getView(), getString(R.string.error_body_reservation_list), getString(R.string.error_title_reservation_list));
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        makeReservationsApiCall();
    }
}
