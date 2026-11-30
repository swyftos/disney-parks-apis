package apptentive.com.android.feedback.messagecenter.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.o0;
import androidx.activity.t0;
import androidx.activity.u0;
import androidx.appcompat.widget.Toolbar;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.utils.MessageCenterEvents;
import apptentive.com.android.feedback.messagecenter.view.custom.ProfileView;
import apptentive.com.android.feedback.messagecenter.viewmodel.ProfileViewModel;
import apptentive.com.android.feedback.model.Person;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/ProfileActivity;", "Lapptentive/com/android/feedback/messagecenter/view/BaseProfileActivity;", "()V", "profileView", "Lapptentive/com/android/feedback/messagecenter/view/custom/ProfileView;", "root", "Landroid/view/View;", "saveButton", "Lcom/google/android/material/button/MaterialButton;", "topAppBar", "Lcom/google/android/material/appbar/MaterialToolbar;", "topAppBarTitle", "Lcom/google/android/material/textview/MaterialTextView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileActivity extends BaseProfileActivity {
    private ProfileView profileView;
    private View root;
    private MaterialButton saveButton;
    private MaterialToolbar topAppBar;
    private MaterialTextView topAppBarTitle;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNullParameter(profileActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        apptentive.com.android.ui.j.a(view);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.ui.h, apptentive.com.android.ui.b
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_profile);
        View viewFindViewById = findViewById(R.id.apptentive_activity_profile_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.appten…ve_activity_profile_root)");
        this.root = viewFindViewById;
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
        toolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProfileActivity.onCreate$lambda$0(this.a, view2);
            }
        });
        View view2 = this.saveButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ProfileActivity.onCreate$lambda$1(this.a, view3);
            }
        });
        getViewModel().getErrorMessagesStream().observe(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.3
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
                Intrinsics.checkNotNullExpressionValue(bool, "error");
                profileView3.setEmailError(bool.booleanValue());
            }
        }));
        getViewModel().getProfileStream().observe(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new Function1<Person, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.4
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Person) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Person person) {
                String name;
                String email;
                ProfileView profileView3 = ProfileActivity.this.profileView;
                ProfileView profileView4 = null;
                if (profileView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                    profileView3 = null;
                }
                String str = "";
                if (person == null || (name = person.getName()) == null) {
                    name = "";
                }
                profileView3.updateName(name);
                ProfileView profileView5 = ProfileActivity.this.profileView;
                if (profileView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileView");
                } else {
                    profileView4 = profileView5;
                }
                if (person != null && (email = person.getEmail()) != null) {
                    str = email;
                }
                profileView4.updateEmail(str);
            }
        }));
        getViewModel().getShowConfirmationStream().observe(this, new ProfileActivity$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.5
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
                apptentive.com.android.ui.e eVar = new apptentive.com.android.ui.e();
                androidx.appcompat.app.d dVar = ProfileActivity.this;
                String string = dVar.getString(R.string.apptentive_profile_confirmation_dialog_title);
                String string2 = ProfileActivity.this.getString(R.string.apptentive_profile_confirmation_dialog_message);
                String string3 = ProfileActivity.this.getString(R.string.apptentive_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.apptentive_cancel)");
                apptentive.com.android.ui.e.DialogButton dialogButton = new apptentive.com.android.ui.e.DialogButton(string3, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$onCreate$5$confirmationDialog$1
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m123invoke() {
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m123invoke();
                        return Unit.INSTANCE;
                    }
                });
                String string4 = ProfileActivity.this.getString(R.string.apptentive_close);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.apptentive_close)");
                final ProfileActivity profileActivity = ProfileActivity.this;
                eVar.T(dVar, string, string2, dialogButton, new apptentive.com.android.ui.e.DialogButton(string4, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity$onCreate$5$confirmationDialog$2
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m124invoke();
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
                    public final void m124invoke() {
                        profileActivity.getViewModel().onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_PROFILE_CLOSE(), MapsKt.mapOf(new Pair[]{TuplesKt.to("required", Boolean.valueOf(profileActivity.getViewModel().isProfileRequired())), TuplesKt.to("button_label", profileActivity.getString(R.string.apptentive_close))}));
                        profileActivity.finish();
                    }
                })).show();
            }
        }));
        View view3 = this.root;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            view = view3;
        }
        applyWindowInsets(view);
        t0 onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "onBackPressedDispatcher");
        u0.b(onBackPressedDispatcher, this, false, new Function1<o0, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.ProfileActivity.onCreate.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((o0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull o0 o0Var) {
                Intrinsics.checkNotNullParameter(o0Var, "$this$addCallback");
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
}
