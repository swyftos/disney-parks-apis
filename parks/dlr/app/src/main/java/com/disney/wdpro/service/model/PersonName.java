package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.p;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nB;\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\u000bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/PersonName;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", "", CBSpecialEventsConstants.TITLE, Constants.FIRST_NAME, "middleName", Constants.LAST_NAME, "suffix", "<init>", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/common/base/p;", "getTitle", "()Lcom/google/common/base/p;", "setTitle", "(Lcom/google/common/base/p;)V", "getFirstName", "setFirstName", "getMiddleName", "setMiddleName", "getLastName", "setLastName", "getSuffix", "setSuffix", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PersonName implements Serializable {

    @NotNull
    private p<String> firstName;

    @NotNull
    private p<String> lastName;

    @NotNull
    private p<String> middleName;

    @NotNull
    private p<String> suffix;

    @NotNull
    private p<String> title;

    public PersonName(@NotNull p<String> pVar, @NotNull p<String> pVar2, @NotNull p<String> pVar3, @NotNull p<String> pVar4, @NotNull p<String> pVar5) {
        Intrinsics.checkNotNullParameter(pVar, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(pVar2, Constants.FIRST_NAME);
        Intrinsics.checkNotNullParameter(pVar3, "middleName");
        Intrinsics.checkNotNullParameter(pVar4, Constants.LAST_NAME);
        Intrinsics.checkNotNullParameter(pVar5, "suffix");
        this.title = pVar;
        this.firstName = pVar2;
        this.middleName = pVar3;
        this.lastName = pVar4;
        this.suffix = pVar5;
    }

    @NotNull
    public final p<String> getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final p<String> getLastName() {
        return this.lastName;
    }

    @NotNull
    public final p<String> getMiddleName() {
        return this.middleName;
    }

    @NotNull
    public final p<String> getSuffix() {
        return this.suffix;
    }

    @NotNull
    public final p<String> getTitle() {
        return this.title;
    }

    public final void setFirstName(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.firstName = pVar;
    }

    public final void setLastName(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.lastName = pVar;
    }

    public final void setMiddleName(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.middleName = pVar;
    }

    public final void setSuffix(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.suffix = pVar;
    }

    public final void setTitle(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.title = pVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PersonName(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        p pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        p pVarB2 = p.b(str2);
        Intrinsics.checkNotNullExpressionValue(pVarB2, "fromNullable(...)");
        p pVarB3 = p.b(str3);
        Intrinsics.checkNotNullExpressionValue(pVarB3, "fromNullable(...)");
        p pVarB4 = p.b(str4);
        Intrinsics.checkNotNullExpressionValue(pVarB4, "fromNullable(...)");
        p pVarB5 = p.b(str5);
        Intrinsics.checkNotNullExpressionValue(pVarB5, "fromNullable(...)");
        this((p<String>) pVarB, (p<String>) pVarB2, (p<String>) pVarB3, (p<String>) pVarB4, (p<String>) pVarB5);
    }
}
