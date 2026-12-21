package apptentive.com.android.feedback.messagecenter.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.utils.MessageCenterEvents;
import apptentive.com.android.feedback.messagecenter.view.custom.ProfileView;
import apptentive.com.android.feedback.messagecenter.viewmodel.ProfileViewModel;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.ui.ApptentiveGenericDialog;
import apptentive.com.android.ui.HideSoftKeyboardKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProfileActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/ProfileActivity;", "Lapptentive/com/android/feedback/messagecenter/view/BaseProfileActivity;", "()V", "profileView", "Lapptentive/com/android/feedback/messagecenter/view/custom/ProfileView;", "saveButton", "Lcom/google/android/material/button/MaterialButton;", "topAppBar", "Lcom/google/android/material/appbar/MaterialToolbar;", "topAppBarTitle", "Lcom/google/android/material/textview/MaterialTextView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileActivity extends BaseProfileActivity {
    private ProfileView profileView;
    private MaterialButton saveButton;
    private MaterialToolbar topAppBar;
    private MaterialTextView topAppBarTitle;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.ui.ApptentiveViewModelActivity, apptentive.com.android.ui.ApptentiveActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_profile);
        MaterialToolbar materialToolbarFindViewById = findViewById(R.id.apptentive_profile_toolbar);
        Intrinsics.checkNotNullExpressionValue(materialToolbarFindViewById, "findViewById(R.id.apptentive_profile_toolbar)");
        this.topAppBar = materialToolbarFindViewById;
        MaterialTextView materialTextViewFindViewById = findViewById(R.id.apptentive_profile_title);
        Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById, "findViewById(R.id.apptentive_profile_title)");
        this.topAppBarTitle = materialTextViewFindViewById;
        Object objFindViewById = findViewById(R.id.apptentive_edit_profile);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(R.id.apptentive_edit_profile)");
        this.profileView = (ProfileView) objFindViewById;
        MaterialButton materialButtonFindViewById = findViewById(R.id.apptentive_profile_save_button);
        Intrinsics.checkNotNullExpressionValue(materialButtonFindViewById, "findViewById(R.id.apptentive_profile_save_button)");
        this.saveButton = materialButtonFindViewById;
        setTitle(getViewModel().getProfileTitle());
        Toolbar toolbar = this.topAppBar;
        View view = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topAppBar");
            toolbar = null;
        }
        toolbar.setTitle("");
        TextView textView = this.topAppBarTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topAppBarTitle");
            textView = null;
        }
        textView.setText(getViewModel().getProfileTitle());
        ProfileView profileView = this.profileView;
        if (profileView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileView");
            profileView = null;
        }
        profileView.setEmailHint(getViewModel().getEmailHint());
        ProfileView profileView2 = this.profileView;
        if (profileView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileView");
            profileView2 = null;
        }
        profileView2.setNameHint(getViewModel().getNameHint());
        TextView textView2 = this.saveButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            textView2 = null;
        }
        textView2.setText(getViewModel().getProfileSubmit());
        Toolbar toolbar2 = this.topAppBar;
        if (toolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topAppBar");
            toolbar2 = null;
        }
        setSupportActionBar(toolbar2);
        Toolbar toolbar3 = this.topAppBar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topAppBar");
            toolbar3 = null;
        }
        toolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProfileActivity.onCreate$lambda$0(this.f$0, view2);
            }
        });
        View view2 = this.saveButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ProfileActivity.onCreate$lambda$1(this.f$0, view3);
            }
        });
        LiveData<Boolean> errorMessagesStream = getViewModel().getErrorMessagesStream();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                ProfileView profileView3 = ProfileActivity.this.profileView;
                if (profileView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                    profileView3 = null;
                }
                Intrinsics.checkNotNullExpressionValue(bool, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
                profileView3.setEmailError(bool.booleanValue());
            }
        };
        errorMessagesStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                ProfileActivity.onCreate$lambda$2(function1, obj);
            }
        });
        LiveData<Person> profileStream = getViewModel().getProfileStream();
        final Function1<Person, Unit> function2 = new Function1<Person, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.4
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Person) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Person person) {
                ProfileView profileView3 = ProfileActivity.this.profileView;
                ProfileView profileView4 = null;
                if (profileView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                    profileView3 = null;
                }
                String name = person.getName();
                if (name == null) {
                    name = "";
                }
                profileView3.updateName(name);
                ProfileView profileView5 = ProfileActivity.this.profileView;
                if (profileView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                } else {
                    profileView4 = profileView5;
                }
                String email = person.getEmail();
                profileView4.updateEmail(email != null ? email : "");
            }
        };
        profileStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                ProfileActivity.onCreate$lambda$3(function2, obj);
            }
        });
        LiveData<Boolean> showConfirmationStream = getViewModel().getShowConfirmationStream();
        final Function1<Boolean, Unit> function3 = new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.5
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void invoke(Boolean bool) {
                Intrinsics.checkNotNullExpressionValue(bool, "showConfirmation");
                if (!bool.booleanValue()) {
                    ProfileViewModel viewModel = ProfileActivity.this.getViewModel();
                    String event_name_profile_submit = MessageCenterEvents.INSTANCE.getEVENT_NAME_PROFILE_SUBMIT();
                    Pair pair = TuplesKt.to("required", Boolean.valueOf(ProfileActivity.this.getViewModel().isProfileRequired()));
                    TextView textView3 = ProfileActivity.this.saveButton;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("saveButton");
                        textView3 = null;
                    }
                    viewModel.onMessageCenterEvent(event_name_profile_submit, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("button_label", textView3.getText().toString())}));
                    ProfileActivity.this.finish();
                    return;
                }
                ApptentiveGenericDialog apptentiveGenericDialog = new ApptentiveGenericDialog();
                TraceFieldInterface traceFieldInterface = ProfileActivity.this;
                String string = traceFieldInterface.getString(R.string.apptentive_profile_confirmation_dialog_title);
                String string2 = ProfileActivity.this.getString(R.string.apptentive_profile_confirmation_dialog_message);
                String string3 = ProfileActivity.this.getString(R.string.apptentive_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.apptentive_cancel)");
                ApptentiveGenericDialog.DialogButton dialogButton = new ApptentiveGenericDialog.DialogButton(string3, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$onCreate$5$confirmationDialog$1
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m126invoke() {
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m126invoke();
                        return Unit.INSTANCE;
                    }
                });
                String string4 = ProfileActivity.this.getString(R.string.apptentive_close);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.apptentive_close)");
                final ProfileActivity profileActivity = ProfileActivity.this;
                apptentiveGenericDialog.getGenericDialog(traceFieldInterface, string, string2, dialogButton, new ApptentiveGenericDialog.DialogButton(string4, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$onCreate$5$confirmationDialog$2
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m127invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m127invoke() {
                        profileActivity.getViewModel().onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_PROFILE_CLOSE(), MapsKt.mapOf(new Pair[]{TuplesKt.to("required", Boolean.valueOf(profileActivity.getViewModel().isProfileRequired())), TuplesKt.to("button_label", profileActivity.getString(R.string.apptentive_close))}));
                        profileActivity.finish();
                    }
                })).show();
            }
        };
        showConfirmationStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                ProfileActivity.onCreate$lambda$4(function3, obj);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "onBackPressedDispatcher");
        OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, this, false, new Function1<OnBackPressedCallback, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OnBackPressedCallback) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(OnBackPressedCallback onBackPressedCallback) {
                Intrinsics.checkNotNullParameter(onBackPressedCallback, "$this$addCallback");
                ProfileViewModel viewModel = ProfileActivity.this.getViewModel();
                ProfileView profileView3 = ProfileActivity.this.profileView;
                ProfileView profileView4 = null;
                if (profileView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                    profileView3 = null;
                }
                String profileName = profileView3.getProfileName();
                ProfileView profileView5 = ProfileActivity.this.profileView;
                if (profileView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                } else {
                    profileView4 = profileView5;
                }
                viewModel.exitProfileView(profileName, StringsKt.trim(profileView4.getProfileEmail()).toString());
            }
        }, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNullParameter(profileActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        HideSoftKeyboardKt.hideSoftKeyboard(view);
        ProfileViewModel viewModel = profileActivity.getViewModel();
        ProfileView profileView = profileActivity.profileView;
        ProfileView profileView2 = null;
        if (profileView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileView");
            profileView = null;
        }
        String profileName = profileView.getProfileName();
        ProfileView profileView3 = profileActivity.profileView;
        if (profileView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileView");
        } else {
            profileView2 = profileView3;
        }
        viewModel.exitProfileView(profileName, StringsKt.trim(profileView2.getProfileEmail()).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNullParameter(profileActivity, "this$0");
        ProfileViewModel viewModel = profileActivity.getViewModel();
        ProfileView profileView = profileActivity.profileView;
        ProfileView profileView2 = null;
        if (profileView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileView");
            profileView = null;
        }
        String profileName = profileView.getProfileName();
        ProfileView profileView3 = profileActivity.profileView;
        if (profileView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileView");
        } else {
            profileView2 = profileView3;
        }
        viewModel.submitProfile(profileName, StringsKt.trim(profileView2.getProfileEmail()).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }
}
