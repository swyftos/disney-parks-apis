package apptentive.com.android.feedback.messagecenter.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import apptentive.com.android.core.l;
import apptentive.com.android.core.n;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.dependencyprovider.MessageCenterModelFactory;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.message.MessageManager;
import apptentive.com.android.feedback.model.MessageCenterModel;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import eb.a;
import fb.d;
import fb.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\nR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010$\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010&\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010,R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020*8\u0006¢\u0006\f\n\u0004\b4\u0010,\u001a\u0004\b5\u00106R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010,R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0-8\u0006¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u00101R\"\u0010;\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0004\u0012\u00020\u00040:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, d2 = {"Lapptentive/com/android/feedback/messagecenter/viewmodel/ProfileViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "onCleared", "", "name", "email", "submitProfile", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isProfileRequired", "()Z", TextModalViewModel.CODE_POINT_EVENT, "", "", "data", "onMessageCenterEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "exitProfileView", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/message/MessageManager;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "model", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "profileTitle", "Ljava/lang/String;", "getProfileTitle", "()Ljava/lang/String;", "profileSubmit", "getProfileSubmit", "nameHint", "getNameHint", "emailHint", "getEmailHint", "storedName", "storedEmail", "Lapptentive/com/android/core/n;", "errorMessages", "Lapptentive/com/android/core/n;", "Landroidx/lifecycle/m0;", "errorMessagesStream", "Landroidx/lifecycle/m0;", "getErrorMessagesStream", "()Landroidx/lifecycle/m0;", "Lapptentive/com/android/feedback/model/Person;", "senderProfile", "profileStream", "getProfileStream", "()Lapptentive/com/android/core/n;", "showConfirmation", "showConfirmationStream", "getShowConfirmationStream", "Lkotlin/Function1;", "profileObserver", "Lkotlin/jvm/functions/Function1;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileViewModel extends r1 {

    @NotNull
    private final EngagementContext context;

    @NotNull
    private final String emailHint;

    @NotNull
    private final n<Boolean> errorMessages;

    @NotNull
    private final m0<Boolean> errorMessagesStream;

    @NotNull
    private final MessageManager messageManager;

    @NotNull
    private final MessageCenterModel model;

    @NotNull
    private final String nameHint;

    @NotNull
    private final Function1<Person, Unit> profileObserver;

    @NotNull
    private final n<Person> profileStream;

    @NotNull
    private final String profileSubmit;

    @NotNull
    private final String profileTitle;

    @NotNull
    private final n<Person> senderProfile;

    @NotNull
    private final n<Boolean> showConfirmation;

    @NotNull
    private final m0<Boolean> showConfirmationStream;

    @NotNull
    private String storedEmail;

    @NotNull
    private String storedName;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public ProfileViewModel() throws Exception {
        MessageCenterModel messageCenterModel;
        MessageCenterInteraction.Profile.Edit edit;
        String emailHint;
        MessageCenterInteraction.Profile.Edit edit2;
        String nameHint;
        MessageCenterInteraction.Profile.Edit edit3;
        String saveButton;
        MessageCenterInteraction.Profile.Edit edit4;
        String title;
        ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
        this.context = apptentiveKitSDKState.getEngagementContext();
        this.messageManager = apptentiveKitSDKState.getMessageManager();
        try {
            s sVar = (s) l.a.b().get(MessageCenterModelFactory.class);
            if (sVar == null) {
                throw new p("Provider is not registered: " + MessageCenterModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = sVar.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.dependencyprovider.MessageCenterModelFactory");
            }
            messageCenterModel = ((MessageCenterModelFactory) obj).messageCenterModel();
            this.model = messageCenterModel;
            MessageCenterInteraction.Profile profile = messageCenterModel.getProfile();
            this.profileTitle = (profile == null || (edit4 = profile.getEdit()) == null || (title = edit4.getTitle()) == null) ? "" : title;
            MessageCenterInteraction.Profile profile2 = messageCenterModel.getProfile();
            this.profileSubmit = (profile2 == null || (edit3 = profile2.getEdit()) == null || (saveButton = edit3.getSaveButton()) == null) ? "" : saveButton;
            MessageCenterInteraction.Profile profile3 = messageCenterModel.getProfile();
            this.nameHint = (profile3 == null || (edit2 = profile3.getEdit()) == null || (nameHint = edit2.getNameHint()) == null) ? "" : nameHint;
            MessageCenterInteraction.Profile profile4 = messageCenterModel.getProfile();
            this.emailHint = (profile4 == null || (edit = profile4.getEdit()) == null || (emailHint = edit.getEmailHint()) == null) ? "" : emailHint;
            this.storedName = "";
            this.storedEmail = "";
            n<Boolean> nVar = new n<>();
            this.errorMessages = nVar;
            this.errorMessagesStream = nVar;
            n<Person> nVar2 = new n<>();
            this.senderProfile = nVar2;
            this.profileStream = nVar2;
            n<Boolean> nVar3 = new n<>();
            this.showConfirmation = nVar3;
            this.showConfirmationStream = nVar3;
            Function1<Person, Unit> function1 = new Function1<Person, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.ProfileViewModel$profileObserver$1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Person) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Person person) {
                    String name;
                    String email;
                    this.this$0.senderProfile.postValue(person);
                    ProfileViewModel profileViewModel = this.this$0;
                    String str = "";
                    if (person == null || (name = person.getName()) == null) {
                        name = "";
                    }
                    profileViewModel.storedName = name;
                    ProfileViewModel profileViewModel2 = this.this$0;
                    if (person != null && (email = person.getEmail()) != null) {
                        str = email;
                    }
                    profileViewModel2.storedEmail = str;
                }
            };
            this.profileObserver = function1;
            this.messageManager.getProfile().observe(function1);
        } catch (Exception unused) {
            d.n(g.a.m(), "Error creating ViewModel. Attempting backup.");
            try {
                Object objA = a.a.a(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", ""), MessageCenterModel.class);
                if (objA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.model.MessageCenterModel");
                }
                messageCenterModel = (MessageCenterModel) objA;
            } catch (Exception e) {
                d.e(g.a.m(), "Error creating ViewModel. Backup failed.", e);
                throw e;
            }
        }
    }

    public final void exitProfileView(@NotNull String name, @NotNull String email) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        this.showConfirmation.postValue(Boolean.valueOf((Intrinsics.areEqual(this.storedName, name) && Intrinsics.areEqual(this.storedEmail, email)) ? false : true));
    }

    @NotNull
    public final String getEmailHint() {
        return this.emailHint;
    }

    @NotNull
    public final m0<Boolean> getErrorMessagesStream() {
        return this.errorMessagesStream;
    }

    @NotNull
    public final String getNameHint() {
        return this.nameHint;
    }

    @NotNull
    public final n<Person> getProfileStream() {
        return this.profileStream;
    }

    @NotNull
    public final String getProfileSubmit() {
        return this.profileSubmit;
    }

    @NotNull
    public final String getProfileTitle() {
        return this.profileTitle;
    }

    @NotNull
    public final m0<Boolean> getShowConfirmationStream() {
        return this.showConfirmationStream;
    }

    public final boolean isProfileRequired() {
        MessageCenterInteraction.Profile profile = this.model.getProfile();
        if (profile != null) {
            return Intrinsics.areEqual(profile.getRequire(), Boolean.TRUE);
        }
        return false;
    }

    protected void onCleared() {
        this.messageManager.getProfile().removeObserver(this.profileObserver);
        super.onCleared();
    }

    public final void onMessageCenterEvent(@NotNull final String event, @Nullable final Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        this.context.getExecutors().b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.ProfileViewModel.onMessageCenterEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m133invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m133invoke() {
                EngagementContext.engage$default(ProfileViewModel.this.context, Event.INSTANCE.internal(event, InteractionType.INSTANCE.getMessageCenter()), ProfileViewModel.this.model.getInteractionId(), data, null, null, null, 56, null);
            }
        });
    }

    public final void submitProfile(@NotNull String name, @NotNull String email) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        if (!MessageCenterViewModelKt.validateProfile(email, this.model)) {
            this.errorMessages.setValue(Boolean.TRUE);
        } else {
            this.messageManager.updateProfile(name, email);
            this.showConfirmation.setValue(Boolean.FALSE);
        }
    }
}
