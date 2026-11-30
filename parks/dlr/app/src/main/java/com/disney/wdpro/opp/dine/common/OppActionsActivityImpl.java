package com.disney.wdpro.opp.dine.common;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.r;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 X2\u00020\u0001:\bXYZ[\\]^_Bo\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010\"J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0016H\u0016¢\u0006\u0004\b'\u0010\u0018J\u0017\u0010*\u001a\u00020\u00162\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+JE\u00104\u001a\u00020\u00162\u0006\u0010-\u001a\u00020,2\b\u0010\u001e\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0004\b6\u0010\u0018J\u000f\u00107\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u0010\u0018J\u001d\u00109\u001a\u00020\u00162\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0016¢\u0006\u0004\b9\u0010\u001cJ\u000f\u0010:\u001a\u00020\u0016H\u0016¢\u0006\u0004\b:\u0010\u0018J\u0011\u0010;\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010\u0018J\u0019\u0010>\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b>\u0010&J\u000f\u0010?\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010\u0018J\u0017\u0010A\u001a\u00020\u00162\u0006\u0010@\u001a\u00020(H\u0016¢\u0006\u0004\bA\u0010+J\u0017\u0010C\u001a\u00020(2\u0006\u0010B\u001a\u00020(H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020,H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0016H\u0016¢\u0006\u0004\bG\u0010\u0018J\u000f\u0010H\u001a\u00020\u0016H\u0016¢\u0006\u0004\bH\u0010\u0018J\u000f\u0010I\u001a\u00020\u0016H\u0016¢\u0006\u0004\bI\u0010\u0018J\u000f\u0010J\u001a\u00020(H\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0016H\u0016¢\u0006\u0004\bL\u0010\u0018R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010PR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010QR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010RR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010SR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010TR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00040U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006`"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Landroidx/fragment/app/r;", "fragmentActivity", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ActivityPanelBehavior;", "activityPanelBehavior", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$BackPressBlocker;", "blockBackPressBehavior", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$NowBrickSetter;", "nowBrickSetter", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ArrivalWindowSelectedSetter;", "arrivalWindowSelected", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$VNManagerActions;", "vnManagerActions", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$RecommendArrivalWindowActions;", "recommendArrivalWindowActions", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;", "orderDetailActions", "<init>", "(Lcom/disney/wdpro/support/widget/SnowballHeader;Landroidx/fragment/app/r;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ActivityPanelBehavior;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$BackPressBlocker;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$NowBrickSetter;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ArrivalWindowSelectedSetter;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$VNManagerActions;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$RecommendArrivalWindowActions;Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;)V", "", "showHeader", "()V", "Lkotlin/Function0;", "navigationListener", "setNavigationClickListener", "(Lkotlin/jvm/functions/Function0;)V", "", "title", "setHeaderTitle", "(Ljava/lang/CharSequence;)V", "contentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "Landroid/view/View;", "view", "addHeaderRightView", "(Landroid/view/View;)V", "removeAllHeaderRightViews", "", "show", "showHideHeader", "(Z)V", "", "message", "tag", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "withRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "enableHeader", "disableHeader", "listener", "showBackNavigation", "clearNavigationIcon", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "enableConfirmPanel", "focusCloseButtonInAccessibilityMode", "disableConfirmPanel", "block", "blockBackPress", "currentState", "getNowBrickSelected", "(Z)Z", "getArrivalWindowSelected", "()Ljava/lang/String;", "clearArrivalWindowSelection", "pauseVNManagerActivity", "resumeVNManagerActivity", "recommendedArrivalWindowSelected", "()Z", "navigateToCompletionDeeplink", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ActivityPanelBehavior;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$BackPressBlocker;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$NowBrickSetter;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ArrivalWindowSelectedSetter;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$VNManagerActions;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$RecommendArrivalWindowActions;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;", "Ljava/lang/ref/WeakReference;", "weakFragmentActivity", "Ljava/lang/ref/WeakReference;", "Companion", "BackPressBlocker", "NowBrickSetter", "ArrivalWindowSelectedSetter", "VNManagerActions", "ActivityPanelBehavior", "RecommendArrivalWindowActions", "OrderDetailActions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppActionsActivityImpl implements OppActionsActivity {
    private static final long DEFAULT_POST_DELAY = 2000;

    @Nullable
    private final ActivityPanelBehavior activityPanelBehavior;

    @Nullable
    private final ArrivalWindowSelectedSetter arrivalWindowSelected;

    @Nullable
    private final BackPressBlocker blockBackPressBehavior;

    @Nullable
    private final NowBrickSetter nowBrickSetter;

    @Nullable
    private final OrderDetailActions orderDetailActions;

    @Nullable
    private final RecommendArrivalWindowActions recommendArrivalWindowActions;

    @Nullable
    private final SnowballHeader snowballHeader;

    @Nullable
    private final VNManagerActions vnManagerActions;

    @NotNull
    private final WeakReference<r> weakFragmentActivity;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ActivityPanelBehavior;", "", "enableConfirmPanel", "", "disableConfirmPanel", "focusCloseButtonInAccessibilityMode", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActivityPanelBehavior {
        void disableConfirmPanel();

        void enableConfirmPanel();

        void focusCloseButtonInAccessibilityMode();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ArrivalWindowSelectedSetter;", "", "getArrivalWindowSelected", "", "clearArrivalWindowSelection", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ArrivalWindowSelectedSetter {
        void clearArrivalWindowSelection();

        @NotNull
        String getArrivalWindowSelected();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$BackPressBlocker;", "", "blockBackPress", "", "block", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface BackPressBlocker {
        void blockBackPress(boolean block);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$NowBrickSetter;", "", "nowBrickSelected", "", "currentState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NowBrickSetter {
        boolean nowBrickSelected(boolean currentState);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;", "", "navigateToCompletionDeeplink", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OrderDetailActions {
        void navigateToCompletionDeeplink();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$RecommendArrivalWindowActions;", "", "recommendedArrivalWindowSelected", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RecommendArrivalWindowActions {
        boolean recommendedArrivalWindowSelected();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$VNManagerActions;", "", "pauseVNManager", "", "resumeVNManager", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface VNManagerActions {
        void pauseVNManager();

        void resumeVNManager();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar) {
        this(snowballHeader, rVar, null, null, null, null, null, null, null, 508, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusCloseButtonInAccessibilityMode$lambda$0(OppActionsActivityImpl oppActionsActivityImpl) {
        ActivityPanelBehavior activityPanelBehavior = oppActionsActivityImpl.activityPanelBehavior;
        if (activityPanelBehavior != null) {
            activityPanelBehavior.focusCloseButtonInAccessibilityMode();
        }
    }

    private final void showHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.show();
        }
        enableHeader();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void addHeaderRightView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        removeAllHeaderRightViews();
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.addRightView(view);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void blockBackPress(boolean block) {
        BackPressBlocker backPressBlocker = this.blockBackPressBehavior;
        if (backPressBlocker != null) {
            backPressBlocker.blockBackPress(block);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void clearArrivalWindowSelection() {
        ArrivalWindowSelectedSetter arrivalWindowSelectedSetter = this.arrivalWindowSelected;
        if (arrivalWindowSelectedSetter != null) {
            arrivalWindowSelectedSetter.clearArrivalWindowSelection();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void clearNavigationIcon() {
        Toolbar toolbar;
        Toolbar toolbar2;
        TextSwitcher headerViewTitle;
        Toolbar toolbar3;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null && (toolbar3 = snowballHeader.getToolbar()) != null) {
            toolbar3.setNavigationIcon((Drawable) null);
        }
        SnowballHeader snowballHeader2 = this.snowballHeader;
        if (snowballHeader2 != null && (headerViewTitle = snowballHeader2.getHeaderViewTitle()) != null) {
            headerViewTitle.setPadding(0, 0, 0, 0);
        }
        SnowballHeader snowballHeader3 = this.snowballHeader;
        if (snowballHeader3 != null && (toolbar2 = snowballHeader3.getToolbar()) != null) {
            toolbar2.setNavigationOnClickListener((View.OnClickListener) null);
        }
        SnowballHeader snowballHeader4 = this.snowballHeader;
        if (snowballHeader4 == null || (toolbar = snowballHeader4.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationContentDescription((CharSequence) null);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void disableConfirmPanel() {
        ActivityPanelBehavior activityPanelBehavior = this.activityPanelBehavior;
        if (activityPanelBehavior != null) {
            activityPanelBehavior.disableConfirmPanel();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void disableHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.enable();
        }
        SnowballHeader snowballHeader2 = this.snowballHeader;
        if (snowballHeader2 != null) {
            snowballHeader2.disable(0.7f);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void enableConfirmPanel() {
        ActivityPanelBehavior activityPanelBehavior = this.activityPanelBehavior;
        if (activityPanelBehavior != null) {
            activityPanelBehavior.enableConfirmPanel();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void enableHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.enable();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void focusCloseButtonInAccessibilityMode(@Nullable View view) {
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.common.c
                @Override // java.lang.Runnable
                public final void run() {
                    OppActionsActivityImpl.focusCloseButtonInAccessibilityMode$lambda$0(this.a);
                }
            }, DEFAULT_POST_DELAY);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    @NotNull
    public String getArrivalWindowSelected() {
        String arrivalWindowSelected;
        ArrivalWindowSelectedSetter arrivalWindowSelectedSetter = this.arrivalWindowSelected;
        return (arrivalWindowSelectedSetter == null || (arrivalWindowSelected = arrivalWindowSelectedSetter.getArrivalWindowSelected()) == null) ? "" : arrivalWindowSelected;
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public boolean getNowBrickSelected(boolean currentState) {
        NowBrickSetter nowBrickSetter = this.nowBrickSetter;
        if (nowBrickSetter != null) {
            return nowBrickSetter.nowBrickSelected(currentState);
        }
        return false;
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    @Nullable
    public SnowballHeader getSnowballHeader() {
        return this.snowballHeader;
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void navigateToCompletionDeeplink() {
        OrderDetailActions orderDetailActions = this.orderDetailActions;
        if (orderDetailActions != null) {
            orderDetailActions.navigateToCompletionDeeplink();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void pauseVNManagerActivity() {
        VNManagerActions vNManagerActions = this.vnManagerActions;
        if (vNManagerActions != null) {
            vNManagerActions.pauseVNManager();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public boolean recommendedArrivalWindowSelected() {
        RecommendArrivalWindowActions recommendArrivalWindowActions = this.recommendArrivalWindowActions;
        if (recommendArrivalWindowActions != null) {
            return recommendArrivalWindowActions.recommendedArrivalWindowSelected();
        }
        return false;
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void removeAllHeaderRightViews() {
        RelativeLayout rightViewContainer;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null || (rightViewContainer = snowballHeader.getRightViewContainer()) == null) {
            return;
        }
        rightViewContainer.removeAllViews();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void resumeVNManagerActivity() {
        VNManagerActions vNManagerActions = this.vnManagerActions;
        if (vNManagerActions != null) {
            vNManagerActions.resumeVNManager();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void setHeaderTitle(@NotNull CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        setHeaderTitle(title, "");
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void setNavigationClickListener(@NotNull final Function0<Unit> navigationListener) {
        Toolbar toolbar;
        Intrinsics.checkNotNullParameter(navigationListener, "navigationListener");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null || (toolbar = snowballHeader.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.common.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                navigationListener.invoke();
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void showBackNavigation(@NotNull final Function0<Unit> listener) {
        Toolbar toolbar;
        Intrinsics.checkNotNullParameter(listener, "listener");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null || (toolbar = snowballHeader.getToolbar()) == null) {
            return;
        }
        this.snowballHeader.setNavigationIcon(R.drawable.ic_close_btn);
        toolbar.setNavigationContentDescription(R.string.mobile_order_home_back);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.common.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void showErrorBanner(@NotNull String message, @Nullable String title, @Nullable String tag, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, boolean withRetry, @Nullable ErrorBannerFragment.d errorBannerListener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hierarchy, "hierarchy");
        if (tag == null) {
            tag = "OppDine";
        }
        r rVar = this.weakFragmentActivity.get();
        if (rVar == null) {
            return;
        }
        com.disney.wdpro.support.dialog.c.b bVarX = new com.disney.wdpro.support.dialog.c.b(message, tag, rVar).g().w(com.disney.wdpro.support.dialog.c.a.ERROR).x(hierarchy);
        if (title != null && title.length() > 0) {
            bVarX.C(title);
        }
        if (withRetry) {
            bVarX.B();
        }
        if (errorBannerListener != null) {
            bVarX.c(errorBannerListener);
        }
        bVarX.y();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void showHideHeader(boolean show) {
        if (show) {
            showHeader();
            return;
        }
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.hide();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior) {
        this(snowballHeader, rVar, activityPanelBehavior, null, null, null, null, null, null, 504, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivity
    public void setHeaderTitle(@NotNull CharSequence title, @NotNull CharSequence contentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        if (this.snowballHeader == null) {
            return;
        }
        if (title.length() <= 0) {
            this.snowballHeader.hide();
            return;
        }
        this.snowballHeader.setHeaderTitle(title.toString());
        showHeader();
        if (!TextUtils.isEmpty(contentDescription)) {
            this.snowballHeader.setTitleContentDescription(contentDescription.toString());
        } else {
            SnowballHeader snowballHeader = this.snowballHeader;
            snowballHeader.setTitleContentDescription(OppDineUtils.getHeaderContentDescription(snowballHeader.getContext(), title.toString()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior, @Nullable BackPressBlocker backPressBlocker) {
        this(snowballHeader, rVar, activityPanelBehavior, backPressBlocker, null, null, null, null, null, 496, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior, @Nullable BackPressBlocker backPressBlocker, @Nullable NowBrickSetter nowBrickSetter) {
        this(snowballHeader, rVar, activityPanelBehavior, backPressBlocker, nowBrickSetter, null, null, null, null, 480, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior, @Nullable BackPressBlocker backPressBlocker, @Nullable NowBrickSetter nowBrickSetter, @Nullable ArrivalWindowSelectedSetter arrivalWindowSelectedSetter) {
        this(snowballHeader, rVar, activityPanelBehavior, backPressBlocker, nowBrickSetter, arrivalWindowSelectedSetter, null, null, null, 448, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior, @Nullable BackPressBlocker backPressBlocker, @Nullable NowBrickSetter nowBrickSetter, @Nullable ArrivalWindowSelectedSetter arrivalWindowSelectedSetter, @Nullable VNManagerActions vNManagerActions) {
        this(snowballHeader, rVar, activityPanelBehavior, backPressBlocker, nowBrickSetter, arrivalWindowSelectedSetter, vNManagerActions, null, null, 384, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior, @Nullable BackPressBlocker backPressBlocker, @Nullable NowBrickSetter nowBrickSetter, @Nullable ArrivalWindowSelectedSetter arrivalWindowSelectedSetter, @Nullable VNManagerActions vNManagerActions, @Nullable RecommendArrivalWindowActions recommendArrivalWindowActions) {
        this(snowballHeader, rVar, activityPanelBehavior, backPressBlocker, nowBrickSetter, arrivalWindowSelectedSetter, vNManagerActions, recommendArrivalWindowActions, null, 256, null);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
    }

    @JvmOverloads
    public OppActionsActivityImpl(@Nullable SnowballHeader snowballHeader, @NotNull r rVar, @Nullable ActivityPanelBehavior activityPanelBehavior, @Nullable BackPressBlocker backPressBlocker, @Nullable NowBrickSetter nowBrickSetter, @Nullable ArrivalWindowSelectedSetter arrivalWindowSelectedSetter, @Nullable VNManagerActions vNManagerActions, @Nullable RecommendArrivalWindowActions recommendArrivalWindowActions, @Nullable OrderDetailActions orderDetailActions) {
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
        this.snowballHeader = snowballHeader;
        this.activityPanelBehavior = activityPanelBehavior;
        this.blockBackPressBehavior = backPressBlocker;
        this.nowBrickSetter = nowBrickSetter;
        this.arrivalWindowSelected = arrivalWindowSelectedSetter;
        this.vnManagerActions = vNManagerActions;
        this.recommendArrivalWindowActions = recommendArrivalWindowActions;
        this.orderDetailActions = orderDetailActions;
        this.weakFragmentActivity = new WeakReference<>(rVar);
    }

    public /* synthetic */ OppActionsActivityImpl(SnowballHeader snowballHeader, r rVar, ActivityPanelBehavior activityPanelBehavior, BackPressBlocker backPressBlocker, NowBrickSetter nowBrickSetter, ArrivalWindowSelectedSetter arrivalWindowSelectedSetter, VNManagerActions vNManagerActions, RecommendArrivalWindowActions recommendArrivalWindowActions, OrderDetailActions orderDetailActions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(snowballHeader, rVar, (i & 4) != 0 ? null : activityPanelBehavior, (i & 8) != 0 ? null : backPressBlocker, (i & 16) != 0 ? null : nowBrickSetter, (i & 32) != 0 ? null : arrivalWindowSelectedSetter, (i & 64) != 0 ? null : vNManagerActions, (i & 128) != 0 ? null : recommendArrivalWindowActions, (i & 256) != 0 ? null : orderDetailActions);
    }
}
