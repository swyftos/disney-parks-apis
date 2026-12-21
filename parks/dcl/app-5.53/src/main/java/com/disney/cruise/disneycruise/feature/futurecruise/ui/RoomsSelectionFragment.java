package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestOptions;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.RefreshableFragment;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.onboard.content.data.model.BookingRoomsSelection;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.widget.AnimatedButton;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: RoomsSelectionFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010#\u001a\u00020\u000fH\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u000fH\u0016J\b\u0010(\u001a\u00020\u000fH\u0016J\u0012\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\b\u0010.\u001a\u00020\u000fH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/RoomsSelectionFragment;", "Lcom/disney/cruise/disneycruise/fragments/RefreshableFragment;", "<init>", "()V", "listener", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/RoomsSelectionFragment$OnRoomSelectionListener;", "bookingFlowViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "bookingRoomsSelectionObserver", "Landroidx/lifecycle/Observer;", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingRoomsSelection;", "oneStateRoomButton", "Lcom/go/disney/disneycruise/widget/AnimatedButton;", "twoStateRoomButton", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "booking_flow_title", "Landroid/widget/TextView;", "booking_flow_image", "Landroid/widget/ImageView;", "booking_flow_info_link", "Landroid/widget/Button;", "booking_flow_subtitle", "booking_steps_text_view", "booking_flow_staterooms_label", "onViewCreated", "view", "onResume", "onAttach", "context", "Landroid/content/Context;", "onDestroyView", "onDestroy", "putRoomSelectionData", "bookingRoomsSelection", "setImage", "imageUrl", "", "trackState", "Companion", "OnRoomSelectionListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RoomsSelectionFragment extends RefreshableFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BookingFlowViewModel bookingFlowViewModel;
    private final Observer<BookingRoomsSelection> bookingRoomsSelectionObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.RoomsSelectionFragment$$ExternalSyntheticLambda0
        public final void onChanged(Object obj) {
            RoomsSelectionFragment.bookingRoomsSelectionObserver$lambda$0(this.f$0, (BookingRoomsSelection) obj);
        }
    };
    private ImageView booking_flow_image;
    private Button booking_flow_info_link;
    private TextView booking_flow_staterooms_label;
    private TextView booking_flow_subtitle;
    private TextView booking_flow_title;
    private TextView booking_steps_text_view;
    private OnRoomSelectionListener listener;
    private AnimatedButton oneStateRoomButton;
    private AnimatedButton twoStateRoomButton;

    /* JADX INFO: compiled from: RoomsSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/RoomsSelectionFragment$OnRoomSelectionListener;", "", "finishRoomSelection", "", "onWhatIsLinkClicked", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnRoomSelectionListener {
        void finishRoomSelection();

        void onWhatIsLinkClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bookingRoomsSelectionObserver$lambda$0(RoomsSelectionFragment roomsSelectionFragment, BookingRoomsSelection bookingRoomsSelection) {
        Intrinsics.checkNotNullParameter(bookingRoomsSelection, "bookingRoomsSelection");
        roomsSelectionFragment.putRoomSelectionData(bookingRoomsSelection);
        DclStackActivityType dclStackActivityType = ((DclFragment) roomsSelectionFragment).stackListener;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s, %s", Arrays.copyOf(new Object[]{roomsSelectionFragment.getString(R$string.new_future_cruise_next_cruise), bookingRoomsSelection.getCurrentStep()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dclStackActivityType.setTitleAccessibility(str);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PlaceholderBookingFlowActivity placeholderBookingFlowActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(placeholderBookingFlowActivityRequireActivity, "null cannot be cast to non-null type com.disney.cruise.disneycruise.feature.futurecruise.ui.PlaceholderBookingFlowActivity");
        this.bookingFlowViewModel = (BookingFlowViewModel) ViewModelProviders.of(requireActivity(), placeholderBookingFlowActivityRequireActivity.getBookingFlowViewModelFactory()).get(BookingFlowViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LifecycleRegistry lifecycle = getLifecycle();
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        return inflater.inflate(R$layout.fragment_booking_rooms_selection, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleRegistry lifecycle = getLifecycle();
        AnimatedButton animatedButton = null;
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.booking_steps_text_view = (TextView) view.findViewById(R$id.booking_steps_text_view);
        this.booking_flow_title = (TextView) view.findViewById(R$id.booking_flow_title);
        this.booking_flow_subtitle = (TextView) view.findViewById(R$id.booking_flow_subtitle);
        this.booking_flow_info_link = (Button) view.findViewById(R$id.booking_flow_info_link);
        this.booking_flow_image = (ImageView) view.findViewById(R$id.booking_flow_image);
        this.booking_flow_staterooms_label = (TextView) view.findViewById(R$id.booking_flow_staterooms_label);
        DclStackActivityType dclStackActivityType = ((DclFragment) this).stackListener;
        String string = getString(R$string.new_future_cruise_next_cruise);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dclStackActivityType.updateTitle(string);
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.getRoomsSelectionInfo().observe(this, this.bookingRoomsSelectionObserver);
        this.oneStateRoomButton = view.findViewById(R$id.booking_flow_one_stateroom_button);
        this.twoStateRoomButton = view.findViewById(R$id.booking_flow_two_staterooms_button);
        AnimatedButton animatedButton2 = this.oneStateRoomButton;
        if (animatedButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneStateRoomButton");
            animatedButton2 = null;
        }
        animatedButton2.setOnAnimationCompletedListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.RoomsSelectionFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RoomsSelectionFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        AnimatedButton animatedButton3 = this.twoStateRoomButton;
        if (animatedButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("twoStateRoomButton");
        } else {
            animatedButton = animatedButton3;
        }
        animatedButton.setOnAnimationCompletedListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.RoomsSelectionFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RoomsSelectionFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        Button button = this.booking_flow_info_link;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.RoomsSelectionFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RoomsSelectionFragment.onViewCreated$lambda$3(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(RoomsSelectionFragment roomsSelectionFragment, View view) {
        BookingFlowViewModel bookingFlowViewModel = roomsSelectionFragment.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.setNumberOfRooms(1);
        BookingFlowViewModel bookingFlowViewModel3 = roomsSelectionFragment.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel3 = null;
        }
        bookingFlowViewModel3.trackOneStateRoom();
        BookingFlowViewModel bookingFlowViewModel4 = roomsSelectionFragment.bookingFlowViewModel;
        if (bookingFlowViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel4;
        }
        bookingFlowViewModel2.validateDepositPaymentData();
        OnRoomSelectionListener onRoomSelectionListener = roomsSelectionFragment.listener;
        if (onRoomSelectionListener != null) {
            onRoomSelectionListener.finishRoomSelection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(RoomsSelectionFragment roomsSelectionFragment, View view) {
        BookingFlowViewModel bookingFlowViewModel = roomsSelectionFragment.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.setNumberOfRooms(2);
        BookingFlowViewModel bookingFlowViewModel3 = roomsSelectionFragment.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel3 = null;
        }
        bookingFlowViewModel3.trackTwoStateRooms();
        BookingFlowViewModel bookingFlowViewModel4 = roomsSelectionFragment.bookingFlowViewModel;
        if (bookingFlowViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel4;
        }
        bookingFlowViewModel2.validateDepositPaymentData();
        OnRoomSelectionListener onRoomSelectionListener = roomsSelectionFragment.listener;
        if (onRoomSelectionListener != null) {
            onRoomSelectionListener.finishRoomSelection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(RoomsSelectionFragment roomsSelectionFragment, View view) {
        BookingFlowViewModel bookingFlowViewModel = roomsSelectionFragment.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackWhatIsFutureCruise();
        OnRoomSelectionListener onRoomSelectionListener = roomsSelectionFragment.listener;
        if (onRoomSelectionListener != null) {
            onRoomSelectionListener.onWhatIsLinkClicked();
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        super.onResume();
        AnimatedButton animatedButton = this.oneStateRoomButton;
        AnimatedButton animatedButton2 = null;
        if (animatedButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneStateRoomButton");
            animatedButton = null;
        }
        animatedButton.resetState();
        AnimatedButton animatedButton3 = this.twoStateRoomButton;
        if (animatedButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("twoStateRoomButton");
        } else {
            animatedButton2 = animatedButton3;
        }
        animatedButton2.resetState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (!(context instanceof OnRoomSelectionListener)) {
            throw new RuntimeException(context + " must implement OnRoomSelectionListener");
        }
        this.listener = (OnRoomSelectionListener) context;
        if (context instanceof DclStackActivityType) {
            return;
        }
        throw new RuntimeException(context + " Stack fragments need to implement DclStackActivityType");
    }

    public void onDestroyView() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroyView();
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.getRoomsSelectionInfo().removeObserver(this.bookingRoomsSelectionObserver);
    }

    public void onDestroy() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroy();
        LifecycleRegistry lifecycle = getLifecycle();
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    private final void putRoomSelectionData(BookingRoomsSelection bookingRoomsSelection) {
        TextView textView = this.booking_steps_text_view;
        if (textView != null) {
            textView.setText(bookingRoomsSelection != null ? bookingRoomsSelection.getCurrentStep() : null);
        }
        TextView textView2 = this.booking_flow_title;
        if (textView2 != null) {
            textView2.setText(bookingRoomsSelection != null ? bookingRoomsSelection.getTitle() : null);
        }
        TextView textView3 = this.booking_flow_subtitle;
        if (textView3 != null) {
            textView3.setText(bookingRoomsSelection != null ? bookingRoomsSelection.getSubtitle() : null);
        }
        Button button = this.booking_flow_info_link;
        if (button != null) {
            button.setText(bookingRoomsSelection != null ? bookingRoomsSelection.getWhatIsLink() : null);
        }
        TextView textView4 = this.booking_flow_staterooms_label;
        if (textView4 != null) {
            textView4.setText(bookingRoomsSelection != null ? bookingRoomsSelection.getSelectRoomTitle() : null);
        }
        AnimatedButton animatedButton = this.oneStateRoomButton;
        if (animatedButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneStateRoomButton");
            animatedButton = null;
        }
        animatedButton.setTitle(bookingRoomsSelection != null ? bookingRoomsSelection.getOneRoomCta() : null);
        AnimatedButton animatedButton2 = this.twoStateRoomButton;
        if (animatedButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("twoStateRoomButton");
            animatedButton2 = null;
        }
        animatedButton2.setTitle(bookingRoomsSelection != null ? bookingRoomsSelection.getTwoRoomsCta() : null);
        setImage(bookingRoomsSelection != null ? bookingRoomsSelection.getImageUrl() : null);
    }

    private final void setImage(String imageUrl) {
        RequestOptions requestOptionsCenterCrop = new RequestOptions().placeholder(ResourceUtils.getColorFromThemeAttribute(getContext(), R.attr.imagesPlaceholderColor)).centerCrop();
        Intrinsics.checkNotNullExpressionValue(requestOptionsCenterCrop, "centerCrop(...)");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with((Fragment) this).setDefaultRequestOptions(requestOptionsCenterCrop).load(imageUrl);
        ImageView imageView = this.booking_flow_image;
        Intrinsics.checkNotNull(imageView);
        requestBuilderLoad.into(imageView);
    }

    protected void trackState() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackRoomsSelectionState();
    }

    /* JADX INFO: compiled from: RoomsSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/RoomsSelectionFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/RoomsSelectionFragment;", "bundle", "Landroid/os/Bundle;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RoomsSelectionFragment newInstance(Bundle bundle) {
            RoomsSelectionFragment roomsSelectionFragment = new RoomsSelectionFragment();
            roomsSelectionFragment.setArguments(bundle);
            return roomsSelectionFragment;
        }
    }
}
