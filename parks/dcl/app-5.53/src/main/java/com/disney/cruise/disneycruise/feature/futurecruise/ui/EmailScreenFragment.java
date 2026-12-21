package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import com.disney.cruise.disneycruise.model.InputValidatorStatus;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.onboard.content.data.model.BookingEmailScreen;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.widget.AnimatedButton;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: EmailScreenFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0006*\u00011\u0018\u0000 42\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J&\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0018H\u0016J\b\u0010(\u001a\u00020\u0018H\u0016J\u0012\u0010)\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010+\u001a\u00020\u00182\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0012\u0010.\u001a\u00020\u00182\b\u0010/\u001a\u0004\u0018\u00010-H\u0002J\b\u00103\u001a\u00020\u0018H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102¨\u00066"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment;", "Lcom/disney/cruise/disneycruise/fragments/RefreshableFragment;", "<init>", "()V", "bookingFlowViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "listener", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment$OnEmailScreenListener;", "emailScreenObserver", "Landroidx/lifecycle/Observer;", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingEmailScreen;", "email_screen_cta", "Lcom/go/disney/disneycruise/widget/AnimatedButton;", "email_screen_field", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "email_screen_steps_text_view", "Landroid/widget/TextView;", "email_screen_title", "email_screen_subtitle", "email_screen_image", "Landroid/widget/ImageView;", "shouldCtaEnabledObserver", "Lcom/disney/cruise/disneycruise/model/InputValidatorStatus;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "onAttach", "context", "Landroid/content/Context;", "onDestroyView", "onDestroy", "putEmailScreenData", "bookingEmailScreen", "setEmail", "email", "", "setImage", "imageUrl", "editor", "com/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment$editor$1", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment$editor$1;", "trackState", "Companion", "OnEmailScreenListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EmailScreenFragment extends RefreshableFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BookingFlowViewModel bookingFlowViewModel;
    private AnimatedButton email_screen_cta;
    private FloatLabelTextField email_screen_field;
    private ImageView email_screen_image;
    private TextView email_screen_steps_text_view;
    private TextView email_screen_subtitle;
    private TextView email_screen_title;
    private OnEmailScreenListener listener;
    private final Observer<BookingEmailScreen> emailScreenObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.EmailScreenFragment$$ExternalSyntheticLambda1
        public final void onChanged(Object obj) {
            EmailScreenFragment.emailScreenObserver$lambda$0(this.f$0, (BookingEmailScreen) obj);
        }
    };
    private final Observer<InputValidatorStatus> shouldCtaEnabledObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.EmailScreenFragment$$ExternalSyntheticLambda2
        public final void onChanged(Object obj) {
            EmailScreenFragment.shouldCtaEnabledObserver$lambda$2(this.f$0, (InputValidatorStatus) obj);
        }
    };
    private final EmailScreenFragment$editor$1 editor = new TextWatcher() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.EmailScreenFragment$editor$1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            BookingFlowViewModel bookingFlowViewModel = this.this$0.bookingFlowViewModel;
            if (bookingFlowViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
                bookingFlowViewModel = null;
            }
            bookingFlowViewModel.onEmailChanged(String.valueOf(s));
        }
    };

    /* JADX INFO: compiled from: EmailScreenFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment$OnEmailScreenListener;", "", "onCtaClicked", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnEmailScreenListener {
        void onCtaClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emailScreenObserver$lambda$0(EmailScreenFragment emailScreenFragment, BookingEmailScreen bookingEmailScreen) {
        emailScreenFragment.putEmailScreenData(bookingEmailScreen);
        DclStackActivityType dclStackActivityType = ((DclFragment) emailScreenFragment).stackListener;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s, %s", Arrays.copyOf(new Object[]{emailScreenFragment.getString(R$string.new_future_cruise_next_cruise), bookingEmailScreen != null ? bookingEmailScreen.getCurrentStep() : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dclStackActivityType.setTitleAccessibility(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shouldCtaEnabledObserver$lambda$2(EmailScreenFragment emailScreenFragment, InputValidatorStatus inputValidatorStatus) {
        FloatLabelTextField floatLabelTextField;
        Intrinsics.checkNotNullParameter(inputValidatorStatus, "shouldCtaEnabled");
        AnimatedButton animatedButton = emailScreenFragment.email_screen_cta;
        if (animatedButton != null) {
            animatedButton.setEnabled(inputValidatorStatus.getIsValid());
        }
        if (inputValidatorStatus.getIsValid() || (floatLabelTextField = emailScreenFragment.email_screen_field) == null) {
            return;
        }
        floatLabelTextField.showOneTimeError(inputValidatorStatus.getErrorMessage());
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
        return inflater.inflate(R$layout.fragment_booking_email_screen, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        EditText editText;
        EditText editText2;
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleRegistry lifecycle = getLifecycle();
        BookingFlowViewModel bookingFlowViewModel = null;
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.email_screen_cta = view.findViewById(R$id.email_screen_cta);
        this.email_screen_field = (FloatLabelTextField) view.findViewById(R$id.email_screen_field);
        this.email_screen_steps_text_view = (TextView) view.findViewById(R$id.email_screen_steps_text_view);
        this.email_screen_title = (TextView) view.findViewById(R$id.email_screen_title);
        this.email_screen_subtitle = (TextView) view.findViewById(R$id.email_screen_subtitle);
        this.email_screen_image = (ImageView) view.findViewById(R$id.email_screen_image);
        DclStackActivityType dclStackActivityType = ((DclFragment) this).stackListener;
        String string = getString(R$string.new_future_cruise_next_cruise);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dclStackActivityType.updateTitle(string);
        BookingFlowViewModel bookingFlowViewModel2 = this.bookingFlowViewModel;
        if (bookingFlowViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel2 = null;
        }
        bookingFlowViewModel2.getEmailScreenInfo().observe(getViewLifecycleOwner(), this.emailScreenObserver);
        BookingFlowViewModel bookingFlowViewModel3 = this.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel = bookingFlowViewModel3;
        }
        bookingFlowViewModel.getShouldEmailCtaEnabled().observe(getViewLifecycleOwner(), this.shouldCtaEnabledObserver);
        FloatLabelTextField floatLabelTextField = this.email_screen_field;
        if (floatLabelTextField != null && (editText2 = floatLabelTextField.getEditText()) != null) {
            editText2.addTextChangedListener(this.editor);
        }
        FloatLabelTextField floatLabelTextField2 = this.email_screen_field;
        if (floatLabelTextField2 != null && (editText = floatLabelTextField2.getEditText()) != null) {
            editText.setInputType(32);
        }
        AnimatedButton animatedButton = this.email_screen_cta;
        if (animatedButton != null) {
            animatedButton.setOnAnimationCompletedListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.EmailScreenFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailScreenFragment.onViewCreated$lambda$3(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(EmailScreenFragment emailScreenFragment, View view) {
        String text;
        BookingFlowViewModel bookingFlowViewModel = emailScreenFragment.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        FloatLabelTextField floatLabelTextField = emailScreenFragment.email_screen_field;
        if (floatLabelTextField == null || (text = floatLabelTextField.getText()) == null) {
            text = "";
        }
        bookingFlowViewModel.setEmail(text);
        BookingFlowViewModel bookingFlowViewModel3 = emailScreenFragment.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel3;
        }
        bookingFlowViewModel2.trackNextAction();
        OnEmailScreenListener onEmailScreenListener = emailScreenFragment.listener;
        if (onEmailScreenListener != null) {
            onEmailScreenListener.onCtaClicked();
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        super.onResume();
        AnimatedButton animatedButton = this.email_screen_cta;
        if (animatedButton != null) {
            animatedButton.resetState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (!(context instanceof OnEmailScreenListener)) {
            throw new RuntimeException(context + " must implement OnEmailScreenListener");
        }
        this.listener = (OnEmailScreenListener) context;
        if (context instanceof DclStackActivityType) {
            return;
        }
        throw new RuntimeException(context + " Stack fragments need to implement DclStackActivityType");
    }

    public void onDestroyView() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroyView();
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.getEmailScreenInfo().removeObserver(this.emailScreenObserver);
        BookingFlowViewModel bookingFlowViewModel3 = this.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel3;
        }
        bookingFlowViewModel2.getShouldEmailCtaEnabled().removeObserver(this.shouldCtaEnabledObserver);
    }

    public void onDestroy() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroy();
        LifecycleRegistry lifecycle = getLifecycle();
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    private final void putEmailScreenData(BookingEmailScreen bookingEmailScreen) {
        TextView textView = this.email_screen_steps_text_view;
        if (textView != null) {
            textView.setText(bookingEmailScreen != null ? bookingEmailScreen.getCurrentStep() : null);
        }
        TextView textView2 = this.email_screen_title;
        if (textView2 != null) {
            textView2.setText(bookingEmailScreen != null ? bookingEmailScreen.getTitle() : null);
        }
        TextView textView3 = this.email_screen_subtitle;
        if (textView3 != null) {
            textView3.setText(bookingEmailScreen != null ? bookingEmailScreen.getSubtitle() : null);
        }
        FloatLabelTextField floatLabelTextField = this.email_screen_field;
        if (floatLabelTextField != null) {
            floatLabelTextField.setLabel(bookingEmailScreen != null ? bookingEmailScreen.getEmailLabel() : null);
        }
        AnimatedButton animatedButton = this.email_screen_cta;
        if (animatedButton != null) {
            animatedButton.setTitle(bookingEmailScreen != null ? bookingEmailScreen.getCtaText() : null);
        }
        setImage(bookingEmailScreen != null ? bookingEmailScreen.getImageUrl() : null);
        setEmail(bookingEmailScreen != null ? bookingEmailScreen.getEmail() : null);
    }

    private final void setEmail(String email) {
        EditText editText;
        EditText editText2;
        EditText editText3;
        FloatLabelTextField floatLabelTextField = this.email_screen_field;
        if (floatLabelTextField != null && (editText3 = floatLabelTextField.getEditText()) != null) {
            editText3.removeTextChangedListener(this.editor);
        }
        FloatLabelTextField floatLabelTextField2 = this.email_screen_field;
        if (floatLabelTextField2 != null) {
            floatLabelTextField2.setText(email);
        }
        FloatLabelTextField floatLabelTextField3 = this.email_screen_field;
        if (floatLabelTextField3 != null && (editText2 = floatLabelTextField3.getEditText()) != null) {
            editText2.addTextChangedListener(this.editor);
        }
        FloatLabelTextField floatLabelTextField4 = this.email_screen_field;
        if (floatLabelTextField4 == null || (editText = floatLabelTextField4.getEditText()) == null) {
            return;
        }
        FloatLabelTextField floatLabelTextField5 = this.email_screen_field;
        Intrinsics.checkNotNull(floatLabelTextField5);
        editText.setSelection(floatLabelTextField5.getEditText().length());
    }

    private final void setImage(String imageUrl) {
        RequestOptions requestOptionsCenterCrop = new RequestOptions().placeholder(ResourceUtils.getColorFromThemeAttribute(getContext(), R.attr.imagesPlaceholderColor)).centerCrop();
        Intrinsics.checkNotNullExpressionValue(requestOptionsCenterCrop, "centerCrop(...)");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with((Fragment) this).setDefaultRequestOptions(requestOptionsCenterCrop).load(imageUrl);
        ImageView imageView = this.email_screen_image;
        Intrinsics.checkNotNull(imageView);
        requestBuilderLoad.into(imageView);
    }

    protected void trackState() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackEmailEntryState();
    }

    /* JADX INFO: compiled from: EmailScreenFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment;", "bundle", "Landroid/os/Bundle;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EmailScreenFragment newInstance(Bundle bundle) {
            EmailScreenFragment emailScreenFragment = new EmailScreenFragment();
            emailScreenFragment.setArguments(bundle);
            return emailScreenFragment;
        }
    }
}
