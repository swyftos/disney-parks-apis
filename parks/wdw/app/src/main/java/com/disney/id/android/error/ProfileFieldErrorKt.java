package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¨\u0006\u0004"}, d2 = {"toDeveloperMessageSummary", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/error/ProfileFieldError;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProfileFieldError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFieldError.kt\ncom/disney/id/android/error/ProfileFieldErrorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class ProfileFieldErrorKt {
    @NotNull
    public static final String toDeveloperMessageSummary(@NotNull List<ProfileFieldError> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return CollectionsKt.joinToString$default(list, " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.error.a
            public final Object invoke(Object obj) {
                return ProfileFieldErrorKt.toDeveloperMessageSummary$lambda$1((ProfileFieldError) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toDeveloperMessageSummary$lambda$1(ProfileFieldError profileFieldError) {
        Intrinsics.checkNotNullParameter(profileFieldError, "fieldError");
        String field = profileFieldError.getField();
        if (field == null) {
            field = profileFieldError.getInputName();
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{profileFieldError.getCode(), profileFieldError.getCategory()}), "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = InternalSDKError.ErrorCodeNames.UNKNOWN;
        }
        String message = profileFieldError.getMessage();
        if (message == null) {
            message = "(no message from service)";
        }
        return field + " [" + strJoinToString$default + "]: " + message;
    }
}
