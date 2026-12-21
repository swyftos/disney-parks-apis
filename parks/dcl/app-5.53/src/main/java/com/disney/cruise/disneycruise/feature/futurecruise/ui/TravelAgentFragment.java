package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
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
import com.go.disney.disneycruise.onboard.content.data.model.BookingTravelAgent;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.widget.AnimatedButton;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TravelAgentFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010%\u001a\u00020\u0017H\u0016J\b\u0010&\u001a\u00020\u0017H\u0016J\u0012\u0010'\u001a\u00020\u00172\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010(\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\b\u0010+\u001a\u00020\u0017H\u0002J\b\u0010,\u001a\u00020\u0017H\u0016J\b\u0010-\u001a\u00020\u0017H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/TravelAgentFragment;", "Lcom/disney/cruise/disneycruise/fragments/RefreshableFragment;", "<init>", "()V", "bookingFlowViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "listener", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/TravelAgentFragment$OnTravelAgentListener;", "bookingTravelAgent", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingTravelAgent;", "travelAgentObserver", "Landroidx/lifecycle/Observer;", "travel_agent_confirm_button", "Lcom/go/disney/disneycruise/widget/AnimatedButton;", "travel_agent_cancel_button", "travel_agent_steps_text_view", "Landroid/widget/TextView;", "travel_agent_subtitle", "travel_agent_question", "travel_agent_image", "Landroid/widget/ImageView;", "travel_agent_title", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "onDestroy", "putEmailScreenData", "setImage", "imageUrl", "", "showConfirmationDialog", "onResume", "trackState", "Companion", "OnTravelAgentListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TravelAgentFragment extends RefreshableFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BookingFlowViewModel bookingFlowViewModel;
    private BookingTravelAgent bookingTravelAgent;
    private OnTravelAgentListener listener;
    private final Observer<BookingTravelAgent> travelAgentObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment$$ExternalSyntheticLambda2
        public final void onChanged(Object obj) {
            TravelAgentFragment.travelAgentObserver$lambda$0(this.f$0, (BookingTravelAgent) obj);
        }
    };
    private AnimatedButton travel_agent_cancel_button;
    private AnimatedButton travel_agent_confirm_button;
    private ImageView travel_agent_image;
    private TextView travel_agent_question;
    private TextView travel_agent_steps_text_view;
    private TextView travel_agent_subtitle;
    private TextView travel_agent_title;

    /* JADX INFO: compiled from: TravelAgentFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/TravelAgentFragment$OnTravelAgentListener;", "", "onConfirmButtonClicked", "", "onCancelButtonClicked", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnTravelAgentListener {
        void onCancelButtonClicked();

        void onConfirmButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void travelAgentObserver$lambda$0(TravelAgentFragment travelAgentFragment, BookingTravelAgent bookingTravelAgent) {
        Intrinsics.checkNotNullParameter(bookingTravelAgent, "bookingTravelAgent");
        travelAgentFragment.bookingTravelAgent = bookingTravelAgent;
        travelAgentFragment.putEmailScreenData(bookingTravelAgent);
        DclStackActivityType dclStackActivityType = ((DclFragment) travelAgentFragment).stackListener;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s, %s", Arrays.copyOf(new Object[]{travelAgentFragment.getString(R$string.new_future_cruise_next_cruise), bookingTravelAgent.getCurrentStep()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dclStackActivityType.setTitleAccessibility(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (!(context instanceof OnTravelAgentListener)) {
            throw new RuntimeException(context + " must implement OnTravelAgentListener");
        }
        this.listener = (OnTravelAgentListener) context;
        if (context instanceof DclStackActivityType) {
            return;
        }
        throw new RuntimeException(context + " Stack fragments need to implement DclStackActivityType");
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
        return inflater.inflate(R$layout.fragment_booking_travel_agent, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleRegistry lifecycle = getLifecycle();
        BookingFlowViewModel bookingFlowViewModel = null;
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.travel_agent_steps_text_view = (TextView) view.findViewById(R$id.travel_agent_steps_text_view);
        this.travel_agent_confirm_button = view.findViewById(R$id.travel_agent_confirm_button);
        this.travel_agent_cancel_button = view.findViewById(R$id.travel_agent_cancel_button);
        this.travel_agent_subtitle = (TextView) view.findViewById(R$id.travel_agent_subtitle);
        this.travel_agent_question = (TextView) view.findViewById(R$id.travel_agent_question);
        this.travel_agent_image = (ImageView) view.findViewById(R$id.travel_agent_image);
        this.travel_agent_title = (TextView) view.findViewById(R$id.travel_agent_title);
        DclStackActivityType dclStackActivityType = ((DclFragment) this).stackListener;
        String string = getString(R$string.new_future_cruise_next_cruise);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dclStackActivityType.updateTitle(string);
        BookingFlowViewModel bookingFlowViewModel2 = this.bookingFlowViewModel;
        if (bookingFlowViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel = bookingFlowViewModel2;
        }
        bookingFlowViewModel.getTravelAgentInfo().observe(this, this.travelAgentObserver);
        AnimatedButton animatedButton = this.travel_agent_confirm_button;
        if (animatedButton != null) {
            animatedButton.setOnAnimationCompletedListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TravelAgentFragment.onViewCreated$lambda$1(this.f$0, view2);
                }
            });
        }
        AnimatedButton animatedButton2 = this.travel_agent_cancel_button;
        if (animatedButton2 != null) {
            animatedButton2.setOnAnimationCompletedListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TravelAgentFragment.onViewCreated$lambda$2(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(TravelAgentFragment travelAgentFragment, View view) {
        BookingFlowViewModel bookingFlowViewModel = travelAgentFragment.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.setSameTravelAgent(true);
        BookingFlowViewModel bookingFlowViewModel3 = travelAgentFragment.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel3;
        }
        bookingFlowViewModel2.trackConfirmation();
        OnTravelAgentListener onTravelAgentListener = travelAgentFragment.listener;
        if (onTravelAgentListener != null) {
            onTravelAgentListener.onConfirmButtonClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(TravelAgentFragment travelAgentFragment, View view) {
        BookingFlowViewModel bookingFlowViewModel = travelAgentFragment.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackCancellation();
        BookingTravelAgent bookingTravelAgent = travelAgentFragment.bookingTravelAgent;
        String modalDescription = bookingTravelAgent != null ? bookingTravelAgent.getModalDescription() : null;
        if (modalDescription != null && modalDescription.length() != 0) {
            BookingTravelAgent bookingTravelAgent2 = travelAgentFragment.bookingTravelAgent;
            String modalCta1 = bookingTravelAgent2 != null ? bookingTravelAgent2.getModalCta1() : null;
            if (modalCta1 != null && modalCta1.length() != 0) {
                BookingTravelAgent bookingTravelAgent3 = travelAgentFragment.bookingTravelAgent;
                String modalCta2 = bookingTravelAgent3 != null ? bookingTravelAgent3.getModalCta2() : null;
                if (modalCta2 != null && modalCta2.length() != 0) {
                    travelAgentFragment.showConfirmationDialog();
                    return;
                }
            }
        }
        BookingFlowViewModel bookingFlowViewModel3 = travelAgentFragment.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel3;
        }
        bookingFlowViewModel2.setSameTravelAgent(false);
        OnTravelAgentListener onTravelAgentListener = travelAgentFragment.listener;
        if (onTravelAgentListener != null) {
            onTravelAgentListener.onCancelButtonClicked();
        }
    }

    public void onDestroyView() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroyView();
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.getTravelAgentInfo().removeObserver(this.travelAgentObserver);
    }

    public void onDestroy() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroy();
        LifecycleRegistry lifecycle = getLifecycle();
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    private final void putEmailScreenData(BookingTravelAgent bookingTravelAgent) {
        TextView textView = this.travel_agent_steps_text_view;
        if (textView != null) {
            textView.setText(bookingTravelAgent != null ? bookingTravelAgent.getCurrentStep() : null);
        }
        TextView textView2 = this.travel_agent_title;
        if (textView2 != null) {
            textView2.setText(bookingTravelAgent != null ? bookingTravelAgent.getTitle() : null);
        }
        TextView textView3 = this.travel_agent_subtitle;
        if (textView3 != null) {
            textView3.setText(bookingTravelAgent != null ? bookingTravelAgent.getSubtitle() : null);
        }
        TextView textView4 = this.travel_agent_question;
        if (textView4 != null) {
            textView4.setText(bookingTravelAgent != null ? bookingTravelAgent.getQuestion() : null);
        }
        AnimatedButton animatedButton = this.travel_agent_confirm_button;
        if (animatedButton != null) {
            animatedButton.setTitle(bookingTravelAgent != null ? bookingTravelAgent.getConfirmCta() : null);
        }
        AnimatedButton animatedButton2 = this.travel_agent_cancel_button;
        if (animatedButton2 != null) {
            animatedButton2.setTitle(bookingTravelAgent != null ? bookingTravelAgent.getCancelCta() : null);
        }
        setImage(bookingTravelAgent != null ? bookingTravelAgent.getImageUrl() : null);
    }

    private final void setImage(String imageUrl) {
        RequestOptions requestOptionsCenterCrop = new RequestOptions().placeholder(ResourceUtils.getColorFromThemeAttribute(getContext(), R.attr.imagesPlaceholderColor)).centerCrop();
        Intrinsics.checkNotNullExpressionValue(requestOptionsCenterCrop, "centerCrop(...)");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with((Fragment) this).setDefaultRequestOptions(requestOptionsCenterCrop).load(imageUrl);
        ImageView imageView = this.travel_agent_image;
        Intrinsics.checkNotNull(imageView);
        requestBuilderLoad.into(imageView);
    }

    private final void showConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        BookingTravelAgent bookingTravelAgent = this.bookingTravelAgent;
        builder.setTitle(bookingTravelAgent != null ? bookingTravelAgent.getModalTitle() : null);
        BookingTravelAgent bookingTravelAgent2 = this.bookingTravelAgent;
        builder.setMessage(bookingTravelAgent2 != null ? bookingTravelAgent2.getModalDescription() : null);
        BookingTravelAgent bookingTravelAgent3 = this.bookingTravelAgent;
        builder.setPositiveButton(bookingTravelAgent3 != null ? bookingTravelAgent3.getModalCta2() : null, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TravelAgentFragment.showConfirmationDialog$lambda$3(this.f$0, dialogInterface, i);
            }
        });
        BookingTravelAgent bookingTravelAgent4 = this.bookingTravelAgent;
        builder.setNegativeButton(bookingTravelAgent4 != null ? bookingTravelAgent4.getModalCta1() : null, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TravelAgentFragment.showConfirmationDialog$lambda$4(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmationDialog$lambda$3(TravelAgentFragment travelAgentFragment, DialogInterface dialogInterface, int i) {
        BookingFlowViewModel bookingFlowViewModel = travelAgentFragment.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackNoProceed();
        AnimatedButton animatedButton = travelAgentFragment.travel_agent_cancel_button;
        if (animatedButton != null) {
            animatedButton.resetState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmationDialog$lambda$4(TravelAgentFragment travelAgentFragment, DialogInterface dialogInterface, int i) {
        BookingFlowViewModel bookingFlowViewModel = travelAgentFragment.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.setSameTravelAgent(false);
        BookingFlowViewModel bookingFlowViewModel3 = travelAgentFragment.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel3;
        }
        bookingFlowViewModel2.trackYesProceed();
        OnTravelAgentListener onTravelAgentListener = travelAgentFragment.listener;
        if (onTravelAgentListener != null) {
            onTravelAgentListener.onCancelButtonClicked();
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        super.onResume();
        AnimatedButton animatedButton = this.travel_agent_confirm_button;
        if (animatedButton != null) {
            animatedButton.resetState();
        }
        AnimatedButton animatedButton2 = this.travel_agent_cancel_button;
        if (animatedButton2 != null) {
            animatedButton2.resetState();
        }
    }

    protected void trackState() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackTravelAgentState();
    }

    /* JADX INFO: compiled from: TravelAgentFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/TravelAgentFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/TravelAgentFragment;", "bundle", "Landroid/os/Bundle;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TravelAgentFragment newInstance(Bundle bundle) {
            TravelAgentFragment travelAgentFragment = new TravelAgentFragment();
            travelAgentFragment.setArguments(bundle);
            return travelAgentFragment;
        }
    }
}
