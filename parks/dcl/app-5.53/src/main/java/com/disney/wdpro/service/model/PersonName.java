package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.base.Optional;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonName.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B9\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bBK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/service/model/PersonName;", "Ljava/io/Serializable;", "title", "", "firstName", "middleName", "lastName", "suffix", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/common/base/Optional;", "(Lcom/google/common/base/Optional;Lcom/google/common/base/Optional;Lcom/google/common/base/Optional;Lcom/google/common/base/Optional;Lcom/google/common/base/Optional;)V", "getFirstName", "()Lcom/google/common/base/Optional;", "setFirstName", "(Lcom/google/common/base/Optional;)V", "getLastName", "setLastName", "getMiddleName", "setMiddleName", "getSuffix", "setSuffix", "getTitle", "setTitle", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class PersonName implements Serializable {
    private Optional<String> firstName;
    private Optional<String> lastName;
    private Optional<String> middleName;
    private Optional<String> suffix;
    private Optional<String> title;

    public PersonName(Optional<String> optional, Optional<String> optional2, Optional<String> optional3, Optional<String> optional4, Optional<String> optional5) {
        Intrinsics.checkNotNullParameter(optional, "title");
        Intrinsics.checkNotNullParameter(optional2, "firstName");
        Intrinsics.checkNotNullParameter(optional3, "middleName");
        Intrinsics.checkNotNullParameter(optional4, "lastName");
        Intrinsics.checkNotNullParameter(optional5, "suffix");
        this.title = optional;
        this.firstName = optional2;
        this.middleName = optional3;
        this.lastName = optional4;
        this.suffix = optional5;
    }

    public final Optional<String> getTitle() {
        return this.title;
    }

    public final void setTitle(Optional<String> optional) {
        Intrinsics.checkNotNullParameter(optional, "<set-?>");
        this.title = optional;
    }

    public final Optional<String> getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(Optional<String> optional) {
        Intrinsics.checkNotNullParameter(optional, "<set-?>");
        this.firstName = optional;
    }

    public final Optional<String> getMiddleName() {
        return this.middleName;
    }

    public final void setMiddleName(Optional<String> optional) {
        Intrinsics.checkNotNullParameter(optional, "<set-?>");
        this.middleName = optional;
    }

    public final Optional<String> getLastName() {
        return this.lastName;
    }

    public final void setLastName(Optional<String> optional) {
        Intrinsics.checkNotNullParameter(optional, "<set-?>");
        this.lastName = optional;
    }

    public final Optional<String> getSuffix() {
        return this.suffix;
    }

    public final void setSuffix(Optional<String> optional) {
        Intrinsics.checkNotNullParameter(optional, "<set-?>");
        this.suffix = optional;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PersonName(String str, String str2, String str3, String str4, String str5) {
        Optional optionalFromNullable = Optional.fromNullable(str);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(title)");
        Optional optionalFromNullable2 = Optional.fromNullable(str2);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable2, "fromNullable(firstName)");
        Optional optionalFromNullable3 = Optional.fromNullable(str3);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable3, "fromNullable(middleName)");
        Optional optionalFromNullable4 = Optional.fromNullable(str4);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable4, "fromNullable(lastName)");
        Optional optionalFromNullable5 = Optional.fromNullable(str5);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable5, "fromNullable(suffix)");
        this((Optional<String>) optionalFromNullable, (Optional<String>) optionalFromNullable2, (Optional<String>) optionalFromNullable3, (Optional<String>) optionalFromNullable4, (Optional<String>) optionalFromNullable5);
    }
}
