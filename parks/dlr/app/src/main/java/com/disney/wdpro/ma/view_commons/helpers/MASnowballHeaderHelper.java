package com.disney.wdpro.ma.view_commons.helpers;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextSwitcher;
import com.disney.wdpro.ma.support.core.common.DefaultMANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.view_commons.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0017H\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/helpers/MASnowballHeaderHelper;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "snowballHeaderContainer", "Lcom/google/android/material/appbar/AppBarLayout;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "screenName", "Landroid/widget/TextSwitcher;", "setTitle", "", "text", "", "content", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "setVisibility", "viewVisibility", "", "requestFocusOnHeader", "onFocusTask", "Lkotlin/Function0;", "setNavigationCloseIcon", "onNavigationClick", "removeNavigationCloseIcon", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASnowballHeaderHelper implements MAHeaderHelper {

    @Nullable
    private final TextSwitcher screenName;

    @Nullable
    private final SnowballHeader snowballHeader;

    @Nullable
    private final AppBarLayout snowballHeaderContainer;

    public MASnowballHeaderHelper(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.snowballHeaderContainer = activity.findViewById(R.id.toolbar_container);
        this.snowballHeader = activity.findViewById(R.id.toolbar);
        this.screenName = (TextSwitcher) activity.findViewById(R.id.snowball_header_screen_name);
    }

    @Override // com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper
    public void removeNavigationCloseIcon() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.setNavigationIcon((Drawable) null);
            snowballHeader.getToolbar().setNavigationContentDescription((CharSequence) null);
            snowballHeader.getToolbar().setNavigationOnClickListener((View.OnClickListener) null);
        }
    }

    @Override // com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper
    public void requestFocusOnHeader(@NotNull final Function0<Unit> onFocusTask) {
        Intrinsics.checkNotNullParameter(onFocusTask, "onFocusTask");
        TextSwitcher textSwitcher = this.screenName;
        if (textSwitcher != null) {
            textSwitcher.setFocusable(true);
        }
        TextSwitcher textSwitcher2 = this.screenName;
        if (textSwitcher2 != null) {
            textSwitcher2.setFocusableInTouchMode(true);
        }
        TextSwitcher textSwitcher3 = this.screenName;
        if (textSwitcher3 != null) {
            textSwitcher3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: k20.b
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    onFocusTask.invoke();
                }
            });
        }
        TextSwitcher textSwitcher4 = this.screenName;
        if (textSwitcher4 != null) {
            textSwitcher4.requestFocus();
        }
    }

    @Override // com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper
    public void setNavigationCloseIcon(@NotNull Function0<Unit> onNavigationClick) {
        Intrinsics.checkNotNullParameter(onNavigationClick, "onNavigationClick");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            DefaultMANavigationIconFactory defaultMANavigationIconFactory = new DefaultMANavigationIconFactory();
            Context context = snowballHeader.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MANavigationIconKt.setNavigationIconStyle(snowballHeader, defaultMANavigationIconFactory.getNavigationIcon(context, MANavigationIconFactory.MANavigationIconStyle.CLOSE), onNavigationClick);
        }
    }

    @Override // com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper
    @Deprecated(message = "Use instead `fun setTitle(content: TextWithAccessibility)` ")
    public void setTitle(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(text);
        }
    }

    @Override // com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper
    public void setVisibility(int viewVisibility) {
        AppBarLayout appBarLayout = this.snowballHeaderContainer;
        if (appBarLayout != null) {
            appBarLayout.setVisibility(viewVisibility);
        }
    }

    @Override // com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper
    public void setTitle(@NotNull TextWithAccessibility content) {
        Intrinsics.checkNotNullParameter(content, "content");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(content.getText());
        }
        SnowballHeader snowballHeader2 = this.snowballHeader;
        if (snowballHeader2 != null) {
            snowballHeader2.setTitleContentDescription(content.getAccessibilityText());
        }
    }
}
