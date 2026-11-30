package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.MarketingRules;
import com.disney.wdpro.profile_ui.model.Rule;
import com.disney.wdpro.service.model.Address;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\u0002\b\u0014H\u0016R\u0016\u0010\u0002\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/LegalRulesService;", "Lcom/disney/wdpro/profile_ui/model/MarketingRules;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "kotlin.jvm.PlatformType", "notApplied", "com/disney/wdpro/profile_ui/manager/LegalRulesService$notApplied$1", "Lcom/disney/wdpro/profile_ui/manager/LegalRulesService$notApplied$1;", "applied", "com/disney/wdpro/profile_ui/manager/LegalRulesService$applied$1", "Lcom/disney/wdpro/profile_ui/manager/LegalRulesService$applied$1;", "californiaRegistrationRule", "", "address", "Lcom/disney/wdpro/service/model/Address;", "rule", "Lkotlin/Function1;", "Lcom/disney/wdpro/profile_ui/model/Rule;", "Lkotlin/ExtensionFunctionType;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LegalRulesService implements MarketingRules {

    @NotNull
    private final LegalRulesService$applied$1 applied;
    private final Context context;

    @NotNull
    private final LegalRulesService$notApplied$1 notApplied;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.profile_ui.manager.LegalRulesService$notApplied$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.disney.wdpro.profile_ui.manager.LegalRulesService$applied$1] */
    @Inject
    public LegalRulesService(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context.getApplicationContext();
        this.notApplied = new Rule() { // from class: com.disney.wdpro.profile_ui.manager.LegalRulesService$notApplied$1
            @Override // com.disney.wdpro.profile_ui.model.Rule
            public boolean applyRule(Function1<? super Boolean, Unit> action) {
                Intrinsics.checkNotNullParameter(action, "action");
                action.invoke(Boolean.FALSE);
                return false;
            }
        };
        this.applied = new Rule() { // from class: com.disney.wdpro.profile_ui.manager.LegalRulesService$applied$1
            @Override // com.disney.wdpro.profile_ui.model.Rule
            public boolean applyRule(Function1<? super Boolean, Unit> action) {
                Intrinsics.checkNotNullParameter(action, "action");
                action.invoke(Boolean.TRUE);
                return true;
            }
        };
    }

    @Override // com.disney.wdpro.profile_ui.model.MarketingRules
    public void californiaRegistrationRule(@Nullable Address address, @NotNull Function1<? super Rule, Unit> rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        String string = this.context.getString(R.string.california_state_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(string, address != null ? address.getStateOrProvince() : null)) {
            rule.invoke(this.applied);
        } else {
            rule.invoke(this.notApplied);
        }
    }
}
