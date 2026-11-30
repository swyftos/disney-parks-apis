package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.service.business.APIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J+\u0010\u0006\u001a\u00020\u00072!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/Rule;", "", "ifApplicable", "", "action", "Lkotlin/Function0;", "applyRule", "", "Lkotlin/Function1;", "Lkotlin/ParameterName;", APIConstants.JsonKeys.NAME, "isApplied", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Rule {
    /* JADX INFO: Access modifiers changed from: private */
    static Unit ifApplicable$lambda$0(Function0 function0, boolean z) {
        if (z) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    boolean applyRule(Function1<? super Boolean, Unit> action);

    default void ifApplicable(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        applyRule(new Function1() { // from class: com.disney.wdpro.profile_ui.model.h
            public final Object invoke(Object obj) {
                return Rule.ifApplicable$lambda$0(action, ((Boolean) obj).booleanValue());
            }
        });
    }
}
