package com.disney.wdpro.dinecheckin.contact;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.checkin.SummaryBuildersKt;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fJ\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u000fJ!\u0010\u001f\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020'0\u00108F¢\u0006\u0006\u001a\u0004\b+\u0010\u0013¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/contact/QuestionnaireContactViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$Listener;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;", "buildContactModelWrapper", "()Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;", "", "validateNames", "()V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "getButtonStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getButtonStateLiveData", "start", "onNextButtonClicked", "", "sectionId", "onEditClicked", "(Ljava/lang/String;)V", "updateSubtitle", "name", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "nameType", "onTextEntered", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;)V", "onFocusGained", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;)V", "onFocusLost", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "state", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "buttonStateLiveData", "getStateLiveData", "stateLiveData", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireContactViewModel extends r1 implements CheckInCollapsibleSectionHeader.Listener, CheckInNameFloatLabelTextField.Listener {
    public static final int $stable = 8;

    @NotNull
    private final SingleLiveEventMediator<QuestionnaireButtonState> buttonStateLiveData;

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final SingleLiveEventMediator<ContactState> state;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckInNameFloatLabelTextField.NameType.values().length];
            try {
                iArr[CheckInNameFloatLabelTextField.NameType.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckInNameFloatLabelTextField.NameType.LAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public QuestionnaireContactViewModel(@NotNull CheckInSession checkInSession, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.checkInSession = checkInSession;
        this.copyProvider = dineCheckInCopyProvider;
        this.state = new SingleLiveEventMediator<>();
        this.buttonStateLiveData = new SingleLiveEventMediator<>();
    }

    private final ContactModelWrapper buildContactModelWrapper() {
        return new ContactModelWrapper(this.copyProvider.getContactSectionHeader(), this.checkInSession.getFirstName(), this.checkInSession.getLastName(), this.copyProvider.getContactSectionFirstName(), this.copyProvider.getContactSectionLastName(), this.checkInSession.getDynamicSections().size(), this.checkInSession.getContactInlineMessage());
    }

    private final void validateNames() {
        if (this.checkInSession.getFirstName().length() <= 0 || this.checkInSession.getLastName().length() <= 0) {
            this.buttonStateLiveData.setValue(new QuestionnaireButtonState.Disabled(this.copyProvider.getNext()));
        } else {
            this.buttonStateLiveData.setValue(new QuestionnaireButtonState.Enabled(this.copyProvider.getNext()));
        }
    }

    @NotNull
    public final m0<QuestionnaireButtonState> getButtonStateLiveData$dinecheckin_release() {
        return this.buttonStateLiveData;
    }

    @NotNull
    public final m0<ContactState> getStateLiveData() {
        return this.state;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader.Listener
    public void onEditClicked(@NotNull String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        this.state.setValue(ContactState.EditButtonClicked.INSTANCE);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.Listener
    public void onFocusGained(@NotNull CheckInNameFloatLabelTextField.NameType nameType) {
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        this.state.setValue(new ContactState.OnNameTextFieldFocused(nameType));
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.Listener
    public void onFocusLost(@NotNull CheckInNameFloatLabelTextField.NameType nameType) {
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        this.state.setValue(new ContactState.OnNameTextFieldLostFocus(nameType));
    }

    public final void onNextButtonClicked() {
        this.state.setValue(new ContactState.NextButtonClicked(SummaryBuildersKt.buildContactSummarySubtitle(this.checkInSession)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.Listener
    public void onTextEntered(@Nullable String name, @NotNull CheckInNameFloatLabelTextField.NameType nameType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        int i = WhenMappings.$EnumSwitchMapping$0[nameType.ordinal()];
        if (i == 1) {
            CheckInSession checkInSession = this.checkInSession;
            if (name == null) {
                name = "";
            }
            checkInSession.setFirstName(name);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            CheckInSession checkInSession2 = this.checkInSession;
            if (name == null) {
                name = "";
            }
            checkInSession2.setLastName(name);
        }
        validateNames();
    }

    public final void start() {
        this.state.setValue(new ContactState.Initialized(buildContactModelWrapper()));
        validateNames();
    }

    public final void updateSubtitle() {
        this.state.setValue(new ContactState.UpdateSubtitle(SummaryBuildersKt.buildContactSummarySubtitle(this.checkInSession)));
    }
}
