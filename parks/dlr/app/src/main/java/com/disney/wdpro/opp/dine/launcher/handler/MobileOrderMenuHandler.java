package com.disney.wdpro.opp.dine.launcher.handler;

import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0001!JG\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH&¢\u0006\u0004\b\u001d\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010 ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler;", "", "", "facilityId", "Ljava/lang/Class;", "parentClass", "", "isQrCode", "isDeeplink", "Lro/x;", "finderItem", "isArrivalWindowOfferIdAvailable", "", "init", "(Ljava/lang/String;Ljava/lang/Class;ZZLro/x;Z)V", "getFacilityId", "()Ljava/lang/String;", "getFinderItem", "()Lro/x;", "Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler$Listener;", "actions", "fetchMenu", "(Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler$Listener;)V", "startOrderFromTutorial", "()V", "", "errorType", "trackActionMenuError", "(I)V", "registerForBusEvent", "unregisterForBusEvent", "isShowingNotAvailableTime", "(Z)V", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderMenuHandler {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler$Listener;", "", "navigateToMenu", "", "displayLoader", "hideLoader", "displayErrorMessage", "errorModel", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "header", "", "showTutorial", "tutorialHeaderTitle", "tutorialInterstitialRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void displayErrorMessage(@NotNull MenuErrorRecyclerModel errorModel, @NotNull String header);

        void displayLoader();

        void hideLoader();

        void navigateToMenu();

        void showTutorial(@Nullable String tutorialHeaderTitle, @Nullable TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel);
    }

    void fetchMenu(@NotNull Listener actions);

    @Nullable
    String getFacilityId();

    @Nullable
    x getFinderItem();

    void init(@Nullable String facilityId, @NotNull Class<?> parentClass, boolean isQrCode, boolean isDeeplink, @Nullable x finderItem, boolean isArrivalWindowOfferIdAvailable);

    void isShowingNotAvailableTime(boolean isShowingNotAvailableTime);

    void registerForBusEvent();

    void startOrderFromTutorial();

    void trackActionMenuError(int errorType);

    void unregisterForBusEvent();
}
