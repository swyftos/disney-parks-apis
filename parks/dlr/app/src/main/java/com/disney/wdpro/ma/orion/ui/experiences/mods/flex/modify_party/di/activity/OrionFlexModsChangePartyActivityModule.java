package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity;

import android.content.Context;
import androidx.appcompat.app.d;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionDefaultFinishFlexModsChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFinishFlexModsChangePartyActivityHelper;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivityModule;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "provideMAHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFinishFlexModsChangePartyActivityHelper;", "provideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFinishFlexModsChangePartyActivityHelper;", "provideOrionFinishFlexModsChangePartyActivityHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider", "Landroidx/appcompat/app/d;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsChangePartyActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final d activity;

    public OrionFlexModsChangePartyActivityModule(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.activity = dVar;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultPeptasiaIconColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R.color.hyperion_color_cool_grey_600);
    }

    @NotNull
    public final MAHeaderHelper provideMAHeaderHelper() {
        return new MASnowballHeaderHelper(this.activity);
    }

    @NotNull
    public final OrionFinishFlexModsChangePartyActivityHelper provideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_release() {
        return new OrionDefaultFinishFlexModsChangePartyActivityHelper(this.activity);
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$orion_ui_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
