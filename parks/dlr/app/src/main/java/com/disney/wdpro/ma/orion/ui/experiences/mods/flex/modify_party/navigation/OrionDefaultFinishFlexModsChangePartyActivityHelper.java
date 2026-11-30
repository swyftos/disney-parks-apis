package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation;

import android.content.Intent;
import androidx.appcompat.app.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionDefaultFinishFlexModsChangePartyActivityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFinishFlexModsChangePartyActivityHelper;", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyActivityResult;", "result", "", "finishActivity", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyActivityResult;)V", "Landroidx/appcompat/app/d;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDefaultFinishFlexModsChangePartyActivityHelper implements OrionFinishFlexModsChangePartyActivityHelper {
    public static final int $stable = 8;

    @Nullable
    private final d activity;

    public OrionDefaultFinishFlexModsChangePartyActivityHelper(@Nullable d dVar) {
        this.activity = dVar;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFinishFlexModsChangePartyActivityHelper
    public void finishActivity(@NotNull OrionFlexModsChangePartyActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intent intentPutExtra = new Intent().putExtra("changePartyActivityResultKey", result);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        d dVar = this.activity;
        if (dVar != null) {
            dVar.setResult(-1, intentPutExtra);
            dVar.finish();
        }
    }
}
