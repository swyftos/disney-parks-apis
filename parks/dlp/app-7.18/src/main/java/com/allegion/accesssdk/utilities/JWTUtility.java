package com.allegion.accesssdk.utilities;

import ch.qos.logback.core.CoreConstants;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.models.JWTClaim;
import com.allegion.accesssdk.models.JWTPart;
import com.allegion.accesssdk.models.ParsedJWT;
import com.allegion.logging.AlLog;
import com.amazonaws.regions.ServiceAbbreviations;
import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.gson.Gson;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/allegion/accesssdk/utilities/JWTUtility;", "", "()V", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JWTUtility {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String jwtSubjectClaimName = "sub";

    @NotNull
    private static final String jwtEmailClaimName = ServiceAbbreviations.Email;

    @NotNull
    private static final String jwtIntegrationIDClaimName = "https://api.allegion.com/integrationId";

    @NotNull
    private static final Map<UShort, String> claimsNames = MapsKt.mapOf(new Pair[]{TuplesKt.to(UShort.box-impl(JWTClaim.subjectClaim.getValue()), "sub"), TuplesKt.to(UShort.box-impl(JWTClaim.emailClaim.getValue()), ServiceAbbreviations.Email), TuplesKt.to(UShort.box-impl(JWTClaim.integrationIdClaim.getValue()), "https://api.allegion.com/integrationId")});
    private static final int JWTTokenPartCount = 3;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0002J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"Lcom/allegion/accesssdk/utilities/JWTUtility$Companion;", "", "()V", "JWTTokenPartCount", "", "getJWTTokenPartCount", "()I", "claimsNames", "", "Lkotlin/UShort;", "", "getClaimsNames", "()Ljava/util/Map;", "jwtEmailClaimName", "getJwtEmailClaimName", "()Ljava/lang/String;", "jwtIntegrationIDClaimName", "getJwtIntegrationIDClaimName", "jwtSubjectClaimName", "getJwtSubjectClaimName", "decodePart", "requestedPart", "Lcom/allegion/accesssdk/models/JWTPart;", "tokenParts", "", "(Lcom/allegion/accesssdk/models/JWTPart;[Ljava/lang/String;)Ljava/lang/String;", "formatBase64", "src", "padBase64EncodedString", "parseClaimValue", "claimsValueFromJson", "parseClaims", "Lcom/allegion/accesssdk/models/ParsedJWT;", "token", "requestedClaims", "parseClaims-i8woANY", "(Ljava/lang/String;S)Lcom/allegion/accesssdk/models/ParsedJWT;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJWTUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JWTUtility.kt\ncom/allegion/accesssdk/utilities/JWTUtility$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,152:1\n37#2,2:153\n*S KotlinDebug\n*F\n+ 1 JWTUtility.kt\ncom/allegion/accesssdk/utilities/JWTUtility$Companion\n*L\n52#1:153,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final String getJwtSubjectClaimName() {
            return JWTUtility.jwtSubjectClaimName;
        }

        @NotNull
        public final String getJwtEmailClaimName() {
            return JWTUtility.jwtEmailClaimName;
        }

        @NotNull
        public final String getJwtIntegrationIDClaimName() {
            return JWTUtility.jwtIntegrationIDClaimName;
        }

        @NotNull
        public final Map<UShort, String> getClaimsNames() {
            return JWTUtility.claimsNames;
        }

        public final int getJWTTokenPartCount() {
            return JWTUtility.JWTTokenPartCount;
        }

        @NotNull
        /* JADX INFO: renamed from: parseClaims-i8woANY, reason: not valid java name */
        public final ParsedJWT m124parseClaimsi8woANY(@NotNull String token, short requestedClaims) {
            Map map;
            Intrinsics.checkNotNullParameter(token, "token");
            List listSplit$default = StringsKt.split$default(token, new String[]{InstructionFileId.DOT}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != getJWTTokenPartCount()) {
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_DESERIALIZE_MODEL;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.parse_jwt_failed_error_description), companion.getString(R.string.malformed_jwt_token_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException, "The SDK was unable to parse a provided JWT Token", new Object[0]);
                throw mobileAccessException;
            }
            try {
                try {
                    Map map2 = (Map) new Gson().fromJson(decodePart(JWTPart.payload, (String[]) listSplit$default.toArray(new String[0])), Map.class);
                    String jwtSubjectClaimName = getJwtSubjectClaimName();
                    Intrinsics.checkNotNull(map2);
                    Pair pair = TuplesKt.to(jwtSubjectClaimName, String.valueOf(map2.get(getJwtSubjectClaimName())));
                    String jwtIntegrationIDClaimName = getJwtIntegrationIDClaimName();
                    Object obj = map2.get(getJwtIntegrationIDClaimName());
                    Object obj2 = "";
                    if (obj == null) {
                        obj = "";
                    }
                    Pair pair2 = TuplesKt.to(jwtIntegrationIDClaimName, obj.toString());
                    String jwtEmailClaimName = getJwtEmailClaimName();
                    Object obj3 = map2.get(getJwtEmailClaimName());
                    if (obj3 != null) {
                        obj2 = obj3;
                    }
                    Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(jwtEmailClaimName, obj2.toString())});
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<UShort, String> entry : getClaimsNames().entrySet()) {
                        if (UShort.constructor-impl((short) (entry.getKey().unbox-impl() & requestedClaims)) == entry.getKey().unbox-impl()) {
                            UShort key = entry.getKey();
                            if (mapMapOf == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("rawJSONClaims");
                                map = null;
                            } else {
                                map = mapMapOf;
                            }
                            linkedHashMap.put(key, parseClaimValue((String) map.get(entry.getValue())));
                        }
                    }
                    return new ParsedJWT(linkedHashMap);
                } catch (Exception unused) {
                    Exception exc2 = new Exception();
                    MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.FAILED_TO_DESERIALIZE_MODEL;
                    StringHelper.Companion companion2 = StringHelper.INSTANCE;
                    MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.parse_jwt_failed_error_description), companion2.getString(R.string.convert_decoded_jwt_to_json_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
                    AlLog.e(mobileAccessException2, "The SDK was unable to convert a decoded JWT token part into JSON", new Object[0]);
                    throw mobileAccessException2;
                }
            } catch (Exception unused2) {
                Exception exc3 = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.FAILED_TO_DESERIALIZE_MODEL;
                StringHelper.Companion companion3 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException3 = new MobileAccessException(exc3, mobileAccessExceptionType3, companion3.getString(R.string.parse_jwt_failed_error_description), companion3.getString(R.string.jwt_parse_claim_failed_failure_reason), companion3.getString(R.string.default_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException3, "Encountered an unexpected error while parsing the claim", new Object[0]);
                throw mobileAccessException3;
            }
        }

        private final String parseClaimValue(String claimsValueFromJson) {
            if (claimsValueFromJson != null && claimsValueFromJson.length() != 0) {
                String lowerCase = claimsValueFromJson.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, Constants.NULL_VERSION_ID)) {
                    return claimsValueFromJson;
                }
            }
            return null;
        }

        private final String decodePart(JWTPart requestedPart, String[] tokenParts) {
            if (tokenParts.length <= requestedPart.getValue()) {
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_DESERIALIZE_MODEL;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.parse_jwt_failed_error_description), companion.getString(R.string.jwt_improper_element_count_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException, "expecting tokenParts to have at least " + requestedPart + " elements, only found " + tokenParts.length + " elements", new Object[0]);
                throw mobileAccessException;
            }
            String base64 = formatBase64(padBase64EncodedString(tokenParts[requestedPart.getValue() - 1]));
            try {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = base64.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrDecodeBase64 = Base64.decodeBase64(bytes);
                Intrinsics.checkNotNullExpressionValue(bArrDecodeBase64, "decodeBase64(...)");
                return new String(bArrDecodeBase64, charset);
            } catch (Exception unused) {
                Exception exc2 = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.FAILED_TO_SERIALIZE_MODEL;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.jwt_encoding_failed_error_description), companion2.getString(R.string.malformed_jwt_token_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
                AlLog.e("unable to read base64 encoded token part", new Object[0]);
                throw mobileAccessException2;
            }
        }

        private final String padBase64EncodedString(String src) {
            int length = src.length() % 4;
            return length > 0 ? StringsKt.padEnd(src, src.length() + length, '=') : src;
        }

        private final String formatBase64(String src) {
            return StringsKt.replace$default(StringsKt.replace$default(src, '_', '/', false, 4, (Object) null), CoreConstants.DASH_CHAR, '+', false, 4, (Object) null);
        }
    }
}
