package com.disney.wdpro.ma.orion.ui.common.snowball;

import android.view.View;
import android.widget.TextSwitcher;
import androidx.appcompat.app.d;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/snowball/DefaultOrionHeaderHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/snowball/OrionHeaderHelper;", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "", "text", "", "setTitle", "(Ljava/lang/String;)V", "", "viewVisibility", "setVisibility", "(I)V", "Lkotlin/Function0;", "onFocusTask", "requestFocusOnHeader", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/google/android/material/appbar/AppBarLayout;", "snowballHeaderContainer", "Lcom/google/android/material/appbar/AppBarLayout;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Landroid/widget/TextSwitcher;", "screenName", "Landroid/widget/TextSwitcher;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultOrionHeaderHelper implements OrionHeaderHelper {
    public static final int $stable = 8;

    @Nullable
    private final TextSwitcher screenName;

    @Nullable
    private final SnowballHeader snowballHeader;

    @Nullable
    private final AppBarLayout snowballHeaderContainer;

    public DefaultOrionHeaderHelper(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.snowballHeaderContainer = dVar.findViewById(R.id.toolbar_container);
        this.snowballHeader = dVar.findViewById(R.id.toolbar);
        this.screenName = (TextSwitcher) dVar.findViewById(R.id.snowball_header_screen_name);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.snowball.OrionHeaderHelper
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
            textSwitcher3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: v00.a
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

    @Override // com.disney.wdpro.ma.orion.ui.common.snowball.OrionHeaderHelper
    public void setTitle(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(text);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.snowball.OrionHeaderHelper
    public void setVisibility(int viewVisibility) {
        AppBarLayout appBarLayout = this.snowballHeaderContainer;
        if (appBarLayout != null) {
            appBarLayout.setVisibility(viewVisibility);
        }
    }
}
