package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.service.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/MarketingRules;", "", "californiaRegistrationRule", "", "address", "Lcom/disney/wdpro/service/model/Address;", "rule", "Lkotlin/Function1;", "Lcom/disney/wdpro/profile_ui/model/Rule;", "Lkotlin/ExtensionFunctionType;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MarketingRules {
    void californiaRegistrationRule(@Nullable Address address, @NotNull Function1<? super Rule, Unit> rule);
}
