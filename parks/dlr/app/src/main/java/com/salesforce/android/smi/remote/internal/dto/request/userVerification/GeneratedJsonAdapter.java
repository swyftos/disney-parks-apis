package com.salesforce.android.smi.remote.internal.dto.request.userVerification;

import com.salesforce.android.smi.network.api.auth.UserVerificationToken;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.request.userVerification.UserVerificationAuthTokenRequestJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequestJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "userVerificationTypeAdapter", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<UserVerificationAuthTokenRequest> {

    @NotNull
    private final m.a options;

    @NotNull
    private final h<String> stringAdapter;

    @NotNull
    private final h<UserVerificationToken.UserVerificationType> userVerificationTypeAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"orgId", "developerName", "deviceId", Auth.CAPABILITIES_KEY, "clientType", "authorizationType", "customerIdentityToken"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "orgId");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<UserVerificationToken.UserVerificationType> hVarF2 = vVar.f(UserVerificationToken.UserVerificationType.class, SetsKt.emptySet(), "userVerificationType");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.userVerificationTypeAdapter = hVarF2;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(54);
        sb.append("GeneratedJsonAdapter(");
        sb.append("UserVerificationAuthTokenRequest");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public UserVerificationAuthTokenRequest m373fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        UserVerificationToken.UserVerificationType userVerificationType = null;
        String str6 = null;
        while (true) {
            String str7 = str;
            if (!reader.D()) {
                String str8 = str2;
                reader.u();
                if (str7 == null) {
                    j jVarO = c.o("orgId", "orgId", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
                    throw jVarO;
                }
                if (str8 == null) {
                    j jVarO2 = c.o("developerName", "developerName", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
                    throw jVarO2;
                }
                if (str3 == null) {
                    j jVarO3 = c.o("deviceId", "deviceId", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
                    throw jVarO3;
                }
                if (str4 == null) {
                    j jVarO4 = c.o(Auth.CAPABILITIES_KEY, Auth.CAPABILITIES_KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO4, "missingProperty(...)");
                    throw jVarO4;
                }
                if (str5 == null) {
                    j jVarO5 = c.o("clientType", "clientType", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO5, "missingProperty(...)");
                    throw jVarO5;
                }
                if (userVerificationType == null) {
                    j jVarO6 = c.o("userVerificationType", "authorizationType", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO6, "missingProperty(...)");
                    throw jVarO6;
                }
                if (str6 != null) {
                    return new UserVerificationAuthTokenRequest(str7, str8, str3, str4, str5, userVerificationType, str6);
                }
                j jVarO7 = c.o("customerIdentityToken", "customerIdentityToken", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO7, "missingProperty(...)");
                throw jVarO7;
            }
            String str9 = str2;
            switch (reader.k0(this.options)) {
                case -1:
                    reader.r0();
                    reader.v0();
                    str2 = str9;
                    str = str7;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        j jVarX = c.x("orgId", "orgId", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                        throw jVarX;
                    }
                    str2 = str9;
                    break;
                    break;
                case 1:
                    String str10 = (String) this.stringAdapter.fromJson(reader);
                    if (str10 == null) {
                        j jVarX2 = c.x("developerName", "developerName", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                        throw jVarX2;
                    }
                    str2 = str10;
                    str = str7;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        j jVarX3 = c.x("deviceId", "deviceId", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                        throw jVarX3;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(reader);
                    if (str4 == null) {
                        j jVarX4 = c.x(Auth.CAPABILITIES_KEY, Auth.CAPABILITIES_KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX4, "unexpectedNull(...)");
                        throw jVarX4;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 4:
                    str5 = (String) this.stringAdapter.fromJson(reader);
                    if (str5 == null) {
                        j jVarX5 = c.x("clientType", "clientType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX5, "unexpectedNull(...)");
                        throw jVarX5;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 5:
                    userVerificationType = (UserVerificationToken.UserVerificationType) this.userVerificationTypeAdapter.fromJson(reader);
                    if (userVerificationType == null) {
                        j jVarX6 = c.x("userVerificationType", "authorizationType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX6, "unexpectedNull(...)");
                        throw jVarX6;
                    }
                    str2 = str9;
                    str = str7;
                    break;
                case 6:
                    str6 = (String) this.stringAdapter.fromJson(reader);
                    if (str6 == null) {
                        j jVarX7 = c.x("customerIdentityToken", "customerIdentityToken", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX7, "unexpectedNull(...)");
                        throw jVarX7;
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

    public void toJson(@NotNull s writer, @Nullable UserVerificationAuthTokenRequest value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("orgId");
        this.stringAdapter.toJson(writer, value_.getOrgId());
        writer.Q("developerName");
        this.stringAdapter.toJson(writer, value_.getDeveloperName());
        writer.Q("deviceId");
        this.stringAdapter.toJson(writer, value_.getDeviceId());
        writer.Q(Auth.CAPABILITIES_KEY);
        this.stringAdapter.toJson(writer, value_.getCapabilitiesVersion());
        writer.Q("clientType");
        this.stringAdapter.toJson(writer, value_.getClientType());
        writer.Q("authorizationType");
        this.userVerificationTypeAdapter.toJson(writer, value_.getUserVerificationType());
        writer.Q("customerIdentityToken");
        this.stringAdapter.toJson(writer, value_.getCustomerIdentityToken());
        writer.H();
    }
}
