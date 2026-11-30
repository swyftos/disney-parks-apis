package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J*\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052$\b\u0002\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR2\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserValidation;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "sortOrder", "", "precondition", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "getSortOrder", "()I", "getPrecondition", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "component1", "component2", "copy", "(ILkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserValidation;", "equals", "", "other", "hashCode", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserValidation implements ValidationModel<ARPlusUserRestriction, UserPrecondition> {
    public static final int $stable = 8;

    @NotNull
    private final Function2<ARPlusUserRestriction, Continuation<? super UserPrecondition>, Object> precondition;
    private final int sortOrder;

    /* JADX WARN: Multi-variable type inference failed */
    public UserValidation(int i, @NotNull Function2<? super ARPlusUserRestriction, ? super Continuation<? super UserPrecondition>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "precondition");
        this.sortOrder = i;
        this.precondition = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserValidation copy$default(UserValidation userValidation, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userValidation.sortOrder;
        }
        if ((i2 & 2) != 0) {
            function2 = userValidation.precondition;
        }
        return userValidation.copy(i, function2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    @NotNull
    public final Function2<ARPlusUserRestriction, Continuation<? super UserPrecondition>, Object> component2() {
        return this.precondition;
    }

    @NotNull
    public final UserValidation copy(int sortOrder, @NotNull Function2<? super ARPlusUserRestriction, ? super Continuation<? super UserPrecondition>, ? extends Object> precondition) {
        Intrinsics.checkNotNullParameter(precondition, "precondition");
        return new UserValidation(sortOrder, precondition);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserValidation)) {
            return false;
        }
        UserValidation userValidation = (UserValidation) other;
        return this.sortOrder == userValidation.sortOrder && Intrinsics.areEqual(this.precondition, userValidation.precondition);
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.ValidationModel
    @NotNull
    public Function2<ARPlusUserRestriction, Continuation<? super UserPrecondition>, Object> getPrecondition() {
        return this.precondition;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.ValidationModel
    public int getSortOrder() {
        return this.sortOrder;
    }

    public int hashCode() {
        return (Integer.hashCode(this.sortOrder) * 31) + this.precondition.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserValidation(sortOrder=" + this.sortOrder + ", precondition=" + this.precondition + ")";
    }

    public /* synthetic */ UserValidation(int i, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, function2);
    }
}
