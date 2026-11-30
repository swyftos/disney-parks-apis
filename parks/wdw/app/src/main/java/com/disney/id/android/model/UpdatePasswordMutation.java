package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/UpdatePasswordMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/UpdatePasswordInput;", "<init>", "(Lcom/disney/id/android/model/UpdatePasswordInput;)V", "getInput", "()Lcom/disney/id/android/model/UpdatePasswordInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UpdatePasswordMutation {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String UPDATE_PASSWORD_MUTATION = "mutation updatePassword($input: UpdatePasswordInput!) {\n  updatePassword(input: $input) {\n    accepted\n  }\n}";

    @SerializedName("input")
    @NotNull
    private final UpdatePasswordInput input;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/id/android/model/UpdatePasswordMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "UPDATE_PASSWORD_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/UpdatePasswordMutation;", "newPassword", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphMutation<UpdatePasswordMutation> build(@NotNull String newPassword) {
            Intrinsics.checkNotNullParameter(newPassword, "newPassword");
            return new GraphMutation<>(UpdatePasswordMutation.UPDATE_PASSWORD_MUTATION, new UpdatePasswordMutation(new UpdatePasswordInput(newPassword)));
        }

        private Companion() {
        }
    }

    public UpdatePasswordMutation(@NotNull UpdatePasswordInput updatePasswordInput) {
        Intrinsics.checkNotNullParameter(updatePasswordInput, "input");
        this.input = updatePasswordInput;
    }

    public static /* synthetic */ UpdatePasswordMutation copy$default(UpdatePasswordMutation updatePasswordMutation, UpdatePasswordInput updatePasswordInput, int i, Object obj) {
        if ((i & 1) != 0) {
            updatePasswordInput = updatePasswordMutation.input;
        }
        return updatePasswordMutation.copy(updatePasswordInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpdatePasswordInput getInput() {
        return this.input;
    }

    @NotNull
    public final UpdatePasswordMutation copy(@NotNull UpdatePasswordInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new UpdatePasswordMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdatePasswordMutation) && Intrinsics.areEqual(this.input, ((UpdatePasswordMutation) other).input);
    }

    @NotNull
    public final UpdatePasswordInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdatePasswordMutation(input=" + this.input + ")";
    }
}
