package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000bJ)\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013J%\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u001dJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b \u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionValidator;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "validateEmailAndPassword", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.EMAIL, "password", "actionType", "validateEmailAndPassword$IdentitySDK_release", "validateRegisterParams", "validateRegisterParams$IdentitySDK_release", "validateVersion", "dslAction", "Lcom/disney/id/android/uxproxy/DSLSemanticAction;", "validateVersion$IdentitySDK_release", "validateActionType", "validateActionType$IdentitySDK_release", "validateMetadataMap", C4Constants.LogDomain.DEFAULT, "value", "validateMetadataMap$IdentitySDK_release", "validateMarketingCode", SensitiveDataObfuscator.SharedKeys.CODE, "validateMarketingCode$IdentitySDK_release", "validateMarketingTextID", "textID", "validateMarketingTextID$IdentitySDK_release", "validateMarketingSubscribed", "subscribed", "validateMarketingSubscribed$IdentitySDK_release", "(Ljava/lang/Boolean;)Z", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSemanticActionValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticActionValidator.kt\ncom/disney/id/android/uxproxy/SemanticActionValidator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1869#2,2:138\n*S KotlinDebug\n*F\n+ 1 SemanticActionValidator.kt\ncom/disney/id/android/uxproxy/SemanticActionValidator\n*L\n86#1:138,2\n*E\n"})
public final class SemanticActionValidator {
    public static final int $stable = 0;

    @NotNull
    public static final SemanticActionValidator INSTANCE = new SemanticActionValidator();

    @NotNull
    private static final String TAG = "SemanticActionValidator";

    private SemanticActionValidator() {
    }

    @NotNull
    public final String validateActionType$IdentitySDK_release(@NotNull String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        String str = UXProxyConstants.SemanticAction.UNKNOWN_ACTION_TYPE_PREFIX + actionType;
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, str, null, null, 12, null);
        return str;
    }

    public final boolean validateEmailAndPassword$IdentitySDK_release(@Nullable String email, @Nullable String password, @NotNull String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (email != null && password != null) {
            return true;
        }
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, UXProxyConstants.SemanticAction.MISSING_PARAMETERS_PREFIX + actionType, null, null, 12, null);
        return false;
    }

    public final boolean validateMarketingCode$IdentitySDK_release(@Nullable String code) {
        if (code != null) {
            return true;
        }
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "marketing.code is required", null, null, 12, null);
        return false;
    }

    public final boolean validateMarketingSubscribed$IdentitySDK_release(@Nullable Boolean subscribed) {
        if (subscribed != null) {
            return true;
        }
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "marketing.subscribed is required", null, null, 12, null);
        return false;
    }

    public final boolean validateMarketingTextID$IdentitySDK_release(@Nullable String textID) {
        if (textID != null) {
            return true;
        }
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "marketing.textID is required", null, null, 12, null);
        return false;
    }

    @Nullable
    public final Map<String, Boolean> validateMetadataMap$IdentitySDK_release(@Nullable Object value) {
        if (value == null) {
            return null;
        }
        if (!(value instanceof Map)) {
            Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "metadata must be a Map", null, null, 12, null);
            return null;
        }
        Map<String, Boolean> map = (Map) value;
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!(entry.getKey() instanceof String)) {
                Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "metadata keys must be strings", null, null, 12, null);
                return null;
            }
            if (!(entry.getValue() instanceof Boolean)) {
                Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "metadata values must be booleans", null, null, 12, null);
                return null;
            }
        }
        return map;
    }

    public final boolean validateRegisterParams$IdentitySDK_release(@Nullable String email, @Nullable String password, @NotNull String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (email != null && password != null) {
            return true;
        }
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, UXProxyConstants.SemanticAction.MISSING_PARAMETERS_PREFIX + actionType, null, null, 12, null);
        return false;
    }

    @Nullable
    public final String validateVersion$IdentitySDK_release(@NotNull DSLSemanticAction dslAction) {
        String str;
        Intrinsics.checkNotNullParameter(dslAction, "dslAction");
        if (dslAction.isVersionSupported()) {
            return null;
        }
        if (DSLSemanticAction.INSTANCE.getSUPPORTED_VERSIONS().get(dslAction.getType()) == null) {
            str = UXProxyConstants.SemanticAction.UNKNOWN_ACTION_TYPE_PREFIX + dslAction.getType();
        } else {
            str = UXProxyConstants.SemanticAction.UNSUPPORTED_VERSION_PREFIX + dslAction.getType();
        }
        String str2 = str;
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, str2, null, null, 12, null);
        return str2;
    }
}
