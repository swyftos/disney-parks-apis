package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/PreconditionModel;", "type", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "result", "", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Ljava/lang/Boolean;)V", "getType", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "getResult", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Ljava/lang/Boolean;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "equals", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserPrecondition implements PreconditionModel {
    public static final int $stable = 0;

    @Nullable
    private final Boolean result;

    @NotNull
    private final RestrictionType type;

    public UserPrecondition(@NotNull RestrictionType restrictionType, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(restrictionType, "type");
        this.type = restrictionType;
        this.result = bool;
    }

    public static /* synthetic */ UserPrecondition copy$default(UserPrecondition userPrecondition, RestrictionType restrictionType, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            restrictionType = userPrecondition.type;
        }
        if ((i & 2) != 0) {
            bool = userPrecondition.result;
        }
        return userPrecondition.copy(restrictionType, bool);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RestrictionType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getResult() {
        return this.result;
    }

    @NotNull
    public final UserPrecondition copy(@NotNull RestrictionType type, @Nullable Boolean result) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new UserPrecondition(type, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPrecondition)) {
            return false;
        }
        UserPrecondition userPrecondition = (UserPrecondition) other;
        return this.type == userPrecondition.type && Intrinsics.areEqual(this.result, userPrecondition.result);
    }

    @Nullable
    public final Boolean getResult() {
        return this.result;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.PreconditionModel
    @NotNull
    public RestrictionType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Boolean bool = this.result;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @NotNull
    public String toString() {
        return "UserPrecondition(type=" + this.type + ", result=" + this.result + ")";
    }
}
