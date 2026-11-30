package com.disney.wdpro.ma.orion.ui.purchase.individual.validation;

import android.content.SharedPreferences;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.support.core.versions.MAVersionStringProcessor;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB%\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidatorImpl;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Landroid/content/SharedPreferences;)V", "hasSeen", "", "markAsSeen", "", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIntroScreenNavigationValidatorImpl implements OrionIntroScreenNavigationValidator {

    @NotNull
    private static final String DEFAULT_VERSION = "1";

    @NotNull
    private static final String HAS_SEEN_INTRO_SCREEN_VERSION = "hasSeenIntroScreenVersion";

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicData;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public OrionIntroScreenNavigationValidatorImpl(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @OrionPreferences @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.dynamicData = magicAccessDynamicData;
        this.sharedPreferences = sharedPreferences;
    }

    @NotNull
    public /* bridge */ MAVersionStringProcessor.MAVersionStringResult compareWith(@NotNull String str, @NotNull String str2) {
        return super.compareWith(str, str2);
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidator
    public boolean hasSeen() {
        String contentVersion;
        OrionLandingIntro landingIntro;
        String string = this.sharedPreferences.getString(HAS_SEEN_INTRO_SCREEN_VERSION, "");
        String str = string != null ? string : "";
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicData.getDocument();
        if (orionCMSDocument == null || (landingIntro = orionCMSDocument.getLandingIntro()) == null || (contentVersion = landingIntro.getContentVersion()) == null) {
            contentVersion = DEFAULT_VERSION;
        }
        return compareWith(str, contentVersion).isEqualOrGreater();
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidator
    public void markAsSeen() {
        String contentVersion;
        OrionLandingIntro landingIntro;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicData.getDocument();
        if (orionCMSDocument == null || (landingIntro = orionCMSDocument.getLandingIntro()) == null || (contentVersion = landingIntro.getContentVersion()) == null) {
            contentVersion = DEFAULT_VERSION;
        }
        this.sharedPreferences.edit().putString(HAS_SEEN_INTRO_SCREEN_VERSION, contentVersion).apply();
    }
}
