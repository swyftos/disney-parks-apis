package com.disney.wdpro.service.model;

import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.m;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nB;\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\u000bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/PersonName;", "Ljava/io/Serializable;", "Lcom/google/common/base/m;", "", "title", Constants.FIRST_NAME, "middleName", Constants.LAST_NAME, "suffix", "<init>", "(Lcom/google/common/base/m;Lcom/google/common/base/m;Lcom/google/common/base/m;Lcom/google/common/base/m;Lcom/google/common/base/m;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/common/base/m;", "getTitle", "()Lcom/google/common/base/m;", "setTitle", "(Lcom/google/common/base/m;)V", "getFirstName", "setFirstName", "getMiddleName", "setMiddleName", "getLastName", "setLastName", "getSuffix", "setSuffix", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PersonName implements Serializable {
    private m<String> firstName;
    private m<String> lastName;
    private m<String> middleName;
    private m<String> suffix;
    private m<String> title;

    public PersonName(m<String> mVar, m<String> mVar2, m<String> mVar3, m<String> mVar4, m<String> mVar5) {
        Intrinsics.checkNotNullParameter(mVar, "title");
        Intrinsics.checkNotNullParameter(mVar2, Constants.FIRST_NAME);
        Intrinsics.checkNotNullParameter(mVar3, "middleName");
        Intrinsics.checkNotNullParameter(mVar4, Constants.LAST_NAME);
        Intrinsics.checkNotNullParameter(mVar5, "suffix");
        this.title = mVar;
        this.firstName = mVar2;
        this.middleName = mVar3;
        this.lastName = mVar4;
        this.suffix = mVar5;
    }

    public final m<String> getFirstName() {
        return this.firstName;
    }

    public final m<String> getLastName() {
        return this.lastName;
    }

    public final m<String> getMiddleName() {
        return this.middleName;
    }

    public final m<String> getSuffix() {
        return this.suffix;
    }

    public final m<String> getTitle() {
        return this.title;
    }

    public final void setFirstName(m<String> mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.firstName = mVar;
    }

    public final void setLastName(m<String> mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.lastName = mVar;
    }

    public final void setMiddleName(m<String> mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.middleName = mVar;
    }

    public final void setSuffix(m<String> mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.suffix = mVar;
    }

    public final void setTitle(m<String> mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.title = mVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PersonName(String str, String str2, String str3, String str4, String str5) {
        m mVarB = m.b(str);
        Intrinsics.checkNotNullExpressionValue(mVarB, "fromNullable(...)");
        m mVarB2 = m.b(str2);
        Intrinsics.checkNotNullExpressionValue(mVarB2, "fromNullable(...)");
        m mVarB3 = m.b(str3);
        Intrinsics.checkNotNullExpressionValue(mVarB3, "fromNullable(...)");
        m mVarB4 = m.b(str4);
        Intrinsics.checkNotNullExpressionValue(mVarB4, "fromNullable(...)");
        m mVarB5 = m.b(str5);
        Intrinsics.checkNotNullExpressionValue(mVarB5, "fromNullable(...)");
        this((m<String>) mVarB, (m<String>) mVarB2, (m<String>) mVarB3, (m<String>) mVarB4, (m<String>) mVarB5);
    }
}
