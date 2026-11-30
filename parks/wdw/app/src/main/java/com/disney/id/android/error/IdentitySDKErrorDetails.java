package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/error/IdentitySDKErrorDetails;", C4Constants.LogDomain.DEFAULT, "ProfileFieldRejections", "Lcom/disney/id/android/error/IdentitySDKErrorDetails$ProfileFieldRejections;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface IdentitySDKErrorDetails {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/error/IdentitySDKErrorDetails$ProfileFieldRejections;", "Lcom/disney/id/android/error/IdentitySDKErrorDetails;", "fieldErrors", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/error/ProfileFieldError;", "<init>", "(Ljava/util/List;)V", "getFieldErrors", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ProfileFieldRejections implements IdentitySDKErrorDetails {
        public static final int $stable = 8;

        @NotNull
        private final List<ProfileFieldError> fieldErrors;

        public ProfileFieldRejections(@NotNull List<ProfileFieldError> list) {
            Intrinsics.checkNotNullParameter(list, "fieldErrors");
            this.fieldErrors = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProfileFieldRejections copy$default(ProfileFieldRejections profileFieldRejections, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = profileFieldRejections.fieldErrors;
            }
            return profileFieldRejections.copy(list);
        }

        @NotNull
        public final List<ProfileFieldError> component1() {
            return this.fieldErrors;
        }

        @NotNull
        public final ProfileFieldRejections copy(@NotNull List<ProfileFieldError> fieldErrors) {
            Intrinsics.checkNotNullParameter(fieldErrors, "fieldErrors");
            return new ProfileFieldRejections(fieldErrors);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProfileFieldRejections) && Intrinsics.areEqual(this.fieldErrors, ((ProfileFieldRejections) other).fieldErrors);
        }

        @NotNull
        public final List<ProfileFieldError> getFieldErrors() {
            return this.fieldErrors;
        }

        public int hashCode() {
            return this.fieldErrors.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProfileFieldRejections(fieldErrors=" + this.fieldErrors + ")";
        }
    }
}
