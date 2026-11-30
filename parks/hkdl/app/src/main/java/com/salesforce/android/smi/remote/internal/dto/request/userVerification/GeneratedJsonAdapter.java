package com.salesforce.android.smi.remote.internal.dto.request.userVerification;

import com.salesforce.android.smi.network.api.auth.UserVerificationToken;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.request.userVerification.UserVerificationAuthTokenRequestJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequestJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "userVerificationTypeAdapter", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<UserVerificationAuthTokenRequest> {
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;
    private final JsonAdapter<UserVerificationToken.UserVerificationType> userVerificationTypeAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"orgId", "developerName", "deviceId", Auth.CAPABILITIES_KEY, "clientType", "authorizationType", "customerIdentityToken"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "orgId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<UserVerificationToken.UserVerificationType> jsonAdapterF2 = qVar.f(UserVerificationToken.UserVerificationType.class, SetsKt.emptySet(), "userVerificationType");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.userVerificationTypeAdapter = jsonAdapterF2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(54);
        sb.append("GeneratedJsonAdapter(");
        sb.append("UserVerificationAuthTokenRequest");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public UserVerificationAuthTokenRequest m130fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        UserVerificationToken.UserVerificationType userVerificationType = null;
        String str6 = null;
        while (true) {
            String str7 = str;
            if (!reader.l()) {
                String str8 = str2;
                reader.i();
                if (str7 == null) {
                    f fVarO = a.o("orgId", "orgId", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
                    throw fVarO;
                }
                if (str8 == null) {
                    f fVarO2 = a.o("developerName", "developerName", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
                    throw fVarO2;
                }
                if (str3 == null) {
                    f fVarO3 = a.o("deviceId", "deviceId", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
                    throw fVarO3;
                }
                if (str4 == null) {
                    f fVarO4 = a.o(Auth.CAPABILITIES_KEY, Auth.CAPABILITIES_KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO4, "missingProperty(...)");
                    throw fVarO4;
                }
                if (str5 == null) {
                    f fVarO5 = a.o("clientType", "clientType", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO5, "missingProperty(...)");
                    throw fVarO5;
                }
                if (userVerificationType == null) {
                    f fVarO6 = a.o("userVerificationType", "authorizationType", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO6, "missingProperty(...)");
                    throw fVarO6;
                }
                if (str6 != null) {
                    return new UserVerificationAuthTokenRequest(str7, str8, str3, str4, str5, userVerificationType, str6);
                }
                f fVarO7 = a.o("customerIdentityToken", "customerIdentityToken", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO7, "missingProperty(...)");
                throw fVarO7;
            }
            String str9 = str2;
            switch (reader.X(this.options)) {
                case -1:
                    reader.i0();
                    reader.j0();
                    str2 = str9;
                    str = str7;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        f fVarX = a.x("orgId", "orgId", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                        throw fVarX;
                    }
                    str2 = str9;
                    break;
                    break;
                case 1:
                    String str10 = (String) this.stringAdapter.fromJson(reader);
                    if (str10 == null) {
                        f fVarX2 = a.x("developerName", "developerName", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                        throw fVarX2;
                    }
                    str2 = str10;
                    str = str7;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        f fVarX3 = a.x("deviceId", "deviceId", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                        throw fVarX3;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(reader);
                    if (str4 == null) {
                        f fVarX4 = a.x(Auth.CAPABILITIES_KEY, Auth.CAPABILITIES_KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX4, "unexpectedNull(...)");
                        throw fVarX4;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 4:
                    str5 = (String) this.stringAdapter.fromJson(reader);
                    if (str5 == null) {
                        f fVarX5 = a.x("clientType", "clientType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX5, "unexpectedNull(...)");
                        throw fVarX5;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 5:
                    userVerificationType = (UserVerificationToken.UserVerificationType) this.userVerificationTypeAdapter.fromJson(reader);
                    if (userVerificationType == null) {
                        f fVarX6 = a.x("userVerificationType", "authorizationType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX6, "unexpectedNull(...)");
                        throw fVarX6;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 6:
                    str6 = (String) this.stringAdapter.fromJson(reader);
                    if (str6 == null) {
                        f fVarX7 = a.x("customerIdentityToken", "customerIdentityToken", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX7, "unexpectedNull(...)");
                        throw fVarX7;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                default:
                    str2 = str9;
                    str = str7;
                    break;
            }
        }
    }

    public void toJson(o writer, UserVerificationAuthTokenRequest value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("orgId");
        this.stringAdapter.toJson(writer, value_.getOrgId());
        writer.B("developerName");
        this.stringAdapter.toJson(writer, value_.getDeveloperName());
        writer.B("deviceId");
        this.stringAdapter.toJson(writer, value_.getDeviceId());
        writer.B(Auth.CAPABILITIES_KEY);
        this.stringAdapter.toJson(writer, value_.getCapabilitiesVersion());
        writer.B("clientType");
        this.stringAdapter.toJson(writer, value_.getClientType());
        writer.B("authorizationType");
        this.userVerificationTypeAdapter.toJson(writer, value_.getUserVerificationType());
        writer.B("customerIdentityToken");
        this.stringAdapter.toJson(writer, value_.getCustomerIdentityToken());
        writer.q();
    }
}
