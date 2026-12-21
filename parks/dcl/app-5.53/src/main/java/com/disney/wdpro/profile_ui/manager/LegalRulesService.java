package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.model.MarketingRules;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegalRulesService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/LegalRulesService;", "Lcom/disney/wdpro/profile_ui/model/MarketingRules;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "com/disney/wdpro/profile_ui/manager/LegalRulesService$notApplied$1", "notApplied", "Lcom/disney/wdpro/profile_ui/manager/LegalRulesService$notApplied$1;", "com/disney/wdpro/profile_ui/manager/LegalRulesService$applied$1", "applied", "Lcom/disney/wdpro/profile_ui/manager/LegalRulesService$applied$1;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LegalRulesService implements MarketingRules {
    private final LegalRulesService$applied$1 applied;
    private final Context context;
    private final LegalRulesService$notApplied$1 notApplied;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.profile_ui.manager.LegalRulesService$notApplied$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.disney.wdpro.profile_ui.manager.LegalRulesService$applied$1] */
    @Inject
    public LegalRulesService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context.getApplicationContext();
        this.notApplied = new Object() { // from class: com.disney.wdpro.profile_ui.manager.LegalRulesService$notApplied$1
        };
        this.applied = new Object() { // from class: com.disney.wdpro.profile_ui.manager.LegalRulesService$applied$1
        };
    }
}
