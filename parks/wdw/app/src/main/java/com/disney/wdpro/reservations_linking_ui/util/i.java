package com.disney.wdpro.reservations_linking_ui.util;

import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/util/i;", "Ly80/d;", "Lcom/disney/wdpro/reservations_linking_ui/util/g;", "resortAccountLinkingValidator", "<init>", "(Lcom/disney/wdpro/reservations_linking_ui/util/g;)V", "Ly80/a;", "getValidator", "()Ly80/a;", "", "", "provideInitialValidationRegex", "()Ljava/util/List;", "Lcom/disney/wdpro/reservations_linking_ui/util/g;", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements y80.d {

    @NotNull
    private final g resortAccountLinkingValidator;

    @Inject
    public i(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "resortAccountLinkingValidator");
        this.resortAccountLinkingValidator = gVar;
    }

    @NotNull
    public y80.a getValidator() {
        return this.resortAccountLinkingValidator;
    }

    @Nullable
    public List<String> provideInitialValidationRegex() {
        return null;
    }
}
