package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.viewmodel.MyPlansEmptyStateViewModel;
import com.go.disney.disneycruise.athome.viewmodel.MyPlansEmptyStateViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.MyPlansScreenModel;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyPlansEmptyStateFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010 \u001a\u0004\u0018\u00010\u001a2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u001dH\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010,\u001a\u00020\u001dH\u0016J\u0006\u0010-\u001a\u00020\u001dJ\b\u0010.\u001a\u00020\u001dH\u0016J\u0010\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u001dH\u0016J\u001c\u00103\u001a\u00020\u001d2\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000105H\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/MyPlansEmptyStateFragment;", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/MyPlansEmptyStateViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/athome/viewmodel/MyPlansEmptyStateViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/athome/viewmodel/MyPlansEmptyStateViewModelFactory;)V", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/MyPlansEmptyStateViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/MyPlansEmptyStateViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "myPlansEmptyImage", "Landroid/widget/ImageView;", "myPlansTitle", "Landroid/widget/TextView;", "myPlansHeaderTitle", "myPlansBody", "addReservationButton", "Landroid/widget/Button;", "findCruiseButton", "loader", "Landroid/view/View;", "errorLayout", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "displayMyPlansScreen", "data", "Lcom/go/disney/disneycruise/common/model/MyPlansScreenModel;", "hideMyPlansScreen", "setButtons", "onResume", "makePlansRequest", "trackState", "onHiddenChanged", "hidden", "", "onErrorBannerRetry", "onErrorWithRetry", "title", "", "msg", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMyPlansEmptyStateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPlansEmptyStateFragment.kt\ncom/go/disney/disneycruise/athome/fragment/MyPlansEmptyStateFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,242:1\n1557#2:243\n1628#2,3:244\n11#3,3:247\n14#3:251\n11#4:250\n*S KotlinDebug\n*F\n+ 1 MyPlansEmptyStateFragment.kt\ncom/go/disney/disneycruise/athome/fragment/MyPlansEmptyStateFragment\n*L\n149#1:243\n149#1:244,3\n30#1:247,3\n30#1:251\n30#1:250\n*E\n"})
public final class MyPlansEmptyStateFragment extends AtHomeBaseFragment {
    private static final String ADD_RESERVATION_BUTTON = "Add Reservation";
    private static final String FIND_A_CRUISE_BUTTON = "Find a Cruise";
    private static final String SWITCH_RESERVATION_BUTTON = "Switch Reservation";
    public static final String TAG = "my_plans_empty_state_fragment";
    private static final String URL = "url";
    private Button addReservationButton;
    private View errorLayout;
    private Button findCruiseButton;
    private View loader;
    private TextView myPlansBody;
    private ImageView myPlansEmptyImage;
    private TextView myPlansHeaderTitle;
    private TextView myPlansTitle;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda2
        public final Object invoke() {
            return MyPlansEmptyStateFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public MyPlansEmptyStateViewModelFactory viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final MyPlansEmptyStateFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final MyPlansEmptyStateViewModelFactory getViewModelFactory() {
        MyPlansEmptyStateViewModelFactory myPlansEmptyStateViewModelFactory = this.viewModelFactory;
        if (myPlansEmptyStateViewModelFactory != null) {
            return myPlansEmptyStateViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(MyPlansEmptyStateViewModelFactory myPlansEmptyStateViewModelFactory) {
        Intrinsics.checkNotNullParameter(myPlansEmptyStateViewModelFactory, "<set-?>");
        this.viewModelFactory = myPlansEmptyStateViewModelFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyPlansEmptyStateViewModel getViewModel() {
        return (MyPlansEmptyStateViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MyPlansEmptyStateViewModel viewModel_delegate$lambda$0(MyPlansEmptyStateFragment myPlansEmptyStateFragment) {
        return (MyPlansEmptyStateViewModel) ViewModelProviders.of(myPlansEmptyStateFragment, myPlansEmptyStateFragment.getViewModelFactory()).get(MyPlansEmptyStateViewModel.class);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_my_plans_empty_state, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.myPlansEmptyImage = (ImageView) view.findViewById(R.id.my_plans_empty_state_image);
        this.myPlansTitle = (TextView) view.findViewById(R.id.my_plans_empty_state_title);
        this.myPlansBody = (TextView) view.findViewById(R.id.my_plans_empty_state_body);
        this.myPlansHeaderTitle = (TextView) view.findViewById(R.id.header_textView);
        this.addReservationButton = (Button) view.findViewById(R.id.add_reservation_button);
        this.findCruiseButton = (Button) view.findViewById(R.id.find_a_cruise_button);
        this.loader = view.findViewById(R.id.mickey_loader);
        this.errorLayout = view.findViewById(R.id.error_layout);
        getViewModel().getErrorMsg().observe(getViewLifecycleOwner(), new MyPlansEmptyStateFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return MyPlansEmptyStateFragment.onViewCreated$lambda$1(this.f$0, (String) obj);
            }
        }));
        getViewModel().getProgressDialog().observe(getViewLifecycleOwner(), new MyPlansEmptyStateFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return MyPlansEmptyStateFragment.onViewCreated$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
        getViewModel().getMyPlansData().observe(getViewLifecycleOwner(), new MyPlansEmptyStateFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return MyPlansEmptyStateFragment.onViewCreated$lambda$3(this.f$0, (MyPlansScreenModel) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(MyPlansEmptyStateFragment myPlansEmptyStateFragment, String str) {
        View view = null;
        if (str != null) {
            myPlansEmptyStateFragment.hideMyPlansScreen();
            View view2 = myPlansEmptyStateFragment.loader;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = myPlansEmptyStateFragment.errorLayout;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
            } else {
                view = view3;
            }
            view.setVisibility(0);
            myPlansEmptyStateFragment.onErrorWithRetry(myPlansEmptyStateFragment.getString(R.string.error_title_reservation_list), myPlansEmptyStateFragment.getString(R.string.error_body_reservation_list));
        } else {
            View view4 = myPlansEmptyStateFragment.errorLayout;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
            } else {
                view = view4;
            }
            view.setVisibility(8);
            myPlansEmptyStateFragment.hideErrorBanner();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(MyPlansEmptyStateFragment myPlansEmptyStateFragment, Boolean bool) {
        View view = null;
        if (bool.booleanValue()) {
            myPlansEmptyStateFragment.hideMyPlansScreen();
            View view2 = myPlansEmptyStateFragment.errorLayout;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = myPlansEmptyStateFragment.loader;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
            } else {
                view = view3;
            }
            view.setVisibility(0);
        } else {
            View view4 = myPlansEmptyStateFragment.loader;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
            } else {
                view = view4;
            }
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(final MyPlansEmptyStateFragment myPlansEmptyStateFragment, final MyPlansScreenModel myPlansScreenModel) {
        if (myPlansScreenModel != null) {
            Picasso picasso = Picasso.get();
            Media media = myPlansScreenModel.getMedia();
            ImageView imageView = null;
            RequestCreator requestCreatorLoad = picasso.load(media != null ? media.getMediaPath() : null);
            ImageView imageView2 = myPlansEmptyStateFragment.myPlansEmptyImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myPlansEmptyImage");
            } else {
                imageView = imageView2;
            }
            requestCreatorLoad.into(imageView, new Callback() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$onViewCreated$3$1
                public void onSuccess() {
                    this.this$0.displayMyPlansScreen(myPlansScreenModel);
                }

                public void onError(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.this$0.hideMyPlansScreen();
                    this.this$0.getViewModel().hideLoader();
                    MyPlansEmptyStateViewModel viewModel = this.this$0.getViewModel();
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    viewModel.showError(message);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayMyPlansScreen(MyPlansScreenModel data) {
        getViewModel().hideLoader();
        ImageView imageView = this.myPlansEmptyImage;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansEmptyImage");
            imageView = null;
        }
        Media media = data.getMedia();
        imageView.setContentDescription(media != null ? media.getAccessibilityDescription() : null);
        imageView.setVisibility(0);
        TextView textView2 = this.myPlansTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansTitle");
            textView2 = null;
        }
        textView2.setText(data.getTitle());
        textView2.setVisibility(0);
        TextView textView3 = this.myPlansBody;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansBody");
            textView3 = null;
        }
        textView3.setText(data.getBody());
        textView3.setVisibility(0);
        TextView textView4 = this.myPlansHeaderTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansHeaderTitle");
        } else {
            textView = textView4;
        }
        textView.setText(data.getPageLabel());
        textView.setVisibility(0);
        setButtons(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideMyPlansScreen() {
        ImageView imageView = this.myPlansEmptyImage;
        Button button = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansEmptyImage");
            imageView = null;
        }
        imageView.setVisibility(8);
        TextView textView = this.myPlansTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansTitle");
            textView = null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.myPlansBody;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansBody");
            textView2 = null;
        }
        textView2.setVisibility(8);
        Button button2 = this.addReservationButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
            button2 = null;
        }
        button2.setVisibility(8);
        Button button3 = this.findCruiseButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findCruiseButton");
        } else {
            button = button3;
        }
        button.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    private final void setButtons(MyPlansScreenModel data) {
        final Button button;
        Button button2;
        List<Template203> buttons = data.getButtons();
        if (buttons != null) {
            List<Template203> list = buttons;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (final Template203 template203 : list) {
                String label = template203.getLabel();
                if (label != null) {
                    int iHashCode = label.hashCode();
                    button = null;
                    if (iHashCode == -1326064416) {
                        if (label.equals(SWITCH_RESERVATION_BUTTON)) {
                            button2 = this.addReservationButton;
                            if (button2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
                            } else {
                                button = button2;
                            }
                            button.setVisibility(0);
                            button.setText(template203.getLabel());
                            button.setContentDescription(template203.getAccessibilityLabel());
                            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    MyPlansEmptyStateFragment.setButtons$lambda$12$lambda$9$lambda$8(template203, this, view);
                                }
                            });
                        } else {
                            button = Unit.INSTANCE;
                        }
                    } else {
                        if (iHashCode != -1054944261) {
                            if (iHashCode == 855301773 && label.equals("Add Reservation")) {
                                button2 = this.addReservationButton;
                                if (button2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
                                } else {
                                    button = button2;
                                }
                                button.setVisibility(0);
                                button.setText(template203.getLabel());
                                button.setContentDescription(template203.getAccessibilityLabel());
                                button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        MyPlansEmptyStateFragment.setButtons$lambda$12$lambda$9$lambda$8(template203, this, view);
                                    }
                                });
                            }
                        } else if (label.equals(FIND_A_CRUISE_BUTTON)) {
                            Button button3 = this.findCruiseButton;
                            if (button3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("findCruiseButton");
                            } else {
                                button = button3;
                            }
                            button.setVisibility(0);
                            button.setText(template203.getLabel());
                            button.setContentDescription(template203.getAccessibilityLabel());
                            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment$$ExternalSyntheticLambda1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    MyPlansEmptyStateFragment.setButtons$lambda$12$lambda$11$lambda$10(this.f$0, template203, button, view);
                                }
                            });
                        }
                        button = Unit.INSTANCE;
                    }
                } else {
                    button = Unit.INSTANCE;
                }
                arrayList.add(button);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setButtons$lambda$12$lambda$9$lambda$8(Template203 template203, MyPlansEmptyStateFragment myPlansEmptyStateFragment, View view) {
        if (Intrinsics.areEqual(template203.getLabel(), "Add Reservation")) {
            myPlansEmptyStateFragment.getViewModel().trackMyPlansTapAddReservation();
        } else {
            myPlansEmptyStateFragment.getViewModel().trackMyPlansTapSwitchReservation();
        }
        DclFoundationAtHomeActivity activity = myPlansEmptyStateFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
        DclFoundationAtHomeActivity dclFoundationAtHomeActivity = activity;
        Template414 action = template203.getAction();
        dclFoundationAtHomeActivity.deeplinkWith(Uri.parse(action != null ? action.getValue() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setButtons$lambda$12$lambda$11$lambda$10(MyPlansEmptyStateFragment myPlansEmptyStateFragment, Template203 template203, Button button, View view) {
        myPlansEmptyStateFragment.getViewModel().trackMyPlansTapFindACruise();
        Template414 action = template203.getAction();
        if (StringsKt.equals$default(action != null ? action.getType() : null, "url", false, 2, (Object) null)) {
            Template414 action2 = template203.getAction();
            Utils.openInBrowserDialog(action2 != null ? action2.getValue() : null, button.getContext());
            return;
        }
        DclFoundationAtHomeActivity activity = myPlansEmptyStateFragment.getActivity();
        DclFoundationAtHomeActivity dclFoundationAtHomeActivity = activity instanceof DclFoundationAtHomeActivity ? activity : null;
        if (dclFoundationAtHomeActivity != null) {
            Template414 action3 = template203.getAction();
            dclFoundationAtHomeActivity.deeplinkWith(Uri.parse(action3 != null ? action3.getValue() : null));
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        if (!isVisible() || getIsServiceErrorBannerShowing() || getViewModel().getMyPlansServiceExecuting()) {
            return;
        }
        makePlansRequest();
    }

    public final void makePlansRequest() {
        hideErrorBanner();
        getViewModel().makeMyPlansRequest();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        getViewModel().trackMyPlansState();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden) {
            makePlansRequest();
        } else {
            hideErrorBanner();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        View view = this.errorLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
            view = null;
        }
        view.setVisibility(8);
        hideMyPlansScreen();
        makePlansRequest();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onErrorWithRetry(String title, String msg) {
        super.onErrorWithRetry(title, msg);
        if (getView() != null) {
            hideMyPlansScreen();
            View view = this.errorLayout;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                view = null;
            }
            view.setVisibility(0);
            showErrorBannerWithRetry(getView(), msg, title);
        }
    }

    /* JADX INFO: compiled from: MyPlansEmptyStateFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/MyPlansEmptyStateFragment$Companion;", "", "<init>", "()V", "TAG", "", "URL", "ADD_RESERVATION_BUTTON", "FIND_A_CRUISE_BUTTON", "SWITCH_RESERVATION_BUTTON", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/MyPlansEmptyStateFragment;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final MyPlansEmptyStateFragment newInstance() {
            MyPlansEmptyStateFragment myPlansEmptyStateFragment = new MyPlansEmptyStateFragment();
            myPlansEmptyStateFragment.setArguments(new Bundle());
            return myPlansEmptyStateFragment;
        }
    }
}
