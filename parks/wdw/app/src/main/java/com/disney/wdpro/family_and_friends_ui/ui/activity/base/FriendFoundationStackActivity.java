package com.disney.wdpro.family_and_friends_ui.ui.activity.base;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.support.accessibility.a;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.support.util.v;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.q;
import h80.g;
import h80.i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 I2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001IB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0006J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\u0019\u0010(\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010)J\u0019\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0006J\u0017\u00104\u001a\u00020\u00072\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J'\u00108\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u00109R\"\u0010:\u001a\u00020\u00138\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0015\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendFoundationStackActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/widget/q;", "Lcom/disney/wdpro/support/accessibility/a;", "Lj80/a;", "<init>", "()V", "", "resolveViews", "disableSlidingPanelSwipe", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "navigateToPendingFragmentIfNeeded", "onDismiss", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "resolveSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", AlertDialogFragment.TITLE, "setScreenTitle", "(Ljava/lang/CharSequence;)V", "hideHeader", "hideHeaderNoAnimation", "showHeader", "hideHeaderTitle", "showHeaderTitle", "showHeaderDivider", "hideHeaderDivider", "", "opacity", "setHeaderOpacity", "(F)V", "enableHeaderAndSwipe", "disableHeaderAndSwipe", "", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "setScreenTitleContentDescriptionWithoutHeading", "msg", "announceScreenName", "Lj80/b;", "panelActions", "attachActionListener", "(Lj80/b;)V", "enableConfirmPanel", "disableConfirmPanel", "", "preventBackPress", "(Z)V", "yesCancelButtonText", "noButtonText", "changeConfirmPanelTexts", "(III)V", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Landroid/view/View;", "fragmentContainer", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "snowballHeaderContainer", "Landroid/view/ViewGroup;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FriendFoundationStackActivity extends f implements q, a, j80.a {

    @NotNull
    public static final String PENDING_NAVIGATION_KEY = "PendingNavigation";
    protected View fragmentContainer;
    protected SnowballHeader snowballHeader;

    @Nullable
    private ViewGroup snowballHeaderContainer;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.STACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.FOUNDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void disableSlidingPanelSwipe() {
        DisneySlidingUpPanelLayout disneySlidingUpPanelLayoutFindViewById = findViewById(g.sliding_layout);
        if (disneySlidingUpPanelLayoutFindViewById != null) {
            disneySlidingUpPanelLayoutFindViewById.setTouchEnabled(false);
        }
        View viewFindViewById = findViewById(g.img_pulldown_button);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
            viewFindViewById.setClickable(false);
            viewFindViewById.setAlpha(0.0f);
        }
    }

    private final void resolveViews() {
        disableSlidingPanelSwipe();
        View viewFindViewById = findViewById(g.snowball_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setSnowballHeader((SnowballHeader) viewFindViewById);
        this.snowballHeaderContainer = (ViewGroup) findViewById(g.snowball_header_container);
        View viewFindViewById2 = findViewById(g.fragment_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setFragmentContainer(viewFindViewById2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        b.H(this, msg);
    }

    public void attachActionListener(@Nullable j80.b panelActions) {
    }

    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
    }

    public void disableConfirmPanel() {
    }

    public void disableHeaderAndSwipe(float opacity) {
        resolveSnowballHeader().disable(opacity);
    }

    public void enableConfirmPanel() {
    }

    public void enableHeaderAndSwipe() {
        resolveSnowballHeader().enable();
    }

    @NotNull
    protected final View getFragmentContainer() {
        View view = this.fragmentContainer;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragmentContainer");
        return null;
    }

    public int getLayoutResourceId() {
        return i.foundation_activity;
    }

    @NotNull
    protected final SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void hideHeader() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            getStackComponent().showHeader();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resolveSnowballHeader().setVisibility(0);
        }
    }

    public void hideHeaderDivider() {
        View dividerView = getSnowballHeader().getDividerView();
        if (dividerView != null) {
            dividerView.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void hideHeaderNoAnimation() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            getStackComponent().hideHeaderNoAnimation();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resolveSnowballHeader().setVisibility(8);
        }
    }

    public void hideHeaderTitle() {
        getSnowballHeader().setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void navigateToPendingFragmentIfNeeded() {
        FragmentNavigationEntry parcelableExtra = getIntent().getParcelableExtra(PENDING_NAVIGATION_KEY);
        if (parcelableExtra != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v((Fragment) parcelableExtra.getTarget()).m().navigate();
        }
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        resolveViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        v.b(this);
        supportFinishAfterTransition();
    }

    public void preventBackPress(boolean preventBackPress) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    protected SnowballHeader resolveSnowballHeader() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return getStackComponent().getToolbar();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        SnowballHeader snowballHeaderFindViewById = findViewById(g.snowball_header);
        if (snowballHeaderFindViewById != null) {
            return snowballHeaderFindViewById;
        }
        throw new IllegalStateException("snowball_header is missing; Baymax foundation screens must use R.layout.foundation_activity");
    }

    protected final void setFragmentContainer(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.fragmentContainer = view;
    }

    public void setHeaderOpacity(float opacity) {
        getSnowballHeader().setAlpha(opacity);
    }

    public void setScreenTitle(@Nullable CharSequence title) {
        getSnowballHeader().setHeaderTitle(title);
    }

    public void setScreenTitleContentDescription(@Nullable String title) {
        getSnowballHeader().setTitleContentDescription(title);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(@Nullable String title) {
        getSnowballHeader().setScreenTitleContentDescriptionWithoutHeading(title);
    }

    protected final void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void showHeader() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            getStackComponent().showHeader();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resolveSnowballHeader().setVisibility(0);
        }
    }

    public void showHeaderDivider() {
        View dividerView = getSnowballHeader().getDividerView();
        if (dividerView != null) {
            dividerView.setVisibility(0);
        }
    }

    public void showHeaderTitle() {
        getSnowballHeader().setVisibility(0);
    }
}
