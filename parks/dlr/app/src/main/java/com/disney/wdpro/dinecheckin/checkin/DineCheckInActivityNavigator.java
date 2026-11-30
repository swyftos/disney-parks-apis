package com.disney.wdpro.dinecheckin.checkin;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.l;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragmentDirections;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragmentDirections;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.n0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0010R\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u00040\u00040\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u00020$*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityNavigator;", "", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;", "activity", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "walkUpResponse", "", "navigateToConfirmation", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "navigateToMenu", "(Ljava/lang/String;)V", "errorTitle", "errorSubtitle", "navigateToErrorFromQuestionnaire", "(Ljava/lang/String;Ljava/lang/String;)V", "navigateToErrorFromConfirmation", "()V", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "questionnaireType", "dismissFlow", "(Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;)V", CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, "navigateToCompletionDeepLink", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "weakActivity", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/c;", "Lu8/n0;", "getMainNavController", "(Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;)Lu8/n0;", "mainNavController", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInActivityNavigator {
    public static final int $stable = 8;

    @Nullable
    private final com.disney.wdpro.aligator.c navigator;

    @NotNull
    private final WeakReference<CheckInActivity> weakActivity;

    @Inject
    public DineCheckInActivityNavigator(@NotNull NavigatorProvider navigatorProvider, @NotNull CheckInActivity checkInActivity) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(checkInActivity, "activity");
        this.weakActivity = new WeakReference<>(checkInActivity);
        this.navigator = navigatorProvider.getNavigator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final n0 getMainNavController(CheckInActivity checkInActivity) {
        return u8.b.a(checkInActivity, R.id.check_in_nav_host_fragment);
    }

    public static /* synthetic */ void navigateToConfirmation$default(DineCheckInActivityNavigator dineCheckInActivityNavigator, AddWalkUpResponse addWalkUpResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            addWalkUpResponse = null;
        }
        dineCheckInActivityNavigator.navigateToConfirmation(addWalkUpResponse);
    }

    public static /* synthetic */ void navigateToErrorFromQuestionnaire$default(DineCheckInActivityNavigator dineCheckInActivityNavigator, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        dineCheckInActivityNavigator.navigateToErrorFromQuestionnaire(str, str2);
    }

    public final void dismissFlow(@NotNull QuestionnaireType questionnaireType) {
        com.disney.wdpro.support.activities.f fVar;
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        if (questionnaireType == QuestionnaireType.WALK_UP && (fVar = (CheckInActivity) this.weakActivity.get()) != null) {
            fVar.setResult(-1);
        }
        CheckInActivity checkInActivity = this.weakActivity.get();
        if (checkInActivity != null) {
            checkInActivity.finish();
        }
    }

    public final void navigateToCompletionDeepLink(@NotNull String completionDeepLink) {
        Intrinsics.checkNotNullParameter(completionDeepLink, CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK);
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar != null) {
            Context applicationContext = cVar.h().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            o0.e(cVar, applicationContext, completionDeepLink);
        }
    }

    public final void navigateToConfirmation(@Nullable AddWalkUpResponse walkUpResponse) {
        n0 mainNavController;
        QuestionnaireFragmentDirections.ActionToDineCheckInConfirmationFragment actionToDineCheckInConfirmationFragment = QuestionnaireFragmentDirections.actionToDineCheckInConfirmationFragment(walkUpResponse);
        Intrinsics.checkNotNullExpressionValue(actionToDineCheckInConfirmationFragment, "actionToDineCheckInConfirmationFragment(...)");
        CheckInActivity checkInActivity = this.weakActivity.get();
        if (checkInActivity == null || (mainNavController = getMainNavController(checkInActivity)) == null) {
            return;
        }
        mainNavController.O(actionToDineCheckInConfirmationFragment);
    }

    public final void navigateToErrorFromConfirmation() {
        n0 mainNavController;
        CheckInConfirmationFragmentDirections.ConfirmationToErrorFragment confirmationToErrorFragment = CheckInConfirmationFragmentDirections.confirmationToErrorFragment(null, null);
        Intrinsics.checkNotNullExpressionValue(confirmationToErrorFragment, "confirmationToErrorFragment(...)");
        CheckInActivity checkInActivity = this.weakActivity.get();
        if (checkInActivity == null || (mainNavController = getMainNavController(checkInActivity)) == null) {
            return;
        }
        mainNavController.O(confirmationToErrorFragment);
    }

    public final void navigateToErrorFromQuestionnaire(@Nullable String errorTitle, @Nullable String errorSubtitle) {
        n0 mainNavController;
        QuestionnaireFragmentDirections.ActionToDineCheckInErrorFragment actionToDineCheckInErrorFragment = QuestionnaireFragmentDirections.actionToDineCheckInErrorFragment(errorSubtitle, errorTitle);
        Intrinsics.checkNotNullExpressionValue(actionToDineCheckInErrorFragment, "actionToDineCheckInErrorFragment(...)");
        CheckInActivity checkInActivity = this.weakActivity.get();
        if (checkInActivity == null || (mainNavController = getMainNavController(checkInActivity)) == null) {
            return;
        }
        mainNavController.O(actionToDineCheckInErrorFragment);
    }

    public final void navigateToMenu(@NotNull String facilityId) {
        String string;
        Resources resources;
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar != null) {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b("//" + l.RESTAURANT_MENU.getLink());
            CheckInActivity checkInActivity = this.weakActivity.get();
            if (checkInActivity == null || (resources = checkInActivity.getResources()) == null || (string = resources.getString(R.string.deeplink_schema)) == null) {
                string = "";
            }
            cVar.o(bVar.m(string).i(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, facilityId).k());
        }
    }
}
